package com.hcn.autouserguide;

public class TocItem {
    private final String title;
    private final int    pageIdx;   // 从 0 开始
    private final int    level;     // 层级，用于缩进

    public TocItem(String title, int pageIdx, int level) {
        this.title = title;
        this.pageIdx = pageIdx;
        this.level = level;
    }
    public String getTitle()  { return title; }
    public int    getPageIdx(){ return pageIdx; }
    public int    getLevel()  { return level; }
}
