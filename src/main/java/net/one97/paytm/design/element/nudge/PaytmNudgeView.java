package net.one97.paytm.design.element.nudge;

import Kc.LNd998w;
import Nc.AAnYcst;
import Nc.ECK8f;
import Pc.W7Cnq5;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.network.utils.RedirectTrail;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.nudge.PaytmNudgeView;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J}\u0010)\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001a2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b)\u0010*J\u001f\u0010/\u001a\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b1\u0010\u0016J\r\u00102\u001a\u00020\u0017¢\u0006\u0004\b2\u0010\u0019J1\u00103\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\t0\t¢\u0006\u0004\b3\u0010\fR\u0016\u00106\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010CR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010CR\u0016\u0010 \u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010CR\u001b\u0010K\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@R\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010>\u001a\u0004\bN\u0010OR\u001b\u0010S\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010>\u001a\u0004\bR\u0010OR\u0016\u0010U\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010CR\u0016\u0010W\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010CR\u0016\u0010Y\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010CR\u0016\u0010[\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010CR\u001b\u0010^\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010>\u001a\u0004\b]\u0010@R\u0016\u0010`\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010CR\u0016\u0010b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010CR\u001b\u0010e\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010>\u001a\u0004\bd\u0010\u000eR\u001b\u0010h\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010>\u001a\u0004\bg\u0010\u000eR\u001b\u0010k\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010>\u001a\u0004\bj\u0010\u000eR\u001b\u0010n\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010>\u001a\u0004\bm\u0010\u000eR\u001b\u0010q\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010>\u001a\u0004\bp\u0010\u000eR\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010sR\u001b\u0010y\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010>\u001a\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010>\u001a\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010>\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, d2 = {"Lnet/one97/paytm/design/element/nudge/PaytmNudgeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParamsForTooltip", "()Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/Pair;", "", "getTooltipMarginsForFixedType", "()Lkotlin/Pair;", "rJCQt16", "()I", "mTWLV", "", "jAM6dcNA", "()V", "Landroid/graphics/Canvas;", "canvas", "eTQUrp", "(Landroid/graphics/Canvas;)V", "LNc/ECK8f;", "n84TFkA9", "()LNc/ECK8f;", "", "anchorX", "anchorY", "anchorWidth", "anchorHeight", "screenWidth", "screenHeight", "initialPosition", "LNc/MY3jR;", "nudgeArrowPosition", "tooltipColor", "LNc/AAnYcst;", "nudgeType", "bgColor", "borderColor", "wtGiK9b", "(FFFFFFLNc/ECK8f;LNc/MY3jR;ILNc/AAnYcst;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/graphics/drawable/Drawable;", "centerImageDrawable", "Landroid/view/View;", "content", "uYRSwDm", "(Landroid/graphics/drawable/Drawable;Landroid/view/View;)V", "onDraw", "getTooltipPosition", "getTooltipDimensions", "njNibPNp", "LNc/ECK8f;", "position", "vo5p9AUA", "LNc/AAnYcst;", "gmzPK", "LNc/MY3jR;", "zYD7SXW6", "I", "xINpNt2d", "Lkotlin/Lazy;", "getCornerRadius", "()F", "cornerRadius", "fdmP9GD", "F", "vskcqLTQ", "pz7TsV", "dNE3s", "i2VlO", "zigsCJW", "ca3iT", "getScreenPadding", "screenPadding", "Landroid/graphics/Path;", "bBHqyf", "getPath", "()Landroid/graphics/Path;", "path", "xnFvJEz", "getStrokePath", "strokePath", "cOkM2", "tooltipWidth", "sRtu3PUY", "tooltipHeight", "ytgMq", "tooltipX", "lw3QOa", "tooltipY", "qLTwSRg", "getHighlightRadius", "highlightRadius", "kEFka3", "anchorCenterX", "nhkrxQ", "anchorCenterY", "gzG2nSGx", "getDimen1dp", "dimen1dp", "aunfN", "getDimen48dp", "dimen48dp", "lxTJQA", "getDimen4dp", "dimen4dp", "c7YX1WU9", "getDimen12dp", "dimen12dp", "unpHX", "getDimen8dp", "dimen8dp", "jac3rpKK", "Ljava/lang/Integer;", "egwiL", "Landroid/graphics/Paint;", "hPPIn", "getPaint", "()Landroid/graphics/Paint;", "paint", "Landroid/widget/ImageView;", "tEbMphw", "getCenterIconView", "()Landroid/widget/ImageView;", "centerIconView", "Lnet/one97/paytm/design/element/nudge/PaytmAnchorArrow;", "vzUOf", "getArrowView", "()Lnet/one97/paytm/design/element/nudge/PaytmAnchorArrow;", "arrowView", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmNudgeView extends FrameLayout {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy dimen48dp;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy path;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy dimen12dp;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public float tooltipWidth;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy screenPadding;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public float anchorHeight;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Integer borderColor;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public float anchorX;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Nc.MY3jR nudgeArrowPosition;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy dimen1dp;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy paint;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float screenWidth;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Integer bgColor;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public float anchorCenterX;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public float tooltipY;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy dimen4dp;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public float anchorCenterY;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ECK8f position;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public float anchorWidth;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy highlightRadius;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public float tooltipHeight;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy centerIconView;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy dimen8dp;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AAnYcst nudgeType;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public float anchorY;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy arrowView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy cornerRadius;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy strokePath;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public float tooltipX;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int tooltipColor;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public float screenHeight;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.FLOATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.FIXED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.CUSTOM_VIEW_FLOATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[ECK8f.values().length];
            try {
                iArr2[ECK8f.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ECK8f.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Nc.MY3jR.values().length];
            try {
                iArr3[Nc.MY3jR.LEADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Nc.MY3jR.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[Nc.MY3jR.TRAILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmNudgeView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.nudgeArrowPosition = Nc.MY3jR.CENTER;
        this.tooltipColor = RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.vivid_07_weak);
        this.cornerRadius = LazyKt.lazy(new Function0() { // from class: Nc.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmNudgeView.oyaOvpOs(this.njNibPNp));
            }
        });
        this.screenPadding = LazyKt.lazy(new Function0() { // from class: Nc.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmNudgeView.z3luKc(this.njNibPNp));
            }
        });
        this.path = LazyKt.lazy(new Function0() { // from class: Nc.YcaGN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeView.fk0tr();
            }
        });
        this.strokePath = LazyKt.lazy(new Function0() { // from class: Nc.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeView.egsKh();
            }
        });
        this.highlightRadius = LazyKt.lazy(new Function0() { // from class: Nc.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmNudgeView.nyeBEo(this.njNibPNp));
            }
        });
        this.dimen1dp = LazyKt.lazy(new Function0() { // from class: Nc.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeView.sMxPLer(this.njNibPNp));
            }
        });
        this.dimen48dp = LazyKt.lazy(new Function0() { // from class: Nc.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeView.c1pvtY(this.njNibPNp));
            }
        });
        this.dimen4dp = LazyKt.lazy(new Function0() { // from class: Nc.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeView.eImdmIyv(this.njNibPNp));
            }
        });
        this.dimen12dp = LazyKt.lazy(new Function0() { // from class: Nc.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeView.bsO5Vo(this.njNibPNp));
            }
        });
        this.dimen8dp = LazyKt.lazy(new Function0() { // from class: Nc.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmNudgeView.mK94T(this.njNibPNp));
            }
        });
        this.paint = LazyKt.lazy(new Function0() { // from class: Nc.QChIE25g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeView.gA0EO(this.njNibPNp);
            }
        });
        this.centerIconView = LazyKt.lazy(new Function0() { // from class: Nc.UvR31Td
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeView.rtsRj(context, this);
            }
        });
        this.arrowView = LazyKt.lazy(new Function0() { // from class: Nc.O0DWnU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmNudgeView.yxejkub(context, this);
            }
        });
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        setBackground(null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = getDimen1dp();
        setLayoutParams(layoutParams);
    }

    public static final int bsO5Vo(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_12dp);
    }

    public static final int c1pvtY(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_48dp);
    }

    public static final int eImdmIyv(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_4dp);
    }

    public static final Path egsKh() {
        return new Path();
    }

    public static final Path fk0tr() {
        return new Path();
    }

    public static final Paint gA0EO(PaytmNudgeView paytmNudgeView) {
        Paint paint = new Paint(1);
        paint.setColor(paytmNudgeView.tooltipColor);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    private final PaytmAnchorArrow getArrowView() {
        return (PaytmAnchorArrow) this.arrowView.getValue();
    }

    private final ImageView getCenterIconView() {
        return (ImageView) this.centerIconView.getValue();
    }

    private final float getCornerRadius() {
        return ((Number) this.cornerRadius.getValue()).floatValue();
    }

    private final int getDimen12dp() {
        return ((Number) this.dimen12dp.getValue()).intValue();
    }

    private final int getDimen1dp() {
        return ((Number) this.dimen1dp.getValue()).intValue();
    }

    private final int getDimen48dp() {
        return ((Number) this.dimen48dp.getValue()).intValue();
    }

    private final int getDimen4dp() {
        return ((Number) this.dimen4dp.getValue()).intValue();
    }

    private final int getDimen8dp() {
        return ((Number) this.dimen8dp.getValue()).intValue();
    }

    private final float getHighlightRadius() {
        return ((Number) this.highlightRadius.getValue()).floatValue();
    }

    private final ViewGroup.LayoutParams getLayoutParamsForTooltip() {
        Pair<Integer, Integer> tooltipMarginsForFixedType = getTooltipMarginsForFixedType();
        int iIntValue = tooltipMarginsForFixedType.component1().intValue();
        int iIntValue2 = tooltipMarginsForFixedType.component2().intValue();
        AAnYcst aAnYcst = this.nudgeType;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iIntValue;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iIntValue2;
            return layoutParams;
        }
        if (i10 == 2) {
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams2.setMarginStart(iIntValue);
            layoutParams2.setMarginEnd(iIntValue);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iIntValue2;
            return layoutParams2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = iIntValue;
        layoutParams3.topMargin = iIntValue2;
        return layoutParams3;
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    private final Path getPath() {
        return (Path) this.path.getValue();
    }

    private final float getScreenPadding() {
        return ((Number) this.screenPadding.getValue()).floatValue();
    }

    private final Path getStrokePath() {
        return (Path) this.strokePath.getValue();
    }

    private final Pair<Integer, Integer> getTooltipMarginsForFixedType() {
        AAnYcst aAnYcst = this.nudgeType;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return TuplesKt.to(Integer.valueOf(getDimen4dp()), Integer.valueOf((int) this.tooltipY));
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return TuplesKt.to(Integer.valueOf(rJCQt16()), Integer.valueOf((int) this.tooltipY));
    }

    public static /* synthetic */ void jdF33N(PaytmNudgeView paytmNudgeView, float f10, float f11, float f12, float f13, float f14, float f15, ECK8f eCK8f, Nc.MY3jR mY3jR, int i10, AAnYcst aAnYcst, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 64) != 0) {
            eCK8f = null;
        }
        if ((i11 & 256) != 0) {
            i10 = RFQ3AA8.eLbhX59K(paytmNudgeView.getContext(), Kc.RFQ3AA8.vivid_07_weak);
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            aAnYcst = AAnYcst.FLOATING;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            num = null;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            num2 = null;
        }
        paytmNudgeView.wtGiK9b(f10, f11, f12, f13, f14, f15, eCK8f, mY3jR, i10, aAnYcst, num, num2);
    }

    public static final int mK94T(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_8dp);
    }

    public static final float nyeBEo(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_26dp);
    }

    public static final float oyaOvpOs(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_16dp);
    }

    public static final ImageView rtsRj(Context context, PaytmNudgeView paytmNudgeView) {
        ImageView imageView = new ImageView(context);
        imageView.setImageTintList(RFQ3AA8.zDWsfFRp(context, Kc.RFQ3AA8.white));
        int iMin = (int) Math.min(paytmNudgeView.anchorWidth, paytmNudgeView.anchorHeight);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, iMin);
        layoutParams.gravity = 0;
        layoutParams.leftMargin = (int) (paytmNudgeView.anchorCenterX - (layoutParams.width / 2));
        layoutParams.topMargin = (int) (paytmNudgeView.anchorCenterY - (layoutParams.height / 2));
        layoutParams.bottomMargin = (int) paytmNudgeView.getHighlightRadius();
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public static final int sMxPLer(PaytmNudgeView paytmNudgeView) {
        return W7Cnq5.aXYSYCVY(paytmNudgeView, LNd998w.dimen_1dp);
    }

    public static final PaytmAnchorArrow yxejkub(Context context, PaytmNudgeView paytmNudgeView) {
        int i10;
        ECK8f eCK8f;
        PaytmAnchorArrow paytmAnchorArrow = new PaytmAnchorArrow(context, null, 0, 6, null);
        AAnYcst aAnYcst = paytmNudgeView.nudgeType;
        ECK8f eCK8f2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        int i11 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i11 == 1 || i11 == 2) {
            i10 = Kc.RFQ3AA8.vivid_07_weak;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = Kc.RFQ3AA8.white;
        }
        ECK8f eCK8f3 = paytmNudgeView.position;
        if (eCK8f3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("position");
            eCK8f3 = null;
        }
        int i12 = MY3jR.aXYSYCVY[eCK8f3.ordinal()];
        if (i12 == 1) {
            eCK8f = ECK8f.TOP;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            eCK8f = ECK8f.BOTTOM;
        }
        ECK8f eCK8f4 = eCK8f;
        AAnYcst aAnYcst2 = paytmNudgeView.nudgeType;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst2 = null;
        }
        AAnYcst aAnYcst3 = AAnYcst.CUSTOM_VIEW_FLOATING;
        PaytmAnchorArrow.dUI84(paytmAnchorArrow, i10, 0.0f, eCK8f4, aAnYcst2 == aAnYcst3, 2, null);
        AAnYcst aAnYcst4 = paytmNudgeView.nudgeType;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst4 = null;
        }
        if (aAnYcst4 == aAnYcst3) {
            paytmAnchorArrow.setArrowColors(paytmNudgeView.bgColor, paytmNudgeView.borderColor);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(paytmNudgeView.getDimen12dp(), paytmNudgeView.getDimen8dp());
        AAnYcst aAnYcst5 = paytmNudgeView.nudgeType;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst5 = null;
        }
        int dimen1dp = aAnYcst5 == aAnYcst3 ? paytmNudgeView.getDimen1dp() : 0;
        ECK8f eCK8f5 = paytmNudgeView.position;
        if (eCK8f5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("position");
        } else {
            eCK8f2 = eCK8f5;
        }
        layoutParams.topMargin = eCK8f2 == ECK8f.BOTTOM ? ((int) (paytmNudgeView.anchorY + paytmNudgeView.anchorHeight)) + dimen1dp : ((int) (paytmNudgeView.tooltipY + paytmNudgeView.tooltipHeight)) - dimen1dp;
        layoutParams.setMarginStart(paytmNudgeView.mTWLV());
        paytmAnchorArrow.setLayoutParams(layoutParams);
        return paytmAnchorArrow;
    }

    public static final float z3luKc(PaytmNudgeView paytmNudgeView) {
        return paytmNudgeView.getDimen4dp() * 2;
    }

    public final void eTQUrp(Canvas canvas) {
        Float f10;
        float highlightRadius = this.anchorCenterX - getHighlightRadius();
        float highlightRadius2 = this.anchorCenterX + getHighlightRadius();
        ECK8f eCK8f = this.position;
        if (eCK8f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("position");
            eCK8f = null;
        }
        int i10 = MY3jR.aXYSYCVY[eCK8f.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getPath().reset();
            float fAXYSYCVY = this.anchorCenterY - W7Cnq5.aXYSYCVY(this, LNd998w.dimen_6dp);
            float f11 = this.tooltipHeight + this.tooltipY;
            getPath().moveTo(highlightRadius, fAXYSYCVY);
            Float fValueOf = Float.valueOf(highlightRadius - 80.0f);
            if (fValueOf.floatValue() <= this.tooltipX + getCornerRadius()) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : this.tooltipX + getCornerRadius();
            Float fValueOf2 = Float.valueOf(80.0f + highlightRadius2);
            f10 = fValueOf2.floatValue() < (this.tooltipX + this.tooltipWidth) - getCornerRadius() ? fValueOf2 : null;
            float fFloatValue2 = f10 != null ? f10.floatValue() : (this.tooltipX + this.tooltipWidth) - getCornerRadius();
            getPath().cubicTo(highlightRadius, fAXYSYCVY, highlightRadius, (fAXYSYCVY - getHighlightRadius()) + 10.0f, fFloatValue, f11);
            getPath().lineTo(fFloatValue2, f11);
            getPath().cubicTo(fFloatValue2, f11, highlightRadius2, (fAXYSYCVY - getHighlightRadius()) + 10.0f, highlightRadius2, fAXYSYCVY);
            getPath().close();
            canvas.drawPath(getPath(), getPaint());
            canvas.drawCircle(this.anchorCenterX, fAXYSYCVY, getHighlightRadius(), getPaint());
            return;
        }
        getPath().reset();
        getPath().moveTo(highlightRadius, this.anchorCenterY);
        Float fValueOf3 = Float.valueOf(highlightRadius - 80.0f);
        if (fValueOf3.floatValue() <= this.tooltipX + getCornerRadius()) {
            fValueOf3 = null;
        }
        float fFloatValue3 = fValueOf3 != null ? fValueOf3.floatValue() : this.tooltipX + getCornerRadius();
        Float fValueOf4 = Float.valueOf(highlightRadius2 + 80.0f);
        f10 = fValueOf4.floatValue() < (this.tooltipX + this.tooltipWidth) - getCornerRadius() ? fValueOf4 : null;
        float fFloatValue4 = f10 != null ? f10.floatValue() : (this.tooltipX + this.tooltipWidth) - getCornerRadius();
        Path path = getPath();
        float f12 = this.anchorCenterY;
        float f13 = this.tooltipY;
        path.cubicTo(highlightRadius, f12, highlightRadius, f13 - 10.0f, fFloatValue3, f13);
        getPath().lineTo(fFloatValue4, this.tooltipY);
        Path path2 = getPath();
        float f14 = this.tooltipY;
        path2.cubicTo(fFloatValue4, f14, highlightRadius2, f14 - 10.0f, highlightRadius2, this.anchorCenterY);
        getPath().close();
        canvas.drawPath(getPath(), getPaint());
        canvas.drawCircle(this.anchorCenterX, this.anchorCenterY, getHighlightRadius(), getPaint());
    }

    public final Pair<Pair<Float, Float>, Pair<Float, Float>> getTooltipDimensions() {
        return new Pair<>(TuplesKt.to(Float.valueOf(this.tooltipY), Float.valueOf(this.tooltipY + this.tooltipHeight)), TuplesKt.to(Float.valueOf(this.tooltipX), Float.valueOf(this.tooltipX + this.tooltipWidth)));
    }

    public final ECK8f getTooltipPosition() {
        ECK8f eCK8f = this.position;
        if (eCK8f != null) {
            return eCK8f;
        }
        Intrinsics.throwUninitializedPropertyAccessException("position");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    public final void jAM6dcNA() {
        float highlightRadius;
        int dimen8dp;
        float f10;
        float dimen8dp2;
        float f11;
        float f12;
        float f13;
        ECK8f eCK8f;
        float fMin = Math.min(this.tooltipWidth, this.screenWidth);
        this.tooltipWidth = fMin;
        float f14 = this.anchorCenterX - (fMin / 2);
        this.tooltipX = f14;
        float f15 = f14 + fMin;
        float f16 = this.screenWidth;
        if (f15 > f16) {
            this.tooltipX = f16 - fMin;
        }
        if (this.tooltipX < getScreenPadding()) {
            this.tooltipX = getScreenPadding();
        }
        ECK8f eCK8fN84TFkA9 = n84TFkA9();
        this.position = eCK8fN84TFkA9;
        AAnYcst aAnYcst = null;
        if (eCK8fN84TFkA9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("position");
            eCK8fN84TFkA9 = null;
        }
        int i10 = MY3jR.aXYSYCVY[eCK8fN84TFkA9.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            AAnYcst aAnYcst2 = this.nudgeType;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            } else {
                aAnYcst = aAnYcst2;
            }
            int i11 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    highlightRadius = (this.anchorCenterY - getHighlightRadius()) - this.tooltipHeight;
                    dimen8dp = getDimen4dp();
                } else if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            dimen8dp2 = (this.anchorY - getDimen8dp()) - this.tooltipHeight;
            this.tooltipY = dimen8dp2;
            f11 = this.tooltipHeight;
            f12 = dimen8dp2 + f11;
            f13 = this.screenHeight;
            if (f12 > f13) {
                this.tooltipY = f13 - f11;
            }
            if (this.tooltipY < getScreenPadding()) {
                this.tooltipY = getScreenPadding();
            }
            if (this.tooltipY + this.tooltipHeight < this.anchorCenterY) {
                eCK8f = ECK8f.TOP;
            } else {
                eCK8f = ECK8f.BOTTOM;
            }
            this.position = eCK8f;
        }
        AAnYcst aAnYcst3 = this.nudgeType;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
        } else {
            aAnYcst = aAnYcst3;
        }
        int i12 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                highlightRadius = this.anchorCenterY + getHighlightRadius();
                f10 = 2.0f;
            } else if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimen8dp2 = highlightRadius + f10;
            this.tooltipY = dimen8dp2;
            f11 = this.tooltipHeight;
            f12 = dimen8dp2 + f11;
            f13 = this.screenHeight;
            if (f12 > f13) {
                this.tooltipY = f13 - f11;
            }
            if (this.tooltipY < getScreenPadding()) {
                this.tooltipY = getScreenPadding();
            }
            if (this.tooltipY + this.tooltipHeight < this.anchorCenterY) {
                eCK8f = ECK8f.TOP;
            } else {
                eCK8f = ECK8f.BOTTOM;
            }
            this.position = eCK8f;
        }
        highlightRadius = this.anchorY + this.anchorHeight;
        dimen8dp = getDimen8dp();
        f10 = dimen8dp;
        dimen8dp2 = highlightRadius + f10;
        this.tooltipY = dimen8dp2;
        f11 = this.tooltipHeight;
        f12 = dimen8dp2 + f11;
        f13 = this.screenHeight;
        if (f12 > f13) {
            this.tooltipY = f13 - f11;
        }
        if (this.tooltipY < getScreenPadding()) {
            this.tooltipY = getScreenPadding();
        }
        if (this.tooltipY + this.tooltipHeight < this.anchorCenterY) {
            eCK8f = ECK8f.TOP;
        } else {
            eCK8f = ECK8f.BOTTOM;
        }
        this.position = eCK8f;
    }

    public final int mTWLV() {
        float dimen12dp;
        float cornerRadius;
        int dimen12dp2;
        int i10 = MY3jR.eLbhX59K[this.nudgeArrowPosition.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                cornerRadius = this.anchorCenterX;
                dimen12dp2 = getDimen12dp() / 2;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                cornerRadius = (this.anchorX + this.anchorWidth) - (getCornerRadius() / 2);
                dimen12dp2 = getDimen12dp();
            }
            dimen12dp = cornerRadius - dimen12dp2;
        } else {
            dimen12dp = this.anchorX + (getDimen12dp() / 2);
        }
        return (int) dimen12dp;
    }

    public final ECK8f n84TFkA9() {
        float f10 = this.anchorY;
        float f11 = this.tooltipHeight;
        boolean z10 = f10 >= f11;
        float f12 = this.screenHeight - (f10 + this.anchorHeight);
        AAnYcst aAnYcst = this.nudgeType;
        ECK8f eCK8f = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        boolean z11 = f12 >= f11 + ((float) (aAnYcst != AAnYcst.FIXED ? getDimen8dp() : 0));
        ECK8f eCK8f2 = this.position;
        if (eCK8f2 != null) {
            if (eCK8f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("position");
                eCK8f2 = null;
            }
            ECK8f eCK8f3 = ECK8f.BOTTOM;
            if (eCK8f2 == eCK8f3 && z11) {
                return eCK8f3;
            }
        }
        ECK8f eCK8f4 = this.position;
        if (eCK8f4 != null) {
            if (eCK8f4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("position");
            } else {
                eCK8f = eCK8f4;
            }
            ECK8f eCK8f5 = ECK8f.TOP;
            if (eCK8f == eCK8f5 && z10) {
                return eCK8f5;
            }
        }
        return z10 ? ECK8f.TOP : ECK8f.BOTTOM;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        AAnYcst aAnYcst = this.nudgeType;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        if (aAnYcst == AAnYcst.FIXED) {
            eTQUrp(canvas);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    public final int rJCQt16() {
        float cornerRadius;
        float cornerRadius2;
        float cornerRadius3;
        Float fValueOf;
        float dimen4dp = getDimen4dp();
        int i10 = MY3jR.eLbhX59K[this.nudgeArrowPosition.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                float f10 = this.anchorCenterX;
                float f11 = this.tooltipWidth;
                float f12 = 2;
                if (f10 - (f11 / f12) <= dimen4dp || (f11 / f12) + f10 >= this.screenWidth) {
                    cornerRadius3 = (getCornerRadius() / f12) + ((this.anchorX + this.anchorWidth) - f11);
                } else {
                    cornerRadius3 = f10 - (f11 / f12);
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                float f13 = this.tooltipWidth;
                float f14 = this.anchorX;
                if (f13 + f14 > dimen4dp) {
                    cornerRadius = f14 + this.anchorWidth + (getCornerRadius() / 2);
                    cornerRadius2 = this.tooltipWidth;
                } else {
                    cornerRadius = (f14 - f13) + (getCornerRadius() / 2);
                    cornerRadius2 = this.tooltipWidth;
                }
            }
            fValueOf = Float.valueOf(cornerRadius3);
            if (fValueOf.floatValue() <= dimen4dp) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                dimen4dp = fValueOf.floatValue();
            }
            return (int) dimen4dp;
        }
        float f15 = this.tooltipWidth;
        cornerRadius = this.anchorX;
        if (f15 + cornerRadius < this.screenWidth) {
            cornerRadius2 = getCornerRadius() / 2;
        } else {
            cornerRadius += getCornerRadius() / 2;
            cornerRadius2 = this.tooltipWidth;
        }
        cornerRadius3 = cornerRadius - cornerRadius2;
        fValueOf = Float.valueOf(cornerRadius3);
        if (fValueOf.floatValue() <= dimen4dp) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            dimen4dp = fValueOf.floatValue();
        }
        return (int) dimen4dp;
    }

    public final void uYRSwDm(Drawable centerImageDrawable, View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        content.measure(View.MeasureSpec.makeMeasureSpec((int) this.screenWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.tooltipWidth = content.getMeasuredWidth();
        this.tooltipHeight = content.getMeasuredHeight();
        jAM6dcNA();
        AAnYcst aAnYcst = this.nudgeType;
        ECK8f eCK8f = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nudgeType");
            aAnYcst = null;
        }
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            super.addView(content, getLayoutParamsForTooltip());
            super.addView(getArrowView());
        } else if (i10 == 2) {
            super.addView(content, getLayoutParamsForTooltip());
            ImageView centerIconView = getCenterIconView();
            centerIconView.setImageDrawable(centerImageDrawable);
            super.addView(centerIconView);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            float fMTWLV = mTWLV() - this.tooltipX;
            float dimen12dp = getDimen12dp() + fMTWLV;
            PaytmNudgeCustomContentView paytmNudgeCustomContentView = content instanceof PaytmNudgeCustomContentView ? (PaytmNudgeCustomContentView) content : null;
            if (paytmNudgeCustomContentView != null) {
                ECK8f eCK8f2 = this.position;
                if (eCK8f2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("position");
                } else {
                    eCK8f = eCK8f2;
                }
                paytmNudgeCustomContentView.setArrowConnectorPoints(fMTWLV, dimen12dp, eCK8f);
            }
            super.addView(content, getLayoutParamsForTooltip());
            super.addView(getArrowView());
            setPadding(0, 0, 0, getDimen1dp());
        }
        invalidate();
    }

    public final void wtGiK9b(float anchorX, float anchorY, float anchorWidth, float anchorHeight, float screenWidth, float screenHeight, ECK8f initialPosition, Nc.MY3jR nudgeArrowPosition, int tooltipColor, AAnYcst nudgeType, Integer bgColor, Integer borderColor) {
        Intrinsics.checkNotNullParameter(nudgeArrowPosition, "nudgeArrowPosition");
        Intrinsics.checkNotNullParameter(nudgeType, "nudgeType");
        this.nudgeType = nudgeType;
        this.nudgeArrowPosition = nudgeArrowPosition;
        this.anchorX = anchorX;
        this.anchorY = anchorY;
        this.anchorWidth = anchorWidth;
        this.anchorHeight = anchorHeight;
        this.screenWidth = screenWidth - getScreenPadding();
        this.screenHeight = screenHeight - getDimen48dp();
        this.tooltipColor = tooltipColor;
        this.bgColor = bgColor;
        this.borderColor = borderColor;
        float f10 = 2;
        this.anchorCenterX = anchorX + (anchorWidth / f10);
        this.anchorCenterY = anchorY + (anchorHeight / f10);
        if (initialPosition == null) {
            initialPosition = n84TFkA9();
        }
        this.position = initialPosition;
        getPaint().setColor(tooltipColor);
    }
}
