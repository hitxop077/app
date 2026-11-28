package com.paytmbank.oauth.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p498q8.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R*\u00101\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u001cR\u0016\u00109\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u001cR\u0016\u0010;\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u001c¨\u0006<"}, d2 = {"Lcom/paytmbank/oauth/view/CircleProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setUpUi", "(Landroid/util/AttributeSet;)V", "color", "setBgColor", "(I)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "njNibPNp", "F", "backgroundWidth", "vo5p9AUA", "progressWidth", "gmzPK", "I", "bgColor", "zYD7SXW6", "progressColor", "Landroid/graphics/Paint;", "xINpNt2d", "Landroid/graphics/Paint;", "backgroundPaint", "fdmP9GD", "progressPaint", "value", "vskcqLTQ", "getProgress", "()F", "setProgress", "(F)V", "progress", "Landroid/graphics/RectF;", "pz7TsV", "Landroid/graphics/RectF;", "oval", "dNE3s", "centerX", "i2VlO", "centerY", "zigsCJW", "radius", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CircleProgressBar extends View {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public float centerX;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Paint progressPaint;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int bgColor;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float centerY;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final float backgroundWidth;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final RectF oval;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final float progressWidth;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Paint backgroundPaint;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float radius;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setUpUi(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, Bv3FS.CircleProgressBar);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(Bv3FS.CircleProgressBar_oauthBgColor);
            if (!TextUtils.isEmpty(string)) {
                this.bgColor = Color.parseColor(string);
            }
            String string2 = typedArrayObtainStyledAttributes.getString(Bv3FS.CircleProgressBar_oauthProgressColor);
            if (!TextUtils.isEmpty(string2)) {
                this.progressColor = Color.parseColor(string2);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final float getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawCircle(this.centerX, this.centerY, this.radius, this.backgroundPaint);
        canvas.drawArc(this.oval, 270.0f, this.progress * 360.0f, false, this.progressPaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        float f10 = 2;
        float f11 = w10 / f10;
        this.centerX = f11;
        float f12 = h10 / f10;
        this.centerY = f12;
        float f13 = f11 - this.progressWidth;
        this.radius = f13;
        this.oval.set(f11 - f13, f12 - f13, f11 + f13, f12 + f13);
        super.onSizeChanged(w10, h10, oldw, oldh);
    }

    public final void setBgColor(int color) {
        this.backgroundPaint.setColor(color);
        invalidate();
    }

    public final void setProgress(float f10) {
        this.progress = f10;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.backgroundWidth = 12.0f;
        this.progressWidth = 12.0f;
        this.bgColor = Color.parseColor("#e2ebee");
        this.progressColor = Color.parseColor("#21c17a");
        setUpUi(attributeSet);
        Paint paint = new Paint();
        paint.setColor(this.bgColor);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(12.0f);
        paint.setAntiAlias(true);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(this.progressColor);
        paint2.setStyle(style);
        paint2.setStrokeWidth(12.0f);
        paint2.setAntiAlias(true);
        this.progressPaint = paint2;
        this.oval = new RectF();
    }

    public /* synthetic */ CircleProgressBar(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
