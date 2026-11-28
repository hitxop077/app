package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import p497q7.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LightTextView extends AppCompatTextView {
    public LightTextView(Context context) {
        super(context);
        init();
    }

    private void init() {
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

    private void setAttribute(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.RoboTextView_fontType, 0);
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
                        if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_REGULAR)))) {
                            setTypeface(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_REGULAR));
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
                    if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_BOLD)))) {
                        setTypeface(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_BOLD));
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
        init();
        setAttribute(context, attributeSet);
    }

    public LightTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init();
        setAttribute(context, attributeSet);
    }
}
