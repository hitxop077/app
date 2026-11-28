package p688wj;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements XbU7b {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public RFQ3AA8(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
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

    @Override // p688wj.XbU7b
    public String eszJ2B0a() {
        String json = new Gson().toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ClickEventDescription(ctaName=" + this.eszJ2B0a + ", extra=" + this.aXYSYCVY + ")";
    }
}
