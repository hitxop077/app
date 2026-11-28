package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse$Body;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse$Body;)V", "getBody", "()Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse$Body;", "setBody", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "Body", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuperCashOfferResponse extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse$Body;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "payModeOffer", "", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$PayModeOffer;", "status", "", AddMoneyConstants.THIRD_PARTY_ERROR, "", "<init>", "(Ljava/util/List;ZLjava/lang/String;)V", "getPayModeOffer", "()Ljava/util/List;", "getStatus", "()Z", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Body extends BaseDataModel {
        public static final int $stable = 8;

        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private final String error;

        @SerializedName("supercashPayModes")
        private final List<SuperCashOffer.PayModeOffer> payModeOffer;

        @SerializedName("status")
        private final boolean status;

        public Body(List<SuperCashOffer.PayModeOffer> list, boolean z10, String str) {
            this.payModeOffer = list;
            this.status = z10;
            this.error = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Body copy$default(Body body, List list, boolean z10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = body.payModeOffer;
            }
            if ((i10 & 2) != 0) {
                z10 = body.status;
            }
            if ((i10 & 4) != 0) {
                str = body.error;
            }
            return body.copy(list, z10, str);
        }

        public final List<SuperCashOffer.PayModeOffer> component1() {
            return this.payModeOffer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Body copy(List<SuperCashOffer.PayModeOffer> payModeOffer, boolean status, String error) {
            return new Body(payModeOffer, status, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.payModeOffer, body.payModeOffer) && this.status == body.status && Intrinsics.areEqual(this.error, body.error);
        }

        public final String getError() {
            return this.error;
        }

        public final List<SuperCashOffer.PayModeOffer> getPayModeOffer() {
            return this.payModeOffer;
        }

        public final boolean getStatus() {
            return this.status;
        }

        public int hashCode() {
            List<SuperCashOffer.PayModeOffer> list = this.payModeOffer;
            int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.status)) * 31;
            String str = this.error;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Body(payModeOffer=" + this.payModeOffer + ", status=" + this.status + ", error=" + this.error + ")";
        }
    }

    public SuperCashOfferResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SuperCashOfferResponse copy$default(SuperCashOfferResponse superCashOfferResponse, Body body, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            body = superCashOfferResponse.body;
        }
        return superCashOfferResponse.copy(body);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    public final SuperCashOfferResponse copy(Body body) {
        return new SuperCashOfferResponse(body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SuperCashOfferResponse) && Intrinsics.areEqual(this.body, ((SuperCashOfferResponse) other).body);
    }

    public final Body getBody() {
        return this.body;
    }

    public int hashCode() {
        Body body = this.body;
        if (body == null) {
            return 0;
        }
        return body.hashCode();
    }

    public final void setBody(Body body) {
        this.body = body;
    }

    public String toString() {
        return "SuperCashOfferResponse(body=" + this.body + ")";
    }

    public SuperCashOfferResponse(Body body) {
        this.body = body;
    }

    public /* synthetic */ SuperCashOfferResponse(Body body, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : body);
    }
}
