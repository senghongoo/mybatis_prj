package kr.co.sist.board;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class RangeDTO {

	private int startNum, endNum;
	private int totalPage = 0;
	private int currentPage = 1;
	private String field, fieldStr, keyword, url;

	public String getFieldStr() {
		String[] fieldTitle = { "title", "content", "id" };
		int tempField = Integer.parseInt(field);

		if (!(tempField > 0 && tempField < 4)) { // 1~3 사이가 아닌 경우
			tempField = 1;
		} // end if

		fieldStr = fieldTitle[Integer.parseInt(field) - 1];

		return fieldStr;
	}// getFieldStr

}// class
