package Go;

import Mj.UpiSinglePspBankAccount;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends RFQ3AA8 {
    public String aXYSYCVY;
    public UpiSinglePspBankAccount dUI84;
    public String eLbhX59K;
    public String ivfTYNl;
    public String oZ7qYn;
    public boolean osx7Pl0E;
    public boolean zDWsfFRp;

    public /* synthetic */ AAnYcst(String str, String str2, boolean z10, String str3, boolean z11, UpiSinglePspBankAccount upiSinglePspBankAccount, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, str3, (i10 & 16) != 0 ? false : z11, upiSinglePspBankAccount, (i10 & 64) != 0 ? null : str4);
    }

    public final String dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && this.osx7Pl0E == aAnYcst.osx7Pl0E && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn);
    }

    public int hashCode() {
        int iHashCode = ((((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.dUI84;
        int iHashCode3 = (iHashCode2 + (upiSinglePspBankAccount == null ? 0 : upiSinglePspBankAccount.hashCode())) * 31;
        String str2 = this.oZ7qYn;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final UpiSinglePspBankAccount ivfTYNl() {
        return this.dUI84;
    }

    public final boolean oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final void q1ORKN(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final void qLLw0g(String str) {
        this.oZ7qYn = str;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "BankAccountItemViewUIModel(maskedAccountNo=" + this.aXYSYCVY + ", checkBalanceText=" + this.eLbhX59K + ", isMPinSet=" + this.zDWsfFRp + ", availBalance=" + this.ivfTYNl + ", showCheckBalanceProgress=" + this.osx7Pl0E + ", debitBank=" + this.dUI84 + ", errorMessage=" + this.oZ7qYn + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final void zPJpxWz(String str) {
        this.ivfTYNl = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(String maskedAccountNo, String checkBalanceText, boolean z10, String str, boolean z11, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        super(false, 1, null);
        Intrinsics.checkNotNullParameter(maskedAccountNo, "maskedAccountNo");
        Intrinsics.checkNotNullParameter(checkBalanceText, "checkBalanceText");
        this.aXYSYCVY = maskedAccountNo;
        this.eLbhX59K = checkBalanceText;
        this.zDWsfFRp = z10;
        this.ivfTYNl = str;
        this.osx7Pl0E = z11;
        this.dUI84 = upiSinglePspBankAccount;
        this.oZ7qYn = str2;
    }
}
