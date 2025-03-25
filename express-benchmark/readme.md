
Beetl 内核是脚本引擎，Beetl模板会被解析成脚本引擎执行渲染，Beetl脚本引擎本身也可以作为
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
* Liquor https://gitee.com/noear/liquor
* Solon-Expression https://gitee.com/noear/solon
* Magic-script https://gitee.com/ssssssss-team/magic-script
* WastEl https://gitee.com/xiaoch0209/wast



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
Benchmark               Mode  Cnt          Score          Error  Units
Aviator.forExpresss    thrpt    5     526451.091 ±    18993.822  ops/s
Aviator.ifExpresss     thrpt    5    3730512.457 ±   374834.751  ops/s
Aviator.simpleExpress  thrpt    5    3598444.866 ±    71563.953  ops/s
Beetl.forExpresss      thrpt    5    1480047.364 ±    49911.989  ops/s
Beetl.ifExpresss       thrpt    5    4832812.545 ±   511359.113  ops/s
Beetl.reflect          thrpt    5      68820.544 ±   114500.433  ops/s
Beetl.simpleExpress    thrpt    5    4529898.344 ±   182848.165  ops/s
Groovy.forExpresss     thrpt    5     136322.184 ±     8662.015  ops/s
Groovy.ifExpresss      thrpt    5     139330.472 ±     8950.282  ops/s
Groovy.simpleExpress   thrpt    5     138139.515 ±    17912.863  ops/s
Jexl3.forExpresss      thrpt    5     790782.875 ±    27478.310  ops/s
Jexl3.ifExpresss       thrpt    5    4533257.073 ±   194113.585  ops/s
Jexl3.simpleExpress    thrpt    5    3642093.684 ±   218399.740  ops/s
JfireEL.ifExpresss     thrpt    5   28430128.312 ±   729336.924  ops/s
JfireEL.simpleExpress  thrpt    5   21364052.449 ±   835178.559  ops/s
Liquor.forExpresss     thrpt    5  378111822.965 ± 11074656.607  ops/s
Liquor.ifExpresss      thrpt    5  590451105.420 ± 12009927.161  ops/s
Liquor.simpleExpress   thrpt    5  457842324.905 ± 13005434.176  ops/s
Magic.forExpresss      thrpt    5      35053.001 ±     1238.032  ops/s
Magic.ifExpresss       thrpt    5    9186481.886 ±   442124.824  ops/s
Magic.simpleExpress    thrpt    5    5908264.126 ±   251507.159  ops/s
Mvel.forExpresss       thrpt    5      11641.074 ±      394.973  ops/s
Mvel.ifExpresss        thrpt    5     217086.100 ±     7167.966  ops/s
Mvel.simpleExpress     thrpt    5     305836.269 ±    12710.157  ops/s
Spel.ifExpresss        thrpt    5   17985396.651 ±   532999.999  ops/s
Spel.simpleExpress     thrpt    5   17674164.244 ±   648433.984  ops/s
WastEl.forExpresss     thrpt    5  517393510.106 ± 15461403.020  ops/s
WastEl.ifExpresss      thrpt    5  589957732.493 ± 14393942.193  ops/s
WastEl.simpleExpress   thrpt    5  573066724.608 ± 19036529.638  ops/s



```

> score越大越快。如果以上测试方式有问题，请联系我，我不是对所有的脚本引擎熟悉使用

# 测试结果(2025-3-22)

WastEl==Liquor>>JfireEL=Spel>> Aviator=Beetl=Magic=Jexl3 >>Mvel=Groovy>>Nashorn

* Spel和JfireEL是纯表达式引擎，Beetl,和Aviator，Mvel则是脚本引擎.Groovy，Nashorn是一个新的语言
* 编译成class的性能远大于解释执行的脚本语言
* 解释执行提供了语法的灵活性，更完善的出错提示信息
* reflect 方法是获取表达式需要的外边变量，比如这个对有些业务场景很管用，比如根据表达式可以提示用户需要输入哪些变量，`x+y/2`, 提示用户需要输入x和y ，目前自有Beetl支持





