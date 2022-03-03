package org.beetl.core.text;

import org.beetl.core.config.BeetlConfig;

public abstract class ScriptFragment extends BeetlFragment {

    public ScriptFragment(Source source) {
        super(source);
    }

    public void appendCr() {
        script.append(BeetlConfig.CR1);
    }

}
