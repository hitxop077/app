package p497q7;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class JmXmcSi extends Dialog {
    public Context fdmP9GD;
    public TextView gmzPK;
    public Button njNibPNp;
    public boolean pz7TsV;
    public TextView vo5p9AUA;
    public Boolean vskcqLTQ;
    public CheckBox xINpNt2d;
    public TextView zYD7SXW6;

    public JmXmcSi(Context context) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.vskcqLTQ = Boolean.FALSE;
        this.fdmP9GD = context;
        getWindow().requestFeature(1);
        setContentView(B7egvu.dialog_custom_wallet_alert);
        aXYSYCVY();
    }

    public void aXYSYCVY() {
        this.njNibPNp = (Button) findViewById(DrXCNOo9.w_custom_dialog_btn_positive);
        this.vo5p9AUA = (TextView) findViewById(DrXCNOo9.w_custom_dialog_btn_negative);
        this.gmzPK = (TextView) findViewById(DrXCNOo9.w_custom_dialog_title);
        this.zYD7SXW6 = (TextView) findViewById(DrXCNOo9.w_custom_dialog_message);
        this.xINpNt2d = (CheckBox) findViewById(DrXCNOo9.w_custom_checkbox);
        if (this.vskcqLTQ.booleanValue()) {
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
            if (this.pz7TsV) {
                this.njNibPNp.setBackground(RFQ3AA8.osx7Pl0E(this.fdmP9GD, ZnYtB8l.button_mall_tomato_new));
            }
        }
    }

    public void eszJ2B0a() {
        this.gmzPK.setVisibility(8);
    }

    public void ivfTYNl(int i10) {
        this.zYD7SXW6.setTextSize(i10);
    }

    public void osx7Pl0E(boolean z10) {
        this.pz7TsV = z10;
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        if (this.gmzPK == null) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.gmzPK.setText(this.fdmP9GD.getString(Db8eU7XV.alert));
        } else if (charSequence.equals(SFMiYa.UTILITY_HIDE_TITLE) || charSequence.equals("gold_hide_title")) {
            this.gmzPK.setVisibility(8);
        } else {
            this.gmzPK.setText(charSequence);
        }
    }

    public void zDWsfFRp(CharSequence charSequence) {
        this.zYD7SXW6.setText(charSequence);
    }
}
