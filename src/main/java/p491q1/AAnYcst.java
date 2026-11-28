package p491q1;

import p461p1.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final p461p1.AAnYcst aXYSYCVY;
    public final p461p1.AAnYcst eLbhX59K;
    public final boolean eszJ2B0a;
    public final RFQ3AA8 zDWsfFRp;

    public AAnYcst(p461p1.AAnYcst aAnYcst, p461p1.AAnYcst aAnYcst2, RFQ3AA8 rfq3aa8, boolean z10) {
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = aAnYcst2;
        this.zDWsfFRp = rfq3aa8;
        this.eszJ2B0a = z10;
    }

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int ivfTYNl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public RFQ3AA8 aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public p461p1.AAnYcst eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return eszJ2B0a(this.aXYSYCVY, aAnYcst.aXYSYCVY) && eszJ2B0a(this.eLbhX59K, aAnYcst.eLbhX59K) && eszJ2B0a(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public int hashCode() {
        return (ivfTYNl(this.aXYSYCVY) ^ ivfTYNl(this.eLbhX59K)) ^ ivfTYNl(this.zDWsfFRp);
    }

    public boolean osx7Pl0E() {
        return this.eLbhX59K == null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.aXYSYCVY);
        sb2.append(" , ");
        sb2.append(this.eLbhX59K);
        sb2.append(" : ");
        RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        sb2.append(rfq3aa8 == null ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : Integer.valueOf(rfq3aa8.eLbhX59K()));
        sb2.append(" ]");
        return sb2.toString();
    }

    public p461p1.AAnYcst zDWsfFRp() {
        return this.eLbhX59K;
    }
}
