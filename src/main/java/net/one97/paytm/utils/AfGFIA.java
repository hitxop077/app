package net.one97.paytm.utils;

import android.app.Activity;
import android.content.Intent;
import net.one97.paytm.auth.activity.AJRAuthActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AfGFIA {
    public static void aXYSYCVY(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("launchSignUp", false);
        intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_LAUNCH_SHOW_DIL, true);
        intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
        activity.startActivityForResult(intent, 233);
    }

    public static String eszJ2B0a() {
        return p497q7.SFMiYa.URL_TYPE_MAIN;
    }
}
