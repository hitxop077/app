package net.one97.paytm.nativesdk.app;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.instruments.upi_wallet.model.LRNDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0003#$%J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'JR\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u001dH'J \u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener;", "", "isUpiWalletSupported", "", "isUpiWalletBinded", "accountRef", "", "getUpiLiteBalance", "isLiteSyncRequired", SDKConstants.KEY_SYNC_LITE_REMOTELY, "", "context", "Landroid/content/Context;", PayUtility.LRN, "upiSyncListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletSyncListener;", "syncLiteSilently", "getARQC", "activity", "Landroid/app/Activity;", "amount", SDKConstants.UPI_LITE_LRN_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upi_wallet/model/LRNDetail;", SDKConstants.PAYEE_VPA, "payeeName", SDKConstants.PAYER_VPA, "txnType", SDKConstants.SEQUENCE_NUMBER, "arqcListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletARQCListener;", "callMtForLitePay", "litePayRequest", "Lorg/json/JSONObject;", "litePayListener", "Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$LitePayResponseListener;", "UpiWalletSyncListener", "UpiWalletARQCListener", "LitePayResponseListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UpiWalletCallbackListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u001c\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$LitePayResponseListener;", "", "onResponse", "", "onError", "errorCode", "", "errorMessage", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface LitePayResponseListener {
        void onError(String errorCode, String errorMessage);

        void onResponse();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletARQCListener;", "", "success", "", "arqc", "", PayUtility.SEQ_NUMBER_NEW, "deviceId", "suppressError", "", "failure", "volleyError", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpiWalletARQCListener {
        void failure(CustomVolleyError volleyError, boolean suppressError);

        void success(String arqc, String seqNumber, String deviceId, boolean suppressError);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/app/UpiWalletCallbackListener$UpiWalletSyncListener;", "", "success", "", "isSynced", "", "failure", "volleyError", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpiWalletSyncListener {
        void failure(CustomVolleyError volleyError);

        void success(boolean isSynced);
    }

    void callMtForLitePay(Context context, JSONObject litePayRequest, LitePayResponseListener litePayListener);

    void getARQC(Activity activity, String amount, LRNDetail lrnDetail, String payeeVpa, String payeeName, String payerVpa, String txnType, String seqNo, UpiWalletARQCListener arqcListener);

    String getUpiLiteBalance(String accountRef);

    boolean isLiteSyncRequired(String accountRef);

    boolean isUpiWalletBinded(String accountRef);

    boolean isUpiWalletSupported();

    void syncLiteRemotely(Context context, String accountRef, String lrn, UpiWalletSyncListener upiSyncListener);

    void syncLiteSilently(Context context);
}
