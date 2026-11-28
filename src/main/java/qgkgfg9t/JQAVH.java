package qgkgfg9t;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends ReplacementSpan {
    public int dNE3s;
    public final int fdmP9GD;
    public final float gmzPK;
    public boolean i2VlO;
    public final float njNibPNp;
    public int pz7TsV;
    public final int vo5p9AUA;
    public Paint.FontMetricsInt vskcqLTQ;
    public final float xINpNt2d;
    public final int zYD7SXW6;
    public static final MY3jR zigsCJW = new MY3jR(null);
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JQAVH(float f10, int i10, float f11, int i11, float f12, int i12) {
        this.njNibPNp = f10;
        this.vo5p9AUA = i10;
        this.gmzPK = f11;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = f12;
        this.fdmP9GD = i12;
    }

    public final int aXYSYCVY() {
        if (this.i2VlO) {
            return this.dNE3s;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    public final int eLbhX59K() {
        return this.fdmP9GD;
    }

    public final Paint.FontMetricsInt eszJ2B0a() {
        Paint.FontMetricsInt fontMetricsInt = this.vskcqLTQ;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontMetrics");
        return null;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        int iEszJ2B0a;
        this.i2VlO = true;
        float textSize = paint.getTextSize();
        this.vskcqLTQ = paint.getFontMetricsInt();
        if (eszJ2B0a().descent <= eszJ2B0a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.vo5p9AUA;
        if (i12 == 0) {
            f10 = this.njNibPNp * this.xINpNt2d;
        } else {
            if (i12 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            f10 = this.njNibPNp * textSize;
        }
        this.pz7TsV = Lx1jI.eszJ2B0a(f10);
        int i13 = this.zYD7SXW6;
        if (i13 == 0) {
            iEszJ2B0a = Lx1jI.eszJ2B0a(this.gmzPK * this.xINpNt2d);
        } else {
            if (i13 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            iEszJ2B0a = Lx1jI.eszJ2B0a(this.gmzPK * textSize);
        }
        this.dNE3s = iEszJ2B0a;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = eszJ2B0a().ascent;
            fontMetricsInt.descent = eszJ2B0a().descent;
            fontMetricsInt.leading = eszJ2B0a().leading;
            switch (this.fdmP9GD) {
                case 0:
                    if (fontMetricsInt.ascent > (-aXYSYCVY())) {
                        fontMetricsInt.ascent = -aXYSYCVY();
                    }
                    break;
                case 1:
                case 4:
                    if (fontMetricsInt.ascent + aXYSYCVY() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + aXYSYCVY();
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - aXYSYCVY()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - aXYSYCVY();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < aXYSYCVY()) {
                        int iAXYSYCVY = fontMetricsInt.ascent - ((aXYSYCVY() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iAXYSYCVY;
                        fontMetricsInt.descent = iAXYSYCVY + aXYSYCVY();
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown verticalAlign.");
            }
            fontMetricsInt.top = Math.min(eszJ2B0a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(eszJ2B0a().bottom, fontMetricsInt.descent);
        }
        return zDWsfFRp();
    }

    public final int zDWsfFRp() {
        if (this.i2VlO) {
            return this.pz7TsV;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }
}
