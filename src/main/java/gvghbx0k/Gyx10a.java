package gvghbx0k;

import com.airbnb.lottie.QChIE25g;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a implements RFQ3AA8 {
    public final List aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public Gyx10a(String str, List list, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = list;
        this.eLbhX59K = z10;
    }

    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // gvghbx0k.RFQ3AA8
    public f3xyot.RFQ3AA8 eszJ2B0a(QChIE25g qChIE25g, com.airbnb.lottie.HicDZW hicDZW, qj7xas.AAnYcst aAnYcst) {
        return new f3xyot.LNd998w(qChIE25g, aAnYcst, this, hicDZW);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.eszJ2B0a + "' Shapes: " + Arrays.toString(this.aXYSYCVY.toArray()) + '}';
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K;
    }
}
