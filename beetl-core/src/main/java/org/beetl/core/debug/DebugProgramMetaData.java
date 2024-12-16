package org.beetl.core.debug;

import org.beetl.core.statement.ProgramMetaData;
import org.beetl.core.statement.Statement;

import java.util.HashMap;
import java.util.Map;

public class DebugProgramMetaData extends ProgramMetaData {
	public Map<Integer, Map<Statement,String>> debugInfo = new HashMap<>();
	public Map<Statement,Integer> blockRange = new HashMap<>();
	public Map<Statement,BlockEnvContext> blockStatementMap = new HashMap<>();
}
