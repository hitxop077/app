package R;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p489q.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements GU39Hcg {
    public static final Object uTIfLNK0 = new Object();
    public static final ThreadFactory uYRSwDm = new MY3jR();
    public final T.RFQ3AA8 aXYSYCVY;
    public final Object dUI84;
    public final S.RFQ3AA8 eLbhX59K;
    public final p183g.W7Cnq5 eszJ2B0a;
    public final XR9Xco ivfTYNl;
    public final ExecutorService oZ7qYn;
    public final SFMiYa osx7Pl0E;
    public final List q1ORKN;
    public Set qLLw0g;
    public final Executor rjljd6i;
    public final VI3TfJlk zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[T.XbU7b.AAnYcst.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[T.XbU7b.AAnYcst.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[T.XbU7b.AAnYcst.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aXYSYCVY[T.XbU7b.AAnYcst.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[T.LNd998w.AAnYcst.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[T.LNd998w.AAnYcst.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[T.LNd998w.AAnYcst.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.njNibPNp.getAndIncrement())));
        }
    }

    public W7Cnq5(final p183g.W7Cnq5 w7Cnq5, Q.AAnYcst aAnYcst, ExecutorService executorService, Executor executor) {
        this(executorService, executor, w7Cnq5, new T.RFQ3AA8(w7Cnq5.q1ORKN(), aAnYcst), new S.RFQ3AA8(w7Cnq5), VI3TfJlk.eLbhX59K(), new XR9Xco(new Q.AAnYcst() { // from class: R.RFQ3AA8
            @Override // Q.AAnYcst
            public final Object get() {
                return W7Cnq5.ivfTYNl(w7Cnq5);
            }
        }), new SFMiYa());
    }

    public static /* synthetic */ S.AAnYcst ivfTYNl(p183g.W7Cnq5 w7Cnq5) {
        return new S.AAnYcst(w7Cnq5);
    }

    public static W7Cnq5 mTWLV() {
        return rJCQt16(p183g.W7Cnq5.uYRSwDm());
    }

    public static W7Cnq5 rJCQt16(p183g.W7Cnq5 w7Cnq5) {
        f5zilcb.VVpVRy.aXYSYCVY(w7Cnq5 != null, "Null is not a valid value of FirebaseApp.");
        return (W7Cnq5) w7Cnq5.zPJpxWz(GU39Hcg.class);
    }

    public final void bsO5Vo() {
        f5zilcb.VVpVRy.oZ7qYn(uTIfLNK0(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        f5zilcb.VVpVRy.oZ7qYn(oyaOvpOs(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        f5zilcb.VVpVRy.oZ7qYn(q1ORKN(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        f5zilcb.VVpVRy.aXYSYCVY(VI3TfJlk.oZ7qYn(uTIfLNK0()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        f5zilcb.VVpVRy.aXYSYCVY(VI3TfJlk.dUI84(q1ORKN()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final S.LNd998w c1pvtY(S.LNd998w lNd998w) throws HicDZW {
        T.LNd998w lNd998wZDWsfFRp = this.aXYSYCVY.zDWsfFRp(q1ORKN(), lNd998w.zDWsfFRp(), oyaOvpOs(), uTIfLNK0(), (lNd998w.zDWsfFRp() == null || lNd998w.zDWsfFRp().length() != 11) ? null : yxejkub().rjljd6i());
        int i10 = AAnYcst.eszJ2B0a[lNd998wZDWsfFRp.ivfTYNl().ordinal()];
        if (i10 == 1) {
            return lNd998w.rtsRj(lNd998wZDWsfFRp.eLbhX59K(), lNd998wZDWsfFRp.zDWsfFRp(), this.zDWsfFRp.aXYSYCVY(), lNd998wZDWsfFRp.aXYSYCVY().eLbhX59K(), lNd998wZDWsfFRp.aXYSYCVY().zDWsfFRp());
        }
        if (i10 == 2) {
            return lNd998w.rJCQt16("BAD CONFIG");
        }
        throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
    }

    public final Task dUI84() {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        oZ7qYn(new Bv3FS(hicDZW));
        return hicDZW.eszJ2B0a();
    }

    public final void eImdmIyv(Exception exc) {
        synchronized (this.dUI84) {
            try {
                Iterator it2 = this.q1ORKN.iterator();
                while (it2.hasNext()) {
                    if (((U080F) it2.next()).eszJ2B0a(exc)) {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void eTQUrp(String str) {
        this.zPJpxWz = str;
    }

    @Override // R.GU39Hcg
    public Task eszJ2B0a(final boolean z10) {
        bsO5Vo();
        Task taskOsx7Pl0E = osx7Pl0E();
        this.oZ7qYn.execute(new Runnable() { // from class: R.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.zPJpxWz(z10);
            }
        });
        return taskOsx7Pl0E;
    }

    @Override // R.GU39Hcg
    public Task getId() {
        bsO5Vo();
        String strUYRSwDm = uYRSwDm();
        if (strUYRSwDm != null) {
            return a4dh7ol.Lx1jI.osx7Pl0E(strUYRSwDm);
        }
        Task taskDUI84 = dUI84();
        this.oZ7qYn.execute(new Runnable() { // from class: R.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.zPJpxWz(false);
            }
        });
        return taskDUI84;
    }

    public final S.LNd998w jAM6dcNA() {
        S.LNd998w lNd998wZDWsfFRp;
        synchronized (uTIfLNK0) {
            try {
                R.AAnYcst aAnYcstEszJ2B0a = R.AAnYcst.eszJ2B0a(this.eszJ2B0a.q1ORKN(), "generatefid.lock");
                try {
                    lNd998wZDWsfFRp = this.eLbhX59K.zDWsfFRp();
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                } catch (Throwable th2) {
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return lNd998wZDWsfFRp;
    }

    public final void mK94T(S.LNd998w lNd998w) {
        synchronized (this.dUI84) {
            try {
                Iterator it2 = this.q1ORKN.iterator();
                while (it2.hasNext()) {
                    if (((U080F) it2.next()).aXYSYCVY(lNd998w)) {
                        it2.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n84TFkA9(S.LNd998w lNd998w) {
        synchronized (uTIfLNK0) {
            try {
                R.AAnYcst aAnYcstEszJ2B0a = R.AAnYcst.eszJ2B0a(this.eszJ2B0a.q1ORKN(), "generatefid.lock");
                try {
                    this.eLbhX59K.aXYSYCVY(lNd998w);
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                } catch (Throwable th2) {
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized void nyeBEo(S.LNd998w lNd998w, S.LNd998w lNd998w2) {
        if (this.qLLw0g.size() != 0 && !TextUtils.equals(lNd998w.zDWsfFRp(), lNd998w2.zDWsfFRp())) {
            Iterator it2 = this.qLLw0g.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                lNd998w2.zDWsfFRp();
                throw null;
            }
        }
    }

    public final void oZ7qYn(U080F u080f) {
        synchronized (this.dUI84) {
            this.q1ORKN.add(u080f);
        }
    }

    public final Task osx7Pl0E() {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        oZ7qYn(new Lx1jI(this.zDWsfFRp, hicDZW));
        return hicDZW.eszJ2B0a();
    }

    public String oyaOvpOs() {
        return this.eszJ2B0a.rJCQt16().ivfTYNl();
    }

    public String q1ORKN() {
        return this.eszJ2B0a.rJCQt16().aXYSYCVY();
    }

    public final S.LNd998w qLLw0g(S.LNd998w lNd998w) throws HicDZW {
        T.XbU7b xbU7bIvfTYNl = this.aXYSYCVY.ivfTYNl(q1ORKN(), lNd998w.zDWsfFRp(), oyaOvpOs(), lNd998w.osx7Pl0E());
        int i10 = AAnYcst.aXYSYCVY[xbU7bIvfTYNl.aXYSYCVY().ordinal()];
        if (i10 == 1) {
            return lNd998w.yxejkub(xbU7bIvfTYNl.eLbhX59K(), xbU7bIvfTYNl.zDWsfFRp(), this.zDWsfFRp.aXYSYCVY());
        }
        if (i10 == 2) {
            return lNd998w.rJCQt16("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new HicDZW("Firebase Installations Service is unavailable. Please try again later.", HicDZW.MY3jR.UNAVAILABLE);
        }
        eTQUrp(null);
        return lNd998w.jAM6dcNA();
    }

    public final void rjljd6i(boolean z10) {
        S.LNd998w lNd998wC1pvtY;
        S.LNd998w lNd998wJAM6dcNA = jAM6dcNA();
        try {
            if (lNd998wJAM6dcNA.rjljd6i() || lNd998wJAM6dcNA.q1ORKN()) {
                lNd998wC1pvtY = c1pvtY(lNd998wJAM6dcNA);
            } else {
                if (!z10 && !this.zDWsfFRp.osx7Pl0E(lNd998wJAM6dcNA)) {
                    return;
                }
                lNd998wC1pvtY = qLLw0g(lNd998wJAM6dcNA);
            }
            n84TFkA9(lNd998wC1pvtY);
            nyeBEo(lNd998wJAM6dcNA, lNd998wC1pvtY);
            if (lNd998wC1pvtY.qLLw0g()) {
                eTQUrp(lNd998wC1pvtY.zDWsfFRp());
            }
            if (lNd998wC1pvtY.rjljd6i()) {
                eImdmIyv(new HicDZW(HicDZW.MY3jR.BAD_CONFIG));
            } else if (lNd998wC1pvtY.zPJpxWz()) {
                eImdmIyv(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                mK94T(lNd998wC1pvtY);
            }
        } catch (HicDZW e10) {
            eImdmIyv(e10);
        }
    }

    public final S.LNd998w rtsRj() {
        S.LNd998w lNd998wZDWsfFRp;
        synchronized (uTIfLNK0) {
            try {
                R.AAnYcst aAnYcstEszJ2B0a = R.AAnYcst.eszJ2B0a(this.eszJ2B0a.q1ORKN(), "generatefid.lock");
                try {
                    lNd998wZDWsfFRp = this.eLbhX59K.zDWsfFRp();
                    if (lNd998wZDWsfFRp.zPJpxWz()) {
                        lNd998wZDWsfFRp = this.eLbhX59K.aXYSYCVY(lNd998wZDWsfFRp.oyaOvpOs(sMxPLer(lNd998wZDWsfFRp)));
                    }
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                } catch (Throwable th2) {
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcstEszJ2B0a.aXYSYCVY();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return lNd998wZDWsfFRp;
    }

    public final String sMxPLer(S.LNd998w lNd998w) {
        if ((!this.eszJ2B0a.mTWLV().equals("CHIME_ANDROID_SDK") && !this.eszJ2B0a.c1pvtY()) || !lNd998w.uTIfLNK0()) {
            return this.osx7Pl0E.eszJ2B0a();
        }
        String strOsx7Pl0E = yxejkub().osx7Pl0E();
        return TextUtils.isEmpty(strOsx7Pl0E) ? this.osx7Pl0E.eszJ2B0a() : strOsx7Pl0E;
    }

    public String uTIfLNK0() {
        return this.eszJ2B0a.rJCQt16().eLbhX59K();
    }

    public final synchronized String uYRSwDm() {
        return this.zPJpxWz;
    }

    public final S.AAnYcst yxejkub() {
        return (S.AAnYcst) this.ivfTYNl.get();
    }

    public final void zPJpxWz(final boolean z10) {
        S.LNd998w lNd998wRtsRj = rtsRj();
        if (z10) {
            lNd998wRtsRj = lNd998wRtsRj.mTWLV();
        }
        mK94T(lNd998wRtsRj);
        this.rjljd6i.execute(new Runnable() { // from class: R.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rjljd6i(z10);
            }
        });
    }

    public W7Cnq5(ExecutorService executorService, Executor executor, p183g.W7Cnq5 w7Cnq5, T.RFQ3AA8 rfq3aa8, S.RFQ3AA8 rfq3aa9, VI3TfJlk vI3TfJlk, XR9Xco xR9Xco, SFMiYa sFMiYa) {
        this.dUI84 = new Object();
        this.qLLw0g = new HashSet();
        this.q1ORKN = new ArrayList();
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = rfq3aa9;
        this.zDWsfFRp = vI3TfJlk;
        this.ivfTYNl = xR9Xco;
        this.osx7Pl0E = sFMiYa;
        this.oZ7qYn = executorService;
        this.rjljd6i = executor;
    }
}
