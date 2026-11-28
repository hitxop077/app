package com.google.firebase.iid;

import O.Bv3FS;
import O.LNd998w;
import O.Lx1jI;
import O.SFMiYa;
import R.GU39Hcg;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import f5zilcb.VVpVRy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import ku.XbU7b;
import p183g.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FirebaseInstanceId {
    public static ScheduledExecutorService q1ORKN;
    public static AAnYcst zPJpxWz;
    public final W7Cnq5 aXYSYCVY;
    public boolean dUI84;
    public final SFMiYa eLbhX59K;
    public final Executor eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final List oZ7qYn;
    public final GU39Hcg osx7Pl0E;
    public final Lx1jI zDWsfFRp;
    public static final long rjljd6i = TimeUnit.HOURS.toSeconds(8);
    public static final Pattern qLLw0g = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId(W7Cnq5 w7Cnq5, SFMiYa sFMiYa, Executor executor, Executor executor2, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, GU39Hcg gU39Hcg) {
        this.dUI84 = false;
        this.oZ7qYn = new ArrayList();
        if (SFMiYa.eLbhX59K(w7Cnq5) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (zPJpxWz == null) {
                    zPJpxWz = new AAnYcst(w7Cnq5.q1ORKN());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = sFMiYa;
        this.zDWsfFRp = new Lx1jI(w7Cnq5, sFMiYa, aAnYcst, aAnYcst2, gU39Hcg);
        this.eszJ2B0a = executor2;
        this.ivfTYNl = new MY3jR(executor);
        this.osx7Pl0E = gU39Hcg;
    }

    public static Object eLbhX59K(Task task) throws InterruptedException {
        VVpVRy.uYRSwDm(task, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.eLbhX59K(LNd998w.njNibPNp, new OnCompleteListener(countDownLatch) { // from class: O.N1vNRFSd
            public final CountDownLatch njNibPNp;

            {
                this.njNibPNp = countDownLatch;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task2) {
                this.njNibPNp.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return qLLw0g(task);
    }

    public static FirebaseInstanceId getInstance(W7Cnq5 w7Cnq5) {
        ivfTYNl(w7Cnq5);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) w7Cnq5.zPJpxWz(FirebaseInstanceId.class);
        VVpVRy.uYRSwDm(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public static void ivfTYNl(W7Cnq5 w7Cnq5) {
        VVpVRy.oZ7qYn(w7Cnq5.rJCQt16().ivfTYNl(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        VVpVRy.oZ7qYn(w7Cnq5.rJCQt16().eLbhX59K(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        VVpVRy.oZ7qYn(w7Cnq5.rJCQt16().aXYSYCVY(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        VVpVRy.aXYSYCVY(oyaOvpOs(w7Cnq5.rJCQt16().eLbhX59K()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        VVpVRy.aXYSYCVY(rtsRj(w7Cnq5.rJCQt16().aXYSYCVY()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public static String mK94T(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? XbU7b.ANY_MARKER : str;
    }

    public static boolean oyaOvpOs(String str) {
        return str.contains(p497q7.SFMiYa.COLON);
    }

    public static Object qLLw0g(Task task) {
        if (task.jAM6dcNA()) {
            return task.uYRSwDm();
        }
        if (task.mTWLV()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.rJCQt16()) {
            throw new IllegalStateException(task.uTIfLNK0());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    public static boolean rJCQt16() {
        return Log.isLoggable("FirebaseInstanceId", 3);
    }

    public static boolean rtsRj(String str) {
        return qLLw0g.matcher(str).matches();
    }

    public final Object aXYSYCVY(Task task) throws IOException {
        try {
            return a4dh7ol.Lx1jI.aXYSYCVY(task, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    eTQUrp();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e10);
        }
    }

    public final /* synthetic */ Task bsO5Vo(String str, String str2, String str3, String str4) {
        zPJpxWz.oZ7qYn(q1ORKN(), str, str2, str4, this.eLbhX59K.eszJ2B0a());
        return a4dh7ol.Lx1jI.osx7Pl0E(new O.VVpVRy(str3, str4));
    }

    public final /* synthetic */ Task c1pvtY(final String str, final String str2, final String str3, final AAnYcst.MY3jR mY3jR) {
        return this.zDWsfFRp.zDWsfFRp(str, str2, str3).oyaOvpOs(this.eszJ2B0a, new a4dh7ol.GU39Hcg(this, str2, str3, str) { // from class: O.W7Cnq5
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final FirebaseInstanceId eszJ2B0a;
            public final String zDWsfFRp;

            {
                this.eszJ2B0a = this;
                this.aXYSYCVY = str2;
                this.eLbhX59K = str3;
                this.zDWsfFRp = str;
            }

            @Override // a4dh7ol.GU39Hcg
            public Task eszJ2B0a(Object obj) {
                return this.eszJ2B0a.bsO5Vo(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, (String) obj);
            }
        }).rjljd6i(O.GU39Hcg.njNibPNp, new OnSuccessListener(this, mY3jR) { // from class: O.HicDZW
            public final com.google.firebase.iid.AAnYcst.MY3jR aXYSYCVY;
            public final FirebaseInstanceId eszJ2B0a;

            {
                this.eszJ2B0a = this;
                this.aXYSYCVY = mY3jR;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Object obj) {
                this.eszJ2B0a.sMxPLer(this.aXYSYCVY, (Bv3FS) obj);
            }
        });
    }

    public W7Cnq5 dUI84() {
        return this.aXYSYCVY;
    }

    public final /* synthetic */ Task eImdmIyv(final String str, final String str2, Task task) {
        final String strOZ7qYn = oZ7qYn();
        final AAnYcst.MY3jR mY3jRMTWLV = mTWLV(str, str2);
        return !gA0EO(mY3jRMTWLV) ? a4dh7ol.Lx1jI.osx7Pl0E(new O.VVpVRy(strOZ7qYn, mY3jRMTWLV.eszJ2B0a)) : this.ivfTYNl.eszJ2B0a(str, str2, new MY3jR.InterfaceC0885MY3jR(this, strOZ7qYn, str, str2, mY3jRMTWLV) { // from class: O.XbU7b
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final FirebaseInstanceId eszJ2B0a;
            public final com.google.firebase.iid.AAnYcst.MY3jR ivfTYNl;
            public final String zDWsfFRp;

            {
                this.eszJ2B0a = this;
                this.aXYSYCVY = strOZ7qYn;
                this.eLbhX59K = str;
                this.zDWsfFRp = str2;
                this.ivfTYNl = mY3jRMTWLV;
            }

            @Override // com.google.firebase.iid.MY3jR.InterfaceC0885MY3jR
            public Task start() {
                return this.eszJ2B0a.c1pvtY(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
            }
        });
    }

    public synchronized void eTQUrp() {
        zPJpxWz.zDWsfFRp();
    }

    public void eszJ2B0a(P.MY3jR.InterfaceC0151MY3jR interfaceC0151MY3jR) {
        this.oZ7qYn.add(interfaceC0151MY3jR);
    }

    public boolean gA0EO(AAnYcst.MY3jR mY3jR) {
        return mY3jR == null || mY3jR.eLbhX59K(this.eLbhX59K.eszJ2B0a());
    }

    public boolean jAM6dcNA() {
        return this.eLbhX59K.dUI84();
    }

    public synchronized void jdF33N(long j10) {
        osx7Pl0E(new RFQ3AA8(this, Math.min(Math.max(30L, j10 + j10), rjljd6i)), j10);
        this.dUI84 = true;
    }

    public AAnYcst.MY3jR mTWLV(String str, String str2) {
        return zPJpxWz.osx7Pl0E(q1ORKN(), str, str2);
    }

    public synchronized void nyeBEo(boolean z10) {
        this.dUI84 = z10;
    }

    public String oZ7qYn() {
        try {
            zPJpxWz.rjljd6i(this.aXYSYCVY.jAM6dcNA());
            return (String) eLbhX59K(this.osx7Pl0E.getId());
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void osx7Pl0E(Runnable runnable, long j10) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (q1ORKN == null) {
                    q1ORKN = new ScheduledThreadPoolExecutor(1, new bmb3rm89.AAnYcst("FirebaseInstanceId"));
                }
                q1ORKN.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String q1ORKN() {
        return "[DEFAULT]".equals(this.aXYSYCVY.mTWLV()) ? "" : this.aXYSYCVY.jAM6dcNA();
    }

    public Task rjljd6i() {
        ivfTYNl(this.aXYSYCVY);
        return zPJpxWz(SFMiYa.eLbhX59K(this.aXYSYCVY), XbU7b.ANY_MARKER);
    }

    public final /* synthetic */ void sMxPLer(AAnYcst.MY3jR mY3jR, Bv3FS bv3FS) {
        String strEszJ2B0a = bv3FS.eszJ2B0a();
        if (mY3jR == null || !strEszJ2B0a.equals(mY3jR.eszJ2B0a)) {
            Iterator it2 = this.oZ7qYn.iterator();
            while (it2.hasNext()) {
                ((P.MY3jR.InterfaceC0151MY3jR) it2.next()).eszJ2B0a(strEszJ2B0a);
            }
        }
    }

    public String uTIfLNK0() {
        ivfTYNl(this.aXYSYCVY);
        AAnYcst.MY3jR mY3jRYxejkub = yxejkub();
        if (gA0EO(mY3jRYxejkub)) {
            wtGiK9b();
        }
        return AAnYcst.MY3jR.aXYSYCVY(mY3jRYxejkub);
    }

    public String uYRSwDm(String str, String str2) throws IOException {
        ivfTYNl(this.aXYSYCVY);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((Bv3FS) aXYSYCVY(zPJpxWz(str, str2))).eszJ2B0a();
        }
        throw new IOException("MAIN_THREAD");
    }

    public synchronized void wtGiK9b() {
        if (this.dUI84) {
            return;
        }
        jdF33N(0L);
    }

    public AAnYcst.MY3jR yxejkub() {
        return mTWLV(SFMiYa.eLbhX59K(this.aXYSYCVY), XbU7b.ANY_MARKER);
    }

    public String zDWsfFRp() {
        return uYRSwDm(SFMiYa.eLbhX59K(this.aXYSYCVY), XbU7b.ANY_MARKER);
    }

    public final Task zPJpxWz(final String str, String str2) {
        final String strMK94T = mK94T(str2);
        return a4dh7ol.Lx1jI.osx7Pl0E(null).q1ORKN(this.eszJ2B0a, new a4dh7ol.RFQ3AA8(this, str, strMK94T) { // from class: O.RFQ3AA8
            public final String aXYSYCVY;
            public final String eLbhX59K;
            public final FirebaseInstanceId eszJ2B0a;

            {
                this.eszJ2B0a = this;
                this.aXYSYCVY = str;
                this.eLbhX59K = strMK94T;
            }

            @Override // a4dh7ol.RFQ3AA8
            public Object eszJ2B0a(Task task) {
                return this.eszJ2B0a.eImdmIyv(this.aXYSYCVY, this.eLbhX59K, task);
            }
        });
    }

    public FirebaseInstanceId(W7Cnq5 w7Cnq5, Q.AAnYcst aAnYcst, Q.AAnYcst aAnYcst2, GU39Hcg gU39Hcg) {
        this(w7Cnq5, new SFMiYa(w7Cnq5.q1ORKN()), O.AAnYcst.aXYSYCVY(), O.AAnYcst.aXYSYCVY(), aAnYcst, aAnYcst2, gU39Hcg);
    }
}
