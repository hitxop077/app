package net.one97.paytm.passbook.tags.v3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final RFQ3AA8 ivfTYNl;
    public String zDWsfFRp;

    public AAnYcst(String str, boolean z10, String count, String tagType, RFQ3AA8 tagLabel) {
        Intrinsics.checkNotNullParameter(str, qYkcJkCHDCbfS.MJSAj);
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(tagLabel, "tagLabel");
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = count;
        this.zDWsfFRp = tagType;
        this.ivfTYNl = tagLabel;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, String str, boolean z10, String str2, String str3, RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aAnYcst.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            z10 = aAnYcst.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str2 = aAnYcst.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str3 = aAnYcst.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            rfq3aa8 = aAnYcst.ivfTYNl;
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        String str4 = str2;
        return aAnYcst.eszJ2B0a(str, z10, str4, str3, rfq3aa9);
    }

    public final boolean dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl;
    }

    public final AAnYcst eszJ2B0a(String name, boolean z10, String count, String tagType, RFQ3AA8 tagLabel) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(tagLabel, "tagLabel");
        return new AAnYcst(name, z10, count, tagType, tagLabel);
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final RFQ3AA8 ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "TagData(name=" + this.eszJ2B0a + ", isSelected=" + this.aXYSYCVY + ", count=" + this.eLbhX59K + ", tagType=" + this.zDWsfFRp + ", tagLabel=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ AAnYcst(String str, boolean z10, String str2, String str3, RFQ3AA8 rfq3aa8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "0" : str2, (i10 & 8) != 0 ? "" : str3, rfq3aa8);
    }
}
