package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZQB7k {
    public static /* synthetic */ boolean aXYSYCVY(Object obj) {
        return !(obj instanceof u3cm2auv.AAnYcst);
    }

    public static void eLbhX59K(ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcst) {
        c0786AAnYcst.aXYSYCVY();
        if (c0786AAnYcst.ivfTYNl() instanceof Spanned) {
            if (!(c0786AAnYcst.ivfTYNl() instanceof Spannable)) {
                c0786AAnYcst.yxejkub(SpannableString.valueOf(c0786AAnYcst.ivfTYNl()));
            }
            ivfTYNl((Spannable) t3jmd7k.MY3jR.ivfTYNl(c0786AAnYcst.ivfTYNl()), new com.google.common.base.AXWzg4r() { // from class: com.google.android.exoplayer2.ui.ECK8f
                @Override // com.google.common.base.AXWzg4r
                public final boolean apply(Object obj) {
                    return ZQB7k.aXYSYCVY(obj);
                }
            });
        }
        zDWsfFRp(c0786AAnYcst);
    }

    public static /* synthetic */ boolean eszJ2B0a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static void ivfTYNl(Spannable spannable, com.google.common.base.AXWzg4r aXWzg4r) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (aXWzg4r.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float osx7Pl0E(int i10, float f10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f11 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        }
        return f10 * f11;
    }

    public static void zDWsfFRp(ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcst) {
        c0786AAnYcst.rJCQt16(-3.4028235E38f, Integer.MIN_VALUE);
        if (c0786AAnYcst.ivfTYNl() instanceof Spanned) {
            if (!(c0786AAnYcst.ivfTYNl() instanceof Spannable)) {
                c0786AAnYcst.yxejkub(SpannableString.valueOf(c0786AAnYcst.ivfTYNl()));
            }
            ivfTYNl((Spannable) t3jmd7k.MY3jR.ivfTYNl(c0786AAnYcst.ivfTYNl()), new com.google.common.base.AXWzg4r() { // from class: com.google.android.exoplayer2.ui.ZTkvew3
                @Override // com.google.common.base.AXWzg4r
                public final boolean apply(Object obj) {
                    return ZQB7k.eszJ2B0a(obj);
                }
            });
        }
    }
}
