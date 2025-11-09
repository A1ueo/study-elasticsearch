package com.study.es.board;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface BoardDocumentRepository extends ElasticsearchRepository<BoardDocument, Long> {

	@Query("{\"multi_match\": {\"query\": \"?0\", \"fields\": [\"title\", \"content\"]}}")
	Page<BoardDocument> findByKeyword(String keyword, Pageable pageable);
	Page<BoardDocument> findByTitle(String keyword, Pageable pageable);
	Page<BoardDocument> findByContent(String keyword, Pageable pageable);
	Page<BoardDocument> findByWriter(String keyword, Pageable pageable);
}
