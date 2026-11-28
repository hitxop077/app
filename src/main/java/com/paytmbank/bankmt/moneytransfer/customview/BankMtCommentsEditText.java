package com.paytmbank.bankmt.moneytransfer.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatEditText;
import com.paytmbank.bankmt.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class BankMtCommentsEditText extends AppCompatEditText {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public BankMtCommentsEditText(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            keyEvent.getAction();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        if (charSequence.length() >= 50) {
            startAnimation(AnimationUtils.loadAnimation(getContext(), O0DWnU.bank_mt_shake_1sec));
        }
    }

    public BankMtCommentsEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BankMtCommentsEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void setOnEditTextImeBackListener(MY3jR mY3jR) {
    }
}
