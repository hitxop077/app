package net.one97.paytm.utils;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SvaBAkIt {
    public static WeakReference eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ AppCompatActivity njNibPNp;

        public AAnYcst(AppCompatActivity appCompatActivity) {
            this.njNibPNp = appCompatActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SvaBAkIt.ivfTYNl(this.njNibPNp);
            try {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.android.chrome")));
            } catch (ActivityNotFoundException unused) {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.android.chrome")));
            }
            ((p333kq.LNd998w) SvaBAkIt.eszJ2B0a.get()).dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ AppCompatActivity njNibPNp;

        public MY3jR(AppCompatActivity appCompatActivity) {
            this.njNibPNp = appCompatActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SvaBAkIt.ivfTYNl(this.njNibPNp);
            try {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.webview")));
            } catch (ActivityNotFoundException unused) {
                this.njNibPNp.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.webview")));
            }
            try {
                ((p333kq.LNd998w) SvaBAkIt.eszJ2B0a.get()).dismiss();
            } catch (IllegalStateException e10) {
                e10.getMessage();
            }
        }
    }

    public static void eLbhX59K(AppCompatActivity appCompatActivity) {
        if (appCompatActivity != null) {
            try {
                if (p497q7.Lx1jI.wzitIAJ8() != 21 && p497q7.Lx1jI.wzitIAJ8() != 22 && p497q7.Lx1jI.wzitIAJ8() != 23) {
                    if (p497q7.Lx1jI.wzitIAJ8() > 23) {
                        String str = appCompatActivity.getPackageManager().getPackageInfo("com.android.chrome", 0).versionName;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        if (str.equals("54.0.2840.85") || str.equals("54.0.2840.68") || str.equals("53.0.2785.124") || str.equals("52.0.2743.98")) {
                            eszJ2B0a = new WeakReference(new p333kq.LNd998w(appCompatActivity.getString(R.string.chrome_webview_error), appCompatActivity.getString(R.string.chrome_webview_error_btn), R.drawable.pending_themed, new AAnYcst(appCompatActivity)));
                            zDWsfFRp(appCompatActivity);
                            ((p333kq.LNd998w) eszJ2B0a.get()).show(appCompatActivity.getSupportFragmentManager(), "dialog");
                            return;
                        }
                        return;
                    }
                    return;
                }
                String str2 = appCompatActivity.getPackageManager().getPackageInfo("com.google.android.webview", 0).versionName;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                if (str2.equals("54.0.2840.85") || str2.equals("54.0.2840.68") || str2.equals("53.0.2785.124") || str2.equals("51.0.2704.81")) {
                    p333kq.LNd998w lNd998w = new p333kq.LNd998w(appCompatActivity.getString(R.string.webview_error), appCompatActivity.getString(R.string.webview_error_btn), R.drawable.pending_themed, new MY3jR(appCompatActivity));
                    eszJ2B0a = new WeakReference(lNd998w);
                    zDWsfFRp(appCompatActivity);
                    androidx.fragment.app.UvR31Td uvR31TdRtsRj = appCompatActivity.getSupportFragmentManager().rtsRj();
                    uvR31TdRtsRj.ivfTYNl(lNd998w, "dialog");
                    uvR31TdRtsRj.qLLw0g();
                }
            } catch (PackageManager.NameNotFoundException | Exception unused) {
            }
        }
    }

    public static void ivfTYNl(Context context) {
        try {
            HashMap map = new HashMap();
            map.put("webview_popup_user_action", Ac.RFQ3AA8.GTM_EVENT_CLICKED);
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.WEB_VIEW_GTM_EVENT, map, context);
        } catch (Exception unused) {
        }
    }

    public static void zDWsfFRp(Context context) {
        try {
            HashMap map = new HashMap();
            map.put("webview_popup_user_action", "seen");
            net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.WEB_VIEW_GTM_EVENT, map, context);
        } catch (Exception unused) {
        }
    }
}
