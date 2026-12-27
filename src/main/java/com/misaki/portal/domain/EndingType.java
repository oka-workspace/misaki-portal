package com.misaki.portal.domain;

public enum EndingType {
	//エンディング分岐4段階
	NORMAL, 		//真相を知らずに業務を終える結末
	WARNING, 		//誤入力や違反で閉め出される結末
	TRUTH, 			//深い真相を知ったうえで内部送信してしまう結末
	BAD;			//最深部で停止や改変を試み、記録に組み込まれる結末
}
