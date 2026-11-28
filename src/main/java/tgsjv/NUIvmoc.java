package tgsjv;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.impl.QChIE25g;
import irvr1b.LksRT6;
import irvr1b.RkdvoZ;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import nhyo99.Kuh1mAB7;
import nhyo99.QLaNltKD;
import nhyo99.UjGBKKw;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;
import nuw20tz.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class NUIvmoc {
    public final QChIE25g aXYSYCVY;
    public final QChIE25g eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public AAnYcst ivfTYNl;
    public RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static AAnYcst zDWsfFRp(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, List list) {
            return new tgsjv.AAnYcst(ujGBKKw, ujGBKKw2, list);
        }

        public abstract UjGBKKw aXYSYCVY();

        public abstract UjGBKKw eLbhX59K();

        public abstract List eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ UjGBKKw eszJ2B0a;

        public MY3jR(UjGBKKw ujGBKKw) {
            this.eszJ2B0a = ujGBKKw;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(HTDmd hTDmd) {
            wodoxfe.HicDZW.dUI84(hTDmd);
            try {
                NUIvmoc.this.eszJ2B0a.aXYSYCVY(hTDmd);
            } catch (LzHtV e10) {
                BcXKTU.zDWsfFRp("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (this.eszJ2B0a.oyaOvpOs() == 2 && (th2 instanceof CancellationException)) {
                BcXKTU.eszJ2B0a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            BcXKTU.uTIfLNK0("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + Kuh1mAB7.eszJ2B0a(this.eszJ2B0a.oyaOvpOs()), th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends HashMap {
    }

    public NUIvmoc(QChIE25g qChIE25g, QChIE25g qChIE25g2, QLaNltKD qLaNltKD) {
        this.aXYSYCVY = qChIE25g;
        this.eLbhX59K = qChIE25g2;
        this.eszJ2B0a = qLaNltKD;
    }

    public static /* synthetic */ void eszJ2B0a(NUIvmoc nUIvmoc) {
        RFQ3AA8 rfq3aa8 = nUIvmoc.zDWsfFRp;
        if (rfq3aa8 != null) {
            Iterator it2 = rfq3aa8.values().iterator();
            while (it2.hasNext()) {
                ((UjGBKKw) it2.next()).rjljd6i();
            }
        }
    }

    public RFQ3AA8 dUI84(AAnYcst aAnYcst) {
        LksRT6.aXYSYCVY();
        BcXKTU.eszJ2B0a("DualSurfaceProcessorNode", "DualSurfaceProcessorNode Transform Processor = " + this.eszJ2B0a + "\n   primary input = " + aAnYcst.aXYSYCVY() + "\n   secondary input = " + aAnYcst.eLbhX59K());
        Iterator it2 = aAnYcst.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            BcXKTU.eszJ2B0a("SurfaceProcessorNode", "   outputConfig = " + ((LNd998w) it2.next()));
        }
        this.ivfTYNl = aAnYcst;
        this.zDWsfFRp = new RFQ3AA8();
        UjGBKKw ujGBKKwAXYSYCVY = this.ivfTYNl.aXYSYCVY();
        UjGBKKw ujGBKKwELbhX59K = this.ivfTYNl.eLbhX59K();
        for (LNd998w lNd998w : this.ivfTYNl.eszJ2B0a()) {
            this.zDWsfFRp.put(lNd998w, oZ7qYn(ujGBKKwAXYSYCVY, lNd998w.eszJ2B0a()));
        }
        osx7Pl0E(this.aXYSYCVY, ujGBKKwAXYSYCVY, true);
        osx7Pl0E(this.eLbhX59K, ujGBKKwELbhX59K, false);
        ivfTYNl(this.aXYSYCVY, this.eLbhX59K, ujGBKKwAXYSYCVY, ujGBKKwELbhX59K, this.zDWsfFRp);
        return this.zDWsfFRp;
    }

    public final void eLbhX59K(QChIE25g qChIE25g, QChIE25g qChIE25g2, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, Map.Entry entry) {
        UjGBKKw ujGBKKw3 = (UjGBKKw) entry.getValue();
        BcXKTU.eszJ2B0a("DualSurfaceProcessorNode", "     -> outputEdge = " + ujGBKKw3);
        Size sizeOsx7Pl0E = ujGBKKw.rtsRj().osx7Pl0E();
        Rect rectEszJ2B0a = ((LNd998w) entry.getKey()).eszJ2B0a().eszJ2B0a();
        if (!ujGBKKw.n84TFkA9()) {
            qChIE25g = null;
        }
        HTDmd.MY3jR mY3jROsx7Pl0E = HTDmd.MY3jR.osx7Pl0E(sizeOsx7Pl0E, rectEszJ2B0a, qChIE25g, ((LNd998w) entry.getKey()).eszJ2B0a().eLbhX59K(), ((LNd998w) entry.getKey()).eszJ2B0a().dUI84());
        Size sizeOsx7Pl0E2 = ujGBKKw2.rtsRj().osx7Pl0E();
        Rect rectEszJ2B0a2 = ((LNd998w) entry.getKey()).aXYSYCVY().eszJ2B0a();
        if (!ujGBKKw2.n84TFkA9()) {
            qChIE25g2 = null;
        }
        z4yzqcs.SFMiYa.zPJpxWz(ujGBKKw3.zPJpxWz(((LNd998w) entry.getKey()).eszJ2B0a().aXYSYCVY(), mY3jROsx7Pl0E, HTDmd.MY3jR.osx7Pl0E(sizeOsx7Pl0E2, rectEszJ2B0a2, qChIE25g2, ((LNd998w) entry.getKey()).aXYSYCVY().eLbhX59K(), ((LNd998w) entry.getKey()).aXYSYCVY().dUI84())), new MY3jR(ujGBKKw3), dqrdahh.MY3jR.zDWsfFRp());
    }

    public final void ivfTYNl(QChIE25g qChIE25g, QChIE25g qChIE25g2, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            final QChIE25g qChIE25g3 = qChIE25g;
            final QChIE25g qChIE25g4 = qChIE25g2;
            final UjGBKKw ujGBKKw3 = ujGBKKw;
            final UjGBKKw ujGBKKw4 = ujGBKKw2;
            eLbhX59K(qChIE25g3, qChIE25g4, ujGBKKw3, ujGBKKw4, entry);
            ((UjGBKKw) entry.getValue()).ivfTYNl(new Runnable() { // from class: tgsjv.Gyx10a
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eLbhX59K(qChIE25g3, qChIE25g4, ujGBKKw3, ujGBKKw4, entry);
                }
            });
            qChIE25g = qChIE25g3;
            qChIE25g2 = qChIE25g4;
            ujGBKKw = ujGBKKw3;
            ujGBKKw2 = ujGBKKw4;
        }
    }

    public final UjGBKKw oZ7qYn(UjGBKKw ujGBKKw, seuo101j.XbU7b xbU7b) {
        Rect rectEszJ2B0a = xbU7b.eszJ2B0a();
        int iELbhX59K = xbU7b.eLbhX59K();
        boolean zDUI84 = xbU7b.dUI84();
        Matrix matrix = new Matrix(ujGBKKw.jAM6dcNA());
        matrix.postConcat(RkdvoZ.ivfTYNl(new RectF(rectEszJ2B0a), RkdvoZ.rtsRj(xbU7b.zDWsfFRp()), iELbhX59K, zDUI84));
        wodoxfe.HicDZW.eszJ2B0a(RkdvoZ.zPJpxWz(RkdvoZ.osx7Pl0E(rectEszJ2B0a, iELbhX59K), xbU7b.zDWsfFRp()));
        Rect rectRJCQt16 = RkdvoZ.rJCQt16(xbU7b.zDWsfFRp());
        return new UjGBKKw(xbU7b.ivfTYNl(), xbU7b.aXYSYCVY(), ujGBKKw.rtsRj().rjljd6i().osx7Pl0E(xbU7b.zDWsfFRp()).eszJ2B0a(), matrix, false, rectRJCQt16, ujGBKKw.rJCQt16() - iELbhX59K, -1, ujGBKKw.sMxPLer() != zDUI84);
    }

    public final void osx7Pl0E(QChIE25g qChIE25g, UjGBKKw ujGBKKw, boolean z10) {
        try {
            this.eszJ2B0a.eLbhX59K(ujGBKKw.q1ORKN(qChIE25g, z10));
        } catch (LzHtV e10) {
            BcXKTU.zDWsfFRp("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    public void zDWsfFRp() {
        this.eszJ2B0a.release();
        LksRT6.ivfTYNl(new Runnable() { // from class: tgsjv.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                NUIvmoc.eszJ2B0a(this.njNibPNp);
            }
        });
    }
}
