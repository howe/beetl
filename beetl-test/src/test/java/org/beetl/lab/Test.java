package org.beetl.lab;

import jodd.bean.BeanUtil;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.beetl.core.*;
import org.beetl.core.config.BeetlConfig;
import org.beetl.core.debug.*;
import org.beetl.core.engine.DefaultTemplateEngine;
import org.beetl.core.engine.GrammarCreator;
import org.beetl.core.exception.BeetlException;
import org.beetl.core.exception.ErrorInfo;
import org.beetl.core.parser.BeetlParser;
import org.beetl.core.resource.ClasspathResourceLoader;
import org.beetl.core.resource.StringTemplateResourceLoader;
import org.beetl.core.script.BeetlScriptEngine;
import org.beetl.core.statement.*;


import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.SimpleBindings;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 用于不写单元测试，快速测试
 * @author xiandafu
 */
class Test {

    /** DEBUG flag */
    private static final boolean DEBUG = BeetlConfig.DEBUG;
    /** Log TAG */
    private static final String TAG = "org.beetl.core.lab.Test";

    public static void main(String[] args) throws Exception {
		beetlTest();

    }

	public static void beetlTest() throws  Exception{
		Configuration conf = Configuration.defaultConfiguration();
		conf.setEngine(SQLEngine.class.getName());
		GroupTemplate gt = new GroupTemplate(conf);
		gt.registerFormat("and", new Format() {
			@Override
			public Object format(Object data, String pattern) {
				if(data==null){
					return "";
				}
				return "and "+ data;
			}
		});
		StringTemplateResourceLoader loader = new StringTemplateResourceLoader();
		String str ="${b=='b',and}";
//		String str ="${'a'}";
		Template t = gt.getTemplate(str,loader);
		t.binding("b",1);
		System.out.println(t.render());
	}
	public static void debugTest() throws Exception{
		Configuration conf = Configuration.defaultConfiguration();
		conf.setEngine("org.beetl.core.debug.DebugTemplateEngine");
		GroupTemplate gt = new GroupTemplate(conf);
		StringTemplateResourceLoader loader = new StringTemplateResourceLoader();
		String str ="println(now()); return b ;";
		Script script = gt.getScript(str,loader);
		if(script.validate()!=null){
			BeetlException beetlException =  script.validate();
			System.out.println(new ErrorInfo(beetlException));
			return ;
		}
		Map map = new HashMap();
		map.put("c",500);
		script.binding(map);
		DebugContext debugContext = (DebugContext)script.getContext();
		debugContext.setDebugLock(new MockDebugLock(debugContext));

		debugContext.setDebugLockListener(new DebugLockListener() {
			@Override
			public void notifyHoldon(DebugContext debugContext,int line) {
				//执行到断点
				System.out.println("wait on line "+line+"  vars "+debugContext.currentVars(line));;
			}
		});

		script.execute();
		if(script.isSuccess()){
			System.out.println(script.getResult());
		}else{
			System.out.println(script.getErrorInfo());
		}
	}

	public static void  scriptTest() throws Exception{
		ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
		ScriptEngine beetlEngine = scriptEngineManager.getEngineByName("beetl");
		SimpleBindings simpleBindings = new SimpleBindings();
		simpleBindings.put("b",1);
		Map ret = (Map)beetlEngine.eval("${b='b'}",simpleBindings);
		System.out.println(ret);
	}
	public static void print(String a){
		System.out.println(a);
	}

	public void  set(String a,Context ctx){
		System.out.println(a+ctx.gt);
	}

	public static class SQLEngine extends DefaultTemplateEngine {


		protected AntlrProgramBuilder getAntlrBuilder(GroupTemplate groupTemplate) {
			GrammarCreator grammarCreator = this.getGrammarCreator(groupTemplate);
			return new SQLProgramBuilder(groupTemplate, grammarCreator);
		}
	}

	public static class SQLProgramBuilder extends AntlrProgramBuilder {

		public SQLProgramBuilder(GroupTemplate gt, GrammarCreator gc) {
			super(gt, gc);
		}

		@Override
		protected Statement parseTextOutputSt(BeetlParser.TextOutputStContext ctx) {
			PlaceholderST st = (PlaceholderST) super.parseTextOutputSt(ctx);
			if (st.getFormat()!=null&&st.getFormat().getName().equals("and") && st.expression instanceof CompareExpression) {
				CompareExpression compareExpression = (CompareExpression) st.expression;
				Expression left = compareExpression.a;
				Expression right = compareExpression.b;
				int mode = compareExpression.compareMode;
				//检测条件
				if (left instanceof Literal && right instanceof VarRef) {
					return newPlaceholderStatement(st,(VarRef) right,(Literal) left,st.getFormat().getName(),mode);
				}else if(left instanceof VarRef  && right instanceof Literal){
					return newPlaceholderStatement(st,(VarRef) left,(Literal) right,st.getFormat().getName(),mode);
				}else{
					return st;
				}
			}

			return st;
		}
		protected  PlaceholderST newPlaceholderStatement(PlaceholderST old,VarRef ref,Literal literal,String formatName,int mode){
			String varName = ref.token.text;
			//将原来的简单表达式转化为 b=='b' -->  isNotEmpty(b)?('and b='+b)
			//isEmpty(b)
			FunctionExpression condition = new FunctionExpression("isNotEmpty", new Expression[]{ref}, null, false, null, ref.token);
			//'and b='+b
			Literal colLiteral= new Literal(formatName+" "+literal+"=",literal.token);
			ArthExpression arthExpression = new ArthExpression(colLiteral,ref,ArthExpression.PLUS,ref.token);
			//null
			Literal nullLiteral= new Literal("",ref.token);
			//isEmpty(b)?null: ('and b='+b)
			TernaryExpression ternaryExpression = new TernaryExpression(condition,arthExpression,null,ref.token);
			PlaceholderST  newSt = new PlaceholderST(ternaryExpression,null,old.token);
			return newSt;
		}
	}

}
