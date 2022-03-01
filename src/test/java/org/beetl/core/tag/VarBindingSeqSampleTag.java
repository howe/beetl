package org.beetl.core.tag;

import org.beetl.core.User;
import org.beetl.core.impl.tag.GeneralVarTagBinding;

public class VarBindingSeqSampleTag extends GeneralVarTagBinding
{

	@Override
	public void render()
	{
		this.binds("abc", new User("lijz"));
		this.doBodyRender();

	}

}
