package com.paytm.network.activity;

import W5.LNd998w;
import W5.N1vNRFSd;
import W5.RFQ3AA8;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AJRCommonNetworkDialogActivity extends Activity implements View.OnClickListener {
    private boolean isDDEFound = false;
    private TextView mBtnNegative;
    private Button mBtnPositive;
    private String mDisplayErrorContent;
    private TextView mMessage;
    private String mMessageText;
    private String mNegativeButtonText;
    private String mPositiveButtonText;
    private boolean mShouldDisplayTitle;
    private TextView mTitle;
    private String mTitleText;
    private String mVerticalEmailId;
    private String mVerticalErrorCode;
    private String mVerticalUrl;

    private void getDataFromBundle(Intent intent) {
        if (intent != null) {
            this.mDisplayErrorContent = intent.getStringExtra("display_error_content");
            this.mTitleText = intent.getStringExtra("alert_title");
            this.mPositiveButtonText = intent.getStringExtra("positive-button-text");
            this.mNegativeButtonText = intent.getStringExtra("negative-button-text");
            this.mVerticalErrorCode = intent.getStringExtra("vertical_error_code");
            this.mVerticalEmailId = intent.getStringExtra("vertical_email_id");
            this.mVerticalUrl = intent.getStringExtra("vertical_url");
            this.isDDEFound = intent.getBooleanExtra("dde_found", false);
            this.mMessageText = intent.getStringExtra("alert_message");
            this.mShouldDisplayTitle = intent.getBooleanExtra("should-display-title", false);
        }
    }

    private String getMailBody() {
        String str;
        try {
            str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            str = null;
        }
        String str2 = str;
        return getString(N1vNRFSd.error_reporting_mail_body, Build.MANUFACTURER, Build.MODEL, Build.VERSION.RELEASE, str2, this.mVerticalUrl, this.mVerticalErrorCode, this.mDisplayErrorContent);
    }

    private void initComponents() {
        hideTitle(this.mShouldDisplayTitle);
        setTitle(this.mTitleText);
        setMessage(this.mMessageText);
        setButton();
        setFinishOnTouchOutside(false);
    }

    public void hideTitle(boolean z10) {
        if (z10) {
            this.mTitle.setVisibility(0);
        } else {
            this.mTitle.setVisibility(8);
        }
    }

    public void initViews() {
        this.mBtnPositive = (Button) findViewById(RFQ3AA8.w_custom_dialog_btn_positive);
        this.mBtnNegative = (TextView) findViewById(RFQ3AA8.w_custom_dialog_btn_negative);
        this.mTitle = (TextView) findViewById(RFQ3AA8.w_custom_dialog_title);
        this.mMessage = (TextView) findViewById(RFQ3AA8.w_custom_dialog_message);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(LNd998w.w_custom_dialog);
        getWindow().setLayout(-1, -2);
        initViews();
        getDataFromBundle(getIntent());
        initComponents();
    }

    public void sendErrorMail() {
        String mailBody = getMailBody();
        Intent intent = new Intent("android.intent.action.SEND");
        String str = this.mVerticalEmailId;
        if (str == null) {
            str = "error@paytm.com";
        }
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        intent.putExtra("android.intent.extra.SUBJECT", "Something went wrong");
        intent.putExtra("android.intent.extra.TEXT", mailBody);
        intent.setType(SFMiYa.EMAIL_TYPE_FOR_INTENT);
        startActivity(Intent.createChooser(intent, "Select Email Sending App :"));
    }

    public void setButton() {
        this.mBtnPositive.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.network.activity.AJRCommonNetworkDialogActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AJRCommonNetworkDialogActivity aJRCommonNetworkDialogActivity = AJRCommonNetworkDialogActivity.this;
                boolean z10 = aJRCommonNetworkDialogActivity.isDDEFound;
                if (z10 && z10) {
                    aJRCommonNetworkDialogActivity.sendErrorMail();
                }
                AJRCommonNetworkDialogActivity.this.finish();
            }
        });
        if (!TextUtils.isEmpty(this.mPositiveButtonText)) {
            this.mBtnPositive.setText(this.mPositiveButtonText);
        } else if (!TextUtils.isEmpty(this.mNegativeButtonText)) {
            this.mBtnNegative.setText(this.mNegativeButtonText);
        }
        if (TextUtils.isEmpty(this.mPositiveButtonText) && TextUtils.isEmpty(this.mNegativeButtonText)) {
            this.mBtnPositive.setText(getString(N1vNRFSd.f474ok));
            this.mBtnNegative.setVisibility(8);
        }
    }

    public void setMessage(CharSequence charSequence) {
        this.mMessage.setText(charSequence);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTitle.setText(getString(N1vNRFSd.alert));
        } else {
            this.mTitle.setText(charSequence);
        }
    }
}
