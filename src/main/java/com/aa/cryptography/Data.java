package com.aa.cryptography;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/aa/cryptography/Data;", "", SFConstants.UPI_LITE_BALANCE, "", "maskedAccountNo", "fipId", CJRConstants.PASS_ACCT_TYPE, "dob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountType", "()Ljava/lang/String;", "getBalance", "getDob", "getFipId", "getMaskedAccountNo", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Data {
    private final String accountType;
    private final String balance;
    private final String dob;
    private final String fipId;
    private final String maskedAccountNo;

    public Data(String balance, String maskedAccountNo, String fipId, String accountType, String dob) {
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(maskedAccountNo, "maskedAccountNo");
        Intrinsics.checkNotNullParameter(fipId, "fipId");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(dob, "dob");
        this.balance = balance;
        this.maskedAccountNo = maskedAccountNo;
        this.fipId = fipId;
        this.accountType = accountType;
        this.dob = dob;
    }

    public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = data.balance;
        }
        if ((i10 & 2) != 0) {
            str2 = data.maskedAccountNo;
        }
        if ((i10 & 4) != 0) {
            str3 = data.fipId;
        }
        if ((i10 & 8) != 0) {
            str4 = data.accountType;
        }
        if ((i10 & 16) != 0) {
            str5 = data.dob;
        }
        String str6 = str5;
        String str7 = str3;
        return data.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaskedAccountNo() {
        return this.maskedAccountNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFipId() {
        return this.fipId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDob() {
        return this.dob;
    }

    public final Data copy(String balance, String maskedAccountNo, String fipId, String accountType, String dob) {
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(maskedAccountNo, "maskedAccountNo");
        Intrinsics.checkNotNullParameter(fipId, "fipId");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(dob, "dob");
        return new Data(balance, maskedAccountNo, fipId, accountType, dob);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return Intrinsics.areEqual(this.balance, data.balance) && Intrinsics.areEqual(this.maskedAccountNo, data.maskedAccountNo) && Intrinsics.areEqual(this.fipId, data.fipId) && Intrinsics.areEqual(this.accountType, data.accountType) && Intrinsics.areEqual(this.dob, data.dob);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getDob() {
        return this.dob;
    }

    public final String getFipId() {
        return this.fipId;
    }

    public final String getMaskedAccountNo() {
        return this.maskedAccountNo;
    }

    public int hashCode() {
        return (((((((this.balance.hashCode() * 31) + this.maskedAccountNo.hashCode()) * 31) + this.fipId.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.dob.hashCode();
    }

    public String toString() {
        return "Data(balance=" + this.balance + ", maskedAccountNo=" + this.maskedAccountNo + ", fipId=" + this.fipId + ", accountType=" + this.accountType + ", dob=" + this.dob + ')';
    }
}
