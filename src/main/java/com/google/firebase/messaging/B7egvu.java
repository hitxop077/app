package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class B7egvu {
    public static final long rjljd6i = TimeUnit.HOURS.toSeconds(8);
    public final Qq2TyU2J aXYSYCVY;
    public final AliKj1I eLbhX59K;
    public final Context eszJ2B0a;
    public final ZnYtB8l oZ7qYn;
    public final ScheduledExecutorService osx7Pl0E;
    public final FirebaseMessaging zDWsfFRp;
    public final Map ivfTYNl = new androidx.collection.MY3jR();
    public boolean dUI84 = false;

    public B7egvu(FirebaseMessaging firebaseMessaging, Qq2TyU2J qq2TyU2J, ZnYtB8l znYtB8l, AliKj1I aliKj1I, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zDWsfFRp = firebaseMessaging;
        this.aXYSYCVY = qq2TyU2J;
        this.oZ7qYn = znYtB8l;
        this.eLbhX59K = aliKj1I;
        this.eszJ2B0a = context;
        this.osx7Pl0E = scheduledExecutorService;
    }

    public static void aXYSYCVY(Task task) throws IOException {
        try {
            a4dh7ol.Lx1jI.aXYSYCVY(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean dUI84() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    public static /* synthetic */ B7egvu eszJ2B0a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Qq2TyU2J qq2TyU2J, AliKj1I aliKj1I) {
        return new B7egvu(firebaseMessaging, qq2TyU2J, ZnYtB8l.eszJ2B0a(context, scheduledExecutorService), aliKj1I, context, scheduledExecutorService);
    }

    public static Task ivfTYNl(final FirebaseMessaging firebaseMessaging, final Qq2TyU2J qq2TyU2J, final AliKj1I aliKj1I, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return a4dh7ol.Lx1jI.eLbhX59K(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.DrXCNOo9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return B7egvu.eszJ2B0a(context, scheduledExecutorService, firebaseMessaging, qq2TyU2J, aliKj1I);
            }
        });
    }

    public final void eLbhX59K(String str) throws IOException {
        aXYSYCVY(this.eLbhX59K.q1ORKN(this.zDWsfFRp.q1ORKN(), str));
    }

    public void mTWLV(long j10) {
        qLLw0g(new Db8eU7XV(this, this.eszJ2B0a, this.aXYSYCVY, Math.min(Math.max(30L, 2 * j10), rjljd6i)), j10);
        q1ORKN(true);
    }

    public synchronized boolean oZ7qYn() {
        return this.dUI84;
    }

    public boolean osx7Pl0E() {
        return this.oZ7qYn.aXYSYCVY() != null;
    }

    public synchronized void q1ORKN(boolean z10) {
        this.dUI84 = z10;
    }

    public void qLLw0g(Runnable runnable, long j10) {
        this.osx7Pl0E.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    public final void rjljd6i(VX4rr vX4rr) {
        synchronized (this.ivfTYNl) {
            try {
                String strIvfTYNl = vX4rr.ivfTYNl();
                if (this.ivfTYNl.containsKey(strIvfTYNl)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.ivfTYNl.get(strIvfTYNl);
                    a4dh7ol.HicDZW hicDZW = (a4dh7ol.HicDZW) arrayDeque.poll();
                    if (hicDZW != null) {
                        hicDZW.eLbhX59K(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.ivfTYNl.remove(strIvfTYNl);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uTIfLNK0() {
        if (oZ7qYn()) {
            return;
        }
        mTWLV(0L);
    }

    public void uYRSwDm() {
        if (osx7Pl0E()) {
            uTIfLNK0();
        }
    }

    public boolean yxejkub() {
        while (true) {
            synchronized (this) {
                try {
                    VX4rr vX4rrAXYSYCVY = this.oZ7qYn.aXYSYCVY();
                    if (vX4rrAXYSYCVY == null) {
                        dUI84();
                        return true;
                    }
                    if (!zPJpxWz(vX4rrAXYSYCVY)) {
                        return false;
                    }
                    this.oZ7qYn.zDWsfFRp(vX4rrAXYSYCVY);
                    rjljd6i(vX4rrAXYSYCVY);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void zDWsfFRp(String str) throws IOException {
        aXYSYCVY(this.eLbhX59K.uTIfLNK0(this.zDWsfFRp.q1ORKN(), str));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    public boolean zPJpxWz(VX4rr vX4rr) throws IOException {
        byte b10;
        try {
            String strAXYSYCVY = vX4rr.aXYSYCVY();
            int iHashCode = strAXYSYCVY.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strAXYSYCVY.equals("U")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (strAXYSYCVY.equals("S")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                eLbhX59K(vX4rr.eLbhX59K());
                if (dUI84()) {
                    vX4rr.eLbhX59K();
                }
            } else if (b10 != 1) {
                dUI84();
            } else {
                zDWsfFRp(vX4rr.eLbhX59K());
                if (dUI84()) {
                    vX4rr.eLbhX59K();
                }
            }
            return true;
        } catch (IOException e10) {
            if ("SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e10.getMessage()) || "TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                e10.getMessage();
                return false;
            }
            if (e10.getMessage() == null) {
                return false;
            }
            throw e10;
        }
    }
}
