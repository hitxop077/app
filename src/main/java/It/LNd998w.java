package It;

import St.NUIvmoc;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Hashtable;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w implements W7Cnq5 {
    public static int mTWLV = 1000;
    public static final Object rJCQt16 = new Object();
    public static final String yxejkub = "It.LNd998w";
    public String aXYSYCVY;
    public HicDZW dUI84;
    public Jt.MY3jR eLbhX59K;
    public Kt.MY3jR eszJ2B0a;
    public GU39Hcg ivfTYNl;
    public Object oZ7qYn;
    public N1vNRFSd osx7Pl0E;
    public Jt.HicDZW q1ORKN;
    public Jt.JQAVH qLLw0g;
    public Timer rjljd6i;
    public ScheduledExecutorService uTIfLNK0;
    public Lx1jI uYRSwDm;
    public Hashtable zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class MY3jR implements It.RFQ3AA8 {
        public final String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // It.RFQ3AA8
        public void aXYSYCVY(It.AAnYcst aAnYcst) {
            LNd998w.this.eszJ2B0a.fine(LNd998w.yxejkub, this.eszJ2B0a, SDKConstants.ERROR_CODE_501, new Object[]{aAnYcst.getClient().getClientId()});
            LNd998w.this.eLbhX59K.myMyVU(false);
            LNd998w.this.sMxPLer();
        }

        public final void eLbhX59K(int i10) {
            LNd998w.this.eszJ2B0a.fine(LNd998w.yxejkub, String.valueOf(this.eszJ2B0a) + ":rescheduleReconnectCycle", "505", new Object[]{LNd998w.this.qLLw0g.aXYSYCVY(), String.valueOf(LNd998w.mTWLV)});
            synchronized (LNd998w.rJCQt16) {
                try {
                    if (LNd998w.this.dUI84.rtsRj()) {
                        if (LNd998w.this.rjljd6i != null) {
                            LNd998w.this.rjljd6i.schedule(new RFQ3AA8(LNd998w.this, null), i10);
                        } else {
                            LNd998w.mTWLV = i10;
                            LNd998w.this.bsO5Vo();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // It.RFQ3AA8
        public void eszJ2B0a(It.AAnYcst aAnYcst, Throwable th2) {
            LNd998w.this.eszJ2B0a.fine(LNd998w.yxejkub, this.eszJ2B0a, "502", new Object[]{aAnYcst.getClient().getClientId()});
            if (LNd998w.mTWLV < LNd998w.this.dUI84.osx7Pl0E()) {
                LNd998w.mTWLV *= 2;
            }
            eLbhX59K(LNd998w.mTWLV);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class RFQ3AA8 extends TimerTask {
        public RFQ3AA8() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LNd998w.this.eszJ2B0a.fine(LNd998w.yxejkub, "ReconnectTask.run", "506");
            LNd998w.this.uTIfLNK0();
        }

        public /* synthetic */ RFQ3AA8(LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
            this();
        }
    }

    public LNd998w(String str, String str2, GU39Hcg gU39Hcg) {
        this(str, str2, gU39Hcg, null, null);
    }

    public final void bsO5Vo() {
        this.eszJ2B0a.fine(yxejkub, "startReconnectCycle", "503", new Object[]{this.qLLw0g.aXYSYCVY(), Long.valueOf(mTWLV)});
        Timer timer = new Timer("MQTT Reconnect: " + this.qLLw0g.aXYSYCVY());
        this.rjljd6i = timer;
        timer.schedule(new RFQ3AA8(this, null), (long) mTWLV);
    }

    public It.AAnYcst c1pvtY(Rt.W7Cnq5[] w7Cnq5Arr, Object obj, It.RFQ3AA8 rfq3aa8, It.MY3jR[] mY3jRArr, St.Lx1jI lx1jI) throws Exception {
        for (int i10 = 0; i10 < w7Cnq5Arr.length; i10++) {
            Ut.MY3jR.aXYSYCVY(w7Cnq5Arr[i10].zDWsfFRp(), this.q1ORKN.uTIfLNK0().booleanValue(), this.q1ORKN.q1ORKN().booleanValue());
            if (mY3jRArr != null) {
                It.MY3jR mY3jR = mY3jRArr[i10];
            }
            this.eLbhX59K.fk0tr(w7Cnq5Arr[i10].zDWsfFRp());
        }
        try {
            return eImdmIyv(w7Cnq5Arr, obj, rfq3aa8, lx1jI);
        } catch (Exception e10) {
            for (Rt.W7Cnq5 w7Cnq5 : w7Cnq5Arr) {
                this.eLbhX59K.fk0tr(w7Cnq5.zDWsfFRp());
            }
            throw e10;
        }
    }

    public final It.AAnYcst eImdmIyv(Rt.W7Cnq5[] w7Cnq5Arr, Object obj, It.RFQ3AA8 rfq3aa8, St.Lx1jI lx1jI) throws Rt.AAnYcst {
        if (this.eszJ2B0a.isLoggable(5)) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i10 = 0; i10 < w7Cnq5Arr.length; i10++) {
                if (i10 > 0) {
                    stringBuffer.append(", ");
                }
                stringBuffer.append(w7Cnq5Arr[i10].toString());
            }
            this.eszJ2B0a.fine(yxejkub, SFMiYa.AUTOMATIC_SUBSCRIBE, "106", new Object[]{stringBuffer.toString(), obj, rfq3aa8});
        }
        Bv3FS bv3FS = new Bv3FS(getClientId());
        bv3FS.oZ7qYn(rfq3aa8);
        bv3FS.zPJpxWz(obj);
        NUIvmoc nUIvmoc = new NUIvmoc(w7Cnq5Arr, lx1jI);
        bv3FS.rjljd6i(nUIvmoc);
        this.eLbhX59K.z3luKc(nUIvmoc, bv3FS);
        this.eszJ2B0a.fine(yxejkub, SFMiYa.AUTOMATIC_SUBSCRIBE, "109");
        return bv3FS;
    }

    @Override // It.W7Cnq5
    public String getClientId() {
        return this.qLLw0g.aXYSYCVY();
    }

    public It.AAnYcst jAM6dcNA(long j10, Object obj, It.RFQ3AA8 rfq3aa8, int i10, St.Lx1jI lx1jI) throws Throwable {
        this.eszJ2B0a.fine(yxejkub, "disconnect", "104", new Object[]{Long.valueOf(j10), obj, rfq3aa8});
        Bv3FS bv3FS = new Bv3FS(getClientId());
        bv3FS.oZ7qYn(rfq3aa8);
        bv3FS.zPJpxWz(obj);
        try {
            this.eLbhX59K.jAM6dcNA(new St.XbU7b(i10, lx1jI), j10, bv3FS);
            Thread.sleep(100L);
        } catch (Rt.AAnYcst e10) {
            this.eszJ2B0a.fine(yxejkub, "disconnect", "105", null, e10);
            throw e10;
        } catch (Exception unused) {
        }
        this.eszJ2B0a.fine(yxejkub, "disconnect", "108");
        return bv3FS;
    }

    public Jt.Bv3FS[] mTWLV(String str, HicDZW hicDZW) {
        this.eszJ2B0a.fine(yxejkub, "createNetworkModules", "116", new Object[]{str});
        String[] strArrQ1ORKN = hicDZW.q1ORKN();
        if (strArrQ1ORKN == null || strArrQ1ORKN.length == 0) {
            strArrQ1ORKN = new String[]{str};
        }
        Jt.Bv3FS[] bv3FSArr = new Jt.Bv3FS[strArrQ1ORKN.length];
        for (int i10 = 0; i10 < strArrQ1ORKN.length; i10++) {
            bv3FSArr[i10] = yxejkub(strArrQ1ORKN[i10], hicDZW);
        }
        this.eszJ2B0a.fine(yxejkub, "createNetworkModules", "108");
        return bv3FSArr;
    }

    public void n84TFkA9(N1vNRFSd n1vNRFSd) {
        this.osx7Pl0E = n1vNRFSd;
        this.eLbhX59K.egsKh(n1vNRFSd);
    }

    public boolean oyaOvpOs() {
        return this.eLbhX59K.eTQUrp();
    }

    public It.AAnYcst rJCQt16() {
        return rtsRj(null, null);
    }

    public It.AAnYcst rtsRj(Object obj, It.RFQ3AA8 rfq3aa8) {
        return jAM6dcNA(30000L, obj, rfq3aa8, 0, new St.Lx1jI());
    }

    public final void sMxPLer() {
        this.eszJ2B0a.fine(yxejkub, "stopReconnectCycle", "504", new Object[]{this.qLLw0g.aXYSYCVY()});
        synchronized (rJCQt16) {
            try {
                if (this.dUI84.rtsRj()) {
                    Timer timer = this.rjljd6i;
                    if (timer != null) {
                        timer.cancel();
                        this.rjljd6i = null;
                    }
                    mTWLV = 1000;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uTIfLNK0() {
        this.eszJ2B0a.fine(yxejkub, "attemptReconnect", SFMiYa.SERVER_ERROR_500, new Object[]{this.qLLw0g.aXYSYCVY()});
        try {
            uYRSwDm(this.dUI84, this.oZ7qYn, new MY3jR("attemptReconnect"));
        } catch (Rt.XbU7b e10) {
            this.eszJ2B0a.fine(yxejkub, "attemptReconnect", "804", null, e10);
        } catch (Rt.AAnYcst e11) {
            this.eszJ2B0a.fine(yxejkub, "attemptReconnect", "804", null, e11);
        }
    }

    public It.AAnYcst uYRSwDm(HicDZW hicDZW, Object obj, It.RFQ3AA8 rfq3aa8) throws Rt.AAnYcst {
        if (this.eLbhX59K.eTQUrp()) {
            throw Rt.MY3jR.eszJ2B0a(32100);
        }
        if (this.eLbhX59K.nyeBEo()) {
            throw new Rt.AAnYcst(32110);
        }
        if (this.eLbhX59K.jdF33N()) {
            throw new Rt.AAnYcst(32102);
        }
        if (this.eLbhX59K.mK94T()) {
            throw new Rt.AAnYcst(32111);
        }
        if (hicDZW == null) {
            hicDZW = new HicDZW();
        }
        HicDZW hicDZW2 = hicDZW;
        this.dUI84 = hicDZW2;
        this.oZ7qYn = obj;
        boolean zRtsRj = hicDZW2.rtsRj();
        Kt.MY3jR mY3jR = this.eszJ2B0a;
        String str = yxejkub;
        Boolean boolValueOf = Boolean.valueOf(hicDZW2.oyaOvpOs());
        Integer numValueOf = Integer.valueOf(hicDZW2.aXYSYCVY());
        Integer numValueOf2 = Integer.valueOf(hicDZW2.ivfTYNl());
        String strYxejkub = hicDZW2.yxejkub();
        String str2 = "[null]";
        if (hicDZW2.rjljd6i() != null) {
            str2 = "[notnull]";
        }
        mY3jR.fine(str, "connect", "103", new Object[]{boolValueOf, numValueOf, numValueOf2, strYxejkub, str2, hicDZW2.rJCQt16() == null ? "[null]" : "[notnull]", obj, rfq3aa8});
        this.eLbhX59K.d3penA(mTWLV(this.aXYSYCVY, hicDZW2));
        this.eLbhX59K.f4bPf(new AAnYcst(zRtsRj));
        Bv3FS bv3FS = new Bv3FS(getClientId());
        Jt.W7Cnq5 w7Cnq5 = new Jt.W7Cnq5(this, this.ivfTYNl, this.eLbhX59K, hicDZW2, bv3FS, obj, rfq3aa8, this.zPJpxWz, this.qLLw0g, this.q1ORKN);
        bv3FS.oZ7qYn(w7Cnq5);
        bv3FS.zPJpxWz(this);
        this.q1ORKN.bsO5Vo(this.dUI84.bsO5Vo());
        if (this.osx7Pl0E != null) {
            w7Cnq5.zDWsfFRp(this.osx7Pl0E);
        }
        if (this.dUI84.oyaOvpOs()) {
            this.qLLw0g.eszJ2B0a();
        }
        this.q1ORKN.eszJ2B0a();
        this.q1ORKN.yxejkub(this.dUI84.uYRSwDm());
        this.eLbhX59K.ceTXybVl(0);
        w7Cnq5.eLbhX59K();
        return bv3FS;
    }

    public final Jt.Bv3FS yxejkub(String str, HicDZW hicDZW) {
        this.eszJ2B0a.fine(yxejkub, "createNetworkModule", "115", new Object[]{str});
        return Jt.VVpVRy.aXYSYCVY(str, hicDZW, this.qLLw0g.aXYSYCVY());
    }

    public LNd998w(String str, String str2, GU39Hcg gU39Hcg, Lx1jI lx1jI, ScheduledExecutorService scheduledExecutorService) {
        String str3 = yxejkub;
        this.eszJ2B0a = Kt.AAnYcst.eszJ2B0a("org.eclipse.paho.mqttv5.client.internal.nls.logcat", str3);
        this.zPJpxWz = false;
        this.qLLw0g = new Jt.JQAVH();
        this.eszJ2B0a.setResourceName(str2);
        if (str2 != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(new ByteArrayOutputStream());
            St.N1vNRFSd.aXYSYCVY(dataOutputStream, str2);
            if (dataOutputStream.size() - 2 > 65535) {
                throw new IllegalArgumentException("ClientId longer than 65535 characters");
            }
        } else {
            str2 = "";
        }
        this.q1ORKN = new Jt.HicDZW(str2);
        Jt.VVpVRy.zDWsfFRp(str);
        this.aXYSYCVY = str;
        this.qLLw0g.eLbhX59K(str2);
        this.ivfTYNl = gU39Hcg;
        if (gU39Hcg == null) {
            this.ivfTYNl = new Lt.MY3jR();
        }
        this.uTIfLNK0 = scheduledExecutorService;
        this.uYRSwDm = lx1jI;
        if (lx1jI == null) {
            this.uYRSwDm = new VVpVRy(this.uTIfLNK0);
        }
        this.eszJ2B0a.fine(str3, "MqttAsyncClient", "101", new Object[]{str2, str, gU39Hcg});
        this.ivfTYNl.eszJ2B0a(str2);
        this.eLbhX59K = new Jt.MY3jR(this, this.ivfTYNl, this.uYRSwDm, this.uTIfLNK0, this.qLLw0g, this.q1ORKN);
        this.ivfTYNl.close();
        this.zDWsfFRp = new Hashtable();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AAnYcst implements N1vNRFSd {
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // It.N1vNRFSd
        public void ivfTYNl(JQAVH jqavh) {
            if (this.eszJ2B0a) {
                LNd998w.this.eLbhX59K.myMyVU(true);
                LNd998w.this.zPJpxWz = true;
                LNd998w.this.bsO5Vo();
            }
        }

        @Override // It.N1vNRFSd
        public void aXYSYCVY(It.AAnYcst aAnYcst) {
        }

        @Override // It.N1vNRFSd
        public void oZ7qYn(Rt.AAnYcst aAnYcst) {
        }

        @Override // It.N1vNRFSd
        public void osx7Pl0E(int i10, St.Lx1jI lx1jI) {
        }

        @Override // It.N1vNRFSd
        public void rjljd6i(String str, Rt.RFQ3AA8 rfq3aa8) {
        }

        @Override // It.N1vNRFSd
        public void zDWsfFRp(boolean z10, String str) {
        }
    }
}
