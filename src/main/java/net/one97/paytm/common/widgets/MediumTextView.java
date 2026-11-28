package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import p497q7.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MediumTextView extends TextView {
    public MediumTextView(Context context) {
        super(context);
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        if (isInEditMode()) {
            return;
        }
        try {
            if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Medium.ttf")))) {
                setTypeface(D4KLUvX.eszJ2B0a(getContext(), "Roboto-Medium.ttf"));
            }
        } catch (Exception unused) {
        }
    }

    public MediumTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eszJ2B0a();
    }

    public MediumTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a();
    }
}
