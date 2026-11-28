package p227hc;

import android.app.Activity;
import android.content.Intent;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static void eszJ2B0a(Activity activity) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("launchSignUp", false);
        intent.putExtra(SFMiYa.SET_RESULT_REQUIRED, true);
        intent.putExtra("VERTICAL_NAME", "Wallet");
        activity.startActivityForResult(intent, 301);
    }
}
