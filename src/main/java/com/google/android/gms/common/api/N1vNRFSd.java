package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import jcwfs78.IGWlX;
import jcwfs78.MHwrO;
import jcwfs78.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static final Set eszJ2B0a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends jcwfs78.N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MY3jR {
        public String dUI84;
        public Account eszJ2B0a;
        public View ivfTYNl;
        public String osx7Pl0E;
        public jcwfs78.GU39Hcg qLLw0g;
        public final Context rjljd6i;
        public RFQ3AA8 uTIfLNK0;
        public Looper uYRSwDm;
        public int zDWsfFRp;
        public final Set aXYSYCVY = new HashSet();
        public final Set eLbhX59K = new HashSet();
        public final Map oZ7qYn = new androidx.collection.MY3jR();
        public final Map zPJpxWz = new androidx.collection.MY3jR();
        public int q1ORKN = -1;
        public uchv3v.N1vNRFSd yxejkub = uchv3v.N1vNRFSd.jAM6dcNA();
        public com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR mTWLV = g0f7s.LNd998w.eLbhX59K;
        public final ArrayList rJCQt16 = new ArrayList();
        public final ArrayList jAM6dcNA = new ArrayList();

        public MY3jR(Context context) {
            this.rjljd6i = context;
            this.uYRSwDm = context.getMainLooper();
            this.osx7Pl0E = context.getPackageName();
            this.dUI84 = context.getClass().getName();
        }

        public MY3jR aXYSYCVY(AAnYcst aAnYcst) {
            f5zilcb.VVpVRy.uYRSwDm(aAnYcst, "Listener must not be null");
            this.rJCQt16.add(aAnYcst);
            return this;
        }

        public MY3jR eLbhX59K(RFQ3AA8 rfq3aa8) {
            f5zilcb.VVpVRy.uYRSwDm(rfq3aa8, "Listener must not be null");
            this.jAM6dcNA.add(rfq3aa8);
            return this;
        }

        public MY3jR eszJ2B0a(com.google.android.gms.common.api.MY3jR mY3jR) {
            f5zilcb.VVpVRy.uYRSwDm(mY3jR, "Api must not be null");
            this.zPJpxWz.put(mY3jR, null);
            List listEszJ2B0a = ((com.google.android.gms.common.api.MY3jR.N1vNRFSd) f5zilcb.VVpVRy.uYRSwDm(mY3jR.eLbhX59K(), "Base client builder must not be null")).eszJ2B0a(null);
            this.eLbhX59K.addAll(listEszJ2B0a);
            this.aXYSYCVY.addAll(listEszJ2B0a);
            return this;
        }

        public final f5zilcb.LNd998w ivfTYNl() {
            g0f7s.MY3jR mY3jR = g0f7s.MY3jR.i2VlO;
            Map map = this.zPJpxWz;
            com.google.android.gms.common.api.MY3jR mY3jR2 = g0f7s.LNd998w.dUI84;
            if (map.containsKey(mY3jR2)) {
                mY3jR = (g0f7s.MY3jR) this.zPJpxWz.get(mY3jR2);
            }
            return new f5zilcb.LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.oZ7qYn, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, mY3jR, false);
        }

        public N1vNRFSd zDWsfFRp() {
            f5zilcb.VVpVRy.aXYSYCVY(!this.zPJpxWz.isEmpty(), "must call addApi() to add at least one API");
            f5zilcb.LNd998w lNd998wIvfTYNl = ivfTYNl();
            Map mapQLLw0g = lNd998wIvfTYNl.qLLw0g();
            androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
            androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.common.api.MY3jR mY3jR3 = null;
            boolean z10 = false;
            for (com.google.android.gms.common.api.MY3jR mY3jR4 : this.zPJpxWz.keySet()) {
                Object obj = this.zPJpxWz.get(mY3jR4);
                boolean z11 = mapQLLw0g.get(mY3jR4) != null;
                mY3jR.put(mY3jR4, Boolean.valueOf(z11));
                MHwrO mHwrO = new MHwrO(mY3jR4, z11);
                arrayList.add(mHwrO);
                com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR abstractC0848MY3jR = (com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR) f5zilcb.VVpVRy.uTIfLNK0(mY3jR4.eszJ2B0a());
                com.google.android.gms.common.api.MY3jR.XbU7b xbU7bELbhX59K = abstractC0848MY3jR.eLbhX59K(this.rjljd6i, this.uYRSwDm, lNd998wIvfTYNl, obj, mHwrO, mHwrO);
                mY3jR2.put(mY3jR4.aXYSYCVY(), xbU7bELbhX59K);
                if (abstractC0848MY3jR.aXYSYCVY() == 1) {
                    z10 = obj != null;
                }
                if (xbU7bELbhX59K.eLbhX59K()) {
                    if (mY3jR3 != null) {
                        throw new IllegalStateException(mY3jR4.zDWsfFRp() + " cannot be used with " + mY3jR3.zDWsfFRp());
                    }
                    mY3jR3 = mY3jR4;
                }
            }
            if (mY3jR3 != null) {
                if (z10) {
                    throw new IllegalStateException("With using " + mY3jR3.zDWsfFRp() + ", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                }
                f5zilcb.VVpVRy.rtsRj(this.eszJ2B0a == null, lOwuPvixBgDWa.hwIahwZ, mY3jR3.zDWsfFRp());
                f5zilcb.VVpVRy.rtsRj(this.aXYSYCVY.equals(this.eLbhX59K), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", mY3jR3.zDWsfFRp());
            }
            ZQB7k zQB7k = new ZQB7k(this.rjljd6i, new ReentrantLock(), this.uYRSwDm, lNd998wIvfTYNl, this.yxejkub, this.mTWLV, mY3jR, this.rJCQt16, this.jAM6dcNA, mY3jR2, this.q1ORKN, ZQB7k.n84TFkA9(mY3jR2.values(), true), arrayList);
            synchronized (N1vNRFSd.eszJ2B0a) {
                N1vNRFSd.eszJ2B0a.add(zQB7k);
            }
            if (this.q1ORKN >= 0) {
                IGWlX.oyaOvpOs(this.qLLw0g).n84TFkA9(this.q1ORKN, zQB7k, this.uTIfLNK0);
            }
            return zQB7k;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 extends jcwfs78.SFMiYa {
    }

    public static Set rjljd6i() {
        Set set = eszJ2B0a;
        synchronized (set) {
        }
        return set;
    }

    public abstract com.google.android.gms.common.api.internal.MY3jR dUI84(com.google.android.gms.common.api.internal.MY3jR mY3jR);

    public abstract void ivfTYNl();

    public abstract void jAM6dcNA(AAnYcst aAnYcst);

    public abstract void mTWLV(AAnYcst aAnYcst);

    public abstract com.google.android.gms.common.api.internal.MY3jR oZ7qYn(com.google.android.gms.common.api.internal.MY3jR mY3jR);

    public abstract void osx7Pl0E(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract boolean q1ORKN();

    public abstract Looper qLLw0g();

    public abstract void rJCQt16(RFQ3AA8 rfq3aa8);

    public abstract void rtsRj(RFQ3AA8 rfq3aa8);

    public abstract boolean uTIfLNK0();

    public boolean uYRSwDm(jcwfs78.NUIvmoc nUIvmoc) {
        throw new UnsupportedOperationException();
    }

    public void yxejkub() {
        throw new UnsupportedOperationException();
    }

    public abstract void zDWsfFRp();

    public com.google.android.gms.common.api.MY3jR.XbU7b zPJpxWz(com.google.android.gms.common.api.MY3jR.RFQ3AA8 rfq3aa8) {
        throw new UnsupportedOperationException();
    }
}
