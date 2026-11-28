package G8;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.paytmbank.bankCommon.utils.PinEntryView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PI2oT3rO extends ANa7XE implements View.OnClickListener, PinEntryView.RFQ3AA8 {
    public boolean fdmP9GD = false;
    public MY3jR gmzPK;
    public Context njNibPNp;
    public PinEntryView vo5p9AUA;
    public CheckBox xINpNt2d;
    public View zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(boolean z10);

        void e();

        void k3b39g5(String str, PI2oT3rO pI2oT3rO);
    }

    public void a(View view) {
        TextView textView;
        if (view == null) {
            return;
        }
        PinEntryView pinEntryView = (PinEntryView) view.findViewById(O0DWnU.otpView);
        this.vo5p9AUA = pinEntryView;
        pinEntryView.setOnPinEnteredListener(this);
        this.zYD7SXW6 = view.findViewById(O0DWnU.payment_bank_set_passcode_btn_back);
        CheckBox checkBox = (CheckBox) view.findViewById(O0DWnU.payment_bank_set_passcode_img_show_hide);
        this.xINpNt2d = checkBox;
        checkBox.setOnClickListener(this);
        this.zYD7SXW6.setOnClickListener(this);
        this.vo5p9AUA.requestFocus();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("extraForgotPasscode") || (textView = (TextView) view.findViewById(O0DWnU.tv_forgot_passcode)) == null) {
            return;
        }
        textView.setText(arguments.getString("extraForgotPasscode"));
    }

    public void b() {
        this.vo5p9AUA.setText("");
        this.vo5p9AUA.requestFocus();
        this.fdmP9GD = false;
        d();
        ((InputMethodManager) this.njNibPNp.getSystemService("input_method")).showSoftInput(this.vo5p9AUA.getEditText(), 1);
    }

    public final void c() {
        this.vo5p9AUA.setText("");
        this.vo5p9AUA.requestFocus();
    }

    public final void d() {
        this.vo5p9AUA.setDigitBackground(this.fdmP9GD ? UjGBKKw.bank_open_passcode_error_color_ffefef : UjGBKKw.bank_open_prv_passcode_color);
    }

    public void ekiPo(MY3jR mY3jR) {
        this.gmzPK = mY3jR;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.njNibPNp = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.zYD7SXW6) {
            MY3jR mY3jR = this.gmzPK;
            if (mY3jR != null) {
                mY3jR.e();
                return;
            }
            return;
        }
        CheckBox checkBox = this.xINpNt2d;
        if (view == checkBox) {
            if (checkBox.isChecked()) {
                this.xINpNt2d.setContentDescription(getString(YcaGN.pb_acc_opening_accessibility_show_passcode));
                this.vo5p9AUA.setMask(null);
                PinEntryView pinEntryView = this.vo5p9AUA;
                pinEntryView.setText(pinEntryView.getText().toString());
                return;
            }
            this.xINpNt2d.setContentDescription(getString(YcaGN.pb_account_opening_accessibility_hide_passcode));
            this.vo5p9AUA.setMask("•");
            PinEntryView pinEntryView2 = this.vo5p9AUA;
            pinEntryView2.setText(pinEntryView2.getText().toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(QLaNltKD.pb_fragment_passcode, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a(view);
    }

    @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
    public void c(String str) {
        MY3jR mY3jR;
        String string = this.vo5p9AUA.getText().toString();
        if (string.length() != this.vo5p9AUA.getDigits() || (mY3jR = this.gmzPK) == null) {
            return;
        }
        mY3jR.k3b39g5(string, this);
    }

    public void a(boolean z10) {
        if (this.fdmP9GD == z10) {
            return;
        }
        this.fdmP9GD = z10;
        if (z10) {
            c();
        }
        d();
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            mY3jR.a(z10);
        }
    }

    @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
    public void a(String str) {
        a(false);
    }
}
