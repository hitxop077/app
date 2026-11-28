package Nc;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.B7egvu;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.nudge.PaytmNudgeContentView;
import net.one97.paytm.design.element.nudge.PaytmNudgeCustomContentView;
import net.one97.paytm.design.element.nudge.PaytmNudgeView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VI3TfJlk implements androidx.lifecycle.N1vNRFSd {
    public ViewGroup aunfN;
    public final Nc.MY3jR bBHqyf;
    public androidx.lifecycle.RkdvoZ c7YX1WU9;
    public final Function0 cOkM2;
    public final AAnYcst ca3iT;
    public final Integer dNE3s;
    public final boolean fdmP9GD;
    public final String gmzPK;
    public Runnable gzG2nSGx;
    public final int i2VlO;
    public final Lazy jac3rpKK;
    public final Integer kEFka3;
    public final View lw3QOa;
    public Drawable lxTJQA;
    public PaytmNudgeView nhkrxQ;
    public final Context njNibPNp;
    public final ECK8f pz7TsV;
    public final Integer qLTwSRg;
    public final Function0 sRtu3PUY;
    public final Lazy unpHX;
    public final View vo5p9AUA;
    public final long vskcqLTQ;
    public final String xINpNt2d;
    public final Function0 xnFvJEz;
    public final Qq2TyU2J ytgMq;
    public final String zYD7SXW6;
    public final boolean zigsCJW;

    public /* synthetic */ VI3TfJlk(Context context, View view, String str, String str2, String str3, boolean z10, long j10, ECK8f eCK8f, Integer num, int i10, boolean z11, AAnYcst aAnYcst, Nc.MY3jR mY3jR, Function0 function0, Function0 function1, Function0 function2, Qq2TyU2J qq2TyU2J, View view2, Integer num2, Integer num3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, view, str, str2, str3, z10, j10, eCK8f, num, i10, z11, aAnYcst, mY3jR, function0, function1, function2, qq2TyU2J, view2, num2, num3);
    }

    public static final Unit c1pvtY(VI3TfJlk vI3TfJlk) {
        uYRSwDm(vI3TfJlk, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(VI3TfJlk vI3TfJlk, View view) {
        Function0 function0 = vI3TfJlk.sRtu3PUY;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void eTQUrp(VI3TfJlk vI3TfJlk, View view) {
        Function0 function0 = vI3TfJlk.sRtu3PUY;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final Handler jAM6dcNA() {
        return new Handler(Looper.getMainLooper());
    }

    public static final void mK94T(VI3TfJlk vI3TfJlk) {
        uYRSwDm(vI3TfJlk, false, 1, null);
    }

    private final Handler mTWLV() {
        return (Handler) this.unpHX.getValue();
    }

    public static final boolean n84TFkA9(VI3TfJlk vI3TfJlk, View view, MotionEvent motionEvent) {
        Pair<Float, Float> second;
        Pair<Float, Float> second2;
        Pair<Float, Float> first;
        Pair<Float, Float> first2;
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 0) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        PaytmNudgeView paytmNudgeView = vI3TfJlk.nhkrxQ;
        Pair<Pair<Float, Float>, Pair<Float, Float>> tooltipDimensions = paytmNudgeView != null ? paytmNudgeView.getTooltipDimensions() : null;
        float fFloatValue = 0.0f;
        float fFloatValue2 = (tooltipDimensions == null || (first2 = tooltipDimensions.getFirst()) == null) ? 0.0f : first2.getFirst().floatValue();
        float fFloatValue3 = (tooltipDimensions == null || (first = tooltipDimensions.getFirst()) == null) ? 0.0f : first.getSecond().floatValue();
        float fFloatValue4 = (tooltipDimensions == null || (second2 = tooltipDimensions.getSecond()) == null) ? 0.0f : second2.getFirst().floatValue();
        if (tooltipDimensions != null && (second = tooltipDimensions.getSecond()) != null) {
            fFloatValue = second.getSecond().floatValue();
        }
        if (rawY >= fFloatValue2 && rawY <= fFloatValue3 && rawX >= fFloatValue4 && rawX <= fFloatValue) {
            return false;
        }
        uYRSwDm(vI3TfJlk, false, 1, null);
        return true;
    }

    public static final View.OnTouchListener oyaOvpOs(final VI3TfJlk vI3TfJlk) {
        return new View.OnTouchListener() { // from class: Nc.U080F
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VI3TfJlk.n84TFkA9(this.njNibPNp, view, motionEvent);
            }
        };
    }

    private final boolean rtsRj() {
        PaytmNudgeView paytmNudgeView = this.nhkrxQ;
        if (paytmNudgeView != null) {
            return (paytmNudgeView != null ? paytmNudgeView.getParent() : null) != null;
        }
        return false;
    }

    public static /* synthetic */ void uYRSwDm(VI3TfJlk vI3TfJlk, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        vI3TfJlk.uTIfLNK0(z10);
    }

    public static final void yxejkub(PaytmNudgeView paytmNudgeView, VI3TfJlk vI3TfJlk) {
        if (paytmNudgeView != null) {
            paytmNudgeView.setOnTouchListener(null);
        }
        ViewGroup viewGroup = vI3TfJlk.aunfN;
        if (viewGroup != null) {
            viewGroup.removeView(paytmNudgeView);
        }
        vI3TfJlk.nhkrxQ = null;
    }

    public final void bsO5Vo() {
        Drawable drawable;
        Drawable drawableMutate;
        Drawable.ConstantState constantState;
        Drawable drawableMutate2;
        Drawable.ConstantState constantState2;
        if (rtsRj() || q1ORKN()) {
            return;
        }
        Qq2TyU2J qq2TyU2J = this.ytgMq;
        Drawable drawableNewDrawable = null;
        if (qq2TyU2J == null) {
            View view = this.vo5p9AUA;
            ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
            if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null && (constantState = drawableMutate.getConstantState()) != null) {
                drawableNewDrawable = constantState.newDrawable();
            }
            this.lxTJQA = drawableNewDrawable;
            qLLw0g();
            return;
        }
        View viewOsx7Pl0E = qq2TyU2J.osx7Pl0E();
        this.aunfN = viewOsx7Pl0E instanceof ViewGroup ? (ViewGroup) viewOsx7Pl0E : null;
        Drawable drawableIvfTYNl = qq2TyU2J.ivfTYNl();
        if (drawableIvfTYNl != null && (drawableMutate2 = drawableIvfTYNl.mutate()) != null && (constantState2 = drawableMutate2.getConstantState()) != null) {
            drawableNewDrawable = constantState2.newDrawable();
        }
        this.lxTJQA = drawableNewDrawable;
        ViewGroup viewGroup = this.aunfN;
        int width = viewGroup != null ? viewGroup.getWidth() : 0;
        ViewGroup viewGroup2 = this.aunfN;
        sMxPLer(this.pz7TsV, qq2TyU2J.eLbhX59K(), qq2TyU2J.zDWsfFRp(), qq2TyU2J.aXYSYCVY(), qq2TyU2J.eszJ2B0a(), width, viewGroup2 != null ? viewGroup2.getHeight() : 0, this.ca3iT);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(androidx.lifecycle.RkdvoZ owner) {
        androidx.lifecycle.VI3TfJlk lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        uTIfLNK0(true);
        androidx.lifecycle.RkdvoZ rkdvoZ = this.c7YX1WU9;
        if (rkdvoZ != null && (lifecycle = rkdvoZ.getLifecycle()) != null) {
            lifecycle.zDWsfFRp(this);
        }
        this.c7YX1WU9 = null;
    }

    public final boolean q1ORKN() {
        androidx.lifecycle.VI3TfJlk lifecycle;
        Context context = this.njNibPNp;
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            Context context2 = this.njNibPNp;
            if (!(context2 instanceof Activity) || !((Activity) context2).isDestroyed()) {
                View view = this.vo5p9AUA;
                if (view != null ? B7egvu.hOK23P5(view) : true) {
                    androidx.lifecycle.RkdvoZ rkdvoZ = this.c7YX1WU9;
                    if (rkdvoZ == null) {
                        return false;
                    }
                    if (((rkdvoZ == null || (lifecycle = rkdvoZ.getLifecycle()) == null) ? null : lifecycle.aXYSYCVY()) != androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void qLLw0g() {
        int[] iArr = new int[2];
        View view = this.vo5p9AUA;
        if (view != null) {
            view.getLocationInWindow(iArr);
        }
        if (this.aunfN == null) {
            View view2 = this.vo5p9AUA;
            View rootView = view2 != null ? view2.getRootView() : null;
            Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            this.aunfN = (ViewGroup) rootView;
        }
        int[] iArr2 = new int[2];
        ViewGroup viewGroup = this.aunfN;
        if (viewGroup != null) {
            viewGroup.getLocationInWindow(iArr2);
        }
        int i10 = iArr[0] - iArr2[0];
        int i11 = iArr[1] - iArr2[1];
        View view3 = this.vo5p9AUA;
        int width = view3 != null ? view3.getWidth() : 0;
        View view4 = this.vo5p9AUA;
        int height = view4 != null ? view4.getHeight() : 0;
        ViewGroup viewGroup2 = this.aunfN;
        int width2 = viewGroup2 != null ? viewGroup2.getWidth() : 0;
        ViewGroup viewGroup3 = this.aunfN;
        sMxPLer(this.pz7TsV, i10, i11, width, height, width2, viewGroup3 != null ? viewGroup3.getHeight() : 0, this.ca3iT);
    }

    public final View.OnTouchListener rJCQt16() {
        return (View.OnTouchListener) this.jac3rpKK.getValue();
    }

    public final void sMxPLer(ECK8f eCK8f, int i10, int i11, int i12, int i13, int i14, int i15, AAnYcst aAnYcst) {
        View view;
        AAnYcst aAnYcst2 = AAnYcst.CUSTOM_VIEW_FLOATING;
        if (aAnYcst == aAnYcst2) {
            PaytmNudgeCustomContentView paytmNudgeCustomContentView = new PaytmNudgeCustomContentView(this.njNibPNp);
            paytmNudgeCustomContentView.osx7Pl0E(this.lw3QOa);
            paytmNudgeCustomContentView.setBgBorderColor(this.qLTwSRg, this.kEFka3);
            paytmNudgeCustomContentView.setOnClickListener(new View.OnClickListener() { // from class: Nc.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VI3TfJlk.eTQUrp(this.njNibPNp, view2);
                }
            });
            view = paytmNudgeCustomContentView;
        } else {
            PaytmNudgeContentView paytmNudgeContentView = new PaytmNudgeContentView(this.njNibPNp);
            paytmNudgeContentView.eTQUrp(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.dNE3s, new Function0() { // from class: Nc.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VI3TfJlk.c1pvtY(this.njNibPNp);
                }
            }, this.xnFvJEz, this.zigsCJW, this.i2VlO, aAnYcst);
            paytmNudgeContentView.setOnClickListener(new View.OnClickListener() { // from class: Nc.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VI3TfJlk.eImdmIyv(this.njNibPNp, view2);
                }
            });
            view = paytmNudgeContentView;
        }
        PaytmNudgeView paytmNudgeView = new PaytmNudgeView(this.njNibPNp);
        PaytmNudgeView.jdF33N(paytmNudgeView, i10, i11, i12, i13, i14, i15, eCK8f, this.bBHqyf, 0, aAnYcst, this.qLTwSRg, this.kEFka3, 256, null);
        paytmNudgeView.uYRSwDm(this.lxTJQA, view);
        if (aAnYcst == aAnYcst2) {
            paytmNudgeView.setOnTouchListener(rJCQt16());
        }
        ViewGroup viewGroup = this.aunfN;
        if (viewGroup != null) {
            viewGroup.addView(paytmNudgeView, new FrameLayout.LayoutParams(-1, aAnYcst == aAnYcst2 ? -1 : -2));
        }
        paytmNudgeView.setAlpha(0.0f);
        paytmNudgeView.animate().alpha(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
        this.nhkrxQ = paytmNudgeView;
        if (this.fdmP9GD) {
            Runnable runnable = new Runnable() { // from class: Nc.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    VI3TfJlk.mK94T(this.njNibPNp);
                }
            };
            mTWLV().postDelayed(runnable, this.vskcqLTQ);
            this.gzG2nSGx = runnable;
        }
    }

    public final void uTIfLNK0(boolean z10) {
        Function0 function0;
        if (rtsRj()) {
            Runnable runnable = this.gzG2nSGx;
            if (runnable != null) {
                mTWLV().removeCallbacks(runnable);
                this.gzG2nSGx = null;
            }
            if (z10) {
                PaytmNudgeView paytmNudgeView = this.nhkrxQ;
                if (paytmNudgeView != null) {
                    paytmNudgeView.setOnTouchListener(null);
                }
                ViewGroup viewGroup = this.aunfN;
                if (viewGroup != null) {
                    viewGroup.removeView(this.nhkrxQ);
                }
                this.nhkrxQ = null;
            } else {
                final PaytmNudgeView paytmNudgeView2 = this.nhkrxQ;
                if (paytmNudgeView2 != null) {
                    paytmNudgeView2.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: Nc.SFMiYa
                        @Override // java.lang.Runnable
                        public final void run() {
                            VI3TfJlk.yxejkub(paytmNudgeView2, this);
                        }
                    }).start();
                }
            }
            if (z10 || (function0 = this.cOkM2) == null) {
                return;
            }
            function0.invoke();
        }
    }

    public final void zPJpxWz(androidx.lifecycle.RkdvoZ rkdvoZ) {
        this.c7YX1WU9 = rkdvoZ;
        rkdvoZ.getLifecycle().eszJ2B0a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VI3TfJlk(Context context, View view, String str, String str2, String str3, boolean z10, long j10, ECK8f eCK8f, Integer num, int i10, boolean z11, AAnYcst aAnYcst, Nc.MY3jR mY3jR, Function0 function0, Function0 function1, Function0 function2, Qq2TyU2J qq2TyU2J, View view2, Integer num2, Integer num3) {
        this.njNibPNp = context;
        this.vo5p9AUA = view;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = str3;
        this.fdmP9GD = z10;
        this.vskcqLTQ = j10;
        this.pz7TsV = eCK8f;
        this.dNE3s = num;
        this.i2VlO = i10;
        this.zigsCJW = z11;
        this.ca3iT = aAnYcst;
        this.bBHqyf = mY3jR;
        this.xnFvJEz = function0;
        this.cOkM2 = function1;
        this.sRtu3PUY = function2;
        this.ytgMq = qq2TyU2J;
        this.lw3QOa = view2;
        this.qLTwSRg = num2;
        this.kEFka3 = num3;
        this.unpHX = LazyKt.lazy(new Function0() { // from class: Nc.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.jAM6dcNA();
            }
        });
        this.jac3rpKK = LazyKt.lazy(new Function0() { // from class: Nc.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VI3TfJlk.oyaOvpOs(this.njNibPNp);
            }
        });
        if (context instanceof androidx.lifecycle.RkdvoZ) {
            zPJpxWz((androidx.lifecycle.RkdvoZ) context);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public String dUI84;
        public final String eLbhX59K;
        public final Context eszJ2B0a;
        public final Qq2TyU2J ivfTYNl;
        public Nc.MY3jR jAM6dcNA;
        public Integer mTWLV;
        public boolean oZ7qYn;
        public final View osx7Pl0E;
        public Integer oyaOvpOs;
        public Function0 q1ORKN;
        public Function0 qLLw0g;
        public AAnYcst rJCQt16;
        public long rjljd6i;
        public Integer rtsRj;
        public ECK8f uTIfLNK0;
        public boolean uYRSwDm;
        public int yxejkub;
        public final View zDWsfFRp;
        public Function0 zPJpxWz;

        public MY3jR(Context context, String title, String subtitle, View view) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.oZ7qYn = true;
            this.rjljd6i = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
            this.uYRSwDm = true;
            this.yxejkub = Kc.N1vNRFSd.pods_close;
            this.rJCQt16 = AAnYcst.FLOATING;
            this.jAM6dcNA = Nc.MY3jR.CENTER;
            this.eszJ2B0a = context;
            this.aXYSYCVY = title;
            this.eLbhX59K = subtitle;
            this.zDWsfFRp = view;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
        }

        public final MY3jR aXYSYCVY(boolean z10) {
            this.oZ7qYn = z10;
            return this;
        }

        public final MY3jR dUI84(AAnYcst nudgeType) {
            Intrinsics.checkNotNullParameter(nudgeType, "nudgeType");
            this.rJCQt16 = nudgeType;
            return this;
        }

        public final MY3jR eLbhX59K(long j10) {
            this.rjljd6i = j10;
            return this;
        }

        public final VI3TfJlk eszJ2B0a() {
            View view = this.zDWsfFRp;
            if (view == null && this.ivfTYNl == null) {
                throw new IllegalArgumentException("Either anchorView or composeInput must be provided");
            }
            if (!this.oZ7qYn) {
                this.uYRSwDm = true;
            }
            if (this.rjljd6i <= 0) {
                this.rjljd6i = 0L;
                this.oZ7qYn = false;
            }
            return new VI3TfJlk(this.eszJ2B0a, view, this.aXYSYCVY, this.eLbhX59K, this.dUI84, this.oZ7qYn, this.rjljd6i, this.uTIfLNK0, this.mTWLV, this.yxejkub, this.uYRSwDm, this.rJCQt16, this.jAM6dcNA, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.ivfTYNl, this.osx7Pl0E, this.rtsRj, this.oyaOvpOs, null);
        }

        public final MY3jR ivfTYNl(String str) {
            this.dUI84 = str;
            return this;
        }

        public final MY3jR oZ7qYn(Function0 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.zPJpxWz = listener;
            return this;
        }

        public final MY3jR osx7Pl0E(Nc.MY3jR nudgeArrowPosition) {
            Intrinsics.checkNotNullParameter(nudgeArrowPosition, "nudgeArrowPosition");
            this.jAM6dcNA = nudgeArrowPosition;
            return this;
        }

        public final MY3jR q1ORKN(boolean z10) {
            this.uYRSwDm = z10;
            return this;
        }

        public final MY3jR qLLw0g(ECK8f position) {
            Intrinsics.checkNotNullParameter(position, "position");
            this.uTIfLNK0 = position;
            return this;
        }

        public final MY3jR rjljd6i(Function0 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.qLLw0g = listener;
            return this;
        }

        public final MY3jR uTIfLNK0(Integer num) {
            this.mTWLV = num;
            return this;
        }

        public final MY3jR zDWsfFRp(int i10, int i11) {
            this.rtsRj = Integer.valueOf(i10);
            this.oyaOvpOs = Integer.valueOf(i11);
            return this;
        }

        public final MY3jR zPJpxWz(Function0 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.q1ORKN = listener;
            return this;
        }

        public MY3jR(Context context, String title, String subtitle, Qq2TyU2J paytmNudgeData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(paytmNudgeData, "paytmNudgeData");
            this.oZ7qYn = true;
            this.rjljd6i = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
            this.uYRSwDm = true;
            this.yxejkub = Kc.N1vNRFSd.pods_close;
            this.rJCQt16 = AAnYcst.FLOATING;
            this.jAM6dcNA = Nc.MY3jR.CENTER;
            this.eszJ2B0a = context;
            this.aXYSYCVY = title;
            this.eLbhX59K = subtitle;
            this.ivfTYNl = paytmNudgeData;
            this.zDWsfFRp = null;
            this.osx7Pl0E = null;
        }

        public MY3jR(Context context, View contentView, View view) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(contentView, "contentView");
            this.oZ7qYn = true;
            this.rjljd6i = p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY;
            this.uYRSwDm = true;
            this.yxejkub = Kc.N1vNRFSd.pods_close;
            this.rJCQt16 = AAnYcst.FLOATING;
            this.jAM6dcNA = Nc.MY3jR.CENTER;
            this.eszJ2B0a = context;
            this.osx7Pl0E = contentView;
            this.zDWsfFRp = view;
            this.ivfTYNl = null;
            this.aXYSYCVY = "";
            this.eLbhX59K = "";
        }
    }
}
