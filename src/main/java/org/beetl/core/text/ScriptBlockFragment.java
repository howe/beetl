package org.beetl.core.text;

public class ScriptBlockFragment extends ScriptFragment {


	boolean isMatchFirst;
    public ScriptBlockFragment(Source source) {
        super(source);
        this.source = source;
        this.isMatchFirst = source.getSd().isMatchFirstGroup;
    }

    @Override
    public StringBuilder getScript() {
		if(source.parser.textParserListener!=null){
			script = source.parser.textParserListener.getScript(script,this);
		}
    	return script;
    }

    @Override
    public Fragment consumeAndReturnNext() {
        while (!source.isEof()&&!source.isScriptEnd(script)) {
        	script.append(source.consumeAndGet());
        }
        this.setEndLine();
        if (source.isEof()) {
            return null;
        }
        return this.findNext();

    }
    
	public void appendCr() {
		script.append(TextParser.cr1);
		
	}

	public boolean isMatchFirst() {
		return isMatchFirst;
	}
}
