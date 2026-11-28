package net.one97.paytm.design.element.nudge;

import Kc.LNd998w;
import Nc.ECK8f;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.nudge.PaytmAnchorArrow;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0012\u001a\u00020\u00112\b\b\u0003\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010 J\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010-\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u00101R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010C\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lnet/one97/paytm/design/element/nudge/PaytmAnchorArrow;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "curvature", "LNc/ECK8f;", "direction", "", "showStroke", "", "osx7Pl0E", "(IFLNc/ECK8f;Z)V", "arrowColor", "borderColor", "setArrowColors", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "startX", SFMiYa.WIDTH, "height", "qLLw0g", "(FFF)V", "rjljd6i", "q1ORKN", "(FF)V", "zPJpxWz", "Landroid/graphics/Path;", "njNibPNp", "Lkotlin/Lazy;", "getPath", "()Landroid/graphics/Path;", "path", "vo5p9AUA", "getStrokePath", "strokePath", "Landroid/graphics/Paint;", "gmzPK", "getPaint", "()Landroid/graphics/Paint;", "paint", "zYD7SXW6", "getStrokePaint", "strokePaint", "xINpNt2d", "I", "fdmP9GD", "F", "curvatureAmount", "vskcqLTQ", "LNc/ECK8f;", "arrowDirection", "pz7TsV", "Z", "dNE3s", "getDimen1dp", "()I", "dimen1dp", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAnchorArrow extends View {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy dimen1dp;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float curvatureAmount;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy paint;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy path;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean showStroke;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy strokePath;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ECK8f arrowDirection;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int arrowColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy strokePaint;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ECK8f.values().length];
            try {
                iArr[ECK8f.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ECK8f.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmAnchorArrow(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void dUI84(PaytmAnchorArrow paytmAnchorArrow, int i10, float f10, ECK8f eCK8f, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmAnchorArrow.arrowColor;
        }
        if ((i11 & 2) != 0) {
            f10 = paytmAnchorArrow.curvatureAmount;
        }
        if ((i11 & 4) != 0) {
            eCK8f = paytmAnchorArrow.arrowDirection;
        }
        if ((i11 & 8) != 0) {
            z10 = paytmAnchorArrow.showStroke;
        }
        paytmAnchorArrow.osx7Pl0E(i10, f10, eCK8f, z10);
    }

    private final int getDimen1dp() {
        return ((Number) this.dimen1dp.getValue()).intValue();
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    private final Path getPath() {
        return (Path) this.path.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.strokePaint.getValue();
    }

    private final Path getStrokePath() {
        return (Path) this.strokePath.getValue();
    }

    public static final Path mTWLV() {
        return new Path();
    }

    public static final int oZ7qYn(PaytmAnchorArrow paytmAnchorArrow) {
        return W7Cnq5.aXYSYCVY(paytmAnchorArrow, LNd998w.dimen_1dp);
    }

    public static final Paint uTIfLNK0(Context context, PaytmAnchorArrow paytmAnchorArrow) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(RFQ3AA8.eLbhX59K(context, paytmAnchorArrow.arrowColor));
        return paint;
    }

    public static final Path uYRSwDm() {
        return new Path();
    }

    public static final Paint yxejkub(Context context, PaytmAnchorArrow paytmAnchorArrow) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.border_neutral_weak));
        paint.setStrokeWidth(paytmAnchorArrow.getDimen1dp());
        return paint;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float dimen1dp = this.showStroke ? 0.0f + getDimen1dp() : 0.0f;
        float width = getWidth();
        float height = getHeight();
        float dimen1dp2 = this.showStroke ? width - getDimen1dp() : width;
        getPath().reset();
        getStrokePath().reset();
        int i10 = MY3jR.eszJ2B0a[this.arrowDirection.ordinal()];
        if (i10 == 1) {
            rjljd6i(dimen1dp, dimen1dp2, height);
            if (this.showStroke) {
                zPJpxWz(width, height);
            }
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            qLLw0g(dimen1dp, dimen1dp2, height);
            if (this.showStroke) {
                q1ORKN(width, height);
            }
        }
        canvas.drawPath(getPath(), getPaint());
        canvas.drawPath(getStrokePath(), getStrokePaint());
    }

    public final void osx7Pl0E(int color, float curvature, ECK8f direction, boolean showStroke) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.arrowColor = color;
        this.curvatureAmount = curvature;
        this.arrowDirection = direction;
        this.showStroke = showStroke;
        if (showStroke) {
            setPadding(getDimen1dp(), getDimen1dp(), getDimen1dp(), 0);
        }
        getPaint().setColor(RFQ3AA8.eLbhX59K(getContext(), this.arrowColor));
    }

    public final void q1ORKN(float width, float height) {
        getStrokePath().moveTo(0.0f, height);
        Path strokePath = getStrokePath();
        float f10 = this.curvatureAmount;
        strokePath.lineTo(width * f10, f10 * height);
        float f11 = this.curvatureAmount;
        getStrokePath().quadTo(0.5f * width, 0.0f, (1 - f11) * width, f11 * height);
        getStrokePath().lineTo(width, height);
    }

    public final void qLLw0g(float startX, float width, float height) {
        getPath().moveTo(startX, height);
        getPath().lineTo(width, height);
        Path path = getPath();
        float f10 = this.curvatureAmount;
        path.lineTo((1 - f10) * width, f10 * height);
        float f11 = this.curvatureAmount;
        getPath().quadTo(0.5f * width, 0.0f, width * f11, height * f11);
        getPath().close();
    }

    public final void rjljd6i(float startX, float width, float height) {
        getPath().moveTo(startX, 0.0f);
        getPath().lineTo(width, 0.0f);
        Path path = getPath();
        float f10 = 1;
        float f11 = this.curvatureAmount;
        path.lineTo((f10 - f11) * width, (f10 - f11) * height);
        float f12 = this.curvatureAmount;
        getPath().quadTo(0.5f * width, height, width * f12, (f10 - f12) * height);
        getPath().close();
    }

    public final void setArrowColors(Integer arrowColor, Integer borderColor) {
        Context context = getContext();
        int i10 = Kc.RFQ3AA8.white;
        int color = context.getColor(i10);
        if (arrowColor != null) {
            color = XbU7b.eszJ2B0a.zDWsfFRp(this, arrowColor.intValue(), getContext().getColor(i10));
        }
        Context context2 = getContext();
        int i11 = Kc.RFQ3AA8.border_neutral_weak;
        int color2 = context2.getColor(i11);
        if (borderColor != null) {
            color2 = XbU7b.eszJ2B0a.zDWsfFRp(this, borderColor.intValue(), getContext().getColor(i11));
        }
        getPaint().setColor(color);
        getStrokePaint().setColor(color2);
        invalidate();
    }

    public final void zPJpxWz(float width, float height) {
        getStrokePath().moveTo(width, 0.0f);
        Path strokePath = getStrokePath();
        float f10 = 1;
        float f11 = this.curvatureAmount;
        strokePath.lineTo((f10 - f11) * width, (f10 - f11) * height);
        float f12 = this.curvatureAmount;
        getStrokePath().quadTo(0.5f * width, height, width * f12, (f10 - f12) * height);
        getStrokePath().lineTo(0.0f, 0.0f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmAnchorArrow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmAnchorArrow(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmAnchorArrow(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.path = LazyKt.lazy(new Function0() { // from class: Nc.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAnchorArrow.uYRSwDm();
            }
        });
        this.strokePath = LazyKt.lazy(new Function0() { // from class: Nc.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAnchorArrow.mTWLV();
            }
        });
        this.paint = LazyKt.lazy(new Function0() { // from class: Nc.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAnchorArrow.uTIfLNK0(context, this);
            }
        });
        this.strokePaint = LazyKt.lazy(new Function0() { // from class: Nc.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmAnchorArrow.yxejkub(context, this);
            }
        });
        this.arrowColor = Kc.RFQ3AA8.vivid_07_weak;
        this.curvatureAmount = 0.3f;
        this.arrowDirection = ECK8f.TOP;
        this.dimen1dp = LazyKt.lazy(new Function0() { // from class: Nc.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmAnchorArrow.oZ7qYn(this.njNibPNp));
            }
        });
    }
}
