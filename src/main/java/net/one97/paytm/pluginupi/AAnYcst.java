package net.one97.paytm.pluginupi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Boolean ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String str, String str2, String str3, String str4, Boolean bool, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = bool;
        this.osx7Pl0E = str5;
    }

    public final boolean aXYSYCVY() {
        return this.dUI84;
    }

    public final Boolean dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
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
        Boolean bool = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.osx7Pl0E;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn(boolean z10) {
        this.dUI84 = z10;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "UpiInteractionMetaInfo(screenName=" + this.eszJ2B0a + ", flowName=" + this.aXYSYCVY + ", verticalId=" + this.eLbhX59K + ", source=" + this.zDWsfFRp + ", isFromMerchantSDK=" + this.ivfTYNl + ", postDeBFlowName=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, Boolean bool, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? Boolean.FALSE : bool, (i10 & 32) != 0 ? null : str5);
    }
}
