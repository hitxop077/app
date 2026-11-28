package com.paytmbank.bankmt.moneytransfer.customview;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.paytmbank.bankmt.BgOcqi;
import com.paytmbank.bankmt.CWlPQz9u;
import com.paytmbank.bankmt.Kuh1mAB7;
import com.paytmbank.bankmt.YcaGN;
import fc6oya3h.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class BankMtCustomWalletAlertDialog extends Dialog {
    public static final int BUTTON_NEGATIVE = -2;
    public static final int BUTTON_NEUTRAL = -3;
    public static final int BUTTON_POSITIVE = -1;
    private Boolean Checkboxvalue;
    private boolean isTomatoMode;
    private TextView mBtnNegative;
    private Button mBtnPositive;
    private CheckBox mCheckBox;
    private Context mContext;
    private TextView mMessage;
    private TextView mTitle;

    public BankMtCustomWalletAlertDialog(Context context) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.Checkboxvalue = Boolean.FALSE;
        this.mContext = context;
        getWindow().requestFeature(1);
        setContentView(BgOcqi.dialog_custom_wallet_alert);
        initViews();
    }

    public boolean getchecked() {
        return this.mCheckBox.isChecked();
    }

    public void hideCheckbox() {
        this.mCheckBox.setVisibility(8);
    }

    public void hideMessage() {
        this.mMessage.setVisibility(8);
    }

    public void hideTitle() {
        this.mTitle.setVisibility(8);
    }

    public void initViews() {
        this.mBtnPositive = (Button) findViewById(CWlPQz9u.w_custom_dialog_btn_positive);
        this.mBtnNegative = (TextView) findViewById(CWlPQz9u.w_custom_dialog_btn_negative);
        this.mTitle = (TextView) findViewById(CWlPQz9u.w_custom_dialog_title);
        this.mMessage = (TextView) findViewById(CWlPQz9u.w_custom_dialog_message);
        this.mCheckBox = (CheckBox) findViewById(CWlPQz9u.w_custom_checkbox);
        if (this.Checkboxvalue.booleanValue()) {
            this.mCheckBox.setVisibility(0);
            this.mTitle.setVisibility(8);
        }
    }

    public void setButton(int i10, CharSequence charSequence, View.OnClickListener onClickListener) {
        if (i10 == -1) {
            this.mBtnPositive.setText(charSequence);
            this.mBtnPositive.setOnClickListener(onClickListener);
            return;
        }
        if (i10 == -2) {
            this.mBtnNegative.setText(charSequence);
            this.mBtnNegative.setOnClickListener(onClickListener);
        } else if (i10 == -3) {
            this.mBtnNegative.setVisibility(8);
            this.mBtnPositive.setText(charSequence);
            this.mBtnPositive.setOnClickListener(onClickListener);
            if (this.isTomatoMode) {
                this.mBtnPositive.setBackground(RFQ3AA8.osx7Pl0E(this.mContext, YcaGN.button_mall_tomato_new));
            }
        }
    }

    public void setCheckBoxText(CharSequence charSequence) {
        this.mCheckBox.setText(charSequence);
    }

    public void setMessage(CharSequence charSequence) {
        this.mMessage.setText(charSequence);
    }

    public void setMessageFontSize(int i10) {
        this.mMessage.setTextSize(i10);
    }

    public void setMessageFontStyle(int i10) {
        TextView textView = this.mMessage;
        textView.setTypeface(textView.getTypeface(), i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTitle.setText(this.mContext.getString(Kuh1mAB7.alert));
        } else if (charSequence.equals(SFMiYa.UTILITY_HIDE_TITLE) || charSequence.equals("gold_hide_title")) {
            this.mTitle.setVisibility(8);
        } else {
            this.mTitle.setText(charSequence);
        }
    }

    public void setTitleFontSize(int i10) {
        this.mTitle.setTextSize(i10);
    }

    public void setTomatoMode(boolean z10) {
        this.isTomatoMode = z10;
    }

    public BankMtCustomWalletAlertDialog(Context context, boolean z10) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.Checkboxvalue = Boolean.FALSE;
        this.mContext = context;
        this.Checkboxvalue = Boolean.valueOf(z10);
        getWindow().requestFeature(1);
        setContentView(BgOcqi.dialog_custom_wallet_alert);
        initViews();
    }
}
