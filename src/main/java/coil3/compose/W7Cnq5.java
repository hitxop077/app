package coil3.compose;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements vg4mw.XbU7b {
        @Override // vg4mw.XbU7b
        public Drawable aXYSYCVY() {
            return null;
        }

        @Override // vg4mw.XbU7b
        public View getView() {
            throw new UnsupportedOperationException();
        }
    }

    public static final Lx1jI eszJ2B0a(N1vNRFSd.RFQ3AA8 rfq3aa8, N1vNRFSd.RFQ3AA8 rfq3aa9, androidx.compose.ui.layout.Lx1jI lx1jI) {
        aa9a0.HicDZW hicDZWEszJ2B0a;
        if (!(rfq3aa9 instanceof N1vNRFSd.RFQ3AA8.LNd998w)) {
            if (rfq3aa9 instanceof N1vNRFSd.RFQ3AA8.AAnYcst) {
                hicDZWEszJ2B0a = ((N1vNRFSd.RFQ3AA8.AAnYcst) rfq3aa9).eszJ2B0a();
            }
            return null;
        }
        hicDZWEszJ2B0a = ((N1vNRFSd.RFQ3AA8.LNd998w) rfq3aa9).eszJ2B0a();
        vg4mw.N1vNRFSd n1vNRFSdEszJ2B0a = aa9a0.GU39Hcg.q1ORKN(hicDZWEszJ2B0a.getRequest()).eszJ2B0a(eszJ2B0a, hicDZWEszJ2B0a);
        if (n1vNRFSdEszJ2B0a instanceof vg4mw.RFQ3AA8) {
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = rfq3aa8 instanceof N1vNRFSd.RFQ3AA8.C0812RFQ3AA8 ? rfq3aa8.eLbhX59K() : null;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = rfq3aa9.eLbhX59K();
            Duration.Companion companion = Duration.INSTANCE;
            vg4mw.RFQ3AA8 rfq3aa10 = (vg4mw.RFQ3AA8) n1vNRFSdEszJ2B0a;
            return new Lx1jI(lNd998wELbhX59K, lNd998wELbhX59K2, lx1jI, DurationKt.toDuration(rfq3aa10.aXYSYCVY(), DurationUnit.MILLISECONDS), null, ((hicDZWEszJ2B0a instanceof aa9a0.NUIvmoc) && ((aa9a0.NUIvmoc) hicDZWEszJ2B0a).aXYSYCVY()) ? false : true, rfq3aa10.eLbhX59K(), 16, null);
        }
        return null;
    }
}
