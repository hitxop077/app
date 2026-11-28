package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import androidx.compose.ui.text.VX4rr;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public final WeakHashMap eszJ2B0a = new WeakHashMap();
    public final WeakHashMap aXYSYCVY = new WeakHashMap();
    public final WeakHashMap eLbhX59K = new WeakHashMap();

    public final URLSpan aXYSYCVY(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8) {
        WeakHashMap weakHashMap = this.aXYSYCVY;
        Object uRLSpan = weakHashMap.get(rfq3aa8);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(((androidx.compose.ui.text.Bv3FS.AAnYcst) rfq3aa8.ivfTYNl()).eLbhX59K());
            weakHashMap.put(rfq3aa8, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }

    public final URLSpan eLbhX59K(VX4rr vX4rr) {
        WeakHashMap weakHashMap = this.eszJ2B0a;
        Object uRLSpan = weakHashMap.get(vX4rr);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(vX4rr.eszJ2B0a());
            weakHashMap.put(vX4rr, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }

    public final ClickableSpan eszJ2B0a(androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8) {
        WeakHashMap weakHashMap = this.eLbhX59K;
        Object bv3FS = weakHashMap.get(rfq3aa8);
        if (bv3FS == null) {
            bv3FS = new Bv3FS((androidx.compose.ui.text.Bv3FS) rfq3aa8.ivfTYNl());
            weakHashMap.put(rfq3aa8, bv3FS);
        }
        return (ClickableSpan) bv3FS;
    }
}
