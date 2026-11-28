package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BÉ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010A\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020\u0014J\n\u0010C\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010D\u001a\u0004\u0018\u00010\u0006J\b\u0010E\u001a\u0004\u0018\u00010\u0006J\u0006\u0010F\u001a\u00020\u0006J\u000e\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020\u0006J\u001a\u0010I\u001a\u0016\u0012\u0004\u0012\u00020K\u0018\u00010Jj\n\u0012\u0004\u0012\u00020K\u0018\u0001`LJ\u000b\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010X\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0019\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013HÆ\u0003J\u0017\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003JÐ\u0001\u0010[\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010\\J\u0013\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`HÖ\u0003J\t\u0010a\u001a\u00020bHÖ\u0001J\t\u0010c\u001a\u00020\u0006HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR \u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR \u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR \u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\u001fR.\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R\u0010\u0010=\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010>\u001a\u0004\u0018\u00010\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006d"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/BankAccountsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "bankMetaData", "Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;", "bank", "", CJRConstants.PASS_ACCT_TYPE, "name", "branchAddress", "ifsc", "txnAllowed", "maskedAccountNumber", "displayAccountNumber", "bankLogoUrl", "priority", "", "offlineAccRefId", "pspWiseBankMap", "", "Lnet/one97/paytm/scanner/models/singleapi/PSPWiseLinkedDetail;", "pspWiseBankFallbackMap", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getBankMetaData", "()Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;", "setBankMetaData", "(Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;)V", "getBank", "()Ljava/lang/String;", "setBank", "(Ljava/lang/String;)V", "getAccountType", "setAccountType", "getName", "setName", "getBranchAddress", "setBranchAddress", "getIfsc", "setIfsc", "getTxnAllowed", "setTxnAllowed", "getMaskedAccountNumber", "setMaskedAccountNumber", "getDisplayAccountNumber", "setDisplayAccountNumber", "getBankLogoUrl", "setBankLogoUrl", "getPriority", "()Ljava/lang/Double;", "setPriority", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getOfflineAccRefId", "setOfflineAccRefId", "getPspWiseBankMap", "()Ljava/util/Map;", "setPspWiseBankMap", "(Ljava/util/Map;)V", "getPspWiseBankFallbackMap", "setPspWiseBankFallbackMap", "_pspBankDetails", "pspBankDetails", "getPspBankDetails", "()Lnet/one97/paytm/scanner/models/singleapi/PSPWiseLinkedDetail;", "updateBankDetails", "", "parsePspWiseLinkedDetails", "getVpa", "getPspName", "getMpinSet", "setMpinSet", "mPin", "getCredsAllowed", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/CredsAllowedV2;", "Lkotlin/collections/ArrayList;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Lnet/one97/paytm/scanner/models/singleapi/BankMetaDataV2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Lnet/one97/paytm/scanner/models/singleapi/BankAccountsV2;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BankAccountsV2 extends CJRScanPayDataModel implements IJRDataModel {
    private PSPWiseLinkedDetail _pspBankDetails;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("bank")
    private String bank;

    @SerializedName("logo-url")
    private String bankLogoUrl;

    @SerializedName("bankMetaData")
    private BankMetaDataV2 bankMetaData;

    @SerializedName("branchAddress")
    private String branchAddress;

    @SerializedName("displayAccountNumber")
    private String displayAccountNumber;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("name")
    private String name;

    @SerializedName("offlineAccRefId")
    private String offlineAccRefId;

    @SerializedName("priority")
    private Double priority;
    private Map<String, PSPWiseLinkedDetail> pspWiseBankFallbackMap;

    @SerializedName("pspWiseLinkedDetails")
    private Map<String, PSPWiseLinkedDetail> pspWiseBankMap;

    @SerializedName("txnAllowed")
    private String txnAllowed;

    public BankAccountsV2() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    private final PSPWiseLinkedDetail getPspBankDetails() {
        PSPWiseLinkedDetail pSPWiseLinkedDetail = this._pspBankDetails;
        if (pSPWiseLinkedDetail != null) {
            return pSPWiseLinkedDetail;
        }
        PSPWiseLinkedDetail pspWiseLinkedDetails = parsePspWiseLinkedDetails();
        this._pspBankDetails = pspWiseLinkedDetails;
        return pspWiseLinkedDetails;
    }

    private final PSPWiseLinkedDetail parsePspWiseLinkedDetails() {
        Map<String, PSPWiseLinkedDetail> map;
        String str = this.offlineAccRefId;
        if (str == null || (map = this.pspWiseBankMap) == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BankMetaDataV2 getBankMetaData() {
        return this.bankMetaData;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOfflineAccRefId() {
        return this.offlineAccRefId;
    }

    public final Map<String, PSPWiseLinkedDetail> component13() {
        return this.pspWiseBankMap;
    }

    public final Map<String, PSPWiseLinkedDetail> component14() {
        return this.pspWiseBankFallbackMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBank() {
        return this.bank;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBranchAddress() {
        return this.branchAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayAccountNumber() {
        return this.displayAccountNumber;
    }

    public final BankAccountsV2 copy(BankMetaDataV2 bankMetaData, String bank, String accountType, String name, String branchAddress, String ifsc, String txnAllowed, String maskedAccountNumber, String displayAccountNumber, String bankLogoUrl, Double priority, String offlineAccRefId, Map<String, PSPWiseLinkedDetail> pspWiseBankMap, Map<String, PSPWiseLinkedDetail> pspWiseBankFallbackMap) {
        return new BankAccountsV2(bankMetaData, bank, accountType, name, branchAddress, ifsc, txnAllowed, maskedAccountNumber, displayAccountNumber, bankLogoUrl, priority, offlineAccRefId, pspWiseBankMap, pspWiseBankFallbackMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankAccountsV2)) {
            return false;
        }
        BankAccountsV2 bankAccountsV2 = (BankAccountsV2) other;
        return Intrinsics.areEqual(this.bankMetaData, bankAccountsV2.bankMetaData) && Intrinsics.areEqual(this.bank, bankAccountsV2.bank) && Intrinsics.areEqual(this.accountType, bankAccountsV2.accountType) && Intrinsics.areEqual(this.name, bankAccountsV2.name) && Intrinsics.areEqual(this.branchAddress, bankAccountsV2.branchAddress) && Intrinsics.areEqual(this.ifsc, bankAccountsV2.ifsc) && Intrinsics.areEqual(this.txnAllowed, bankAccountsV2.txnAllowed) && Intrinsics.areEqual(this.maskedAccountNumber, bankAccountsV2.maskedAccountNumber) && Intrinsics.areEqual(this.displayAccountNumber, bankAccountsV2.displayAccountNumber) && Intrinsics.areEqual(this.bankLogoUrl, bankAccountsV2.bankLogoUrl) && Intrinsics.areEqual((Object) this.priority, (Object) bankAccountsV2.priority) && Intrinsics.areEqual(this.offlineAccRefId, bankAccountsV2.offlineAccRefId) && Intrinsics.areEqual(this.pspWiseBankMap, bankAccountsV2.pspWiseBankMap) && Intrinsics.areEqual(this.pspWiseBankFallbackMap, bankAccountsV2.pspWiseBankFallbackMap);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBank() {
        return this.bank;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final BankMetaDataV2 getBankMetaData() {
        return this.bankMetaData;
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final ArrayList<CredsAllowedV2> getCredsAllowed() {
        PSPWiseLinkedDetail pspBankDetails = getPspBankDetails();
        if (pspBankDetails != null) {
            return pspBankDetails.getCredsAllowed();
        }
        return null;
    }

    public final String getDisplayAccountNumber() {
        return this.displayAccountNumber;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMpinSet() {
        String mpinSet;
        String mpinSet2;
        Map<String, PSPWiseLinkedDetail> map = this.pspWiseBankFallbackMap;
        if (map != null) {
            PSPWiseLinkedDetail pSPWiseLinkedDetail = map.get(this.offlineAccRefId);
            return (pSPWiseLinkedDetail == null || (mpinSet2 = pSPWiseLinkedDetail.getMpinSet()) == null) ? "N" : mpinSet2;
        }
        PSPWiseLinkedDetail pspBankDetails = getPspBankDetails();
        return (pspBankDetails == null || (mpinSet = pspBankDetails.getMpinSet()) == null) ? "N" : mpinSet;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOfflineAccRefId() {
        return this.offlineAccRefId;
    }

    public final Double getPriority() {
        return this.priority;
    }

    public final String getPspName() {
        PSPWiseLinkedDetail pspBankDetails = getPspBankDetails();
        if (pspBankDetails != null) {
            return pspBankDetails.getPspName();
        }
        return null;
    }

    public final Map<String, PSPWiseLinkedDetail> getPspWiseBankFallbackMap() {
        return this.pspWiseBankFallbackMap;
    }

    public final Map<String, PSPWiseLinkedDetail> getPspWiseBankMap() {
        return this.pspWiseBankMap;
    }

    public final String getTxnAllowed() {
        return this.txnAllowed;
    }

    public final String getVpa() {
        PSPWiseLinkedDetail pspBankDetails = getPspBankDetails();
        if (pspBankDetails != null) {
            return pspBankDetails.getVpa();
        }
        return null;
    }

    public int hashCode() {
        BankMetaDataV2 bankMetaDataV2 = this.bankMetaData;
        int iHashCode = (bankMetaDataV2 == null ? 0 : bankMetaDataV2.hashCode()) * 31;
        String str = this.bank;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accountType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.branchAddress;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ifsc;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnAllowed;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.maskedAccountNumber;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.displayAccountNumber;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bankLogoUrl;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Double d10 = this.priority;
        int iHashCode11 = (iHashCode10 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str10 = this.offlineAccRefId;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Map<String, PSPWiseLinkedDetail> map = this.pspWiseBankMap;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, PSPWiseLinkedDetail> map2 = this.pspWiseBankFallbackMap;
        return iHashCode13 + (map2 != null ? map2.hashCode() : 0);
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setBank(String str) {
        this.bank = str;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setBankMetaData(BankMetaDataV2 bankMetaDataV2) {
        this.bankMetaData = bankMetaDataV2;
    }

    public final void setBranchAddress(String str) {
        this.branchAddress = str;
    }

    public final void setDisplayAccountNumber(String str) {
        this.displayAccountNumber = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOfflineAccRefId(String str) {
        this.offlineAccRefId = str;
    }

    public final void setPriority(Double d10) {
        this.priority = d10;
    }

    public final void setPspWiseBankFallbackMap(Map<String, PSPWiseLinkedDetail> map) {
        this.pspWiseBankFallbackMap = map;
    }

    public final void setPspWiseBankMap(Map<String, PSPWiseLinkedDetail> map) {
        this.pspWiseBankMap = map;
    }

    public final void setTxnAllowed(String str) {
        this.txnAllowed = str;
    }

    public String toString() {
        return "BankAccountsV2(bankMetaData=" + this.bankMetaData + ", bank=" + this.bank + ", accountType=" + this.accountType + ", name=" + this.name + ", branchAddress=" + this.branchAddress + ", ifsc=" + this.ifsc + ", txnAllowed=" + this.txnAllowed + ", maskedAccountNumber=" + this.maskedAccountNumber + ", displayAccountNumber=" + this.displayAccountNumber + ", bankLogoUrl=" + this.bankLogoUrl + ", priority=" + this.priority + ", offlineAccRefId=" + this.offlineAccRefId + ", pspWiseBankMap=" + this.pspWiseBankMap + ", pspWiseBankFallbackMap=" + this.pspWiseBankFallbackMap + ")";
    }

    public final void updateBankDetails(PSPWiseLinkedDetail bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        this._pspBankDetails = bank;
    }

    public /* synthetic */ BankAccountsV2(BankMetaDataV2 bankMetaDataV2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d10, String str10, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bankMetaDataV2, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : d10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str10, (i10 & 4096) != 0 ? new HashMap() : map, (i10 & 8192) != 0 ? null : map2);
    }

    public final void setMpinSet(String mPin) {
        Intrinsics.checkNotNullParameter(mPin, jGfEYZZVjlBl.nfyanCsHDKaLIci);
        PSPWiseLinkedDetail pspBankDetails = getPspBankDetails();
        if (pspBankDetails != null) {
            pspBankDetails.setMpinSet(mPin);
        }
    }

    public BankAccountsV2(BankMetaDataV2 bankMetaDataV2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d10, String str10, Map<String, PSPWiseLinkedDetail> map, Map<String, PSPWiseLinkedDetail> map2) {
        this.bankMetaData = bankMetaDataV2;
        this.bank = str;
        this.accountType = str2;
        this.name = str3;
        this.branchAddress = str4;
        this.ifsc = str5;
        this.txnAllowed = str6;
        this.maskedAccountNumber = str7;
        this.displayAccountNumber = str8;
        this.bankLogoUrl = str9;
        this.priority = d10;
        this.offlineAccRefId = str10;
        this.pspWiseBankMap = map;
        this.pspWiseBankFallbackMap = map2;
    }
}
