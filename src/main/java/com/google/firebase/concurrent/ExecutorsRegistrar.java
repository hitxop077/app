package com.google.firebase.concurrent;

import Q.AAnYcst;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p368m.MY3jR;
import p489q.GMtmhHQ;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p489q.W7Cnq5;
import p489q.XR9Xco;
import p519r.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final XR9Xco eszJ2B0a = new XR9Xco(new AAnYcst() { // from class: r.NUIvmoc
        @Override // Q.AAnYcst
        public final Object get() {
            return ExecutorsRegistrar.uTIfLNK0(Executors.newFixedThreadPool(4, ExecutorsRegistrar.qLLw0g("Firebase Background", 10, ExecutorsRegistrar.rjljd6i())));
        }
    });
    public static final XR9Xco aXYSYCVY = new XR9Xco(new AAnYcst() { // from class: r.O5Z56VT6
        @Override // Q.AAnYcst
        public final Object get() {
            return ExecutorsRegistrar.uTIfLNK0(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.qLLw0g("Firebase Lite", 0, ExecutorsRegistrar.q1ORKN())));
        }
    });
    public static final XR9Xco eLbhX59K = new XR9Xco(new AAnYcst() { // from class: r.AXWzg4r
        @Override // Q.AAnYcst
        public final Object get() {
            return ExecutorsRegistrar.uTIfLNK0(Executors.newCachedThreadPool(ExecutorsRegistrar.zPJpxWz("Firebase Blocking", 11)));
        }
    });
    public static final XR9Xco zDWsfFRp = new XR9Xco(new AAnYcst() { // from class: r.JmXmcSi
        @Override // Q.AAnYcst
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.zPJpxWz("Firebase Scheduler", 0));
        }
    });

    public static /* synthetic */ ScheduledExecutorService dUI84(LNd998w lNd998w) {
        return (ScheduledExecutorService) eszJ2B0a.get();
    }

    public static /* synthetic */ ScheduledExecutorService eszJ2B0a(LNd998w lNd998w) {
        return (ScheduledExecutorService) aXYSYCVY.get();
    }

    public static /* synthetic */ ScheduledExecutorService ivfTYNl(LNd998w lNd998w) {
        return (ScheduledExecutorService) eLbhX59K.get();
    }

    public static StrictMode.ThreadPolicy q1ORKN() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    public static ThreadFactory qLLw0g(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new p519r.AAnYcst(str, i10, threadPolicy);
    }

    public static StrictMode.ThreadPolicy rjljd6i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i10 = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i10 >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    public static ScheduledExecutorService uTIfLNK0(ExecutorService executorService) {
        return new U080F(executorService, (ScheduledExecutorService) zDWsfFRp.get());
    }

    public static ThreadFactory zPJpxWz(String str, int i10) {
        return new p519r.AAnYcst(str, i10, null);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(RFQ3AA8.osx7Pl0E(GMtmhHQ.eszJ2B0a(MY3jR.class, ScheduledExecutorService.class), GMtmhHQ.eszJ2B0a(MY3jR.class, ExecutorService.class), GMtmhHQ.eszJ2B0a(MY3jR.class, Executor.class)).osx7Pl0E(new W7Cnq5() { // from class: r.Jg4Z0Io9
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return ExecutorsRegistrar.dUI84(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.osx7Pl0E(GMtmhHQ.eszJ2B0a(p368m.AAnYcst.class, ScheduledExecutorService.class), GMtmhHQ.eszJ2B0a(p368m.AAnYcst.class, ExecutorService.class), GMtmhHQ.eszJ2B0a(p368m.AAnYcst.class, Executor.class)).osx7Pl0E(new W7Cnq5() { // from class: r.XR9Xco
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return ExecutorsRegistrar.ivfTYNl(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.osx7Pl0E(GMtmhHQ.eszJ2B0a(p368m.RFQ3AA8.class, ScheduledExecutorService.class), GMtmhHQ.eszJ2B0a(p368m.RFQ3AA8.class, ExecutorService.class), GMtmhHQ.eszJ2B0a(p368m.RFQ3AA8.class, Executor.class)).osx7Pl0E(new W7Cnq5() { // from class: r.H8UuVVi
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return ExecutorsRegistrar.eszJ2B0a(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.ivfTYNl(GMtmhHQ.eszJ2B0a(p368m.LNd998w.class, Executor.class)).osx7Pl0E(new W7Cnq5() { // from class: r.LksRT6
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return PGzD6265.INSTANCE;
            }
        }).zDWsfFRp());
    }
}
