# how to visit the backend service pc static resource
   StaticResourceController
# use SpringContextUtil 工具类，用于在静态方法中获取 Spring 容器中的 Bean。它实现了 ApplicationContextAware 接口，从而能够获取并保存 Spring 的 ApplicationContext 实例。
   SpringContextUtil
# backend WebDriver 是 Selenium 提供的核心接口，用于自动化控制浏览器。它可以打开网页、查找元素、执行操作等。
   WebScreenshotUtils backend to do the frontend page screenshot
   WebDriverExample
# Mermaid代码是一种用来描述流程图、时序图、架构图等图表的文本化标记语言。它通过简单的语法，能快速生成可视化的图形，常用于文档、技术说明和系统架构展示。Mermaid代码通常配合工具（如Mermaid CLI或在线编辑器）渲染为SVG、PNG等图片格式。
    MermaidDiagramTool
# LogoGeneratorTool to generate the logo image with AI
   LogoGeneratorTool

# hread.ofVirtual() 是 Java 19 引入的虚拟线程创建方式，可以让你用更少的资源实现高并发异步任务。虚拟线程比传统线程更轻量，适合 IO 密集型或需要大量并发的场景。
# TODO deploy kubernetes cluster with kubeadm




在美国，Unsplash 和 Pixabay 都非常流行且免费。
其中，Unsplash 在设计师和开发者中更受欢迎，图片质量高、授权宽松，API 免费但有访问频率限制。
Pixabay 也很受欢迎，图片、插画、视频资源丰富，API 免费注册即可用。
两者都适合免费商用，Unsplash 在美国更主流一些。

# cors 跨域配置
 if no spring security use webmvcfonfigurer to config cors
 if use spring security use spring security to config cors

# ObjectManager class:
 to keep the long data precision in json during serialization and deserialization
 假设你有如下实体类 Order，其中 orderId 是 Long 类型：
    public class Order {
    private Long orderId;
    private String product;
    // getter 和 setter
    }
 如果你用自定义的 ObjectMapper 序列化一个 Order 对象：
    Order order = new Order();
    order.setOrderId(987654321012345678L);
    order.setProduct("Laptop");
   
   String json = objectMapper.writeValueAsString(order);
   System.out.println(json);
   输出结果会是：
   {
   "orderId": "987654321012345678",
   "product": "Laptop"
   }
   这样可以保证前端接收到的 Long 类型 ID 不会因为 JavaScript 精度问题而丢失。

# langchain4j redis memomry save 
   RedisChatMemoryStore：专注于聊天记忆存储，API 更业务化，底层可能还是用 RedisTemplate 或原生 Redis 客户端实现。
   RedisTemplate：通用 Redis 操作工具，适合所有 Redis 数据结构和命令，灵活性更高。

# redis cache config with redission 
   Redisson 是一个高性能的 Redis 客户端，常用于分布式锁、集合等高级功能。Spring Boot 中 Redisson 的基本配置如下
   在 application.yml 配置 Redis 连接：
   配置 RedissonClient Bean：
   如果不使用 Redis，你可以用 RestTemplate 调用远程服务来管理缓存，但这样效率较低且依赖网络。更常见的做法是：
   使用本地缓存（如 ConcurrentHashMap、Caffeine、Guava Cache）。
   使用 Spring Cache 抽象，结合本地缓存实现（如 @Cacheable 注解配合 Caffeine）。
   如果需要分布式缓存但不想用 Redis，可以考虑 Memcached、Hazelcast 等。
   RestTemplate 适合远程数据同步，不推荐直接做缓存管理。推荐用 Spring Cache + 本地缓存库实现高效缓存
