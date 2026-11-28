package H0;

import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_barcode.ARNUWjfH;
import com.google.android.gms.internal.mlkit_vision_barcode.AYbzSm;
import com.google.android.gms.internal.mlkit_vision_barcode.AqSRMSe;
import com.google.android.gms.internal.mlkit_vision_barcode.BcXKTU;
import com.google.android.gms.internal.mlkit_vision_barcode.CpZ3BeBD;
import com.google.android.gms.internal.mlkit_vision_barcode.EkcMGl;
import com.google.android.gms.internal.mlkit_vision_barcode.IeqQhX;
import com.google.android.gms.internal.mlkit_vision_barcode.JYfojWs;
import com.google.android.gms.internal.mlkit_vision_barcode.LuF0Mbnr;
import com.google.android.gms.internal.mlkit_vision_barcode.LvJBllW;
import com.google.android.gms.internal.mlkit_vision_barcode.NwDeEAw;
import com.google.android.gms.internal.mlkit_vision_barcode.PRSqf;
import com.google.android.gms.internal.mlkit_vision_barcode.SBUCIPYw;
import com.google.android.gms.internal.mlkit_vision_barcode.SDBZv;
import com.google.android.gms.internal.mlkit_vision_barcode.U6RZ0emy;
import com.google.android.gms.internal.mlkit_vision_barcode.W1m5t;
import com.google.android.gms.internal.mlkit_vision_barcode.XVoLQFl;
import com.google.android.gms.internal.mlkit_vision_barcode.ZX92kUl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends B0.XbU7b {
    public final XVoLQFl dUI84;
    public final VVpVRy ivfTYNl;
    public final J0.MY3jR oZ7qYn = new J0.MY3jR();
    public final AYbzSm osx7Pl0E;
    public boolean rjljd6i;
    public final D0.AAnYcst zDWsfFRp;
    public static final J0.LNd998w zPJpxWz = J0.LNd998w.aXYSYCVY();
    public static boolean qLLw0g = true;

    public Bv3FS(B0.HicDZW hicDZW, D0.AAnYcst aAnYcst, VVpVRy vVpVRy, AYbzSm aYbzSm) {
        f5zilcb.VVpVRy.uYRSwDm(hicDZW, "MlKitContext can not be null");
        f5zilcb.VVpVRy.uYRSwDm(aAnYcst, "BarcodeScannerOptions can not be null");
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = vVpVRy;
        this.osx7Pl0E = aYbzSm;
        this.dUI84 = XVoLQFl.eszJ2B0a(hicDZW.aXYSYCVY());
    }

    @Override // B0.Lx1jI
    public final synchronized void aXYSYCVY() {
        this.rjljd6i = this.ivfTYNl.eszJ2B0a();
    }

    @Override // B0.XbU7b
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public final synchronized List rjljd6i(I0.MY3jR mY3jR) throws Throwable {
        Bv3FS bv3FS;
        I0.MY3jR mY3jR2;
        try {
            try {
                J0.MY3jR mY3jR3 = this.oZ7qYn;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                mY3jR3.eszJ2B0a(mY3jR);
                try {
                    List listAXYSYCVY = this.ivfTYNl.aXYSYCVY(mY3jR);
                    bv3FS = this;
                    mY3jR2 = mY3jR;
                    try {
                        bv3FS.uTIfLNK0(NwDeEAw.NO_ERROR, jElapsedRealtime, mY3jR2, listAXYSYCVY);
                        qLLw0g = false;
                        return listAXYSYCVY;
                    } catch (p699x0.MY3jR e10) {
                        e = e10;
                        p699x0.MY3jR mY3jR4 = e;
                        bv3FS.uTIfLNK0(mY3jR4.getErrorCode() == 14 ? NwDeEAw.MODEL_NOT_DOWNLOADED : NwDeEAw.UNKNOWN_ERROR, jElapsedRealtime, mY3jR2, null);
                        throw mY3jR4;
                    }
                } catch (p699x0.MY3jR e11) {
                    e = e11;
                    bv3FS = this;
                    mY3jR2 = mY3jR;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final /* synthetic */ PRSqf qLLw0g(JYfojWs jYfojWs, int i10, U6RZ0emy u6RZ0emy) {
        W1m5t w1m5t = new W1m5t();
        w1m5t.ivfTYNl(this.rjljd6i ? ARNUWjfH.TYPE_THICK : ARNUWjfH.TYPE_THIN);
        LuF0Mbnr luF0Mbnr = new LuF0Mbnr();
        luF0Mbnr.eszJ2B0a(Integer.valueOf(i10));
        luF0Mbnr.eLbhX59K(jYfojWs);
        luF0Mbnr.aXYSYCVY(u6RZ0emy);
        w1m5t.zDWsfFRp(luF0Mbnr.ivfTYNl());
        return SDBZv.ivfTYNl(w1m5t);
    }

    public final void uTIfLNK0(final NwDeEAw nwDeEAw, long j10, final I0.MY3jR mY3jR, List list) {
        final BcXKTU bcXKTU = new BcXKTU();
        final BcXKTU bcXKTU2 = new BcXKTU();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                F0.MY3jR mY3jR2 = (F0.MY3jR) it2.next();
                bcXKTU.ivfTYNl(AAnYcst.eszJ2B0a(mY3jR2.aXYSYCVY()));
                bcXKTU2.ivfTYNl(AAnYcst.aXYSYCVY(mY3jR2.zDWsfFRp()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.osx7Pl0E.osx7Pl0E(new AqSRMSe() { // from class: H0.JQAVH
            @Override // com.google.android.gms.internal.mlkit_vision_barcode.AqSRMSe
            public final PRSqf zza() {
                return this.eszJ2B0a.zPJpxWz(jElapsedRealtime, nwDeEAw, bcXKTU, bcXKTU2, mY3jR);
            }
        }, SBUCIPYw.ON_DEVICE_BARCODE_DETECT);
        IeqQhX ieqQhX = new IeqQhX();
        ieqQhX.ivfTYNl(nwDeEAw);
        ieqQhX.osx7Pl0E(Boolean.valueOf(qLLw0g));
        ieqQhX.dUI84(AAnYcst.eLbhX59K(this.zDWsfFRp));
        ieqQhX.eLbhX59K(bcXKTU.dUI84());
        ieqQhX.zDWsfFRp(bcXKTU2.dUI84());
        final JYfojWs jYfojWsOZ7qYn = ieqQhX.oZ7qYn();
        final Lx1jI lx1jI = new Lx1jI(this);
        final AYbzSm aYbzSm = this.osx7Pl0E;
        final SBUCIPYw sBUCIPYw = SBUCIPYw.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        B0.W7Cnq5.zDWsfFRp().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.YEor8z4
            @Override // java.lang.Runnable
            public final void run() {
                aYbzSm.oZ7qYn(sBUCIPYw, jYfojWsOZ7qYn, jElapsedRealtime, lx1jI);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.dUI84.eLbhX59K(true != this.rjljd6i ? 24301 : 24302, nwDeEAw.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // B0.Lx1jI
    public final synchronized void zDWsfFRp() {
        try {
            this.ivfTYNl.zzb();
            qLLw0g = true;
            W1m5t w1m5t = new W1m5t();
            ARNUWjfH aRNUWjfH = this.rjljd6i ? ARNUWjfH.TYPE_THICK : ARNUWjfH.TYPE_THIN;
            AYbzSm aYbzSm = this.osx7Pl0E;
            w1m5t.ivfTYNl(aRNUWjfH);
            CpZ3BeBD cpZ3BeBD = new CpZ3BeBD();
            cpZ3BeBD.rjljd6i(AAnYcst.eLbhX59K(this.zDWsfFRp));
            w1m5t.dUI84(cpZ3BeBD.zPJpxWz());
            aYbzSm.zDWsfFRp(SDBZv.ivfTYNl(w1m5t), SBUCIPYw.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final /* synthetic */ PRSqf zPJpxWz(long j10, NwDeEAw nwDeEAw, BcXKTU bcXKTU, BcXKTU bcXKTU2, I0.MY3jR mY3jR) {
        EkcMGl ekcMGl;
        CpZ3BeBD cpZ3BeBD = new CpZ3BeBD();
        ZX92kUl zX92kUl = new ZX92kUl();
        zX92kUl.eLbhX59K(Long.valueOf(j10));
        zX92kUl.zDWsfFRp(nwDeEAw);
        zX92kUl.ivfTYNl(Boolean.valueOf(qLLw0g));
        Boolean bool = Boolean.TRUE;
        zX92kUl.eszJ2B0a(bool);
        zX92kUl.aXYSYCVY(bool);
        cpZ3BeBD.oZ7qYn(zX92kUl.osx7Pl0E());
        cpZ3BeBD.rjljd6i(AAnYcst.eLbhX59K(this.zDWsfFRp));
        cpZ3BeBD.ivfTYNl(bcXKTU.dUI84());
        cpZ3BeBD.osx7Pl0E(bcXKTU2.dUI84());
        int iOZ7qYn = mY3jR.oZ7qYn();
        int iZDWsfFRp = zPJpxWz.zDWsfFRp(mY3jR);
        LvJBllW lvJBllW = new LvJBllW();
        if (iOZ7qYn == -1) {
            ekcMGl = EkcMGl.BITMAP;
        } else if (iOZ7qYn == 35) {
            ekcMGl = EkcMGl.YUV_420_888;
        } else if (iOZ7qYn == 842094169) {
            ekcMGl = EkcMGl.YV12;
        } else if (iOZ7qYn != 16) {
            ekcMGl = iOZ7qYn != 17 ? EkcMGl.UNKNOWN_FORMAT : EkcMGl.NV21;
        } else {
            ekcMGl = EkcMGl.NV16;
        }
        lvJBllW.eszJ2B0a(ekcMGl);
        lvJBllW.aXYSYCVY(Integer.valueOf(iZDWsfFRp));
        cpZ3BeBD.dUI84(lvJBllW.zDWsfFRp());
        W1m5t w1m5t = new W1m5t();
        w1m5t.ivfTYNl(this.rjljd6i ? ARNUWjfH.TYPE_THICK : ARNUWjfH.TYPE_THIN);
        w1m5t.dUI84(cpZ3BeBD.zPJpxWz());
        return SDBZv.ivfTYNl(w1m5t);
    }
}
