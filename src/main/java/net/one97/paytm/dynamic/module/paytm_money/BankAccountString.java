package net.one97.paytm.dynamic.module.paytm_money;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0087\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00066"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/BankAccountString;", "", "bank", "", "ifsc", HicDZW.KEY_ACC_REF_ID, "maskedAccountNumber", CJRConstants.PASS_ACCT_TYPE, "name", "mpinSet", "txnAllowed", "branchAddress", "pgBankCode", "bankMetaData", "Lnet/one97/paytm/dynamic/module/paytm_money/BankMetaData;", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "", "Lnet/one97/paytm/dynamic/module/paytm_money/CredsAllowed;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/dynamic/module/paytm_money/BankMetaData;Ljava/util/List;)V", "getBank", "()Ljava/lang/String;", "getIfsc", "getAccRefId", "getMaskedAccountNumber", "getAccountType", "getName", "getMpinSet", "getTxnAllowed", "getBranchAddress", "getPgBankCode", "getBankMetaData", "()Lnet/one97/paytm/dynamic/module/paytm_money/BankMetaData;", "getCredsAllowed", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankAccountString {
    public static final int $stable = 8;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private final String accountType;

    @SerializedName("bank")
    private final String bank;

    @SerializedName("bankMetaData")
    private final BankMetaData bankMetaData;

    @SerializedName("branchAddress")
    private final String branchAddress;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private final List<CredsAllowed> credsAllowed;

    @SerializedName("ifsc")
    private final String ifsc;

    @SerializedName("maskedAccountNumber")
    private final String maskedAccountNumber;

    @SerializedName("mpinSet")
    private final String mpinSet;

    @SerializedName("name")
    private final String name;

    @SerializedName("pgBankCode")
    private final String pgBankCode;

    @SerializedName("txnAllowed")
    private final String txnAllowed;

    public BankAccountString(String bank, String ifsc, String accRefId, String maskedAccountNumber, String accountType, String name, String mpinSet, String txnAllowed, String branchAddress, String pgBankCode, BankMetaData bankMetaData, List<CredsAllowed> credsAllowed) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mpinSet, "mpinSet");
        Intrinsics.checkNotNullParameter(txnAllowed, "txnAllowed");
        Intrinsics.checkNotNullParameter(branchAddress, "branchAddress");
        Intrinsics.checkNotNullParameter(pgBankCode, "pgBankCode");
        Intrinsics.checkNotNullParameter(bankMetaData, "bankMetaData");
        Intrinsics.checkNotNullParameter(credsAllowed, "credsAllowed");
        this.bank = bank;
        this.ifsc = ifsc;
        this.accRefId = accRefId;
        this.maskedAccountNumber = maskedAccountNumber;
        this.accountType = accountType;
        this.name = name;
        this.mpinSet = mpinSet;
        this.txnAllowed = txnAllowed;
        this.branchAddress = branchAddress;
        this.pgBankCode = pgBankCode;
        this.bankMetaData = bankMetaData;
        this.credsAllowed = credsAllowed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankAccountString copy$default(BankAccountString bankAccountString, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, BankMetaData bankMetaData, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bankAccountString.bank;
        }
        if ((i10 & 2) != 0) {
            str2 = bankAccountString.ifsc;
        }
        if ((i10 & 4) != 0) {
            str3 = bankAccountString.accRefId;
        }
        if ((i10 & 8) != 0) {
            str4 = bankAccountString.maskedAccountNumber;
        }
        if ((i10 & 16) != 0) {
            str5 = bankAccountString.accountType;
        }
        if ((i10 & 32) != 0) {
            str6 = bankAccountString.name;
        }
        if ((i10 & 64) != 0) {
            str7 = bankAccountString.mpinSet;
        }
        if ((i10 & 128) != 0) {
            str8 = bankAccountString.txnAllowed;
        }
        if ((i10 & 256) != 0) {
            str9 = bankAccountString.branchAddress;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = bankAccountString.pgBankCode;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bankMetaData = bankAccountString.bankMetaData;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            list = bankAccountString.credsAllowed;
        }
        BankMetaData bankMetaData2 = bankMetaData;
        List list2 = list;
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return bankAccountString.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12, bankMetaData2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BankMetaData getBankMetaData() {
        return this.bankMetaData;
    }

    public final List<CredsAllowed> component12() {
        return this.credsAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final BankAccountString copy(String bank, String ifsc, String accRefId, String maskedAccountNumber, String accountType, String name, String mpinSet, String txnAllowed, String branchAddress, String pgBankCode, BankMetaData bankMetaData, List<CredsAllowed> credsAllowed) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(maskedAccountNumber, "maskedAccountNumber");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mpinSet, "mpinSet");
        Intrinsics.checkNotNullParameter(txnAllowed, "txnAllowed");
        Intrinsics.checkNotNullParameter(branchAddress, "branchAddress");
        Intrinsics.checkNotNullParameter(pgBankCode, "pgBankCode");
        Intrinsics.checkNotNullParameter(bankMetaData, "bankMetaData");
        Intrinsics.checkNotNullParameter(credsAllowed, "credsAllowed");
        return new BankAccountString(bank, ifsc, accRefId, maskedAccountNumber, accountType, name, mpinSet, txnAllowed, branchAddress, pgBankCode, bankMetaData, credsAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankAccountString)) {
            return false;
        }
        BankAccountString bankAccountString = (BankAccountString) other;
        return Intrinsics.areEqual(this.bank, bankAccountString.bank) && Intrinsics.areEqual(this.ifsc, bankAccountString.ifsc) && Intrinsics.areEqual(this.accRefId, bankAccountString.accRefId) && Intrinsics.areEqual(this.maskedAccountNumber, bankAccountString.maskedAccountNumber) && Intrinsics.areEqual(this.accountType, bankAccountString.accountType) && Intrinsics.areEqual(this.name, bankAccountString.name) && Intrinsics.areEqual(this.mpinSet, bankAccountString.mpinSet) && Intrinsics.areEqual(this.txnAllowed, bankAccountString.txnAllowed) && Intrinsics.areEqual(this.branchAddress, bankAccountString.branchAddress) && Intrinsics.areEqual(this.pgBankCode, bankAccountString.pgBankCode) && Intrinsics.areEqual(this.bankMetaData, bankAccountString.bankMetaData) && Intrinsics.areEqual(this.credsAllowed, bankAccountString.credsAllowed);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBank() {
        return this.bank;
    }

    public final BankMetaData getBankMetaData() {
        return this.bankMetaData;
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final List<CredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPgBankCode() {
        return this.pgBankCode;
    }

    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.bank.hashCode() * 31) + this.ifsc.hashCode()) * 31) + this.accRefId.hashCode()) * 31) + this.maskedAccountNumber.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.name.hashCode()) * 31) + this.mpinSet.hashCode()) * 31) + this.txnAllowed.hashCode()) * 31) + this.branchAddress.hashCode()) * 31) + this.pgBankCode.hashCode()) * 31) + this.bankMetaData.hashCode()) * 31) + this.credsAllowed.hashCode();
    }

    public String toString() {
        return "BankAccountString(bank=" + this.bank + ", ifsc=" + this.ifsc + ", accRefId=" + this.accRefId + ", maskedAccountNumber=" + this.maskedAccountNumber + ", accountType=" + this.accountType + ", name=" + this.name + ", mpinSet=" + this.mpinSet + ", txnAllowed=" + this.txnAllowed + ", branchAddress=" + this.branchAddress + ", pgBankCode=" + this.pgBankCode + ", bankMetaData=" + this.bankMetaData + ", credsAllowed=" + this.credsAllowed + ")";
    }
}
