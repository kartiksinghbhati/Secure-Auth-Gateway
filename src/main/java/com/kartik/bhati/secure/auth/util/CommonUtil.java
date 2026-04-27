package com.kartik.bhati.secure.auth.util;

import com.kartik.bhati.secure.auth.exception.MultipartFileException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@UtilityClass
public class CommonUtil {

    public static byte[] toByteArray(MultipartFile file) {
        try {
            return file.getBytes();
        } catch (IOException e) {
            log.error("Failed to read MultipartFile: ", e);
            throw new MultipartFileException("Failed to read MultipartFile");
        }
    }
}
