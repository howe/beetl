package org.beetl.core.text;

import org.beetl.core.config.BeetlConfig;

public class ScriptBlockFragment extends ScriptFragment {

    public ScriptBlockFragment(Source source) {
        super(source);
        this.mSource = source;
    }

    @Override
    public StringBuilder getScript() {
        return script;
    }

    @Override
    public Fragment consumeAndReturnNext() {
        while (!mSource.isEof() && !mSource.isScriptEnd(script)) {
            script.append(mSource.consumeAndGet());
        }
        this.markEndLine();
        return mSource.isEof() ? null : this.findNext();
    }

    public void appendCr() {
        script.append(BeetlConfig.CR1);

    }

}
