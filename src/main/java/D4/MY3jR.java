package D4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 0;
    private final String amount;
    private final String bankAccRefId;
    private final String bankLogoUrl;
    private final String bankName;
    private final boolean isLoading;
    private final Boolean isMPinSet;

    public MY3jR(String bankAccRefId, String bankName, String str, Boolean bool, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(bankAccRefId, "bankAccRefId");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        this.bankAccRefId = bankAccRefId;
        this.bankName = bankName;
        this.bankLogoUrl = str;
        this.isMPinSet = bool;
        this.amount = str2;
        this.isLoading = z10;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, Boolean bool, String str4, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.bankAccRefId;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.bankName;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.bankLogoUrl;
        }
        if ((i10 & 8) != 0) {
            bool = mY3jR.isMPinSet;
        }
        if ((i10 & 16) != 0) {
            str4 = mY3jR.amount;
        }
        if ((i10 & 32) != 0) {
            z10 = mY3jR.isLoading;
        }
        String str5 = str4;
        boolean z11 = z10;
        return mY3jR.copy(str, str2, str3, bool, str5, z11);
    }

    public final String component1() {
        return this.bankAccRefId;
    }

    public final String component2() {
        return this.bankName;
    }

    public final String component3() {
        return this.bankLogoUrl;
    }

    public final Boolean component4() {
        return this.isMPinSet;
    }

    public final String component5() {
        return this.amount;
    }

    public final boolean component6() {
        return this.isLoading;
    }

    public final MY3jR copy(String bankAccRefId, String bankName, String str, Boolean bool, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(bankAccRefId, "bankAccRefId");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        return new MY3jR(bankAccRefId, bankName, str, bool, str2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.bankAccRefId, mY3jR.bankAccRefId) && Intrinsics.areEqual(this.bankName, mY3jR.bankName) && Intrinsics.areEqual(this.bankLogoUrl, mY3jR.bankLogoUrl) && Intrinsics.areEqual(this.isMPinSet, mY3jR.isMPinSet) && Intrinsics.areEqual(this.amount, mY3jR.amount) && this.isLoading == mY3jR.isLoading;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankAccRefId() {
        return this.bankAccRefId;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public int hashCode() {
        int iHashCode = ((this.bankAccRefId.hashCode() * 31) + this.bankName.hashCode()) * 31;
        String str = this.bankLogoUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isMPinSet;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.amount;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final Boolean isMPinSet() {
        return this.isMPinSet;
    }

    public String toString() {
        return "BankData(bankAccRefId=" + this.bankAccRefId + ", bankName=" + this.bankName + ", bankLogoUrl=" + this.bankLogoUrl + ", isMPinSet=" + this.isMPinSet + ", amount=" + this.amount + ", isLoading=" + this.isLoading + ")";
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, Boolean bool, String str4, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : str4, z10);
    }
}
