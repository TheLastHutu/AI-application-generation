package com.yupi.yuaicodemother.core;

import cn.hutool.core.io.FileUtil;
import com.yupi.yuaicodemother.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;


@SpringBootTest
class AiCodeGeneratorFacadeTest {

    @Resource
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;

    @Test
    void generateAndSaveCode() {
        File file = aiCodeGeneratorFacade.generateAndSaveCode("生成一个登录页面 总共不超过20行代码", CodeGenTypeEnum.MULTI_FILE);
        Assertions.assertNotNull(file);
    }

    @Test
    void generateAndSaveCodeStream() {
//        FileUtil.writeString("12312312", "1.txt", StandardCharsets.UTF_8);
        Flux<String> codeStream = aiCodeGeneratorFacade.generateAndSaveCodeStream("生成一个登录页面 总共不超过20行代码", CodeGenTypeEnum.MULTI_FILE);
        //阻塞等待所有的代码收集完成
        List<String> code = codeStream.collectList().block();
        //验证结果
        Assertions.assertNotNull(code);
        //拼接字符串，得到完整内容
        String endCode = String.join("", code);
        Assertions.assertNotNull(endCode);
    }
}