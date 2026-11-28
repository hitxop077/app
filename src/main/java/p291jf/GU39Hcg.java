package p291jf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public final String aXYSYCVY;
    public final Integer eLbhX59K;
    public final String eszJ2B0a;
    public final Integer ivfTYNl;
    public final String zDWsfFRp;

    public GU39Hcg(String str, String str2, Integer num, String str3, Integer num2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = num;
        this.zDWsfFRp = str3;
        this.ivfTYNl = num2;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl);
    }

    public final Integer eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.ivfTYNl;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "InstrumentEduWidget(eduWidgetMsg=" + this.eszJ2B0a + ", eduMsgId=" + this.aXYSYCVY + ", icon=" + this.eLbhX59K + ", iconUrl=" + this.zDWsfFRp + ", background=" + this.ivfTYNl + ")";
    }

    public final Integer zDWsfFRp() {
        return this.eLbhX59K;
    }
}
