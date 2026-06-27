# **SpringBoot八股总结**

## 	1.谈谈你对SpringBoot的理解，他有哪些特性(优点)?

SpringBoot的用来快速开发Spring应用的一个脚手架、其设计目的是用来简化Spring应用的初始搭建以及开发过程。

1. **无配置集成主流框架（Starter + 自动配置）**

   SpringBoot 提供大量内置的 `Starter`（启动器），结合 `autoconfigure`（自动配置）功能，能对 MyBatis、Redis 等主流框架实现**无配置集成、开箱即用**。比如引入 `spring-boot-starter-web`，就能直接开发 Web 接口，无需手动配置 Servlet、过滤器等。

2. **简化开发（零 XML 配置）**

   采用 `JavaConfig` 方式替代传统 XML 配置，开发者可通过 Java 类注解（如 `@Configuration` `@Bean`）完成 Bean 定义、依赖注入等操作，大幅降低配置复杂度。

3. **内置 Web 容器，独立运行**

   内置 Tomcat、Jetty 等 Web 容器，无需依赖外部 Web 服务器，也不用编写 `web.xml`。只需将应用打包成 Jar 包，通过命令即可直接启动 Web 应用，部署流程极大简化。

4. **依赖版本管理**

   统一管理常用的第三方依赖的版本，避免因不同依赖版本不兼容而导致的 “版本冲突” 问题，开发者无需再为依赖版本匹配耗费精力。

5. **内置监控（Actuator）**

   自带 `actuator` 组件，可监控应用运行状态（如内存、线程池、HTTP 请求统计等），还支持 “优雅关闭应用” 等功能，方便线上运维和故障排查。

