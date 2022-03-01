package org.beetl.core.text;

public class CRFragment extends Fragment {
    char[] cr;

    public CRFragment(Source source) {
        super(source);
        int size = source.lastCrSize;
        cr = source.consumeAndGetCR(size);
    }

    @Override
    public StringBuilder getScript() {
        StringBuilder script = new StringBuilder();
        Integer varName = mSource.getParser().getRandomeTextVarName();
        script.append(TEXT_START).append(varName).append(RIGHT_END);
        script.append(cr);

        // 添加一个静态变量
        mSource.parser.getTextVars().put(varName, new String(cr));
        return script;
    }

    @Override
    public Fragment consumeAndReturnNext() {
        //回车算上一行内容
        this.mEndLine = this.mSource.curLine - 1;
        while (!mSource.isEof()) {
            if (mSource.isPlaceHolderStart()) {
                return new PlaceHolderFragment(mSource);
            } else if (mSource.isScriptStart()) {
                return new ScriptBlockFragment(mSource);
            } else if (mSource.isHtmlTagStart()) {
                return new HtmlTagStartFragment(mSource);
            } else if (mSource.isHtmlTagEnd()) {
                return new HtmlTagEndFragment(mSource);
            } else if (mSource.isCrStart()) {
                return new CRFragment(mSource);
            } else {
                return new TextFragment(mSource);
            }
        }
        return null;
    }

}
