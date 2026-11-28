package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.UpiLiteResponseData;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019B\t\b\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0017HÆ\u0003J±\u0001\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010Y\u001a\u00020ZHÖ\u0001J\t\u0010[\u001a\u00020\rHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00100\"\u0004\b<\u00102R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00100\"\u0004\b@\u00102R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00100\"\u0004\bB\u00102R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006\\"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/Body;", "Ljava/io/Serializable;", SDKConstants.GA_KEY_RESULT_INFO, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "txnInfo", "", "oneClickInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;", "deepLinkInfo", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "bankForm", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankForm;", PMConstants.CALL_BACK_URL, "", "callbackUrl", "bankFormJson", "riskContent", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/RiskContent;", PayUtility.RISK_INFO_NATIVE_PLUS, SDKConstants.GA_KEY_RESULT_CODE, "resultCodeId", "resultMsg", "upiLiteResponseData", "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/UpiLiteResponseData;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;Ljava/lang/Object;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankForm;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/RiskContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/UpiLiteResponseData;)V", "()V", "getResultInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;", "setResultInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ResultInfo;)V", "getTxnInfo", "()Ljava/lang/Object;", "setTxnInfo", "(Ljava/lang/Object;)V", "getOneClickInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;", "setOneClickInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/OneClickInfo;)V", "getDeepLinkInfo", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;", "setDeepLinkInfo", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/DeeplinkInfo;)V", "getBankForm", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankForm;", "setBankForm", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankForm;)V", "getCallBackUrl", "()Ljava/lang/String;", "setCallBackUrl", "(Ljava/lang/String;)V", "getCallbackUrl", "setCallbackUrl", "getBankFormJson", "setBankFormJson", "getRiskContent", "()Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/RiskContent;", "setRiskContent", "(Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/RiskContent;)V", "getRiskExtendInfo", "setRiskExtendInfo", "getResultCode", "setResultCode", "getResultCodeId", "setResultCodeId", "getResultMsg", "setResultMsg", "getUpiLiteResponseData", "()Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/UpiLiteResponseData;", "setUpiLiteResponseData", "(Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/UpiLiteResponseData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Body implements Serializable {
    public static final int $stable = 8;
    private BankForm bankForm;
    private String bankFormJson;
    private String callBackUrl;
    private String callbackUrl;
    private DeeplinkInfo deepLinkInfo;
    private OneClickInfo oneClickInfo;
    private String resultCode;
    private String resultCodeId;
    private ResultInfo resultInfo;
    private String resultMsg;
    private RiskContent riskContent;
    private String riskExtendInfo;
    private Object txnInfo;
    private UpiLiteResponseData upiLiteResponseData;

    public Body(ResultInfo resultInfo, Object obj, OneClickInfo oneClickInfo, DeeplinkInfo deeplinkInfo, BankForm bankForm, String str, String str2, String str3, RiskContent riskContent, String str4, String str5, String str6, String str7, UpiLiteResponseData upiLiteResponseData) {
        this.resultInfo = resultInfo;
        this.txnInfo = obj;
        this.oneClickInfo = oneClickInfo;
        this.deepLinkInfo = deeplinkInfo;
        this.bankForm = bankForm;
        this.callBackUrl = str;
        this.callbackUrl = str2;
        this.bankFormJson = str3;
        this.riskContent = riskContent;
        this.riskExtendInfo = str4;
        this.resultCode = str5;
        this.resultCodeId = str6;
        this.resultMsg = str7;
        this.upiLiteResponseData = upiLiteResponseData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRiskExtendInfo() {
        return this.riskExtendInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getResultCode() {
        return this.resultCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getResultCodeId() {
        return this.resultCodeId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getResultMsg() {
        return this.resultMsg;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final UpiLiteResponseData getUpiLiteResponseData() {
        return this.upiLiteResponseData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getTxnInfo() {
        return this.txnInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OneClickInfo getOneClickInfo() {
        return this.oneClickInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DeeplinkInfo getDeepLinkInfo() {
        return this.deepLinkInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankForm getBankForm() {
        return this.bankForm;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCallBackUrl() {
        return this.callBackUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBankFormJson() {
        return this.bankFormJson;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RiskContent getRiskContent() {
        return this.riskContent;
    }

    public final Body copy(ResultInfo resultInfo, Object txnInfo, OneClickInfo oneClickInfo, DeeplinkInfo deepLinkInfo, BankForm bankForm, String callBackUrl, String callbackUrl, String bankFormJson, RiskContent riskContent, String riskExtendInfo, String resultCode, String resultCodeId, String resultMsg, UpiLiteResponseData upiLiteResponseData) {
        return new Body(resultInfo, txnInfo, oneClickInfo, deepLinkInfo, bankForm, callBackUrl, callbackUrl, bankFormJson, riskContent, riskExtendInfo, resultCode, resultCodeId, resultMsg, upiLiteResponseData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Body)) {
            return false;
        }
        Body body = (Body) other;
        return Intrinsics.areEqual(this.resultInfo, body.resultInfo) && Intrinsics.areEqual(this.txnInfo, body.txnInfo) && Intrinsics.areEqual(this.oneClickInfo, body.oneClickInfo) && Intrinsics.areEqual(this.deepLinkInfo, body.deepLinkInfo) && Intrinsics.areEqual(this.bankForm, body.bankForm) && Intrinsics.areEqual(this.callBackUrl, body.callBackUrl) && Intrinsics.areEqual(this.callbackUrl, body.callbackUrl) && Intrinsics.areEqual(this.bankFormJson, body.bankFormJson) && Intrinsics.areEqual(this.riskContent, body.riskContent) && Intrinsics.areEqual(this.riskExtendInfo, body.riskExtendInfo) && Intrinsics.areEqual(this.resultCode, body.resultCode) && Intrinsics.areEqual(this.resultCodeId, body.resultCodeId) && Intrinsics.areEqual(this.resultMsg, body.resultMsg) && Intrinsics.areEqual(this.upiLiteResponseData, body.upiLiteResponseData);
    }

    public final BankForm getBankForm() {
        return this.bankForm;
    }

    public final String getBankFormJson() {
        return this.bankFormJson;
    }

    public final String getCallBackUrl() {
        return this.callBackUrl;
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final DeeplinkInfo getDeepLinkInfo() {
        return this.deepLinkInfo;
    }

    public final OneClickInfo getOneClickInfo() {
        return this.oneClickInfo;
    }

    public final String getResultCode() {
        return this.resultCode;
    }

    public final String getResultCodeId() {
        return this.resultCodeId;
    }

    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final RiskContent getRiskContent() {
        return this.riskContent;
    }

    public final String getRiskExtendInfo() {
        return this.riskExtendInfo;
    }

    public final Object getTxnInfo() {
        return this.txnInfo;
    }

    public final UpiLiteResponseData getUpiLiteResponseData() {
        return this.upiLiteResponseData;
    }

    public int hashCode() {
        ResultInfo resultInfo = this.resultInfo;
        int iHashCode = (resultInfo == null ? 0 : resultInfo.hashCode()) * 31;
        Object obj = this.txnInfo;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        OneClickInfo oneClickInfo = this.oneClickInfo;
        int iHashCode3 = (iHashCode2 + (oneClickInfo == null ? 0 : oneClickInfo.hashCode())) * 31;
        DeeplinkInfo deeplinkInfo = this.deepLinkInfo;
        int iHashCode4 = (iHashCode3 + (deeplinkInfo == null ? 0 : deeplinkInfo.hashCode())) * 31;
        BankForm bankForm = this.bankForm;
        int iHashCode5 = (iHashCode4 + (bankForm == null ? 0 : bankForm.hashCode())) * 31;
        String str = this.callBackUrl;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.callbackUrl;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bankFormJson;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RiskContent riskContent = this.riskContent;
        int iHashCode9 = (iHashCode8 + (riskContent == null ? 0 : riskContent.hashCode())) * 31;
        String str4 = this.riskExtendInfo;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.resultCode;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.resultCodeId;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.resultMsg;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        UpiLiteResponseData upiLiteResponseData = this.upiLiteResponseData;
        return iHashCode13 + (upiLiteResponseData != null ? upiLiteResponseData.hashCode() : 0);
    }

    public final void setBankForm(BankForm bankForm) {
        this.bankForm = bankForm;
    }

    public final void setBankFormJson(String str) {
        this.bankFormJson = str;
    }

    public final void setCallBackUrl(String str) {
        this.callBackUrl = str;
    }

    public final void setCallbackUrl(String str) {
        this.callbackUrl = str;
    }

    public final void setDeepLinkInfo(DeeplinkInfo deeplinkInfo) {
        this.deepLinkInfo = deeplinkInfo;
    }

    public final void setOneClickInfo(OneClickInfo oneClickInfo) {
        this.oneClickInfo = oneClickInfo;
    }

    public final void setResultCode(String str) {
        this.resultCode = str;
    }

    public final void setResultCodeId(String str) {
        this.resultCodeId = str;
    }

    public final void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public final void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public final void setRiskContent(RiskContent riskContent) {
        this.riskContent = riskContent;
    }

    public final void setRiskExtendInfo(String str) {
        this.riskExtendInfo = str;
    }

    public final void setTxnInfo(Object obj) {
        this.txnInfo = obj;
    }

    public final void setUpiLiteResponseData(UpiLiteResponseData upiLiteResponseData) {
        this.upiLiteResponseData = upiLiteResponseData;
    }

    public String toString() {
        return "Body(resultInfo=" + this.resultInfo + ", txnInfo=" + this.txnInfo + ", oneClickInfo=" + this.oneClickInfo + ", deepLinkInfo=" + this.deepLinkInfo + ", bankForm=" + this.bankForm + ", callBackUrl=" + this.callBackUrl + ", callbackUrl=" + this.callbackUrl + ", bankFormJson=" + this.bankFormJson + ", riskContent=" + this.riskContent + ", riskExtendInfo=" + this.riskExtendInfo + ", resultCode=" + this.resultCode + ", resultCodeId=" + this.resultCodeId + ", resultMsg=" + this.resultMsg + ", upiLiteResponseData=" + this.upiLiteResponseData + ")";
    }

    public Body() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
