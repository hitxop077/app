package net.one97.paytm.phoenix.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import kotlin.Metadata;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lnet/one97/paytm/phoenix/ui/TransparentPhoenixActivity;", "Lnet/one97/paytm/phoenix/ui/PhoenixActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "setRequestedOrientation", "requestedOrientation", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransparentPhoenixActivity extends PhoenixActivity {
    @Override // net.one97.paytm.phoenix.ui.PhoenixActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26 && i10 != 27) {
            setRequestedOrientation(1);
        }
        if (!getIsDarkModeHandled()) {
            setTheme(PhoenixCommonUtils.eszJ2B0a.hOK23P5(ekiPo()));
            s6YWl(true);
        }
        super.onCreate(savedInstanceState);
        ngYtJ1cC().pz7TsV.setBackgroundColor(0);
        ngYtJ1cC().xINpNt2d.setBackgroundColor(0);
        if (hbAvDA5().tV9jQB5()) {
            if (net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
                njNibPNp();
                return;
            }
            Window window = getWindow();
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(1280);
            window.setStatusBarColor(0);
        }
    }

    @Override // net.one97.paytm.phoenix.ui.PhoenixActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PhoenixManager.unRegisterAlwaysActiveReceiver("showPhoenixPopup", this);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int requestedOrientation) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 26 || i10 == 27) {
            return;
        }
        super.setRequestedOrientation(requestedOrientation);
    }
}