# spring cache manage the cache
    Spring Cache 提供统一的缓存抽象，可以结合多种缓存实现（如 Redis、EhCache、Caffeine 等）。常见配置如下：
    在 application.yml 配置缓存类型和参数：
    创建 CacheManager Bean：
    使用缓存注解：
    @Cacheable：方法结果缓存
    @CachePut：更新缓存
    @CacheEvict：清除缓存
    这样可以灵活管理缓存，提升应用性能。
   Spring Cache 提供了统一的缓存抽象，可以用注解快速实现缓存。常用步骤如下：
   在主类或配置类上加 @EnableCaching 开启缓存功能。
   在方法上加 @Cacheable、@CachePut、@CacheEvict 注解实现缓存读写。
   配置缓存实现（如 Caffeine、ConcurrentHashMap）
   // 配置类
   @Configuration
   @EnableCaching
   public class CacheConfig {
   @Bean
   public CacheManager cacheManager() {
   return new ConcurrentMapCacheManager("users");
   }
   }

   // 业务类
   @Service
   public class UserService {
   // 查询时自动缓存
   @Cacheable(cacheNames = "users", key = "#userId")
   public User getUserById(Long userId) {
   // 查询数据库
   return userRepository.findById(userId).orElse(null);
   }
   
       // 更新时刷新缓存
       @CachePut(cacheNames = "users", key = "#user.id")
       public User updateUser(User user) {
           // 更新数据库
           return userRepository.save(user);
       }
   
       // 删除时清除缓存
       @CacheEvict(cacheNames = "users", key = "#userId")
       public void deleteUser(Long userId) {
           userRepository.deleteById(userId);
       }
   }
   Caffeine 和 ConcurrentHashMap 都能实现本地缓存，但有以下区别：
   Caffeine：是高性能缓存库，支持自动过期、最大容量、LRU/LFU 淘汰、统计等高级特性，适合生产环境。
   ConcurrentHashMap：只是线程安全的 Map，不支持自动过期和淘汰策略，需手动管理缓存清理，适合简单场景或临时缓存。
   总结：
   如果需要高效、自动管理的缓存，选 Caffeine；如果只需简单线程安全存储，且不关心过期和淘汰，可用 ConcurrentHashMap。


# 为了在 RedissonConfig 中添加 retryDelay 和 reconnectionDelay 的延迟策略配置，我将修改 redissonClient() 方法，支持用户自定义延迟策略。以下是具体实现步骤：

   1. 添加延迟策略配置
      在 RedissonConfig 类中，新增两个 @Value 注解字段，用于从配置文件中读取延迟策略类型和参数：
   
   Java
   应用代码
   @Value("${spring.data.redis.retryDelayStrategy:ConstantDelay}")
   private String retryDelayStrategy;
   
   @Value("${spring.data.redis.reconnectionDelayStrategy:ConstantDelay}")
   private String reconnectionDelayStrategy;
   2. 配置延迟策略
      在 redissonClient() 方法中，根据配置的延迟策略类型，动态设置 retryDelay 和 reconnectionDelay ：
   
   Java
   应用代码
   // 设置重试延迟策略
   switch (retryDelayStrategy) {
   case "FullJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.fullJitterDelay());
   break;
   case "EqualJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.equalJitterDelay());
   break;
   case "DecorrelatedJitterDelay":
   singleServerConfig.setRetryDelay(RetryDelay.decorrelatedJitterDelay());
   break;
   default:
   singleServerConfig.setRetryDelay(RetryDelay.constantDelay());
   }
   
   // 设置重连延迟策略
   switch (reconnectionDelayStrategy) {
   case "FullJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.fullJitterDelay());
   break;
   case "EqualJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.equalJitterDelay());
   break;
   case "DecorrelatedJitterDelay":
   singleServerConfig.setReconnectionDelay(RetryDelay.decorrelatedJitterDelay());
   break;
   default:
   singleServerConfig.setReconnectionDelay(RetryDelay.constantDelay());
   }
   3. 默认值
      如果未配置 retryDelayStrategy 或 reconnectionDelayStrategy ，默认使用 ConstantDelay 。
      配置文件示例（ application.yml ）：
      Yaml
      应用代码
      spring:
      data:
      redis:
      retryDelayStrategy: FullJitterDelay
      reconnectionDelayStrategy: EqualJitterDelay
      4. 延迟策略说明
         策略类型	描述
         ConstantDelay	固定延迟时间，每次重试或重连的延迟相同。
         FullJitterDelay	完全随机延迟，避免多个客户端同时重试导致的“惊群效应”。
         EqualJitterDelay	基于固定延迟的随机抖动，平衡延迟的确定性和随机性。
         DecorrelatedJitterDelay	与前一次延迟时间无关的随机抖动，适用于高并发场景。
      5. 修改后的代码
         最终的 RedissonConfig 类将支持动态配置延迟策略，同时保持原有功能不变。
   
      6. 验证方法
         启动应用后，检查 Redisson 客户端的连接日志，确认延迟策略生效。
         通过修改配置文件中的策略类型，观察重试和重连行为的变化。
         如果需要进一步调整或扩展功能，请告诉我！



