package com.example.learning;

import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.Test;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTests {

    @Test
    public void testGen() {
        Map<String, Object> claims = new HashMap();
        claims.put("id", 1);
        claims.put("username", "张三");

        String token = JWT.create()
                .withClaim("user",claims)  //添加载荷
                .withExpiresAt(new Date(System.currentTimeMillis() + 100*60*60*12))  //设置过期时间
                .sign(Algorithm.HMAC256("learningtest"));  //执行算法，配置密钥
        System.out.println(token);
    }

    //eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IuW8oOS4iSJ9LCJleHAiOjE3NTYyMDAzNDd9.EwAKivtmESjtx1Vv6cwWDSdqTpiIpbxlH6oHA3azESU
    @Test
    public void testParse() {
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"+
                ".eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IuW8oOS4iSJ9LCJleHAiOjE3NTYyMDAzNDd9"+
                ".EwAKivtmESjtx1Vv6cwWDSdqTpiIpbxlH6oHA3azESU";
        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("learningtest")).build();  //验证token，隔行给一个解析后的JWT对象
        DecodedJWT jwt = jwtVerifier.verify(token);
        Map<String, Claim> claims = jwt.getClaims();
        System.out.println(claims.get("user"));
    }


}
