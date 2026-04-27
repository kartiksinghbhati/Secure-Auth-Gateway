package com.kartik.bhati.secure.auth.config.message;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties({
        TwilioConfig.class
})
@AutoConfiguration
public class MessageAutoConfig {
}
