package com.blog.payloads;

import java.util.List;

public class PostResponse {

	
	private List<PostDto> content;
	private Integer PageNumber;
	private Integer PageSize;
	private long TotalElement;
	private Integer TotalPages;
	private boolean LastPages;
	public List<PostDto> getContent() {
		return content;
	}
	public void setContent(List<PostDto> content) {
		this.content = content;
	}
	public Integer getPageNumber() {
		return PageNumber;
	}
	public void setPageNumber(Integer pageNumber) {
		PageNumber = pageNumber;
	}
	public Integer getPageSize() {
		return PageSize;
	}
	public void setPageSize(Integer pageSize) {
		PageSize = pageSize;
	}
	public long getTotalElement() {
		return TotalElement;
	}
	public void setTotalElement(long totalElement) {
		TotalElement = totalElement;
	}
	public Integer getTotalPages() {
		return TotalPages;
	}
	public void setTotalPages(Integer totalPages) {
		TotalPages = totalPages;
	}
	public boolean getLastPages() {
		return LastPages;
	}
	public void setLastPages(boolean b) {
		LastPages = b;
	}
	public PostResponse(List<PostDto> content, Integer pageNumber, Integer pageSize, long totalElement,
			Integer totalPages, boolean lastPages) {
		super();
		this.content = content;
		PageNumber = pageNumber;
		PageSize = pageSize;
		TotalElement = totalElement;
		TotalPages = totalPages;
		LastPages = lastPages;
	}
	public PostResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "PostResponse [content=" + content + ", PageNumber=" + PageNumber + ", PageSize=" + PageSize
				+ ", TotalElement=" + TotalElement + ", TotalPages=" + TotalPages + ", LastPages=" + LastPages + "]";
	}
	


	
	
}
