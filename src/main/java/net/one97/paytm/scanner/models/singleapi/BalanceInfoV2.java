package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012&\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b\u0012 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010-\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000bHÆ\u0003J!\u0010.\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0091\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b2 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR>\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(¨\u00068"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/BalanceInfoV2;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "payerAccountNo", "", "accountBalance", "Lnet/one97/paytm/scanner/models/singleapi/AccountBalanceV2;", "extendInfo", "Lnet/one97/paytm/scanner/models/singleapi/ExtendInfoV2;", "additionalProperties", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "subWalletDetailV2", "Ljava/util/ArrayList;", "Lnet/one97/paytm/scanner/models/singleapi/SubScanPayDetailV2;", "Lkotlin/collections/ArrayList;", "minAmount", "Lnet/one97/paytm/scanner/models/singleapi/AmountV2;", "maxAmount", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/AccountBalanceV2;Lnet/one97/paytm/scanner/models/singleapi/ExtendInfoV2;Ljava/util/HashMap;Ljava/util/ArrayList;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;Lnet/one97/paytm/scanner/models/singleapi/AmountV2;)V", "getPayerAccountNo", "()Ljava/lang/String;", "setPayerAccountNo", "(Ljava/lang/String;)V", "getAccountBalance", "()Lnet/one97/paytm/scanner/models/singleapi/AccountBalanceV2;", "setAccountBalance", "(Lnet/one97/paytm/scanner/models/singleapi/AccountBalanceV2;)V", "getExtendInfo", "()Lnet/one97/paytm/scanner/models/singleapi/ExtendInfoV2;", "getAdditionalProperties", "()Ljava/util/HashMap;", "setAdditionalProperties", "(Ljava/util/HashMap;)V", "getSubWalletDetailV2", "()Ljava/util/ArrayList;", "setSubWalletDetailV2", "(Ljava/util/ArrayList;)V", "getMinAmount", "()Lnet/one97/paytm/scanner/models/singleapi/AmountV2;", "getMaxAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BalanceInfoV2 implements IJRDataModel {

    @SerializedName("accountBalance")
    private AccountBalanceV2 accountBalance;

    @SerializedName("additionalProperties")
    private HashMap<String, Object> additionalProperties;

    @SerializedName("extendInfo")
    private final ExtendInfoV2 extendInfo;

    @SerializedName("maxAmount")
    private final AmountV2 maxAmount;

    @SerializedName("minAmount")
    private final AmountV2 minAmount;

    @SerializedName("payerAccountNo")
    private String payerAccountNo;

    @SerializedName("subWalletDetails")
    private ArrayList<SubScanPayDetailV2> subWalletDetailV2;

    public BalanceInfoV2(String str, AccountBalanceV2 accountBalanceV2, ExtendInfoV2 extendInfoV2, HashMap<String, Object> map, ArrayList<SubScanPayDetailV2> arrayList, AmountV2 amountV2, AmountV2 amountV3) {
        this.payerAccountNo = str;
        this.accountBalance = accountBalanceV2;
        this.extendInfo = extendInfoV2;
        this.additionalProperties = map;
        this.subWalletDetailV2 = arrayList;
        this.minAmount = amountV2;
        this.maxAmount = amountV3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BalanceInfoV2 copy$default(BalanceInfoV2 balanceInfoV2, String str, AccountBalanceV2 accountBalanceV2, ExtendInfoV2 extendInfoV2, HashMap map, ArrayList arrayList, AmountV2 amountV2, AmountV2 amountV3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = balanceInfoV2.payerAccountNo;
        }
        if ((i10 & 2) != 0) {
            accountBalanceV2 = balanceInfoV2.accountBalance;
        }
        if ((i10 & 4) != 0) {
            extendInfoV2 = balanceInfoV2.extendInfo;
        }
        if ((i10 & 8) != 0) {
            map = balanceInfoV2.additionalProperties;
        }
        if ((i10 & 16) != 0) {
            arrayList = balanceInfoV2.subWalletDetailV2;
        }
        if ((i10 & 32) != 0) {
            amountV2 = balanceInfoV2.minAmount;
        }
        if ((i10 & 64) != 0) {
            amountV3 = balanceInfoV2.maxAmount;
        }
        AmountV2 amountV4 = amountV2;
        AmountV2 amountV5 = amountV3;
        ArrayList arrayList2 = arrayList;
        ExtendInfoV2 extendInfoV3 = extendInfoV2;
        return balanceInfoV2.copy(str, accountBalanceV2, extendInfoV3, map, arrayList2, amountV4, amountV5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayerAccountNo() {
        return this.payerAccountNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccountBalanceV2 getAccountBalance() {
        return this.accountBalance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExtendInfoV2 getExtendInfo() {
        return this.extendInfo;
    }

    public final HashMap<String, Object> component4() {
        return this.additionalProperties;
    }

    public final ArrayList<SubScanPayDetailV2> component5() {
        return this.subWalletDetailV2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AmountV2 getMinAmount() {
        return this.minAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AmountV2 getMaxAmount() {
        return this.maxAmount;
    }

    public final BalanceInfoV2 copy(String payerAccountNo, AccountBalanceV2 accountBalance, ExtendInfoV2 extendInfo, HashMap<String, Object> additionalProperties, ArrayList<SubScanPayDetailV2> subWalletDetailV2, AmountV2 minAmount, AmountV2 maxAmount) {
        return new BalanceInfoV2(payerAccountNo, accountBalance, extendInfo, additionalProperties, subWalletDetailV2, minAmount, maxAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceInfoV2)) {
            return false;
        }
        BalanceInfoV2 balanceInfoV2 = (BalanceInfoV2) other;
        return Intrinsics.areEqual(this.payerAccountNo, balanceInfoV2.payerAccountNo) && Intrinsics.areEqual(this.accountBalance, balanceInfoV2.accountBalance) && Intrinsics.areEqual(this.extendInfo, balanceInfoV2.extendInfo) && Intrinsics.areEqual(this.additionalProperties, balanceInfoV2.additionalProperties) && Intrinsics.areEqual(this.subWalletDetailV2, balanceInfoV2.subWalletDetailV2) && Intrinsics.areEqual(this.minAmount, balanceInfoV2.minAmount) && Intrinsics.areEqual(this.maxAmount, balanceInfoV2.maxAmount);
    }

    public final AccountBalanceV2 getAccountBalance() {
        return this.accountBalance;
    }

    public final HashMap<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public final ExtendInfoV2 getExtendInfo() {
        return this.extendInfo;
    }

    public final AmountV2 getMaxAmount() {
        return this.maxAmount;
    }

    public final AmountV2 getMinAmount() {
        return this.minAmount;
    }

    public final String getPayerAccountNo() {
        return this.payerAccountNo;
    }

    public final ArrayList<SubScanPayDetailV2> getSubWalletDetailV2() {
        return this.subWalletDetailV2;
    }

    public int hashCode() {
        String str = this.payerAccountNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AccountBalanceV2 accountBalanceV2 = this.accountBalance;
        int iHashCode2 = (iHashCode + (accountBalanceV2 == null ? 0 : accountBalanceV2.hashCode())) * 31;
        ExtendInfoV2 extendInfoV2 = this.extendInfo;
        int iHashCode3 = (iHashCode2 + (extendInfoV2 == null ? 0 : extendInfoV2.hashCode())) * 31;
        HashMap<String, Object> map = this.additionalProperties;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        ArrayList<SubScanPayDetailV2> arrayList = this.subWalletDetailV2;
        int iHashCode5 = (iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        AmountV2 amountV2 = this.minAmount;
        int iHashCode6 = (iHashCode5 + (amountV2 == null ? 0 : amountV2.hashCode())) * 31;
        AmountV2 amountV3 = this.maxAmount;
        return iHashCode6 + (amountV3 != null ? amountV3.hashCode() : 0);
    }

    public final void setAccountBalance(AccountBalanceV2 accountBalanceV2) {
        this.accountBalance = accountBalanceV2;
    }

    public final void setAdditionalProperties(HashMap<String, Object> map) {
        this.additionalProperties = map;
    }

    public final void setPayerAccountNo(String str) {
        this.payerAccountNo = str;
    }

    public final void setSubWalletDetailV2(ArrayList<SubScanPayDetailV2> arrayList) {
        this.subWalletDetailV2 = arrayList;
    }

    public String toString() {
        return "BalanceInfoV2(payerAccountNo=" + this.payerAccountNo + ", accountBalance=" + this.accountBalance + ", extendInfo=" + this.extendInfo + ", additionalProperties=" + this.additionalProperties + ", subWalletDetailV2=" + this.subWalletDetailV2 + ", minAmount=" + this.minAmount + ", maxAmount=" + this.maxAmount + ")";
    }

    public /* synthetic */ BalanceInfoV2(String str, AccountBalanceV2 accountBalanceV2, ExtendInfoV2 extendInfoV2, HashMap map, ArrayList arrayList, AmountV2 amountV2, AmountV2 amountV3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : accountBalanceV2, (i10 & 4) != 0 ? null : extendInfoV2, map, (i10 & 16) != 0 ? null : arrayList, (i10 & 32) != 0 ? null : amountV2, (i10 & 64) != 0 ? null : amountV3);
    }
}
