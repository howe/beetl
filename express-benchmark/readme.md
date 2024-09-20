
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
* liquor https://gitee.com/noear/liquor



测试项目
* simpleExpress ,一个简单的求值表达式 arg.age+(12+arg.pay)
* ifExpresss 一个if语句.(Spel和JfireEL 不支持，使用了三元表达式代替)
* reflect  能返回表达式的需要外部传入变量，如表达式`arg.age+(12+kk.pay)` 返回`[arg,kk]`
* forExpresss 循环测试。

测试方法
>mvn clean package
>java -jar target/benchmarks.jar

如果脚本语言没有如上测试项目，则是不支持

```
Benchmark               Mode  Cnt          Score         Error  Units
Aviator.forExpresss    thrpt    5     452423.525 ±   98409.357  ops/s
Aviator.ifExpresss     thrpt    5    4537367.630 ±   64633.119  ops/s
Aviator.simpleExpress  thrpt    5    3836403.575 ±   31114.019  ops/s
Beetl.forExpresss      thrpt    5    1526847.329 ±  265889.574  ops/s
Beetl.ifExpresss       thrpt    5    4423805.098 ± 1124023.073  ops/s
Beetl.reflect          thrpt    5      70820.070 ±   97197.223  ops/s
Beetl.simpleExpress    thrpt    5    4668751.853 ±  242267.492  ops/s
Groovy.ifExpresss      thrpt    5     138120.419 ±    3309.883  ops/s
Groovy.simpleExpress   thrpt    5     143464.468 ±    4109.476  ops/s
Jexl3.forExpresss      thrpt    5     778238.519 ±   37223.120  ops/s
Jexl3.ifExpresss       thrpt    5    4546708.051 ±  102121.733  ops/s
Jexl3.simpleExpress    thrpt    5    3959981.088 ±  104018.551  ops/s
JfireEL.ifExpresss     thrpt    5   28492758.519 ± 1255731.601  ops/s
JfireEL.simpleExpress  thrpt    5   20056530.964 ±  180910.226  ops/s
Liquor.forExpresss     thrpt    5  153428936.910 ± 1546258.435  ops/s
Liquor.ifExpresss      thrpt    5  164543228.416 ± 5095296.054  ops/s
Liquor.simpleExpress   thrpt    5  146376926.076 ± 4291072.121  ops/s
Mvel.forExpresss       thrpt    5      12189.900 ±     338.097  ops/s
Mvel.ifExpresss        thrpt    5     221874.548 ±   37709.654  ops/s
Mvel.simpleExpress     thrpt    5     322864.761 ±    6554.101  ops/s
Spel.ifExpresss        thrpt    5   18967054.667 ±  443073.976  ops/s
Spel.simpleExpress     thrpt    5   18319163.907 ±  627641.759  ops/s
WastEl.ifExpresss      thrpt    5   43778985.720 ±  502399.670  ops/s
WastEl.simpleExpress   thrpt    5   42311866.127 ± 2747860.496  ops/s



```

> score越大越快。如果以上测试方式有问题，请联系我，我不是对所有的脚本引擎熟悉使用

# 测试结果(2024-9-20)

Liquor>>WastEl>JfireEL=Spel>> Aviator=Beetl=Jexl3 >>Mvel=Groovy>>Nashorn

* Spel和JfireEL是纯表达式引擎，Beetl,和Aviator，Mvel则是脚本引擎.Groovy，Nashorn是一个新的语言
* reflect 方法是获取表达式需要的外边变量，比如这个对有些业务场景很管用，比如根据表达式可以提示用户需要输入哪些变量，`x+y/2`, 提示用户需要输入x和y ，目前自有Beetl支持





