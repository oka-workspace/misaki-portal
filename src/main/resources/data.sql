-- 初期検証用サンプルデータ
INSERT INTO archive_documents (
    doc_code,
    title,
    clearance_level,
    body_text,
    redacted_body_text
)
VALUES
    ('MSK-001', '美咲市役所 広報アーカイブ案内', 1, '市民向け公開資料。第1章の調査記録を含む。', '市民向け公開資料。████の記録。'),
    ('MSK-012', '旧庁舎地下水道 点検報告書', 3, '立ち入り禁止区画の記録。鍵の所在は宿直室。', '████区画の記録。鍵の所在は████。'),
    ('MSK-040', '住民票異動 特別処理メモ', 5, '機密扱い。黒塗り解除で氏名が開示される。', '機密扱い。██████████。')
ON DUPLICATE KEY UPDATE
    title = VALUES(title),
    clearance_level = VALUES(clearance_level),
    body_text = VALUES(body_text),
    redacted_body_text = VALUES(redacted_body_text);