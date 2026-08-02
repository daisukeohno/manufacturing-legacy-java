# equip-alert-system

設備の振動・温度・圧力の判定バッチと、閲覧用の管理コンソール。

2009年頃に作られたらしい。Struts側は誰が最後にいじったか不明。
バッチ側(equipbatch)はまだ夜間ジョブで動いている。

## 構成

- `batch/` - 夜間バッチ（振動・温度・圧力からアラート判定、素のJava + JDBC直書き）
- `webapp/` - 閲覧用Web管理コンソール（Struts 1.x、参照用。ビルドはCIに含めていない）
- `data/` - サンプル入力データと期待結果

## 動かし方

`batch/` はMavenで単独ビルド・テストできる。

```bash
cd batch
mvn test
```

`webapp/` はStruts 1.x + 古い依存関係のままで、動作確認は行っていない。
