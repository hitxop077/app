package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZQB7k extends androidx.work.YcaGN {
    public Context aXYSYCVY;
    public AXWzg4r dUI84;
    public androidx.work.RFQ3AA8 eLbhX59K;
    public k5en3m.AAnYcst ivfTYNl;
    public androidx.work.impl.utils.ItX6BnZf oZ7qYn;
    public List osx7Pl0E;
    public final kotlinx.coroutines.QLaNltKD q1ORKN;
    public final v1rhqhyl.VVpVRy qLLw0g;
    public boolean rjljd6i = false;
    public WorkDatabase zDWsfFRp;
    public BroadcastReceiver.PendingResult zPJpxWz;
    public static final String uTIfLNK0 = androidx.work.H8UuVVi.rjljd6i("WorkManagerImpl");
    public static ZQB7k uYRSwDm = null;
    public static ZQB7k yxejkub = null;
    public static final Object mTWLV = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static boolean eszJ2B0a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements cep38wc.MY3jR {
        public MY3jR() {
        }

        @Override // cep38wc.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public androidx.work.QLaNltKD apply(List list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return ((weea2.JmXmcSi.RFQ3AA8) list.get(0)).ivfTYNl();
        }
    }

    public ZQB7k(Context context, androidx.work.RFQ3AA8 rfq3aa8, k5en3m.AAnYcst aAnYcst, WorkDatabase workDatabase, List list, AXWzg4r aXWzg4r, v1rhqhyl.VVpVRy vVpVRy) {
        Context applicationContext = context.getApplicationContext();
        if (AAnYcst.eszJ2B0a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        androidx.work.H8UuVVi.oZ7qYn(new androidx.work.H8UuVVi.MY3jR(rfq3aa8.zPJpxWz()));
        this.aXYSYCVY = applicationContext;
        this.ivfTYNl = aAnYcst;
        this.zDWsfFRp = workDatabase;
        this.dUI84 = aXWzg4r;
        this.qLLw0g = vVpVRy;
        this.eLbhX59K = rfq3aa8;
        this.osx7Pl0E = list;
        kotlinx.coroutines.QLaNltKD qLaNltKDOsx7Pl0E = AL02fFI.osx7Pl0E(aAnYcst);
        this.q1ORKN = qLaNltKDOsx7Pl0E;
        this.oZ7qYn = new androidx.work.impl.utils.ItX6BnZf(this.zDWsfFRp);
        LksRT6.ivfTYNl(list, this.dUI84, aAnYcst.zDWsfFRp(), this.zDWsfFRp, rfq3aa8);
        this.ivfTYNl.aXYSYCVY(new ForceStopRunnable(applicationContext, this));
        GMtmhHQ.eLbhX59K(qLaNltKDOsx7Pl0E, this.aXYSYCVY, rfq3aa8, workDatabase);
    }

    public static ZQB7k c1pvtY() {
        synchronized (mTWLV) {
            try {
                ZQB7k zQB7k = uYRSwDm;
                if (zQB7k != null) {
                    return zQB7k;
                }
                return yxejkub;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ZQB7k eImdmIyv(Context context) {
        ZQB7k zQB7kC1pvtY;
        synchronized (mTWLV) {
            try {
                zQB7kC1pvtY = c1pvtY();
                if (zQB7kC1pvtY == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zQB7kC1pvtY;
    }

    public static /* synthetic */ Unit oyaOvpOs(ZQB7k zQB7k) {
        m3u9lm.VVpVRy.eszJ2B0a(zQB7k.bsO5Vo());
        zQB7k.jdF33N().bsO5Vo().c1pvtY();
        LksRT6.osx7Pl0E(zQB7k.sMxPLer(), zQB7k.jdF33N(), zQB7k.nyeBEo());
        return Unit.INSTANCE;
    }

    public static void rtsRj(Context context, androidx.work.RFQ3AA8 rfq3aa8) {
        synchronized (mTWLV) {
            try {
                ZQB7k zQB7k = uYRSwDm;
                if (zQB7k != null && yxejkub != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (zQB7k == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (yxejkub == null) {
                        yxejkub = AL02fFI.eLbhX59K(applicationContext, rfq3aa8);
                    }
                    uYRSwDm = yxejkub;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.YcaGN
    public androidx.work.O0DWnU aXYSYCVY(String str, androidx.work.Lx1jI lx1jI, List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new EY5bX(this, str, lx1jI, list);
    }

    public Context bsO5Vo() {
        return this.aXYSYCVY;
    }

    public void ceTXybVl(weea2.VVpVRy vVpVRy, int i10) {
        this.ivfTYNl.aXYSYCVY(new androidx.work.impl.utils.Qq2TyU2J(this.dUI84, new RkdvoZ(vVpVRy), true, i10));
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 dUI84(String str) {
        return androidx.work.impl.utils.LNd998w.dUI84(str, this);
    }

    public AXWzg4r eTQUrp() {
        return this.dUI84;
    }

    public void egsKh(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (mTWLV) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.zPJpxWz;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.zPJpxWz = pendingResult;
                if (this.rjljd6i) {
                    pendingResult.finish();
                    this.zPJpxWz = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void fk0tr() {
        synchronized (mTWLV) {
            try {
                this.rjljd6i = true;
                BroadcastReceiver.PendingResult pendingResult = this.zPJpxWz;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.zPJpxWz = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public k5en3m.AAnYcst gA0EO() {
        return this.ivfTYNl;
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 ivfTYNl() {
        return androidx.work.impl.utils.LNd998w.ivfTYNl(this);
    }

    @Override // androidx.work.YcaGN
    public kh5243.N1vNRFSd jAM6dcNA(String str) {
        return androidx.work.impl.utils.EY5bX.eLbhX59K(this.zDWsfFRp, this.ivfTYNl, str);
    }

    public WorkDatabase jdF33N() {
        return this.zDWsfFRp;
    }

    public androidx.work.impl.utils.ItX6BnZf mK94T() {
        return this.oZ7qYn;
    }

    @Override // androidx.work.YcaGN
    public kh5243.N1vNRFSd mTWLV(String str) {
        return androidx.work.impl.utils.EY5bX.aXYSYCVY(this.zDWsfFRp, this.ivfTYNl, str);
    }

    public EY5bX n84TFkA9(String str, androidx.work.JQAVH jqavh, androidx.work.Qq2TyU2J qq2TyU2J) {
        return new EY5bX(this, str, jqavh == androidx.work.JQAVH.KEEP ? androidx.work.Lx1jI.KEEP : androidx.work.Lx1jI.REPLACE, Collections.singletonList(qq2TyU2J));
    }

    public List nyeBEo() {
        return this.osx7Pl0E;
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 oZ7qYn(UUID uuid) {
        return androidx.work.impl.utils.LNd998w.osx7Pl0E(uuid, this);
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 osx7Pl0E(String str) {
        return androidx.work.impl.utils.LNd998w.zPJpxWz(str, this);
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 qLLw0g(String str, androidx.work.JQAVH jqavh, androidx.work.Qq2TyU2J qq2TyU2J) {
        return jqavh == androidx.work.JQAVH.UPDATE ? B7egvu.eLbhX59K(this, str, qq2TyU2J) : n84TFkA9(str, jqavh, qq2TyU2J).eszJ2B0a();
    }

    @Override // androidx.work.YcaGN
    public androidx.lifecycle.ZKBAd rJCQt16(String str) {
        return androidx.work.impl.utils.Gyx10a.eszJ2B0a(this.zDWsfFRp.bsO5Vo().uTIfLNK0(str), weea2.JmXmcSi.eTQUrp, this.ivfTYNl);
    }

    public androidx.work.RFQ3AA8 sMxPLer() {
        return this.eLbhX59K;
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 uTIfLNK0(String str, androidx.work.Lx1jI lx1jI, List list) {
        return new EY5bX(this, str, lx1jI, list).eszJ2B0a();
    }

    public v1rhqhyl.VVpVRy wtGiK9b() {
        return this.qLLw0g;
    }

    @Override // androidx.work.YcaGN
    public androidx.lifecycle.ZKBAd yxejkub(UUID uuid) {
        return androidx.work.impl.utils.Gyx10a.eszJ2B0a(this.zDWsfFRp.bsO5Vo().rJCQt16(Collections.singletonList(uuid.toString())), new MY3jR(), this.ivfTYNl);
    }

    public void z3luKc() {
        androidx.work.UvR31Td.eszJ2B0a(sMxPLer().uYRSwDm(), "ReschedulingWork", new Function0() { // from class: androidx.work.impl.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZQB7k.oyaOvpOs(this.njNibPNp);
            }
        });
    }

    @Override // androidx.work.YcaGN
    public androidx.work.O0DWnU zDWsfFRp(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new EY5bX(this, list);
    }

    @Override // androidx.work.YcaGN
    public androidx.work.PGzD6265 zPJpxWz(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new EY5bX(this, list).eszJ2B0a();
    }
}
