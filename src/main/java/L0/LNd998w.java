package L0;

import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_text_common.A7mylo;
import com.google.android.gms.internal.mlkit_vision_text_common.AWBQ0Hz;
import com.google.android.gms.internal.mlkit_vision_text_common.CitxYSJ;
import com.google.android.gms.internal.mlkit_vision_text_common.KsLopZ;
import com.google.android.gms.internal.mlkit_vision_text_common.LIN30P;
import com.google.android.gms.internal.mlkit_vision_text_common.NirTNuLI;
import com.google.android.gms.internal.mlkit_vision_text_common.NrKtFct;
import com.google.android.gms.internal.mlkit_vision_text_common.O4802q;
import com.google.android.gms.internal.mlkit_vision_text_common.OmqZlU;
import com.google.android.gms.internal.mlkit_vision_text_common.Pajtr;
import com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT;
import com.google.android.gms.internal.mlkit_vision_text_common.RxOSikXE;
import com.google.android.gms.internal.mlkit_vision_text_common.SSyfW;
import com.google.android.gms.internal.mlkit_vision_text_common.TEyEX;
import com.google.android.gms.internal.mlkit_vision_text_common.U9qpao;
import com.google.android.gms.internal.mlkit_vision_text_common.WP9sogB;
import com.google.android.gms.internal.mlkit_vision_text_common.Wk92Wgca;
import com.google.android.gms.internal.mlkit_vision_text_common.XVd5q;
import com.google.android.gms.internal.mlkit_vision_text_common.XmPz73u;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends B0.XbU7b {
    public static boolean rjljd6i = true;
    public final K0.LNd998w dUI84;
    public final U9qpao ivfTYNl;
    public final CitxYSJ osx7Pl0E;
    public final U080F zDWsfFRp;
    public static final J0.LNd998w zPJpxWz = J0.LNd998w.aXYSYCVY();
    public static final B0.SFMiYa oZ7qYn = new B0.SFMiYa();

    public LNd998w(U9qpao u9qpao, U080F u080f, K0.LNd998w lNd998w) {
        super((lNd998w.osx7Pl0E() == 8 || lNd998w.osx7Pl0E() == 7) ? new B0.SFMiYa() : oZ7qYn);
        this.ivfTYNl = u9qpao;
        this.zDWsfFRp = u080f;
        this.osx7Pl0E = CitxYSJ.eszJ2B0a(B0.HicDZW.eLbhX59K().aXYSYCVY());
        this.dUI84 = lNd998w;
    }

    @Override // B0.Lx1jI
    public final synchronized void aXYSYCVY() {
        this.zDWsfFRp.zzb();
    }

    @Override // B0.XbU7b
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public final synchronized K0.MY3jR rjljd6i(I0.MY3jR mY3jR) {
        K0.MY3jR mY3jRAXYSYCVY;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            mY3jRAXYSYCVY = this.zDWsfFRp.aXYSYCVY(mY3jR);
            uTIfLNK0(RxOSikXE.NO_ERROR, jElapsedRealtime, mY3jR);
            rjljd6i = false;
        } catch (p699x0.MY3jR e10) {
            uTIfLNK0(e10.getErrorCode() == 14 ? RxOSikXE.MODEL_NOT_DOWNLOADED : RxOSikXE.UNKNOWN_ERROR, jElapsedRealtime, mY3jR);
            throw e10;
        }
        return mY3jRAXYSYCVY;
    }

    public final /* synthetic */ R2PfpT qLLw0g(TEyEX tEyEX, int i10, NrKtFct nrKtFct) {
        Pajtr pajtr = new Pajtr();
        pajtr.ivfTYNl(this.dUI84.zDWsfFRp() ? XmPz73u.TYPE_THICK : XmPz73u.TYPE_THIN);
        AWBQ0Hz aWBQ0Hz = new AWBQ0Hz();
        aWBQ0Hz.eszJ2B0a(Integer.valueOf(i10));
        aWBQ0Hz.eLbhX59K(tEyEX);
        aWBQ0Hz.aXYSYCVY(nrKtFct);
        pajtr.zDWsfFRp(aWBQ0Hz.ivfTYNl());
        return O4802q.ivfTYNl(pajtr);
    }

    public final void uTIfLNK0(final RxOSikXE rxOSikXE, long j10, final I0.MY3jR mY3jR) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.ivfTYNl.osx7Pl0E(new NirTNuLI() { // from class: L0.O5Z56VT6
            @Override // com.google.android.gms.internal.mlkit_vision_text_common.NirTNuLI
            public final R2PfpT zza() {
                return this.eszJ2B0a.zPJpxWz(jElapsedRealtime, rxOSikXE, mY3jR);
            }
        }, Wk92Wgca.ON_DEVICE_TEXT_DETECT);
        XVd5q xVd5q = new XVd5q();
        xVd5q.eszJ2B0a(rxOSikXE);
        xVd5q.aXYSYCVY(Boolean.valueOf(rjljd6i));
        KsLopZ ksLopZ = new KsLopZ();
        ksLopZ.eszJ2B0a(MY3jR.eszJ2B0a(this.dUI84.osx7Pl0E()));
        xVd5q.eLbhX59K(ksLopZ.eLbhX59K());
        final TEyEX tEyEXZDWsfFRp = xVd5q.zDWsfFRp();
        final AXWzg4r aXWzg4r = new AXWzg4r(this);
        final Wk92Wgca wk92Wgca = Wk92Wgca.AGGREGATED_ON_DEVICE_TEXT_DETECTION;
        Executor executorZDWsfFRp = B0.W7Cnq5.zDWsfFRp();
        final U9qpao u9qpao = this.ivfTYNl;
        executorZDWsfFRp.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.UvHVO
            @Override // java.lang.Runnable
            public final void run() {
                u9qpao.oZ7qYn(wk92Wgca, tEyEXZDWsfFRp, jElapsedRealtime, aXWzg4r);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.osx7Pl0E.eLbhX59K(this.dUI84.oZ7qYn(), rxOSikXE.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // B0.Lx1jI
    public final synchronized void zDWsfFRp() {
        rjljd6i = true;
        this.zDWsfFRp.eszJ2B0a();
    }

    public final /* synthetic */ R2PfpT zPJpxWz(long j10, RxOSikXE rxOSikXE, I0.MY3jR mY3jR) {
        OmqZlU omqZlU;
        LIN30P lin30p = new LIN30P();
        A7mylo a7mylo = new A7mylo();
        a7mylo.eLbhX59K(Long.valueOf(j10));
        a7mylo.zDWsfFRp(rxOSikXE);
        a7mylo.ivfTYNl(Boolean.valueOf(rjljd6i));
        Boolean bool = Boolean.TRUE;
        a7mylo.eszJ2B0a(bool);
        a7mylo.aXYSYCVY(bool);
        lin30p.zDWsfFRp(a7mylo.osx7Pl0E());
        J0.LNd998w lNd998w = zPJpxWz;
        int iELbhX59K = lNd998w.eLbhX59K(mY3jR);
        int iZDWsfFRp = lNd998w.zDWsfFRp(mY3jR);
        SSyfW sSyfW = new SSyfW();
        if (iELbhX59K == -1) {
            omqZlU = OmqZlU.BITMAP;
        } else if (iELbhX59K == 35) {
            omqZlU = OmqZlU.YUV_420_888;
        } else if (iELbhX59K == 842094169) {
            omqZlU = OmqZlU.YV12;
        } else if (iELbhX59K != 16) {
            omqZlU = iELbhX59K != 17 ? OmqZlU.UNKNOWN_FORMAT : OmqZlU.NV21;
        } else {
            omqZlU = OmqZlU.NV16;
        }
        sSyfW.eszJ2B0a(omqZlU);
        sSyfW.aXYSYCVY(Integer.valueOf(iZDWsfFRp));
        lin30p.eLbhX59K(sSyfW.zDWsfFRp());
        KsLopZ ksLopZ = new KsLopZ();
        ksLopZ.eszJ2B0a(MY3jR.eszJ2B0a(this.dUI84.osx7Pl0E()));
        lin30p.ivfTYNl(ksLopZ.eLbhX59K());
        WP9sogB wP9sogBOsx7Pl0E = lin30p.osx7Pl0E();
        Pajtr pajtr = new Pajtr();
        pajtr.ivfTYNl(this.dUI84.zDWsfFRp() ? XmPz73u.TYPE_THICK : XmPz73u.TYPE_THIN);
        pajtr.oZ7qYn(wP9sogBOsx7Pl0E);
        return O4802q.ivfTYNl(pajtr);
    }
}
