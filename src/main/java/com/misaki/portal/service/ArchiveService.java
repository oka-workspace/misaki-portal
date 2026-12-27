package com.misaki.portal.service;

import com.misaki.portal.domain.EndingCondition;
import com.misaki.portal.domain.EndingType;

public interface ArchiveService {
	//検索正規化メソッド
	String normalizeSearchKeyword(String rawKeyword);
	
	//黒塗り解除判定(現在のレベルと文書の必要レベルを比較)
	boolean canRevealRedaction(Integer currentLevel, Integer clearanceLevel);
	
	//エンディング分岐
	EndingType determineEnding(EndingCondition condition);
}
