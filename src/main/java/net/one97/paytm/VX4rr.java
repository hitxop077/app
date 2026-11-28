package net.one97.paytm;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class VX4rr extends p166fc.MY3jR {
    public String ca3iT;
    public String dNE3s;
    public TextView fdmP9GD;
    public Button gmzPK;
    public String i2VlO;
    public String pz7TsV;
    public I8loLBkM vo5p9AUA;
    public TextView vskcqLTQ;
    public View xINpNt2d;
    public EditText zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VX4rr.this.zPJpxWz();
            VX4rr.this.dUI84(false);
            if (VX4rr.this.vo5p9AUA != null) {
                VX4rr.this.vo5p9AUA.wsnPLH(VX4rr.this.i2VlO);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VX4rr.this.rjljd6i();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                VX4rr.this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                VX4rr.this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VX4rr.this.dismiss();
        }
    }

    public VX4rr(Activity activity, String str, String str2, String str3, I8loLBkM i8loLBkM) {
        super(activity);
        this.pz7TsV = str;
        this.i2VlO = str2;
        this.vo5p9AUA = i8loLBkM;
        this.ca3iT = str3;
        if (activity != null) {
            this.zigsCJW = activity.getResources().getString(R.string.resend_otp);
        }
    }

    private void q1ORKN() {
        if (!TextUtils.isEmpty(this.pz7TsV)) {
            TextView textView = (TextView) findViewById(R.id.txt_msg);
            TextView textView2 = (TextView) findViewById(R.id.txt_title);
            this.dNE3s = getContext().getResources().getString(R.string.enter_OTP_old_text) + " " + p497q7.Lx1jI.k85yoboL(this.pz7TsV);
            textView.setText(this.pz7TsV);
            textView2.setText(this.dNE3s);
        }
        this.zYD7SXW6 = (EditText) findViewById(R.id.edit_otp);
        this.xINpNt2d = findViewById(R.id.otp_separator);
        this.zYD7SXW6.setOnFocusChangeListener(new MY3jR());
        TextView textView3 = (TextView) findViewById(R.id.txt_resend_otp);
        this.fdmP9GD = textView3;
        textView3.setOnClickListener(new AAnYcst());
        this.vskcqLTQ = (TextView) findViewById(R.id.txt_error_msg);
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new RFQ3AA8());
        Button button = (Button) findViewById(R.id.btn_verify);
        this.gmzPK = button;
        button.setText(getContext().getResources().getString(R.string.confirm));
        this.gmzPK.setOnClickListener(new LNd998w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rjljd6i() {
        String string = this.zYD7SXW6.getText().toString();
        if (TextUtils.isEmpty(string) || string.trim().length() <= 0) {
            uTIfLNK0(getContext().getResources().getString(R.string.enter_valid_otp));
            return;
        }
        oZ7qYn(false);
        zPJpxWz();
        qLLw0g();
        I8loLBkM i8loLBkM = this.vo5p9AUA;
        if (i8loLBkM != null) {
            i8loLBkM.xAepMXB(this.ca3iT, string, this.i2VlO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zPJpxWz() {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void dUI84(boolean z10) {
        String str;
        TextView textView = this.fdmP9GD;
        if (textView != null) {
            textView.setEnabled(z10);
            if (!z10 || (str = this.zigsCJW) == null) {
                this.fdmP9GD.setText(R.string.sending);
            } else {
                this.fdmP9GD.setText(str);
            }
        }
    }

    public void oZ7qYn(boolean z10) {
        Button button = this.gmzPK;
        if (button != null) {
            button.setEnabled(z10);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.lyt_mobile_otp_dialog);
        q1ORKN();
    }

    public void osx7Pl0E(String str) {
        this.i2VlO = str;
    }

    public void qLLw0g() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.zYD7SXW6.getWindowToken(), 0);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void uTIfLNK0(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.vskcqLTQ) == null) {
            return;
        }
        textView.setVisibility(0);
        this.vskcqLTQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.red));
        this.vskcqLTQ.setText(str);
    }

    public void uYRSwDm(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.vskcqLTQ) == null) {
            return;
        }
        textView.setVisibility(0);
        this.vskcqLTQ.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.green));
        this.vskcqLTQ.setText(str);
    }
}
