package net.one97.paytm.upi.transaction.mandate.utils;

import Mj.UpiSinglePspBankAccount;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final List qLLw0g;
    public final String rjljd6i;
    public final UpiSinglePspBankAccount uTIfLNK0;
    public final String uYRSwDm;
    public final boolean yxejkub;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public MY3jR(String formattedAmount, String payeeVpa, String payerVpa, String payeeName, String str, String str2, String txnId, String mcc, String str3, String str4, List list, String str5, UpiSinglePspBankAccount upiSinglePspBankAccount, String str6, boolean z10) {
        Intrinsics.checkNotNullParameter(formattedAmount, "formattedAmount");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(mcc, "mcc");
        this.eszJ2B0a = formattedAmount;
        this.aXYSYCVY = payeeVpa;
        this.eLbhX59K = payerVpa;
        this.zDWsfFRp = payeeName;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = txnId;
        this.oZ7qYn = mcc;
        this.rjljd6i = str3;
        this.zPJpxWz = str4;
        this.qLLw0g = list;
        this.q1ORKN = str5;
        this.uTIfLNK0 = upiSinglePspBankAccount;
        this.uYRSwDm = str6;
        this.yxejkub = z10;
    }

    public final String aXYSYCVY() {
        return this.q1ORKN;
    }

    public final String dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm) && this.yxejkub == mY3jR.yxejkub;
    }

    public final List eszJ2B0a() {
        return this.qLLw0g;
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31;
        String str3 = this.rjljd6i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zPJpxWz;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.qLLw0g;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.q1ORKN;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (upiSinglePspBankAccount == null ? 0 : upiSinglePspBankAccount.hashCode())) * 31;
        String str6 = this.uYRSwDm;
        return ((iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.yxejkub);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.uYRSwDm;
    }

    public final String q1ORKN() {
        return this.zPJpxWz;
    }

    public final String qLLw0g() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "CommonLibInput(formattedAmount=" + this.eszJ2B0a + ", payeeVpa=" + this.aXYSYCVY + ", payerVpa=" + this.eLbhX59K + ", payeeName=" + this.zDWsfFRp + ", comments=" + this.ivfTYNl + ", maskedAccountNum=" + this.osx7Pl0E + ", txnId=" + this.dUI84 + ", mcc=" + this.oZ7qYn + ", refId=" + this.rjljd6i + ", refUrl=" + this.zPJpxWz + ", bankCreds=" + this.qLLw0g + ", bankName=" + this.q1ORKN + ", debitAccount=" + this.uTIfLNK0 + ", mandateSubType=" + this.uYRSwDm + ", verifiedMerchant=" + this.yxejkub + ")";
    }

    public final String uTIfLNK0() {
        return this.dUI84;
    }

    public final boolean uYRSwDm() {
        return this.yxejkub;
    }

    public final UpiSinglePspBankAccount zDWsfFRp() {
        return this.uTIfLNK0;
    }

    public final String zPJpxWz() {
        return this.eLbhX59K;
    }
}
