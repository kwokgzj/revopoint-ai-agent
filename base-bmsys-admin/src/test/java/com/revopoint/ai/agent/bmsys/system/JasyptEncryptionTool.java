package com.revopoint.ai.agent.bmsys.system;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.PBEConfig;
import org.jasypt.encryption.pbe.config.SimplePBEConfig;
import org.jasypt.salt.RandomSaltGenerator;
import org.jasypt.iv.RandomIvGenerator;
import java.util.Scanner;

public class JasyptEncryptionTool {
    
    private static final StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 根据配置初始化加密器
        configureEncryptor();
        
        System.out.println("Jasypt 加密/解密工具");
        System.out.println("算法: PBEWithMD5AndDES");
        System.out.println("配置: ");
        System.out.println(" - 密码: Revopoint^3d_Bmsys");
        System.out.println(" - 迭代次数: 1000");
        System.out.println(" - 随机盐生成器");
        System.out.println(" - 随机IV生成器");
        System.out.println(" - 输出类型: base64");
        System.out.println("----------------------------------");
        
        while (true) {
            System.out.println("\n请选择操作:");
            System.out.println("1. 加密文本");
            System.out.println("2. 解密文本");
            System.out.println("3. 退出");
            System.out.print("选择 (1/2/3): ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    System.out.print("请输入要加密的文本: ");
                    String plainText = scanner.nextLine();
                    String encryptedText = encrypt(plainText);
                    System.out.println("加密结果: " + encryptedText);
                    break;
                    
                case "2":
                    System.out.print("请输入要解密的文本: ");
                    String encryptedInput = scanner.nextLine();
                    try {
                        String decryptedText = decrypt(encryptedInput);
                        System.out.println("解密结果: " + decryptedText);
                    } catch (Exception e) {
                        System.out.println("解密失败: " + e.getMessage());
                    }
                    break;
                    
                case "3":
                    System.out.println("程序退出。");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("无效选择，请重新输入。");
            }
        }
    }
    
    /**
     * 根据提供的配置初始化加密器
     */
    private static void configureEncryptor() {
        SimplePBEConfig config = new SimplePBEConfig();
        config.setPassword("Revopoint^3d_Bmsys"); // 设置密码
        config.setAlgorithm("PBEWithMD5AndDES"); // 设置算法
        config.setKeyObtentionIterations(1000); // 设置迭代次数
        config.setPoolSize(1); // 设置池大小
        config.setSaltGenerator(new RandomSaltGenerator()); // 设置随机盐生成器
        config.setIvGenerator(new RandomIvGenerator()); // 设置随机IV生成器
//        config.setStringOutputType("base64"); // 设置输出类型为base64
        
        encryptor.setConfig(config);
    }
    
    /**
     * 加密文本
     * @param plainText 要加密的文本
     * @return 加密后的文本
     */
    public static String encrypt(String plainText) {
        return encryptor.encrypt(plainText);
    }
    
    /**
     * 解密文本
     * @param encryptedText 要解密的文本
     * @return 解密后的文本
     */
    public static String decrypt(String encryptedText) {
        return encryptor.decrypt(encryptedText);
    }
}