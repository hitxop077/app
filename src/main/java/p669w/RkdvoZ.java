package p669w;

import E.JQAVH;
import F.RFQ3AA8;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.paytm.network.utils.RedirectTrail;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import p183g.W7Cnq5;
import p579t.Bv3FS;
import p610u.MY3jR;
import p640v.AAnYcst;
import p698x.XbU7b;
import p727y.N1vNRFSd;
import p727y.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class RkdvoZ {
    public final W7Cnq5 aXYSYCVY;
    public IMpOqqn dUI84;
    public final ZKBAd eLbhX59K;
    public final Context eszJ2B0a;
    public final Bv3FS mTWLV;
    public boolean oZ7qYn;
    public IMpOqqn osx7Pl0E;
    public final AAnYcst q1ORKN;
    public final C.W7Cnq5 qLLw0g;
    public final XbU7b rJCQt16;
    public VI3TfJlk rjljd6i;
    public final MY3jR uTIfLNK0;
    public final VVpVRy uYRSwDm;
    public final p579t.MY3jR yxejkub;
    public final I1KGSb0S zPJpxWz;
    public final long ivfTYNl = System.currentTimeMillis();
    public final QLaNltKD zDWsfFRp = new QLaNltKD();

    public RkdvoZ(W7Cnq5 w7Cnq5, I1KGSb0S i1KGSb0S, p579t.MY3jR mY3jR, ZKBAd zKBAd, AAnYcst aAnYcst, MY3jR mY3jR2, C.W7Cnq5 w7Cnq6, VVpVRy vVpVRy, Bv3FS bv3FS, XbU7b xbU7b) {
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = zKBAd;
        this.eszJ2B0a = w7Cnq5.q1ORKN();
        this.zPJpxWz = i1KGSb0S;
        this.yxejkub = mY3jR;
        this.q1ORKN = aAnYcst;
        this.uTIfLNK0 = mY3jR2;
        this.qLLw0g = w7Cnq6;
        this.uYRSwDm = vVpVRy;
        this.mTWLV = bv3FS;
        this.rJCQt16 = xbU7b;
    }

    public static String uYRSwDm() {
        return "19.2.0";
    }

    public static boolean yxejkub(String str, boolean z10) {
        if (z10) {
            return !TextUtils.isEmpty(str);
        }
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Configured not to require a build ID.");
        return true;
    }

    public void bsO5Vo(final String str) {
        this.rJCQt16.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rjljd6i.hOK23P5(str);
            }
        });
    }

    public void jAM6dcNA() {
        XbU7b.eLbhX59K();
        try {
            if (this.osx7Pl0E.zDWsfFRp()) {
                return;
            }
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Initialization marker file was not properly removed.");
        } catch (Exception e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }

    public void mTWLV(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.ivfTYNl;
        this.rJCQt16.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                RkdvoZ rkdvoZ = this.njNibPNp;
                rkdvoZ.rJCQt16.aXYSYCVY.zDWsfFRp(new Runnable() { // from class: w.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        rkdvoZ.rjljd6i.kOOHmYh(j, str);
                    }
                });
            }
        });
    }

    public void n84TFkA9(final String str, final String str2) {
        this.rJCQt16.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rjljd6i.m7KrVcu(str, str2);
            }
        });
    }

    public boolean oyaOvpOs(MY3jR mY3jR, JQAVH jqavh) {
        if (!yxejkub(mY3jR.aXYSYCVY, HicDZW.rjljd6i(this.eszJ2B0a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strELbhX59K = new GU39Hcg().eLbhX59K();
        try {
            this.dUI84 = new IMpOqqn("crash_marker", this.qLLw0g);
            this.osx7Pl0E = new IMpOqqn("initialization_marker", this.qLLw0g);
            U080F u080f = new U080F(strELbhX59K, this.qLLw0g, this.rJCQt16);
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.qLLw0g);
            F.MY3jR mY3jR2 = new F.MY3jR(RedirectTrail.MAX_SERIALIZED_LEN, new RFQ3AA8(10));
            this.mTWLV.aXYSYCVY(u080f);
            this.rjljd6i = new VI3TfJlk(this.eszJ2B0a, this.zPJpxWz, this.eLbhX59K, this.qLLw0g, this.dUI84, mY3jR, u080f, n1vNRFSd, ZnYtB8l.rjljd6i(this.eszJ2B0a, this.zPJpxWz, this.qLLw0g, mY3jR, n1vNRFSd, u080f, mY3jR2, jqavh, this.zDWsfFRp, this.uYRSwDm, this.rJCQt16), this.yxejkub, this.uTIfLNK0, this.uYRSwDm, this.rJCQt16);
            boolean zZPJpxWz = zPJpxWz();
            rjljd6i();
            this.rjljd6i.sMxPLer(strELbhX59K, Thread.getDefaultUncaughtExceptionHandler(), jqavh);
            if (!zZPJpxWz || !HicDZW.zDWsfFRp(this.eszJ2B0a)) {
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Successfully configured exception handler.");
                return true;
            }
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            uTIfLNK0(jqavh);
            return false;
        } catch (Exception e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Crashlytics was not started due to an exception during initialization", e10);
            this.rjljd6i = null;
            return false;
        }
    }

    public Task q1ORKN(final JQAVH jqavh) {
        return this.rJCQt16.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.qLLw0g(jqavh);
            }
        });
    }

    public final void qLLw0g(JQAVH jqavh) {
        XbU7b.eLbhX59K();
        rtsRj();
        try {
            try {
                this.q1ORKN.eszJ2B0a(new p640v.MY3jR() { // from class: w.H8UuVVi
                    @Override // p640v.MY3jR
                    public final void eszJ2B0a(String str) {
                        this.eszJ2B0a.mTWLV(str);
                    }
                });
                this.rjljd6i.sVizei();
                if (!jqavh.eszJ2B0a().aXYSYCVY.eszJ2B0a) {
                    p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.rjljd6i.eImdmIyv(jqavh)) {
                    p579t.W7Cnq5.osx7Pl0E().qLLw0g("Previous sessions could not be finalized.");
                }
                this.rjljd6i.yiLiUsMh(jqavh.aXYSYCVY());
                jAM6dcNA();
            } catch (Exception e10) {
                p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Crashlytics encountered a problem during asynchronous initialization.", e10);
                jAM6dcNA();
            }
        } catch (Throwable th2) {
            jAM6dcNA();
            throw th2;
        }
    }

    public void rJCQt16(final Throwable th2) {
        this.rJCQt16.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rjljd6i.jNLC3lHE(Thread.currentThread(), th2);
            }
        });
    }

    public final void rjljd6i() {
        try {
            this.oZ7qYn = Boolean.TRUE.equals((Boolean) this.rJCQt16.eszJ2B0a.eLbhX59K().submit(new Callable() { // from class: w.JmXmcSi
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.njNibPNp.rjljd6i.jAM6dcNA());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.oZ7qYn = false;
        }
    }

    public void rtsRj() {
        XbU7b.eLbhX59K();
        this.osx7Pl0E.eszJ2B0a();
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Initialization marker file was created.");
    }

    public boolean zPJpxWz() {
        return this.osx7Pl0E.eLbhX59K();
    }

    public final void uTIfLNK0(final JQAVH jqavh) {
        Future<?> futureSubmit = this.rJCQt16.eszJ2B0a.eLbhX59K().submit(new Runnable() { // from class: w.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.qLLw0g(jqavh);
            }
        });
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl(lkIInf.rsNpAhWTQLRxx, e12);
        }
    }
}
