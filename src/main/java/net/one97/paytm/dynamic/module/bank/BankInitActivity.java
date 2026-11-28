package net.one97.paytm.dynamic.module.bank;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.activity.BankFlowActivity;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lnet/one97/paytm/dynamic/module/bank/BankInitActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankInitActivity extends PaytmActivity {
    public static final int $stable = 0;

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        PaymentsBankProviderHelper.init();
        new ModuleManager().init();
        AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
        if (aL02fFI.aXYSYCVY() != null) {
            new ModuleManager().getBundleValues(aL02fFI.aXYSYCVY());
            aL02fFI.uYRSwDm(new Bundle());
        }
        Intent intent = new Intent(this, (Class<?>) BankFlowActivity.class);
        try {
            if (getIntent() != null && getIntent().getExtras() != null && (extras = getIntent().getExtras()) != null) {
                intent.putExtras(extras);
            }
        } catch (NullPointerException e10) {
            e10.getMessage();
        }
        if (getIntent() != null && !TextUtils.isEmpty(getIntent().getAction())) {
            intent.setAction(getIntent().getAction());
        }
        if (getIntent() != null && getIntent().hasExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE)) {
            intent.putExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, getIntent().getBooleanExtra(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, false));
        }
        intent.setFlags(33554432);
        startActivity(intent);
        finish();
    }
}
