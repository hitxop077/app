package com.travel.train;

import L9.LNd998w;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.utils.SFMiYa;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.Lx1jI;
import ssvz6b3.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CJRTrainBaseActivity extends PaytmActivity implements DialogInterface.OnCancelListener {
    private ProgressDialog mProgressDialog;
    protected String prevScreenName;
    protected Long startTime;
    private final String LOG_TAG = "CJRTrainBaseActivity";
    protected String screenName = "";

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        LNd998w lNd998wEszJ2B0a = SFMiYa.eszJ2B0a();
        if (lNd998wEszJ2B0a != null) {
            context = lNd998wEszJ2B0a.attachBaseContext(context);
        }
        super.attachBaseContext(context);
        SFMiYa.eLbhX59K(this);
        MY3jR.aXYSYCVY(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        SFMiYa.eLbhX59K(this);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        removeProgressDialog();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("train_prev_screen_name")) {
            this.prevScreenName = extras.getString("train_prev_screen_name");
        }
        this.startTime = Long.valueOf(System.currentTimeMillis());
        this.screenName = "";
        SFMiYa.eLbhX59K(this);
        MY3jR.aXYSYCVY(this);
    }

    public void removeProgressDialog() {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        try {
            ProgressDialog progressDialog = this.mProgressDialog;
            if (progressDialog == null || !progressDialog.isShowing() || isFinishing()) {
                return;
            }
            this.mProgressDialog.dismiss();
            this.mProgressDialog = null;
        } catch (Exception unused) {
        }
    }

    public void sendScreenLoadTimeEvent(String str, String str2, String str3, boolean z10) {
        z4RQA(str, str2, "pageloadtime", z10 ? "success" : "failure", str3);
    }

    public void sendScreenTimeSpentEvent(String str, String str2, String str3, String str4) {
        z4RQA(str, str2, "pagetime", str3, str4);
    }

    public void showProgressDialog(Context context, String str) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            this.mProgressDialog = progressDialog2;
            try {
                progressDialog2.setProgressStyle(0);
                this.mProgressDialog.setMessage(str);
                this.mProgressDialog.setCancelable(false);
                this.mProgressDialog.setCanceledOnTouchOutside(false);
                this.mProgressDialog.show();
            } catch (IllegalArgumentException e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void z4RQA(String str, String str2, String str3, String str4, String str5) {
        try {
            CJRTrainUtils.ceTXybVl(str, str4, String.format("%.4f", Float.valueOf(CJRTrainUtils.jAM6dcNA(this.startTime.longValue()))), str5, null, null, null, str3, str2, this, null);
        } catch (Exception unused) {
        }
    }
}
