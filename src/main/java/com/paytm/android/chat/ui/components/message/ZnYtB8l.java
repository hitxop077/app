package com.paytm.android.chat.ui.components.message;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZnYtB8l {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public ZnYtB8l(String str, String str2, String str3, String str4, List list, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = list;
        this.osx7Pl0E = str5;
    }

    public static /* synthetic */ ZnYtB8l aXYSYCVY(ZnYtB8l znYtB8l, String str, String str2, String str3, String str4, List list, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = znYtB8l.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str2 = znYtB8l.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str3 = znYtB8l.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            str4 = znYtB8l.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            list = znYtB8l.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            str5 = znYtB8l.osx7Pl0E;
        }
        List list2 = list;
        String str6 = str5;
        return znYtB8l.eszJ2B0a(str, str2, str3, str4, list2, str6);
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final List eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, znYtB8l.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, znYtB8l.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, znYtB8l.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, znYtB8l.osx7Pl0E);
    }

    public final ZnYtB8l eszJ2B0a(String str, String str2, String str3, String str4, List list, String str5) {
        return new ZnYtB8l(str, str2, str3, str4, list, str5);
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
        List list = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.osx7Pl0E;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "GenericMessageParams(senderTitle=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", desc=" + this.eLbhX59K + ", image=" + this.zDWsfFRp + ", ctaList=" + this.ivfTYNl + ", senderTextColor=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
