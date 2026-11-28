package com.paytmbank.walletnew.p2b.data.source;

import android.content.Context;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import easypay.manager.Constants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.beneficiaryModels.BeneficiaryEntity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bg\u0018\u00002\u00020\u0001:\u0003`abJ-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0015\u0010\nJI\u0010\u001a\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u001a\u0010\u001bJI\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u001f\u0010 J3\u0010&\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!2\u000e\u0010%\u001a\n\u0018\u00010#j\u0004\u0018\u0001`$2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b&\u0010'J7\u0010*\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b*\u0010+JS\u0010/\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010,\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b/\u00100J;\u00104\u001a\u00020\b2\u000e\u00103\u001a\n\u0018\u000101j\u0004\u0018\u0001`22\u0006\u0010.\u001a\u00020\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b4\u00105J-\u00107\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b7\u00108J-\u0010:\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b:\u0010\rJ3\u0010=\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b=\u0010>J-\u0010@\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010?\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b@\u0010\rJ#\u0010A\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bA\u0010\u000fJG\u0010F\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010B\u001a\u0004\u0018\u00010\u00062\b\u0010C\u001a\u0004\u0018\u00010\u00062\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u00020\u001c2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bF\u0010GJ#\u0010H\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bH\u0010IJ7\u0010K\u001a\u00020\b2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bK\u0010LJA\u0010P\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\u0010O\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\bH&¢\u0006\u0004\bR\u0010\u0011J=\u0010W\u001a\u00020\b2\b\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010T\u001a\u0004\u0018\u00010M2\u000e\u0010\u0003\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`V2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bW\u0010XJ3\u0010Y\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010M2\u000e\u0010\u0003\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`V2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\bY\u0010ZJ7\u0010\\\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010\u00062\b\u0010[\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\\\u0010LJ-\u0010^\u001a\u00020\b2\b\u0010]\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource;", "", "Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;", "callback", "Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$MY3jR;", "network", "", Item.KEY_TAG, "", "getBeneficiaryList", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$MY3jR;Ljava/lang/String;)V", "ifscCode", "validateIfscCode", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;Ljava/lang/String;)V", "fetchV4BeneficiaryList", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "destroy", "()V", RkpDetection.RKP_TAG, "cancelRequestsWithTag", "(Ljava/lang/String;)V", "fetchWalletBalance", "amount", "accountNumber", "", "isViaCC", "getComission", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "", "ifsc", "beneficiaryName", "postCheckout", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;", "callBack", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRRechargePayment;", "rechargePayment", "fetchPaymentOptions", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Ljava/lang/String;)V", "otp", "referenceNumber", "validateAddBeneficiary", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "accountHolderName", Constants.EVENTS_BANK_NAME, "isSelf", "addBeneficiary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletBeneficiaryEntity;", "entity", "editBeneficiary", "(Lnet/one97/paytm/common/entity/beneficiaryModels/BeneficiaryEntity;ZLcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "orderid", "getOrderDetails", "(Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;)V", "callbackListener", "getBankNameFromIfsc", "netPayable", "enteredAmount", "getWalletLimits", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;DDLjava/lang/String;)V", "txnId", "getTransactionDetails", "getBeneficiaryListCombined", "destinationAccNum", "destinationIfsc", SDKConstants.ADD_MONEY_AMOUNT, "p2bAmount", "callWalletLimitApi", "(Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;)V", "callRemoveUDL", "(Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;)V", "state", "validateRemoveUDL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;)V", "Landroid/content/Context;", "mActivity", "mOperationType", "resendTransactionOtp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;)V", "resetPollingTimerCountAndStartTime", "url", "context", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankCommonApiListener;", "getStoreFrontbannerData", "(Ljava/lang/String;Landroid/content/Context;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;Ljava/lang/String;)V", "getP2bCashBackData", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;Ljava/lang/String;)V", "walletToken", "checkTransactionStatus", SDKConstants.SEQUENCE_NUMBER, "callNotificationApi", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;)V", "IJRPaytmBankDataCallback", "MY3jR", "PaymentOptionsCallBack", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SendMoneyToBankDataSource {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH&¨\u0006\u000b"}, d2 = {"Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$IJRPaytmBankDataCallback;", "", "onSuccess", "", "response", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "onError", "volleyError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface IJRPaytmBankDataCallback {
        void onError(PBNetworkCustomError volleyError);

        void onSuccess(PBNetworkDataModel response);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;", "", "onPaymentOptionsError", "", "onRequestEnd", "onRequestStart", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PaymentOptionsCallBack {
        void onPaymentOptionsError();

        void onRequestEnd();

        void onRequestStart();
    }

    void addBeneficiary(String accountNumber, String ifsc, String accountHolderName, String bankName, boolean isSelf, IJRPaytmBankDataCallback callback, String TAG);

    void callNotificationApi(String seqNo, String TAG, IJRPaytmBankDataCallback callback);

    void callRemoveUDL(String TAG, IJRPaytmBankDataCallback callback);

    void callWalletLimitApi(IJRPaytmBankDataCallback callback, String destinationAccNum, String destinationIfsc, double addMoneyAmount, double p2bAmount, String TAG);

    void cancelRequestsWithTag(String TAG);

    void checkTransactionStatus(String txnId, String walletToken, String TAG, IJRPaytmBankDataCallback callback);

    void destroy();

    void editBeneficiary(BeneficiaryEntity entity, boolean isSelf, IJRPaytmBankDataCallback callback, String TAG);

    void fetchPaymentOptions(PaymentOptionsCallBack callBack, PBRechargePayment rechargePayment, String TAG);

    void fetchV4BeneficiaryList(IJRPaytmBankDataCallback callback, String tag);

    void fetchWalletBalance(IJRPaytmBankDataCallback callback, MY3jR network, String TAG);

    void getBankNameFromIfsc(IJRPaytmBankDataCallback callbackListener, String ifsc, String TAG);

    void getBeneficiaryList(IJRPaytmBankDataCallback callback, MY3jR network, String tag);

    void getBeneficiaryListCombined(IJRPaytmBankDataCallback callback, String TAG);

    void getComission(IJRPaytmBankDataCallback callback, String ifscCode, String amount, String accountNumber, boolean isViaCC, String TAG);

    void getOrderDetails(String orderid, IJRPaytmBankDataCallback callback, String TAG);

    void getP2bCashBackData(Context context, PBNetworkCommonApiListener callback, String TAG);

    void getStoreFrontbannerData(String url, Context context, PBNetworkCommonApiListener callback, String TAG);

    void getTransactionDetails(IJRPaytmBankDataCallback callback, String txnId, String TAG);

    void getWalletLimits(IJRPaytmBankDataCallback callback, double netPayable, double enteredAmount, String TAG);

    void postCheckout(double amount, String accountNumber, String ifsc, String beneficiaryName, IJRPaytmBankDataCallback callback, String TAG);

    void resendTransactionOtp(Context mActivity, String state, String mOperationType, String TAG, IJRPaytmBankDataCallback callback);

    void resetPollingTimerCountAndStartTime();

    void validateAddBeneficiary(String otp, String referenceNumber, IJRPaytmBankDataCallback callback, String TAG);

    void validateIfscCode(IJRPaytmBankDataCallback callback, String ifscCode, String tag);

    void validateRemoveUDL(String state, String otp, String TAG, IJRPaytmBankDataCallback callback);
}
