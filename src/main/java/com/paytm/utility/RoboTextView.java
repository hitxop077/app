package com.paytm.utility;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import p497q7.D4KLUvX;
import p497q7.Lx1jI;
import p497q7.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class RoboTextView extends TextView {
    public RoboTextView(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        eszJ2B0a();
    }

    public final void aXYSYCVY(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q5YIo.RoboTextView);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(Q5YIo.RoboTextView_fontType, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer != 0) {
                if (integer == 1) {
                    if (Lx1jI.wzitIAJ8() >= 14) {
                        setTypeface(Typeface.create("sans-serif-light", 0));
                        return;
                    } else {
                        setTypeface(null, 0);
                        return;
                    }
                }
                if (integer == 2) {
                    if (Lx1jI.wzitIAJ8() >= 14) {
                        setTypeface(Typeface.create("sans-serif", 0));
                        return;
                    } else {
                        setTypeface(null, 0);
                        return;
                    }
                }
                if (integer == 3) {
                    if (Lx1jI.wzitIAJ8() >= 14) {
                        setTypeface(Typeface.create("sans-serif-medium", 0));
                        return;
                    } else {
                        setTypeface(null, 1);
                        return;
                    }
                }
                if (integer == 4) {
                    if (Lx1jI.wzitIAJ8() >= 14) {
                        setTypeface(Typeface.create("sans-serif", 1));
                        return;
                    } else {
                        setTypeface(null, 1);
                        return;
                    }
                }
                if (integer != 5) {
                    return;
                }
                if (Lx1jI.wzitIAJ8() >= 14) {
                    setTypeface(Typeface.create("sans-serif", 2));
                } else {
                    setTypeface(null, 2);
                }
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void eszJ2B0a() {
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

    public void setFontType(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                if (Lx1jI.wzitIAJ8() >= 14) {
                                    setTypeface(Typeface.create("sans-serif", 2));
                                } else {
                                    setTypeface(null, 2);
                                }
                            }
                        } else if (Lx1jI.wzitIAJ8() >= 14) {
                            setTypeface(Typeface.create("sans-serif", 1));
                        } else {
                            setTypeface(null, 1);
                        }
                    } else if (Lx1jI.wzitIAJ8() >= 14) {
                        setTypeface(Typeface.create("sans-serif-medium", 0));
                    } else {
                        setTypeface(null, 1);
                    }
                } else if (Lx1jI.wzitIAJ8() >= 14) {
                    setTypeface(Typeface.create("sans-serif", 0));
                } else {
                    setTypeface(null, 0);
                }
            } else if (Lx1jI.wzitIAJ8() >= 14) {
                setTypeface(Typeface.create("sans-serif-light", 0));
            } else {
                setTypeface(null, 0);
            }
        }
        invalidate();
    }

    public RoboTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        aXYSYCVY(context, attributeSet);
    }

    public RoboTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (isInEditMode()) {
            return;
        }
        aXYSYCVY(context, attributeSet);
    }
}
