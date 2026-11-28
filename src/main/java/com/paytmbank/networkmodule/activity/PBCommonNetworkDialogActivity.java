package com.paytmbank.networkmodule.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.paytmbank.networkmodule.IMpOqqn;
import com.paytmbank.networkmodule.LksRT6;
import com.paytmbank.networkmodule.RkdvoZ;
import p468p8.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PBCommonNetworkDialogActivity extends Activity implements View.OnClickListener {
    public String bBHqyf;
    public boolean ca3iT = false;
    public String dNE3s;
    public String fdmP9GD;
    public TextView gmzPK;
    public String i2VlO;
    public Button njNibPNp;
    public String pz7TsV;
    public TextView vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public boolean xnFvJEz;
    public TextView zYD7SXW6;
    public String zigsCJW;

    public final void eszJ2B0a() {
        String str;
        try {
            str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            str = null;
        }
        String str2 = str;
        String string = getString(IMpOqqn.error_reporting_mail_body, Build.MANUFACTURER, Build.MODEL, Build.VERSION.RELEASE, str2, this.dNE3s, this.pz7TsV, this.bBHqyf);
        Intent intent = new Intent("android.intent.action.SEND");
        String str3 = this.vskcqLTQ;
        if (str3 == null) {
            str3 = "error@paytmbank.com";
        }
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str3});
        intent.putExtra("android.intent.extra.SUBJECT", "Something went wrong");
        intent.putExtra("android.intent.extra.TEXT", string);
        intent.setType(SFMiYa.EMAIL_TYPE_FOR_INTENT);
        startActivity(Intent.createChooser(intent, "Select Email Sending App :"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(RkdvoZ.w_custom_dialog);
        getWindow().setLayout(-1, -2);
        this.njNibPNp = (Button) findViewById(LksRT6.w_custom_dialog_btn_positive);
        this.vo5p9AUA = (TextView) findViewById(LksRT6.w_custom_dialog_btn_negative);
        this.gmzPK = (TextView) findViewById(LksRT6.w_custom_dialog_title);
        this.zYD7SXW6 = (TextView) findViewById(LksRT6.w_custom_dialog_message);
        Intent intent = getIntent();
        if (intent != null) {
            this.bBHqyf = intent.getStringExtra("display_error_content");
            this.i2VlO = intent.getStringExtra("alert_title");
            this.xINpNt2d = intent.getStringExtra("positive-button-text");
            this.fdmP9GD = intent.getStringExtra("negative-button-text");
            this.pz7TsV = intent.getStringExtra("vertical_error_code");
            this.vskcqLTQ = intent.getStringExtra("vertical_email_id");
            this.dNE3s = intent.getStringExtra("vertical_url");
            this.ca3iT = intent.getBooleanExtra("dde_found", false);
            this.zigsCJW = intent.getStringExtra("alert_message");
            this.xnFvJEz = intent.getBooleanExtra("should-display-title", false);
        }
        if (this.xnFvJEz) {
            this.gmzPK.setVisibility(0);
        } else {
            this.gmzPK.setVisibility(8);
        }
        setTitle(this.i2VlO);
        this.zYD7SXW6.setText(this.zigsCJW);
        this.njNibPNp.setOnClickListener(new MY3jR(this));
        if (!TextUtils.isEmpty(this.xINpNt2d)) {
            this.njNibPNp.setText(this.xINpNt2d);
        } else if (!TextUtils.isEmpty(this.fdmP9GD)) {
            this.vo5p9AUA.setText(this.fdmP9GD);
        }
        if (TextUtils.isEmpty(this.xINpNt2d) && TextUtils.isEmpty(this.fdmP9GD)) {
            this.njNibPNp.setText(getString(IMpOqqn.f1899ok));
            this.vo5p9AUA.setVisibility(8);
        }
        setFinishOnTouchOutside(false);
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.gmzPK.setText(getString(IMpOqqn.alert));
        } else {
            this.gmzPK.setText(charSequence);
        }
    }
}
