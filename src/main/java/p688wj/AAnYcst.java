package p688wj;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements XbU7b {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public AAnYcst(String str, String str2, String str3, String str4, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl);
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
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ivfTYNl;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ApiResponseDescription(url=" + this.eszJ2B0a + ", httpRespCode=" + this.aXYSYCVY + ", bodyRespCode=" + this.eLbhX59K + ", fromCache=" + this.zDWsfFRp + ", extra=" + this.ivfTYNl + ")";
    }
}
