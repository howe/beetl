/*
 [The "BSD license"]
 Copyright (c) 2011-2019  闲大赋 (李家智)
 All rights reserved.

 Redistribution and use in source and binary forms, with or without
 modification, are permitted provided that the following conditions
 are met:
 1. Redistributions of source code must retain the above copyright
     notice, this list of conditions and the following disclaimer.
 2. Redistributions in binary form must reproduce the above copyright
     notice, this list of conditions and the following disclaimer in the
     documentation and/or other materials provided with the distribution.
 3. The name of the author may not be used to endorse or promote products
     derived from this software without specific prior written permission.

 THIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR
 IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,
 INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT
 NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF
 THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package org.beetl.core;

import org.beetl.core.config.BeetlConfig;
import org.beetl.core.log.Log;

import java.util.*;

/**
 * 用于解析htmltag，转化成宏调用
 *
 * @author xiandafu
 */
class HtmlTagParser {

    /** DEBUG flag */
    private static final boolean DEBUG = BeetlConfig.DEBUG;
    /** Log TAG */
    private static final String TAG = "HTMLTagParser";

    /** 结束标签 > */
    private static final char END_TAG = '>';
    /** 结束标签 /> */
    private static final char[] END_TAGS = new char[]{'/', '>'};
    /** crKey 的初始容量 */
    private static final int DEFAULT_CR_KEY_INITIAL_CAPACITY = 1;

    /** 解析过程中的状态，true表示解析成功，false表示解析失败 */
    boolean parseSuccess = true;
    /** 是否开始标签 */
    boolean beginTag;
    /** 是否空标签 */
    boolean emptyTag = false;
    /** 标签名称 */
    String tagName = null;
    /** 输入的字符数组 */
    char[] inputChars;
    /** 输入的字符数组的索引 */
    int index = 0;
    /** 扩展 */
    Map<String, String> expMap = new LinkedHashMap<>();
    /** 引号 */
    Map<String, Character> quotMap = new LinkedHashMap<>();
    /** 支持换行，记录属性后是否有换行 */
    List<String> crKey = new ArrayList<>(DEFAULT_CR_KEY_INITIAL_CAPACITY);
    /** 记录了所有的转化后的属性名字和原来的html标签属性名字 */
    Map<String, String> htmlAttributeNameMap = new HashMap<>();
    /** 是否有变量绑定 */
    boolean hasVarBinding = false;
    /** 绑定的变量的字符串表示 */
    String varBidingStr = null;

    /** token 起始索引 */
    int tokenBeginIndex;
    /** token 结束索引 */
    int tokenEndIndex;
    String lastKey = null;
    /** 默认是"var" */
    String bindingAttr;

    /**
     * 构造方法
     *
     * @param inputChars
     * @param index
     * @param bindingAttr 绑定属性
     * @param beginTag    是否开始标签
     */
    public HtmlTagParser(char[] inputChars, int index, String bindingAttr, boolean beginTag) {
        this.inputChars = inputChars;
        this.bindingAttr = bindingAttr;
        this.index = index;
        this.beginTag = beginTag;
        this.tokenBeginIndex = index;
        this.tokenEndIndex = index;
    }

    /**
     * 解析HTML标签
     */
    public void parse() {
        if (beginTag) {
            parseBeginTag();
        } else {
            parseEndTag();
        }
    }

    /**
     * 解析开始标签
     */
    private void parseBeginTag() {
        findTagName();

        findAttrs();
        findBindingFlag();
        if (parseSuccess) {
            findVars();
        }

        endTag();

    }

    /**
     * 查找标签名称
     */
    private void findTagName() {
        idToken();
        if (!parseSuccess) {
            throw new RuntimeException("非法标签名");
        }
        StringBuilder tagSb = new StringBuilder();
        tagSb.append(this.convertAttr(this.newSubTokenString()));
        this.tokenConsume();
        while (match(':')) {
            this.tokenMove(1);
            idToken();
            if (!parseSuccess) {
                throw new RuntimeException("非法标签名");
            }

            tagSb.append(":").append(this.newSubTokenString());

            this.tokenConsume();
        }

        this.tagName = tagSb.toString();
    }

    /**
     * 从输入的字符数组中匹配输入字符是否与当前字符相同
     *
     * @param key 待匹配的字符
     * @return true表示匹配，false表示不匹配
     */
    public boolean match(char key) {
        return inputChars[index] == key;
    }

    /**
     * 匹配当前字符是否为换行符
     *
     * @return true表示是换行符，false表示不是换行符
     */
    protected boolean matchCR() {
        return index < inputChars.length && (inputChars[index] == '\r' || inputChars[index] == '\n');
    }

