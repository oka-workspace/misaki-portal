package com.misaki.portal.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.misaki.portal.entity.ArchiveDocument;

/*
 * マッパークラス
 */

@Mapper
public interface ArchiveMapper {
	//全件取得
	List<ArchiveDocument> findAll();
	
	//文書コード（doc_code）一致で1件取得
	ArchiveDocument findByDocCode(@Param("docCode") String docCode);
	
	//タイトルまたは本文にキーワードを含む文書を取得
	List<ArchiveDocument> searchByKeyword(@Param("keyword") String keyword);
}
