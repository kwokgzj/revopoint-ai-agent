/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file JwtHelpTest.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-04-28
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-04-28   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtProperties;
import org.junit.Before;
import org.junit.Test;

import java.util.Map;

/**
 * @author zhangjian
 * @date 2025/04/28 13:37
 **/
public class JwtHelpTest {

    JwtHelper jwtHelper;

    private String aud = "revopoint-agent-demo";

    @Before
    public void setUp() throws Exception {
        jwtHelper = new JwtHelper();


        JwtProperties jwtProperties = new JwtProperties();

        String privateKey = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCKa0caypbJs7W/IuLo+oQVMM+pdcstpiaQ3HpGWyOWvg3zkBSoZwaojk2PJamA5Nz48W9gv+XVtlckI/CGUdGEmcRRhAppguIjGXKQsloePLGVM6LkV3DizilIoPsY+TVoYw5TBCQvRzXeuit4KJYOPHPOhEhvh0Lfddc7FC683tVczN3uDmrbzjAnP5hXi3nHfIAK0Ro1HUnfmD8YdCl2zUOKUQMOm5uJms1mNJqg2+I+1vH75+ZYChDoJZclUUuREFc2d4NyQ9DrCt1Sktcr7gLOZWrcRqAag+HzZyNSH683Yp1t8uU3ZqoNkSM1XHq8UwLyaPjqGiWYQSGfvzFDAgMBAAECggEAIsTbsYEd60B28LIEqVzz/JasMvbhuG+51D1tgWq3P9AxlPKmHb7zTzefh8uADl5umyGaRoUtaEdLEEruye6XYGV3iLpQGzzDLOnhezMxq9K3ELFNw2mrc20xtYqqSBWhMr1fBb9Oj4mloHLHJIGdX6oTtNZJk6o4RAVHsRFaxBoejEz3tTRxLDx2Vz4LgK4Y2C5lS1hUl3kEpN37/0mnQ+fVJ96PivuoSovPMP3KWelf8OiFU5TZeHpupY1kJ3u40qK6Quu37DH4S8lytWzABHe7VN2kA7OrgJh95/F/kGSW8ux3hdG+EtdYDxjdXeWC4HDlHl90qDqIVzgZO3Sf0QKBgQC/tPBPfxp1oIJ4hmt3qUlVJpkHCw/cPzU3RacolemSNkBu8M67cQ/hv8a4qCxbJD7118hsBK0kM3+2BVtcWbG3orbkfyJ+fadiQKa+bvnUaiSYBDeuJ6Bo1ANgMbZQMmbCMR36q4+DsO4YZL08oHS184GdPnLGT3ZxipBb219dRwKBgQC410ytwBh3OiaSlyZhdGo9qURNFk9BItLj80G4x6+3yqgfF+lcVh36cjZ15G2GrwiRzFk5+2zwxmV7U1Dvy4gvN6nlFVqC43m++Xy+5RlYlFHVVe+FAyfMh4lFEelwGNiw8XBbr9zl2twM0PdJmS8K06Udbvf8ThRAm2JTkVaaJQKBgBWdM97yqKwMbcli9mjmaEM2d9hoceBWLAzQSJl11YDLpxYbBmPxymWcdq5JH78i5gpXytwK5u6G8+Y00mkmH7hhmxdGEkCKsD2Opn4gCwDc+sU87H4xL4/CH6NP14tRM26/lO63OxYQ87dCXGeie6YsDzgIW25qdSM2CTKiGC1vAoGAZfUssLLDTBDhcf66BwumBrk1mafys6U32tE1sW1EegbpUa1o5awDAUC61bDY0W//NB0aIqeTYgStuactf/gu+IylxF1Q/d3oK/WGX+4TWw8FTL4ITsB81Y71ownMUC8EaCXlqk2JdaiRtOgXX5uFnV09OM0bMSsIdNLBHAORV5kCgYEAlbvpJHnuQBswn9vJz63BvNfCzIdP7AQTIk+ybZe1mS6Op5YcZ64XAnH9k1XHdr/lFtlvfhS3is1QU1J0PwmHtdRa+Jw7fYyifJMaI1areLu8UrEIs8yh5+wwHB1OpUef0QRP3J1US/QbCn9NVt0yTuVtJ06JZyG51PO2gI5oGjw=";
        String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAimtHGsqWybO1vyLi6PqEFTDPqXXLLaYmkNx6Rlsjlr4N85AUqGcGqI5NjyWpgOTc+PFvYL/l1bZXJCPwhlHRhJnEUYQKaYLiIxlykLJaHjyxlTOi5Fdw4s4pSKD7GPk1aGMOUwQkL0c13roreCiWDjxzzoRIb4dC33XXOxQuvN7VXMzd7g5q284wJz+YV4t5x3yACtEaNR1J35g/GHQpds1DilEDDpubiZrNZjSaoNviPtbx++fmWAoQ6CWXJVFLkRBXNneDckPQ6wrdUpLXK+4CzmVq3EagGoPh82cjUh+vN2KdbfLlN2aqDZEjNVx6vFMC8mj46holmEEhn78xQwIDAQAB";

        if (StrUtil.isEmpty(privateKey)) {
            Map<String, String> keyPair = JwtHelper.generateKeyPair();
            privateKey = keyPair.get("privateKey");
            publicKey = keyPair.get("publicKey");
        }
        System.out.println("私钥：" + privateKey);
        System.out.println("公钥：" + publicKey);


        jwtProperties.setPublicKey(publicKey);
        jwtProperties.setPrivateKey(privateKey);

        jwtProperties.setDefaultAudience(aud);
        jwtHelper.setJwtProperties(jwtProperties);

        jwtHelper.init();
    }


    @Test
    public void testJwtCreate() {
//        Map<String, String> keyPair = JwtHelper.generateKeyPair();
//        System.out.println("私钥：" + keyPair.get("privateKey"));
//        System.out.println("公钥：" + keyPair.get("publicKey"));

        System.out.println("目标系统： " + aud);
        JwtPayload jwtPayload = new JwtPayload();
        jwtPayload.setAud(aud);
        jwtPayload.setExp(9999 * 86400L);
        jwtPayload.setUserId("TEST-USER-XIAOZHI");
        jwtPayload.setJobNumber("2025123456");
        jwtPayload.setUserName("小知");

        System.out.println("测试用户信息：" + JSONUtil.toJsonStr(jwtPayload));

        String token = jwtHelper.createToken(jwtPayload);
        System.out.println("生成的token: " + token);

    }

    @Test
    public void testJwtKeyGen() {
        Map<String, String> keyPair = JwtHelper.generateKeyPair();
        System.out.println("私钥：" + keyPair.get("privateKey"));
        System.out.println("公钥：" + keyPair.get("publicKey"));
    }

}