# spring Cache + Redis 管理缓存时，不强制要求必须配置 RedisTemplate，只需配置 CacheManager（如你的 RedisCacheManagerConfig），即可通过注解如 @Cacheable、@CacheEvict 管理缓存。
   RedisTemplate 主要用于你需要手动操作 Redis（比如直接读写 key/value），而不是通过 Spring Cache 注解。
   核心配置：
   RedisCacheManager 用于 Spring Cache 注解自动管理缓存。
   RedisTemplate 用于手动操作 Redis。

# Redisson 管理缓存有两种方式：
   1. 直接用 Redisson API 操作缓存对象
      适合需要分布式 Map、List、Set、锁等高级功能。
      // 注入 RedissonClient
      @Autowired
      private RedissonClient redissonClient;

   // 获取分布式缓存 Map
   RMapCache<String, Object> cache = redissonClient.getMapCache("myCache");
   // 设置缓存，带过期时间
   cache.put("key", "value", 10, TimeUnit.MINUTES);
   // 获取缓存
   Object value = cache.get("key");
   2. 结合 Spring Cache 注解，使用 RedissonSpringCacheManager (no different with spring cache + redis)
      适合用 @Cacheable、@CacheEvict 等注解自动管理缓存。
      @Bean
      public RedissonClient redissonClient() {
      Config config = new Config();
      config.useSingleServer().setAddress("redis://127.0.0.1:6379");
      return Redisson.create(config);
      }
   
   @Bean
   public CacheManager cacheManager(RedissonClient redissonClient) {
   return new RedissonSpringCacheManager(redissonClient);
   }
   @Cacheable(cacheNames = "myCache", key = "#id")
   public Object getData(Long id) {
   // 查询数据库
   }

# ratelimit
   用 Redisson 做分布式限流（RateLimit）是很常见且推荐的做法，尤其适合多实例、微服务场景。Redisson 的 RRateLimiter 支持令牌桶算法，配置简单，能保证全局限流一致性。
   除了 Redisson，还有其他常用限流方案：
   本地限流
   用 Guava RateLimiter、Resilience4j、Bucket4j 等库，只能单机限流，不能分布式。
   Redis + Lua 脚本
   直接用 Redis + Lua 实现分布式限流，灵活但需要自己维护脚本。
   API 网关限流
   如 Nginx、Kong、Spring Cloud Gateway、Zuul 等网关自带限流插件，适合统一入口流量控制。
   云服务限流
   阿里云、AWS、GCP 等云厂商的 API 网关或流量控制服务。
   总结：
   Redisson 适合 Java 项目分布式限流，简单高效。如果只需单机限流或有统一网关，也可选其他方案。

# Resilience4j 是一个轻量级容错库，支持限流、熔断、重试、隔离、超时等容错模式。
   常见用法如下：
   1. 熔断（CircuitBreaker）
   自动检测故障，临时阻断调用，防止雪崩。
   2. 重试（Retry）
      失败时自动重试指定次数。
   3. 限流（RateLimiter）
      限制请求速率，防止过载。
   4. 隔离（Bulkhead）
      限制并发数，防止资源耗尽。
   5. 超时（TimeLimiter）
      限制方法执行时间，超时自动终止。
      Spring Boot 集成示例：
      // 熔断器配置
      @Bean
      public CircuitBreakerRegistry circuitBreakerRegistry() {
      return CircuitBreakerRegistry.ofDefaults();
      }
   
   // 业务方法加装饰器
   CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("serviceA");
   Supplier<String> decoratedSupplier = CircuitBreaker
   .decorateSupplier(circuitBreaker, () -> remoteService.call());
   
   // 调用
   String result = Try.ofSupplier(decoratedSupplier)
   .recover(throwable -> "fallback")
   .get();
   @CircuitBreaker(name = "serviceA", fallbackMethod = "fallback")
   public String callRemote() {
   // 远程调用
   }
   public String fallback(Throwable t) {
   return "fallback";
   }




# Spring Security Filter 与 HandlerInterceptor 执行顺序示例
1. 执行顺序说明
   Filter（包括 Spring Security）: 属于 Servlet 规范，在请求进入 Servlet 容器时首先执行
   HandlerInterceptor: 属于 Spring MVC 框架，在请求通过 Filter 链后，进入 DispatcherServlet 时执行
