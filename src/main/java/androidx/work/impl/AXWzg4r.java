package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r implements w9r8y.MY3jR {
    public static final String q1ORKN = androidx.work.H8UuVVi.rjljd6i("Processor");
    public Context aXYSYCVY;
    public androidx.work.RFQ3AA8 eLbhX59K;
    public WorkDatabase ivfTYNl;
    public k5en3m.AAnYcst zDWsfFRp;
    public Map dUI84 = new HashMap();
    public Map osx7Pl0E = new HashMap();
    public Set rjljd6i = new HashSet();
    public final List zPJpxWz = new ArrayList();
    public PowerManager.WakeLock eszJ2B0a = null;
    public final Object qLLw0g = new Object();
    public Map oZ7qYn = new HashMap();

    public AXWzg4r(Context context, androidx.work.RFQ3AA8 rfq3aa8, k5en3m.AAnYcst aAnYcst, WorkDatabase workDatabase) {
        this.aXYSYCVY = context;
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = workDatabase;
    }

    public static /* synthetic */ weea2.JmXmcSi aXYSYCVY(AXWzg4r aXWzg4r, ArrayList arrayList, String str) {
        arrayList.addAll(aXWzg4r.ivfTYNl.sMxPLer().eLbhX59K(str));
        return aXWzg4r.ivfTYNl.bsO5Vo().sMxPLer(str);
    }

    public static /* synthetic */ void eLbhX59K(AXWzg4r aXWzg4r, weea2.VVpVRy vVpVRy, boolean z10) {
        synchronized (aXWzg4r.qLLw0g) {
            try {
                Iterator it2 = aXWzg4r.zPJpxWz.iterator();
                while (it2.hasNext()) {
                    ((XbU7b) it2.next()).eszJ2B0a(vVpVRy, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean rjljd6i(String str, Q5YIo q5YIo, int i10) {
        if (q5YIo == null) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, "WorkerWrapper could not be found for " + str);
            return false;
        }
        q5YIo.yxejkub(i10);
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public static /* synthetic */ void zDWsfFRp(AXWzg4r aXWzg4r, kh5243.N1vNRFSd n1vNRFSd, Q5YIo q5YIo) {
        boolean zBooleanValue;
        aXWzg4r.getClass();
        try {
            zBooleanValue = ((Boolean) n1vNRFSd.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        aXWzg4r.q1ORKN(q5YIo, zBooleanValue);
    }

    public weea2.JmXmcSi dUI84(String str) {
        synchronized (this.qLLw0g) {
            try {
                Q5YIo q5YIoOZ7qYn = oZ7qYn(str);
                if (q5YIoOZ7qYn == null) {
                    return null;
                }
                return q5YIoOZ7qYn.uTIfLNK0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w9r8y.MY3jR
    public void eszJ2B0a(String str, androidx.work.Bv3FS bv3FS) {
        synchronized (this.qLLw0g) {
            try {
                androidx.work.H8UuVVi.ivfTYNl().osx7Pl0E(q1ORKN, "Moving WorkSpec (" + str + ") to the foreground");
                Q5YIo q5YIo = (Q5YIo) this.dUI84.remove(str);
                if (q5YIo != null) {
                    if (this.eszJ2B0a == null) {
                        PowerManager.WakeLock wakeLockAXYSYCVY = androidx.work.impl.utils.AfGFIA.aXYSYCVY(this.aXYSYCVY, "ProcessorForegroundLck");
                        this.eszJ2B0a = wakeLockAXYSYCVY;
                        wakeLockAXYSYCVY.acquire();
                    }
                    this.osx7Pl0E.put(str, q5YIo);
                    fc6oya3h.RFQ3AA8.jAM6dcNA(this.aXYSYCVY, androidx.work.impl.foreground.MY3jR.osx7Pl0E(this.aXYSYCVY, q5YIo.q1ORKN(), bv3FS));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void ivfTYNl(XbU7b xbU7b) {
        synchronized (this.qLLw0g) {
            this.zPJpxWz.add(xbU7b);
        }
    }

    public final void jAM6dcNA() {
        synchronized (this.qLLw0g) {
            try {
                if (this.osx7Pl0E.isEmpty()) {
                    try {
                        this.aXYSYCVY.startService(androidx.work.impl.foreground.MY3jR.dUI84(this.aXYSYCVY));
                    } catch (Throwable th2) {
                        androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(q1ORKN, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.eszJ2B0a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.eszJ2B0a = null;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public boolean mTWLV(RkdvoZ rkdvoZ, WorkerParameters.MY3jR mY3jR) throws Throwable {
        Throwable th2;
        weea2.VVpVRy vVpVRyEszJ2B0a = rkdvoZ.eszJ2B0a();
        final String strAXYSYCVY = vVpVRyEszJ2B0a.aXYSYCVY();
        final ArrayList arrayList = new ArrayList();
        weea2.JmXmcSi jmXmcSi = (weea2.JmXmcSi) this.ivfTYNl.runInTransaction(new Callable() { // from class: androidx.work.impl.Gyx10a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AXWzg4r.aXYSYCVY(this.njNibPNp, arrayList, strAXYSYCVY);
            }
        });
        if (jmXmcSi == null) {
            androidx.work.H8UuVVi.ivfTYNl().qLLw0g(q1ORKN, "Didn't find WorkSpec for id " + vVpVRyEszJ2B0a);
            uYRSwDm(vVpVRyEszJ2B0a, false);
            return false;
        }
        synchronized (this.qLLw0g) {
            try {
                try {
                    try {
                        if (qLLw0g(strAXYSYCVY)) {
                            Set set = (Set) this.oZ7qYn.get(strAXYSYCVY);
                            if (((RkdvoZ) set.iterator().next()).eszJ2B0a().eszJ2B0a() == vVpVRyEszJ2B0a.eszJ2B0a()) {
                                set.add(rkdvoZ);
                                androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, "Work " + vVpVRyEszJ2B0a + " is already enqueued for processing");
                            } else {
                                uYRSwDm(vVpVRyEszJ2B0a, false);
                            }
                            return false;
                        }
                        if (jmXmcSi.osx7Pl0E() != vVpVRyEszJ2B0a.eszJ2B0a()) {
                            uYRSwDm(vVpVRyEszJ2B0a, false);
                            return false;
                        }
                        final Q5YIo q5YIoEszJ2B0a = new Q5YIo.MY3jR(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this, this.ivfTYNl, jmXmcSi, arrayList).qLLw0g(mY3jR).eszJ2B0a();
                        final kh5243.N1vNRFSd n1vNRFSdRJCQt16 = q5YIoEszJ2B0a.rJCQt16();
                        n1vNRFSdRJCQt16.yxejkub(new Runnable() { // from class: androidx.work.impl.NUIvmoc
                            @Override // java.lang.Runnable
                            public final void run() {
                                AXWzg4r.zDWsfFRp(this.njNibPNp, n1vNRFSdRJCQt16, q5YIoEszJ2B0a);
                            }
                        }, this.zDWsfFRp.eLbhX59K());
                        this.dUI84.put(strAXYSYCVY, q5YIoEszJ2B0a);
                        HashSet hashSet = new HashSet();
                        hashSet.add(rkdvoZ);
                        this.oZ7qYn.put(strAXYSYCVY, hashSet);
                        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, getClass().getSimpleName() + ": processing " + vVpVRyEszJ2B0a);
                        return true;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
            }
            throw th2;
        }
    }

    public final Q5YIo oZ7qYn(String str) {
        Q5YIo q5YIo = (Q5YIo) this.osx7Pl0E.get(str);
        return q5YIo == null ? (Q5YIo) this.dUI84.get(str) : q5YIo;
    }

    public final Q5YIo osx7Pl0E(String str) {
        Q5YIo q5YIo = (Q5YIo) this.osx7Pl0E.remove(str);
        boolean z10 = q5YIo != null;
        if (!z10) {
            q5YIo = (Q5YIo) this.dUI84.remove(str);
        }
        this.oZ7qYn.remove(str);
        if (z10) {
            jAM6dcNA();
        }
        return q5YIo;
    }

    public boolean oyaOvpOs(RkdvoZ rkdvoZ, int i10) {
        String strAXYSYCVY = rkdvoZ.eszJ2B0a().aXYSYCVY();
        synchronized (this.qLLw0g) {
            try {
                if (this.osx7Pl0E.get(strAXYSYCVY) == null) {
                    Set set = (Set) this.oZ7qYn.get(strAXYSYCVY);
                    if (set != null && set.contains(rkdvoZ)) {
                        return rjljd6i(strAXYSYCVY, osx7Pl0E(strAXYSYCVY), i10);
                    }
                    return false;
                }
                androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, "Ignored stopWork. WorkerWrapper " + strAXYSYCVY + " is in foreground");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q1ORKN(Q5YIo q5YIo, boolean z10) {
        synchronized (this.qLLw0g) {
            try {
                weea2.VVpVRy vVpVRyQ1ORKN = q5YIo.q1ORKN();
                String strAXYSYCVY = vVpVRyQ1ORKN.aXYSYCVY();
                if (oZ7qYn(strAXYSYCVY) == q5YIo) {
                    osx7Pl0E(strAXYSYCVY);
                }
                androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, getClass().getSimpleName() + " " + strAXYSYCVY + " executed; reschedule = " + z10);
                Iterator it2 = this.zPJpxWz.iterator();
                while (it2.hasNext()) {
                    ((XbU7b) it2.next()).eszJ2B0a(vVpVRyQ1ORKN, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean qLLw0g(String str) {
        boolean z10;
        synchronized (this.qLLw0g) {
            z10 = oZ7qYn(str) != null;
        }
        return z10;
    }

    public boolean rJCQt16(String str, int i10) {
        Q5YIo q5YIoOsx7Pl0E;
        synchronized (this.qLLw0g) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(q1ORKN, "Processor cancelling " + str);
            this.rjljd6i.add(str);
            q5YIoOsx7Pl0E = osx7Pl0E(str);
        }
        return rjljd6i(str, q5YIoOsx7Pl0E, i10);
    }

    public boolean rtsRj(RkdvoZ rkdvoZ, int i10) {
        Q5YIo q5YIoOsx7Pl0E;
        String strAXYSYCVY = rkdvoZ.eszJ2B0a().aXYSYCVY();
        synchronized (this.qLLw0g) {
            q5YIoOsx7Pl0E = osx7Pl0E(strAXYSYCVY);
        }
        return rjljd6i(strAXYSYCVY, q5YIoOsx7Pl0E, i10);
    }

    public void uTIfLNK0(XbU7b xbU7b) {
        synchronized (this.qLLw0g) {
            this.zPJpxWz.remove(xbU7b);
        }
    }

    public final void uYRSwDm(final weea2.VVpVRy vVpVRy, final boolean z10) {
        this.zDWsfFRp.eLbhX59K().execute(new Runnable() { // from class: androidx.work.impl.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.eLbhX59K(this.njNibPNp, vVpVRy, z10);
            }
        });
    }

    public boolean yxejkub(RkdvoZ rkdvoZ) {
        return mTWLV(rkdvoZ, null);
    }

    public boolean zPJpxWz(String str) {
        boolean zContains;
        synchronized (this.qLLw0g) {
            zContains = this.rjljd6i.contains(str);
        }
        return zContains;
    }
}
