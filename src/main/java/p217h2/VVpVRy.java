package p217h2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy implements IJRDataModel {
    public static final int $stable = 0;
    private final String accountNumber;
    private final String ifscCode;

    public VVpVRy() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VVpVRy copy$default(VVpVRy vVpVRy, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vVpVRy.accountNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = vVpVRy.ifscCode;
        }
        return vVpVRy.copy(str, str2);
    }

    public final String component1() {
        return this.accountNumber;
    }

    public final String component2() {
        return this.ifscCode;
    }

    public final VVpVRy copy(String str, String str2) {
        return new VVpVRy(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.accountNumber, vVpVRy.accountNumber) && Intrinsics.areEqual(this.ifscCode, vVpVRy.ifscCode);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public int hashCode() {
        String str = this.accountNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifscCode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ChatBankDetails(accountNumber=" + this.accountNumber + ", ifscCode=" + this.ifscCode + ")";
    }

    public VVpVRy(String str, String str2) {
        this.accountNumber = str;
        this.ifscCode = str2;
    }

    public /* synthetic */ VVpVRy(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
