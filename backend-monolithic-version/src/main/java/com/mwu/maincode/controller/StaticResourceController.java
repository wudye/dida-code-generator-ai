package com.mwu.maincode.controller;

import com.mwu.maincode.pojo.constant.AppConstant;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.HandlerMapping;

import java.io.File;

/**
 * 静态资源服务实现
 * 静态资源服务实现
    静态资源服务实现是指通过后端代码（如 Spring Boot 控制器）提供对静态文件（如 HTML、CSS、JavaScript、图片等）的访问和管理功能。以下是其核心特点和实现方式：

            1. 核心功能
    文件访问：允许用户通过 HTTP 请求访问服务器上的静态文件。
    路径解析：动态解析请求路径，支持多级目录和文件名的灵活匹配。
    默认文件处理：自动返回目录下的默认文件（如 index.html ）。
    MIME 类型设置：根据文件扩展名动态设置正确的 Content-Type 响应头。
    错误处理：处理文件不存在或路径错误的情况，返回合适的 HTTP 状态码（如 404 或 500）
 * @author mwu
 * @date 2024/6/29
 */
@RestController
@RequestMapping("/static")
public class StaticResourceController {

    // 应用生成根目录（用于浏览）
    private static final String PREVIEW_ROOT_DIR = AppConstant.CODE_OUTPUT_ROOT_DIR;

    /**
     * 提供静态资源访问，支持目录重定向
     * 访问格式：http://localhost:8123/api/static/{deployKey}[/{fileName}]
     */

//    request.getRequestURI() 获取的是原始请求的 URI 路径，比如 /api/static/deployKey/some/path/file.txt，它反映了用户实际访问的完整路径。
//            request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE) 获取的是 Spring MVC 解析后、与控制器映射相关的路径部分，比如 /static/deployKey/some/path/file.txt，用于后续业务处理。
//    虽然在某些情况下两者值可能相同，但在有更复杂的路由或路径参数时，它们的值会不同。前者更原始，后者更适合做路径解析和资源定位
    @GetMapping("/{deployKey}/**")
    public ResponseEntity<Resource> serveStaticResource(
            @PathVariable String deployKey,
            HttpServletRequest request) {

        System.out.println(System.getProperty("user.dir"));

        try {
//            在 Spring MVC 中，当一个请求被映射到某个控制器方法时，Spring
//            会将与该请求相关的路径信息存储在 HttpServletRequest 的属性中。通过
//        request.getAttribute() 方法，可以根据属性名获取这些信息。这里的
//            PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE 表示的是当前请求路径中与控制器映射相关的部分。
//            例如，如果请求的 URL 是 http://localhost:8123/api/static/deployKey/some/path/file.txt`，
//            // 而控制器的映射路径是 /static/{deployKey}/**，那么 PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE
//            // 的值可能是/static/deployKey/some/path/file.txt`，即完整的匹配路径。

            String resourcePath = (String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE);

//            举例说明：假设 resourcePath 的初始值是 /static/deployKey123/some/path/file.txt，
//            而 deployKey 的值是 deployKey123，那么 ("/static/" + deployKey).length() 的结果是 20。
//            substring(20) 会从索引 20 开始截取字符串，最终 resourcePath 的值变为 /some/path/file.txt。

            resourcePath = resourcePath.substring(("/static/" + deployKey).length());

            // 如果是目录访问（不带斜杠），重定向到带斜杠的URL
            if (resourcePath.isEmpty()) {
//                具体来说，HttpHeaders 对象被用来设置响应头，其中通过 headers.add("Location", ...) 方法指定了重定向的目标地址。目标地址是当前请求的 URI 加上一个斜杠（/），以确保用户访问的是目录路径。
//                随后，ResponseEntity 被用来构造 HTTP 响应对象。通过将 HttpHeaders 和 HttpStatus.MOVED_PERMANENTLY（即 HTTP 状态码 301）传递给 ResponseEntity 的构造函数，代码生成了一个永久重定向的响应。
//                这段代码的主要目的是优化用户体验和路径规范化。例如，如果用户访问的是 http://localhost:8123/api/static/deployKey`，代码会将其重定向到 http://localhost:8123/api/static/deployKey/`，从而避免路径解析问题。

                HttpHeaders headers = new HttpHeaders();
                headers.add("Location", request.getRequestURI() + "/");
                return new ResponseEntity<>(headers, HttpStatus.MOVED_PERMANENTLY);
            }
            // 默认返回 index.html
            if (resourcePath.equals("/")) {
                resourcePath = "/index.html";
            }

            // 构建文件路径
            String filePath = PREVIEW_ROOT_DIR + "/" + deployKey + resourcePath;
            System.out.println("Serving file: " + filePath);
            File file = new File(filePath);
            if (!file.exists() || !file.isFile()) {
                return ResponseEntity.notFound().build();
            }
            Resource resource = new FileSystemResource(file);
            return ResponseEntity.ok()
                    .header("Content-Type", getContentTypeWithCharset(filePath))
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }
    }

    private String getContentTypeWithCharset(String filePath) {
        if (filePath.endsWith(".html")) return "text/html; charset=UTF-8";
        if (filePath.endsWith(".css")) return "text/css; charset=UTF-8";
        if (filePath.endsWith(".js")) return "application/javascript; charset=UTF-8";
        if (filePath.endsWith(".png")) return "image/png";
        if (filePath.endsWith(".jpg")) return "image/jpeg";
        return "application/octet-stream";
    }
}
    
