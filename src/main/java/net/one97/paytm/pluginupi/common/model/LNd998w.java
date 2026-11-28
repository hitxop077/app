package net.one97.paytm.pluginupi.common.model;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w extends SFMiYa {
    public static final int $stable = 8;
    private String createMandatePayAmount;
    private boolean explicitIntent;
    private String getDeviceDetails;
    private String internationalFlowType;
    private boolean isP2M;
    private boolean isP2P;
    private boolean isVerifiedMerchant;
    private String mandateSubType;
    private String note;
    private String payeeName;
    private String payerAccount;
    private String payerBankName;
    private String refId;
    private String refUrl;

    public LNd998w() {
        this(null, null, null, null, null, null, false, false, null, null, null, false, false, null, 16383, null);
    }

    public final String component1() {
        return this.payeeName;
    }

    public final String component10() {
        return this.getDeviceDetails;
    }

    public final String component11() {
        return this.createMandatePayAmount;
    }

    public final boolean component12() {
        return this.isP2P;
    }

    public final boolean component13() {
        return this.isP2M;
    }

    public final String component14() {
        return this.internationalFlowType;
    }

    public final String component2() {
        return this.note;
    }

    public final String component3() {
        return this.refId;
    }

    public final String component4() {
        return this.mandateSubType;
    }

    public final String component5() {
        return this.payerBankName;
    }

    public final String component6() {
        return this.payerAccount;
    }

    public final boolean component7() {
        return this.isVerifiedMerchant;
    }

    public final boolean component8() {
        return this.explicitIntent;
    }

    public final String component9() {
        return this.refUrl;
    }

    public final LNd998w copy(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, String str7, String str8, String str9, boolean z12, boolean z13, String str10) {
        return new LNd998w(str, str2, str3, str4, str5, str6, z10, z11, str7, str8, str9, z12, z13, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.payeeName, lNd998w.payeeName) && Intrinsics.areEqual(this.note, lNd998w.note) && Intrinsics.areEqual(this.refId, lNd998w.refId) && Intrinsics.areEqual(this.mandateSubType, lNd998w.mandateSubType) && Intrinsics.areEqual(this.payerBankName, lNd998w.payerBankName) && Intrinsics.areEqual(this.payerAccount, lNd998w.payerAccount) && this.isVerifiedMerchant == lNd998w.isVerifiedMerchant && this.explicitIntent == lNd998w.explicitIntent && Intrinsics.areEqual(this.refUrl, lNd998w.refUrl) && Intrinsics.areEqual(this.getDeviceDetails, lNd998w.getDeviceDetails) && Intrinsics.areEqual(this.createMandatePayAmount, lNd998w.createMandatePayAmount) && this.isP2P == lNd998w.isP2P && this.isP2M == lNd998w.isP2M && Intrinsics.areEqual(this.internationalFlowType, lNd998w.internationalFlowType);
    }

    public final String getCreateMandatePayAmount() {
        return this.createMandatePayAmount;
    }

    public final boolean getExplicitIntent() {
        return this.explicitIntent;
    }

    public final String getGetDeviceDetails() {
        return this.getDeviceDetails;
    }

    public final String getInternationalFlowType() {
        return this.internationalFlowType;
    }

    public final String getMandateSubType() {
        return this.mandateSubType;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayerAccount() {
        return this.payerAccount;
    }

    public final String getPayerBankName() {
        return this.payerBankName;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getRefUrl() {
        return this.refUrl;
    }

    public int hashCode() {
        String str = this.payeeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.note;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mandateSubType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payerBankName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payerAccount;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isVerifiedMerchant)) * 31) + Boolean.hashCode(this.explicitIntent)) * 31;
        String str7 = this.refUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.getDeviceDetails;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.createMandatePayAmount;
        int iHashCode9 = (((((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isP2P)) * 31) + Boolean.hashCode(this.isP2M)) * 31;
        String str10 = this.internationalFlowType;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final boolean isP2M() {
        return this.isP2M;
    }

    public final boolean isP2P() {
        return this.isP2P;
    }

    public final boolean isVerifiedMerchant() {
        return this.isVerifiedMerchant;
    }

    public final void setCreateMandatePayAmount(String str) {
        this.createMandatePayAmount = str;
    }

    public final void setExplicitIntent(boolean z10) {
        this.explicitIntent = z10;
    }

    public final void setGetDeviceDetails(String str) {
        this.getDeviceDetails = str;
    }

    public final void setInternationalFlowType(String str) {
        this.internationalFlowType = str;
    }

    public final void setMandateSubType(String str) {
        this.mandateSubType = str;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public final void setP2M(boolean z10) {
        this.isP2M = z10;
    }

    public final void setP2P(boolean z10) {
        this.isP2P = z10;
    }

    public final void setPayeeName(String str) {
        this.payeeName = str;
    }

    public final void setPayerAccount(String str) {
        this.payerAccount = str;
    }

    public final void setPayerBankName(String str) {
        this.payerBankName = str;
    }

    public final void setRefId(String str) {
        this.refId = str;
    }

    public final void setRefUrl(String str) {
        this.refUrl = str;
    }

    public final void setVerifiedMerchant(boolean z10) {
        this.isVerifiedMerchant = z10;
    }

    public String toString() {
        return "MpinDisplayConfig(payeeName=" + this.payeeName + ", note=" + this.note + ", refId=" + this.refId + ", mandateSubType=" + this.mandateSubType + ", payerBankName=" + this.payerBankName + ", payerAccount=" + this.payerAccount + ", isVerifiedMerchant=" + this.isVerifiedMerchant + ", explicitIntent=" + this.explicitIntent + ", refUrl=" + this.refUrl + ", getDeviceDetails=" + this.getDeviceDetails + ", createMandatePayAmount=" + this.createMandatePayAmount + ", isP2P=" + this.isP2P + ", isP2M=" + this.isP2M + ", internationalFlowType=" + this.internationalFlowType + ")";
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, String str7, String str8, String str9, boolean z12, boolean z13, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str8, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str9, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z12, (i10 & 4096) == 0 ? z13 : false, (i10 & 8192) != 0 ? null : str10);
    }

    public LNd998w(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, String str7, String str8, String str9, boolean z12, boolean z13, String str10) {
        this.payeeName = str;
        this.note = str2;
        this.refId = str3;
        this.mandateSubType = str4;
        this.payerBankName = str5;
        this.payerAccount = str6;
        this.isVerifiedMerchant = z10;
        this.explicitIntent = z11;
        this.refUrl = str7;
        this.getDeviceDetails = str8;
        this.createMandatePayAmount = str9;
        this.isP2P = z12;
        this.isP2M = z13;
        this.internationalFlowType = str10;
    }
}
