package net.one97.paytm.pluginupi.common.utils;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class PGzD6265 extends Dialog {
    public Boolean fdmP9GD;
    public TextView gmzPK;
    public Button njNibPNp;
    public TextView vo5p9AUA;
    public boolean vskcqLTQ;
    public CheckBox xINpNt2d;
    public TextView zYD7SXW6;

    public PGzD6265(Context context) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.fdmP9GD = Boolean.FALSE;
        getWindow().requestFeature(1);
        setContentView(p363lp.XbU7b.upi_w_custom_dialog);
        aXYSYCVY();
    }

    public void aXYSYCVY() {
        this.njNibPNp = (Button) findViewById(p363lp.N1vNRFSd.w_custom_dialog_btn_positive);
        this.vo5p9AUA = (TextView) findViewById(p363lp.N1vNRFSd.w_custom_dialog_btn_negative);
        this.gmzPK = (TextView) findViewById(p363lp.N1vNRFSd.w_custom_dialog_title);
        this.zYD7SXW6 = (TextView) findViewById(p363lp.N1vNRFSd.w_custom_dialog_message);
        this.xINpNt2d = (CheckBox) findViewById(p363lp.N1vNRFSd.w_custom_dialog_checkbox);
        if (this.fdmP9GD.booleanValue()) {
            this.xINpNt2d.setVisibility(0);
            this.gmzPK.setVisibility(8);
        }
    }

    public void eLbhX59K(int i10, CharSequence charSequence, View.OnClickListener onClickListener) {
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
            if (this.vskcqLTQ) {
                this.njNibPNp.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), p363lp.LNd998w.button_mall_tomato_new));
            }
        }
    }

    public void eszJ2B0a() {
        this.gmzPK.setVisibility(8);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.gmzPK.setText(getContext().getString(p363lp.GU39Hcg.alert));
        } else if (charSequence.equals(p497q7.SFMiYa.UTILITY_HIDE_TITLE) || charSequence.equals("gold_hide_title")) {
            this.gmzPK.setVisibility(8);
        } else {
            this.gmzPK.setText(charSequence);
        }
    }

    public void zDWsfFRp(CharSequence charSequence) {
        this.zYD7SXW6.setText(charSequence);
    }
}
