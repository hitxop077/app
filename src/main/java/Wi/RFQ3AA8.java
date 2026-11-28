package Wi;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;

    public RFQ3AA8(int i10, String statusMessage, String str) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = statusMessage;
        this.eLbhX59K = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "NetworkResponse(statusCode=" + this.eszJ2B0a + ", statusMessage=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ")";
    }
}
