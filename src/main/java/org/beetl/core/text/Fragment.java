package org.beetl.core.text;

/**
 * Fragment 的实现基类
 */
public abstract class Fragment implements IFragment {

    private Status mStatus = Status.NORMAL;
    protected Source mSource;
    protected int mStartLine;
    protected int mEndLine;

    public Fragment(Source source) {
        mSource = source;
        this.markStartLine();
    }

    @Override
    public int getStartLine() {
        return mStartLine;
    }

    @Override
    public int getEndLine() {
        return mEndLine;
    }

    protected Fragment findNext() {
        Source source = mSource;
        if (source.isEof()) {
            return null;
        }
        if (source.isScriptStart()) {
            markEndLine();
            return new ScriptBlockFragment(source);
        } else if (source.isPlaceHolderStart()) {
            markEndLine();
            return new PlaceHolderFragment(source);
        } else if (source.isHtmlTagStart()) {
            markEndLine();
            return new HtmlTagStartFragment(source);
        } else if (source.isHtmlTagEnd()) {
            markEndLine();
            return new HtmlTagEndFragment(source);
        } else if (source.isCrStart()) {
            return new CRFragment(source);
        } else {
            markEndLine();
            return new TextFragment(source);
        }
    }

    protected void markStartLine() {
        mStartLine = mSource.curLine;
    }

    protected void markEndLine() {
        mEndLine = mSource.curLine;
    }

    @Override
    public Status getStatus() {
        return mStatus;
    }

    @Override
    public void setStatus(Status status) {
        mStatus = status;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " from " + this.mStartLine + " to " + this.mEndLine;
    }

}
