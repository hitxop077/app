package dt09zy0s;

import a3q01h.VVpVRy;
import hd07qwtb.JmXmcSi;
import hd07qwtb.VI3TfJlk;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import k6vab.H8UuVVi;
import qszy7qz.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements N1vNRFSd {
    public static final Logger osx7Pl0E = Logger.getLogger(JmXmcSi.class.getName());
    public final Executor aXYSYCVY;
    public final a3q01h.N1vNRFSd eLbhX59K;
    public final H8UuVVi eszJ2B0a;
    public final n78gzh.AAnYcst ivfTYNl;
    public final cjh72uj.LNd998w zDWsfFRp;

    public RFQ3AA8(Executor executor, a3q01h.N1vNRFSd n1vNRFSd, H8UuVVi h8UuVVi, cjh72uj.LNd998w lNd998w, n78gzh.AAnYcst aAnYcst) {
        this.aXYSYCVY = executor;
        this.eLbhX59K = n1vNRFSd;
        this.eszJ2B0a = h8UuVVi;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = aAnYcst;
    }

    public static /* synthetic */ Object aXYSYCVY(RFQ3AA8 rfq3aa8, VI3TfJlk vI3TfJlk, hd07qwtb.HicDZW hicDZW) {
        rfq3aa8.zDWsfFRp.pjLCAo(vI3TfJlk, hicDZW);
        rfq3aa8.eszJ2B0a.eszJ2B0a(vI3TfJlk, 1);
        return null;
    }

    public static /* synthetic */ void eLbhX59K(final RFQ3AA8 rfq3aa8, final VI3TfJlk vI3TfJlk, Lx1jI lx1jI, hd07qwtb.HicDZW hicDZW) {
        rfq3aa8.getClass();
        try {
            VVpVRy vVpVRy = rfq3aa8.eLbhX59K.get(vI3TfJlk.aXYSYCVY());
            if (vVpVRy == null) {
                String str = String.format("Transport backend '%s' is not registered", vI3TfJlk.aXYSYCVY());
                osx7Pl0E.warning(str);
                lx1jI.eszJ2B0a(new IllegalArgumentException(str));
            } else {
                final hd07qwtb.HicDZW hicDZWAXYSYCVY = vVpVRy.aXYSYCVY(hicDZW);
                rfq3aa8.ivfTYNl.dUI84(new n78gzh.AAnYcst.MY3jR() { // from class: dt09zy0s.AAnYcst
                    @Override // n78gzh.AAnYcst.MY3jR
                    public final Object execute() {
                        return RFQ3AA8.aXYSYCVY(this.eszJ2B0a, vI3TfJlk, hicDZWAXYSYCVY);
                    }
                });
                lx1jI.eszJ2B0a(null);
            }
        } catch (Exception e10) {
            osx7Pl0E.warning("Error scheduling event " + e10.getMessage());
            lx1jI.eszJ2B0a(e10);
        }
    }

    @Override // dt09zy0s.N1vNRFSd
    public void eszJ2B0a(final VI3TfJlk vI3TfJlk, final hd07qwtb.HicDZW hicDZW, final Lx1jI lx1jI) {
        this.aXYSYCVY.execute(new Runnable() { // from class: dt09zy0s.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.eLbhX59K(this.njNibPNp, vI3TfJlk, lx1jI, hicDZW);
            }
        });
    }
}
