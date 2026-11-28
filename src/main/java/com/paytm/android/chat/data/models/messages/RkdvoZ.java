package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public RkdvoZ(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
        this.osx7Pl0E = str6;
        this.dUI84 = str7;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rkdvoZ.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rkdvoZ.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rkdvoZ.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rkdvoZ.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rkdvoZ.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rkdvoZ.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, rkdvoZ.dUI84);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dUI84;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "UIChatSplitModel(s_id=" + this.eszJ2B0a + ", s_n=" + this.aXYSYCVY + ", i_s_n_e=" + this.eLbhX59K + ", display_amount=" + this.zDWsfFRp + ", sender_desc=" + this.ivfTYNl + ", receiver_desc=" + this.osx7Pl0E + ", message=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
