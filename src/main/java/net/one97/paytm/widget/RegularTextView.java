package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import p497q7.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class RegularTextView extends TextView {
    public RegularTextView(Context context) {
        super(context);
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        if (isInEditMode()) {
            return;
        }
        try {
            if (getTypeface() == null || !(getTypeface() == null || getTypeface().equals(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_REGULAR)))) {
                setTypeface(D4KLUvX.eszJ2B0a(getContext(), p497q7.SFMiYa.FONT_ROBOTO_REGULAR));
            }
        } catch (Exception unused) {
        }
    }

    public RegularTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eszJ2B0a();
    }

    public RegularTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a();
    }
}
