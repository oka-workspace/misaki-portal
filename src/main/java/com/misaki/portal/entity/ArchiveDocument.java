package com.misaki.portal.entity;

import java.time.LocalDateTime;

import lombok.Data;

/*
 * archive_documents テーブルの1行を表すエンティティ
 */

@Data
public class ArchiveDocument {
	//フィールド
	private Long id;		//主キー
	private String docCode;	//文書コード
	private String title;	//文書タイトル
	private Integer clearanceLevel;		//閲覧に必要な機密レベル（初期値は１）
	private String bodyText;			//文書本文(黒塗り解除後)
	private String redactedBodyText;	//黒塗り状態文書本文（NOT NULL 制約なし）
	private LocalDateTime createdAt;	//作成日時(TIMESTAMP対応)
}