![![img](https://i-blog.csdnimg.cn/blog_migrate/af87eada44d5c58026369323db1b9622.png)

]()

# 2.Spring Boot 的核心注解是哪个？它主要由哪几个注解组成的？

1.@SpringBootApplication注解包含了以下三个注解的功能：

@SpringBootConfiguration：标注该类是一个配置类，可以使用@Bean注解来定义Bean。

@EnableAutoConfiguration：启用Spring Boot的自动配置机制，让Spring Boot自动根据项目的依赖和配置来决定应用程序的配置。

. @ComponentScan：启用组件扫描，自动扫描并加载符合条件的组件，包括@Controller、@Service、@Repository等。

使用@SpringBootApplication注解，可以简化Spring Boot应用的配置，避免了繁琐的XML配置文件。通常情况下，我们只需要在项目的入类上添加@SpringBootApplication注解即可。
总结一下@SpringBootApplication的用法和作用：

用于标识Spring Boot应用程序的入口类。
整合了@Configuration、@EnableAutoConfiguration和@ComponentScan等注解的功能。
简化了Spring Boot应用的配置和启动过程。
可以通过SpringApplication.run方法启Spring Boot应用程序。

2.、@SpringBootConfiguration
SpringBootConfiguration是Spring Boot框架中的一个注解，它用于标识一个类是Spring Boot的配置类。

在Spring Boot中，我们使用@Configuration注解来标识一个类是配置类，用于定义和配置Bean以及其他组件。而SpringBootConfiguration是@Configuration注解的派生注解，它在@Configuration注解的基础上添加了一些特定的功能。

SpringBootConfiguration的主要作用有以下几个方面：

标识配置类：使用@SpringBootConfiguration注解标识的类会被Spring Boot识别为配置类，Spring Boot会根据配置类的内容来进行相应的自动配置。

综合性注解：SpringBootConfiguration是一个综合性注解，它包含了@Configuration、@ComponentScan和@EnableAutoConfiguration等注解的功能。因此，使用@SpringBootConfiguration注解可以简化配置类的编写，减少重复的注解。

自动配置：在Spring Boot中，使用@SpringBootConfiguration注解的类通常会与@EnableAutoConfiguration注解一起使用，实现自动配置的功能。@EnableAutoConfiguration注解用于启用Spring Boot的自动配置机制，根据项目的依赖和配置自动进行相关的配置。


3.@EnableAutoConfiguration是Spring Boot框架中的一个重要注解，它用于启用Spring Boot的自动配置机制。当我们使用@EnableAutoConfiguration注解时，Spring Boot会根据项目的依赖和配置来自动配置和加载相应的Bean。

@EnableAutoConfiguration注解的主要作用如下：

自动配置：通过@EnableAutoConfiguration注解，Spring Boot会根据classpath中的依赖和项目中的配置来自动完成一系列的自动配置工作。它会根据约定和条件，自动加载和配置Spring Boot所需的各种Bean。

简化配置：使用@EnableAutoConfiguration注解可以大大简化Spring Boot应用的配置工作。Spring Boot会根据项目的依赖自动完成大部分配置，省去了繁琐的XML配置和手动配置的过程。

条件装配：@EnableAutoConfiguration注解会使用Spring Boot的条件注解机制来进行条件装配。它会根据项目的依赖和配置，判断是否满足条件来决定是否自动配置相关的Bean。

@EnableAutoConfiguration注解通常与@SpringBootApplication注解一起使用，@SpringBootApplication注解内部已经包含了
4.@ComponentScan是SpringBoot框架中的一个注解，用于启用组件扫描功能。它会自动扫描并加载符合条件的组件，包括@Controller、@Service、@Repository等。@ComponentScan注解的主要作用有以下几个方面：

1.组件扫描：@ComponentScan注解会扫描指定的包及其子包下的所有类，寻找带有@Component及其派生注解的类，并将其注册为Spring的Bean。这样，在其他地方就可以通过自动注入的方式将这些组件使用起来。

2.简化配置：使用@ComponentScan注解可以大大简化SpringBoot应用的配置工作。不再需要手动配置每个组件的Bean定义，而是可以通过自动扫描的方式自动加载所需的组件。

3.指定扫描路径：@ComponentScan注解可以通过basePackages或value属性指定要扫描的包路径。如果不指定，默认会扫描启动类所在的包及其子包下的所有类。

4.排除特定组件：@ComponentScan注解还可以通过excludeFilters属性排除指定的组件，不进行扫描和加载。可以使用FilterType枚举类型来指定排除的条件，如按照类、注解等进行排除。
5.`@Conditional` 是实现**条件化装配 Bean**的核心注解，它能让 Bean 的创建（或配置类的生效）依赖于特定条件，只有条件满足时，对应的 Bean 或配置才会被加载。SpringBoot 对 `@Conditional` 进行了扩展，提供了一系列更易用的条件注解，让 “按需配置” 的逻辑更简洁。

# 3.Spring IOC 的理解、原理与实现

**IOC（Inversion of Control，控制反转）** 是 Spring 最核心的设计思想，也是 Spring 框架的基石。

- 传统开发中，**对象的创建、依赖的获取完全由开发者硬编码控制**，对象之间耦合度极高；
- IOC 的核心是**把对象的创建、生命周期管理、依赖关系的维护，全部交给 Spring 容器来统一管控**，开发者只需要通过配置 / 注解声明依赖，由容器完成注入，实现了控制权的反转（从开发者手中反转到 Spring 容器）。

而 **DI（Dependency Injection，依赖注入）** 是 IOC 思想的**具体实现方式**：Spring 容器在创建对象时，自动将对象依赖的其他 Bean，通过构造器、setter 方法或注解（如 `@Autowired`）注入到对象中，彻底解耦了对象与依赖之间的硬编码关联。

## 二、核心原理：IOC 到底是怎么工作的？（面试官必问深度）

### 1. 核心本质

IOC 的本质是一个 **「对象工厂 + 依赖管理容器」**，核心流程分为 3 步：

1. **Bean 定义加载**：Spring 启动时，通过 XML 配置、注解（`@Component`/`@Service` 等）或 Java 配置类，扫描并解析所有需要管理的 Bean 定义，将其注册到 `BeanDefinition` 中，记录 Bean 的类名、作用域、依赖关系等元信息。
2. **Bean 实例化与初始化**：容器根据 `BeanDefinition`，通过**反射**创建 Bean 实例，完成属性注入（DI）、初始化方法调用（如 `@PostConstruct`、`InitializingBean` 接口），最终将完整的 Bean 存入单例池（`singletonObjects`，一个 ConcurrentHashMap）中，供全局使用。
3. **依赖注入（DI）**：容器在创建 Bean 时，自动解析该 Bean 依赖的其他 Bean，从容器中获取并注入，完全无需开发者手动 `new` 对象。

### 2. 核心组件（底层支撑）

- **BeanFactory**：Spring IOC 的底层核心接口，定义了 Bean 的获取、管理等基础方法，是最顶层的容器规范，提供了最基础的 IOC 能力。
- **ApplicationContext**：`BeanFactory` 的子接口，是面向开发者的高级容器，在 `BeanFactory` 基础上扩展了事件发布、国际化、AOP 集成等能力，日常开发中使用的就是 `ApplicationContext`（如 `ClassPathXmlApplicationContext`、`AnnotationConfigApplicationContext`）。
- **BeanDefinition**：存储 Bean 的元信息，是 Spring 实例化 Bean 的「蓝图」，记录了 Bean 的类、作用域、构造器、依赖等所有配置。
- **单例池（singletonObjects）**：Spring 用来缓存单例 Bean 的核心容器，本质是一个 `ConcurrentHashMap<String, Object>`，key 是 BeanName，value 是 Bean 实例，保证单例 Bean 全局唯一。

------

## 三、IOC 的实现方式（面试官问「怎么用」，直接答这 3 种）

### 1. 基于 XML 配置（传统方式）

通过 XML 文件定义 Bean，由 Spring 容器加载并实例化：

xml











```
<!-- 定义Bean -->
<bean id="userService" class="com.example.service.UserService">
    <!-- 依赖注入 -->
    <property name="userDao" ref="userDao"/>
</bean>
<bean id="userDao" class="com.example.dao.UserDaoImpl"/>
```

### 2. 基于注解（主流方式，Spring Boot 标配）

通过注解标记 Bean，由 Spring 扫描自动注册：

- 组件扫描：`@ComponentScan` 自动扫描带 `@Component`/`@Service`/`@Repository`/`@Controller` 的类
- 依赖注入：`@Autowired`（按类型注入）、`@Resource`（按名称注入）

java



运行









```
@Service // 标记为Bean，由Spring管理
public class UserService {
    @Autowired // 自动注入依赖的UserDao
    private UserDao userDao;
}
```

### 3. 基于 Java 配置类（纯注解，无 XML）

通过 `@Configuration` + `@Bean` 手动定义 Bean，完全替代 XML：

java



运行









```
@Configuration
public class AppConfig {
    @Bean // 方法返回值作为Bean，方法名作为BeanName
    public UserDao userDao() {
        return new UserDaoImpl();
    }

    @Bean
    public UserService userService(UserDao userDao) { // 构造器注入
        return new UserService(userDao);
    }
}
```

------

## 四、IOC 的优势（面试官问「为什么用 IOC」，直接答这 4 点）

1. **彻底解耦**：对象之间不再硬编码依赖，依赖由容器维护，代码可维护性、扩展性大幅提升。
2. **可复用性增强**：Bean 由容器统一管理，可在多个地方复用，无需重复创建。
3. **生命周期可控**：Spring 统一管理 Bean 的创建、初始化、销毁，开发者无需手动管理对象生命周期。
4. **便于测试**：依赖注入可轻松替换 Mock 对象，单元测试更便捷。
5. **为 AOP 提供基础**：IOC 容器是 AOP 切面编程的载体，没有 IOC 就无法实现 AOP。

------

## 五、高频追问：IOC 与 DI 的关系？（必问，一句话说清）

- **IOC 是思想**：是「控制权反转」的设计理念，解决对象耦合问题；
- **DI 是实现**：是 IOC 思想的具体落地方式，通过依赖注入实现对象的解耦；
- 两者是「思想与实现」的关系，没有 DI，IOC 就是空中楼阁；没有 IOC，DI 失去了存在的意义。

------

## 六、补充：Spring IOC 的 Bean 生命周期（加分项，体现深度）

面试官大概率会追问 Bean 的生命周期，直接答完整流程：

1. **实例化**：Spring 容器根据 `BeanDefinition`，通过反射创建 Bean 实例（相当于 `new 对象()`）
2. **属性填充（DI）**：自动注入 Bean 依赖的其他属性 / 对象（`@Autowired` 生效阶段）
3. **Aware 接口回调**：如果 Bean 实现了 `BeanNameAware`/`BeanFactoryAware`/`ApplicationContextAware` 等接口，Spring 会回调对应方法，注入容器资源
4. **BeanPostProcessor 前置处理**：调用所有 `BeanPostProcessor` 的 `postProcessBeforeInitialization` 方法，可自定义 Bean 初始化前的增强逻辑
5. **初始化**：执行 `@PostConstruct` 注解方法、`InitializingBean` 接口的 `afterPropertiesSet` 方法、XML 中配置的 `init-method`
6. **BeanPostProcessor 后置处理**：调用所有 `BeanPostProcessor` 的 `postProcessAfterInitialization` 方法，AOP 动态代理就是在这个阶段生成代理对象
7. **Bean 就绪**：Bean 完成初始化，存入单例池，可被使用
8. **销毁**：容器关闭时，执行 `@PreDestroy` 注解方法、`DisposableBean` 接口的 `destroy` 方法、XML 中配置的 `destroy-method`

------

## 七、面试回答话术（直接背，流畅不卡壳）

> 面试官您好，我来回答一下 Spring IOC 相关的问题：
>
> 
>
> 首先，IOC 也就是控制反转，是 Spring 最核心的设计思想。传统开发中，对象的创建、依赖的获取都是开发者硬编码控制的，对象之间耦合度很高；而 IOC 就是把对象的创建、生命周期管理、依赖关系的维护，全部交给 Spring 容器来统一管控，开发者只需要声明依赖，由容器完成注入，实现了控制权从开发者到容器的反转。
>
> 
>
> 而 DI 依赖注入，是 IOC 思想的具体实现方式：Spring 容器在创建对象时，自动将对象依赖的其他 Bean，通过 `@Autowired` 这类注解、构造器或者 setter 方法注入到对象中，彻底解耦了对象和依赖。
>
> 
>
> 从原理上来说，IOC 的核心是一个对象工厂 + 依赖管理容器，Spring 启动时会先通过 XML、注解或者 Java 配置类，扫描解析所有 Bean 的元信息，封装成 `BeanDefinition` 注册到容器中；然后通过反射实例化 Bean，完成依赖注入、初始化，最终把完整的 Bean 存入单例池，供全局使用。核心组件包括 `BeanFactory`（底层容器）、`ApplicationContext`（高级容器）、`BeanDefinition`（Bean 元信息）和单例池。
>
> 
>
> 实现方式上，主流是基于注解的方式，用 `@Component` 这类注解标记 Bean，`@Autowired` 注入依赖，Spring Boot 就是基于这种方式；另外还有 XML 配置和 Java 配置类两种方式。
>
> 
>
> IOC 的优势主要是彻底解耦、提升代码可维护性、统一管理对象生命周期、便于单元测试，同时也是 AOP 的基础。
>
> 
>
> 最后补充一下 Bean 的生命周期，从实例化、属性填充、Aware 回调、初始化前后的 BeanPostProcessor 处理，到最终存入单例池、容器关闭时销毁，完整的流程保证了 Bean 的可控性。









# Springboot启动流程(简化版)

![image-20260514151420038](C:/Users/HP/AppData/Roaming/Typora/typora-user-images/image-20260514151420038.png)











