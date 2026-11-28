package net.one97.paytm.scanner.models.singleapi;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020!H\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J-\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0006HÖ\u0001R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/SingleAPIBodyV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "paymentOptions", "Lnet/one97/paytm/scanner/models/singleapi/BodyV2;", "extraParamsMap", "", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;", "<init>", "(Lnet/one97/paytm/scanner/models/singleapi/BodyV2;Ljava/lang/String;Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;)V", "getPaymentOptions", "()Lnet/one97/paytm/scanner/models/singleapi/BodyV2;", "setPaymentOptions", "(Lnet/one97/paytm/scanner/models/singleapi/BodyV2;)V", "getExtraParamsMap", "()Ljava/lang/String;", "setExtraParamsMap", "(Ljava/lang/String;)V", "getResultInfo", "()Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;", "setResultInfo", "(Lnet/one97/paytm/scanner/models/singleapi/ResultInfoV2;)V", "qrInfo", "Lnet/one97/paytm/scanner/models/singleapi/CJRQRInfoResponse;", "getQrInfo", "()Lnet/one97/paytm/scanner/models/singleapi/CJRQRInfoResponse;", "setQrInfo", "(Lnet/one97/paytm/scanner/models/singleapi/CJRQRInfoResponse;)V", "parseResponse", "Lcom/paytm/network/model/IJRPaytmDataModel;", "s", "gson", "Lcom/google/gson/Gson;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SingleAPIBodyV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("extraParamsMap")
    private String extraParamsMap;

    @SerializedName("paymentOptions")
    private BodyV2 paymentOptions;

    @SerializedName("qrInfo")
    private CJRQRInfoResponse qrInfo;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfoV2 resultInfo;

    public SingleAPIBodyV2() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SingleAPIBodyV2 copy$default(SingleAPIBodyV2 singleAPIBodyV2, BodyV2 bodyV2, String str, ResultInfoV2 resultInfoV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bodyV2 = singleAPIBodyV2.paymentOptions;
        }
        if ((i10 & 2) != 0) {
            str = singleAPIBodyV2.extraParamsMap;
        }
        if ((i10 & 4) != 0) {
            resultInfoV2 = singleAPIBodyV2.resultInfo;
        }
        return singleAPIBodyV2.copy(bodyV2, str, resultInfoV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BodyV2 getPaymentOptions() {
        return this.paymentOptions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResultInfoV2 getResultInfo() {
        return this.resultInfo;
    }

    public final SingleAPIBodyV2 copy(BodyV2 paymentOptions, String extraParamsMap, ResultInfoV2 resultInfo) {
        return new SingleAPIBodyV2(paymentOptions, extraParamsMap, resultInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleAPIBodyV2)) {
            return false;
        }
        SingleAPIBodyV2 singleAPIBodyV2 = (SingleAPIBodyV2) other;
        return Intrinsics.areEqual(this.paymentOptions, singleAPIBodyV2.paymentOptions) && Intrinsics.areEqual(this.extraParamsMap, singleAPIBodyV2.extraParamsMap) && Intrinsics.areEqual(this.resultInfo, singleAPIBodyV2.resultInfo);
    }

    public final String getExtraParamsMap() {
        return this.extraParamsMap;
    }

    public final BodyV2 getPaymentOptions() {
        return this.paymentOptions;
    }

    public final CJRQRInfoResponse getQrInfo() {
        return this.qrInfo;
    }

    public final ResultInfoV2 getResultInfo() {
        return this.resultInfo;
    }

    public int hashCode() {
        BodyV2 bodyV2 = this.paymentOptions;
        int iHashCode = (bodyV2 == null ? 0 : bodyV2.hashCode()) * 31;
        String str = this.extraParamsMap;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ResultInfoV2 resultInfoV2 = this.resultInfo;
        return iHashCode2 + (resultInfoV2 != null ? resultInfoV2.hashCode() : 0);
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String s10, Gson gson) throws Exception {
        Intrinsics.checkNotNullParameter(gson, "gson");
        JSONObject jSONObject = new JSONObject(s10);
        CJRQRInfoResponse cJRQRInfoResponse = new CJRQRInfoResponse();
        this.qrInfo = cJRQRInfoResponse;
        cJRQRInfoResponse.parseResponse(jSONObject.optString("qrInfo"), gson);
        this.extraParamsMap = jSONObject.optString(this.extraParamsMap);
        String strOptString = jSONObject.optString(SDKConstants.GA_KEY_RESULT_INFO);
        String strOptString2 = jSONObject.optString("paymentOptions");
        if (!TextUtils.isEmpty(strOptString)) {
            this.resultInfo = (ResultInfoV2) gson.fromJson(strOptString, ResultInfoV2.class);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            this.paymentOptions = (BodyV2) gson.fromJson(strOptString2, BodyV2.class);
        }
        return this;
    }

    public final void setExtraParamsMap(String str) {
        this.extraParamsMap = str;
    }

    public final void setPaymentOptions(BodyV2 bodyV2) {
        this.paymentOptions = bodyV2;
    }

    public final void setQrInfo(CJRQRInfoResponse cJRQRInfoResponse) {
        this.qrInfo = cJRQRInfoResponse;
    }

    public final void setResultInfo(ResultInfoV2 resultInfoV2) {
        this.resultInfo = resultInfoV2;
    }

    public String toString() {
        return "SingleAPIBodyV2(paymentOptions=" + this.paymentOptions + ", extraParamsMap=" + this.extraParamsMap + ", resultInfo=" + this.resultInfo + ")";
    }

    public /* synthetic */ SingleAPIBodyV2(BodyV2 bodyV2, String str, ResultInfoV2 resultInfoV2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bodyV2, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : resultInfoV2);
    }

    public SingleAPIBodyV2(BodyV2 bodyV2, String str, ResultInfoV2 resultInfoV2) {
        this.paymentOptions = bodyV2;
        this.extraParamsMap = str;
        this.resultInfo = resultInfoV2;
    }
}
