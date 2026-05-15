package com.skincareshop;

public class Main {
    public static void main(String[] args) {
        try {
            DesktopLauncher.main(args);
        } catch (Throwable t) {
            t.printStackTrace();
            System.err.println("Fatal error during launch: " + t.getMessage());
        }
    }
}
