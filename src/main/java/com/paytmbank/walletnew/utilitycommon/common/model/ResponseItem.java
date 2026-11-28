package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006)"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/common/model/ResponseItem;", "", "amount", "", "phoneNumber", "", SDKConstants.KEY_MERCHANT_ID, SFMiYa.KEY_CONTACT_IMAGEURL, "name", SFMiYa.SP_SCAN_RESULT, "type", "timestamp", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPhoneNumber", "()Ljava/lang/String;", "getMerchantId", "()Ljava/lang/Object;", "getImageUrl", "getName", "getScanResult", "getType", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Lcom/paytmbank/walletnew/utilitycommon/common/model/ResponseItem;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseItem {

    @SerializedName("amount")
    private final Integer amount;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private final String imageUrl;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private final Object merchantId;

    @SerializedName("name")
    private final String name;

    @SerializedName("phoneNumber")
    private final String phoneNumber;

    @SerializedName(SFMiYa.SP_SCAN_RESULT)
    private final Object scanResult;

    @SerializedName("timestamp")
    private final String timestamp;

    @SerializedName("type")
    private final String type;

    public ResponseItem() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ ResponseItem copy$default(ResponseItem responseItem, Integer num, String str, Object obj, String str2, String str3, Object obj2, String str4, String str5, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            num = responseItem.amount;
        }
        if ((i10 & 2) != 0) {
            str = responseItem.phoneNumber;
        }
        if ((i10 & 4) != 0) {
            obj = responseItem.merchantId;
        }
        if ((i10 & 8) != 0) {
            str2 = responseItem.imageUrl;
        }
        if ((i10 & 16) != 0) {
            str3 = responseItem.name;
        }
        if ((i10 & 32) != 0) {
            obj2 = responseItem.scanResult;
        }
        if ((i10 & 64) != 0) {
            str4 = responseItem.type;
        }
        if ((i10 & 128) != 0) {
            str5 = responseItem.timestamp;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Object obj4 = obj2;
        return responseItem.copy(num, str, obj, str2, str8, obj4, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getScanResult() {
        return this.scanResult;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final ResponseItem copy(Integer amount, String phoneNumber, Object merchantId, String imageUrl, String name, Object scanResult, String type, String timestamp) {
        return new ResponseItem(amount, phoneNumber, merchantId, imageUrl, name, scanResult, type, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseItem)) {
            return false;
        }
        ResponseItem responseItem = (ResponseItem) other;
        return Intrinsics.areEqual(this.amount, responseItem.amount) && Intrinsics.areEqual(this.phoneNumber, responseItem.phoneNumber) && Intrinsics.areEqual(this.merchantId, responseItem.merchantId) && Intrinsics.areEqual(this.imageUrl, responseItem.imageUrl) && Intrinsics.areEqual(this.name, responseItem.name) && Intrinsics.areEqual(this.scanResult, responseItem.scanResult) && Intrinsics.areEqual(this.type, responseItem.type) && Intrinsics.areEqual(this.timestamp, responseItem.timestamp);
    }

    public final Integer getAmount() {
        return this.amount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Object getMerchantId() {
        return this.merchantId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final Object getScanResult() {
        return this.scanResult;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.amount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.merchantId;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj2 = this.scanResult;
        int iHashCode6 = (iHashCode5 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.timestamp;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ResponseItem(amount=" + this.amount + ", phoneNumber=" + this.phoneNumber + ", merchantId=" + this.merchantId + ", imageUrl=" + this.imageUrl + ", name=" + this.name + ", scanResult=" + this.scanResult + ", type=" + this.type + ", timestamp=" + this.timestamp + ")";
    }

    public ResponseItem(Integer num, String str, Object obj, String str2, String str3, Object obj2, String str4, String str5) {
        this.amount = num;
        this.phoneNumber = str;
        this.merchantId = obj;
        this.imageUrl = str2;
        this.name = str3;
        this.scanResult = obj2;
        this.type = str4;
        this.timestamp = str5;
    }

    public /* synthetic */ ResponseItem(Integer num, String str, Object obj, String str2, String str3, Object obj2, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : obj, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : obj2, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5);
    }
}
