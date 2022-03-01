package org.beetl.ext.tag.htmltag;

import java.util.ArrayList;
import java.util.List;

// 记录一行出现的控制语句，占位符号，以及用于格式化的空格，tab符号
class LineStatus {
    // 当前行非空格（包括tab）符号 个数
    private int textCount = 0;
    // 当前行控制语句个数
    private int statementCount = 0;
    // 当前行占位符号个数
    private int holderCount = 0;
    // 当前行用于格式化的空格（包括tab）所在sb的索引位置
    private List<Integer> startTextIndexList = new ArrayList<>();
    private List<Integer> endTextIndexList = new ArrayList<>();
    private int lineCount;

    public boolean onlyStatment() {
        // //如果包含普通文本，占位符
        // if ((textCount > 0 && startTextIndexList.size() != textCount) ||
        // holderCount > 0)
        // {
        // return false;
        // }
        // else
        // {
        // //如果有空格，没有控制语句
        // if (this.getSpaceCount() > 0 && this.statementCount == 0)
        // {
        // return false;
        // }
        //
        // return true;
        // }

        return this.statementCount != 0 && holderCount == 0;

    }

    /* 本行是否只有文本 */
    public boolean onlyText() {
        return holderCount == 0 && this.statementCount == 0;
    }

    public void addTextCount() {
        this.textCount++;
    }

    public void addHolderCount() {
        this.holderCount++;
    }

    // 表示改行有statment
    public void setStatment() {
        this.statementCount = 1;
    }

    public void addSpaceText(int start, int end) {
        startTextIndexList.add(start);
        endTextIndexList.add(end);
    }

    public int getSpaceTextStart(int i) {
        return startTextIndexList.get(i);
    }

    public int getSpaceTextEnd(int i) {
        return this.endTextIndexList.get(i);
    }

    public int getSpaceCount() {
        return this.startTextIndexList.size();
    }

    public int getTextCount() {
        return textCount;
    }

    public void reset() {
        textCount = 0;
        statementCount = 0;
        holderCount = 0;
        startTextIndexList.clear();
        endTextIndexList.clear();
    }

}
