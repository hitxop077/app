package net.one97.paytm.design.element.nudge;

import Kc.LNd998w;
import Kc.N1vNRFSd;
import Nc.ECK8f;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.nudge.PaytmNudgeCustomContentView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\u001b\u0010 \u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00105\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b4\u0010,¨\u00066"}, d2 = {"Lnet/one97/paytm/design/element/nudge/PaytmNudgeCustomContentView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "customView", "", "osx7Pl0E", "(Landroid/view/View;)V", "", "bgColor", "borderColor", "setBgBorderColor", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "arrowStartX", "arrowEndX", "LNc/ECK8f;", "position", "setArrowConnectorPoints", "(FFLNc/ECK8f;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "rjljd6i", "njNibPNp", "Lkotlin/Lazy;", "getDimen8dp", "()I", "dimen8dp", "Landroid/graphics/Path;", "vo5p9AUA", "getStrokePath", "()Landroid/graphics/Path;", "strokePath", "gmzPK", "getDimen1dp", "dimen1dp", "Landroid/graphics/Paint;", "zYD7SXW6", "getStrokePaint", "()Landroid/graphics/Paint;", "strokePaint", "xINpNt2d", "F", "fdmP9GD", "vskcqLTQ", "LNc/ECK8f;", "pz7TsV", "getFillPaint", "fillPaint", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmNudgeCustomContentView extends FrameLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float arrowEndX;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy dimen1dp;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy dimen8dp;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy fillPaint;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy strokePath;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ECK8f position;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float arrowStartX;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy strokePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmNudgeCustomContentView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dimen8dp = LazyKt.lazy(new Function0() { // from class: Nc.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeCustomContentView.oZ7qYn(this.njNibPNp));
            }
        });
        this.strokePath = LazyKt.lazy(new Function0() { // from class: Nc.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeCustomContentView.q1ORKN();
            }
        });
        this.dimen1dp = LazyKt.lazy(new Function0() { // from class: Nc.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeCustomContentView.dUI84(this.njNibPNp));
            }
        });
        this.strokePaint = LazyKt.lazy(new Function0() { // from class: Nc.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeCustomContentView.qLLw0g(context, this);
            }
        });
        this.position = ECK8f.TOP;
        this.fillPaint = LazyKt.lazy(new Function0() { // from class: Nc.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeCustomContentView.zPJpxWz(context);
            }
        });
        setBackground(RFQ3AA8.osx7Pl0E(context, N1vNRFSd.nudge_content_rounded_bg));
        setPadding(getDimen8dp(), getDimen8dp(), getDimen8dp(), getDimen8dp());
    }

    public static final int dUI84(PaytmNudgeCustomContentView paytmNudgeCustomContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeCustomContentView, LNd998w.dimen_1dp);
    }

    private final int getDimen1dp() {
        return ((Number) this.dimen1dp.getValue()).intValue();
    }

    private final int getDimen8dp() {
        return ((Number) this.dimen8dp.getValue()).intValue();
    }

    private final Paint getFillPaint() {
        return (Paint) this.fillPaint.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.strokePaint.getValue();
    }

    private final Path getStrokePath() {
        return (Path) this.strokePath.getValue();
    }

    public static final int oZ7qYn(PaytmNudgeCustomContentView paytmNudgeCustomContentView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeCustomContentView, LNd998w.dimen_8dp);
    }

    public static final Path q1ORKN() {
        return new Path();
    }

    public static final Paint qLLw0g(Context context, PaytmNudgeCustomContentView paytmNudgeCustomContentView) {
        Paint paint = new Paint(1);
        paint.setColor(RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.white));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(paytmNudgeCustomContentView.getDimen1dp());
        return paint;
    }

    public static final Paint zPJpxWz(Context context) {
        Paint paint = new Paint(1);
        paint.setColor(RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.bright_sky_blue));
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        rjljd6i(canvas);
        super.onDraw(canvas);
    }

    public final void osx7Pl0E(View customView) {
        addView(customView, new FrameLayout.LayoutParams(-2, -2));
    }

    public final void rjljd6i(Canvas canvas) {
        getStrokePath().reset();
        getStrokePath().moveTo(this.arrowStartX, 0.0f);
        getStrokePath().lineTo(this.arrowEndX, 0.0f);
        getStrokePath().close();
        canvas.drawPath(getStrokePath(), getFillPaint());
    }

    public final void setArrowConnectorPoints(float arrowStartX, float arrowEndX, ECK8f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.arrowStartX = arrowStartX;
        this.arrowEndX = arrowEndX;
        this.position = position;
        invalidate();
    }

    public final void setBgBorderColor(Integer bgColor, Integer borderColor) {
        Drawable background = getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable == null) {
            return;
        }
        Context context = getContext();
        int i10 = Kc.RFQ3AA8.white;
        int color = context.getColor(i10);
        if (bgColor != null) {
            color = XbU7b.eszJ2B0a.zDWsfFRp(this, bgColor.intValue(), getContext().getColor(i10));
        }
        Context context2 = getContext();
        int i11 = Kc.RFQ3AA8.border_neutral_weak;
        int color2 = context2.getColor(i11);
        if (borderColor != null) {
            color2 = XbU7b.eszJ2B0a.zDWsfFRp(this, borderColor.intValue(), getContext().getColor(i11));
        }
        gradientDrawable.setColor(color);
        gradientDrawable.setStroke(getDimen1dp(), color2);
        setBackground(gradientDrawable);
    }
}
