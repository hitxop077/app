package net.one97.paytm.pluginupi.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import p363lp.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UpiPluginRoboTextView extends TextView {
    public UpiPluginRoboTextView(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        eszJ2B0a();
    }

    public final void aXYSYCVY(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JQAVH.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(JQAVH.RoboTextView_fontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                if (integer == 1) {
                    setTypeface(Typeface.create("sans-serif-light", 0));
                    return;
                }
                if (integer == 2) {
                    setTypeface(Typeface.create("sans-serif", 0));
                    return;
                }
                if (integer == 3) {
                    setTypeface(Typeface.create("sans-serif-medium", 0));
                } else if (integer == 4) {
                    setTypeface(Typeface.create("sans-serif", 1));
                } else {
                    if (integer != 5) {
                        return;
                    }
                    setTypeface(Typeface.create("sans-serif", 2));
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void eszJ2B0a() {
        isInEditMode();
    }

    public void setFontType(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                setTypeface(Typeface.create("sans-serif-light", 0));
            } else if (i10 == 2) {
                setTypeface(Typeface.create("sans-serif", 0));
            } else if (i10 == 3) {
                setTypeface(Typeface.create("sans-serif-medium", 0));
            } else if (i10 == 4) {
                setTypeface(Typeface.create("sans-serif", 1));
            } else if (i10 == 5) {
                setTypeface(Typeface.create("sans-serif", 2));
            }
        }
        invalidate();
    }

    public UpiPluginRoboTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        aXYSYCVY(context, attributeSet);
    }

    public UpiPluginRoboTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        aXYSYCVY(context, attributeSet);
    }
}
