package com.paytmbank.walletnew;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import com.paytmbank.walletnew.passbook.PassbookHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PIpdEzP extends CWlPQz9u {
    public EditText gmzPK;
    public Y1YjOjK6 vo5p9AUA;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PIpdEzP pIpdEzP = PIpdEzP.this;
            pIpdEzP.eszJ2B0a(pIpdEzP.gmzPK);
            PIpdEzP pIpdEzP2 = PIpdEzP.this;
            Y1YjOjK6 y1YjOjK6 = pIpdEzP2.vo5p9AUA;
            if (y1YjOjK6 != null) {
                y1YjOjK6.a(pIpdEzP2.gmzPK.getText().toString());
            }
            PIpdEzP.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PIpdEzP pIpdEzP = PIpdEzP.this;
            pIpdEzP.eszJ2B0a(pIpdEzP.gmzPK);
            PIpdEzP.this.dismiss();
        }
    }

    public PIpdEzP(Activity activity, String str, Y1YjOjK6 y1YjOjK6) {
        super(activity);
        this.vo5p9AUA = y1YjOjK6;
        this.zYD7SXW6 = str;
    }

    public final void eszJ2B0a(EditText editText) {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(UpCEL.wallet_pass_lyt_prompt_amt_dialog);
        this.gmzPK = (EditText) findViewById(IN53Wicu.edit_amount);
        try {
            String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("max_digit_paytmcash");
            int i10 = !TextUtils.isEmpty(stringFromGTM) ? Integer.parseInt(stringFromGTM) : 0;
            if (i10 <= 0) {
                i10 = 5;
            }
            this.gmzPK.setFilters(new InputFilter[]{new CzMj7lJ(i10, 2)});
            this.gmzPK.requestFocus();
            String str = this.zYD7SXW6;
            if (str != null) {
                this.gmzPK.setText(str);
            }
        } catch (Exception unused) {
        }
        ((Button) findViewById(IN53Wicu.btn_left)).setOnClickListener(new MY3jR());
        ((Button) findViewById(IN53Wicu.btn_right)).setOnClickListener(new AAnYcst());
    }
}
