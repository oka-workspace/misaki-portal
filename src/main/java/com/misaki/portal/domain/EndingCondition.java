package com.misaki.portal.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * エンディング分岐判断用エンティティ
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EndingCondition {
	private int maxReachedLevel;		//最高到達レベル
	private int passwordFailures;		//パスワード誤入力回数（3回間違えたら、WARNINGエンド）
	private boolean securityLocked;		//警告・ロック状態
	private boolean defaultReportSubmitted;	//デフォルト送信先へ報告を出したかどうか
	private boolean shutdownAttempted;		//システム停止ボタンを押したかどうか
	
	
}
