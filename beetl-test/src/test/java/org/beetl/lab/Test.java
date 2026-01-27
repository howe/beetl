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
import java.util.*;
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
		String str ="${'table.b'==1-b,and}";
//		String str ="${'a'}";
		Template t = gt.getTemplate(str,loader);
		t.binding("b",1);
		t.binding("a",10);
		System.out.println(t.render());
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
			if (st.getFormat()!=null&&st.getFormat().getName().equals("and") ) {
				if (st.expression instanceof CompareExpression) {
					CompareExpression compareExpression = (CompareExpression) st.expression;
					Expression left = compareExpression.a;
					Expression right = compareExpression.b;
					int mode = compareExpression.compareMode;
					//检测条件

					if (left instanceof Literal ) {
						VarRef ref = deepFind(right);
						ref.hasSafe =true;
						if(ref!=null){
							return newPlaceholderStatement(st,right,ref,(Literal) left,st.getFormat().getName(),mode);
						}

					}else if(right instanceof Literal){
						VarRef ref = deepFind(left);
						ref.hasSafe =true;
						if(ref!=null){
							return newPlaceholderStatement(st,left,ref,(Literal) right,st.getFormat().getName(),mode);
						}

					}
				}else {
					VarRef  ref = deepFind(st.expression);

					if(ref!=null){
//						ref.hasSafe =true;
						int mode = CompareExpression.EQUAL;
						String formatName = "and";
						Literal literal = new Literal(ref.firstToken.text,ref.token);
						return newPlaceholderStatement(st,st.expression,ref,literal,formatName,mode);
					}

				}

			}
			//其他情况返回默认的或者抛出异常
			return st;
		}
		protected  PlaceholderST newPlaceholderStatement(PlaceholderST old,Expression expression,VarRef ref,Literal literal,String formatName,int mode){

			//将原来的简单表达式转化为 b=='b' -->  isNotEmpty(b)?('and b='+b)
			//isNotEmpty(b)

			//改成安全输出
			VarRef newRef = new VarRef(ref.attributes,true,null,ref.token);
			newRef.setVarIndex(ref.getVarIndex());

			FunctionExpression condition = new FunctionExpression("isNotEmpty", new Expression[]{newRef}, null, false, null, ref.token);
			//'and b='+b
			Literal colLiteral= new Literal(formatName+" "+literal+"=",literal.token);
			ArthExpression arthExpression = new ArthExpression(colLiteral,expression,ArthExpression.PLUS,ref.token);
			//null
			Literal nullLiteral= new Literal("",ref.token);
			//isEmpty(b)?null: ('and b='+b)
			TernaryExpression ternaryExpression = new TernaryExpression(condition,arthExpression,null,ref.token);
			PlaceholderST  newSt = new PlaceholderST(ternaryExpression,null,old.token);
			return newSt;
		}


		protected VarRef deepFind(Expression expression) {
			if(expression instanceof  VarRef){
				return (VarRef)expression;
			}

			Field[] fields =expression.getClass().getFields();
			List<Expression> expressionList = new ArrayList<>();
			for(Field field:fields){
				field.setAccessible(true);
				Object value = null;
				try{
					 value = field.get(expression);
				}catch (Exception re){
					throw new RuntimeException(re);
				}

				if(value instanceof Expression){
					if(value instanceof VarRef){
						return (VarRef)value;
					}else{
						expressionList.add((Expression)value);
					}
				}else if(value.getClass().isArray()&&value.getClass().getComponentType()==Expression.class){
					Expression[] expressions = (Expression[])value;
					if(expressions.length>0&&expressions[0] instanceof VarRef){
						return (VarRef)expressions[0];
					}
					expressionList.addAll(Arrays.asList(expressions));
				}

			}
			for(Expression child:expressionList){
				VarRef varRef = deepFind(child);
				if(varRef!=null){
					return varRef;
				}
			}
			return null;

		}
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

}
