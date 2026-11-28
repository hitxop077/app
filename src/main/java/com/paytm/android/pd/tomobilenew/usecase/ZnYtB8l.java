package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZnYtB8l {
    public final String aXYSYCVY;
    public final Long dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final Long oZ7qYn;
    public final String osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;

    public ZnYtB8l(String label1, String str, String str2, String str3, String str4, String str5, Long l10, Long l11, boolean z10) {
        Intrinsics.checkNotNullParameter(label1, "label1");
        this.eszJ2B0a = label1;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = l10;
        this.oZ7qYn = l11;
        this.rjljd6i = z10;
    }

    public final Long aXYSYCVY() {
        return this.dUI84;
    }

    public final String dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, znYtB8l.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, znYtB8l.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, znYtB8l.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, znYtB8l.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, znYtB8l.dUI84) && Intrinsics.areEqual(this.oZ7qYn, znYtB8l.oZ7qYn) && this.rjljd6i == znYtB8l.rjljd6i;
    }

    public final Long eszJ2B0a() {
        return this.oZ7qYn;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l10 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.oZ7qYn;
        return ((iHashCode7 + (l11 != null ? l11.hashCode() : 0)) * 31) + Boolean.hashCode(this.rjljd6i);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final String oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final boolean rjljd6i() {
        return this.rjljd6i;
    }

    public String toString() {
        return "SuggestionPerfEvent(label1=" + this.eszJ2B0a + ", experimentId=" + this.aXYSYCVY + ", ruleId=" + this.eLbhX59K + ", verticalId=" + this.zDWsfFRp + ", trigger=" + this.ivfTYNl + ", reason=" + this.osx7Pl0E + ", durationMs=" + this.dUI84 + ", count=" + this.oZ7qYn + ", isError=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ ZnYtB8l(String str, String str2, String str3, String str4, String str5, String str6, Long l10, Long l11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : l10, (i10 & 128) != 0 ? null : l11, (i10 & 256) != 0 ? false : z10);
    }
}
