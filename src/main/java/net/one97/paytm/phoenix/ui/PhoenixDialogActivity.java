package net.one97.paytm.phoenix.ui;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/ui/PhoenixDialogActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "nimiGA", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixDialogActivity extends PaytmActivity {
    public static final Unit kbvYIwF(PhoenixDialogActivity phoenixDialogActivity) {
        phoenixDialogActivity.nimiGA();
        phoenixDialogActivity.finish();
        return Unit.INSTANCE;
    }

    public final void nimiGA() {
        try {
            Intent intent = new Intent("android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS");
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            }
        } catch (Throwable th2) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eLbhX59K("PhoenixDialogActivity", "Error while opening intent for all apps settings", th2);
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(PhoenixCommonUtils.eszJ2B0a.hOK23P5(Xi.AAnYcst.eszJ2B0a.aXYSYCVY()));
        super.onCreate(savedInstanceState);
        String string = getString(net.one97.paytm.phoenix.XR9Xco.android_system_webview_dialog_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(net.one97.paytm.phoenix.XR9Xco.f3991ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        net.one97.paytm.phoenix.util.B7egvu.ivfTYNl(this, new AlertDialogDetails(null, string, string2, null, false, false, new Function0() { // from class: net.one97.paytm.phoenix.ui.OhhnIqrf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixDialogActivity.kbvYIwF(this.njNibPNp);
            }
        }, false, null, null, 937, null));
    }
}
