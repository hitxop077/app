package net.one97.storefront.widgets.component.tooltip;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/OverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "holeRect", "Landroid/graphics/RectF;", "storefrontUIType", "", "getStorefrontUIType", "()Ljava/lang/String;", "setStorefrontUIType", "(Ljava/lang/String;)V", "lightThemeOverlay", "setStoreFrontUiType", "", "uiType", "setHole", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "", GAUtil.EVENT, "Landroid/view/MotionEvent;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayView extends View {
    public static final int $stable = 8;
    private RectF holeRect;
    private final String lightThemeOverlay;
    private String storefrontUIType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.storefrontUIType = "v2";
        this.lightThemeOverlay = "#B3101010";
        setLayerType(1, null);
    }

    public final String getStorefrontUIType() {
        return this.storefrontUIType;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        String str = this.lightThemeOverlay;
        Paint paint = new Paint();
        paint.setColor(Color.parseColor(str));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        RectF rectF = this.holeRect;
        if (rectF != null) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(12);
            canvas.drawRoundRect(rectF, fOsx7Pl0E, fOsx7Pl0E, paint);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RectF rectF = this.holeRect;
        if (rectF == null || !rectF.contains(event.getX(), event.getY())) {
            return super.onTouchEvent(event);
        }
        return false;
    }

    public final void setHole(RectF holeRect) {
        Intrinsics.checkNotNullParameter(holeRect, "holeRect");
        this.holeRect = holeRect;
        invalidate();
    }

    public final void setStoreFrontUiType(String uiType) {
        Intrinsics.checkNotNullParameter(uiType, "uiType");
        this.storefrontUIType = uiType;
    }

    public final void setStorefrontUIType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storefrontUIType = str;
    }
}
