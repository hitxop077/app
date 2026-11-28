package nhyo99;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;
import nuw20tz.LzHtV;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class FsJiNjAN {
    public final androidx.camera.core.impl.QChIE25g aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static AAnYcst eLbhX59K(UjGBKKw ujGBKKw, List list) {
            return new nhyo99.RFQ3AA8(ujGBKKw, list);
        }

        public abstract UjGBKKw aXYSYCVY();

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
                FsJiNjAN.this.eszJ2B0a.aXYSYCVY(hTDmd);
            } catch (LzHtV e10) {
                BcXKTU.zDWsfFRp("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (this.eszJ2B0a.oyaOvpOs() == 2 && (th2 instanceof CancellationException)) {
                BcXKTU.eszJ2B0a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            BcXKTU.uTIfLNK0("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + Kuh1mAB7.eszJ2B0a(this.eszJ2B0a.oyaOvpOs()), th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends HashMap {
    }

    public FsJiNjAN(androidx.camera.core.impl.QChIE25g qChIE25g, QLaNltKD qLaNltKD) {
        this.aXYSYCVY = qChIE25g;
        this.eszJ2B0a = qLaNltKD;
    }

    public static /* synthetic */ void aXYSYCVY(Map map, Wl27nX2.GU39Hcg gU39Hcg) {
        for (Map.Entry entry : map.entrySet()) {
            int iAXYSYCVY = gU39Hcg.aXYSYCVY() - ((seuo101j.XbU7b) entry.getKey()).eLbhX59K();
            if (((seuo101j.XbU7b) entry.getKey()).dUI84()) {
                iAXYSYCVY = -iAXYSYCVY;
            }
            ((UjGBKKw) entry.getValue()).mK94T(irvr1b.RkdvoZ.bsO5Vo(iAXYSYCVY), -1);
        }
    }

    public static /* synthetic */ void eLbhX59K(FsJiNjAN fsJiNjAN) {
        RFQ3AA8 rfq3aa8 = fsJiNjAN.eLbhX59K;
        if (rfq3aa8 != null) {
            Iterator it2 = rfq3aa8.values().iterator();
            while (it2.hasNext()) {
                ((UjGBKKw) it2.next()).rjljd6i();
            }
        }
    }

    public final void dUI84(final UjGBKKw ujGBKKw, Map map) {
        for (final Map.Entry entry : map.entrySet()) {
            zDWsfFRp(ujGBKKw, entry);
            ((UjGBKKw) entry.getValue()).ivfTYNl(new Runnable() { // from class: nhyo99.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zDWsfFRp(ujGBKKw, entry);
                }
            });
        }
    }

    public QLaNltKD ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void oZ7qYn(UjGBKKw ujGBKKw) {
        try {
            this.eszJ2B0a.eLbhX59K(ujGBKKw.qLLw0g(this.aXYSYCVY));
        } catch (LzHtV e10) {
            BcXKTU.zDWsfFRp("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    public void osx7Pl0E() {
        this.eszJ2B0a.release();
        irvr1b.LksRT6.ivfTYNl(new Runnable() { // from class: nhyo99.BgOcqi
            @Override // java.lang.Runnable
            public final void run() {
                FsJiNjAN.eLbhX59K(this.njNibPNp);
            }
        });
    }

    public final UjGBKKw qLLw0g(UjGBKKw ujGBKKw, seuo101j.XbU7b xbU7b) {
        Rect rectRJCQt16;
        Rect rectEszJ2B0a = xbU7b.eszJ2B0a();
        int iELbhX59K = xbU7b.eLbhX59K();
        boolean zDUI84 = xbU7b.dUI84();
        Matrix matrix = new Matrix(ujGBKKw.jAM6dcNA());
        Matrix matrixIvfTYNl = irvr1b.RkdvoZ.ivfTYNl(new RectF(rectEszJ2B0a), irvr1b.RkdvoZ.rtsRj(xbU7b.zDWsfFRp()), iELbhX59K, zDUI84);
        matrix.postConcat(matrixIvfTYNl);
        wodoxfe.HicDZW.eszJ2B0a(irvr1b.RkdvoZ.zPJpxWz(irvr1b.RkdvoZ.osx7Pl0E(rectEszJ2B0a, iELbhX59K), xbU7b.zDWsfFRp()));
        if (xbU7b.qLLw0g()) {
            wodoxfe.HicDZW.aXYSYCVY(xbU7b.eszJ2B0a().contains(ujGBKKw.uYRSwDm()), String.format("Output crop rect %s must contain input crop rect %s", xbU7b.eszJ2B0a(), ujGBKKw.uYRSwDm()));
            rectRJCQt16 = new Rect();
            RectF rectF = new RectF(ujGBKKw.uYRSwDm());
            matrixIvfTYNl.mapRect(rectF);
            rectF.round(rectRJCQt16);
        } else {
            rectRJCQt16 = irvr1b.RkdvoZ.rJCQt16(xbU7b.zDWsfFRp());
        }
        Rect rect = rectRJCQt16;
        return new UjGBKKw(xbU7b.ivfTYNl(), xbU7b.aXYSYCVY(), ujGBKKw.rtsRj().rjljd6i().osx7Pl0E(xbU7b.zDWsfFRp()).eszJ2B0a(), matrix, false, rect, ujGBKKw.rJCQt16() - iELbhX59K, -1, ujGBKKw.sMxPLer() != zDUI84);
    }

    public void rjljd6i(UjGBKKw ujGBKKw, final Map map) {
        ujGBKKw.osx7Pl0E(new wodoxfe.MY3jR() { // from class: nhyo99.CWlPQz9u
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                FsJiNjAN.aXYSYCVY(map, (Wl27nX2.GU39Hcg) obj);
            }
        });
    }

    public final void zDWsfFRp(UjGBKKw ujGBKKw, Map.Entry entry) {
        UjGBKKw ujGBKKw2 = (UjGBKKw) entry.getValue();
        BcXKTU.eszJ2B0a("SurfaceProcessorNode", "     -> outputEdge = " + ujGBKKw2);
        z4yzqcs.SFMiYa.zPJpxWz(ujGBKKw2.zPJpxWz(((seuo101j.XbU7b) entry.getKey()).aXYSYCVY(), HTDmd.MY3jR.osx7Pl0E(ujGBKKw.rtsRj().osx7Pl0E(), ((seuo101j.XbU7b) entry.getKey()).eszJ2B0a(), ujGBKKw.n84TFkA9() ? this.aXYSYCVY : null, ((seuo101j.XbU7b) entry.getKey()).eLbhX59K(), ((seuo101j.XbU7b) entry.getKey()).dUI84()), null), new MY3jR(ujGBKKw2), dqrdahh.MY3jR.zDWsfFRp());
    }

    public RFQ3AA8 zPJpxWz(AAnYcst aAnYcst) {
        irvr1b.LksRT6.aXYSYCVY();
        BcXKTU.eszJ2B0a("SurfaceProcessorNode", "SurfaceProcessorNode Transform (Processor=" + this.eszJ2B0a + "\n   inputEdge = " + aAnYcst.aXYSYCVY());
        Iterator it2 = aAnYcst.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            BcXKTU.eszJ2B0a("SurfaceProcessorNode", "   outputConfig = " + ((seuo101j.XbU7b) it2.next()));
        }
        this.zDWsfFRp = aAnYcst;
        this.eLbhX59K = new RFQ3AA8();
        UjGBKKw ujGBKKwAXYSYCVY = aAnYcst.aXYSYCVY();
        for (seuo101j.XbU7b xbU7b : aAnYcst.eszJ2B0a()) {
            this.eLbhX59K.put(xbU7b, qLLw0g(ujGBKKwAXYSYCVY, xbU7b));
        }
        oZ7qYn(ujGBKKwAXYSYCVY);
        dUI84(ujGBKKwAXYSYCVY, this.eLbhX59K);
        rjljd6i(ujGBKKwAXYSYCVY, this.eLbhX59K);
        return this.eLbhX59K;
    }
}
