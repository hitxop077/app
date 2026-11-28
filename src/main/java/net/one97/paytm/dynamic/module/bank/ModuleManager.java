package net.one97.paytm.dynamic.module.bank;

import aedbszp.MY3jR;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.customView.BankDebitCardViewHandler;
import com.paytmbank.paymentsBank.customView.DebitCardState;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/dynamic/module/bank/ModuleManager;", "Lnet/one97/paytm/deeplink/AL02fFI$MY3jR;", "<init>", "()V", "", "deepLink", "", "setDeepLink", "(Ljava/lang/String;)V", "", "isReset", "resetBankLogin", "(Z)V", "fdId", "setFDId", "qrCodeId", "setQrCodeId", "str", "setGoToScreen", "orderId", "setOrderId", "init", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "getBundleValues", "(Landroid/os/Bundle;)V", "logoutBank", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModuleManager implements AL02fFI.MY3jR {
    public static final int $stable = 0;
    public static final String TAG = "ModuleManager";

    static {
        AL02fFI.eszJ2B0a.q1ORKN(new ModuleManager());
    }

    public final void getBundleValues(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.containsKey("fd_id") && (string5 = bundle.getString("fd_id")) != null) {
            setFDId(string5);
        }
        if (bundle.containsKey("goto") && (string4 = bundle.getString("goto")) != null) {
            setGoToScreen(string4);
        }
        if (bundle.containsKey("deeplink") && (string3 = bundle.getString("deeplink")) != null) {
            setDeepLink(string3);
        }
        if (bundle.containsKey("qrCodeId") && (string2 = bundle.getString("qrCodeId")) != null) {
            setQrCodeId(string2);
        }
        if (!bundle.containsKey("orderId") || (string = bundle.getString("orderId")) == null) {
            return;
        }
        setOrderId(string);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void logoutBank() {
        BankDebitCardViewHandler.setCurrentCardState(DebitCardState.MASKED_CARD);
        BankDebitCardViewHandler.cancelTimer();
        MY3jR.aXYSYCVY(CJRJarvisApplication.INSTANCE.aXYSYCVY()).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void resetBankLogin(boolean isReset) {
        PDCSingletonHolder.getInstance().setResetBankLogin(isReset);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void setDeepLink(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        PDCSingletonHolder.getInstance().setDeeplink(deepLink);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void setFDId(String fdId) {
        Intrinsics.checkNotNullParameter(fdId, "fdId");
        PDCSingletonHolder.getInstance().setFdId(fdId);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void setGoToScreen(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        PDCSingletonHolder.getInstance().setGotoScreen(str);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void setOrderId(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        PDCSingletonHolder.getInstance().setOrderId(orderId);
    }

    @Override // net.one97.paytm.deeplink.AL02fFI.MY3jR
    public void setQrCodeId(String qrCodeId) {
        Intrinsics.checkNotNullParameter(qrCodeId, "qrCodeId");
        PDCSingletonHolder.getInstance().setQrCodeId(qrCodeId);
    }

    public final void init() {
    }
}
