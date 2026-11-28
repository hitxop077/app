package com.paytmbank.bankmt.moneytransfer.ppsNew;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.paytmbank.bankmt.mtwallet.models.DeviceBindingConfig;
import com.paytmbank.bankmt.mtwallet.models.PBServiceListener;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthModel;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH&J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016H&J\u0012\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H&JN\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH&J>\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00162\u000e\u0010$\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u0006H&J\u0012\u0010)\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H&J\u001c\u0010*\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010+\u001a\u0004\u0018\u00010,H&Jd\u0010-\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\t2\u001e\u00100\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u000101j\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u0001`22\b\u00103\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u00104\u001a\u0004\u0018\u00010\tH&JF\u00105\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00162\u000e\u0010$\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H&J0\u0010>\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\u0006\u00104\u001a\u00020AH&J\u0014\u0010B\u001a\u0004\u0018\u00010\t2\b\u0010C\u001a\u0004\u0018\u00010\tH&J\u001e\u0010B\u001a\u0004\u0018\u00010\t2\b\u0010C\u001a\u0004\u0018\u00010\t2\b\u0010D\u001a\u0004\u0018\u00010\tH&J\u001a\u0010E\u001a\u00020\u00062\b\u0010C\u001a\u0004\u0018\u00010\t2\u0006\u0010F\u001a\u00020\u0006H&J\u0012\u0010G\u001a\u00020H2\b\u0010C\u001a\u0004\u0018\u00010\tH&J\u001a\u0010G\u001a\u00020H2\b\u0010C\u001a\u0004\u0018\u00010\t2\u0006\u0010D\u001a\u00020HH&J&\u0010I\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00162\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH&J&\u0010N\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00162\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010L\u001a\u0004\u0018\u00010MH&J\b\u0010Q\u001a\u00020\tH&R\u0018\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0007\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u00108\u001a\u000209X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0012\u0010<\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006R"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/ppsNew/BankMTInterface;", "", "wrapContextByRestring", "Landroid/content/Context;", "newBase", "handleDeepLink", "", "context", "deepLink", "", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "checkDeepLinking", "", "url", "getBaseContext", "Landroid/content/ContextWrapper;", "authActivityClass", "Ljava/lang/Class;", "getAuthActivityClass", "()Ljava/lang/Class;", "isFromAppEvoke", "Landroid/app/Activity;", "instanceOfTransferToBank", "mActivity", "sendCustomGTMEvents", TxnTagBottomSheetV3.EVENT_CATEGORY, "event_action", "event_label", "event_value", "screenName", "verticalName", "getContext", "()Landroid/content/Context;", "handleError", "activity", "error1", "Ljava/lang/Exception;", "Lkotlin/Exception;", "targetClassName", "isPreProcess", "showSessionTimeoutAlert", "checkErrorCode", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "sendNewCustomGTMEventsWithMultipleLabel", "category", "action", "labels", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "handleSessionTimeout", "isStartForActivityRequired", "isToFinishActivity", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "isStagingEnvironment", "()Z", "sendHawkeyeCustomMessage", "flow", "customMessage", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "getStringFromGTM", "key", "defaultValue", "getBooleanFromGTM", "defValue", "getIntegerFromGTM", "", "launch2FAWallet", "twoFaWalletAuthModel", "Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthModel;", "listener", "Lcom/paytmbank/bankmt/mtwallet/models/PBServiceListener;", "initiateDeviceBinding", "deviceBindingConfig", "Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;", "getBankToken", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BankMTInterface {
    void checkDeepLinking(Context context, String url);

    boolean checkErrorCode(Activity mActivity, PBNetworkCustomError error);

    Application getApplication();

    Class<?> getAuthActivityClass();

    String getBankToken();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String key, boolean defValue);

    Context getContext();

    int getIntegerFromGTM(String key);

    int getIntegerFromGTM(String key, int defaultValue);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defaultValue);

    boolean handleDeepLink(Context context, String deepLink, Bundle bundle);

    void handleError(Activity activity, Exception error1, String targetClassName, Bundle bundle, boolean isPreProcess);

    void handleSessionTimeout(Activity activity, Exception error1, String targetClassName, Bundle bundle, boolean isStartForActivityRequired, boolean isToFinishActivity);

    void initiateDeviceBinding(Activity activity, DeviceBindingConfig deviceBindingConfig, PBServiceListener listener);

    boolean instanceOfTransferToBank(Activity mActivity);

    boolean isFromAppEvoke(Activity context);

    boolean isStagingEnvironment();

    void launch2FAWallet(Activity activity, TwoFaWalletAuthModel twoFaWalletAuthModel, PBServiceListener listener);

    void sendCustomGTMEvents(String eventCategory, String event_action, String event_label, String event_value, Context context, String screenName, String verticalName);

    void sendHawkeyeCustomMessage(Context context, String flow, String screenName, String customMessage, PBCommonNetworkCall.VerticalId verticalId);

    void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId);

    void showSessionTimeoutAlert(Activity mActivity);

    Context wrapContextByRestring(Context newBase);
}
