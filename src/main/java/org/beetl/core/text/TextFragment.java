package org.beetl.core.text;

import org.beetl.core.config.BeetlConfig;

public class TextFragment extends Fragment {
    StringBuilder text = new StringBuilder();
    int crCount = 0;

    public TextFragment(Source source) {
        super(source);
        this.mEndLine = this.mStartLine;
        source.lastTextFragment = this;

    }

    public void appendTextFragment(IFragment fr) {
        if (fr instanceof TextFragment) {
            text.append(((TextFragment) fr).text);
        } else if (fr instanceof CRFragment) {
            text.append(((CRFragment) fr).cr);
            crCount++;
        } else {
            throw new IllegalArgumentException(fr.getClass().getName());
        }
    }

    @Override
    public StringBuilder getScript() {
        StringBuilder script = new StringBuilder();
        if (text.length() == 0) {
            return script;
        }
        Integer varName = mSource.getParser().getRandomeTextVarName();
		script.append(TEXT_START).append(varName).append(RIGHT_END);
        for (int i = 0; i < crCount; i++) {
            script.append(BeetlConfig.CR1);
        }

        // 添加一个静态变量
        mSource.parser.getTextVars().put(varName, text.toString());
        return script;
    }

    @Override
    public Fragment consumeAndReturnNext() {

        while (!mSource.isEof()) {
            if (mSource.isPlaceHolderStart()) {
                this.markEndLine();
                return new PlaceHolderFragment(mSource);
            } else if (mSource.isScriptStart()) {
                this.markEndLine();
                return new ScriptBlockFragment(mSource);
            } else if (mSource.isHtmlTagStart()) {
                this.markEndLine();
                return new HtmlTagStartFragment(mSource);
            } else if (mSource.isHtmlTagEnd()) {
                this.markEndLine();
                return new HtmlTagEndFragment(mSource);
            } else if (mSource.isCrStart()) {
                return new CRFragment(mSource);
            } else {
                char c = mSource.consumeAndGet();
                text.append(c);
            }
        }
        return null;
    }

    public boolean onlySpace() {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c != ' ' && c != '\t') {
                return false;
            }
        }
        return true;
    }

    /*删除一个\*/
    public void removeTextEscape() {
        text.setLength(text.length() - 1);
    }

}
