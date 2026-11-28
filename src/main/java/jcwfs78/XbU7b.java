package jcwfs78;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b implements Handler.Callback {
    public static XbU7b qLTwSRg;
    public volatile boolean cOkM2;
    public final uchv3v.N1vNRFSd fdmP9GD;
    public TelemetryData gmzPK;
    public final f5zilcb.GMtmhHQ vskcqLTQ;
    public final Context xINpNt2d;
    public final Handler xnFvJEz;
    public f5zilcb.Gyx10a zYD7SXW6;
    public static final Status sRtu3PUY = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status ytgMq = new Status(4, "The user must be signed in to make this API call.");
    public static final Object lw3QOa = new Object();
    public long njNibPNp = 10000;
    public boolean vo5p9AUA = false;
    public final AtomicInteger pz7TsV = new AtomicInteger(1);
    public final AtomicInteger dNE3s = new AtomicInteger(0);
    public final Map i2VlO = new ConcurrentHashMap(5, 0.75f, 1);
    public PGzD6265 zigsCJW = null;
    public final Set ca3iT = new androidx.collection.AAnYcst();
    public final Set bBHqyf = new androidx.collection.AAnYcst();

    public XbU7b(Context context, Looper looper, uchv3v.N1vNRFSd n1vNRFSd) {
        this.cOkM2 = true;
        this.xINpNt2d = context;
        ir9vwy.VVpVRy vVpVRy = new ir9vwy.VVpVRy(looper, this);
        this.xnFvJEz = vVpVRy;
        this.fdmP9GD = n1vNRFSd;
        this.vskcqLTQ = new f5zilcb.GMtmhHQ(n1vNRFSd);
        if (an89d.JQAVH.eszJ2B0a(context)) {
            this.cOkM2 = false;
        }
        vVpVRy.sendMessage(vVpVRy.obtainMessage(6));
    }

    public static Status dUI84(AAnYcst aAnYcst, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + aAnYcst.aXYSYCVY() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    public static void eszJ2B0a() {
        synchronized (lw3QOa) {
            try {
                XbU7b xbU7b = qLTwSRg;
                if (xbU7b != null) {
                    xbU7b.dNE3s.incrementAndGet();
                    Handler handler = xbU7b.xnFvJEz;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static XbU7b n84TFkA9(Context context) {
        XbU7b xbU7b;
        synchronized (lw3QOa) {
            try {
                if (qLTwSRg == null) {
                    qLTwSRg = new XbU7b(context.getApplicationContext(), f5zilcb.XbU7b.aXYSYCVY().getLooper(), uchv3v.N1vNRFSd.jAM6dcNA());
                }
                xbU7b = qLTwSRg;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xbU7b;
    }

    public final void aXYSYCVY(PGzD6265 pGzD6265) {
        synchronized (lw3QOa) {
            try {
                if (this.zigsCJW != pGzD6265) {
                    this.zigsCJW = pGzD6265;
                    this.ca3iT.clear();
                }
                this.ca3iT.addAll(pGzD6265.oyaOvpOs());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Task c1pvtY(com.google.android.gms.common.api.LNd998w lNd998w, Lx1jI.MY3jR mY3jR, int i10) {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        qLLw0g(hicDZW, i10, lNd998w);
        this.xnFvJEz.sendMessage(this.xnFvJEz.obtainMessage(13, new MCUSO(new CadWAic(mY3jR, hicDZW), this.dNE3s.get(), lNd998w)));
        return hicDZW.eszJ2B0a();
    }

    public final void eLbhX59K(PGzD6265 pGzD6265) {
        synchronized (lw3QOa) {
            try {
                if (this.zigsCJW == pGzD6265) {
                    this.zigsCJW = null;
                    this.ca3iT.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void egsKh(com.google.android.gms.common.api.LNd998w lNd998w) {
        Handler handler = this.xnFvJEz;
        handler.sendMessage(handler.obtainMessage(7, lNd998w));
    }

    public final void fk0tr(ConnectionResult connectionResult, int i10) {
        if (osx7Pl0E(connectionResult, i10)) {
            return;
        }
        Handler handler = this.xnFvJEz;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, connectionResult));
    }

    public final void gA0EO(MethodInvocation methodInvocation, int i10, long j10, int i11) {
        this.xnFvJEz.sendMessage(this.xnFvJEz.obtainMessage(18, new OhhnIqrf(methodInvocation, i10, j10, i11)));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e9  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x01ab, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        KpPYc30 kpPYc30 = null;
        switch (message.what) {
            case 1:
                this.njNibPNp = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.xnFvJEz.removeMessages(12);
                for (AAnYcst aAnYcst : this.i2VlO.keySet()) {
                    Handler handler = this.xnFvJEz;
                    handler.sendMessageDelayed(handler.obtainMessage(12, aAnYcst), this.njNibPNp);
                }
                return true;
            case 2:
                android.support.v4.media.MY3jR.eszJ2B0a(message.obj);
                throw null;
            case 3:
                for (KpPYc30 kpPYc31 : this.i2VlO.values()) {
                    kpPYc31.eTQUrp();
                    kpPYc31.nyeBEo();
                }
                return true;
            case 4:
            case 8:
            case 13:
                MCUSO mcuso = (MCUSO) message.obj;
                KpPYc30 kpPYc30OZ7qYn = (KpPYc30) this.i2VlO.get(mcuso.eLbhX59K.bsO5Vo());
                if (kpPYc30OZ7qYn == null) {
                    kpPYc30OZ7qYn = oZ7qYn(mcuso.eLbhX59K);
                }
                if (!kpPYc30OZ7qYn.eszJ2B0a() || this.dNE3s.get() == mcuso.aXYSYCVY) {
                    kpPYc30OZ7qYn.wtGiK9b(mcuso.eszJ2B0a);
                } else {
                    mcuso.eszJ2B0a.eszJ2B0a(sRtu3PUY);
                    kpPYc30OZ7qYn.egsKh();
                }
                return true;
            case 5:
                int i10 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                for (KpPYc30 kpPYc32 : this.i2VlO.values()) {
                    if (kpPYc32.mTWLV() == i10) {
                        kpPYc30 = kpPYc32;
                        if (kpPYc30 != null) {
                            new Exception();
                        } else if (connectionResult.q1ORKN() == 13) {
                            kpPYc30.ivfTYNl(new Status(17, "Error resolution was canceled by the user, original error message: " + this.fdmP9GD.dUI84(connectionResult.q1ORKN()) + ": " + connectionResult.yxejkub()));
                        } else {
                            kpPYc30.ivfTYNl(dUI84(kpPYc30.gmzPK, connectionResult));
                        }
                        return true;
                    }
                }
                if (kpPYc30 != null) {
                    new Exception();
                } else if (connectionResult.q1ORKN() == 13) {
                    kpPYc30.ivfTYNl(new Status(17, "Error resolution was canceled by the user, original error message: " + this.fdmP9GD.dUI84(connectionResult.q1ORKN()) + ": " + connectionResult.yxejkub()));
                } else {
                    kpPYc30.ivfTYNl(dUI84(kpPYc30.gmzPK, connectionResult));
                }
                return true;
            case 6:
                if (this.xINpNt2d.getApplicationContext() instanceof Application) {
                    RFQ3AA8.osx7Pl0E((Application) this.xINpNt2d.getApplicationContext());
                    RFQ3AA8.ivfTYNl().zDWsfFRp(new TPlO3(this));
                    if (!RFQ3AA8.ivfTYNl().oZ7qYn(true)) {
                        this.njNibPNp = 300000L;
                    }
                }
                return true;
            case 7:
                oZ7qYn((com.google.android.gms.common.api.LNd998w) message.obj);
                return true;
            case 9:
                if (this.i2VlO.containsKey(message.obj)) {
                    ((KpPYc30) this.i2VlO.get(message.obj)).z3luKc();
                }
                return true;
            case 10:
                Iterator it2 = this.bBHqyf.iterator();
                while (it2.hasNext()) {
                    KpPYc30 kpPYc33 = (KpPYc30) this.i2VlO.remove((AAnYcst) it2.next());
                    if (kpPYc33 != null) {
                        kpPYc33.egsKh();
                    }
                }
                this.bBHqyf.clear();
                return true;
            case 11:
                if (this.i2VlO.containsKey(message.obj)) {
                    ((KpPYc30) this.i2VlO.get(message.obj)).ceTXybVl();
                }
                return true;
            case 12:
                if (this.i2VlO.containsKey(message.obj)) {
                    ((KpPYc30) this.i2VlO.get(message.obj)).aXYSYCVY();
                }
                return true;
            case 14:
                android.support.v4.media.MY3jR.eszJ2B0a(message.obj);
                throw null;
            case 15:
                PNhZ1c pNhZ1c = (PNhZ1c) message.obj;
                if (this.i2VlO.containsKey(pNhZ1c.eszJ2B0a)) {
                    KpPYc30.eImdmIyv((KpPYc30) this.i2VlO.get(pNhZ1c.eszJ2B0a), pNhZ1c);
                }
                return true;
            case 16:
                PNhZ1c pNhZ1c2 = (PNhZ1c) message.obj;
                if (this.i2VlO.containsKey(pNhZ1c2.eszJ2B0a)) {
                    KpPYc30.mK94T((KpPYc30) this.i2VlO.get(pNhZ1c2.eszJ2B0a), pNhZ1c2);
                }
                return true;
            case 17:
                zPJpxWz();
                return true;
            case 18:
                OhhnIqrf ohhnIqrf = (OhhnIqrf) message.obj;
                if (ohhnIqrf.eLbhX59K == 0) {
                    rjljd6i().osx7Pl0E(new TelemetryData(ohhnIqrf.aXYSYCVY, Arrays.asList(ohhnIqrf.eszJ2B0a)));
                } else {
                    TelemetryData telemetryData = this.gmzPK;
                    if (telemetryData != null) {
                        List listQ1ORKN = telemetryData.q1ORKN();
                        if (telemetryData.qLLw0g() != ohhnIqrf.aXYSYCVY || (listQ1ORKN != null && listQ1ORKN.size() >= ohhnIqrf.zDWsfFRp)) {
                            this.xnFvJEz.removeMessages(17);
                            zPJpxWz();
                        } else {
                            this.gmzPK.yxejkub(ohhnIqrf.eszJ2B0a);
                        }
                    }
                    if (this.gmzPK == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(ohhnIqrf.eszJ2B0a);
                        this.gmzPK = new TelemetryData(ohhnIqrf.aXYSYCVY, arrayList);
                        Handler handler2 = this.xnFvJEz;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), ohhnIqrf.eLbhX59K);
                    }
                }
                return true;
            case 19:
                this.vo5p9AUA = false;
                return true;
            default:
                return false;
        }
    }

    public final boolean ivfTYNl() {
        if (this.vo5p9AUA) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationEszJ2B0a = f5zilcb.SFMiYa.aXYSYCVY().eszJ2B0a();
        if (rootTelemetryConfigurationEszJ2B0a != null && !rootTelemetryConfigurationEszJ2B0a.yxejkub()) {
            return false;
        }
        int iEszJ2B0a = this.vskcqLTQ.eszJ2B0a(this.xINpNt2d, 203400000);
        return iEszJ2B0a == -1 || iEszJ2B0a == 0;
    }

    public final void jdF33N(com.google.android.gms.common.api.LNd998w lNd998w, int i10, JmXmcSi jmXmcSi, a4dh7ol.HicDZW hicDZW, O5Z56VT6 o5z56vt6) {
        qLLw0g(hicDZW, jmXmcSi.osx7Pl0E(), lNd998w);
        this.xnFvJEz.sendMessage(this.xnFvJEz.obtainMessage(4, new MCUSO(new F2eIDhA8(i10, jmXmcSi, hicDZW, o5z56vt6), this.dNE3s.get(), lNd998w)));
    }

    public final KpPYc30 oZ7qYn(com.google.android.gms.common.api.LNd998w lNd998w) {
        Map map = this.i2VlO;
        AAnYcst aAnYcstBsO5Vo = lNd998w.bsO5Vo();
        KpPYc30 kpPYc30 = (KpPYc30) map.get(aAnYcstBsO5Vo);
        if (kpPYc30 == null) {
            kpPYc30 = new KpPYc30(this, lNd998w);
            this.i2VlO.put(aAnYcstBsO5Vo, kpPYc30);
        }
        if (kpPYc30.eszJ2B0a()) {
            this.bBHqyf.add(aAnYcstBsO5Vo);
        }
        kpPYc30.nyeBEo();
        return kpPYc30;
    }

    public final boolean osx7Pl0E(ConnectionResult connectionResult, int i10) {
        return this.fdmP9GD.nyeBEo(this.xINpNt2d, connectionResult, i10);
    }

    public final KpPYc30 oyaOvpOs(AAnYcst aAnYcst) {
        return (KpPYc30) this.i2VlO.get(aAnYcst);
    }

    public final int q1ORKN() {
        return this.pz7TsV.getAndIncrement();
    }

    public final void qLLw0g(a4dh7ol.HicDZW hicDZW, int i10, com.google.android.gms.common.api.LNd998w lNd998w) {
        Ctz0A ctz0AEszJ2B0a;
        if (i10 == 0 || (ctz0AEszJ2B0a = Ctz0A.eszJ2B0a(this, i10, lNd998w.bsO5Vo())) == null) {
            return;
        }
        Task taskEszJ2B0a = hicDZW.eszJ2B0a();
        final Handler handler = this.xnFvJEz;
        handler.getClass();
        taskEszJ2B0a.eLbhX59K(new Executor() { // from class: jcwfs78.Db8eU7XV
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, ctz0AEszJ2B0a);
    }

    public final f5zilcb.Gyx10a rjljd6i() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = f5zilcb.VI3TfJlk.eszJ2B0a(this.xINpNt2d);
        }
        return this.zYD7SXW6;
    }

    public final Task sMxPLer(com.google.android.gms.common.api.LNd998w lNd998w, U080F u080f, XR9Xco xR9Xco, Runnable runnable) {
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        qLLw0g(hicDZW, u080f.ivfTYNl(), lNd998w);
        this.xnFvJEz.sendMessage(this.xnFvJEz.obtainMessage(8, new MCUSO(new XaeRKn(new HUwff(u080f, xR9Xco, runnable), hicDZW), this.dNE3s.get(), lNd998w)));
        return hicDZW.eszJ2B0a();
    }

    public final void wtGiK9b(com.google.android.gms.common.api.LNd998w lNd998w, int i10, com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        this.xnFvJEz.sendMessage(this.xnFvJEz.obtainMessage(4, new MCUSO(new MNBnd(i10, mY3jR), this.dNE3s.get(), lNd998w)));
    }

    public final void z3luKc() {
        Handler handler = this.xnFvJEz;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void zPJpxWz() {
        TelemetryData telemetryData = this.gmzPK;
        if (telemetryData != null) {
            if (telemetryData.qLLw0g() > 0 || ivfTYNl()) {
                rjljd6i().osx7Pl0E(telemetryData);
            }
            this.gmzPK = null;
        }
    }
}
