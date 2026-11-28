package com.paytmbank.networkmodule;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PBNetworkCustomAlertDialog extends Dialog {
    public static final int BUTTON_NEGATIVE = -2;
    public static final int BUTTON_NEUTRAL = -3;
    public static final int BUTTON_POSITIVE = -1;
    private Boolean Checkboxvalue;
    private boolean isTomatoMode;
    private TextView mBtnNegative;
    private Button mBtnPositive;
    private Context mContext;
    private TextView mMessage;
    private TextView mTitle;

    public PBNetworkCustomAlertDialog(Context context) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.Checkboxvalue = Boolean.FALSE;
        this.mContext = context;
        getWindow().requestFeature(1);
        setContentView(RkdvoZ.w_custom_dialog);
        initViews();
    }

    public void hideMessage() {
        this.mMessage.setVisibility(8);
    }

    public void hideTitle() {
        this.mTitle.setVisibility(8);
    }

    public void initViews() {
        this.mBtnPositive = (Button) findViewById(LksRT6.w_custom_dialog_btn_positive);
        this.mBtnNegative = (TextView) findViewById(LksRT6.w_custom_dialog_btn_negative);
        this.mTitle = (TextView) findViewById(LksRT6.w_custom_dialog_title);
        this.mMessage = (TextView) findViewById(LksRT6.w_custom_dialog_message);
    }

    public void setButton(int i10, CharSequence charSequence, View.OnClickListener onClickListener) {
        if (i10 == -1) {
            this.mBtnPositive.setText(charSequence);
            this.mBtnPositive.setOnClickListener(onClickListener);
        } else if (i10 == -2) {
            this.mBtnNegative.setText(charSequence);
            this.mBtnNegative.setOnClickListener(onClickListener);
        } else if (i10 == -3) {
            this.mBtnNegative.setVisibility(8);
            this.mBtnPositive.setText(charSequence);
            this.mBtnPositive.setOnClickListener(onClickListener);
        }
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
            this.mTitle.setText(this.mContext.getString(IMpOqqn.alert));
        } else if (charSequence.equals(p497q7.SFMiYa.UTILITY_HIDE_TITLE) || charSequence.equals("gold_hide_title")) {
            this.mTitle.setVisibility(8);
        } else {
            this.mTitle.setText(charSequence);
        }
    }

    public void setTitleFontSize(int i10) {
        this.mTitle.setTextSize(i10);
    }

    public PBNetworkCustomAlertDialog(Context context, boolean z10) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        this.Checkboxvalue = Boolean.FALSE;
        this.mContext = context;
        this.Checkboxvalue = Boolean.valueOf(z10);
        getWindow().requestFeature(1);
        setContentView(RkdvoZ.w_custom_dialog);
        initViews();
    }
}
