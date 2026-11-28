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
public class AL02fFI extends p166fc.MY3jR {
    public String dNE3s;
    public TextView fdmP9GD;
    public Button gmzPK;
    public String i2VlO;
    public String pz7TsV;
    public EzDLb vo5p9AUA;
    public TextView vskcqLTQ;
    public View xINpNt2d;
    public EditText zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AL02fFI.this.osx7Pl0E(false);
            if (AL02fFI.this.vo5p9AUA != null) {
                AL02fFI.this.vo5p9AUA.rOicYIrx(AL02fFI.this.dNE3s);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AL02fFI.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                AL02fFI.this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                AL02fFI.this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AL02fFI.this.dismiss();
            AL02fFI.this.vo5p9AUA.jAM6dcNA();
        }
    }

    public AL02fFI(Activity activity, String str, String str2, EzDLb ezDLb) {
        super(activity);
        this.pz7TsV = str;
        this.dNE3s = str2;
        this.vo5p9AUA = ezDLb;
        if (activity != null) {
            this.i2VlO = activity.getResources().getString(R.string.resend_otp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oZ7qYn() {
        String string = this.zYD7SXW6.getText().toString();
        if (TextUtils.isEmpty(string) || string.trim().length() <= 0) {
            uTIfLNK0(getContext().getResources().getString(R.string.enter_valid_otp));
            return;
        }
        dUI84(false);
        rjljd6i();
        zPJpxWz();
        EzDLb ezDLb = this.vo5p9AUA;
        if (ezDLb != null) {
            ezDLb.gA0EO(string, this.dNE3s);
        }
    }

    private void qLLw0g() {
        if (!TextUtils.isEmpty(this.pz7TsV)) {
            ((TextView) findViewById(R.id.txt_msg)).setText(this.pz7TsV);
        }
        this.zYD7SXW6 = (EditText) findViewById(R.id.edit_otp);
        this.xINpNt2d = findViewById(R.id.otp_separator);
        this.zYD7SXW6.setOnFocusChangeListener(new MY3jR());
        TextView textView = (TextView) findViewById(R.id.txt_resend_otp);
        this.fdmP9GD = textView;
        textView.setOnClickListener(new AAnYcst());
        this.vskcqLTQ = (TextView) findViewById(R.id.txt_error_msg);
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new RFQ3AA8());
        Button button = (Button) findViewById(R.id.btn_verify);
        this.gmzPK = button;
        button.setText(getContext().getResources().getString(R.string.confirm));
        this.gmzPK.setOnClickListener(new LNd998w());
    }

    private void rjljd6i() {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void dUI84(boolean z10) {
        Button button = this.gmzPK;
        if (button != null) {
            button.setEnabled(z10);
        }
    }

    public void ivfTYNl(String str) {
        this.dNE3s = str;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.lyt_mobile_otp_dialog);
        qLLw0g();
    }

    public void osx7Pl0E(boolean z10) {
        String str;
        TextView textView = this.fdmP9GD;
        if (textView != null) {
            textView.setEnabled(z10);
            if (!z10 || (str = this.i2VlO) == null) {
                this.fdmP9GD.setText(R.string.sending);
            } else {
                this.fdmP9GD.setText(str);
            }
        }
    }

    public void q1ORKN(String str) {
        EditText editText;
        if (str == null || (editText = this.zYD7SXW6) == null) {
            return;
        }
        editText.setText(str);
    }

    public void uTIfLNK0(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.vskcqLTQ) == null) {
            return;
        }
        textView.setVisibility(0);
        this.vskcqLTQ.setText(str);
    }

    public void zPJpxWz() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.zYD7SXW6.getWindowToken(), 0);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }
}
