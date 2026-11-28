package com.paytmbank.walletnew;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class FeF6us extends UN5kb implements View.OnClickListener {
    public String dNE3s;
    public TextView fdmP9GD;
    public Button gmzPK;
    public String i2VlO;
    public String pz7TsV;
    public H4Rr41 vo5p9AUA;
    public TextView vskcqLTQ;
    public View xINpNt2d;
    public EditText zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                FeF6us.this.xINpNt2d.setBackgroundResource(VxC6IxVA.p2b_edit_view_divider_selected);
            } else {
                FeF6us.this.xINpNt2d.setBackgroundResource(VxC6IxVA.p2b_edit_view_divider);
            }
        }
    }

    public FeF6us(Activity activity, String str, String str2, String str3, H4Rr41 h4Rr41) {
        super(activity);
        this.pz7TsV = str;
        this.dNE3s = str2;
        this.i2VlO = str3;
        this.vo5p9AUA = h4Rr41;
        if (activity != null) {
            this.zigsCJW = activity.getResources().getString(KOcix7AQ.p2b_resend_otp);
        }
    }

    public void aXYSYCVY(String str) {
        EditText editText;
        if (str == null || (editText = this.zYD7SXW6) == null) {
            return;
        }
        editText.setText(str);
    }

    public final void dUI84() {
        if (!TextUtils.isEmpty(this.pz7TsV)) {
            ((TextView) findViewById(IN53Wicu.txt_title)).setText(this.pz7TsV);
        }
        if (!TextUtils.isEmpty(this.dNE3s)) {
            ((TextView) findViewById(IN53Wicu.txt_msg)).setText(this.dNE3s);
        }
        this.zYD7SXW6 = (EditText) findViewById(IN53Wicu.edit_otp);
        this.xINpNt2d = findViewById(IN53Wicu.otp_separator);
        this.zYD7SXW6.setOnFocusChangeListener(new MY3jR());
        TextView textView = (TextView) findViewById(IN53Wicu.txt_resend_otp);
        this.fdmP9GD = textView;
        textView.setOnClickListener(this);
        this.vskcqLTQ = (TextView) findViewById(IN53Wicu.txt_error_msg);
        ((Button) findViewById(IN53Wicu.btn_cancel)).setOnClickListener(this);
        Button button = (Button) findViewById(IN53Wicu.btn_verify);
        this.gmzPK = button;
        button.setOnClickListener(this);
    }

    public void eLbhX59K(boolean z10) {
        String str;
        TextView textView = this.fdmP9GD;
        if (textView != null) {
            textView.setEnabled(z10);
            if (!z10 || (str = this.zigsCJW) == null) {
                this.fdmP9GD.setText(KOcix7AQ.p2b_sending);
            } else {
                this.fdmP9GD.setText(str);
            }
        }
    }

    public final void eszJ2B0a() {
        String string = this.zYD7SXW6.getText().toString();
        if (TextUtils.isEmpty(string) || string.trim().length() <= 0) {
            ivfTYNl(getContext().getResources().getString(KOcix7AQ.p2b_enter_valid_otp));
            return;
        }
        osx7Pl0E(false);
        zDWsfFRp();
        H4Rr41 h4Rr41 = this.vo5p9AUA;
        if (h4Rr41 != null) {
            h4Rr41.onOtpEntered(string, this.i2VlO);
        }
    }

    public void ivfTYNl(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.vskcqLTQ) == null) {
            return;
        }
        textView.setVisibility(0);
        this.vskcqLTQ.setText(str);
    }

    public void oZ7qYn() {
        try {
            TextView textView = this.fdmP9GD;
            if (textView != null) {
                textView.setEnabled(false);
                this.fdmP9GD.setText(KOcix7AQ.p2b_otp_sent);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == IN53Wicu.txt_resend_otp) {
            eLbhX59K(false);
            H4Rr41 h4Rr41 = this.vo5p9AUA;
            if (h4Rr41 != null) {
                h4Rr41.onResendOtpClicked(this.i2VlO);
                return;
            }
            return;
        }
        if (id2 == IN53Wicu.btn_cancel) {
            dismiss();
        } else if (id2 == IN53Wicu.btn_verify) {
            eszJ2B0a();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(UpCEL.p2b_dialog_enter_otp);
        dUI84();
    }

    public void osx7Pl0E(boolean z10) {
        Button button = this.gmzPK;
        if (button != null) {
            button.setEnabled(z10);
            if (getContext() != null) {
                if (z10) {
                    this.gmzPK.setText(getContext().getResources().getString(KOcix7AQ.p2b_verify));
                } else {
                    this.gmzPK.setText(getContext().getResources().getString(KOcix7AQ.p2b_verifying));
                }
            }
        }
    }

    public final void zDWsfFRp() {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }
}
