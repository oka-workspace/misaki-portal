# misaki-portal（美咲市役所公式ポータル）

架空の市役所ポータルサイトを模した、体験型モキュメンタリーホラーゲームの文書管理・閲覧システムです。
アーカイブ文書の検索、到達レベルに応じた黒塗り解除判定、4エンディング分岐などを Spring Boot ベースで構築中です。

## 現在の開発状況（2026年12月時点）

- **完了・統合済み（`develop` 反映済み）**
  - ドメイン・エンティティ・データアクセス基盤（`EndingCondition`、`EndingType`、`ArchiveDocument`、`ArchiveMapper`、`ArchiveMapper.xml`）
  - サービス層のコアロジック（`normalizeSearchKeyword`、`canRevealRedaction`、`determineEnding`）
  - `ArchiveServiceImplTest` による単体テスト（全3テストケース通過：実行 3/3、エラー 0、失敗 0）
  - 自宅PC環境での Spring Boot アプリケーション起動確認
- **進行中・今後実装予定**
  - Webコントローラー層および画面テンプレート（Thymeleaf）の接続・画面実装
  - `schema.sql` / `data.sql` の整備と全60文書・Lv.0〜15データの拡充
  - セッション（`HttpSession`）連携による進行度管理とエンディング画面遷移
  - フロントエンド拡張（React 連携は将来検討）

## 仕様・設計の前提

- **実装方針**：Spring Boot / MyBatis / MySQL で構築します。
- **仕様統合**：ID採番・章立ては確定版ベース、検索・黒塗り解禁ロジックは改訂版ベースで統合管理します（全60文書・Lv.0〜15・4エンディング）。

## 使用技術

- **言語 / フレームワーク**：Java 21 / Spring Boot 4.1.4 / Gradle
- **DB / O/Rマッパー**：MySQL / MyBatis
- **テスト**：JUnit（Eclipse 上は JUnit 6 ランナーで実行確認）
- **その他**：Thymeleaf / Validation / Lombok / React（予定）

## 主なパッケージ構成（抜粋）

- `com.misaki.portal.domain`：`EndingCondition`、`EndingType`
- `com.misaki.portal.entity`：`ArchiveDocument`
- `com.misaki.portal.mapper`：`ArchiveMapper`（対応XML：`src/main/resources/mapper/ArchiveMapper.xml`）
- `com.misaki.portal.service` / `impl`：`ArchiveService`、`ArchiveServiceImpl`
- `src/test/java/com/misaki/portal/service/impl`：`ArchiveServiceImplTest`

## 設計・コーディング・テスト方針

- `if` / `for` と `null` チェックを基本とした実装から始め、可読性や構造化は段階的に改善します。
- DBスキーマ（`schema.sql`）と初期データ（`data.sql`）はリポジトリ内で管理し、再現性を担保します。
- テストは検索正規化・黒塗り解除判定・エンディング分岐などのコアロジックを中心に書き、カバレッジ目安は50%程度とします。
- DB接続情報・パスワード等の機密情報（`application-local.yml`）は `.gitignore` 対象とします。

## 開発環境の役割分担

- **自宅PC**：MySQL（`misaki_portal_db`）接続・DBeaver操作・起動確認を担当（`application-local.yml` 配置）。
- **訓練校PC**：DB非接続でコード編集・仕様整理・ドキュメント更新・PR作成を担当（`application-local.yml` 不要）。

## Git・ブランチ運用ルール

- `master`：公開・安定版の基準ブランチ（直接コミットしない）
- `develop`：機能統合用の開発ブランチ
- `feat/*` / `chore/*`：1機能・1修正ごとの作業ブランチ
- **マージ方針**
  - 作業ブランチ → `develop`：**Squash and merge**
  - `develop` → `master`：**Merge commit**
- **コミットメッセージ**：プレフィックス英語・本文日本語（例：`chore: schema.sqlを同期しREADMEに運用方針を追記`）
- **PR Description**：概要・変更内容・テスト/動作確認（`README.md` 反映有無を含む）の3点を明記します。

## ローカル起動手順

1. `src/main/resources/application-local.yml` にローカルDB接続情報を配置します（Git管理外）。
2. Gradle / IDE から `local` プロファイルを有効にして `MisakiPortalApplication` を起動します。
3. 必要に応じて `ArchiveServiceImplTest` を実行し、コアロジックのテスト通過を確認します。