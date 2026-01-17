package com.payroll;

import com.payroll.util.PasswordUtil;

public class GenerateHash {
    public static void main(String[] args) {
        System.out.println(PasswordUtil.hashPassword("admin123"));
    }
}
