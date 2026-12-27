package com.misaki.portal.service.impl;

import java.text.Normalizer;

import org.springframework.stereotype.Service;

import com.misaki.portal.domain.EndingCondition;
import com.misaki.portal.domain.EndingType;
import com.misaki.portal.service.ArchiveService;

/*
 * Service層実装クラス
 */
@Service
public class ArchiveServiceImpl implements ArchiveService {

	//検索正規化メソッド
	@Override
	public String normalizeSearchKeyword(String rawKeyword) {
		//入力が空かチェックする
		if (rawKeyword == null) {
			return "";
		}
		//全角スペースを半角スペースに変換する
		String result = rawKeyword;
		result = result.replace("　", " ");
		//全角英数字を半角に揃える
		result = Normalizer.normalize(result, Normalizer.Form.NFKC);
		//前後の余計な空白を削る
		result = result.trim();
		//アルファベットを小文字に揃える
		result = result.toLowerCase();
		//整えた検索入力文字を返す
		return result;
	}

	//黒塗り解除判定
	@Override
	public boolean canRevealRedaction(Integer currentLevel, Integer clearanceLevel) {
		//どちらかがnullなら黒塗り（false）
		if (currentLevel == null || clearanceLevel == null) {
			return false;
		}
		//プレイヤーの現在レベルが文書のレベル以上なら黒塗り解除（true）
		return currentLevel >= clearanceLevel;
	}

	//エンディング分岐
	@Override
	public EndingType determineEnding(EndingCondition condition) {
		//conditionがnullなら"NORMAL"を返す
		if (condition == null) {
			return EndingType.NORMAL;
		}
		//"BAD"の判定（Lv.15以上かつ停止ボタンを押した）
		if (condition.getMaxReachedLevel() >= 15 && 
				condition.isShutdownAttempted()) {
			return EndingType.BAD;
		}
		//"WARNING"の判定（ロック中または、パスワード誤入力３回以上）
		if (condition.isSecurityLocked() || 
				condition.getPasswordFailures() >= 3) {
			return EndingType.WARNING;
		}
		//"TRUTH"の判定（Lv.11以上かつ通常フォーム送信済み）
		if (condition.getMaxReachedLevel() >= 11 &&
				condition.isDefaultReportSubmitted()) {
			return EndingType.TRUTH;
		}
		//すべてに当てはまらなければ"NORMAL"を返す
		return EndingType.NORMAL;
		
	}



}
