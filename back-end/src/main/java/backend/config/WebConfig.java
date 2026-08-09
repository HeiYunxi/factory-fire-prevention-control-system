package backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * back-end - WebConfig
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/Files/**")
                .addResourceLocations("file:D:/01. CQUPT/01/source/back-end/Files/");
    }
}

