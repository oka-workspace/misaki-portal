# misaki-portal（美咲市役所公式ポータル）

架空の市役所ポータルサイトを模した、モキュメンタリーホラーゲームの文書管理・閲覧システムです。
アーカイブ文書の検索や、閲覧レベルに応じた本文の切り替え（黒塗り解除）などを実装予定です。

## 使用技術

* **言語 / フレームワーク**：Java 21 / Spring Boot 4.1.4 / Gradle
* **DB / O/Rマッパー**：MySQL / MyBatis
* **その他**：Thymeleaf / Validation / Lombok / React（予定）

## 設計・コーディング方針

* `if` / `for` と `null` チェックを基本とした実装です。
* DBスキーマ（`schema.sql`）と架空サンプルデータ（`data.sql`）はリポジトリ内で管理します。
* DBの接続情報・パスワード等の機密情報は`.gitignore` 対象とします。

## Git・ブランチ運用ルール

* `master`：公開・安定版の基準ブランチ（直接コミットしない）
* `develop`：機能統合用の開発ブランチ
* `feat/*`：1機能・1修正ごとの作業ブランチ
* **マージ方針**
  * `feat/*` → `develop`：**Squash and merge**
  * `develop` → `master`：**Merge commit**

## ローカル起動手順

順次追記予定です。