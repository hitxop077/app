package Nj;

import Mj.UpiCredsAllowed;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: renamed from: Nj.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J \u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J \u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\nHÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0012\u0010&\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018JÔ\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u00105R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00102\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00102\u001a\u0004\b8\u0010\u0018\"\u0004\b9\u00105R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u00102\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u00105R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u00105R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010>\u001a\u0004\b?\u0010\u001e\"\u0004\b@\u0010AR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00102\u001a\u0004\bB\u0010\u0018\"\u0004\bC\u00105R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00102\u001a\u0004\bD\u0010\u0018\"\u0004\bE\u00105R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u00102\u001a\u0004\bF\u0010\u0018\"\u0004\bG\u00105R2\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010>\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010AR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010J\u001a\u0004\b\u0011\u0010$\"\u0004\bK\u0010LR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u00102\u001a\u0004\bM\u0010\u0018\"\u0004\bN\u00105R$\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010J\u001a\u0004\b\u0013\u0010$\"\u0004\bO\u0010LR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\bP\u0010\u0018\"\u0004\bQ\u00105¨\u0006R"}, d2 = {"LNj/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "bank", "ifsc", HicDZW.KEY_ACC_REF_ID, "maskedAccountNumber", CJRConstants.PASS_ACCT_TYPE, "Ljava/util/ArrayList;", "LMj/JQAVH;", "Lkotlin/collections/ArrayList;", CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED, "name", "mpinSet", "txnAllowed", "bankAccountFeatureList", "", "isAsbaEnabled", "addressType", "isAOTPSupportedOnBank", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/ArrayList;", "component7", "component8", "component9", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)LNj/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBank", "setBank", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "getAccRefId", "setAccRefId", "getMaskedAccountNumber", "setMaskedAccountNumber", "getAccountType", "setAccountType", "Ljava/util/ArrayList;", "getCredsAllowed", "setCredsAllowed", "(Ljava/util/ArrayList;)V", "getName", "setName", "getMpinSet", "setMpinSet", "getTxnAllowed", "setTxnAllowed", "getBankAccountFeatureList", "setBankAccountFeatureList", "Ljava/lang/Boolean;", "setAsbaEnabled", "(Ljava/lang/Boolean;)V", "getAddressType", "setAddressType", "setAOTPSupportedOnBank", "getLogoUrl", "setLogoUrl", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiBankAccount extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("addressType")
    private String addressType;

    @SerializedName("bank")
    private String bank;

    @SerializedName("bankAccountFeatureList")
    private ArrayList<String> bankAccountFeatureList;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private ArrayList<UpiCredsAllowed> credsAllowed;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isAOTPSupportedOnBank")
    private Boolean isAOTPSupportedOnBank;

    @SerializedName("isAsbaEnabled")
    private Boolean isAsbaEnabled;

    @SerializedName("logo-url")
    private String logoUrl;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName("name")
    private String name;

    @SerializedName("txnAllowed")
    private String txnAllowed;

    public UpiBankAccount() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    public final ArrayList<String> component10() {
        return this.bankAccountFeatureList;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsAsbaEnabled() {
        return this.isAsbaEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsAOTPSupportedOnBank() {
        return this.isAOTPSupportedOnBank;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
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

    public final ArrayList<UpiCredsAllowed> component6() {
        return this.credsAllowed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMpinSet() {
        return this.mpinSet;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    public final UpiBankAccount copy(String bank, String ifsc, String accRefId, String maskedAccountNumber, String accountType, ArrayList<UpiCredsAllowed> credsAllowed, String name, String mpinSet, String txnAllowed, ArrayList<String> bankAccountFeatureList, Boolean isAsbaEnabled, String addressType, Boolean isAOTPSupportedOnBank, String logoUrl) {
        Intrinsics.checkNotNullParameter(credsAllowed, "credsAllowed");
        Intrinsics.checkNotNullParameter(bankAccountFeatureList, "bankAccountFeatureList");
        return new UpiBankAccount(bank, ifsc, accRefId, maskedAccountNumber, accountType, credsAllowed, name, mpinSet, txnAllowed, bankAccountFeatureList, isAsbaEnabled, addressType, isAOTPSupportedOnBank, logoUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiBankAccount)) {
            return false;
        }
        UpiBankAccount upiBankAccount = (UpiBankAccount) other;
        return Intrinsics.areEqual(this.bank, upiBankAccount.bank) && Intrinsics.areEqual(this.ifsc, upiBankAccount.ifsc) && Intrinsics.areEqual(this.accRefId, upiBankAccount.accRefId) && Intrinsics.areEqual(this.maskedAccountNumber, upiBankAccount.maskedAccountNumber) && Intrinsics.areEqual(this.accountType, upiBankAccount.accountType) && Intrinsics.areEqual(this.credsAllowed, upiBankAccount.credsAllowed) && Intrinsics.areEqual(this.name, upiBankAccount.name) && Intrinsics.areEqual(this.mpinSet, upiBankAccount.mpinSet) && Intrinsics.areEqual(this.txnAllowed, upiBankAccount.txnAllowed) && Intrinsics.areEqual(this.bankAccountFeatureList, upiBankAccount.bankAccountFeatureList) && Intrinsics.areEqual(this.isAsbaEnabled, upiBankAccount.isAsbaEnabled) && Intrinsics.areEqual(this.addressType, upiBankAccount.addressType) && Intrinsics.areEqual(this.isAOTPSupportedOnBank, upiBankAccount.isAOTPSupportedOnBank) && Intrinsics.areEqual(this.logoUrl, upiBankAccount.logoUrl);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getBank() {
        return this.bank;
    }

    public final ArrayList<String> getBankAccountFeatureList() {
        return this.bankAccountFeatureList;
    }

    public final ArrayList<UpiCredsAllowed> getCredsAllowed() {
        return this.credsAllowed;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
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

    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    public int hashCode() {
        String str = this.bank;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifsc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accRefId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.maskedAccountNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accountType;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.credsAllowed.hashCode()) * 31;
        String str6 = this.name;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mpinSet;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.txnAllowed;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.bankAccountFeatureList.hashCode()) * 31;
        Boolean bool = this.isAsbaEnabled;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str9 = this.addressType;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool2 = this.isAOTPSupportedOnBank;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str10 = this.logoUrl;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public final Boolean isAOTPSupportedOnBank() {
        return this.isAOTPSupportedOnBank;
    }

    public final Boolean isAsbaEnabled() {
        return this.isAsbaEnabled;
    }

    public final void setAOTPSupportedOnBank(Boolean bool) {
        this.isAOTPSupportedOnBank = bool;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setAddressType(String str) {
        this.addressType = str;
    }

    public final void setAsbaEnabled(Boolean bool) {
        this.isAsbaEnabled = bool;
    }

    public final void setBank(String str) {
        this.bank = str;
    }

    public final void setBankAccountFeatureList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.bankAccountFeatureList = arrayList;
    }

    public final void setCredsAllowed(ArrayList<UpiCredsAllowed> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.credsAllowed = arrayList;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTxnAllowed(String str) {
        this.txnAllowed = str;
    }

    public String toString() {
        return "UpiBankAccount(bank=" + this.bank + ", ifsc=" + this.ifsc + ", accRefId=" + this.accRefId + ", maskedAccountNumber=" + this.maskedAccountNumber + ", accountType=" + this.accountType + ", credsAllowed=" + this.credsAllowed + ", name=" + this.name + ", mpinSet=" + this.mpinSet + ", txnAllowed=" + this.txnAllowed + ", bankAccountFeatureList=" + this.bankAccountFeatureList + ", isAsbaEnabled=" + this.isAsbaEnabled + ", addressType=" + this.addressType + ", isAOTPSupportedOnBank=" + this.isAOTPSupportedOnBank + ", logoUrl=" + this.logoUrl + ")";
    }

    public /* synthetic */ UpiBankAccount(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8, ArrayList arrayList2, Boolean bool, String str9, Boolean bool2, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? new ArrayList() : arrayList, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new ArrayList() : arrayList2, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str9, (i10 & 4096) != 0 ? null : bool2, (i10 & 8192) != 0 ? null : str10);
    }

    public UpiBankAccount(String str, String str2, String str3, String str4, String str5, ArrayList<UpiCredsAllowed> arrayList, String str6, String str7, String str8, ArrayList<String> bankAccountFeatureList, Boolean bool, String str9, Boolean bool2, String str10) {
        Intrinsics.checkNotNullParameter(arrayList, vCeOCsg.mmkqx);
        Intrinsics.checkNotNullParameter(bankAccountFeatureList, "bankAccountFeatureList");
        this.bank = str;
        this.ifsc = str2;
        this.accRefId = str3;
        this.maskedAccountNumber = str4;
        this.accountType = str5;
        this.credsAllowed = arrayList;
        this.name = str6;
        this.mpinSet = str7;
        this.txnAllowed = str8;
        this.bankAccountFeatureList = bankAccountFeatureList;
        this.isAsbaEnabled = bool;
        this.addressType = str9;
        this.isAOTPSupportedOnBank = bool2;
        this.logoUrl = str10;
    }
}
