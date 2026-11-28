package com.paytm.android.pd.scanner.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010'\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010)\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001aR\u0016\u0010+\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001aR\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00103\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/paytm/android/pd/scanner/ui/CameraCutoutLayoutV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "getLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "", "njNibPNp", "F", "cornerRadiusDp", "vo5p9AUA", "bottomGradientHeightDpSetting", "Landroid/graphics/Paint;", "gmzPK", "Landroid/graphics/Paint;", "cutoutBorderPaint", "zYD7SXW6", "cutoutContentPaint", "xINpNt2d", "bottomGradientPaint", "fdmP9GD", "ovalPaint", "vskcqLTQ", "cornerRadius", "pz7TsV", "bottomGradientHeight", "dNE3s", "I", "mWidth", "i2VlO", "mHeight", "zigsCJW", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "ca3iT", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraCutoutLayoutV2 extends FrameLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int mWidth;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Paint ovalPaint;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Paint cutoutBorderPaint;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int mHeight;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public float cornerRadiusDp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public float bottomGradientHeight;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public float bottomGradientHeightDpSetting;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public float cornerRadius;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Paint bottomGradientPaint;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Paint cutoutContentPaint;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public LottieAnimationView lottieAnimationView;
    public static final int bBHqyf = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraCutoutLayoutV2(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final LottieAnimationView getLottieView() {
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        LottieAnimationView lottieAnimationView2 = new LottieAnimationView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, 0);
        lottieAnimationView2.setLayoutParams(layoutParams);
        lottieAnimationView2.setScaleType(ImageView.ScaleType.FIT_XY);
        lottieAnimationView2.setVisibility(8);
        this.lottieAnimationView = lottieAnimationView2;
        addView(lottieAnimationView2);
        return lottieAnimationView2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, this.mWidth, this.mHeight, this.cutoutBorderPaint);
        float f10 = this.mWidth;
        float f11 = this.mHeight;
        float f12 = this.cornerRadius;
        canvas.drawRoundRect(0.0f, 0.0f, f10, f11, f12, f12, this.cutoutContentPaint);
        int i10 = this.mHeight;
        canvas.drawRect(0.0f, i10 - this.bottomGradientHeight, this.mWidth, i10, this.bottomGradientPaint);
        canvas.save();
        canvas.scale(1.0f, 2.0f, this.mWidth / 2.0f, this.mHeight / 2.0f);
        canvas.drawRect(0.0f, 0.0f, this.mWidth, this.mHeight, this.ovalPaint);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        this.mWidth = w10;
        this.mHeight = h10;
        float f10 = h10;
        this.bottomGradientPaint.setShader(new LinearGradient(0.0f, f10 - this.bottomGradientHeight, 0.0f, f10, 0, Integer.MIN_VALUE, Shader.TileMode.MIRROR));
        float f11 = f10 / 2.0f;
        float f12 = f10 * 0.65f;
        RadialGradient radialGradient = new RadialGradient(w10 / 2.0f, f11, f12 == 0.0f ? 1.0f : f12, new int[]{0, Color.parseColor("#44000000"), Color.parseColor("#88000000")}, new float[]{0.3f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        if (Build.VERSION.SDK_INT < 28) {
            this.ovalPaint.setShader(radialGradient);
        } else {
            this.ovalPaint.setShader(new ComposeShader(radialGradient, radialGradient, PorterDuff.Mode.SRC_OVER));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraCutoutLayoutV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CameraCutoutLayoutV2(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraCutoutLayoutV2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cornerRadiusDp = 30.0f;
        this.bottomGradientHeightDpSetting = 185.0f;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.cornerRadius = TypedValue.applyDimension(1, this.cornerRadiusDp, displayMetrics);
        this.bottomGradientHeight = TypedValue.applyDimension(1, this.bottomGradientHeightDpSetting, displayMetrics);
        Paint paint = new Paint(1);
        paint.setColor(p497q7.SFMiYa.QR_KEY_BLACK);
        this.cutoutBorderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.cutoutContentPaint = paint2;
        this.bottomGradientPaint = new Paint(1);
        this.ovalPaint = new Paint(1);
        setWillNotDraw(false);
        setLayerType(2, null);
    }
}
