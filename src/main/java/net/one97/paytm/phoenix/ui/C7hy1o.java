package net.one97.paytm.phoenix.ui;

import android.animation.Animator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import easypay.manager.Constants;
import java.io.FileInputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.phoenix.data.PhoenixLoaderDataSource;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class C7hy1o {
    public final String aXYSYCVY = "Loader PhoenixLoadingView";
    public final kotlinx.coroutines.H8UuVVi eLbhX59K = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
    public Li.JQAVH eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements Animator.AnimatorListener {
        public final /* synthetic */ PhoenixLoaderUIConfig aXYSYCVY;
        public final /* synthetic */ LottieAnimationView eszJ2B0a;

        public AAnYcst(LottieAnimationView lottieAnimationView, PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
            this.eszJ2B0a = lottieAnimationView;
            this.aXYSYCVY = phoenixLoaderUIConfig;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.removeAnimatorListener(this);
            if (this.aXYSYCVY.getCustomLoaderProgressBreak() == 1.0f) {
                return;
            }
            this.eszJ2B0a.setMinAndMaxProgress(this.aXYSYCVY.getCustomLoaderProgressBreak(), 1.0f);
            this.eszJ2B0a.setRepeatCount(-1);
            this.eszJ2B0a.playAnimation();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ FileInputStream $fileInputStream;
        final /* synthetic */ PhoenixLoaderUIConfig $loaderUIConfig;
        final /* synthetic */ String $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PhoenixLoaderUIConfig phoenixLoaderUIConfig, FileInputStream fileInputStream, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$loaderUIConfig = phoenixLoaderUIConfig;
            this.$fileInputStream = fileInputStream;
            this.$uri = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(C7hy1o c7hy1o, LottieAnimationView lottieAnimationView, PhoenixLoaderUIConfig phoenixLoaderUIConfig, FileInputStream fileInputStream, String str) {
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a(c7hy1o.aXYSYCVY, "after animate");
            Context context = lottieAnimationView.getRootView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c7hy1o.zPJpxWz(context, phoenixLoaderUIConfig);
            ycaGN.eszJ2B0a(c7hy1o.aXYSYCVY, "before setAnimation(fileInputStream, uri)");
            lottieAnimationView.setAnimation(fileInputStream, StringsKt.substringAfterLast$default(str, "/", (String) null, 2, (Object) null));
            ycaGN.eszJ2B0a(c7hy1o.aXYSYCVY, "after setAnimation(fileInputStream, uri)");
            lottieAnimationView.setAlpha(1.0f);
            c7hy1o.qLLw0g(phoenixLoaderUIConfig);
            lottieAnimationView.playAnimation();
            ycaGN.eszJ2B0a(c7hy1o.aXYSYCVY, "after playAnimation");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7hy1o.this.new RFQ3AA8(this.$loaderUIConfig, this.$fileInputStream, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final LottieAnimationView lottieAnimationView;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.H8UuVVi h8UuVVi = C7hy1o.this.eLbhX59K;
                this.label = 1;
                if (h8UuVVi.rjljd6i(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a(C7hy1o.this.aXYSYCVY, "transitionToAnimationFilePath, binding: " + C7hy1o.this.eszJ2B0a);
            ycaGN.eszJ2B0a(C7hy1o.this.aXYSYCVY, "transitionToAnimationFilePath, loaderUIConfig: " + this.$loaderUIConfig);
            Li.JQAVH jqavh = C7hy1o.this.eszJ2B0a;
            if (jqavh != null && (lottieAnimationView = jqavh.zYD7SXW6) != null) {
                final C7hy1o c7hy1o = C7hy1o.this;
                final PhoenixLoaderUIConfig phoenixLoaderUIConfig = this.$loaderUIConfig;
                final FileInputStream fileInputStream = this.$fileInputStream;
                final String str = this.$uri;
                lottieAnimationView.animate().alpha(0.0f).setDuration(500L).withEndAction(new Runnable() { // from class: net.one97.paytm.phoenix.ui.MNBnd
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7hy1o.RFQ3AA8.invokeSuspend$lambda$1$lambda$0(c7hy1o, lottieAnimationView, phoenixLoaderUIConfig, fileInputStream, str);
                    }
                }).start();
                ycaGN.eszJ2B0a(c7hy1o.aXYSYCVY, "transition start");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void oZ7qYn(C7hy1o c7hy1o, Throwable th2) {
        c7hy1o.uTIfLNK0();
    }

    public final void dUI84(LayoutInflater layoutInflater, Context context, ViewGroup viewGroup, PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        Li.JQAVH jqavh;
        PaytmTextView paytmTextView;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.aXYSYCVY, "inflateLoaderIfNull:");
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = Li.JQAVH.eLbhX59K(layoutInflater, viewGroup, true);
            if (phoenixLoaderUIConfig.getLoaderLabelVisibility() && (jqavh = this.eszJ2B0a) != null && (paytmTextView = jqavh.xINpNt2d) != null) {
                paytmTextView.setVisibility(0);
            }
            Li.JQAVH jqavh2 = this.eszJ2B0a;
            if (jqavh2 != null && (lottieAnimationView2 = jqavh2.zYD7SXW6) != null) {
                lottieAnimationView2.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.phoenix.ui.FOuNY
                    @Override // com.airbnb.lottie.YcaGN
                    public final void onResult(Object obj) {
                        C7hy1o.oZ7qYn(this.njNibPNp, (Throwable) obj);
                    }
                });
            }
            Li.JQAVH jqavh3 = this.eszJ2B0a;
            if (jqavh3 == null || (lottieAnimationView = jqavh3.zYD7SXW6) == null) {
                return;
            }
            TypedValue typedValueAXYSYCVY = Yc.N1vNRFSd.eszJ2B0a.aXYSYCVY(context, net.one97.paytm.phoenix.VI3TfJlk.nativeDotsLoader);
            PhoenixLoaderDataSource loaderDataSource = phoenixLoaderUIConfig.getLoaderDataSource();
            ycaGN.eszJ2B0a(this.aXYSYCVY, "loading data source: " + loaderDataSource);
            if (loaderDataSource instanceof PhoenixLoaderDataSource.BundledAsset) {
                Context context2 = layoutInflater.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                zPJpxWz(context2, phoenixLoaderUIConfig);
                qLLw0g(phoenixLoaderUIConfig);
                lottieAnimationView.setAnimation(((PhoenixLoaderDataSource.BundledAsset) loaderDataSource).getAssetName());
                return;
            }
            if (loaderDataSource instanceof PhoenixLoaderDataSource.LocalFilePath) {
                Context context3 = layoutInflater.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                zPJpxWz(context3, phoenixLoaderUIConfig);
                qLLw0g(phoenixLoaderUIConfig);
                PhoenixLoaderDataSource.LocalFilePath localFilePath = (PhoenixLoaderDataSource.LocalFilePath) loaderDataSource;
                lottieAnimationView.setAnimation(localFilePath.getFileInputStream(), localFilePath.getCustomLoaderPath());
                return;
            }
            if (loaderDataSource instanceof PhoenixLoaderDataSource.Uri) {
                lottieAnimationView.setRepeatCount(-1);
                Context context4 = layoutInflater.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                rjljd6i(context4);
                lottieAnimationView.setAnimation(String.valueOf(typedValueAXYSYCVY != null ? typedValueAXYSYCVY.string : null));
                return;
            }
            if (!Intrinsics.areEqual(loaderDataSource, PhoenixLoaderDataSource.Default.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            lottieAnimationView.setRepeatCount(-1);
            Context context5 = layoutInflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            rjljd6i(context5);
            lottieAnimationView.setAnimation(String.valueOf(typedValueAXYSYCVY != null ? typedValueAXYSYCVY.string : null));
        }
    }

    public void q1ORKN(LayoutInflater layoutInflater, Context context, ViewGroup layoutViewRoot, PhoenixLoaderUIConfig loaderUIConfig) {
        LottieAnimationView lottieAnimationView;
        FrameLayout frameLayout;
        RelativeLayout root;
        RelativeLayout root2;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutViewRoot, "layoutViewRoot");
        Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
        dUI84(layoutInflater, context, layoutViewRoot, loaderUIConfig);
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.aXYSYCVY, "onLoaderStart:");
        if (loaderUIConfig.getLoaderAsBottomSheet()) {
            ViewGroup.LayoutParams layoutParams = layoutViewRoot.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            Integer loaderBottomSheetHeightPx = loaderUIConfig.getLoaderBottomSheetHeightPx();
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (loaderBottomSheetHeightPx != null ? loaderBottomSheetHeightPx.intValue() : Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN) * ((int) layoutInflater.getContext().getResources().getDisplayMetrics().density);
            layoutParams2.q1ORKN = 0;
            layoutViewRoot.setLayoutParams(layoutParams2);
            Li.JQAVH jqavh = this.eszJ2B0a;
            if (jqavh != null && (root2 = jqavh.getRoot()) != null) {
                root2.setBackgroundResource(net.one97.paytm.phoenix.O5Z56VT6.rounded_corners_loader);
            }
        }
        Li.JQAVH jqavh2 = this.eszJ2B0a;
        if (jqavh2 != null && (root = jqavh2.getRoot()) != null) {
            root.setVisibility(0);
        }
        Li.JQAVH jqavh3 = this.eszJ2B0a;
        if (jqavh3 != null && (frameLayout = jqavh3.vo5p9AUA) != null) {
            frameLayout.setAlpha(loaderUIConfig.getAlpha());
        }
        Li.JQAVH jqavh4 = this.eszJ2B0a;
        if (jqavh4 != null && (lottieAnimationView = jqavh4.zYD7SXW6) != null) {
            lottieAnimationView.playAnimation();
        }
        ycaGN.eszJ2B0a(this.aXYSYCVY, "startLoading and playAnimation");
        this.eLbhX59K.uYRSwDm(Unit.INSTANCE);
    }

    public final void qLLw0g(PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        LottieAnimationView lottieAnimationView;
        Li.JQAVH jqavh = this.eszJ2B0a;
        if (jqavh == null || (lottieAnimationView = jqavh.zYD7SXW6) == null) {
            return;
        }
        lottieAnimationView.setRepeatCount(phoenixLoaderUIConfig.getCustomLoaderProgressBreak() == 1.0f ? -1 : 0);
        lottieAnimationView.setMinAndMaxProgress(0.0f, phoenixLoaderUIConfig.getCustomLoaderProgressBreak());
        lottieAnimationView.addAnimatorListener(new AAnYcst(lottieAnimationView, phoenixLoaderUIConfig));
    }

    public final void rjljd6i(Context context) {
        zPJpxWz(context, new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 255, null));
    }

    public void uTIfLNK0() {
        RelativeLayout root;
        LottieAnimationView lottieAnimationView;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "onLoaderStop:");
        Li.JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null && (lottieAnimationView = jqavh.zYD7SXW6) != null) {
            lottieAnimationView.cancelAnimation();
        }
        Li.JQAVH jqavh2 = this.eszJ2B0a;
        if (jqavh2 == null || (root = jqavh2.getRoot()) == null) {
            return;
        }
        root.setVisibility(8);
    }

    public final void uYRSwDm(kotlinx.coroutines.QLaNltKD scope, FileInputStream fileInputStream, String uri, PhoenixLoaderUIConfig loaderUIConfig) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(fileInputStream, "fileInputStream");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new RFQ3AA8(loaderUIConfig, fileInputStream, uri, null), 3, null);
    }

    public final void zPJpxWz(Context context, PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        LottieAnimationView lottieAnimationView4;
        ViewGroup.LayoutParams layoutParams = null;
        if (Intrinsics.areEqual(phoenixLoaderUIConfig.getCustomLoaderMode(), "fullscreen")) {
            Li.JQAVH jqavh = this.eszJ2B0a;
            if (jqavh != null && (lottieAnimationView4 = jqavh.zYD7SXW6) != null) {
                layoutParams = lottieAnimationView4.getLayoutParams();
            }
            if (layoutParams != null) {
                layoutParams.height = -1;
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "loader newHeight: ConstraintLayout.LayoutParams.MATCH_PARENT");
            Li.JQAVH jqavh2 = this.eszJ2B0a;
            if (jqavh2 == null || (lottieAnimationView3 = jqavh2.zYD7SXW6) == null) {
                return;
            }
            lottieAnimationView3.setLayoutParams(layoutParams);
            return;
        }
        Li.JQAVH jqavh3 = this.eszJ2B0a;
        if (jqavh3 != null && (lottieAnimationView2 = jqavh3.zYD7SXW6) != null) {
            layoutParams = lottieAnimationView2.getLayoutParams();
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, phoenixLoaderUIConfig.getCustomLoaderHeight(), context.getResources().getDisplayMetrics());
        if (layoutParams != null) {
            layoutParams.height = iApplyDimension;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, "loader newHeight: " + iApplyDimension);
        Li.JQAVH jqavh4 = this.eszJ2B0a;
        if (jqavh4 == null || (lottieAnimationView = jqavh4.zYD7SXW6) == null) {
            return;
        }
        lottieAnimationView.setLayoutParams(layoutParams);
    }
}
