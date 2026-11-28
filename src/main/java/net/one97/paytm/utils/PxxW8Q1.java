package net.one97.paytm.utils;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class PxxW8Q1 {
    public static ProgressDialog eszJ2B0a;

    public static void aXYSYCVY(Context context) {
        ProgressDialog progressDialog;
        if (((Activity) context).isDestroyed() || (progressDialog = eszJ2B0a) == null || !progressDialog.isShowing()) {
            return;
        }
        eszJ2B0a.dismiss();
        eszJ2B0a = null;
    }

    public static void eLbhX59K(Context context, String str) {
        if (context == null) {
            return;
        }
        ProgressDialog progressDialog = eszJ2B0a;
        if (progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            eszJ2B0a = progressDialog2;
            try {
                progressDialog2.setProgressStyle(0);
                eszJ2B0a.setMessage(str);
                eszJ2B0a.setCancelable(false);
                eszJ2B0a.setCanceledOnTouchOutside(false);
                eszJ2B0a.show();
            } catch (IllegalArgumentException e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception unused) {
            }
        }
    }

    public static Intent eszJ2B0a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        return intent;
    }
}
