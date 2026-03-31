package com.yupi.yuaicodemother.core.saver;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.yupi.yuaicodemother.exception.BusinessException;
import com.yupi.yuaicodemother.exception.ErrorCode;
import com.yupi.yuaicodemother.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 抽象代码保存器模板
 */
public abstract class CodeFileSaverTemplate<T> {

    //文件根目录
    private static final String FILE_SAVE_DIR = System.getProperty("user.dir") + "\\tmp\\code_output";

    /**
     * 模板代码，保存代码的标准流程
     * @param result 代码结果对象
     * @return 保存的目录
     */
    public final File saveCode(T result){
        //验证输入
        validateInput(result);
        //构建唯一目录
        String baseDirPath = buildUniqueDir();
        //保存文件
        saveFiles(result, baseDirPath);
        //返回目录对象
        return new File(baseDirPath);

    }

    /**
     * 保存单个文件
     * @param dirPath 目录路径
     * @param filename 文件名
     * @param content 文件内容
     */
    public final void writeToFile(String dirPath, String filename ,String content) {
        if(!StrUtil.isBlank(dirPath)){
            String filePath = dirPath + File.separator + filename;
            FileUtil.writeString( content, filePath, StandardCharsets.UTF_8);
        }

    }

    /**
     * 验证输入
     */
    protected void validateInput(T result){
        if (result == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "输入参数为空");
        }
    }

    /**
     * 构建唯一目录
     */
    protected String buildUniqueDir() {
        String codeType = getCodeType().getValue();
        String uniqueDir = StrUtil.format("{}_{}", codeType, IdUtil.getSnowflakeNextIdStr());
        String path = FILE_SAVE_DIR + File.separator + uniqueDir;
        FileUtil.mkdir(path);
        return path;
    }

    /**
     * 保存文件
     */
    protected abstract void saveFiles(T result, String baseDirPath);

    /**
     * 获取代码类型
     */
    protected abstract CodeGenTypeEnum getCodeType();
}
