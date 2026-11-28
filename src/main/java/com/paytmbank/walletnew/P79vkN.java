package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class P79vkN extends AliKj1I {
    public Button fdmP9GD;
    public String gmzPK;
    public final String vo5p9AUA;
    public final Xz7dCg vskcqLTQ;
    public View xINpNt2d;
    public EditText zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            P79vkN.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            P79vkN.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnFocusChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            View view2 = P79vkN.this.xINpNt2d;
            if (view2 != null) {
                if (z10) {
                    view2.setBackgroundResource(VxC6IxVA.edit_view_divider_selected);
                } else {
                    view2.setBackgroundResource(VxC6IxVA.edit_view_divider);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            P79vkN.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ EditText njNibPNp;

        public RFQ3AA8(EditText editText) {
            this.njNibPNp = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) P79vkN.this.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.njNibPNp, 1);
                    P79vkN.this.getWindow().setSoftInputMode(20);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public P79vkN(Activity activity, String str, String str2, Xz7dCg xz7dCg) {
        super(activity);
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.vskcqLTQ = xz7dCg;
    }

    public final void aXYSYCVY(EditText editText) {
        editText.postDelayed(new RFQ3AA8(editText), 100L);
    }

    public final void dUI84() {
        TextView textView = (TextView) findViewById(IN53Wicu.txt_title);
        String str = this.vo5p9AUA;
        if (str != null) {
            textView.setText(str);
        }
        this.zYD7SXW6 = (EditText) findViewById(IN53Wicu.edit_promo_code);
        this.xINpNt2d = findViewById(IN53Wicu.promo_code_separator);
        this.zYD7SXW6.setOnFocusChangeListener(new MY3jR());
        Button button = (Button) findViewById(IN53Wicu.btn_apply);
        this.fdmP9GD = button;
        button.setOnClickListener(new AAnYcst());
        if (TextUtils.isEmpty(this.gmzPK)) {
            this.gmzPK = getContext().getResources().getString(KOcix7AQ.apply);
        }
        this.fdmP9GD.setText(this.gmzPK);
    }

    public void eLbhX59K(String str) {
        osx7Pl0E(str);
        rjljd6i();
    }

    public String eszJ2B0a() {
        EditText editText = this.zYD7SXW6;
        if (editText != null) {
            return editText.getText().toString();
        }
        return null;
    }

    public final void ivfTYNl() {
        TextView textView = (TextView) findViewById(IN53Wicu.txt_apply_error_msg);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
        }
    }

    public final void oZ7qYn() {
        String string = this.zYD7SXW6.getText().toString();
        if (TextUtils.isEmpty(string) || string.trim().length() <= 0) {
            osx7Pl0E(getContext().getResources().getString(KOcix7AQ.empty_promo_code));
            return;
        }
        if (!p497q7.Lx1jI.eGN7m5(getContext())) {
            q1ORKN();
            return;
        }
        this.fdmP9GD.setText(KOcix7AQ.applying);
        this.fdmP9GD.setEnabled(false);
        ivfTYNl();
        Xz7dCg xz7dCg = this.vskcqLTQ;
        if (xz7dCg != null) {
            xz7dCg.onApplyPromoCodeClick(string);
        }
        try {
            MkXy0K3.osx7Pl0E(Ac.RFQ3AA8.GTM_EVENT_WALLET_PROMO_CODE_ENTERED, Ac.RFQ3AA8.GTM_KEY_SCREEN_BOTTOM_NAV, Ac.RFQ3AA8.GTM_KEY_PROMO_CODE, string, getContext());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(UpCEL.ly_promocode_dialog);
        dUI84();
    }

    public final void osx7Pl0E(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextView textView = (TextView) findViewById(IN53Wicu.txt_apply_error_msg);
        textView.setVisibility(0);
        textView.setText(str);
    }

    public final void q1ORKN() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(getContext().getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(getContext().getResources().getString(KOcix7AQ.no_internet));
        builder.setPositiveButton(getContext().getResources().getString(KOcix7AQ.network_retry_yes), new LNd998w());
        builder.show();
    }

    public void qLLw0g() {
        aXYSYCVY(this.zYD7SXW6);
    }

    public final void rjljd6i() {
        String str;
        Button button = this.fdmP9GD;
        if (button == null || (str = this.gmzPK) == null) {
            return;
        }
        button.setText(str);
        this.fdmP9GD.setEnabled(true);
    }

    public void zDWsfFRp(String str, String str2) {
        ((LinearLayout) findViewById(IN53Wicu.lyt_apply_promo_code)).setVisibility(8);
        ((LinearLayout) findViewById(IN53Wicu.lyt_promo_code_applied)).setVisibility(0);
        if (!TextUtils.isEmpty(str)) {
            ((TextView) findViewById(IN53Wicu.txt_promo_code)).setText(str.toUpperCase());
        }
        if (!TextUtils.isEmpty(str2)) {
            ((TextView) findViewById(IN53Wicu.txt_promo_status)).setText(str2);
        }
        ((Button) findViewById(IN53Wicu.btn_ok)).setOnClickListener(new N1vNRFSd());
        p497q7.Lx1jI.zY0gbzI(getContext(), this.zYD7SXW6);
    }

    public void zPJpxWz() {
        this.zYD7SXW6.setText("");
        this.fdmP9GD.setEnabled(true);
        this.fdmP9GD.setText(this.gmzPK);
        ivfTYNl();
    }
}
