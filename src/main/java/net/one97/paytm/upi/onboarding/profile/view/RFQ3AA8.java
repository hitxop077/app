package net.one97.paytm.upi.onboarding.profile.view;

import Hj.AXWzg4r;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.material.textfield.TextInputLayout;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RFQ3AA8 extends p562sd.HicDZW implements Zn.XbU7b {
    public ProgressBar fdmP9GD;
    public RelativeLayout gmzPK;
    public Zn.N1vNRFSd njNibPNp;
    public TextView pz7TsV;
    public TextView vo5p9AUA;
    public TextView vskcqLTQ;
    public TextInputLayout xINpNt2d;
    public AppCompatEditText zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RFQ3AA8.this.fNlKEW8();
        }
    }

    private void oBgel(String str, String str2) {
        this.vskcqLTQ.setText(str);
        this.pz7TsV.setText(str2);
    }

    private void showLoading() {
        this.fdmP9GD.setVisibility(0);
        this.gmzPK.setVisibility(8);
        this.vo5p9AUA.setVisibility(8);
    }

    public static RFQ3AA8 wPmIc() {
        return new RFQ3AA8();
    }

    @Override // Zn.XbU7b
    public void bx8pGa(String str, String str2) {
        oXxpXY();
        if (TextUtils.isEmpty(str)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_some_went_wrong));
        } else if ("5".equals(str) || SFMiYa.AM_PARKS_VERTICAL_ID.equals(str)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_vpa_unavailable));
        } else {
            this.xINpNt2d.setError(str2);
            if ("1006".equals(str)) {
                ZTkvew3.rrOpSI();
                catQJwg(301);
            }
        }
        this.vo5p9AUA.setText(Gyx10a.submit);
        oBgel(getString(Gyx10a.upi_create_vpa_new), getString(Gyx10a.upi_create_vpa_msg));
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: dxmdhl6, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Zn.N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    public final void fNlKEW8() {
        this.njNibPNp.mK94T(this.zYD7SXW6.getText().toString());
    }

    public final void k1LND7E1() {
        oBgel(getString(Gyx10a.upi_create_vpa_new), getString(Gyx10a.upi_create_vpa_msg));
        this.vo5p9AUA.setText(Gyx10a.submit);
        this.fdmP9GD.setVisibility(8);
        this.gmzPK.setVisibility(0);
        this.vo5p9AUA.setVisibility(0);
        this.zYD7SXW6.addTextChangedListener(new MY3jR());
        this.vo5p9AUA.setOnClickListener(new AAnYcst());
    }

    public void lF33E(EditText editText) {
        try {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
        }
    }

    public void mEx3H() {
        this.xINpNt2d.setError(null);
    }

    @Override // Zn.XbU7b
    public void mdZSo() {
        lF33E(this.zYD7SXW6);
        oBgel(getString(Gyx10a.upi_creating_payment_address), "");
        showLoading();
    }

    @Override // Zn.XbU7b
    public void mmRtg(AXWzg4r.LNd998w lNd998w) {
        if (AXWzg4r.LNd998w.MAX_LENGTH_BREACH.equals(lNd998w)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_vpa_length_breach));
            return;
        }
        if (AXWzg4r.LNd998w.INVALID_CHARS.equals(lNd998w)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_invalid_vpa));
        } else if (AXWzg4r.LNd998w.EMPTY_VPA.equals(lNd998w)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_empty_vpa_error));
        } else if (AXWzg4r.LNd998w.ALPHANUMERIC_ERROR.equals(lNd998w)) {
            this.xINpNt2d.setError(getString(Gyx10a.upi_vpa_unavailable));
        }
    }

    public final void oXxpXY() {
        this.fdmP9GD.setVisibility(8);
        this.gmzPK.setVisibility(0);
        this.vo5p9AUA.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_upi_create_vpa, viewGroup, false);
        this.vo5p9AUA = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_proceed);
        this.zYD7SXW6 = (AppCompatEditText) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.edt_enter_vpa);
        this.xINpNt2d = (TextInputLayout) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.edt_enter_vpa_parent);
        this.fdmP9GD = (ProgressBar) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.pb_progress);
        this.gmzPK = (RelativeLayout) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.ll_add_vpa_container);
        this.vskcqLTQ = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_bank_name);
        this.pz7TsV = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tv_registration_status);
        k1LND7E1();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.njNibPNp.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.njNibPNp.start();
    }

    @Override // Zn.XbU7b
    public void yTL1Gt(String str) {
        this.njNibPNp.f4bPf(str);
    }

    @Override // Zn.XbU7b
    public void ytuWpJ() {
        oBgel(getString(Gyx10a.upi_vpa_save_error), getString(Gyx10a.upi_press_retry_to_create_profile));
        this.xINpNt2d.setError(getString(Gyx10a.upi_some_went_wrong));
        this.vo5p9AUA.setText(Gyx10a.retry);
        oXxpXY();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            RFQ3AA8.this.mEx3H();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void catQJwg(int i10) {
    }
}
