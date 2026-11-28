package p756z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ extends EY5bX.RFQ3AA8 {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;

    public GMtmhHQ(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.eszJ2B0a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.aXYSYCVY = str2;
        this.eLbhX59K = z10;
    }

    @Override // z.EY5bX.RFQ3AA8
    public boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // z.EY5bX.RFQ3AA8
    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX.RFQ3AA8) {
            EY5bX.RFQ3AA8 rfq3aa8 = (EY5bX.RFQ3AA8) obj;
            if (this.eszJ2B0a.equals(rfq3aa8.zDWsfFRp()) && this.aXYSYCVY.equals(rfq3aa8.eLbhX59K()) && this.eLbhX59K == rfq3aa8.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ (this.eLbhX59K ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.eszJ2B0a + ", osCodeName=" + this.aXYSYCVY + ", isRooted=" + this.eLbhX59K + "}";
    }

    @Override // z.EY5bX.RFQ3AA8
    public String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
