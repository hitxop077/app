package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytmbank.walletnew.PURLX, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/walletnew/PURLX;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/Boolean;", "isTransferToBankDisabled", "()Ljava/lang/Boolean;", "b", "c", "isGiftVoucherDisabled", "isAutomaticAddMoneyDisabled", "setAutomaticAddMoneyDisabled", "(Ljava/lang/Boolean;)V", "d", "isTransitCardDisabled", "e", "isAmGiftVoucherDisabled", "f", "isAutomaticBottomSheetDisabled", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InternationalUserConfig extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_transfer_to_bank_disabled")
    private final Boolean isTransferToBankDisabled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_gift_voucher_disabled")
    private final Boolean isGiftVoucherDisabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_automatic_add_money_disabled")
    private Boolean isAutomaticAddMoneyDisabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_transit_card_disabled")
    private final Boolean isTransitCardDisabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_am_gift_voucher_disabled")
    private final Boolean isAmGiftVoucherDisabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("is_automatic_bottom_sheet_disabled")
    private final Boolean isAutomaticBottomSheetDisabled;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getIsAmGiftVoucherDisabled() {
        return this.isAmGiftVoucherDisabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getIsAutomaticBottomSheetDisabled() {
        return this.isAutomaticBottomSheetDisabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getIsGiftVoucherDisabled() {
        return this.isGiftVoucherDisabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternationalUserConfig)) {
            return false;
        }
        InternationalUserConfig internationalUserConfig = (InternationalUserConfig) other;
        return Intrinsics.areEqual(this.isTransferToBankDisabled, internationalUserConfig.isTransferToBankDisabled) && Intrinsics.areEqual(this.isGiftVoucherDisabled, internationalUserConfig.isGiftVoucherDisabled) && Intrinsics.areEqual(this.isAutomaticAddMoneyDisabled, internationalUserConfig.isAutomaticAddMoneyDisabled) && Intrinsics.areEqual(this.isTransitCardDisabled, internationalUserConfig.isTransitCardDisabled) && Intrinsics.areEqual(this.isAmGiftVoucherDisabled, internationalUserConfig.isAmGiftVoucherDisabled) && Intrinsics.areEqual(this.isAutomaticBottomSheetDisabled, internationalUserConfig.isAutomaticBottomSheetDisabled);
    }

    public int hashCode() {
        Boolean bool = this.isTransferToBankDisabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isGiftVoucherDisabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isAutomaticAddMoneyDisabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isTransitCardDisabled;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isAmGiftVoucherDisabled;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isAutomaticBottomSheetDisabled;
        return iHashCode5 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public String toString() {
        return "InternationalUserConfig(isTransferToBankDisabled=" + this.isTransferToBankDisabled + ", isGiftVoucherDisabled=" + this.isGiftVoucherDisabled + ", isAutomaticAddMoneyDisabled=" + this.isAutomaticAddMoneyDisabled + ", isTransitCardDisabled=" + this.isTransitCardDisabled + ", isAmGiftVoucherDisabled=" + this.isAmGiftVoucherDisabled + ", isAutomaticBottomSheetDisabled=" + this.isAutomaticBottomSheetDisabled + ")";
    }
}
