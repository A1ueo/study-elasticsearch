package com.study.es.board;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Document(indexName = "board")
@Setting(settingPath = "/static/es/korean-setting.json")
public class BoardDocument {
	@Id
	@Field(type = FieldType.Long)
	private Long boardNo;
	@Field(type = FieldType.Text, analyzer = "korean")
	private String title;
	@Field(type = FieldType.Text, analyzer = "korean")
	private String content;
	@Field(type = FieldType.Keyword)
	private String writer;
	@Field(type = FieldType.Date, format = DateFormat.date_hour_minute_second_millis)
	private LocalDateTime updateDate;
}
