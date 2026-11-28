package net.one97.paytm.nativesdk.common.view.activity;

import aedbszp.MY3jR;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BaseActivity extends ThemedPaytmActivity {
    private static final String TAG = "BaseActivity";
    private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.common.view.activity.BaseActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (BaseActivity.this.getShouldKillActivity()) {
                HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, SDKConstants.HE_KILL_BROADCAST, SDKConstants.EventType.LocalLog);
                LogUtility.d(getClass().getSimpleName(), "Activity Kill Broadcast Received");
                String stringExtra = (intent == null || !intent.hasExtra(SDKConstants.SAVE_ACTIVITY)) ? "" : intent.getStringExtra(SDKConstants.SAVE_ACTIVITY);
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = "none";
                }
                BaseActivity.this.saveActivityFromFinish(stringExtra);
                BaseActivity.this.finish();
            }
        }
    };
    private ProgressDialog progressDialog;
    private String tagName;

    public abstract String getChildClassName();

    public void hideKeyboard() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (inputMethodManager == null || getCurrentFocus() == null || getCurrentFocus().getWindowToken() == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            finish();
        }
        SdkThemeUtils.applyStatusBar(this);
        screenRecordingCheck();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        MY3jR.aXYSYCVY(getApplicationContext()).osx7Pl0E(this.mMessageReceiver);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        hideKeyboard();
        MY3jR.aXYSYCVY(getApplicationContext()).eLbhX59K(this.mMessageReceiver, new IntentFilter("kill"));
    }

    public abstract void saveActivityFromFinish(String str);

    public void screenRecordingCheck() {
        if (PaytmSDK.isRecordingDisable()) {
            getWindow().setFlags(8192, 8192);
        }
    }

    /* JADX INFO: renamed from: shouldKillActivity */
    public abstract boolean getShouldKillActivity();

    public void showProgressDialog(boolean z10) {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            hideKeyboard();
            this.progressDialog = DialogUtility.showProgressDialog(this, getString(R.string.pg_please_wait_progress_msg), z10);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            SdkThemeUtils.applyStatusBar(this);
        }
    }

    public void resultFromActivity(int i10, int i11, Intent intent) {
    }
}
