package com.paytmbank.walletnew.paymentslimit.helper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.paytmbank.walletnew.walletwrapper.WalletNetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface IPaymentsLimit {
    String addMoneyRefundToggleVisibility();

    boolean addMoneyRefundVisibility();

    boolean checkErrorCode(Context context, WalletNetworkCustomError walletNetworkCustomError);

    boolean checkErrorCodeFromCommonUtility(Activity activity, Exception exc);

    Context getApplicationContext();

    Class<? extends Activity> getAuthActivityClassFromMap();

    String getBankSSOToken();

    String getCheckUserBalanceServiceUrl();

    String getPaymentLimitDetailURL();

    String getPaymentLimitUpdateURL();

    String getResendOTPURL();

    String getValidateTransactionLimitURL();

    void handleError(Activity activity, WalletNetworkCustomError walletNetworkCustomError, String str, Bundle bundle, boolean z10);

    void handleSessionTimeOut(Activity activity);

    boolean isTransactionLimitP2BEnabled();

    boolean isTransactionLimitP2MEnabled();

    boolean isTransactionLimitP2PEnabled();

    void signOut(Activity activity, boolean z10, Object obj);
}
