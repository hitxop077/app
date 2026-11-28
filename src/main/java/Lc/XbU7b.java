package Lc;

import Kc.GU39Hcg;
import Kc.JQAVH;
import Kc.W7Cnq5;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmCheckBox;
import net.one97.paytm.design.element.PaytmTextView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class XbU7b extends Dialog {
    public Context fdmP9GD;
    public PaytmTextView gmzPK;
    public PaytmButton njNibPNp;
    public boolean pz7TsV;
    public PaytmTextView vo5p9AUA;
    public Boolean vskcqLTQ;
    public PaytmCheckBox xINpNt2d;
    public PaytmTextView zYD7SXW6;

    public XbU7b(Context context) {
        super(Uc.AAnYcst.eLbhX59K(context), R.style.Theme.Holo.Dialog.MinWidth);
        this.vskcqLTQ = Boolean.FALSE;
        this.fdmP9GD = context;
        getWindow().requestFeature(1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(GU39Hcg.paytm_custom_wallet_alert);
        eszJ2B0a();
    }

    public void aXYSYCVY(int i10, CharSequence charSequence, View.OnClickListener onClickListener) {
        if (i10 == -1) {
            this.njNibPNp.setText(charSequence);
            this.njNibPNp.setOnClickListener(onClickListener);
            return;
        }
        if (i10 == -2) {
            this.vo5p9AUA.setText(charSequence);
            this.vo5p9AUA.setOnClickListener(onClickListener);
        } else if (i10 == -3) {
            this.vo5p9AUA.setVisibility(8);
            this.njNibPNp.setText(charSequence);
            this.njNibPNp.setOnClickListener(onClickListener);
            if (this.pz7TsV) {
                this.njNibPNp.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.fdmP9GD, Kc.N1vNRFSd.button_mall_tomato_new));
            }
        }
    }

    public void eLbhX59K(CharSequence charSequence) {
        this.zYD7SXW6.setText(charSequence);
    }

    public void eszJ2B0a() {
        this.njNibPNp = (PaytmButton) findViewById(W7Cnq5.paytm_custom_dialog_btn_positive);
        this.vo5p9AUA = (PaytmTextView) findViewById(W7Cnq5.paytm_custom_dialog_btn_negative);
        this.gmzPK = (PaytmTextView) findViewById(W7Cnq5.paytm_custom_dialog_title);
        this.zYD7SXW6 = (PaytmTextView) findViewById(W7Cnq5.paytm_custom_dialog_message);
        this.xINpNt2d = (PaytmCheckBox) findViewById(W7Cnq5.paytm_custom_checkbox);
        if (this.vskcqLTQ.booleanValue()) {
            this.xINpNt2d.setVisibility(0);
            this.gmzPK.setVisibility(8);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.gmzPK.setText(this.fdmP9GD.getString(JQAVH.alert));
        } else if (charSequence.equals(SFMiYa.UTILITY_HIDE_TITLE) || charSequence.equals("gold_hide_title")) {
            this.gmzPK.setVisibility(8);
        } else {
            this.gmzPK.setText(charSequence);
        }
    }

    public void zDWsfFRp(boolean z10) {
        this.pz7TsV = z10;
    }
}
