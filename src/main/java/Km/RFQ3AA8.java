package Km;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.HashMap;
import net.one97.paytm.scannpay.R;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends HicDZW implements View.OnClickListener {
    public View fdmP9GD;
    public Button gmzPK;
    public EditText njNibPNp;
    public EditText vo5p9AUA;
    public TextView vskcqLTQ;
    public View xINpNt2d;
    public RelativeLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements DialogInterface.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            RFQ3AA8.this.njNibPNp.setText("");
        }
    }

    public static RFQ3AA8 mEx3H() {
        return new RFQ3AA8();
    }

    private void zECWbFJ() {
        this.gmzPK.setOnClickListener(this);
        this.zYD7SXW6.setOnClickListener(this);
    }

    public final /* synthetic */ void dxmdhl6(View view, boolean z10) {
        try {
            if (z10) {
                this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider);
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final void lF33E() {
        if (getActivity() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 1);
    }

    public final void oBgel() {
        String stringFromGTM = Ec.MY3jR.eszJ2B0a().getStringFromGTM("max_digit_paytmcash");
        int i10 = !TextUtils.isEmpty(stringFromGTM) ? Integer.parseInt(stringFromGTM) : 0;
        if (i10 <= 0) {
            i10 = 5;
        }
        this.njNibPNp.setFilters(new InputFilter[]{Lx1jI.zgyCN88q(i10, 2)});
    }

    public final /* synthetic */ void oXxpXY(View view, boolean z10) {
        try {
            if (z10) {
                this.fdmP9GD.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                this.fdmP9GD.setBackgroundResource(R.drawable.edit_view_divider);
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.gen_qr_btn) {
            if (id2 == R.id.qr_header_close_menu) {
                lF33E();
                getActivity().onBackPressed();
                return;
            } else {
                if (id2 == R.id.wave_bg) {
                    this.njNibPNp.requestFocus();
                    yhZm6();
                    return;
                }
                return;
            }
        }
        lF33E();
        Double dValueOf = Double.valueOf(0.0d);
        if (!TextUtils.isEmpty(this.njNibPNp.getText())) {
            try {
                double d10 = Double.parseDouble(this.njNibPNp.getText().toString());
                dValueOf = Double.valueOf(d10);
                if (d10 < 1.0d) {
                    zQo6G(getString(R.string.transaction_limit_header), getString(R.string.transaction_limit_message_min_request));
                    return;
                } else if (d10 > SFMiYa.WALLET_MONEY_TRANSACTION_LIMIT.doubleValue()) {
                    zQo6G(getString(R.string.transaction_limit_header), getString(R.string.transaction_limit_message_request));
                    return;
                }
            } catch (NumberFormatException unused) {
                tGEOvI2(true, getString(R.string.wallet_amount_error));
                return;
            }
        }
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_KEY_QR_REQUEST_MONEY_AMOUNT, "" + dValueOf);
            map.put(Ac.RFQ3AA8.GTM_KEY_QR_REQUEST_MONEY_COMMENT, this.vo5p9AUA.getText().toString());
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(getActivity(), Ac.RFQ3AA8.GTM_KEY_GENERATE_REQUEST_QR, map);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
        Ec.MY3jR.eszJ2B0a().startQRDisplayActivity(getActivity(), dValueOf, this.vo5p9AUA.getText().toString());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.qr_request_gen_fragment, viewGroup, false);
        wPmIc(viewInflate);
        zECWbFJ();
        oBgel();
        return viewInflate;
    }

    public final void tGEOvI2(boolean z10, String str) {
        if (z10 && str != null) {
            if (this.vskcqLTQ.getVisibility() != 0) {
                this.vskcqLTQ.setVisibility(0);
            }
            this.vskcqLTQ.setText(str);
            this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider_error);
            return;
        }
        if (this.vskcqLTQ.getVisibility() == 0) {
            this.vskcqLTQ.setVisibility(4);
            this.vskcqLTQ.setText("");
            if (this.njNibPNp.hasFocus()) {
                this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider_selected);
            } else {
                this.xINpNt2d.setBackgroundResource(R.drawable.edit_view_divider);
            }
        }
    }

    public final void wPmIc(View view) {
        this.gmzPK = (Button) view.findViewById(R.id.gen_qr_btn);
        this.njNibPNp = (EditText) view.findViewById(R.id.qr_request_money_amount);
        this.vo5p9AUA = (EditText) view.findViewById(R.id.qr_request_remarks);
        this.zYD7SXW6 = (RelativeLayout) view.findViewById(R.id.wave_bg);
        this.fdmP9GD = view.findViewById(R.id.remarks_separator);
        this.xINpNt2d = view.findViewById(R.id.amount_separator);
        try {
            Ec.MY3jR.eszJ2B0a().sendGTMOpenScreenWithDeviceInfo(getActivity(), "/wallet/request-money/qr", "Wallet");
        } catch (Exception e10) {
            e10.getMessage();
        }
        this.vskcqLTQ = (TextView) view.findViewById(R.id.txt_amount_error);
        this.njNibPNp.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Km.MY3jR
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z10) {
                this.njNibPNp.dxmdhl6(view2, z10);
            }
        });
        this.vo5p9AUA.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Km.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z10) {
                this.njNibPNp.oXxpXY(view2, z10);
            }
        });
        this.njNibPNp.requestFocus();
        this.njNibPNp.addTextChangedListener(new MY3jR());
    }

    public final void yhZm6() {
        if (getActivity() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus == null) {
            return;
        }
        inputMethodManager.showSoftInput(currentFocus, 1);
    }

    public final void zQo6G(String str, String str2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(str).setMessage(str2).setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.f4045ok), new AAnYcst());
        builder.show();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            RFQ3AA8.this.tGEOvI2(false, null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
