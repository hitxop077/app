package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\n\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J!\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0015HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/SingleAPIResponseV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lnet/one97/paytm/scanner/models/singleapi/SingleAPIInterface;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/scanner/models/singleapi/HeadV2;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/scanner/models/singleapi/SingleAPIBodyV2;", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/HeadV2;Lnet/one97/paytm/scanner/models/singleapi/SingleAPIBodyV2;)V", "getHead", "()Lnet/one97/paytm/scanner/models/singleapi/HeadV2;", "setHead", "(Lnet/one97/paytm/scanner/models/singleapi/HeadV2;)V", "getBody", "()Lnet/one97/paytm/scanner/models/singleapi/SingleAPIBodyV2;", "setBody", "(Lnet/one97/paytm/scanner/models/singleapi/SingleAPIBodyV2;)V", "parseResponse", "Lcom/paytm/network/model/IJRPaytmDataModel;", "s", "", "gson", "Lcom/google/gson/Gson;", "getQRInfo", "Lnet/one97/paytm/scanner/models/singleapi/CJRQRInfoResponse;", "isInvalidResponse", "", "getNativeJsonRequestSupported", "()Ljava/lang/Boolean;", "getResultFailed", "getResultFailedMsg", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SingleAPIResponseV2 extends CJRScanPayDataModel implements IJRDataModel, SingleAPIInterface {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private SingleAPIBodyV2 body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private HeadV2 head;

    public SingleAPIResponseV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SingleAPIResponseV2 copy$default(SingleAPIResponseV2 singleAPIResponseV2, HeadV2 headV2, SingleAPIBodyV2 singleAPIBodyV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            headV2 = singleAPIResponseV2.head;
        }
        if ((i10 & 2) != 0) {
            singleAPIBodyV2 = singleAPIResponseV2.body;
        }
        return singleAPIResponseV2.copy(headV2, singleAPIBodyV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeadV2 getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SingleAPIBodyV2 getBody() {
        return this.body;
    }

    public final SingleAPIResponseV2 copy(HeadV2 head, SingleAPIBodyV2 body) {
        return new SingleAPIResponseV2(head, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleAPIResponseV2)) {
            return false;
        }
        SingleAPIResponseV2 singleAPIResponseV2 = (SingleAPIResponseV2) other;
        return Intrinsics.areEqual(this.head, singleAPIResponseV2.head) && Intrinsics.areEqual(this.body, singleAPIResponseV2.body);
    }

    public final SingleAPIBodyV2 getBody() {
        return this.body;
    }

    public final HeadV2 getHead() {
        return this.head;
    }

    @Override // net.one97.paytm.scanner.models.singleapi.SingleAPIInterface
    public Boolean getNativeJsonRequestSupported() {
        BodyV2 paymentOptions;
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        Boolean boolValueOf = (singleAPIBodyV2 == null || (paymentOptions = singleAPIBodyV2.getPaymentOptions()) == null) ? null : Boolean.valueOf(paymentOptions.getNativeJsonRequestSupported());
        return boolValueOf == null ? Boolean.FALSE : boolValueOf;
    }

    @Override // net.one97.paytm.scanner.models.singleapi.SingleAPIInterface
    public CJRQRInfoResponse getQRInfo() {
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        if (singleAPIBodyV2 != null) {
            return singleAPIBodyV2.getQrInfo();
        }
        return null;
    }

    @Override // net.one97.paytm.scanner.models.singleapi.SingleAPIInterface
    public Boolean getResultFailed() {
        ResultInfoV2 resultInfo;
        String resultStatus;
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        Boolean boolValueOf = (singleAPIBodyV2 == null || (resultInfo = singleAPIBodyV2.getResultInfo()) == null || (resultStatus = resultInfo.getResultStatus()) == null) ? null : Boolean.valueOf(StringsKt.equals(resultStatus, "F", true));
        return boolValueOf == null ? Boolean.TRUE : boolValueOf;
    }

    @Override // net.one97.paytm.scanner.models.singleapi.SingleAPIInterface
    public String getResultFailedMsg() {
        ResultInfoV2 resultInfo;
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        if (singleAPIBodyV2 == null || (resultInfo = singleAPIBodyV2.getResultInfo()) == null) {
            return null;
        }
        return resultInfo.getResultMsg();
    }

    public int hashCode() {
        HeadV2 headV2 = this.head;
        int iHashCode = (headV2 == null ? 0 : headV2.hashCode()) * 31;
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        return iHashCode + (singleAPIBodyV2 != null ? singleAPIBodyV2.hashCode() : 0);
    }

    @Override // net.one97.paytm.scanner.models.singleapi.SingleAPIInterface
    public boolean isInvalidResponse() {
        SingleAPIBodyV2 singleAPIBodyV2 = this.body;
        if (singleAPIBodyV2 == null) {
            return true;
        }
        if ((singleAPIBodyV2 != null ? singleAPIBodyV2.getQrInfo() : null) == null) {
            return true;
        }
        SingleAPIBodyV2 singleAPIBodyV3 = this.body;
        return (singleAPIBodyV3 != null ? singleAPIBodyV3.getPaymentOptions() : null) == null;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String s10, Gson gson) throws Exception {
        Intrinsics.checkNotNullParameter(gson, "gson");
        JSONObject jSONObject = new JSONObject(s10);
        SingleAPIBodyV2 singleAPIBodyV2 = new SingleAPIBodyV2(null, null, null, 7, null);
        this.body = singleAPIBodyV2;
        singleAPIBodyV2.parseResponse(jSONObject.optString(ScanNPayPaymentsConstants.BODY), gson);
        return this;
    }

    public final void setBody(SingleAPIBodyV2 singleAPIBodyV2) {
        this.body = singleAPIBodyV2;
    }

    public final void setHead(HeadV2 headV2) {
        this.head = headV2;
    }

    public String toString() {
        return "SingleAPIResponseV2(head=" + this.head + ", body=" + this.body + ")";
    }

    public /* synthetic */ SingleAPIResponseV2(HeadV2 headV2, SingleAPIBodyV2 singleAPIBodyV2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : headV2, (i10 & 2) != 0 ? null : singleAPIBodyV2);
    }

    public SingleAPIResponseV2(HeadV2 headV2, SingleAPIBodyV2 singleAPIBodyV2) {
        this.head = headV2;
        this.body = singleAPIBodyV2;
    }
}
