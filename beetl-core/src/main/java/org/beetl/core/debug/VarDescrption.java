package org.beetl.core.debug;

import org.beetl.core.statement.ASTNode;
import org.beetl.core.statement.IVarIndex;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class VarDescrption {

	public String varName;
	public int line;
	public Set<String> attrList = new HashSet<String>();
	public List<ASTNode> where = new ArrayList<ASTNode>();

	public String getVarName() {
		return varName;
	}

	public void setVarName(String varName) {
		this.varName = varName;
	}

	public Set<String> getAttrList() {
		return attrList;
	}

	public void setAttrList(Set<String> attrList) {
		this.attrList = attrList;
	}

	public int getLine() {
		return line;
	}

	public void setLine(int line) {
		this.line = line;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(attrList).append("\n");
		sb.append("where:");
		for (ASTNode w : where) {
			sb.append("索引：").append(((IVarIndex) w).getVarIndex()).append(",").append(w.token.line).append("行");
			sb.append(";");
		}
		sb.append("\n");
		return sb.toString();
	}

}
