# デモガイド（社内用・非公開）

製造業向けに、COBOL版(manufacturing-legacy-cobol-2)に続く2本目の題材として作成した
「古いJava(Struts + 素のJDBC)」のデモ用リポジトリです。実在のお客様データは含みません。

## リポジトリの設定（ストーリー）

- 2009年頃に作られたと想定。設備の振動・温度・圧力を監視するシステム
- `webapp/`（Struts 1.x の閲覧コンソール）と `batch/`（夜間バッチ）の2本構成
- `webapp/` は誰が最後に触ったか分からない状態、`batch/` は今も夜間ジョブで稼働中という設定

## COBOL版との違い（重要）

COBOL版はGnuCOBOLのインストール・実行確認に想定以上の時間がかかりました。
今回は反省を踏まえ、**`batch/` はこちらで実際にコンパイル・テストまで確認済み**です
（`mvn test` で14件全て一致することを確認済み。`webapp/` は参照用のみで実行確認していません）。

## シナリオ1：DeepWikiによる仕様発掘 + リスク発見

`webapp/src/main/java/com/example/equipweb/EquipListAction.java` を読ませると、
以下のような問題をDevinが自力で発見できるはずです。

- SQL文が文字列連結で組み立てられており、`request.getParameter("linecd")` の値がそのまま
  埋め込まれている（SQL injection）
- DB接続情報（ユーザー名・パスワード）がソースコードにハードコードされている
- `equipList.jsp` がユーザー入力（`linecd`）を直接HTMLに出力しており、エスケープ処理がない
  （XSS）

Ask Devinへの質問例:

```
webapp/src/main/java/com/example/equipweb/EquipListAction.java と
webapp/src/main/webapp/jsp/equipList.jsp を読んで、セキュリティ上のリスクを
指摘してください。
```

## シナリオ2：依存関係アップグレード

`webapp/pom.xml` に以下の古い依存関係が入っています。

- `struts 1.2.9`（Struts 1系はサポート終了、複数の既知脆弱性）
- `commons-fileupload 1.1`
- `log4j 1.2.15`（log4j 1系もサポート終了）
- `mysql-connector-java 5.1.6`

## シナリオ3：マイグレーション（`batch/` が対象）

`batch/src/main/java/com/example/equipbatch/EquipAlertJudge.java` が判定ロジックの本体です。
COBOL版の `LOTMGMT.cbl` と同じ位置づけで、以下の対応関係になっています。

| 役割 | このリポジトリ | COBOL版での対応 |
|---|---|---|
| 入力パース | `EquipReadingParser.java` | `1000-READ` |
| 判定ロジック | `EquipAlertJudge.java` | `2000-CALC` / `3000-JUDGE` 系 |
| 出力・集計 | `EquipAlertBatchMain.java` | `4000-WRITE` |
| 正解データ | `data/expected_alerts.csv` | `data/expected_ranked.csv` |

判定ルール一覧:

| 設備種別 | STOP | CRITICAL | WARNING | NORMAL |
|---|---|---|---|---|
| M（モータ） | 振動>7.1 または 温度>95.0 | 稼働時間>8000h かつ 振動>4.5 | 振動>4.5 | 上記以外 |
| C（コンプレッサ） | 圧力>1.20（検査フラグY） | 振動>5.0 | 振動>3.0 | 上記以外 |
| その他 | なし | 振動>6.0 | 振動>3.5 | 上記以外 |

推奨移行先: **Spring Boot（バッチ処理）**。COBOL版はJCLバッチ構造からSpring Batchへの
1対1対応が分かりやすいテーマでしたが、今回は素のJava（フレームワークなし）なので、
移行先も汎用的なSpring Bootで十分です（Spring Batchほどの対応関係の説明は不要）。

Devinへの依頼例（`MIGRATION_BRIEF.md` にも記載）:

```
batch/src/main/java/com/example/equipbatch/EquipAlertJudge.java と
EquipReadingParser.java、EquipAlertBatchMain.java を、Spring Boot構成の
Javaプロジェクトとして再実装してください。data/equip_readings_daily.csv
を入力として実行した結果が、data/expected_alerts.csv の14件すべてと
完全一致することを確認するJUnitテストを書いて実行してください。
```

## 補足

- `EquipAlertRepository.java`（JDBC直書き、SQL文字列連結）は実行・テスト対象外です。
  実データベースが必要なため、意図的にテストパスから外しています。読み物として
  「危険なパターン」を見せる用途で使えます。
- `batch/` のJavaは意図的にコメントなし・マジックナンバーのままにしています
  （移行前の理解確認デモのため）。
