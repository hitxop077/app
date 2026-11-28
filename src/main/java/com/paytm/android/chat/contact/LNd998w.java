package com.paytm.android.chat.contact;

import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String dUI84;
    public final Boolean eLbhX59K;
    public final Boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public LNd998w(Boolean bool, String str, Boolean bool2, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11) {
        this.eszJ2B0a = bool;
        this.aXYSYCVY = str;
        this.eLbhX59K = bool2;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = str6;
        this.rjljd6i = z10;
        this.zPJpxWz = z11;
    }

    public static /* synthetic */ LNd998w aXYSYCVY(LNd998w lNd998w, Boolean bool, String str, Boolean bool2, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = lNd998w.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str = lNd998w.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            bool2 = lNd998w.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str2 = lNd998w.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            str3 = lNd998w.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            str4 = lNd998w.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            str5 = lNd998w.dUI84;
        }
        if ((i10 & 128) != 0) {
            str6 = lNd998w.oZ7qYn;
        }
        if ((i10 & 256) != 0) {
            z10 = lNd998w.rjljd6i;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z11 = lNd998w.zPJpxWz;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return lNd998w.eszJ2B0a(bool, str, bool2, str2, str9, str10, str7, str8, z12, z13);
    }

    public final String dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn) && this.rjljd6i == lNd998w.rjljd6i && this.zPJpxWz == lNd998w.zPJpxWz;
    }

    public final LNd998w eszJ2B0a(Boolean bool, String str, Boolean bool2, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11) {
        return new LNd998w(bool, str, bool2, str2, str3, str4, str5, str6, z10, z11);
    }

    public int hashCode() {
        Boolean bool = this.eszJ2B0a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.oZ7qYn;
        return ((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final Boolean oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final boolean rjljd6i() {
        return this.rjljd6i;
    }

    public String toString() {
        return "ChatAddMembersItemModel(isAlreadySelected=" + this.eszJ2B0a + ", photoUri=" + this.aXYSYCVY + ", isSelected=" + this.eLbhX59K + ", name=" + this.zDWsfFRp + ", sendbirdId=" + this.ivfTYNl + ", phoneNumber=" + this.osx7Pl0E + ", featureJson=" + this.dUI84 + ", displayPhoneNumber=" + this.oZ7qYn + ", isDividerVisible=" + this.rjljd6i + ", isUserDeactivated=" + this.zPJpxWz + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public final Boolean zPJpxWz() {
        return this.eLbhX59K;
    }
}
