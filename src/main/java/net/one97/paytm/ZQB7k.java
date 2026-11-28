package net.one97.paytm;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZQB7k extends p166fc.MY3jR {
    public String dNE3s;
    public View fdmP9GD;
    public ANdw3bYe gmzPK;
    public String i2VlO;
    public TextView pz7TsV;
    public final String vo5p9AUA;
    public TextView vskcqLTQ;
    public EditText xINpNt2d;
    public Button zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZQB7k.this.osx7Pl0E(false);
            if (ZQB7k.this.gmzPK != null) {
                ZQB7k.this.gmzPK.zlPyDfl();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZQB7k.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                ZQB7k.this.fdmP9GD.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                ZQB7k.this.fdmP9GD.setBackgroundResource(R.drawable.edit_view_divider);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ZQB7k.this.vskcqLTQ.setEnabled(true);
            ZQB7k.this.vskcqLTQ.setText(ZQB7k.this.zigsCJW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZQB7k.this.dismiss();
            ZQB7k.this.gmzPK.jAM6dcNA();
        }
    }

    public ZQB7k(Activity activity, String str, String str2, ANdw3bYe aNdw3bYe) {
        super(activity);
        this.vo5p9AUA = "CJRForgetPasswordOtpDialog";
        this.dNE3s = str;
        this.i2VlO = str2;
        this.gmzPK = aNdw3bYe;
        if (activity != null) {
            this.zigsCJW = activity.getResources().getString(R.string.resend_otp);
        }
    }

    public void dUI84(boolean z10) {
        Button button = this.zYD7SXW6;
        if (button != null) {
            button.setEnabled(z10);
        }
    }

    public final void oZ7qYn() {
        String string = this.xINpNt2d.getText().toString();
        if (TextUtils.isEmpty(string) || string.trim().length() <= 0) {
            uTIfLNK0(getContext().getResources().getString(R.string.enter_valid_otp));
            return;
        }
        rjljd6i();
        zPJpxWz();
        ANdw3bYe aNdw3bYe = this.gmzPK;
        if (aNdw3bYe != null) {
            aNdw3bYe.gA0EO(string, this.i2VlO);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.lyt_mobile_otp_dialog);
        qLLw0g();
    }

    public void osx7Pl0E(boolean z10) {
        try {
            TextView textView = this.vskcqLTQ;
            if (textView != null) {
                textView.setEnabled(false);
                this.vskcqLTQ.setText(R.string.sending);
                new Handler().postDelayed(new N1vNRFSd(), p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void q1ORKN(String str) {
        EditText editText;
        if (str == null || (editText = this.xINpNt2d) == null) {
            return;
        }
        editText.setText(str);
    }

    public final void qLLw0g() {
        if (!TextUtils.isEmpty(this.dNE3s)) {
            ((TextView) findViewById(R.id.txt_msg)).setText(this.dNE3s);
        }
        this.xINpNt2d = (EditText) findViewById(R.id.edit_otp);
        this.fdmP9GD = findViewById(R.id.otp_separator);
        this.xINpNt2d.setOnFocusChangeListener(new MY3jR());
        TextView textView = (TextView) findViewById(R.id.txt_resend_otp);
        this.vskcqLTQ = textView;
        textView.setOnClickListener(new AAnYcst());
        this.pz7TsV = (TextView) findViewById(R.id.txt_error_msg);
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new RFQ3AA8());
        Button button = (Button) findViewById(R.id.btn_verify);
        this.zYD7SXW6 = button;
        button.setText(getContext().getResources().getString(R.string.confirm));
        this.zYD7SXW6.setOnClickListener(new LNd998w());
    }

    public final void rjljd6i() {
        TextView textView = this.pz7TsV;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void uTIfLNK0(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.pz7TsV) == null) {
            return;
        }
        textView.setVisibility(0);
        this.pz7TsV.setText(str);
    }

    public void zPJpxWz() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.xINpNt2d.getWindowToken(), 0);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }
}
