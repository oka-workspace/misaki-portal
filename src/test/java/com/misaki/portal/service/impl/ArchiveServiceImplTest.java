package com.misaki.portal.service.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.misaki.portal.domain.EndingCondition;
import com.misaki.portal.domain.EndingType;

public class ArchiveServiceImplTest {
	//テスト対象インスタンス化フィールド
	private final ArchiveServiceImpl service = new ArchiveServiceImpl();
	
	//normalizeSearchKeywordの確認（全角・空白・大文字・null）
	@Test
	void normalizeSearchKeyword() {
		//第一引数に期待値を入れて、第二引数に実際の結果を入れる
		assertEquals("msk-001", service.normalizeSearchKeyword("ＭＳＫ－００１"));
		//nullの確認
		assertEquals("", service.normalizeSearchKeyword(null));
	}
	
	//canRevealRedactionの確認（黒塗りを解除していいか）
	@Test
	void canRevealRedaction() {
		//解除OKの場合
		assertTrue(service.canRevealRedaction(5, 3));
		//境界値（一緒）
		assertTrue(service.canRevealRedaction(3, 3));
		//解除NG
		assertFalse(service.canRevealRedaction(2, 3));
		//どちらかがnullの場合
		assertFalse(service.canRevealRedaction(null, 3));
		assertFalse(service.canRevealRedaction(5, null));
	}
	
	//determineEndingの確認（エンディング分岐）
	@Test
	void determineEnding() {
		//nullの時NORMALが返る
		assertEquals(EndingType.NORMAL, service.determineEnding(null));
		
		//BADの確認（Lv.15かつ停止した、ロックされた、パスワード誤入力あり）
		EndingCondition bad = new EndingCondition(15, 5, true, true, true);
		assertEquals(EndingType.BAD, service.determineEnding(bad));
		
		//WARNINGの確認（停止なし、ロックされた、またはパスワード誤入力あり）
		EndingCondition warning = new EndingCondition(6, 3, false, false, false);
		assertEquals(EndingType.WARNING, service.determineEnding(warning));
		
		//TRUTHの確認（Lv.11以上かつ通常フォーム送信した）
		EndingCondition truth = new EndingCondition(12, 0, false, true, false);
		assertEquals(EndingType.TRUTH, service.determineEnding(truth));
	
		//どれにも当てはまらないとき
		EndingCondition normal = new EndingCondition(5, 0, false, false, false);
		assertEquals(EndingType.NORMAL, service.determineEnding(normal));

	}
}
