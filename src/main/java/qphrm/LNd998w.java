package qphrm;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import g13xi.VVpVRy;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final ColorStateList aXYSYCVY;
    public final boolean dUI84;
    public final ColorStateList eLbhX59K;
    public final ColorStateList eszJ2B0a;
    public final int ivfTYNl;
    public boolean mTWLV = false;
    public final float oZ7qYn;
    public final int osx7Pl0E;
    public final float q1ORKN;
    public final boolean qLLw0g;
    public Typeface rJCQt16;
    public final float rjljd6i;
    public ColorStateList uTIfLNK0;
    public float uYRSwDm;
    public final int yxejkub;
    public final String zDWsfFRp;
    public final float zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst extends XbU7b {
        public final /* synthetic */ TextPaint aXYSYCVY;
        public final /* synthetic */ XbU7b eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;

        public AAnYcst(Context context, TextPaint textPaint, XbU7b xbU7b) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = textPaint;
            this.eLbhX59K = xbU7b;
        }

        @Override // qphrm.XbU7b
        public void aXYSYCVY(Typeface typeface, boolean z10) {
            LNd998w.this.mTWLV(this.eszJ2B0a, this.aXYSYCVY, typeface);
            this.eLbhX59K.aXYSYCVY(typeface, z10);
        }

        @Override // qphrm.XbU7b
        public void eszJ2B0a(int i10) {
            this.eLbhX59K.eszJ2B0a(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends z6zhp7pd.GU39Hcg.XbU7b {
        public final /* synthetic */ XbU7b eszJ2B0a;

        public MY3jR(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void dUI84(Typeface typeface) {
            LNd998w lNd998w = LNd998w.this;
            lNd998w.rJCQt16 = Typeface.create(typeface, lNd998w.ivfTYNl);
            LNd998w.this.mTWLV = true;
            this.eszJ2B0a.aXYSYCVY(LNd998w.this.rJCQt16, false);
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void osx7Pl0E(int i10) {
            LNd998w.this.mTWLV = true;
            this.eszJ2B0a.eszJ2B0a(i10);
        }
    }

    public LNd998w(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, VVpVRy.TextAppearance);
        q1ORKN(typedArrayObtainStyledAttributes.getDimension(VVpVRy.TextAppearance_android_textSize, 0.0f));
        qLLw0g(RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.TextAppearance_android_textColor));
        this.eszJ2B0a = RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.TextAppearance_android_textColorHint);
        this.aXYSYCVY = RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.TextAppearance_android_textColorLink);
        this.ivfTYNl = typedArrayObtainStyledAttributes.getInt(VVpVRy.TextAppearance_android_textStyle, 0);
        this.osx7Pl0E = typedArrayObtainStyledAttributes.getInt(VVpVRy.TextAppearance_android_typeface, 1);
        int iDUI84 = RFQ3AA8.dUI84(typedArrayObtainStyledAttributes, VVpVRy.TextAppearance_fontFamily, VVpVRy.TextAppearance_android_fontFamily);
        this.yxejkub = typedArrayObtainStyledAttributes.getResourceId(iDUI84, 0);
        this.zDWsfFRp = typedArrayObtainStyledAttributes.getString(iDUI84);
        this.dUI84 = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.TextAppearance_textAllCaps, false);
        this.eLbhX59K = RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, VVpVRy.TextAppearance_android_shadowColor);
        this.oZ7qYn = typedArrayObtainStyledAttributes.getFloat(VVpVRy.TextAppearance_android_shadowDx, 0.0f);
        this.rjljd6i = typedArrayObtainStyledAttributes.getFloat(VVpVRy.TextAppearance_android_shadowDy, 0.0f);
        this.zPJpxWz = typedArrayObtainStyledAttributes.getFloat(VVpVRy.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, VVpVRy.MaterialTextAppearance);
        int i11 = VVpVRy.MaterialTextAppearance_android_letterSpacing;
        this.qLLw0g = typedArrayObtainStyledAttributes2.hasValue(i11);
        this.q1ORKN = typedArrayObtainStyledAttributes2.getFloat(i11, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public void dUI84(Context context, TextPaint textPaint, XbU7b xbU7b) {
        mTWLV(context, textPaint, ivfTYNl());
        oZ7qYn(context, new AAnYcst(context, textPaint, xbU7b));
    }

    public Typeface ivfTYNl() {
        zDWsfFRp();
        return this.rJCQt16;
    }

    public void mTWLV(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceEszJ2B0a = GU39Hcg.eszJ2B0a(context, typeface);
        if (typefaceEszJ2B0a != null) {
            typeface = typefaceEszJ2B0a;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.ivfTYNl & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.uYRSwDm);
        if (this.qLLw0g) {
            textPaint.setLetterSpacing(this.q1ORKN);
        }
    }

    public void oZ7qYn(Context context, XbU7b xbU7b) {
        if (uTIfLNK0(context)) {
            osx7Pl0E(context);
        } else {
            zDWsfFRp();
        }
        int i10 = this.yxejkub;
        if (i10 == 0) {
            this.mTWLV = true;
        }
        if (this.mTWLV) {
            xbU7b.aXYSYCVY(this.rJCQt16, true);
            return;
        }
        try {
            z6zhp7pd.GU39Hcg.zPJpxWz(context, i10, new MY3jR(xbU7b), null);
        } catch (Resources.NotFoundException unused) {
            this.mTWLV = true;
            xbU7b.eszJ2B0a(1);
        } catch (Exception unused2) {
            this.mTWLV = true;
            xbU7b.eszJ2B0a(-3);
        }
    }

    public Typeface osx7Pl0E(Context context) {
        if (this.mTWLV) {
            return this.rJCQt16;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, this.yxejkub);
                this.rJCQt16 = typefaceOZ7qYn;
                if (typefaceOZ7qYn != null) {
                    this.rJCQt16 = Typeface.create(typefaceOZ7qYn, this.ivfTYNl);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        zDWsfFRp();
        this.mTWLV = true;
        return this.rJCQt16;
    }

    public void q1ORKN(float f10) {
        this.uYRSwDm = f10;
    }

    public void qLLw0g(ColorStateList colorStateList) {
        this.uTIfLNK0 = colorStateList;
    }

    public ColorStateList rjljd6i() {
        return this.uTIfLNK0;
    }

    public final boolean uTIfLNK0(Context context) {
        if (N1vNRFSd.eszJ2B0a()) {
            return true;
        }
        int i10 = this.yxejkub;
        return (i10 != 0 ? z6zhp7pd.GU39Hcg.eLbhX59K(context, i10) : null) != null;
    }

    public void uYRSwDm(Context context, TextPaint textPaint, XbU7b xbU7b) {
        yxejkub(context, textPaint, xbU7b);
        ColorStateList colorStateList = this.uTIfLNK0;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : SFMiYa.QR_KEY_BLACK);
        float f10 = this.zPJpxWz;
        float f11 = this.oZ7qYn;
        float f12 = this.rjljd6i;
        ColorStateList colorStateList2 = this.eLbhX59K;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void yxejkub(Context context, TextPaint textPaint, XbU7b xbU7b) {
        if (uTIfLNK0(context)) {
            mTWLV(context, textPaint, osx7Pl0E(context));
        } else {
            dUI84(context, textPaint, xbU7b);
        }
    }

    public final void zDWsfFRp() {
        String str;
        if (this.rJCQt16 == null && (str = this.zDWsfFRp) != null) {
            this.rJCQt16 = Typeface.create(str, this.ivfTYNl);
        }
        if (this.rJCQt16 == null) {
            int i10 = this.osx7Pl0E;
            if (i10 == 1) {
                this.rJCQt16 = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.rJCQt16 = Typeface.SERIF;
            } else if (i10 != 3) {
                this.rJCQt16 = Typeface.DEFAULT;
            } else {
                this.rJCQt16 = Typeface.MONOSPACE;
            }
            this.rJCQt16 = Typeface.create(this.rJCQt16, this.ivfTYNl);
        }
    }

    public float zPJpxWz() {
        return this.uYRSwDm;
    }
}