    /**
     * 从输入字符数组中的当前位置开始，匹配一系列字符
     *
     * @param expected 期望的字符数组
     * @return 全部匹配返回true，否则返回false
     */
    public boolean match(char[] expected) {
        int i = 0;
        while (index + i < inputChars.length && i < expected.length) {
            if (inputChars[index + i] != expected[i]) {
                return false;
            }
            i++;
        }
        return i == expected.length;
    }

    protected void findAttrs() {
        findAttr();
        while (parseSuccess) {
            if (match(' ') || matchCR()) {
                findAttr();
            } else {
                return;
            }

        }
        tokenRecover();
    }

    protected void findAttr() {
        boolean findCR = this.stripSpaceAndCR();
        idToken();
        if (!parseSuccess) {
            return;
        }

        String colName = this.newSubTokenString();
        lastKey = convertAttr(colName);
        this.htmlAttributeNameMap.put(lastKey, colName);
        this.tokenConsume();
        this.stripSpace();
        if (match('=')) {
            this.tokenMove(1);
            boolean isSingleQuat = strToken();
            String value = this.newSubTokenString();
            this.tokenConsume();
            this.tokenMove(1);
            if (lastKey.equals(this.bindingAttr)) {
                this.hasVarBinding = true;
                this.varBidingStr = value;
                return;
            }
            this.quotMap.put(lastKey, isSingleQuat ? '\'' : '\"');
            this.expMap.put(lastKey, value);
            if (findCR) {
                this.crKey.add(lastKey);
            }
        } else {
            throw new RuntimeException("没有找到属性");
        }

    }

