package com.travel.train.model.trainticket;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\bA\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J½\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006K"}, d2 = {"Lcom/travel/train/model/trainticket/PulseData;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "dynamicPricing", "", "oldPremiumCharges", "newPremiumCharges", "source", "destination", "departureDate", "className", "trainNumber", SFMiYa.EXTRA_TRAIN_QUOTA, "irctcUserId", "msgShownType", "userType", "availabilityStatus", "amount", "pnrPrediction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDynamicPricing", "()Ljava/lang/String;", "setDynamicPricing", "(Ljava/lang/String;)V", "getOldPremiumCharges", "setOldPremiumCharges", "getNewPremiumCharges", "setNewPremiumCharges", "getSource", "setSource", "getDestination", "setDestination", "getDepartureDate", "setDepartureDate", "getClassName", "setClassName", "getTrainNumber", "setTrainNumber", "getQuota", "setQuota", "getIrctcUserId", "setIrctcUserId", "getMsgShownType", "setMsgShownType", "getUserType", "setUserType", "getAvailabilityStatus", "setAvailabilityStatus", "getAmount", "setAmount", "getPnrPrediction", "setPnrPrediction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PulseData extends IJRPaytmDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName("availability_status")
    private String availabilityStatus;

    @SerializedName(Item.KEY_CLASS)
    private String className;

    @SerializedName(SFMiYa.EXTRA_INTENT_DEPARTURE_DATE)
    private String departureDate;

    @SerializedName("destination")
    private String destination;

    @SerializedName("dynamic_pricing")
    private String dynamicPricing;

    @SerializedName(SFMiYa.IRCTC_USER_ID)
    private String irctcUserId;

    @SerializedName("msg_shown_type")
    private String msgShownType;

    @SerializedName("new_premium_charges")
    private String newPremiumCharges;

    @SerializedName("old_premium_charges")
    private String oldPremiumCharges;

    @SerializedName("pnr_prediction")
    private String pnrPrediction;

    @SerializedName(SFMiYa.EXTRA_TRAIN_QUOTA)
    private String quota;

    @SerializedName("source")
    private String source;

    @SerializedName(SFMiYa.EXTRA_INTENT_TRAIN_NUMBER)
    private String trainNumber;

    @SerializedName("user_type")
    private String userType;

    public PulseData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDynamicPricing() {
        return this.dynamicPricing;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIrctcUserId() {
        return this.irctcUserId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMsgShownType() {
        return this.msgShownType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAvailabilityStatus() {
        return this.availabilityStatus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPnrPrediction() {
        return this.pnrPrediction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOldPremiumCharges() {
        return this.oldPremiumCharges;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNewPremiumCharges() {
        return this.newPremiumCharges;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDepartureDate() {
        return this.departureDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTrainNumber() {
        return this.trainNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getQuota() {
        return this.quota;
    }

    public final PulseData copy(String dynamicPricing, String oldPremiumCharges, String newPremiumCharges, String source, String destination, String departureDate, String className, String trainNumber, String quota, String irctcUserId, String msgShownType, String userType, String availabilityStatus, String amount, String pnrPrediction) {
        return new PulseData(dynamicPricing, oldPremiumCharges, newPremiumCharges, source, destination, departureDate, className, trainNumber, quota, irctcUserId, msgShownType, userType, availabilityStatus, amount, pnrPrediction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PulseData)) {
            return false;
        }
        PulseData pulseData = (PulseData) other;
        return Intrinsics.areEqual(this.dynamicPricing, pulseData.dynamicPricing) && Intrinsics.areEqual(this.oldPremiumCharges, pulseData.oldPremiumCharges) && Intrinsics.areEqual(this.newPremiumCharges, pulseData.newPremiumCharges) && Intrinsics.areEqual(this.source, pulseData.source) && Intrinsics.areEqual(this.destination, pulseData.destination) && Intrinsics.areEqual(this.departureDate, pulseData.departureDate) && Intrinsics.areEqual(this.className, pulseData.className) && Intrinsics.areEqual(this.trainNumber, pulseData.trainNumber) && Intrinsics.areEqual(this.quota, pulseData.quota) && Intrinsics.areEqual(this.irctcUserId, pulseData.irctcUserId) && Intrinsics.areEqual(this.msgShownType, pulseData.msgShownType) && Intrinsics.areEqual(this.userType, pulseData.userType) && Intrinsics.areEqual(this.availabilityStatus, pulseData.availabilityStatus) && Intrinsics.areEqual(this.amount, pulseData.amount) && Intrinsics.areEqual(this.pnrPrediction, pulseData.pnrPrediction);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAvailabilityStatus() {
        return this.availabilityStatus;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getDepartureDate() {
        return this.departureDate;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final String getDynamicPricing() {
        return this.dynamicPricing;
    }

    public final String getIrctcUserId() {
        return this.irctcUserId;
    }

    public final String getMsgShownType() {
        return this.msgShownType;
    }

    public final String getNewPremiumCharges() {
        return this.newPremiumCharges;
    }

    public final String getOldPremiumCharges() {
        return this.oldPremiumCharges;
    }

    public final String getPnrPrediction() {
        return this.pnrPrediction;
    }

    public final String getQuota() {
        return this.quota;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTrainNumber() {
        return this.trainNumber;
    }

    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        String str = this.dynamicPricing;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.oldPremiumCharges;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.newPremiumCharges;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.source;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.destination;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.departureDate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.className;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.trainNumber;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.quota;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.irctcUserId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.msgShownType;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.userType;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.availabilityStatus;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.amount;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pnrPrediction;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    public final void setAmount(String str) {
        this.amount = str;
    }

    public final void setAvailabilityStatus(String str) {
        this.availabilityStatus = str;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setDepartureDate(String str) {
        this.departureDate = str;
    }

    public final void setDestination(String str) {
        this.destination = str;
    }

    public final void setDynamicPricing(String str) {
        this.dynamicPricing = str;
    }

    public final void setIrctcUserId(String str) {
        this.irctcUserId = str;
    }

    public final void setMsgShownType(String str) {
        this.msgShownType = str;
    }

    public final void setNewPremiumCharges(String str) {
        this.newPremiumCharges = str;
    }

    public final void setOldPremiumCharges(String str) {
        this.oldPremiumCharges = str;
    }

    public final void setPnrPrediction(String str) {
        this.pnrPrediction = str;
    }

    public final void setQuota(String str) {
        this.quota = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTrainNumber(String str) {
        this.trainNumber = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public String toString() {
        return "PulseData(dynamicPricing=" + this.dynamicPricing + ", oldPremiumCharges=" + this.oldPremiumCharges + ", newPremiumCharges=" + this.newPremiumCharges + ", source=" + this.source + ", destination=" + this.destination + ", departureDate=" + this.departureDate + ", className=" + this.className + ", trainNumber=" + this.trainNumber + ", quota=" + this.quota + ", irctcUserId=" + this.irctcUserId + ", msgShownType=" + this.msgShownType + ", userType=" + this.userType + ", availabilityStatus=" + this.availabilityStatus + ", amount=" + this.amount + ", pnrPrediction=" + this.pnrPrediction + ")";
    }

    public /* synthetic */ PulseData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15);
    }

    public PulseData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.dynamicPricing = str;
        this.oldPremiumCharges = str2;
        this.newPremiumCharges = str3;
        this.source = str4;
        this.destination = str5;
        this.departureDate = str6;
        this.className = str7;
        this.trainNumber = str8;
        this.quota = str9;
        this.irctcUserId = str10;
        this.msgShownType = str11;
        this.userType = str12;
        this.availabilityStatus = str13;
        this.amount = str14;
        this.pnrPrediction = str15;
    }
}
