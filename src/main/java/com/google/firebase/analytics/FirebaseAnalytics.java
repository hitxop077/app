package com.google.firebase.analytics;

import R.W7Cnq5;
import a4dh7ol.Lx1jI;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import bcbyb2.LoWAB;
import com.google.android.gms.internal.measurement.Xad7syi;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p275j.AAnYcst;
import p275j.MY3jR;
import p275j.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics eLbhX59K;
    public ExecutorService aXYSYCVY;
    public final Xad7syi eszJ2B0a;

    public FirebaseAnalytics(Xad7syi xad7syi) {
        VVpVRy.uTIfLNK0(xad7syi);
        this.eszJ2B0a = xad7syi;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (eLbhX59K == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new FirebaseAnalytics(Xad7syi.ivfTYNl(context));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eLbhX59K;
    }

    public static LoWAB getScionFrontendApiImplementation(Context context, Bundle bundle) {
        Xad7syi xad7syiOsx7Pl0E = Xad7syi.osx7Pl0E(context, null, null, null, bundle);
        if (xad7syiOsx7Pl0E == null) {
            return null;
        }
        return new RFQ3AA8(xad7syiOsx7Pl0E);
    }

    public final void aXYSYCVY(String str, Bundle bundle) {
        this.eszJ2B0a.rtsRj(str, bundle);
    }

    public final void eLbhX59K(String str, String str2) {
        this.eszJ2B0a.eTQUrp(str, str2);
    }

    public final Task eszJ2B0a() {
        try {
            return Lx1jI.eLbhX59K(ivfTYNl(), new MY3jR(this));
        } catch (RuntimeException e10) {
            this.eszJ2B0a.rjljd6i(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return Lx1jI.ivfTYNl(e10);
        }
    }

    public final String getFirebaseInstanceId() {
        try {
            return (String) Lx1jI.aXYSYCVY(W7Cnq5.mTWLV().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    public final ExecutorService ivfTYNl() throws Throwable {
        FirebaseAnalytics firebaseAnalytics;
        synchronized (FirebaseAnalytics.class) {
            try {
                try {
                    if (this.aXYSYCVY == null) {
                        firebaseAnalytics = this;
                        firebaseAnalytics.aXYSYCVY = new AAnYcst(firebaseAnalytics, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                    } else {
                        firebaseAnalytics = this;
                    }
                    return firebaseAnalytics.aXYSYCVY;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    @Deprecated
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        this.eszJ2B0a.zPJpxWz(activity, str, str2);
    }
}
