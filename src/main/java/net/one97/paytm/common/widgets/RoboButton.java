package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class RoboButton extends AppCompatButton {
    public RoboButton(Context context) {
        super(context);
    }

    private void eszJ2B0a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.RoboTextView_fontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                if (integer != 1) {
                    if (integer != 2) {
                        if (integer == 3) {
                            if (p497q7.Lx1jI.wzitIAJ8() >= 14) {
                                setTypeface(Typeface.create("sans-serif-medium", 0));
                                return;
                            } else {
                                setTypeface(null, 1);
                                return;
                            }
                        }
                        if (integer != 4) {
                            return;
                        }
                        if (p497q7.Lx1jI.wzitIAJ8() >= 14) {
                            setTypeface(Typeface.create("sans-serif", 1));
                            return;
                        } else {
                            setTypeface(null, 1);
                            return;
                        }
                    }
                } else if (p497q7.Lx1jI.wzitIAJ8() >= 14) {
                    setTypeface(Typeface.create("sans-serif-light", 0));
                } else {
                    setTypeface(null, 0);
                }
                if (p497q7.Lx1jI.wzitIAJ8() >= 14) {
                    setTypeface(Typeface.create("sans-serif", 0));
                } else {
                    setTypeface(null, 0);
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public RoboButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eszJ2B0a(context, attributeSet);
    }

    public RoboButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a(context, attributeSet);
    }
}
