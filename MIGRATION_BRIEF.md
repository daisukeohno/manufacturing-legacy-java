# MIGRATION_BRIEF.md（Devinへの依頼文・デモ用台本）

## 背景

`batch/src/main/java/com/example/equipbatch/` は、設備の振動・温度・圧力の測定値から
アラートレベル（NORMAL/WARNING/CRITICAL/STOP）を判定する夜間バッチです。
2009年頃に作られたと見られ、コメントはなく、業務ルールはコード内にハードコードされています。
`webapp/`（Struts 1.x の閲覧コンソール）は今回のスコープ外です。

## 依頼内容（Devinに投げるプロンプト例）

> `batch/src/main/java/com/example/equipbatch/EquipAlertJudge.java`、
> `EquipReadingParser.java`、`EquipAlertBatchMain.java` を、Spring Boot構成の
> Javaプロジェクトとして再実装してください。
>
> 要件：
> 1. `data/equip_readings_daily.csv`（ヘッダ行あり、CSV形式）を入力として読み込めること
> 2. `EquipAlertJudge` の判定ロジック（設備種別ごとの閾値判定）を完全に再現すること
> 3. `data/equip_readings_daily.csv` を入力として実行した結果が、`data/expected_alerts.csv`
>    （equipno, equiptype, alert, inspflg）と**完全に一致すること**をテストで証明すること
> 4. 一致しない場合は、どのロジックが元のJavaコードと異なるかを特定し、修正すること

## デモの見せ場

1. Devinが`EquipAlertJudge.java`を読み、コメントゼロのコードから判定ルール
   （モータ／コンプレッサ／その他で異なる閾値）を正しく言語化できるかを確認する
2. Spring Bootでの実装を生成させる
3. `expected_alerts.csv` に対する自動テスト（JUnit）を書かせ、**14件全てのアラートレベルが
   一致する**ことを実行して見せる

## 補足：ローカルで元のJavaを実際に動かして比較したい場合

```bash
cd batch
mvn test
```

もしくは直接コンパイル・実行する場合：

```bash
cd batch/src/main/java
javac com/example/equipbatch/*.java
java com.example.equipbatch.EquipAlertBatchMain \
    ../../../../data/equip_readings_daily.csv /tmp/equip_out.csv
diff /tmp/equip_out.csv ../../../../data/expected_alerts.csv
```

差分が出なければ、元のJavaコードが正しく動作していることの確認になります
（このリポジトリを作成した際にこちらでも同様の確認を行い、14件とも一致することを確認済みです）。
