package net.one97.paytm.landingpage.activity.darkmode;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.IMpOqqn;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.R;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.utils.YcaGN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/landingpage/activity/darkmode/UiModeChangeLauncherActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "ziEMq", "", "njNibPNp", "Z", "isReported", "vo5p9AUA", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiModeChangeLauncherActivity extends ComponentActivity {
    public static final AliKj1I xINpNt2d;
    public static final AliKj1I zYD7SXW6;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isReported;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiModeChangeLauncherActivity.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (p195gb.W7Cnq5.ivfTYNl(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2e
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.flow.AliKj1I r5 = net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.qIyFhFZs()
                r4.label = r3
                java.lang.Object r5 = kotlinx.coroutines.flow.Lx1jI.mK94T(r5, r4)
                if (r5 != r0) goto L2e
                goto L36
            L2e:
                r4.label = r2
                java.lang.Object r5 = p195gb.W7Cnq5.ivfTYNl(r4)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity r5 = net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.this
                r5.finish()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Intent intent, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiModeChangeLauncherActivity.this.new LNd998w(this.$intent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            UiModeChangeLauncherActivity.this.startActivity(this.$intent);
            UiModeChangeLauncherActivity.this.overridePendingTransition(R.anim.ui_mode_fade_in, R.anim.ui_mode_fade_out);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            UiModeChangeLauncherActivity.xINpNt2d.eLbhX59K(Unit.INSTANCE);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiModeChangeLauncherActivity.this.new N1vNRFSd(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (p195gb.W7Cnq5.ivfTYNl(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2e
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.flow.AliKj1I r5 = net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.qIyFhFZs()
                r4.label = r3
                java.lang.Object r5 = kotlinx.coroutines.flow.Lx1jI.mK94T(r5, r4)
                if (r5 != r0) goto L2e
                goto L36
            L2e:
                r4.label = r2
                java.lang.Object r5 = p195gb.W7Cnq5.ivfTYNl(r4)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity r5 = net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.this
                r5.finish()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.landingpage.activity.darkmode.UiModeChangeLauncherActivity.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ ValueAnimator $colorAnimator;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ValueAnimator valueAnimator, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$colorAnimator = valueAnimator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$colorAnimator, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$colorAnimator.start();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        kotlinx.coroutines.channels.MY3jR mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
        zYD7SXW6 = RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
        xINpNt2d = RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
    }

    public static final void eeLOeo0r(UiModeChangeLauncherActivity uiModeChangeLauncherActivity, View view, Ref.BooleanRef booleanRef, ImageView imageView, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        uiModeChangeLauncherActivity.ziEMq();
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setBackgroundColor(((Integer) animatedValue).intValue());
        Window window = uiModeChangeLauncherActivity.getWindow();
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        window.setStatusBarColor(((Integer) animatedValue2).intValue());
        if (booleanRef.element || animator.getAnimatedFraction() <= 0.5f) {
            return;
        }
        imageView.setImageResource(R.drawable.ic_paytm_icon_animated);
        booleanRef.element = true;
    }

    public static final void vvJ24K(LottieAnimationView lottieAnimationView, UiModeChangeLauncherActivity uiModeChangeLauncherActivity, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        lottieAnimationView.setProgress(((Float) animatedValue).floatValue());
        Object animatedValue2 = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() > 0.2f) {
            uiModeChangeLauncherActivity.ziEMq();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(!Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.style.Theme_UiModeChangeLauncher_Dark : R.style.Theme_UiModeChangeLauncher_Light);
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        boolean z10 = extras != null ? extras.getBoolean("launch_for_dark") : false;
        setContentView(R.layout.activity_dark_rocket_launcher_activity);
        final View viewFindViewById = findViewById(R.id.root);
        final ImageView imageView = (ImageView) findViewById(R.id.imageView);
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.animationView);
        lottieAnimationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (z10) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(2000L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.landingpage.activity.darkmode.AAnYcst
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    UiModeChangeLauncherActivity.vvJ24K(lottieAnimationView, this, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addListener(new XbU7b(valueAnimatorOfFloat, this));
            valueAnimatorOfFloat.start();
            return;
        }
        Intrinsics.checkNotNull(lottieAnimationView);
        ExtensionsKt.setVisibility(lottieAnimationView, false);
        viewFindViewById.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.black));
        imageView.setImageResource(R.drawable.ic_paytm_icon_dark);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(SFMiYa.QR_KEY_BLACK), -1);
        valueAnimatorOfObject.setDuration(800L);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.landingpage.activity.darkmode.RFQ3AA8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                UiModeChangeLauncherActivity.eeLOeo0r(this.eszJ2B0a, viewFindViewById, booleanRef, imageView, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfObject);
        valueAnimatorOfObject.addListener(new W7Cnq5(valueAnimatorOfObject, this));
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(valueAnimatorOfObject, null), 3, null);
    }

    public final void ziEMq() {
        if (this.isReported) {
            return;
        }
        zYD7SXW6.eLbhX59K(Unit.INSTANCE);
        this.isReported = true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class W7Cnq5 implements Animator.AnimatorListener {
        public final /* synthetic */ UiModeChangeLauncherActivity aXYSYCVY;
        public final /* synthetic */ ValueAnimator eszJ2B0a;

        public W7Cnq5(ValueAnimator valueAnimator, UiModeChangeLauncherActivity uiModeChangeLauncherActivity) {
            this.eszJ2B0a = valueAnimator;
            this.aXYSYCVY = uiModeChangeLauncherActivity;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(this.aXYSYCVY);
                intentELbhX59K.addFlags(603979776);
                intentELbhX59K.putExtra("EXTRA_IS_FROM_UI_MODE_CHANGE", true);
                Result.m429constructorimpl(Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this.aXYSYCVY), null, null, this.aXYSYCVY.new LNd998w(intentELbhX59K, null), 3, null));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this.aXYSYCVY), null, null, this.aXYSYCVY.new N1vNRFSd(null), 3, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b implements Animator.AnimatorListener {
        public final /* synthetic */ UiModeChangeLauncherActivity aXYSYCVY;
        public final /* synthetic */ ValueAnimator eszJ2B0a;

        public XbU7b(ValueAnimator valueAnimator, UiModeChangeLauncherActivity uiModeChangeLauncherActivity) {
            this.eszJ2B0a = valueAnimator;
            this.aXYSYCVY = uiModeChangeLauncherActivity;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(this.aXYSYCVY);
                intentELbhX59K.addFlags(603979776);
                intentELbhX59K.putExtra("EXTRA_IS_FROM_UI_MODE_CHANGE", true);
                this.aXYSYCVY.startActivity(intentELbhX59K);
                this.aXYSYCVY.overridePendingTransition(R.anim.ui_mode_fade_in, R.anim.ui_mode_fade_out);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this.aXYSYCVY), null, null, this.aXYSYCVY.new AAnYcst(null), 3, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
