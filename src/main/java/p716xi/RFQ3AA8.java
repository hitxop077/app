package p716xi;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final int eszJ2B0a;

    public RFQ3AA8(int i10, String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = imageUrl;
    }

    public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = rfq3aa8.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            str = rfq3aa8.aXYSYCVY;
        }
        return rfq3aa8.eszJ2B0a(i10, str);
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    public final RFQ3AA8 eszJ2B0a(int i10, String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new RFQ3AA8(i10, imageUrl);
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ScratchCardDetails(count=" + this.eszJ2B0a + ", imageUrl=" + this.aXYSYCVY + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
