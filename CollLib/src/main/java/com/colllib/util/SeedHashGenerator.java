package com.colllib.util;

/**
 * Standalone utility to generate correct password hashes for seed.sql.
 * Run this class ONCE to get the correct hash values.
 *
 * Usage:  javac -cp . SeedHashGenerator.java && java com.colllib.util.SeedHashGenerator
 *    Or:  Run from IDE as a main class
 *
 * Then copy the output into seed.sql.
 */
public class SeedHashGenerator {

    public static void main(String[] args) {
        System.out.println("=== CollLib Seed Password Hash Generator ===\n");

        // ─── Fixed salts (so seed.sql stays deterministic) ─────────
        String adminSalt  = "a1b2c3d4e5f6a7b8a1b2c3d4e5f6a7b8";
        String user1Salt  = "b2c3d4e5f6a7b8c9b2c3d4e5f6a7b8c9";
        String user2Salt  = "c3d4e5f6a7b8c9d0c3d4e5f6a7b8c9d0";
        String user3Salt  = "d4e5f6a7b8c9d0e1d4e5f6a7b8c9d0e1";

        String adminHash  = EncryptionUtil.hashPassword("Admin@123", adminSalt);
        String user1Hash  = EncryptionUtil.hashPassword("User@123",  user1Salt);
        String user2Hash  = EncryptionUtil.hashPassword("User@123",  user2Salt);
        String user3Hash  = EncryptionUtil.hashPassword("User@123",  user3Salt);

        System.out.println("-- Admin (admin@colllib.com / Admin@123)");
        System.out.println("   salt: " + adminSalt);
        System.out.println("   hash: " + adminHash);
        System.out.println();

        System.out.println("-- Luv Kumar Gajmer (luv@student... / User@123)");
        System.out.println("   salt: " + user1Salt);
        System.out.println("   hash: " + user1Hash);
        System.out.println();

        System.out.println("-- Hemraj Dahal (hemraj@student... / User@123)");
        System.out.println("   salt: " + user2Salt);
        System.out.println("   hash: " + user2Hash);
        System.out.println();

        System.out.println("-- Sita Sharma (sita@student... / User@123)");
        System.out.println("   salt: " + user3Salt);
        System.out.println("   hash: " + user3Hash);
        System.out.println();

        // ─── Print SQL to copy directly ─────────────────────────────
        System.out.println("\n=== Copy this into seed.sql ===\n");
        System.out.println(
            "INSERT INTO users (full_name, email, phone, password_hash, password_salt, date_of_birth, address, role, status)\n" +
            "VALUES\n" +
            "('System Administrator', 'admin@colllib.com', '9800000000',\n" +
            " '" + adminHash + "',\n" +
            " '" + adminSalt + "',\n" +
            " '1990-01-01', 'Itahari, Nepal', 'ADMIN', 'APPROVED'),\n\n" +
            "('Luv Kumar Gajmer', 'luv@student.iic.edu.np', '9801234567',\n" +
            " '" + user1Hash + "',\n" +
            " '" + user1Salt + "',\n" +
            " '2002-05-15', 'Itahari-6, Sunsari', 'USER', 'APPROVED'),\n\n" +
            "('Hemraj Dahal', 'hemraj@student.iic.edu.np', '9807654321',\n" +
            " '" + user2Hash + "',\n" +
            " '" + user2Salt + "',\n" +
            " '2001-08-22', 'Dharan-5, Sunsari', 'USER', 'APPROVED'),\n\n" +
            "('Sita Sharma', 'sita@student.iic.edu.np', '9812345678',\n" +
            " '" + user3Hash + "',\n" +
            " '" + user3Salt + "',\n" +
            " '2003-01-10', 'Biratnagar-3, Morang', 'USER', 'PENDING');\n"
        );
    }
}
