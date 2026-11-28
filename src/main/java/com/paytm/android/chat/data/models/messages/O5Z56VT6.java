package com.paytm.android.chat.data.models.messages;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 {
    public final String aXYSYCVY;
    public final Integer dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final Boolean oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public O5Z56VT6(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Boolean bool, String str7, String str8) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
        this.osx7Pl0E = str6;
        this.dUI84 = num;
        this.oZ7qYn = bool;
        this.rjljd6i = str7;
        this.zPJpxWz = str8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, o5z56vt6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, o5z56vt6.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, o5z56vt6.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, o5z56vt6.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, o5z56vt6.dUI84) && Intrinsics.areEqual(this.oZ7qYn, o5z56vt6.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, o5z56vt6.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, o5z56vt6.zPJpxWz);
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
        Integer num = this.dUI84;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.zPJpxWz;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "ReplyModel(messageId=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", content=" + this.eLbhX59K + ", localContent=" + this.zDWsfFRp + ", url=" + this.ivfTYNl + ", userId=" + this.osx7Pl0E + ", type=" + this.dUI84 + ", isForward=" + this.oZ7qYn + ", senderReplyText=" + this.rjljd6i + ", receiverReplyText=" + this.zPJpxWz + ")";
    }
}
