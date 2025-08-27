package com.vijay.ecom_project.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private Jwt jwt = new Jwt();
    private Aws aws = new Aws();
    public static class Jwt{
        private String secret;
        private String expiration;

        public String getSecret() {
            return secret;
        }

        public void setSecret(String secret) {
            this.secret = secret;
        }

        public String getExpiration() {
            return expiration;
        }

        public void setExpiration(String expiration) {
            this.expiration = expiration;
        }
    }
    public static class Aws{
        private String s3Bucket;
        private String region;

        public String getBucket() {
            return s3Bucket;
        }

        public void setBucket(String bucket) {
            this.s3Bucket = bucket;
        }

        public String getRegion() {
            return region;
        }

        public void setS3Region(String region) {
            this.region = region;
        }
    }

    public Jwt getJwt() {
        return jwt;
    }

    public void setJwt(Jwt jwt) {
        this.jwt = jwt;
    }

    public Aws getAws() {
        return aws;
    }

    public void setAws(Aws aws) {
        this.aws = aws;
    }
}
