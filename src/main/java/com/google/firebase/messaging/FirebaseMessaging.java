package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    public static ScheduledExecutorService mTWLV;
    public static ZQB7k uYRSwDm;
    public final P.MY3jR aXYSYCVY;
    public final Executor dUI84;
    public final Context eLbhX59K;
    public final p183g.W7Cnq5 eszJ2B0a;
    public final BgOcqi ivfTYNl;
    public final Executor oZ7qYn;
    public final MY3jR osx7Pl0E;
    public final Application.ActivityLifecycleCallbacks q1ORKN;
    public boolean qLLw0g;
    public final Task rjljd6i;
    public final AliKj1I zDWsfFRp;
    public final Qq2TyU2J zPJpxWz;
    public static final long uTIfLNK0 = TimeUnit.HOURS.toSeconds(8);
    public static Q.AAnYcst yxejkub = new Q.AAnYcst() { // from class: com.google.firebase.messaging.Gyx10a
        @Override // Q.AAnYcst
        public final Object get() {
            return FirebaseMessaging.ivfTYNl();
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public boolean aXYSYCVY;
        public M.AAnYcst eLbhX59K;
        public final M.LNd998w eszJ2B0a;
        public Boolean zDWsfFRp;

        public MY3jR(M.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR, M.MY3jR mY3jR2) {
            if (mY3jR.eLbhX59K()) {
                FirebaseMessaging.this.wtGiK9b();
            }
        }

        public synchronized void aXYSYCVY() {
            try {
                if (this.aXYSYCVY) {
                    return;
                }
                Boolean boolZDWsfFRp = zDWsfFRp();
                this.zDWsfFRp = boolZDWsfFRp;
                if (boolZDWsfFRp == null) {
                    M.AAnYcst aAnYcst = new M.AAnYcst() { // from class: com.google.firebase.messaging.RkdvoZ
                        @Override // M.AAnYcst
                        public final void eszJ2B0a(M.MY3jR mY3jR) {
                            FirebaseMessaging.MY3jR.eszJ2B0a(this.eszJ2B0a, mY3jR);
                        }
                    };
                    this.eLbhX59K = aAnYcst;
                    this.eszJ2B0a.aXYSYCVY(p183g.AAnYcst.class, aAnYcst);
                }
                this.aXYSYCVY = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized boolean eLbhX59K() {
            Boolean bool;
            try {
                aXYSYCVY();
                bool = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.eszJ2B0a.sMxPLer();
        }

        public final Boolean zDWsfFRp() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextQ1ORKN = FirebaseMessaging.this.eszJ2B0a.q1ORKN();
            SharedPreferences sharedPreferences = contextQ1ORKN.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextQ1ORKN.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextQ1ORKN.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging(p183g.W7Cnq5 w7Cnq5, P.MY3jR mY3jR, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg, Q.AAnYcst aAnYcst3, M.LNd998w lNd998w) {
        this(w7Cnq5, mY3jR, aAnYcst, aAnYcst2, gU39Hcg, aAnYcst3, lNd998w, new Qq2TyU2J(w7Cnq5.q1ORKN()));
    }

    public static /* synthetic */ void aXYSYCVY(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.c1pvtY()) {
            firebaseMessaging.wtGiK9b();
        }
    }

    public static /* synthetic */ void dUI84(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            EY5bX.bsO5Vo(cloudMessage.qLLw0g());
            firebaseMessaging.n84TFkA9();
        }
    }

    public static /* synthetic */ Task eszJ2B0a(FirebaseMessaging firebaseMessaging, String str, ZQB7k.MY3jR mY3jR, String str2) {
        mTWLV(firebaseMessaging.eLbhX59K).osx7Pl0E(firebaseMessaging.rJCQt16(), str, str2, firebaseMessaging.zPJpxWz.eszJ2B0a());
        if (mY3jR == null || !str2.equals(mY3jR.eszJ2B0a)) {
            firebaseMessaging.sMxPLer(str2);
        }
        return a4dh7ol.Lx1jI.osx7Pl0E(str2);
    }

    public static synchronized FirebaseMessaging getInstance(p183g.W7Cnq5 w7Cnq5) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) w7Cnq5.zPJpxWz(FirebaseMessaging.class);
        f5zilcb.VVpVRy.uYRSwDm(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ qszy7qz.JQAVH ivfTYNl() {
        return null;
    }

    public static synchronized ZQB7k mTWLV(Context context) {
        try {
            if (uYRSwDm == null) {
                uYRSwDm = new ZQB7k(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return uYRSwDm;
    }

    public static qszy7qz.JQAVH oyaOvpOs() {
        return (qszy7qz.JQAVH) yxejkub.get();
    }

    public static /* synthetic */ void rjljd6i(FirebaseMessaging firebaseMessaging, B7egvu b7egvu) {
        if (firebaseMessaging.c1pvtY()) {
            b7egvu.uYRSwDm();
        }
    }

    public static synchronized FirebaseMessaging yxejkub() {
        return getInstance(p183g.W7Cnq5.uYRSwDm());
    }

    public static /* synthetic */ void zDWsfFRp(FirebaseMessaging firebaseMessaging, a4dh7ol.HicDZW hicDZW) {
        firebaseMessaging.getClass();
        try {
            hicDZW.eLbhX59K(firebaseMessaging.q1ORKN());
        } catch (Exception e10) {
            hicDZW.aXYSYCVY(e10);
        }
    }

    public final void bsO5Vo() {
        UvR31Td.eLbhX59K(this.eLbhX59K);
        QLaNltKD.osx7Pl0E(this.eLbhX59K, this.zDWsfFRp, eTQUrp());
        if (eTQUrp()) {
            n84TFkA9();
        }
    }

    public boolean c1pvtY() {
        return this.osx7Pl0E.eLbhX59K();
    }

    public boolean eImdmIyv() {
        return this.zPJpxWz.dUI84();
    }

    public final boolean eTQUrp() {
        UvR31Td.eLbhX59K(this.eLbhX59K);
        if (!UvR31Td.zDWsfFRp(this.eLbhX59K)) {
            return false;
        }
        if (this.eszJ2B0a.zPJpxWz(p306k.MY3jR.class) != null) {
            return true;
        }
        return EY5bX.eszJ2B0a() && yxejkub != null;
    }

    public boolean gA0EO(ZQB7k.MY3jR mY3jR) {
        return mY3jR == null || mY3jR.aXYSYCVY(this.zPJpxWz.eszJ2B0a());
    }

    public Task jAM6dcNA() {
        P.MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR.eLbhX59K();
        }
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.dUI84.execute(new Runnable() { // from class: com.google.firebase.messaging.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.zDWsfFRp(this.njNibPNp, hicDZW);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public synchronized void jdF33N(long j10) {
        uTIfLNK0(new AL02fFI(this, Math.min(Math.max(30L, 2 * j10), uTIfLNK0)), j10);
        this.qLLw0g = true;
    }

    public synchronized void mK94T(boolean z10) {
        this.qLLw0g = z10;
    }

    public final void n84TFkA9() {
        this.zDWsfFRp.ivfTYNl().rjljd6i(this.dUI84, new OnSuccessListener() { // from class: com.google.firebase.messaging.XR9Xco
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.dUI84(this.eszJ2B0a, (CloudMessage) obj);
            }
        });
    }

    public final synchronized void nyeBEo() {
        if (!this.qLLw0g) {
            jdF33N(0L);
        }
    }

    public String q1ORKN() throws IOException {
        P.MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            try {
                return (String) a4dh7ol.Lx1jI.eszJ2B0a(mY3jR.eLbhX59K());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final ZQB7k.MY3jR mY3jRRtsRj = rtsRj();
        if (!gA0EO(mY3jRRtsRj)) {
            return mY3jRRtsRj.eszJ2B0a;
        }
        final String strELbhX59K = Qq2TyU2J.eLbhX59K(this.eszJ2B0a);
        try {
            return (String) a4dh7ol.Lx1jI.eszJ2B0a(this.ivfTYNl.aXYSYCVY(strELbhX59K, new BgOcqi.MY3jR() { // from class: com.google.firebase.messaging.H8UuVVi
                @Override // com.google.firebase.messaging.BgOcqi.MY3jR
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.eszJ2B0a;
                    return firebaseMessaging.zDWsfFRp.osx7Pl0E().oyaOvpOs(firebaseMessaging.oZ7qYn, new a4dh7ol.GU39Hcg() { // from class: com.google.firebase.messaging.LksRT6
                        @Override // a4dh7ol.GU39Hcg
                        public final Task eszJ2B0a(Object obj) {
                            return FirebaseMessaging.eszJ2B0a(firebaseMessaging, str, mY3jR, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public final String rJCQt16() {
        return "[DEFAULT]".equals(this.eszJ2B0a.mTWLV()) ? "" : this.eszJ2B0a.jAM6dcNA();
    }

    public ZQB7k.MY3jR rtsRj() {
        return mTWLV(this.eLbhX59K).zDWsfFRp(rJCQt16(), Qq2TyU2J.eLbhX59K(this.eszJ2B0a));
    }

    public final void sMxPLer(String str) {
        if ("[DEFAULT]".equals(this.eszJ2B0a.mTWLV())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                this.eszJ2B0a.mTWLV();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new VVpVRy(this.eLbhX59K).dUI84(intent);
        }
    }

    public void uTIfLNK0(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (mTWLV == null) {
                    mTWLV = new ScheduledThreadPoolExecutor(1, new bmb3rm89.AAnYcst(RkpDetection.RKP_TAG));
                }
                mTWLV.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context uYRSwDm() {
        return this.eLbhX59K;
    }

    public final void wtGiK9b() {
        P.MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        } else if (gA0EO(rtsRj())) {
            nyeBEo();
        }
    }

    public FirebaseMessaging(p183g.W7Cnq5 w7Cnq5, P.MY3jR mY3jR, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, R.GU39Hcg gU39Hcg, Q.AAnYcst aAnYcst3, M.LNd998w lNd998w, Qq2TyU2J qq2TyU2J) {
        this(w7Cnq5, mY3jR, aAnYcst3, lNd998w, qq2TyU2J, new AliKj1I(w7Cnq5, qq2TyU2J, aAnYcst, aAnYcst2, gU39Hcg), SFMiYa.osx7Pl0E(), SFMiYa.eLbhX59K(), SFMiYa.aXYSYCVY());
    }

    public FirebaseMessaging(p183g.W7Cnq5 w7Cnq5, P.MY3jR mY3jR, Q.AAnYcst aAnYcst, M.LNd998w lNd998w, Qq2TyU2J qq2TyU2J, AliKj1I aliKj1I, Executor executor, Executor executor2, Executor executor3) {
        this.qLLw0g = false;
        yxejkub = aAnYcst;
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = mY3jR;
        this.osx7Pl0E = new MY3jR(lNd998w);
        Context contextQ1ORKN = w7Cnq5.q1ORKN();
        this.eLbhX59K = contextQ1ORKN;
        VI3TfJlk vI3TfJlk = new VI3TfJlk();
        this.q1ORKN = vI3TfJlk;
        this.zPJpxWz = qq2TyU2J;
        this.zDWsfFRp = aliKj1I;
        this.ivfTYNl = new BgOcqi(executor);
        this.dUI84 = executor2;
        this.oZ7qYn = executor3;
        Context contextQ1ORKN2 = w7Cnq5.q1ORKN();
        if (contextQ1ORKN2 instanceof Application) {
            ((Application) contextQ1ORKN2).registerActivityLifecycleCallbacks(vI3TfJlk);
        } else {
            Objects.toString(contextQ1ORKN2);
        }
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(new P.MY3jR.InterfaceC0151MY3jR() { // from class: com.google.firebase.messaging.NUIvmoc
                @Override // P.MY3jR.InterfaceC0151MY3jR
                public final void eszJ2B0a(String str) {
                    this.eszJ2B0a.sMxPLer(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.aXYSYCVY(this.njNibPNp);
            }
        });
        Task taskIvfTYNl = B7egvu.ivfTYNl(this, qq2TyU2J, aliKj1I, contextQ1ORKN, SFMiYa.dUI84());
        this.rjljd6i = taskIvfTYNl;
        taskIvfTYNl.rjljd6i(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.AXWzg4r
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.rjljd6i(this.eszJ2B0a, (B7egvu) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.bsO5Vo();
            }
        });
    }
}
