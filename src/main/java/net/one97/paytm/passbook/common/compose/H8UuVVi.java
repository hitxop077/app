package net.one97.paytm.passbook.common.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class H8UuVVi {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final IMpOqqn eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public H8UuVVi(IMpOqqn iMpOqqn, String str, String str2, String str3, String str4) {
        this.eszJ2B0a = iMpOqqn;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final IMpOqqn eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, h8UuVVi.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, h8UuVVi.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, h8UuVVi.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, h8UuVVi.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, h8UuVVi.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        IMpOqqn iMpOqqn = this.eszJ2B0a;
        int iHashCode = (iMpOqqn == null ? 0 : iMpOqqn.hashCode()) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PBBottomSheetErrorUiState(image=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", subTitle=" + this.eLbhX59K + ", ctaText=" + this.zDWsfFRp + ", deeplink=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ H8UuVVi(IMpOqqn iMpOqqn, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : iMpOqqn, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }
}
