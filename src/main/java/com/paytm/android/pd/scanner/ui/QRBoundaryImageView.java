package com.paytm.android.pd.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0018\u001a\u00020\r2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0014¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/paytm/android/pd/scanner/ui/QRBoundaryImageView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "qrResource", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Landroid/graphics/Point;", "newPoints", "", "revealSpeed", "boundarySpeed", "Lkotlin/Function0;", "onAnimationEnd", "setPointsWithSmoothAnimation", "([Landroid/graphics/Point;JJLkotlin/jvm/functions/Function0;)V", "startAnimation", "setQrAtCenterInstantly", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Pair;", "", "ivfTYNl", "(Landroid/content/Context;)Lkotlin/Pair;", "onDetachedFromWindow", "()V", "Landroid/graphics/Bitmap;", "njNibPNp", "Landroid/graphics/Bitmap;", "originalBitmap", "vo5p9AUA", "[Landroid/graphics/Point;", "points", "Landroid/animation/ValueAnimator;", "gmzPK", "Landroid/animation/ValueAnimator;", "animator", "Landroid/animation/Animator;", "zYD7SXW6", "Landroid/animation/Animator;", "revealAnimator", "Landroid/graphics/Matrix;", "xINpNt2d", "Landroid/graphics/Matrix;", "matrix", "Landroid/graphics/Paint;", "fdmP9GD", "Landroid/graphics/Paint;", "paint", "vskcqLTQ", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRBoundaryImageView extends View {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ValueAnimator animator;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Bitmap originalBitmap;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Point[] points;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Matrix matrix;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Animator revealAnimator;
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            QRBoundaryImageView.this.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ Function0 eszJ2B0a;

        public RFQ3AA8(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Function0 function0 = this.eszJ2B0a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRBoundaryImageView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void dUI84(Point[] pointArr, Point[] pointArr2, Point[] pointArr3, QRBoundaryImageView qRBoundaryImageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        int length = pointArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Point point = pointArr[i10];
            Point point2 = pointArr2[i10];
            int i11 = point2.x;
            Point point3 = pointArr3[i10];
            point.x = (int) (i11 + ((point3.x - i11) * animatedFraction));
            int i12 = point2.y;
            point.y = (int) (i12 + ((point3.y - i12) * animatedFraction));
        }
        qRBoundaryImageView.invalidate();
    }

    public static final void oZ7qYn(QRBoundaryImageView qRBoundaryImageView, Bitmap bitmap, Function0 function0) {
        Point[] pointArr;
        if (!qRBoundaryImageView.isAttachedToWindow() || (pointArr = qRBoundaryImageView.points) == null) {
            return;
        }
        Context context = qRBoundaryImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair pairIvfTYNl = qRBoundaryImageView.ivfTYNl(context);
        float fFloatValue = ((Number) pairIvfTYNl.component1()).floatValue();
        float fFloatValue2 = ((Number) pairIvfTYNl.component2()).floatValue();
        float width = bitmap.getWidth() / bitmap.getHeight();
        float f10 = qRBoundaryImageView.getContext().getResources().getDisplayMetrics().density * 167.0f;
        float f11 = f10 / width;
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        int i10 = (int) (fFloatValue - f12);
        int i11 = (int) (fFloatValue2 - f13);
        pointArr[0].set(i10, i11);
        int i12 = (int) (fFloatValue + f12);
        pointArr[1].set(i12, i11);
        int i13 = (int) (fFloatValue2 + f13);
        pointArr[2].set(i12, i13);
        pointArr[3].set(i10, i13);
        qRBoundaryImageView.setVisibility(0);
        qRBoundaryImageView.invalidate();
        function0.invoke();
    }

    public static final void osx7Pl0E(final QRBoundaryImageView qRBoundaryImageView, Point[] pointArr, long j10, long j11, Function0 function0) {
        final Point[] pointArr2;
        if (qRBoundaryImageView.isAttachedToWindow()) {
            Point point = pointArr[0];
            int i10 = point.x;
            Point point2 = pointArr[2];
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(qRBoundaryImageView, (i10 + point2.x) / 2, (point.y + point2.y) / 2, 0.0f, (float) Math.hypot(qRBoundaryImageView.getWidth(), qRBoundaryImageView.getHeight()));
            animatorCreateCircularReveal.setDuration(j10);
            animatorCreateCircularReveal.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorCreateCircularReveal.addListener(qRBoundaryImageView.new AAnYcst());
            qRBoundaryImageView.revealAnimator = animatorCreateCircularReveal;
            Bitmap bitmap = qRBoundaryImageView.originalBitmap;
            if (bitmap == null || (pointArr2 = qRBoundaryImageView.points) == null) {
                return;
            }
            Context context = qRBoundaryImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pairIvfTYNl = qRBoundaryImageView.ivfTYNl(context);
            float fFloatValue = ((Number) pairIvfTYNl.component1()).floatValue();
            float fFloatValue2 = ((Number) pairIvfTYNl.component2()).floatValue();
            float width = bitmap.getWidth() / bitmap.getHeight();
            float f10 = qRBoundaryImageView.getContext().getResources().getDisplayMetrics().density * 167.0f;
            float f11 = f10 / width;
            float f12 = f10 / 2.0f;
            float f13 = f11 / 2.0f;
            int i11 = (int) (fFloatValue - f12);
            int i12 = (int) (fFloatValue2 - f13);
            int i13 = (int) (fFloatValue + f12);
            int i14 = (int) (fFloatValue2 + f13);
            final Point[] pointArr3 = {new Point(i11, i12), new Point(i13, i12), new Point(i13, i14), new Point(i11, i14)};
            ArrayList arrayList = new ArrayList(pointArr2.length);
            for (Point point3 : pointArr2) {
                arrayList.add(new Point(point3.x, point3.y));
            }
            final Point[] pointArr4 = (Point[]) arrayList.toArray(new Point[0]);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(j11);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.XbU7b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    QRBoundaryImageView.dUI84(pointArr2, pointArr4, pointArr3, qRBoundaryImageView, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new RFQ3AA8(function0));
            qRBoundaryImageView.animator = valueAnimatorOfFloat;
            Animator animator = qRBoundaryImageView.revealAnimator;
            if (animator != null) {
                animator.start();
            }
            qRBoundaryImageView.postDelayed(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    QRBoundaryImageView.setPointsWithSmoothAnimation$lambda$7$lambda$6(this.njNibPNp);
                }
            }, 350L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setPointsWithSmoothAnimation$default(QRBoundaryImageView qRBoundaryImageView, Point[] pointArr, long j10, long j11, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 500;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = 300;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        qRBoundaryImageView.setPointsWithSmoothAnimation(pointArr, j12, j13, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPointsWithSmoothAnimation$lambda$7$lambda$6(QRBoundaryImageView qRBoundaryImageView) {
        ValueAnimator valueAnimator = qRBoundaryImageView.animator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public final Pair ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return new Pair(Float.valueOf(displayMetrics.widthPixels / 2.0f), Float.valueOf(displayMetrics.heightPixels / 2.0f));
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        int i10 = insetsIgnoringVisibility.left + insetsIgnoringVisibility.right;
        int i11 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        Rect bounds = currentWindowMetrics.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return new Pair(Float.valueOf((bounds.width() - i10) / 2.0f), Float.valueOf((bounds.height() - i11) / 2.0f));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.originalBitmap = null;
        this.points = null;
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Animator animator = this.revealAnimator;
        if (animator != null) {
            animator.cancel();
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.originalBitmap;
        Point[] pointArr = this.points;
        if (bitmap == null || pointArr == null || pointArr.length != 4) {
            return;
        }
        float[] fArr = {0.0f, 0.0f, bitmap.getWidth(), 0.0f, bitmap.getWidth(), bitmap.getHeight(), 0.0f, bitmap.getHeight()};
        Point point = pointArr[0];
        float f10 = point.x;
        float f11 = point.y;
        Point point2 = pointArr[1];
        float f12 = point2.x;
        float f13 = point2.y;
        Point point3 = pointArr[2];
        float f14 = point3.x;
        float f15 = point3.y;
        Point point4 = pointArr[3];
        this.matrix.setPolyToPoly(fArr, 0, new float[]{f10, f11, f12, f13, f14, f15, point4.x, point4.y}, 0, 4);
        canvas.save();
        canvas.concat(this.matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.paint);
        canvas.restore();
    }

    public final void setPointsWithSmoothAnimation(final Point[] newPoints, final long revealSpeed, final long boundarySpeed, final Function0<Unit> onAnimationEnd) {
        if (newPoints == null || newPoints.length != 4) {
            return;
        }
        this.points = newPoints;
        invalidate();
        setVisibility(4);
        post(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                QRBoundaryImageView.osx7Pl0E(this.njNibPNp, newPoints, revealSpeed, boundarySpeed, onAnimationEnd);
            }
        });
    }

    public final void setQrAtCenterInstantly(final Function0<Unit> startAnimation) {
        Intrinsics.checkNotNullParameter(startAnimation, "startAnimation");
        final Bitmap bitmap = this.originalBitmap;
        if (bitmap == null) {
            return;
        }
        if (this.points == null) {
            Point[] pointArr = new Point[4];
            for (int i10 = 0; i10 < 4; i10++) {
                pointArr[i10] = new Point(0, 0);
            }
            this.points = pointArr;
        }
        post(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                QRBoundaryImageView.oZ7qYn(this.njNibPNp, bitmap, startAnimation);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRBoundaryImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QRBoundaryImageView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ QRBoundaryImageView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? p760z3.Lx1jI.qr_dummy_182 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRBoundaryImageView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        new BitmapFactory.Options().inScaled = false;
        this.originalBitmap = BitmapFactory.decodeResource(getResources(), i11);
        this.matrix = new Matrix();
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        this.paint = paint;
    }
}
