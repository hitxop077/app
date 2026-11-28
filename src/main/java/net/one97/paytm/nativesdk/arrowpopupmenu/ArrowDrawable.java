package net.one97.paytm.nativesdk.arrowpopupmenu;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00102\b\b\u0001\u0010\u0019\u001a\u00020\u0003H\u0016J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/ArrowDrawable;", "Landroid/graphics/drawable/ColorDrawable;", "gravity", "", "foregroundColor", "stroke", "strokeColor", "<init>", "(IIII)V", "mPaint", "Landroid/graphics/Paint;", "mShadowPaint", "mPath", "Landroid/graphics/Path;", "mStrokePath", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "updatePath", "updateShadowPath", "draw", "canvas", "Landroid/graphics/Canvas;", "setColor", "color", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArrowDrawable extends ColorDrawable {
    public static final int ARROW_DOWN = 2;
    public static final int ARROW_UP = 1;
    private final int gravity;
    private final Paint mPaint;
    private Path mPath;
    private final Paint mShadowPaint;
    private Path mStrokePath;
    private final int stroke;
    public static final int $stable = 8;

    public ArrowDrawable(int i10, int i11, int i12, int i13) {
        this.gravity = i10;
        this.stroke = i12;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        Paint paint2 = new Paint(paint);
        this.mShadowPaint = paint2;
        paint.setColor(i11);
        paint2.setColor(i13);
    }

    private final synchronized void updatePath(Rect bounds) {
        try {
            Path path = new Path();
            this.mPath = path;
            int i10 = this.gravity;
            if (i10 == 1) {
                Intrinsics.checkNotNull(path);
                path.moveTo(this.stroke, bounds.height());
                Path path2 = this.mPath;
                Intrinsics.checkNotNull(path2);
                path2.lineTo(bounds.width() / 2.0f, this.stroke);
                Path path3 = this.mPath;
                Intrinsics.checkNotNull(path3);
                path3.lineTo(bounds.width() - this.stroke, bounds.height());
            } else if (i10 == 2) {
                Intrinsics.checkNotNull(path);
                path.moveTo(this.stroke, 0.0f);
                Path path4 = this.mPath;
                Intrinsics.checkNotNull(path4);
                path4.lineTo(bounds.width() / 2.0f, bounds.height() - this.stroke);
                Path path5 = this.mPath;
                Intrinsics.checkNotNull(path5);
                path5.lineTo(bounds.width() - this.stroke, 0.0f);
            }
            Path path6 = this.mPath;
            Intrinsics.checkNotNull(path6);
            path6.close();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final synchronized void updateShadowPath(Rect bounds) {
        try {
            Path path = new Path();
            this.mStrokePath = path;
            int i10 = this.gravity;
            if (i10 == 1) {
                Intrinsics.checkNotNull(path);
                path.moveTo(0.0f, bounds.height());
                Path path2 = this.mStrokePath;
                Intrinsics.checkNotNull(path2);
                path2.lineTo(bounds.width() / 2.0f, 0.0f);
                Path path3 = this.mStrokePath;
                Intrinsics.checkNotNull(path3);
                path3.lineTo(bounds.width(), bounds.height());
            } else if (i10 == 2) {
                Intrinsics.checkNotNull(path);
                path.moveTo(0.0f, 0.0f);
                Path path4 = this.mStrokePath;
                Intrinsics.checkNotNull(path4);
                path4.lineTo(bounds.width() / 2.0f, bounds.height());
                Path path5 = this.mStrokePath;
                Intrinsics.checkNotNull(path5);
                path5.lineTo(bounds.width(), 0.0f);
            }
            Path path6 = this.mStrokePath;
            Intrinsics.checkNotNull(path6);
            path6.close();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawColor(0);
        if (this.mPath == null) {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            updatePath(bounds);
            Rect bounds2 = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
            updateShadowPath(bounds2);
        }
        Path path = this.mStrokePath;
        Intrinsics.checkNotNull(path);
        canvas.drawPath(path, this.mShadowPaint);
        Path path2 = this.mPath;
        Intrinsics.checkNotNull(path2);
        canvas.drawPath(path2, this.mPaint);
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.mPaint.getColorFilter() != null) {
            return -3;
        }
        int color = this.mPaint.getColor() >>> 24;
        if (color != 0) {
            return color != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        updatePath(bounds);
        updateShadowPath(bounds);
    }

    @Override // android.graphics.drawable.ColorDrawable
    public void setColor(int color) {
        this.mPaint.setColor(color);
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
