package com.google.firebase.messaging;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static Executor aXYSYCVY() {
        return eszJ2B0a("Firebase-Messaging-File-Io");
    }

    public static ScheduledExecutorService dUI84() {
        return new ScheduledThreadPoolExecutor(1, new bmb3rm89.AAnYcst("Firebase-Messaging-Topics-Io"));
    }

    public static ScheduledExecutorService eLbhX59K() {
        return new ScheduledThreadPoolExecutor(1, new bmb3rm89.AAnYcst("Firebase-Messaging-Init"));
    }

    public static Executor eszJ2B0a(String str) {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bmb3rm89.AAnYcst(str));
    }

    public static ExecutorService ivfTYNl() {
        return Executors.newSingleThreadExecutor(new bmb3rm89.AAnYcst("Firebase-Messaging-Network-Io"));
    }

    public static ExecutorService osx7Pl0E() {
        return Executors.newSingleThreadExecutor(new bmb3rm89.AAnYcst("Firebase-Messaging-Task"));
    }

    public static ExecutorService zDWsfFRp() {
        return X.AAnYcst.eszJ2B0a().eszJ2B0a(new bmb3rm89.AAnYcst("Firebase-Messaging-Intent-Handle"), X.RFQ3AA8.HIGH_SPEED);
    }
}
