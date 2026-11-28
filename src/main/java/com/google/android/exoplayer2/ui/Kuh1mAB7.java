package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Kuh1mAB7 {
    public final float aXYSYCVY;
    public int bsO5Vo;
    public float c1pvtY;
    public int ceTXybVl;
    public Rect d3penA;
    public final Paint dUI84;
    public float eImdmIyv;
    public final float eLbhX59K;
    public int eTQUrp;
    public int egsKh;
    public final float eszJ2B0a;
    public StaticLayout fk0tr;
    public StaticLayout gA0EO;
    public final float ivfTYNl;
    public float jAM6dcNA;
    public int jdF33N;
    public float mK94T;
    public int mTWLV;
    public int n84TFkA9;
    public int nyeBEo;
    public final Paint oZ7qYn;
    public final TextPaint osx7Pl0E;
    public int oyaOvpOs;
    public float q1ORKN;
    public Bitmap qLLw0g;
    public float rJCQt16;
    public CharSequence rjljd6i;
    public int rtsRj;
    public int sMxPLer;
    public int uTIfLNK0;
    public int uYRSwDm;
    public int wtGiK9b;
    public float yxejkub;
    public int z3luKc;
    public final float zDWsfFRp;
    public Layout.Alignment zPJpxWz;

    public Kuh1mAB7(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.ivfTYNl = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.zDWsfFRp = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.eszJ2B0a = fRound;
        this.aXYSYCVY = fRound;
        this.eLbhX59K = fRound;
        TextPaint textPaint = new TextPaint();
        this.osx7Pl0E = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.dUI84 = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.oZ7qYn = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public static boolean eszJ2B0a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    public void aXYSYCVY(ce98vs.AAnYcst aAnYcst, AAnYcst aAnYcst2, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aAnYcst.zYD7SXW6 == null;
        if (!z10) {
            i14 = p497q7.SFMiYa.QR_KEY_BLACK;
        } else if (TextUtils.isEmpty(aAnYcst.njNibPNp)) {
            return;
        } else {
            i14 = aAnYcst.ca3iT ? aAnYcst.bBHqyf : aAnYcst2.eLbhX59K;
        }
        if (eszJ2B0a(this.rjljd6i, aAnYcst.njNibPNp) && t3jmd7k.YcaGN.eLbhX59K(this.zPJpxWz, aAnYcst.vo5p9AUA) && this.qLLw0g == aAnYcst.zYD7SXW6 && this.q1ORKN == aAnYcst.xINpNt2d && this.uTIfLNK0 == aAnYcst.fdmP9GD && t3jmd7k.YcaGN.eLbhX59K(Integer.valueOf(this.uYRSwDm), Integer.valueOf(aAnYcst.vskcqLTQ)) && this.yxejkub == aAnYcst.pz7TsV && t3jmd7k.YcaGN.eLbhX59K(Integer.valueOf(this.mTWLV), Integer.valueOf(aAnYcst.dNE3s)) && this.rJCQt16 == aAnYcst.i2VlO && this.jAM6dcNA == aAnYcst.zigsCJW && this.rtsRj == aAnYcst2.eszJ2B0a && this.oyaOvpOs == aAnYcst2.aXYSYCVY && this.n84TFkA9 == i14 && this.sMxPLer == aAnYcst2.zDWsfFRp && this.bsO5Vo == aAnYcst2.ivfTYNl && t3jmd7k.YcaGN.eLbhX59K(this.osx7Pl0E.getTypeface(), aAnYcst2.osx7Pl0E) && this.c1pvtY == f10 && this.eImdmIyv == f11 && this.mK94T == f12 && this.eTQUrp == i10 && this.nyeBEo == i11 && this.wtGiK9b == i12 && this.jdF33N == i13) {
            zDWsfFRp(canvas, z10);
            return;
        }
        this.rjljd6i = aAnYcst.njNibPNp;
        this.zPJpxWz = aAnYcst.vo5p9AUA;
        this.qLLw0g = aAnYcst.zYD7SXW6;
        this.q1ORKN = aAnYcst.xINpNt2d;
        this.uTIfLNK0 = aAnYcst.fdmP9GD;
        this.uYRSwDm = aAnYcst.vskcqLTQ;
        this.yxejkub = aAnYcst.pz7TsV;
        this.mTWLV = aAnYcst.dNE3s;
        this.rJCQt16 = aAnYcst.i2VlO;
        this.jAM6dcNA = aAnYcst.zigsCJW;
        this.rtsRj = aAnYcst2.eszJ2B0a;
        this.oyaOvpOs = aAnYcst2.aXYSYCVY;
        this.n84TFkA9 = i14;
        this.sMxPLer = aAnYcst2.zDWsfFRp;
        this.bsO5Vo = aAnYcst2.ivfTYNl;
        this.osx7Pl0E.setTypeface(aAnYcst2.osx7Pl0E);
        this.c1pvtY = f10;
        this.eImdmIyv = f11;
        this.mK94T = f12;
        this.eTQUrp = i10;
        this.nyeBEo = i11;
        this.wtGiK9b = i12;
        this.jdF33N = i13;
        if (z10) {
            t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i);
            dUI84();
        } else {
            t3jmd7k.MY3jR.ivfTYNl(this.qLLw0g);
            osx7Pl0E();
        }
        zDWsfFRp(canvas, z10);
    }

    public final void dUI84() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.rjljd6i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.rjljd6i);
        int i10 = this.wtGiK9b - this.eTQUrp;
        int i11 = this.jdF33N - this.nyeBEo;
        this.osx7Pl0E.setTextSize(this.c1pvtY);
        int i12 = (int) ((this.c1pvtY * 0.125f) + 0.5f);
        int i13 = i12 * 2;
        int i14 = i10 - i13;
        float f10 = this.rJCQt16;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i14 = (int) (i14 * f10);
        }
        int i15 = i14;
        String str = "SubtitlePainter";
        if (i15 <= 0) {
            t3jmd7k.O5Z56VT6.rjljd6i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.eImdmIyv > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.eImdmIyv), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.sMxPLer == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i16 = 0;
            while (i16 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i16]);
                i16++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.oyaOvpOs) > 0) {
            int i17 = this.sMxPLer;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.oyaOvpOs), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.oyaOvpOs), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.zPJpxWz;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.osx7Pl0E, i15, alignment2, this.zDWsfFRp, this.ivfTYNl, true);
        this.gA0EO = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.gA0EO.getLineCount();
        int iMax2 = 0;
        int i18 = 0;
        while (i18 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.gA0EO.getLineWidth(i18)), iMax2);
            i18++;
            str = str;
        }
        String str2 = str;
        if (this.rJCQt16 == f12 || iMax2 >= i15) {
            i15 = iMax2;
        }
        int i19 = i15 + i13;
        float f13 = this.yxejkub;
        if (f13 != f12) {
            int iRound2 = Math.round(i10 * f13);
            int i20 = this.eTQUrp;
            int i21 = iRound2 + i20;
            int i22 = this.mTWLV;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.wtGiK9b);
        } else {
            iMax = ((i10 - i19) / 2) + this.eTQUrp;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            t3jmd7k.O5Z56VT6.rjljd6i(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.q1ORKN;
        if (f14 != f12) {
            if (this.uTIfLNK0 == 0) {
                iRound = Math.round(i11 * f14) + this.nyeBEo;
                int i24 = this.uYRSwDm;
                if (i24 == 2) {
                    iRound -= height;
                } else if (i24 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.gA0EO.getLineBottom(0) - this.gA0EO.getLineTop(0);
                float f15 = this.q1ORKN;
                if (f15 >= 0.0f) {
                    iRound = Math.round(f15 * lineBottom) + this.nyeBEo;
                } else {
                    iRound = Math.round((f15 + 1.0f) * lineBottom) + this.jdF33N;
                    iRound -= height;
                }
            }
            int i25 = iRound + height;
            int i26 = this.jdF33N;
            if (i25 > i26) {
                iRound = i26 - height;
            } else {
                int i27 = this.nyeBEo;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            iRound = (this.jdF33N - height) - ((int) (i11 * this.mK94T));
        }
        this.gA0EO = new StaticLayout(spannableStringBuilder, this.osx7Pl0E, i23, alignment2, this.zDWsfFRp, this.ivfTYNl, true);
        this.fk0tr = new StaticLayout(spannableStringBuilder2, this.osx7Pl0E, i23, alignment2, this.zDWsfFRp, this.ivfTYNl, true);
        this.z3luKc = iMax;
        this.egsKh = iRound;
        this.ceTXybVl = i12;
    }

    public final void eLbhX59K(Canvas canvas) {
        canvas.drawBitmap(this.qLLw0g, (Rect) null, this.d3penA, this.oZ7qYn);
    }

    public final void ivfTYNl(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.gA0EO;
        StaticLayout staticLayout2 = this.fk0tr;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.z3luKc, this.egsKh);
        if (Color.alpha(this.n84TFkA9) > 0) {
            this.dUI84.setColor(this.n84TFkA9);
            canvas2 = canvas;
            canvas2.drawRect(-this.ceTXybVl, 0.0f, staticLayout.getWidth() + this.ceTXybVl, staticLayout.getHeight(), this.dUI84);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.sMxPLer;
        if (i10 == 1) {
            this.osx7Pl0E.setStrokeJoin(Paint.Join.ROUND);
            this.osx7Pl0E.setStrokeWidth(this.eszJ2B0a);
            this.osx7Pl0E.setColor(this.bsO5Vo);
            this.osx7Pl0E.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.osx7Pl0E;
            float f10 = this.aXYSYCVY;
            float f11 = this.eLbhX59K;
            textPaint.setShadowLayer(f10, f11, f11, this.bsO5Vo);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.bsO5Vo;
            int i12 = z10 ? this.bsO5Vo : -1;
            float f12 = this.aXYSYCVY / 2.0f;
            this.osx7Pl0E.setColor(this.rtsRj);
            this.osx7Pl0E.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.osx7Pl0E.setShadowLayer(this.aXYSYCVY, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.osx7Pl0E.setShadowLayer(this.aXYSYCVY, f12, f12, i12);
        }
        this.osx7Pl0E.setColor(this.rtsRj);
        this.osx7Pl0E.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.osx7Pl0E.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    public final void osx7Pl0E() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.qLLw0g;
        int i11 = this.wtGiK9b;
        int i12 = this.eTQUrp;
        int i13 = this.jdF33N;
        int i14 = this.nyeBEo;
        float f12 = i11 - i12;
        float f13 = i12 + (this.yxejkub * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.q1ORKN * f14);
        int iRound = Math.round(f12 * this.rJCQt16);
        float f16 = this.jAM6dcNA;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.mTWLV;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.uYRSwDm;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.d3penA = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.d3penA = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.uYRSwDm;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.d3penA = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.d3penA = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    public final void zDWsfFRp(Canvas canvas, boolean z10) {
        if (z10) {
            ivfTYNl(canvas);
            return;
        }
        t3jmd7k.MY3jR.ivfTYNl(this.d3penA);
        t3jmd7k.MY3jR.ivfTYNl(this.qLLw0g);
        eLbhX59K(canvas);
    }
}
