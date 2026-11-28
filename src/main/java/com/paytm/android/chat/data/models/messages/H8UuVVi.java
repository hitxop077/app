package com.paytm.android.chat.data.models.messages;

import com.paytm.android.chat.bean.CtaType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class H8UuVVi {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public H8UuVVi(String str, String str2, String str3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
    }

    public final CtaType aXYSYCVY() {
        return CtaType.INSTANCE.eszJ2B0a(this.eLbhX59K);
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, h8UuVVi.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, h8UuVVi.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, h8UuVVi.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UICTAModel(btnText=" + this.eszJ2B0a + ", deeplink=" + this.aXYSYCVY + ", type=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ H8UuVVi(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
