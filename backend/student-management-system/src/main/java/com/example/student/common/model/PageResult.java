package com.example.student.common.model;

import java.util.List;

/**
 * 分页响应结果类
 */
public class PageResult<T> {
    /**
     * 数据列表
     */
    private List<T> list;
    /**
     * 当前页码
     */
    private int page;
    /**
     * 每页大小
     */
    private int pageSize;
    /**
     * 总条数
     */
    private long total;
    /**
     * 总页数
     */
    private int totalPages;

    // 构造器
    public PageResult() {
    }

    public PageResult(List<T> list, int page, int pageSize, long total, int totalPages) {
        this.list = list;
        this.page = page;
        this.pageSize = pageSize;
        this.total = total;
        this.totalPages = totalPages;
    }

    /**
     * 构建分页响应结果
     * @param list 数据列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param total 总条数
     * @param <T> 数据类型
     * @return 分页响应结果
     */
    public static <T> PageResult<T> build(List<T> list, int page, int pageSize, long total) {
        int totalPages = (int) Math.ceil((double) total / pageSize);
        return new PageResult<T>(list, page, pageSize, total, totalPages);
    }

    /**
     * 构建分页响应结果
     * @param list 数据列表
     * @param page 当前页码
     * @param pageSize 每页大小
     * @param total 总条数
     * @param <T> 数据类型
     * @return 统一响应结果
     */
    public static <T> ResponseResult<PageResult<T>> success(List<T> list, int page, int pageSize, long total) {
        PageResult<T> pageResult = build(list, page, pageSize, total);
        return ResponseResult.success(pageResult);
    }

    // Getter and Setter methods
    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }
}
