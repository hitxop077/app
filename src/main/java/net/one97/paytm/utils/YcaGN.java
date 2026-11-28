package net.one97.paytm.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.LauncherActivity;
import net.one97.paytm.landingpage.activity.AJRMainActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class YcaGN {
    public static final YcaGN eszJ2B0a = new YcaGN();
    public static final String aXYSYCVY = YcaGN.class.getSimpleName();

    public final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageName() + ".landingpage.activity.AJRMainActivity";
    }

    public final Intent eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                intent = packageManager.getLaunchIntentForPackage(context.getPackageName());
            }
        } catch (Exception e10) {
            e10.toString();
        }
        if (intent == null) {
            intent = new Intent(context, (Class<?>) AJRMainActivity.class);
        }
        intent.addFlags(603979776);
        intent.toString();
        return intent;
    }

    public final Intent eszJ2B0a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Objects.toString(intent);
        Intent intentELbhX59K = eLbhX59K(context);
        intentELbhX59K.addFlags(intent.getFlags());
        intentELbhX59K.setData(intent.getData());
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intentELbhX59K.putExtras(extras);
        }
        return intentELbhX59K;
    }

    public final Intent zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) LauncherActivity.class);
        intent.addFlags(603979776);
        intent.toString();
        return intent;
    }
}
