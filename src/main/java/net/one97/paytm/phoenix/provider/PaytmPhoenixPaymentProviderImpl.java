package net.one97.paytm.phoenix.provider;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmPhoenixPaymentProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PaymentProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "", "isUserSignedIn", "(Landroid/content/Context;)Z", "LNi/MY3jR;", "activityRequestResultHandler", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "openPayment", "(LNi/MY3jR;Landroid/os/Bundle;)Z", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmPhoenixPaymentProviderImpl implements PaymentProvider {
    public static final int $stable = 0;

    private final boolean isUserSignedIn(Context context) {
        return p497q7.Lx1jI.ywA25jds(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PaymentProvider
    public boolean openPayment(Ni.MY3jR activityRequestResultHandler, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = new Intent();
        try {
            String string = bundle.getString("amount");
            if (string != null) {
                bundle.putDouble("nativeSdkForMerchantAmount", Double.parseDouble(string));
                intent.putExtra("price", string);
                bundle.remove("amount");
            }
            String string2 = bundle.getString("orderId");
            if (string2 != null) {
                bundle.remove("orderId");
                bundle.putString("orderid", string2);
                intent.putExtra("orderid", string2);
            }
            String string3 = bundle.getString("txnToken");
            if (string3 != null) {
                intent.putExtra("txnToken", string3);
            }
            String string4 = bundle.getString("mid");
            if (string4 != null) {
                intent.putExtra("mid", string4);
            }
            String string5 = bundle.getString("verticalAdditionalInfo");
            if (string5 != null) {
                intent.putExtra("verticalAdditionalInfo", string5);
            }
            bundle.putBoolean("nativeSdkEnabled", true);
        } catch (Exception e10) {
            e10.getMessage();
        }
        intent.setComponent(new ComponentName("net.one97.paytm", "net.one97.paytm.AJRRechargePaymentActivity"));
        intent.putExtra(ScanNPayPaymentsConstants.PAYMENT_MODE, 2);
        intent.putExtra(ScanNPayPaymentsConstants.MERCHANT_DATA, bundle);
        String string6 = bundle.getString("verticalName");
        if (string6 != null && string6.length() != 0) {
            intent.putExtra("vertical_name", string6);
        }
        if (StringsKt.equals(bundle.getString("type", ""), "standard", true)) {
            intent.putExtra("From", "h5_onus_flow");
        } else {
            intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
            intent.putExtra("From", "h5_onus_flow");
        }
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra("isOffusAppInvokeFlow", true);
        intent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_STO_CB_H5, true);
        intent.putExtra("isH5PaytmPaymentBridgeFlow", true);
        activityRequestResultHandler.yxejkub(intent, 2112, "paytmPayment");
        return true;
    }
}
