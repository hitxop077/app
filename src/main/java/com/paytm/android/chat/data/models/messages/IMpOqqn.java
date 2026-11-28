package com.paytm.android.chat.data.models.messages;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class IMpOqqn {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final ComposeList qLLw0g;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final ComposeList zPJpxWz;

    public IMpOqqn(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ComposeList composeList, ComposeList composeList2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = str5;
        this.osx7Pl0E = str6;
        this.dUI84 = str7;
        this.oZ7qYn = str8;
        this.rjljd6i = str9;
        this.zPJpxWz = composeList;
        this.qLLw0g = composeList2;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final ComposeList dUI84() {
        return this.qLLw0g;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMpOqqn)) {
            return false;
        }
        IMpOqqn iMpOqqn = (IMpOqqn) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iMpOqqn.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, iMpOqqn.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, iMpOqqn.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, iMpOqqn.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, iMpOqqn.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, iMpOqqn.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, iMpOqqn.dUI84) && Intrinsics.areEqual(this.oZ7qYn, iMpOqqn.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, iMpOqqn.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, iMpOqqn.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, iMpOqqn.qLLw0g);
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
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ComposeList composeList = this.zPJpxWz;
        int iHashCode10 = (iHashCode9 + (composeList == null ? 0 : composeList.hashCode())) * 31;
        ComposeList composeList2 = this.qLLw0g;
        return iHashCode10 + (composeList2 != null ? composeList2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final ComposeList oZ7qYn() {
        return this.zPJpxWz;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "UIChatUPIModel(amount=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ", note=" + this.eLbhX59K + ", expireOn=" + this.zDWsfFRp + ", payerVpa=" + this.ivfTYNl + ", payeeVpa=" + this.osx7Pl0E + ", payeeName=" + this.dUI84 + ", msgStatus=" + this.oZ7qYn + ", previewMsg=" + this.rjljd6i + ", senderCtas=" + this.zPJpxWz + ", receiverCtas=" + this.qLLw0g + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public /* synthetic */ IMpOqqn(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, ComposeList composeList, ComposeList composeList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : composeList, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : composeList2);
    }
}
