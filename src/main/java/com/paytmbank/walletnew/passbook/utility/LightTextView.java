package com.paytmbank.walletnew.passbook.utility;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.walletnew.MsY3Fb1M;
import p497q7.D4KLUvX;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LightTextView extends AppCompatTextView {
    public LightTextView(Context context) {
        super(context);
        dUI84();
    }

    public final void dUI84() {
        if (isInEditMode()) {
            return;
        }
        try {
            if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Light.ttf")))) {
                setTypeface(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Light.ttf"));
            }
        } catch (Exception unused) {
        }
    }

    public final void oZ7qYn(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MsY3Fb1M.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(MsY3Fb1M.RoboTextView_fontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                try {
                    if (integer == 1) {
                        if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Light.ttf")))) {
                            setTypeface(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Light.ttf"));
                            return;
                        }
                        return;
                    }
                    if (integer == 2) {
                        if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), SFMiYa.FONT_ROBOTO_REGULAR)))) {
                            setTypeface(D4KLUvX.eszJ2B0a(getContext(), SFMiYa.FONT_ROBOTO_REGULAR));
                            return;
                        }
                        return;
                    }
                    if (integer == 3) {
                        if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Medium.ttf")))) {
                            setTypeface(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Medium.ttf"));
                            return;
                        }
                        return;
                    }
                    if (integer != 4) {
                        return;
                    }
                    if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), SFMiYa.FONT_ROBOTO_BOLD)))) {
                        setTypeface(D4KLUvX.eszJ2B0a(getContext(), SFMiYa.FONT_ROBOTO_BOLD));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public LightTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        dUI84();
        oZ7qYn(context, attributeSet);
    }

    public LightTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        dUI84();
        oZ7qYn(context, attributeSet);
    }
}
