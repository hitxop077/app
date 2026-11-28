package net.one97.paytm.nativesdk.common.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Head;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Body;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Head;Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Body;)V", "getHead", "()Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Head;", "getBody", "()Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Body;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "Head", "Body", "PayMode", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuperCashOfferRequest extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private final Head head;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J_\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010#\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\nHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Body;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "payModes", "", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$PayMode;", "hybrid", "", "promoContext", "Lcom/google/gson/JsonObject;", "mid", "", "userId", "source", "amount", "<init>", "(Ljava/util/List;ZLcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPayModes", "()Ljava/util/List;", "getHybrid", "()Z", "getPromoContext", "()Lcom/google/gson/JsonObject;", "getMid", "()Ljava/lang/String;", "getUserId", "getSource", "getAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Body extends BaseDataModel {
        public static final int $stable = 8;

        @SerializedName("amount")
        private final String amount;

        @SerializedName("hybrid")
        private final boolean hybrid;

        @SerializedName("mid")
        private final String mid;

        @SerializedName("paymodes")
        private final List<PayMode> payModes;

        @SerializedName("promoContext")
        private final JsonObject promoContext;

        @SerializedName("source")
        private final String source;

        @SerializedName("userId")
        private final String userId;

        public Body(List<PayMode> payModes, boolean z10, JsonObject jsonObject, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(payModes, "payModes");
            this.payModes = payModes;
            this.hybrid = z10;
            this.promoContext = jsonObject;
            this.mid = str;
            this.userId = str2;
            this.source = str3;
            this.amount = str4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Body copy$default(Body body, List list, boolean z10, JsonObject jsonObject, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = body.payModes;
            }
            if ((i10 & 2) != 0) {
                z10 = body.hybrid;
            }
            if ((i10 & 4) != 0) {
                jsonObject = body.promoContext;
            }
            if ((i10 & 8) != 0) {
                str = body.mid;
            }
            if ((i10 & 16) != 0) {
                str2 = body.userId;
            }
            if ((i10 & 32) != 0) {
                str3 = body.source;
            }
            if ((i10 & 64) != 0) {
                str4 = body.amount;
            }
            String str5 = str3;
            String str6 = str4;
            String str7 = str2;
            JsonObject jsonObject2 = jsonObject;
            return body.copy(list, z10, jsonObject2, str, str7, str5, str6);
        }

        public final List<PayMode> component1() {
            return this.payModes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHybrid() {
            return this.hybrid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getPromoContext() {
            return this.promoContext;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMid() {
            return this.mid;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        public final Body copy(List<PayMode> payModes, boolean hybrid, JsonObject promoContext, String mid, String userId, String source, String amount) {
            Intrinsics.checkNotNullParameter(payModes, "payModes");
            return new Body(payModes, hybrid, promoContext, mid, userId, source, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.payModes, body.payModes) && this.hybrid == body.hybrid && Intrinsics.areEqual(this.promoContext, body.promoContext) && Intrinsics.areEqual(this.mid, body.mid) && Intrinsics.areEqual(this.userId, body.userId) && Intrinsics.areEqual(this.source, body.source) && Intrinsics.areEqual(this.amount, body.amount);
        }

        public final String getAmount() {
            return this.amount;
        }

        public final boolean getHybrid() {
            return this.hybrid;
        }

        public final String getMid() {
            return this.mid;
        }

        public final List<PayMode> getPayModes() {
            return this.payModes;
        }

        public final JsonObject getPromoContext() {
            return this.promoContext;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iHashCode = ((this.payModes.hashCode() * 31) + Boolean.hashCode(this.hybrid)) * 31;
            JsonObject jsonObject = this.promoContext;
            int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            String str = this.mid;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.userId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.source;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.amount;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "Body(payModes=" + this.payModes + ", hybrid=" + this.hybrid + ", promoContext=" + this.promoContext + ", mid=" + this.mid + ", userId=" + this.userId + ", source=" + this.source + ", amount=" + this.amount + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0005R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0005¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$Head;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "channelId", "", "<init>", "(Ljava/lang/String;)V", "getChannelId", "()Ljava/lang/String;", "token", "getToken", "setToken", "tokenType", "getTokenType", "setTokenType", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Head extends BaseDataModel {
        public static final int $stable = 8;

        @SerializedName("channelId")
        private final String channelId;

        @SerializedName("token")
        private String token;

        @SerializedName("tokenType")
        private String tokenType;

        public Head(String channelId) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            this.channelId = channelId;
        }

        public static /* synthetic */ Head copy$default(Head head, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = head.channelId;
            }
            return head.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChannelId() {
            return this.channelId;
        }

        public final Head copy(String channelId) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            return new Head(channelId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Head) && Intrinsics.areEqual(this.channelId, ((Head) other).channelId);
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getTokenType() {
            return this.tokenType;
        }

        public int hashCode() {
            return this.channelId.hashCode();
        }

        public final void setToken(String str) {
            this.token = str;
        }

        public final void setTokenType(String str) {
            this.tokenType = str;
        }

        public String toString() {
            return "Head(channelId=" + this.channelId + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferRequest$PayMode;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "paymentMode", "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPaymentMode", "()Ljava/lang/String;", "getAmount", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PayMode extends BaseDataModel {
        public static final int $stable = 0;

        @SerializedName("amount")
        private final String amount;

        @SerializedName("paymentMode")
        private final String paymentMode;

        public PayMode(String paymentMode, String amount) {
            Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.paymentMode = paymentMode;
            this.amount = amount;
        }

        public static /* synthetic */ PayMode copy$default(PayMode payMode, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = payMode.paymentMode;
            }
            if ((i10 & 2) != 0) {
                str2 = payMode.amount;
            }
            return payMode.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPaymentMode() {
            return this.paymentMode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        public final PayMode copy(String paymentMode, String amount) {
            Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new PayMode(paymentMode, amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayMode)) {
                return false;
            }
            PayMode payMode = (PayMode) other;
            return Intrinsics.areEqual(this.paymentMode, payMode.paymentMode) && Intrinsics.areEqual(this.amount, payMode.amount);
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getPaymentMode() {
            return this.paymentMode;
        }

        public int hashCode() {
            return (this.paymentMode.hashCode() * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "PayMode(paymentMode=" + this.paymentMode + ", amount=" + this.amount + ")";
        }
    }

    public SuperCashOfferRequest(Head head, Body body) {
        Intrinsics.checkNotNullParameter(head, "head");
        Intrinsics.checkNotNullParameter(body, "body");
        this.head = head;
        this.body = body;
    }

    public static /* synthetic */ SuperCashOfferRequest copy$default(SuperCashOfferRequest superCashOfferRequest, Head head, Body body, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            head = superCashOfferRequest.head;
        }
        if ((i10 & 2) != 0) {
            body = superCashOfferRequest.body;
        }
        return superCashOfferRequest.copy(head, body);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Head getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    public final SuperCashOfferRequest copy(Head head, Body body) {
        Intrinsics.checkNotNullParameter(head, "head");
        Intrinsics.checkNotNullParameter(body, "body");
        return new SuperCashOfferRequest(head, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuperCashOfferRequest)) {
            return false;
        }
        SuperCashOfferRequest superCashOfferRequest = (SuperCashOfferRequest) other;
        return Intrinsics.areEqual(this.head, superCashOfferRequest.head) && Intrinsics.areEqual(this.body, superCashOfferRequest.body);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }

    public int hashCode() {
        return (this.head.hashCode() * 31) + this.body.hashCode();
    }

    public String toString() {
        return "SuperCashOfferRequest(head=" + this.head + ", body=" + this.body + ")";
    }
}
