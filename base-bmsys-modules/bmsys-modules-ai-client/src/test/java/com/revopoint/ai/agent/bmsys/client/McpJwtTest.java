/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file McpJwtTest.java
 *   @brief Mcp测试
 *
 *   @author zhangjian
 *   @version 1.1.0
 *   @date 2025-07-07
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-07-07   | 1.1.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.client;

import com.google.common.collect.Lists;

import com.revopoint.ai.agent.bmsys.client.config.McpAuthProperties;
import com.revopoint.ai.agent.bmsys.client.controller.McpAuthController;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtPayload;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtProperties;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Mcp测试
 *
 * @author zhangjian
 * @date 2025/07/07 14:15
 **/
@SpringBootTest
public class McpJwtTest {


    McpAuthProperties mcpAuthProperties = new McpAuthProperties();

    /**
     * JWT工具类实例
     */
    private JwtHelper jwtHelper;

    @Before
    public void init() {
        JwtProperties jwtProperties = new JwtProperties();
        jwtProperties.setPublicKey("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAimtHGsqWybO1vyLi6PqEFTDPqXXLLaYmkNx6Rlsjlr4N85AUqGcGqI5NjyWpgOTc+PFvYL/l1bZXJCPwhlHRhJnEUYQKaYLiIxlykLJaHjyxlTOi5Fdw4s4pSKD7GPk1aGMOUwQkL0c13roreCiWDjxzzoRIb4dC33XXOxQuvN7VXMzd7g5q284wJz+YV4t5x3yACtEaNR1J35g/GHQpds1DilEDDpubiZrNZjSaoNviPtbx++fmWAoQ6CWXJVFLkRBXNneDckPQ6wrdUpLXK+4CzmVq3EagGoPh82cjUh+vN2KdbfLlN2aqDZEjNVx6vFMC8mj46holmEEhn78xQwIDAQAB");
        jwtProperties.setPrivateKey("MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCKa0caypbJs7W/IuLo+oQVMM+pdcstpiaQ3HpGWyOWvg3zkBSoZwaojk2PJamA5Nz48W9gv+XVtlckI/CGUdGEmcRRhAppguIjGXKQsloePLGVM6LkV3DizilIoPsY+TVoYw5TBCQvRzXeuit4KJYOPHPOhEhvh0Lfddc7FC683tVczN3uDmrbzjAnP5hXi3nHfIAK0Ro1HUnfmD8YdCl2zUOKUQMOm5uJms1mNJqg2+I+1vH75+ZYChDoJZclUUuREFc2d4NyQ9DrCt1Sktcr7gLOZWrcRqAag+HzZyNSH683Yp1t8uU3ZqoNkSM1XHq8UwLyaPjqGiWYQSGfvzFDAgMBAAECggEAIsTbsYEd60B28LIEqVzz/JasMvbhuG+51D1tgWq3P9AxlPKmHb7zTzefh8uADl5umyGaRoUtaEdLEEruye6XYGV3iLpQGzzDLOnhezMxq9K3ELFNw2mrc20xtYqqSBWhMr1fBb9Oj4mloHLHJIGdX6oTtNZJk6o4RAVHsRFaxBoejEz3tTRxLDx2Vz4LgK4Y2C5lS1hUl3kEpN37/0mnQ+fVJ96PivuoSovPMP3KWelf8OiFU5TZeHpupY1kJ3u40qK6Quu37DH4S8lytWzABHe7VN2kA7OrgJh95/F/kGSW8ux3hdG+EtdYDxjdXeWC4HDlHl90qDqIVzgZO3Sf0QKBgQC/tPBPfxp1oIJ4hmt3qUlVJpkHCw/cPzU3RacolemSNkBu8M67cQ/hv8a4qCxbJD7118hsBK0kM3+2BVtcWbG3orbkfyJ+fadiQKa+bvnUaiSYBDeuJ6Bo1ANgMbZQMmbCMR36q4+DsO4YZL08oHS184GdPnLGT3ZxipBb219dRwKBgQC410ytwBh3OiaSlyZhdGo9qURNFk9BItLj80G4x6+3yqgfF+lcVh36cjZ15G2GrwiRzFk5+2zwxmV7U1Dvy4gvN6nlFVqC43m++Xy+5RlYlFHVVe+FAyfMh4lFEelwGNiw8XBbr9zl2twM0PdJmS8K06Udbvf8ThRAm2JTkVaaJQKBgBWdM97yqKwMbcli9mjmaEM2d9hoceBWLAzQSJl11YDLpxYbBmPxymWcdq5JH78i5gpXytwK5u6G8+Y00mkmH7hhmxdGEkCKsD2Opn4gCwDc+sU87H4xL4/CH6NP14tRM26/lO63OxYQ87dCXGeie6YsDzgIW25qdSM2CTKiGC1vAoGAZfUssLLDTBDhcf66BwumBrk1mafys6U32tE1sW1EegbpUa1o5awDAUC61bDY0W//NB0aIqeTYgStuactf/gu+IylxF1Q/d3oK/WGX+4TWw8FTL4ITsB81Y71ownMUC8EaCXlqk2JdaiRtOgXX5uFnV09OM0bMSsIdNLBHAORV5kCgYEAlbvpJHnuQBswn9vJz63BvNfCzIdP7AQTIk+ybZe1mS6Op5YcZ64XAnH9k1XHdr/lFtlvfhS3is1QU1J0PwmHtdRa+Jw7fYyifJMaI1areLu8UrEIs8yh5+wwHB1OpUef0QRP3J1US/QbCn9NVt0yTuVtJ06JZyG51PO2gI5oGjw=");
        jwtProperties.setDefaultExpireTime(mcpAuthProperties.getMcpJwtExpiration());
        jwtProperties.setDefaultAudience(mcpAuthProperties.getMcpJwtAudience());
        jwtHelper = new JwtHelper(jwtProperties);
    }


    @Test
    public void testGenJwt() {
        JwtPayload jwtPayload = new JwtPayload();
        jwtPayload.setIss("mcp-dev");
        jwtPayload.setUserId("test-user");
        jwtPayload.setPermissions(List.of("*"));

        String token = jwtHelper.createToken(jwtPayload);
        System.out.println("token: " + token);
    }

}
