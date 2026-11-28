package p552s2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public RFQ3AA8(String sendBirdId, String sendbirdName) {
        Intrinsics.checkNotNullParameter(sendBirdId, "sendBirdId");
        Intrinsics.checkNotNullParameter(sendbirdName, "sendbirdName");
        this.eszJ2B0a = sendBirdId;
        this.aXYSYCVY = sendbirdName;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "ChatUsersEntity(sendBirdId=" + this.eszJ2B0a + ", sendbirdName=" + this.aXYSYCVY + ")";
    }
}
