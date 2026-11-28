package net.one97.paytm.vipcashback.pps.utils;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Bv3FS extends Drawable {
    public final int aXYSYCVY;
    public final Paint dUI84;
    public final float eLbhX59K;
    public final int eszJ2B0a;
    public final float ivfTYNl;
    public final Path oZ7qYn;
    public final MY3jR osx7Pl0E;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.TOP_TO_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.BOTTOM_TO_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MY3jR.LEFT_TO_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MY3jR.RIGHT_TO_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ Bv3FS(int i10, int i11, float f10, float f11, float f12, MY3jR mY3jR, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? Color.parseColor("#5A4228") : i10, (i12 & 2) != 0 ? Color.parseColor("#3D2E1E") : i11, (i12 & 4) != 0 ? 0.0f : f10, (i12 & 8) != 0 ? 30.0f : f11, (i12 & 16) != 0 ? 16.0f : f12, (i12 & 32) != 0 ? MY3jR.TOP_TO_BOTTOM : mY3jR);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        float f10 = this.ivfTYNl;
        this.oZ7qYn.reset();
        this.oZ7qYn.moveTo(this.eLbhX59K, 0.0f);
        this.oZ7qYn.lineTo(fWidth - this.eLbhX59K, 0.0f);
        float f11 = 0.3f * f10;
        float f12 = fHeight - f10;
        this.oZ7qYn.lineTo((fWidth - this.zDWsfFRp) + f11, f12);
        Path path = this.oZ7qYn;
        float f13 = this.zDWsfFRp;
        path.quadTo(fWidth - f13, fHeight, (fWidth - f13) - f10, fHeight);
        this.oZ7qYn.lineTo(this.zDWsfFRp + f10, fHeight);
        Path path2 = this.oZ7qYn;
        float f14 = this.zDWsfFRp;
        path2.quadTo(f14, fHeight, f14 - f11, f12);
        this.oZ7qYn.lineTo(this.eLbhX59K, 0.0f);
        this.oZ7qYn.close();
        canvas.drawPath(this.oZ7qYn, this.dUI84);
    }

    public final void eszJ2B0a() {
        LinearGradient linearGradient;
        LinearGradient linearGradient2;
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        Paint paint = this.dUI84;
        int i10 = AAnYcst.eszJ2B0a[this.osx7Pl0E.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                linearGradient = new LinearGradient(0.0f, fHeight, 0.0f, 0.0f, this.eszJ2B0a, this.aXYSYCVY, Shader.TileMode.CLAMP);
            } else if (i10 == 3) {
                linearGradient2 = new LinearGradient(0.0f, 0.0f, fWidth, 0.0f, this.eszJ2B0a, this.aXYSYCVY, Shader.TileMode.CLAMP);
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                linearGradient2 = new LinearGradient(fWidth, 0.0f, 0.0f, 0.0f, this.eszJ2B0a, this.aXYSYCVY, Shader.TileMode.CLAMP);
            }
            paint.setShader(linearGradient2);
        }
        linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, fHeight, this.eszJ2B0a, this.aXYSYCVY, Shader.TileMode.CLAMP);
        linearGradient2 = linearGradient;
        paint.setShader(linearGradient2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        eszJ2B0a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.dUI84.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.dUI84.setColorFilter(colorFilter);
    }

    public Bv3FS(int i10, int i11, float f10, float f11, float f12, MY3jR gradientDirection) {
        Intrinsics.checkNotNullParameter(gradientDirection, "gradientDirection");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = f10;
        this.zDWsfFRp = f11;
        this.ivfTYNl = f12;
        this.osx7Pl0E = gradientDirection;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.dUI84 = paint;
        this.oZ7qYn = new Path();
    }
}