    /**
     * 将带有-符号的属性去掉，换成下一个字母为大写
     */
    private String convertAttr(String attr) {
        char[] cs = attr.toCharArray();
        StringBuilder sb = new StringBuilder(cs.length);
        boolean upper = false;
        for (char c : cs) {
            if (upper) {
                if (c == '-') {
                    continue;
                }
                sb.append(Character.toUpperCase(c));
                upper = false;
            } else {
                if (c == '-') {
                    upper = true;
                } else {
                    sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    protected void findBindingFlag() {
        this.stripSpace();
        if (!this.match(';')) {
            parseSuccess = false;
            return;
        }
        this.tokenMove(1);
        this.hasVarBinding = true;
    }

    protected void findVars() {
        this.stripSpace();
        this.idToken();
        StringBuilder sb = new StringBuilder();
        while (parseSuccess) {
            sb.append(this.newSubTokenString());
            this.tokenConsume();
            this.stripSpace();
            if (match(',')) {

                this.tokenMove(1);
                this.stripSpace();
                this.idToken();
                sb.append(",");
            } else {

                break;
            }

        }
        this.tokenConsume();
        if (sb.length() != 0) {
            sb.setLength(sb.length());
            varBidingStr = sb.toString();
        }

    }

    protected void endTag() {
        this.stripSpace();
        if (match(END_TAG)) {
            this.tokenMove(1);
            this.emptyTag = false;
        } else if (this.match(END_TAGS)) {
            this.emptyTag = true;
            this.tokenMove(2);
        } else {
            char illegal = inputChars[index];
            throw new RuntimeException((illegal == '\r' || illegal == '\n')
                    ? "标签未正确结束:" + this.tagName + ",碰到换行符号"
                    : "标签未正确结束:" + this.tagName + ",碰到非法符号'" + inputChars[index] + "'");
        }
    }

    protected boolean strToken() {
        this.stripSpace();
        if (match('\'')) {
            this.tokenMove(1);
            this.findOneChar('\'');

            if (!parseSuccess) {
                throw new RuntimeException("错误的属性，缺少'");
            }

            return true;

        } else if (match('\"')) {
            this.tokenMove(1);
            this.findOneChar('\"');
            if (!parseSuccess) {
                throw new RuntimeException("错误的属性,缺少'");
            }

            return false;
        } else {
            throw new RuntimeException("属性必须使用双引号或者单引号");
        }

    }

    protected void idToken() {

        if (tokenBeginIndex > inputChars.length) {
            throw new RuntimeException("解析错");
        }

        char c = inputChars[tokenBeginIndex];

        if (this.isIdentifier(c)) {
            int i = 1;
            while (tokenBeginIndex < inputChars.length) {
                c = inputChars[tokenBeginIndex + i];

                if (isIdentifier(c) || isDigit(c)) {
                    i++;
                } else {
                    break;
                }

            }

            tokenForword(i);

        } else {
            parseSuccess = false;
        }

    }

    protected boolean stripSpaceAndCR() {
        tokenBeginIndex = index;
        int i = 0;
        boolean findCR = false;

        while (tokenBeginIndex < inputChars.length) {
            char c = inputChars[tokenBeginIndex + i];

            if (c == ' ' || c == '\t') {
                i++;
            } else if (c == '\n' || c == '\r') {
                i++;
                findCR = true;
            } else {
                break;
            }

        }
        tokenBeginIndex = tokenBeginIndex + i;
        tokenEndIndex = tokenBeginIndex;
        index = tokenEndIndex;
        return findCR;
    }

    protected void stripSpace() {
        tokenBeginIndex = index;
        int i = 0;
        while (tokenBeginIndex < inputChars.length) {
            char c = inputChars[tokenBeginIndex + i];

            if (c == ' ' || c == '\t' || c == '\n' || c == '\r') {
                i++;
            } else {
                break;
            }

        }
        tokenBeginIndex = tokenBeginIndex + i;
        tokenEndIndex = tokenBeginIndex;
        index = tokenEndIndex;
    }

    /**
     * 前移token指针
     */
    protected void tokenForword(int forward) {
        tokenEndIndex = tokenBeginIndex + forward;
    }

    /**
     * token指针生效
     */
    protected void tokenConsume() {
        index = tokenEndIndex;
        tokenBeginIndex = tokenEndIndex;
        parseSuccess = true;
    }

    /**
     * token指针前移后生效
     */
    protected void tokenRecover() {
        tokenEndIndex = tokenBeginIndex = index;
    }

    /**
     * 索引前移
     */
    protected void tokenMove(int i) {
        index = index + i;
        tokenBeginIndex = tokenEndIndex = index;
        parseSuccess = true;
    }

    protected String newSubTokenString() {
        return new String(inputChars, tokenBeginIndex, tokenEndIndex - tokenBeginIndex);
    }

    protected void findOneChar(char c) {
        int i = 0;
        while ((this.tokenBeginIndex + i) < this.inputChars.length) {
            char ch = this.inputChars[this.tokenBeginIndex + i];

            if (ch != c) {
                i++;
                if (ch == '\n' || ch == '\r') {
                    parseSuccess = false;
                    this.tokenRecover();
                    return;
                }
            } else {
                this.tokenForword(i);
                return;
            }

        }
        parseSuccess = false;
        this.tokenRecover();

    }

    private void parseEndTag() {
        this.findTagName();
        if (match('>')) {
            tokenMove(1);
        } else {
            throw new RuntimeException(this.tagName + "结束标签格式错误");
        }
    }

    /**
     * 判断是否是id joelli
     */
    private boolean isIdentifier(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' | c == '-';
    }

    public String getHtmlColMapAsString() {
        if (this.htmlAttributeNameMap.isEmpty()) {
            return "$cols:{}";
        }
        StringBuilder sb = new StringBuilder("$cols:{");
        String sep = "";
        for (Map.Entry<String, String> entry : this.htmlAttributeNameMap.entrySet()) {
            String varName = entry.getKey();
            String colName = entry.getValue();
            sb.append(sep).append("'").append(varName).append("':'").append(colName).append("'");
            sep = ",";
        }
        sb.append('}');
        return sb.toString();
    }

    private boolean isDigit(char c) {
        return c > '0' && c < '9';
    }

    public boolean isEmptyTag() {
        return emptyTag;
    }

    public int getIndex() {
        return index;
    }

    public String getTagName() {
        return tagName;
    }

    public Map<String, String> getExpMap() {
        return expMap;
    }

    public Map<String, Character> getQuotMap() {
        return this.quotMap;
    }

    public void setExpMap(Map<String, String> expMap) {
        this.expMap = expMap;
    }

    public static void main(String[] args) {
        String input = "<#bbsListTag  >hello ${a}</#bbsListTag>";
        HtmlTagParser htmltag = new HtmlTagParser(input.toCharArray(), 2, "var", true);
        htmltag.parse();
        Log.i(TAG, htmltag.getTagName());
        Log.i(TAG, htmltag.getExpMap().toString());
        Log.i(TAG, "" + htmltag.isEmptyTag());
        Log.i(TAG, "" + htmltag.hasVarBinding);
        Log.i(TAG, htmltag.varBidingStr);
        Log.i(TAG, htmltag.htmlAttributeNameMap.toString());
        Log.i(TAG, htmltag.getHtmlColMapAsString());

    }
}