2. 示例代码
   2.1 自定义 Filter

@Component
@Order(1)
public class CustomFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                        FilterChain chain) throws IOException, ServletException {
        System.out.println("1. CustomFilter - 请求进入，安全检查前");
        chain.doFilter(request, response);
        System.out.println("6. CustomFilter - 响应返回，请求处理完成");
    }
}
2.2 Spring Security 配置
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/public/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .permitAll()
            );
        return http.build();
    }
}
2.3 自定义 HandlerInterceptor
@Component
public class CustomInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, 
                           HttpServletResponse response, 
                           Object handler) throws Exception {
        System.out.println("3. CustomInterceptor - preHandle，Controller执行前");
        return true; // 返回true继续执行，false中断执行
    }
    
    @Override
    public void postHandle(HttpServletRequest request, 
                          HttpServletResponse response, 
                          Object handler, 
                          ModelAndView modelAndView) throws Exception {
        System.out.println("4. CustomInterceptor - postHandle，Controller执行后");
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, 
                               HttpServletResponse response, 
                               Object handler, 
                               Exception ex) throws Exception {
        System.out.println("5. CustomInterceptor - afterCompletion，视图渲染后");
    }
}
2.4 WebMvc 配置注册拦截器
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private CustomInterceptor customInterceptor;
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(customInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/public/**");
    }
}

2.5 Controller 示例

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test() {
        System.out.println("4. TestController - 处理业务逻辑");
        return "success";
    }
    
    @GetMapping("/public/info")
    public String publicInfo() {
        System.out.println("4. TestController - 公共接口处理");
        return "public info";
    }
}

3. 请求处理流程示例
   当访问 /api/test（需要认证）时，执行顺序如下：
   1. CustomFilter - 请求进入，安全检查前
      2. Spring Security Filter - 执行认证和授权检查
      3. CustomInterceptor - preHandle，Controller执行前
      4. TestController - 处理业务逻辑
      5. CustomInterceptor - postHandle，Controller执行后
      6. CustomInterceptor - afterCompletion，视图渲染后
      7. CustomFilter - 响应返回，请求处理完成
   当访问 /public/info（公开接口）时，跳过 Spring Security 认证：
   1. CustomFilter - 请求进入，安全检查前
   3. CustomInterceptor - preHandle，Controller执行前
   4. TestController - 公共接口处理
   5. CustomInterceptor - postHandle，Controller执行后
   6. CustomInterceptor - afterCompletion，视图渲染后
   7. CustomFilter - 响应返回，请求处理完成

4. 关键要点
   Filter 在请求进入 Servlet 容器时执行，可用于全局处理（如编码、安全）
   Spring Security Filter 位于 Filter 链中，负责认证授权
   HandlerInterceptor 在请求通过 Filter 链后执行，用于框架层面的处理
   执行顺序：Filter → Spring Security → HandlerInterceptor → Controller



# Zipkin 与 Prometheus + Grafana 的对比：
相似点
监控工具：都是用于系统监控和问题诊断的工具
数据可视化：都提供 Web UI 进行数据展示
分布式系统支持：都适用于微服务和分布式架构
主要区别
Zipkin
专注领域：分布式追踪（Tracing）
核心功能：
调用链路追踪
服务间依赖分析
请求路径可视化
数据类型：跟踪请求在服务间的流转过程
Prometheus + Grafana
专注领域：指标监控（Metrics）和日志分析（Logging）
核心功能：
系统指标收集（CPU、内存、QPS等）
时间序列数据存储
多维度数据查询和告警
数据类型：数值型指标和时间序列数据
使用场景
Zipkin：适合排查跨服务调用问题、分析请求延迟
Prometheus + Grafana：适合监控系统性能、资源使用情况、业务指标
两者通常互补使用，而非替代关系。

# 不需要为 ThreadLocal 创建线程池。ThreadLocal 只是为每个已存在的线程维护独立的数据副本，并不会自动创建线程。它依赖于你应用中已有的线程（比如 Web 请求线程、异步任务线程等）。
如果你的场景只涉及主线程或单线程执行，ThreadLocal 只会为当前线程存储数据，不会额外创建线程。如果你需要并发处理任务，可以考虑线程池，但那是为了任务调度和资源管理，与 ThreadLocal 的使用无直接关系。



