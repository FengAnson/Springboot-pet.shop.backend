package com.swykc.psw.model;

import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
public class PageVo<T> {
    private List<T> records;
    private long total;
    private int pageSize;
    private int pageNum;
    private boolean hasNext;

    public static <T> PageVo<T> from(Page<T> page) {
        PageVo<T> pageVo = new PageVo<>();
        pageVo.setRecords(page.getContent());
        pageVo.setTotal(page.getTotalElements());
        pageVo.setPageSize(page.getSize());
        pageVo.setPageNum(page.getNumber());
        pageVo.setHasNext(!page.isLast());
        return pageVo;
    }
}
