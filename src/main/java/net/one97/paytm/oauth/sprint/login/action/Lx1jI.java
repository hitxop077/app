package net.one97.paytm.oauth.sprint.login.action;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OauthWebViewActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public final void aXYSYCVY(FragmentActivity activity, String title) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        eszJ2B0a(activity, title, p261ig.LNd998w.bsO5Vo().zPJpxWz());
    }

    public final void eLbhX59K(FragmentActivity activity, String title) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        eszJ2B0a(activity, title, ivfTYNl());
    }

    public final void eszJ2B0a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) OauthWebViewActivity.class);
        intent.putExtra("webview_url", str2);
        intent.putExtra("webview_title", str);
        context.startActivity(intent);
    }

    public final String ivfTYNl() {
        String strOZ7qYn = OauthModule.q1ORKN().oZ7qYn();
        return TextUtils.isEmpty(strOZ7qYn) ? p261ig.LNd998w.bsO5Vo().cn2fu() : strOZ7qYn;
    }

    public final String osx7Pl0E() {
        String strZPJpxWz = OauthModule.q1ORKN().zPJpxWz();
        return TextUtils.isEmpty(strZPJpxWz) ? p261ig.LNd998w.bsO5Vo().oG3PNj() : strZPJpxWz;
    }

    public final void zDWsfFRp(FragmentActivity activity, String title) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        eszJ2B0a(activity, title, osx7Pl0E());
    }
}
