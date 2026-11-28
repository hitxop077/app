package p491q1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final List eszJ2B0a;

    public RFQ3AA8(List list, int i10, boolean z10) {
        this.eszJ2B0a = new ArrayList(list);
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean eLbhX59K(List list) {
        return this.eszJ2B0a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a.equals(rfq3aa8.eszJ2B0a()) && this.eLbhX59K == rfq3aa8.eLbhX59K;
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ Boolean.valueOf(this.eLbhX59K).hashCode();
    }

    public String toString() {
        return "{ " + this.eszJ2B0a + " }";
    }
}
