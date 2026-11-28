package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00067"}, d2 = {"Lcom/travel/train/model/CJRTrainIRCTCHawkeyeLog;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "orderId", "", "irctcUserId", "pageLoaded", "timeToLoad", "errorDescription", "retryCount", "paytmPhoneNumber", "bookingNumber", "transactionText", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getIrctcUserId", "setIrctcUserId", "getPageLoaded", "setPageLoaded", "getTimeToLoad", "setTimeToLoad", "getErrorDescription", "setErrorDescription", "getRetryCount", "setRetryCount", "getPaytmPhoneNumber", "setPaytmPhoneNumber", "getBookingNumber", "setBookingNumber", "getTransactionText", "setTransactionText", "getAction", "setAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRTrainIRCTCHawkeyeLog implements IJRDataModel {

    @SerializedName("action")
    private String action;

    @SerializedName("booking_number")
    private String bookingNumber;

    @SerializedName("error_description")
    private String errorDescription;

    @SerializedName(SFMiYa.IRCTC_USER_ID)
    private String irctcUserId;

    @SerializedName("order_id")
    private String orderId;

    @SerializedName("page_loaded")
    private String pageLoaded;

    @SerializedName("paytm_phone_number")
    private String paytmPhoneNumber;

    @SerializedName("retry_count")
    private String retryCount;

    @SerializedName("time_to_load")
    private String timeToLoad;

    @SerializedName("transaction_text")
    private String transactionText;

    public CJRTrainIRCTCHawkeyeLog() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ CJRTrainIRCTCHawkeyeLog copy$default(CJRTrainIRCTCHawkeyeLog cJRTrainIRCTCHawkeyeLog, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRTrainIRCTCHawkeyeLog.orderId;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRTrainIRCTCHawkeyeLog.irctcUserId;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRTrainIRCTCHawkeyeLog.pageLoaded;
        }
        if ((i10 & 8) != 0) {
            str4 = cJRTrainIRCTCHawkeyeLog.timeToLoad;
        }
        if ((i10 & 16) != 0) {
            str5 = cJRTrainIRCTCHawkeyeLog.errorDescription;
        }
        if ((i10 & 32) != 0) {
            str6 = cJRTrainIRCTCHawkeyeLog.retryCount;
        }
        if ((i10 & 64) != 0) {
            str7 = cJRTrainIRCTCHawkeyeLog.paytmPhoneNumber;
        }
        if ((i10 & 128) != 0) {
            str8 = cJRTrainIRCTCHawkeyeLog.bookingNumber;
        }
        if ((i10 & 256) != 0) {
            str9 = cJRTrainIRCTCHawkeyeLog.transactionText;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = cJRTrainIRCTCHawkeyeLog.action;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return cJRTrainIRCTCHawkeyeLog.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIrctcUserId() {
        return this.irctcUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageLoaded() {
        return this.pageLoaded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimeToLoad() {
        return this.timeToLoad;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRetryCount() {
        return this.retryCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaytmPhoneNumber() {
        return this.paytmPhoneNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookingNumber() {
        return this.bookingNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTransactionText() {
        return this.transactionText;
    }

    public final CJRTrainIRCTCHawkeyeLog copy(String orderId, String irctcUserId, String pageLoaded, String timeToLoad, String errorDescription, String retryCount, String paytmPhoneNumber, String bookingNumber, String transactionText, String action) {
        return new CJRTrainIRCTCHawkeyeLog(orderId, irctcUserId, pageLoaded, timeToLoad, errorDescription, retryCount, paytmPhoneNumber, bookingNumber, transactionText, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRTrainIRCTCHawkeyeLog)) {
            return false;
        }
        CJRTrainIRCTCHawkeyeLog cJRTrainIRCTCHawkeyeLog = (CJRTrainIRCTCHawkeyeLog) other;
        return Intrinsics.areEqual(this.orderId, cJRTrainIRCTCHawkeyeLog.orderId) && Intrinsics.areEqual(this.irctcUserId, cJRTrainIRCTCHawkeyeLog.irctcUserId) && Intrinsics.areEqual(this.pageLoaded, cJRTrainIRCTCHawkeyeLog.pageLoaded) && Intrinsics.areEqual(this.timeToLoad, cJRTrainIRCTCHawkeyeLog.timeToLoad) && Intrinsics.areEqual(this.errorDescription, cJRTrainIRCTCHawkeyeLog.errorDescription) && Intrinsics.areEqual(this.retryCount, cJRTrainIRCTCHawkeyeLog.retryCount) && Intrinsics.areEqual(this.paytmPhoneNumber, cJRTrainIRCTCHawkeyeLog.paytmPhoneNumber) && Intrinsics.areEqual(this.bookingNumber, cJRTrainIRCTCHawkeyeLog.bookingNumber) && Intrinsics.areEqual(this.transactionText, cJRTrainIRCTCHawkeyeLog.transactionText) && Intrinsics.areEqual(this.action, cJRTrainIRCTCHawkeyeLog.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBookingNumber() {
        return this.bookingNumber;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final String getIrctcUserId() {
        return this.irctcUserId;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPageLoaded() {
        return this.pageLoaded;
    }

    public final String getPaytmPhoneNumber() {
        return this.paytmPhoneNumber;
    }

    public final String getRetryCount() {
        return this.retryCount;
    }

    public final String getTimeToLoad() {
        return this.timeToLoad;
    }

    public final String getTransactionText() {
        return this.transactionText;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.irctcUserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageLoaded;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeToLoad;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.retryCount;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.paytmPhoneNumber;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bookingNumber;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.transactionText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.action;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setBookingNumber(String str) {
        this.bookingNumber = str;
    }

    public final void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public final void setIrctcUserId(String str) {
        this.irctcUserId = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPageLoaded(String str) {
        this.pageLoaded = str;
    }

    public final void setPaytmPhoneNumber(String str) {
        this.paytmPhoneNumber = str;
    }

    public final void setRetryCount(String str) {
        this.retryCount = str;
    }

    public final void setTimeToLoad(String str) {
        this.timeToLoad = str;
    }

    public final void setTransactionText(String str) {
        this.transactionText = str;
    }

    public String toString() {
        return "CJRTrainIRCTCHawkeyeLog(orderId=" + this.orderId + ", irctcUserId=" + this.irctcUserId + ", pageLoaded=" + this.pageLoaded + ", timeToLoad=" + this.timeToLoad + ", errorDescription=" + this.errorDescription + ", retryCount=" + this.retryCount + ", paytmPhoneNumber=" + this.paytmPhoneNumber + ", bookingNumber=" + this.bookingNumber + ", transactionText=" + this.transactionText + ", action=" + this.action + ")";
    }

    public CJRTrainIRCTCHawkeyeLog(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.orderId = str;
        this.irctcUserId = str2;
        this.pageLoaded = str3;
        this.timeToLoad = str4;
        this.errorDescription = str5;
        this.retryCount = str6;
        this.paytmPhoneNumber = str7;
        this.bookingNumber = str8;
        this.transactionText = str9;
        this.action = str10;
    }

    public /* synthetic */ CJRTrainIRCTCHawkeyeLog(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10);
    }
}
