package com.yupi.yuaicodemother.utils;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class WebScreenshotUtilsTest {

    @Test
    void saveWebPageScreenshot() {
        String webUrl = "https://www.baidu.com";
        String screenshotPath = WebScreenshotUtils.saveWebPageScreenshot(webUrl);
        log.info("截图保存路径：{}", screenshotPath);
    }
}