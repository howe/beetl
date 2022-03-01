package org.beetl.core.text;

import org.beetl.core.util.TextUtils;

public abstract class ScriptFragment extends BeetlFragment {

    public ScriptFragment(Source source) {
        super(source);
    }

    public void appendCr() {
        script.append(TextUtils.CR1);
    }

}
