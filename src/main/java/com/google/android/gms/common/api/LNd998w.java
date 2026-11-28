package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import jcwfs78.CPitRVD;
import jcwfs78.HUx1xD;
import jcwfs78.KpPYc30;
import jcwfs78.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public final String aXYSYCVY;
    public final int dUI84;
    public final com.google.android.gms.common.api.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final jcwfs78.AAnYcst ivfTYNl;
    public final N1vNRFSd oZ7qYn;
    public final Looper osx7Pl0E;
    public final jcwfs78.O5Z56VT6 rjljd6i;
    public final com.google.android.gms.common.api.MY3jR.LNd998w zDWsfFRp;
    public final jcwfs78.XbU7b zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final MY3jR eLbhX59K = new C0846MY3jR().eszJ2B0a();
        public final Looper aXYSYCVY;
        public final jcwfs78.O5Z56VT6 eszJ2B0a;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0846MY3jR {
            public Looper aXYSYCVY;
            public jcwfs78.O5Z56VT6 eszJ2B0a;

            public C0846MY3jR aXYSYCVY(Looper looper) {
                f5zilcb.VVpVRy.uYRSwDm(looper, "Looper must not be null.");
                this.aXYSYCVY = looper;
                return this;
            }

            public C0846MY3jR eLbhX59K(jcwfs78.O5Z56VT6 o5z56vt6) {
                f5zilcb.VVpVRy.uYRSwDm(o5z56vt6, "StatusExceptionMapper must not be null.");
                this.eszJ2B0a = o5z56vt6;
                return this;
            }

            public MY3jR eszJ2B0a() {
                if (this.eszJ2B0a == null) {
                    this.eszJ2B0a = new jcwfs78.MY3jR();
                }
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = Looper.getMainLooper();
                }
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY);
            }
        }

        public MY3jR(jcwfs78.O5Z56VT6 o5z56vt6, Account account, Looper looper) {
            this.eszJ2B0a = o5z56vt6;
            this.aXYSYCVY = looper;
        }
    }

    public LNd998w(Activity activity, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, MY3jR mY3jR2) {
        this(activity, activity, mY3jR, lNd998w, mY3jR2);
    }

    public final jcwfs78.AAnYcst bsO5Vo() {
        return this.ivfTYNl;
    }

    public Context c1pvtY() {
        return this.eszJ2B0a;
    }

    public String eImdmIyv() {
        return this.aXYSYCVY;
    }

    public jcwfs78.Lx1jI eTQUrp(Object obj, String str) {
        return jcwfs78.Bv3FS.eszJ2B0a(obj, this.osx7Pl0E, str);
    }

    public final Task fk0tr(int i10, jcwfs78.JmXmcSi jmXmcSi) {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.zPJpxWz.jdF33N(this, i10, jmXmcSi, hicDZW, this.rjljd6i);
        return hicDZW.eszJ2B0a();
    }

    public final com.google.android.gms.common.api.internal.MY3jR gA0EO(int i10, com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        mY3jR.yxejkub();
        this.zPJpxWz.wtGiK9b(this, i10, mY3jR);
        return mY3jR;
    }

    public Task jAM6dcNA(jcwfs78.Lx1jI.MY3jR mY3jR, int i10) {
        f5zilcb.VVpVRy.uYRSwDm(mY3jR, "Listener key cannot be null.");
        return this.zPJpxWz.c1pvtY(this, mY3jR, i10);
    }

    public final HUx1xD jdF33N(Context context, Handler handler) {
        return new HUx1xD(context, handler, uTIfLNK0().eszJ2B0a());
    }

    public Looper mK94T() {
        return this.osx7Pl0E;
    }

    public Task mTWLV(jcwfs78.JmXmcSi jmXmcSi) {
        return fk0tr(0, jmXmcSi);
    }

    public String n84TFkA9(Context context) {
        return null;
    }

    public final int nyeBEo() {
        return this.dUI84;
    }

    public Task oyaOvpOs(jcwfs78.JmXmcSi jmXmcSi) {
        return fk0tr(1, jmXmcSi);
    }

    public N1vNRFSd q1ORKN() {
        return this.oZ7qYn;
    }

    public Task rJCQt16(jcwfs78.VI3TfJlk vI3TfJlk) {
        f5zilcb.VVpVRy.uTIfLNK0(vI3TfJlk);
        f5zilcb.VVpVRy.uYRSwDm(vI3TfJlk.eszJ2B0a.aXYSYCVY(), "Listener has already been released.");
        f5zilcb.VVpVRy.uYRSwDm(vI3TfJlk.aXYSYCVY.eszJ2B0a(), "Listener has already been released.");
        return this.zPJpxWz.sMxPLer(this, vI3TfJlk.eszJ2B0a, vI3TfJlk.aXYSYCVY, vI3TfJlk.eLbhX59K);
    }

    public com.google.android.gms.common.api.internal.MY3jR rtsRj(com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        gA0EO(1, mY3jR);
        return mY3jR;
    }

    public com.google.android.gms.common.api.MY3jR.LNd998w sMxPLer() {
        return this.zDWsfFRp;
    }

    public f5zilcb.LNd998w.MY3jR uTIfLNK0() {
        f5zilcb.LNd998w.MY3jR mY3jR = new f5zilcb.LNd998w.MY3jR();
        mY3jR.zDWsfFRp(null);
        mY3jR.eLbhX59K(Collections.EMPTY_SET);
        mY3jR.ivfTYNl(this.eszJ2B0a.getClass().getName());
        mY3jR.aXYSYCVY(this.eszJ2B0a.getPackageName());
        return mY3jR;
    }

    public Task uYRSwDm(jcwfs78.JmXmcSi jmXmcSi) {
        return fk0tr(2, jmXmcSi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.MY3jR.XbU7b wtGiK9b(Looper looper, KpPYc30 kpPYc30) {
        f5zilcb.LNd998w lNd998wEszJ2B0a = uTIfLNK0().eszJ2B0a();
        com.google.android.gms.common.api.MY3jR.XbU7b xbU7bELbhX59K = ((com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR) f5zilcb.VVpVRy.uTIfLNK0(this.eLbhX59K.eszJ2B0a())).eLbhX59K(this.eszJ2B0a, looper, lNd998wEszJ2B0a, this.zDWsfFRp, kpPYc30, kpPYc30);
        String strEImdmIyv = eImdmIyv();
        if (strEImdmIyv != null && (xbU7bELbhX59K instanceof f5zilcb.RFQ3AA8)) {
            ((f5zilcb.RFQ3AA8) xbU7bELbhX59K).yiLiUsMh(strEImdmIyv);
        }
        if (strEImdmIyv == null || !(xbU7bELbhX59K instanceof jcwfs78.VVpVRy)) {
            return xbU7bELbhX59K;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(xbU7bELbhX59K);
        throw null;
    }

    public com.google.android.gms.common.api.internal.MY3jR yxejkub(com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        gA0EO(0, mY3jR);
        return mY3jR;
    }

    public LNd998w(Activity activity, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, jcwfs78.O5Z56VT6 o5z56vt6) {
        MY3jR.C0846MY3jR c0846MY3jR = new MY3jR.C0846MY3jR();
        c0846MY3jR.eLbhX59K(o5z56vt6);
        c0846MY3jR.aXYSYCVY(activity.getMainLooper());
        this(activity, mY3jR, lNd998w, c0846MY3jR.eszJ2B0a());
    }

    public LNd998w(Context context, Activity activity, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, MY3jR mY3jR2) {
        String strN84TFkA9;
        f5zilcb.VVpVRy.uYRSwDm(context, "Null context is not permitted.");
        f5zilcb.VVpVRy.uYRSwDm(mY3jR, "Api must not be null.");
        f5zilcb.VVpVRy.uYRSwDm(mY3jR2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) f5zilcb.VVpVRy.uYRSwDm(context.getApplicationContext(), "The provided context did not have an application context.");
        this.eszJ2B0a = context2;
        if (Build.VERSION.SDK_INT >= 30) {
            strN84TFkA9 = context.getAttributionTag();
        } else {
            strN84TFkA9 = n84TFkA9(context);
        }
        this.aXYSYCVY = strN84TFkA9;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = lNd998w;
        this.osx7Pl0E = mY3jR2.aXYSYCVY;
        jcwfs78.AAnYcst aAnYcstEszJ2B0a = jcwfs78.AAnYcst.eszJ2B0a(mY3jR, lNd998w, strN84TFkA9);
        this.ivfTYNl = aAnYcstEszJ2B0a;
        this.oZ7qYn = new CPitRVD(this);
        jcwfs78.XbU7b xbU7bN84TFkA9 = jcwfs78.XbU7b.n84TFkA9(context2);
        this.zPJpxWz = xbU7bN84TFkA9;
        this.dUI84 = xbU7bN84TFkA9.q1ORKN();
        this.rjljd6i = mY3jR2.eszJ2B0a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            PGzD6265.n84TFkA9(activity, xbU7bN84TFkA9, aAnYcstEszJ2B0a);
        }
        xbU7bN84TFkA9.egsKh(this);
    }

    public LNd998w(Context context, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, Looper looper, jcwfs78.O5Z56VT6 o5z56vt6) {
        MY3jR.C0846MY3jR c0846MY3jR = new MY3jR.C0846MY3jR();
        c0846MY3jR.aXYSYCVY(looper);
        c0846MY3jR.eLbhX59K(o5z56vt6);
        this(context, mY3jR, lNd998w, c0846MY3jR.eszJ2B0a());
    }

    public LNd998w(Context context, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, MY3jR mY3jR2) {
        this(context, (Activity) null, mY3jR, lNd998w, mY3jR2);
    }

    public LNd998w(Context context, com.google.android.gms.common.api.MY3jR mY3jR, com.google.android.gms.common.api.MY3jR.LNd998w lNd998w, jcwfs78.O5Z56VT6 o5z56vt6) {
        MY3jR.C0846MY3jR c0846MY3jR = new MY3jR.C0846MY3jR();
        c0846MY3jR.eLbhX59K(o5z56vt6);
        this(context, mY3jR, lNd998w, c0846MY3jR.eszJ2B0a());
    }
}
