
Beetl 内核是脚本引擎，Beetl模板会被解析成脚本引擎执行渲染，Beetl脚本引擎本生也可以作为
一些规则，表达式，脚本计算使用，如下是目前近几年还在维护的表达式/脚本引擎的性能测试结果

测试内容有一个简单的求值计算，和一个if语句(spel 不支持if，所以使用了三元表达式)

* Aviator https://gitee.com/mirrors/aviator
* Beetl https://gitee.com/xiandafu/beetl
* Groovy http://www.groovy-lang.org/
* JfireEL https://gitee.com/eric_ds/jfireEL
* Spel https://docs.spring.io/spring-framework/docs/3.2.x/spring-framework-reference/html/expressions.html
* Nashorn https://github.com/openjdk/nashorn
* Jexl3 https://commons.apache.org/proper/commons-jexl/reference/examples.html
* Mvel http://mvel.documentnode.com/#language-guide-for-2.0


测试项目
* simpleExpress ,一个简单的求值表达式 arg.age+(12+arg.pay)
* ifExpresss 一个if语句.(Spel和JfireEL 不支持，使用了三元表达式代替)
* reflect  能返回表达式的需要外部传入变量，如表达式`arg.age+(12+kk.pay)` 返回`[arg,kk]`
* forExpresss 循环测试。

测试方法
>mvn clean package
>jar -jar target/benchmarks

如果脚本语言没有如上测试项目，则是不支持

```
Benchmark               Mode  Cnt         Score         Error  Units
Aviator.forExpresss    thrpt    5    518071.227 ±    5280.914  ops/s
Aviator.ifExpresss     thrpt    5   4567236.184 ±   77926.870  ops/s
Aviator.simpleExpress  thrpt    5   3895572.965 ±  122312.752  ops/s
Beetl.forExpresss      thrpt    5   1668242.935 ±   49556.045  ops/s
Beetl.ifExpresss       thrpt    5   4817121.278 ±   26476.428  ops/s
Beetl.reflect          thrpt    5     71315.505 ±   83890.906  ops/s
Beetl.simpleExpress    thrpt    5   4543885.622 ±   77284.180  ops/s
Groovy.ifExpresss      thrpt    5    133003.287 ±   10138.614  ops/s
Groovy.simpleExpress   thrpt    5    130663.096 ±   10418.386  ops/s
Jexl3.forExpresss      thrpt    5    808670.245 ±   27524.246  ops/s
Jexl3.ifExpresss       thrpt    5   4551823.110 ±  233010.462  ops/s
Jexl3.simpleExpress    thrpt    5   3924971.013 ±  227515.425  ops/s
JfireEL.ifExpresss     thrpt    5  28737922.784 ±  519869.413  ops/s
JfireEL.simpleExpress  thrpt    5  20115090.852 ±  196684.220  ops/s
Mvel.forExpresss       thrpt    5     12235.156 ±     232.227  ops/s
Mvel.ifExpresss        thrpt    5    227280.913 ±    1658.583  ops/s
Mvel.simpleExpress     thrpt    5    321672.904 ±   12462.139  ops/s
Spel.ifExpresss        thrpt    5  18400071.085 ± 4892865.078  ops/s
Spel.simpleExpress     thrpt    5  18539137.715 ±  480824.975  ops/s
WastEl.ifExpresss      thrpt    5  43547633.745 ± 2808338.321  ops/s
WastEl.simpleExpress   thrpt    5  43104381.348 ± 1533775.812  ops/s



```

> score越大越快。如果以上测试方式有问题，请联系我，我不是对所有的脚本引擎熟悉使用

# 测试结果(2024-9)

WastEl>JfireEL=Spel>> Aviator=Beetl=Jexl3 >>Mvel=Groovy>>Nashorn

* Spel和JfireEL是纯表达式引擎，Beetl,和Aviator，Mvel则是脚本引擎.Groovy，Nashorn是一个新的语言
* reflect 方法是获取表达式需要的外边变量，比如这个对有些业务场景很管用，比如根据表达式可以提示用户需要输入哪些变量，`x+y/2`, 提示用户需要输入x和y ，目前自有Beetl支持





