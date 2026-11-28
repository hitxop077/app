package com.paytm.android.chat.utils;

import android.content.Context;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class N1vNRFSd {
    public static final InputFilter eszJ2B0a = new InputFilter() { // from class: com.paytm.android.chat.utils.LNd998w
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            return N1vNRFSd.aXYSYCVY(charSequence, i10, i11, spanned, i12, i13);
        }
    };

    public static final CharSequence aXYSYCVY(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        StringBuilder sb2 = new StringBuilder(spanned);
        if (charSequence == null) {
            return "";
        }
        sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.isBlank(string) ? "" : charSequence;
    }

    public static final float eLbhX59K(Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static final InputFilter zDWsfFRp() {
        return eszJ2B0a;
    }
}
