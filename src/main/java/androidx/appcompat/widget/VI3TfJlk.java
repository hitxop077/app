package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public UjGBKKw aXYSYCVY;
    public UjGBKKw dUI84;
    public UjGBKKw eLbhX59K;
    public final TextView eszJ2B0a;
    public UjGBKKw ivfTYNl;
    public UjGBKKw oZ7qYn;
    public UjGBKKw osx7Pl0E;
    public Typeface q1ORKN;
    public final Gyx10a rjljd6i;
    public boolean uTIfLNK0;
    public UjGBKKw zDWsfFRp;
    public int zPJpxWz = 0;
    public int qLLw0g = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ Typeface vo5p9AUA;

        public AAnYcst(TextView textView, Typeface typeface, int i10) {
            this.njNibPNp = textView;
            this.vo5p9AUA = typeface;
            this.gmzPK = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.setTypeface(this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w {
        public static void aXYSYCVY(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void eLbhX59K(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static int eszJ2B0a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static boolean zDWsfFRp(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static Typeface eszJ2B0a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static void aXYSYCVY(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }

        public static LocaleList eszJ2B0a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    public VI3TfJlk(TextView textView) {
        this.eszJ2B0a = textView;
        this.rjljd6i = new Gyx10a(textView);
    }

    public static UjGBKKw zDWsfFRp(Context context, W7Cnq5 w7Cnq5, int i10) {
        ColorStateList colorStateListOsx7Pl0E = w7Cnq5.osx7Pl0E(context, i10);
        if (colorStateListOsx7Pl0E == null) {
            return null;
        }
        UjGBKKw ujGBKKw = new UjGBKKw();
        ujGBKKw.zDWsfFRp = true;
        ujGBKKw.eszJ2B0a = colorStateListOsx7Pl0E;
        return ujGBKKw;
    }

    public void aXYSYCVY() {
        if (this.aXYSYCVY != null || this.eLbhX59K != null || this.zDWsfFRp != null || this.ivfTYNl != null) {
            Drawable[] compoundDrawables = this.eszJ2B0a.getCompoundDrawables();
            eszJ2B0a(compoundDrawables[0], this.aXYSYCVY);
            eszJ2B0a(compoundDrawables[1], this.eLbhX59K);
            eszJ2B0a(compoundDrawables[2], this.zDWsfFRp);
            eszJ2B0a(compoundDrawables[3], this.ivfTYNl);
        }
        if (this.osx7Pl0E == null && this.dUI84 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.eszJ2B0a.getCompoundDrawablesRelative();
        eszJ2B0a(compoundDrawablesRelative[0], this.osx7Pl0E);
        eszJ2B0a(compoundDrawablesRelative[2], this.dUI84);
    }

    public void bsO5Vo(int i10) {
        this.rjljd6i.jAM6dcNA(i10);
    }

    public void c1pvtY(PorterDuff.Mode mode) {
        if (this.oZ7qYn == null) {
            this.oZ7qYn = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.oZ7qYn;
        ujGBKKw.aXYSYCVY = mode;
        ujGBKKw.eLbhX59K = mode != null;
        mK94T();
    }

    public int dUI84() {
        return this.rjljd6i.oZ7qYn();
    }

    public final void eImdmIyv(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.eszJ2B0a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.eszJ2B0a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.eszJ2B0a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.eszJ2B0a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.eszJ2B0a.getCompoundDrawables();
        TextView textView2 = this.eszJ2B0a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public void eLbhX59K() {
        this.rjljd6i.eszJ2B0a();
    }

    public void eTQUrp(int i10, float f10) {
        if (AL02fFI.eLbhX59K || q1ORKN()) {
            return;
        }
        nyeBEo(i10, f10);
    }

    public final void eszJ2B0a(Drawable drawable, UjGBKKw ujGBKKw) {
        if (drawable == null || ujGBKKw == null) {
            return;
        }
        W7Cnq5.rjljd6i(drawable, ujGBKKw, this.eszJ2B0a.getDrawableState());
    }

    public int ivfTYNl() {
        return this.rjljd6i.osx7Pl0E();
    }

    public void jAM6dcNA(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        yve55m.RFQ3AA8.osx7Pl0E(editorInfo, textView.getText());
    }

    public final void mK94T() {
        UjGBKKw ujGBKKw = this.oZ7qYn;
        this.aXYSYCVY = ujGBKKw;
        this.eLbhX59K = ujGBKKw;
        this.zDWsfFRp = ujGBKKw;
        this.ivfTYNl = ujGBKKw;
        this.osx7Pl0E = ujGBKKw;
        this.dUI84 = ujGBKKw;
    }

    public void mTWLV() {
        aXYSYCVY();
    }

    public void n84TFkA9(int[] iArr, int i10) {
        this.rjljd6i.rJCQt16(iArr, i10);
    }

    public final void nyeBEo(int i10, float f10) {
        this.rjljd6i.oyaOvpOs(i10, f10);
    }

    public int[] oZ7qYn() {
        return this.rjljd6i.rjljd6i();
    }

    public int osx7Pl0E() {
        return this.rjljd6i.dUI84();
    }

    public void oyaOvpOs(int i10, int i11, int i12, int i13) {
        this.rjljd6i.mTWLV(i10, i11, i12, i13);
    }

    public boolean q1ORKN() {
        return this.rjljd6i.uYRSwDm();
    }

    public PorterDuff.Mode qLLw0g() {
        UjGBKKw ujGBKKw = this.oZ7qYn;
        if (ujGBKKw != null) {
            return ujGBKKw.aXYSYCVY;
        }
        return null;
    }

    public void rJCQt16(Context context, int i10) {
        String strYxejkub;
        UvR31Td uvR31TdOyaOvpOs = UvR31Td.oyaOvpOs(context, i10, phbrmr.JQAVH.TextAppearance);
        int i11 = phbrmr.JQAVH.TextAppearance_textAllCaps;
        if (uvR31TdOyaOvpOs.rtsRj(i11)) {
            rtsRj(uvR31TdOyaOvpOs.eszJ2B0a(i11, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        int i13 = phbrmr.JQAVH.TextAppearance_android_textSize;
        if (uvR31TdOyaOvpOs.rtsRj(i13) && uvR31TdOyaOvpOs.osx7Pl0E(i13, -1) == 0) {
            this.eszJ2B0a.setTextSize(0, 0.0f);
        }
        wtGiK9b(context, uvR31TdOyaOvpOs);
        if (i12 >= 26) {
            int i14 = phbrmr.JQAVH.TextAppearance_fontVariationSettings;
            if (uvR31TdOyaOvpOs.rtsRj(i14) && (strYxejkub = uvR31TdOyaOvpOs.yxejkub(i14)) != null) {
                LNd998w.zDWsfFRp(this.eszJ2B0a, strYxejkub);
            }
        }
        uvR31TdOyaOvpOs.c1pvtY();
        Typeface typeface = this.q1ORKN;
        if (typeface != null) {
            this.eszJ2B0a.setTypeface(typeface, this.zPJpxWz);
        }
    }

    public int rjljd6i() {
        return this.rjljd6i.zPJpxWz();
    }

    public void rtsRj(boolean z10) {
        this.eszJ2B0a.setAllCaps(z10);
    }

    public void sMxPLer(ColorStateList colorStateList) {
        if (this.oZ7qYn == null) {
            this.oZ7qYn = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.oZ7qYn;
        ujGBKKw.eszJ2B0a = colorStateList;
        ujGBKKw.zDWsfFRp = colorStateList != null;
        mK94T();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    public void uTIfLNK0(AttributeSet attributeSet, int i10) {
        boolean zEszJ2B0a;
        boolean z10;
        String strYxejkub;
        String strYxejkub2;
        boolean z11;
        int iEszJ2B0a;
        float fOsx7Pl0E;
        Context context = this.eszJ2B0a.getContext();
        W7Cnq5 w7Cnq5AXYSYCVY = W7Cnq5.aXYSYCVY();
        int[] iArr = phbrmr.JQAVH.AppCompatTextHelper;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        TextView textView = this.eszJ2B0a;
        B7egvu.ajI4U(textView, textView.getContext(), iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        int iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.AppCompatTextHelper_android_textAppearance, -1);
        int i11 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableLeft;
        if (uvR31TdBsO5Vo.rtsRj(i11)) {
            this.aXYSYCVY = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i11, 0));
        }
        int i12 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableTop;
        if (uvR31TdBsO5Vo.rtsRj(i12)) {
            this.eLbhX59K = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i12, 0));
        }
        int i13 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableRight;
        if (uvR31TdBsO5Vo.rtsRj(i13)) {
            this.zDWsfFRp = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i13, 0));
        }
        int i14 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableBottom;
        if (uvR31TdBsO5Vo.rtsRj(i14)) {
            this.ivfTYNl = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i14, 0));
        }
        int i15 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableStart;
        if (uvR31TdBsO5Vo.rtsRj(i15)) {
            this.osx7Pl0E = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i15, 0));
        }
        int i16 = phbrmr.JQAVH.AppCompatTextHelper_android_drawableEnd;
        if (uvR31TdBsO5Vo.rtsRj(i16)) {
            this.dUI84 = zDWsfFRp(context, w7Cnq5AXYSYCVY, uvR31TdBsO5Vo.uYRSwDm(i16, 0));
        }
        uvR31TdBsO5Vo.c1pvtY();
        boolean z12 = this.eszJ2B0a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iUYRSwDm != -1) {
            UvR31Td uvR31TdOyaOvpOs = UvR31Td.oyaOvpOs(context, iUYRSwDm, phbrmr.JQAVH.TextAppearance);
            if (z12) {
                zEszJ2B0a = false;
                z10 = false;
            } else {
                int i17 = phbrmr.JQAVH.TextAppearance_textAllCaps;
                if (uvR31TdOyaOvpOs.rtsRj(i17)) {
                    zEszJ2B0a = uvR31TdOyaOvpOs.eszJ2B0a(i17, false);
                    z10 = true;
                } else {
                    zEszJ2B0a = false;
                    z10 = false;
                }
            }
            wtGiK9b(context, uvR31TdOyaOvpOs);
            int i18 = Build.VERSION.SDK_INT;
            int i19 = phbrmr.JQAVH.TextAppearance_textLocale;
            strYxejkub2 = uvR31TdOyaOvpOs.rtsRj(i19) ? uvR31TdOyaOvpOs.yxejkub(i19) : null;
            if (i18 >= 26) {
                int i20 = phbrmr.JQAVH.TextAppearance_fontVariationSettings;
                if (uvR31TdOyaOvpOs.rtsRj(i20)) {
                    strYxejkub = uvR31TdOyaOvpOs.yxejkub(i20);
                } else {
                    strYxejkub = null;
                }
            } else {
                strYxejkub = null;
            }
            uvR31TdOyaOvpOs.c1pvtY();
        } else {
            zEszJ2B0a = false;
            z10 = false;
            strYxejkub = null;
            strYxejkub2 = null;
        }
        UvR31Td uvR31TdBsO5Vo2 = UvR31Td.bsO5Vo(context, attributeSet, phbrmr.JQAVH.TextAppearance, i10, 0);
        if (z12) {
            z11 = z10;
        } else {
            int i21 = phbrmr.JQAVH.TextAppearance_textAllCaps;
            if (uvR31TdBsO5Vo2.rtsRj(i21)) {
                zEszJ2B0a = uvR31TdBsO5Vo2.eszJ2B0a(i21, false);
                z11 = true;
            } else {
                z11 = z10;
            }
        }
        int i22 = Build.VERSION.SDK_INT;
        int i23 = phbrmr.JQAVH.TextAppearance_textLocale;
        if (uvR31TdBsO5Vo2.rtsRj(i23)) {
            strYxejkub2 = uvR31TdBsO5Vo2.yxejkub(i23);
        }
        if (i22 >= 26) {
            int i24 = phbrmr.JQAVH.TextAppearance_fontVariationSettings;
            if (uvR31TdBsO5Vo2.rtsRj(i24)) {
                strYxejkub = uvR31TdBsO5Vo2.yxejkub(i24);
            }
        }
        if (i22 >= 28) {
            int i25 = phbrmr.JQAVH.TextAppearance_android_textSize;
            if (uvR31TdBsO5Vo2.rtsRj(i25) && uvR31TdBsO5Vo2.osx7Pl0E(i25, -1) == 0) {
                this.eszJ2B0a.setTextSize(0, 0.0f);
            }
        }
        wtGiK9b(context, uvR31TdBsO5Vo2);
        uvR31TdBsO5Vo2.c1pvtY();
        if (!z12 && z11) {
            rtsRj(zEszJ2B0a);
        }
        Typeface typeface = this.q1ORKN;
        if (typeface != null) {
            if (this.qLLw0g == -1) {
                this.eszJ2B0a.setTypeface(typeface, this.zPJpxWz);
            } else {
                this.eszJ2B0a.setTypeface(typeface);
            }
        }
        if (strYxejkub != null) {
            LNd998w.zDWsfFRp(this.eszJ2B0a, strYxejkub);
        }
        if (strYxejkub2 != null) {
            RFQ3AA8.aXYSYCVY(this.eszJ2B0a, RFQ3AA8.eszJ2B0a(strYxejkub2));
        }
        this.rjljd6i.yxejkub(attributeSet, i10);
        if (AL02fFI.eLbhX59K && this.rjljd6i.zPJpxWz() != 0) {
            int[] iArrRjljd6i = this.rjljd6i.rjljd6i();
            if (iArrRjljd6i.length > 0) {
                if (LNd998w.eszJ2B0a(this.eszJ2B0a) != -1.0f) {
                    LNd998w.aXYSYCVY(this.eszJ2B0a, this.rjljd6i.dUI84(), this.rjljd6i.osx7Pl0E(), this.rjljd6i.oZ7qYn(), 0);
                } else {
                    LNd998w.eLbhX59K(this.eszJ2B0a, iArrRjljd6i, 0);
                }
            }
        }
        UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(context, attributeSet, phbrmr.JQAVH.AppCompatTextView);
        int iUYRSwDm2 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableELbhX59K = iUYRSwDm2 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm2) : null;
        int iUYRSwDm3 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableELbhX59K2 = iUYRSwDm3 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm3) : null;
        int iUYRSwDm4 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableELbhX59K3 = iUYRSwDm4 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm4) : null;
        int iUYRSwDm5 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableELbhX59K4 = iUYRSwDm5 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm5) : null;
        int iUYRSwDm6 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableELbhX59K5 = iUYRSwDm6 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm6) : null;
        int iUYRSwDm7 = uvR31TdN84TFkA9.uYRSwDm(phbrmr.JQAVH.AppCompatTextView_drawableEndCompat, -1);
        eImdmIyv(drawableELbhX59K, drawableELbhX59K2, drawableELbhX59K3, drawableELbhX59K4, drawableELbhX59K5, iUYRSwDm7 != -1 ? w7Cnq5AXYSYCVY.eLbhX59K(context, iUYRSwDm7) : null);
        int i26 = phbrmr.JQAVH.AppCompatTextView_drawableTint;
        if (uvR31TdN84TFkA9.rtsRj(i26)) {
            androidx.core.widget.Lx1jI.oZ7qYn(this.eszJ2B0a, uvR31TdN84TFkA9.eLbhX59K(i26));
        }
        int i27 = phbrmr.JQAVH.AppCompatTextView_drawableTintMode;
        if (uvR31TdN84TFkA9.rtsRj(i27)) {
            androidx.core.widget.Lx1jI.rjljd6i(this.eszJ2B0a, RkdvoZ.ivfTYNl(uvR31TdN84TFkA9.qLLw0g(i27, -1), null));
        }
        int iOsx7Pl0E = uvR31TdN84TFkA9.osx7Pl0E(phbrmr.JQAVH.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iOsx7Pl0E2 = uvR31TdN84TFkA9.osx7Pl0E(phbrmr.JQAVH.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int i28 = phbrmr.JQAVH.AppCompatTextView_lineHeight;
        if (uvR31TdN84TFkA9.rtsRj(i28)) {
            TypedValue typedValueSMxPLer = uvR31TdN84TFkA9.sMxPLer(i28);
            if (typedValueSMxPLer == null || typedValueSMxPLer.type != 5) {
                fOsx7Pl0E = uvR31TdN84TFkA9.osx7Pl0E(i28, -1);
                iEszJ2B0a = -1;
            } else {
                iEszJ2B0a = wodoxfe.Bv3FS.eszJ2B0a(typedValueSMxPLer.data);
                fOsx7Pl0E = TypedValue.complexToFloat(typedValueSMxPLer.data);
            }
        } else {
            iEszJ2B0a = -1;
            fOsx7Pl0E = -1.0f;
        }
        uvR31TdN84TFkA9.c1pvtY();
        if (iOsx7Pl0E != -1) {
            androidx.core.widget.Lx1jI.qLLw0g(this.eszJ2B0a, iOsx7Pl0E);
        }
        if (iOsx7Pl0E2 != -1) {
            androidx.core.widget.Lx1jI.q1ORKN(this.eszJ2B0a, iOsx7Pl0E2);
        }
        if (fOsx7Pl0E != -1.0f) {
            if (iEszJ2B0a == -1) {
                androidx.core.widget.Lx1jI.uTIfLNK0(this.eszJ2B0a, (int) fOsx7Pl0E);
            } else {
                androidx.core.widget.Lx1jI.uYRSwDm(this.eszJ2B0a, iEszJ2B0a, fOsx7Pl0E);
            }
        }
    }

    public void uYRSwDm(WeakReference weakReference, Typeface typeface) {
        if (this.uTIfLNK0) {
            this.q1ORKN = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new AAnYcst(textView, typeface, this.zPJpxWz));
                } else {
                    textView.setTypeface(typeface, this.zPJpxWz);
                }
            }
        }
    }

    public final void wtGiK9b(Context context, UvR31Td uvR31Td) {
        String strYxejkub;
        this.zPJpxWz = uvR31Td.qLLw0g(phbrmr.JQAVH.TextAppearance_android_textStyle, this.zPJpxWz);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iQLLw0g = uvR31Td.qLLw0g(phbrmr.JQAVH.TextAppearance_android_textFontWeight, -1);
            this.qLLw0g = iQLLw0g;
            if (iQLLw0g != -1) {
                this.zPJpxWz &= 2;
            }
        }
        int i11 = phbrmr.JQAVH.TextAppearance_android_fontFamily;
        if (!uvR31Td.rtsRj(i11) && !uvR31Td.rtsRj(phbrmr.JQAVH.TextAppearance_fontFamily)) {
            int i12 = phbrmr.JQAVH.TextAppearance_android_typeface;
            if (uvR31Td.rtsRj(i12)) {
                this.uTIfLNK0 = false;
                int iQLLw0g2 = uvR31Td.qLLw0g(i12, 1);
                if (iQLLw0g2 == 1) {
                    this.q1ORKN = Typeface.SANS_SERIF;
                    return;
                } else if (iQLLw0g2 == 2) {
                    this.q1ORKN = Typeface.SERIF;
                    return;
                } else {
                    if (iQLLw0g2 != 3) {
                        return;
                    }
                    this.q1ORKN = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.q1ORKN = null;
        int i13 = phbrmr.JQAVH.TextAppearance_fontFamily;
        if (uvR31Td.rtsRj(i13)) {
            i11 = i13;
        }
        int i14 = this.qLLw0g;
        int i15 = this.zPJpxWz;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceZPJpxWz = uvR31Td.zPJpxWz(i11, this.zPJpxWz, new MY3jR(i14, i15, new WeakReference(this.eszJ2B0a)));
                if (typefaceZPJpxWz != null) {
                    if (i10 < 28 || this.qLLw0g == -1) {
                        this.q1ORKN = typefaceZPJpxWz;
                    } else {
                        this.q1ORKN = N1vNRFSd.eszJ2B0a(Typeface.create(typefaceZPJpxWz, 0), this.qLLw0g, (this.zPJpxWz & 2) != 0);
                    }
                }
                this.uTIfLNK0 = this.q1ORKN == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.q1ORKN != null || (strYxejkub = uvR31Td.yxejkub(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.qLLw0g == -1) {
            this.q1ORKN = Typeface.create(strYxejkub, this.zPJpxWz);
        } else {
            this.q1ORKN = N1vNRFSd.eszJ2B0a(Typeface.create(strYxejkub, 0), this.qLLw0g, (this.zPJpxWz & 2) != 0);
        }
    }

    public void yxejkub(boolean z10, int i10, int i11, int i12, int i13) {
        if (AL02fFI.eLbhX59K) {
            return;
        }
        eLbhX59K();
    }

    public ColorStateList zPJpxWz() {
        UjGBKKw ujGBKKw = this.oZ7qYn;
        if (ujGBKKw != null) {
            return ujGBKKw.eszJ2B0a;
        }
        return null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends z6zhp7pd.GU39Hcg.XbU7b {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ WeakReference eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int i11, WeakReference weakReference) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = weakReference;
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void dUI84(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.eszJ2B0a) != -1) {
                typeface = N1vNRFSd.eszJ2B0a(typeface, i10, (this.aXYSYCVY & 2) != 0);
            }
            VI3TfJlk.this.uYRSwDm(this.eLbhX59K, typeface);
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void osx7Pl0E(int i10) {
        }
    }
}
