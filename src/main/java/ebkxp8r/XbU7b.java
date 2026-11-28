package ebkxp8r;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements RFQ3AA8 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;

    public XbU7b(String str, int i10, int i11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        if (this.aXYSYCVY < 0 || xbU7b.aXYSYCVY < 0) {
            return TextUtils.equals(this.eszJ2B0a, xbU7b.eszJ2B0a) && this.eLbhX59K == xbU7b.eLbhX59K;
        }
        return TextUtils.equals(this.eszJ2B0a, xbU7b.eszJ2B0a) && this.aXYSYCVY == xbU7b.aXYSYCVY && this.eLbhX59K == xbU7b.eLbhX59K;
    }

    public int hashCode() {
        return wodoxfe.LNd998w.aXYSYCVY(this.eszJ2B0a, Integer.valueOf(this.eLbhX59K));
    }
}
