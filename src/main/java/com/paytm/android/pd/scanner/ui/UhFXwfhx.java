package com.paytm.android.pd.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.android.pd.scanner.viewmodel.ScannerSFVM;
import com.paytm.android.pd.scanner.viewmodel.ScannerVM;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.storefront.common.ViewUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class UhFXwfhx implements Am.RFQ3AA8 {
    public boolean aNB31q;
    public final com.paytm.android.pd.databinding.RFQ3AA8 aXYSYCVY;
    public boolean bsO5Vo;
    public final Lazy c1pvtY;
    public boolean ceTXybVl;
    public final View d3penA;
    public final O3.RFQ3AA8 dUI84;
    public kotlinx.coroutines.IDClkQ0 eImdmIyv;
    public final Am.N1vNRFSd eLbhX59K;
    public Float eTQUrp;
    public boolean egsKh;
    public final AppCompatActivity eszJ2B0a;
    public com.paytm.android.pd.scanner.ui.SFMiYa f4bPf;
    public kotlinx.coroutines.IDClkQ0 fIz14cTt;
    public boolean fk0tr;
    public boolean gA0EO;
    public final W3.Gyx10a ivfTYNl;
    public final Lazy jAM6dcNA;
    public boolean jdF33N;
    public Animator mK94T;
    public GestureDetector mTWLV;
    public final androidx.lifecycle.D4KLUvX myMyVU;
    public boolean n84TFkA9;
    public float nyeBEo;
    public final com.paytm.android.pd.scanner.usecase.Lx1jI oZ7qYn;
    public final W3.W7Cnq5 osx7Pl0E;
    public final Lazy oyaOvpOs;
    public final kotlinx.coroutines.UjGBKKw q1ORKN;
    public final kotlinx.coroutines.UjGBKKw qLLw0g;
    public boolean rJCQt16;
    public final com.paytm.android.pd.scanner.usecase.GU39Hcg rjljd6i;
    public final Lazy rtsRj;
    public boolean sMxPLer;
    public final androidx.lifecycle.D4KLUvX sgXstV;
    public final androidx.lifecycle.O5Z56VT6 uTIfLNK0;
    public by9d0b1.AAnYcst uYRSwDm;
    public final Lazy wtGiK9b;
    public kotlinx.coroutines.flow.AliKj1I ydGaB1bU;
    public by9d0b1.AAnYcst yxejkub;
    public boolean z3luKc;
    public final Am.LNd998w zDWsfFRp;
    public final kotlinx.coroutines.UjGBKKw zPJpxWz;
    public static final LNd998w sVizei = new LNd998w(null);
    public static final int m7KrVcu = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.scanner.ui.UhFXwfhx$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1087MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ int I$0;
                int label;
                final /* synthetic */ UhFXwfhx this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1087MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super C1087MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = uhFXwfhx;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1087MY3jR c1087MY3jR = new C1087MY3jR(this.this$0, continuation);
                    c1087MY3jR.I$0 = ((Number) obj).intValue();
                    return c1087MY3jR;
                }

                public final Object invoke(int i10, Continuation<? super Unit> continuation) {
                    return ((C1087MY3jR) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.rFPiQv6();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.Qq2TyU2J sfItemRemovedFlow = this.this$0.kHUok5hr().getSfItemRemovedFlow();
                    C1087MY3jR c1087MY3jR = new C1087MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(sfItemRemovedFlow, c1087MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AppCompatActivity appCompatActivity = UhFXwfhx.this.eszJ2B0a;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(appCompatActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends AnimatorListenerAdapter {
        public final /* synthetic */ a4.MY3jR.W7Cnq5 aXYSYCVY;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.aXYSYCVY.fdmP9GD.setVisibility(8);
                this.this$0.f4bPf.rtsRj(this.this$0.aXYSYCVY.vskcqLTQ.getLottieView(), this.this$0.znIff());
                com.paytm.android.pd.scanner.ui.SFMiYa sFMiYa = this.this$0.f4bPf;
                LottieAnimationView fullScreenBurstLottieView = this.this$0.aXYSYCVY.ca3iT;
                Intrinsics.checkNotNullExpressionValue(fullScreenBurstLottieView, "fullScreenBurstLottieView");
                sFMiYa.oZ7qYn(fullScreenBurstLottieView);
                this.this$0.aXYSYCVY.i2VlO.setVisibility(8);
                this.this$0.j7Fl83(true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AXWzg4r(a4.MY3jR.W7Cnq5 w7Cnq5) {
            this.aXYSYCVY = w7Cnq5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            UhFXwfhx.this.zDWsfFRp.c7YX1WU9(this.aXYSYCVY.dUI84(), "FRAGMENT");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(UhFXwfhx.this.uTIfLNK0, null, null, new MY3jR(UhFXwfhx.this, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $muted;
            final /* synthetic */ boolean $show;
            final /* synthetic */ boolean $showMute;
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, boolean z10, boolean z11, boolean z12, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
                this.$show = z10;
                this.$showMute = z11;
                this.$muted = z12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$show, this.$showMute, this.$muted, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UhFXwfhx uhFXwfhx = this.this$0;
                boolean z10 = this.$show;
                boolean z11 = this.$showMute;
                boolean z12 = this.$muted;
                try {
                    ImageView menuBtn = uhFXwfhx.aXYSYCVY.lw3QOa;
                    Intrinsics.checkNotNullExpressionValue(menuBtn, "menuBtn");
                    menuBtn.setVisibility(z10 ? 0 : 8);
                    ImageView muteBtn = uhFXwfhx.aXYSYCVY.qLTwSRg;
                    Intrinsics.checkNotNullExpressionValue(muteBtn, "muteBtn");
                    muteBtn.setVisibility(z11 ? 0 : 8);
                    if (z11) {
                        uhFXwfhx.n84TFkA9 = z12;
                        uhFXwfhx.tsmgBj0M(z12);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e10) {
                    e10.getMessage();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zDUI84 = UhFXwfhx.this.osx7Pl0E.dUI84();
                if (zDUI84 && p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().xAepMXB()) {
                    UhFXwfhx.this.t6NhO2().jAM6dcNA();
                }
                boolean zUTIfLNK0 = UhFXwfhx.this.dUI84.uTIfLNK0("showScanner3Dots");
                boolean zWbdsoq = UhFXwfhx.this.zY0gbzI().wbdsoq(zDUI84);
                boolean zKYt7w = UhFXwfhx.this.zY0gbzI().kYt7w(zDUI84);
                kotlinx.coroutines.MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this, zUTIfLNK0, zWbdsoq, zKYt7w, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends bvyou.AAnYcst {
        @Override // bvyou.MY3jR
        /* JADX INFO: renamed from: zDWsfFRp */
        public Intent eszJ2B0a(Context context, String input) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input, "input");
            Intent intentEszJ2B0a = super.eszJ2B0a(context, input);
            intentEszJ2B0a.addFlags(1);
            return intentEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ com.paytm.utility.permission.Bv3FS eLbhX59K;

        public Gyx10a(boolean z10, com.paytm.utility.permission.Bv3FS bv3FS) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = bv3FS;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public boolean onBlocked(Context context, ArrayList arrayList) {
            Objects.toString(this.eLbhX59K);
            UhFXwfhx.this.vY04b(W3.RFQ3AA8.aXYSYCVY(this.eLbhX59K) ? UhFXwfhx.this.bbHLTg0().ivfTYNl() : UhFXwfhx.this.bbHLTg0().rjljd6i(), this.aXYSYCVY);
            return UhFXwfhx.this.rJf1uA1G();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            if (arrayList != null) {
                arrayList.size();
            }
            UhFXwfhx uhFXwfhx = UhFXwfhx.this;
            uhFXwfhx.vY04b(uhFXwfhx.bbHLTg0().osx7Pl0E(UhFXwfhx.this.nDrscDv(), !(arrayList == null || arrayList.isEmpty())), this.aXYSYCVY);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            UhFXwfhx uhFXwfhx = UhFXwfhx.this;
            uhFXwfhx.vY04b(uhFXwfhx.bbHLTg0().dUI84(), this.aXYSYCVY);
            UhFXwfhx.this.ywA25jds();
            UhFXwfhx.this.zDWsfFRp.onPermissionGranted();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onJustBlocked(Context context, ArrayList arrayList, ArrayList arrayList2) {
            UhFXwfhx uhFXwfhx = UhFXwfhx.this;
            uhFXwfhx.vY04b(uhFXwfhx.bbHLTg0().oZ7qYn(), this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends AnimatorListenerAdapter {
        public final /* synthetic */ ScannerZoomCylinderDialView aXYSYCVY;
        public final /* synthetic */ FrameLayout eLbhX59K;
        public final /* synthetic */ Function0 zDWsfFRp;

        public H8UuVVi(ScannerZoomCylinderDialView scannerZoomCylinderDialView, FrameLayout frameLayout, Function0 function0) {
            this.aXYSYCVY = scannerZoomCylinderDialView;
            this.eLbhX59K = frameLayout;
            this.zDWsfFRp = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            UhFXwfhx.this.mK94T = null;
            UhFXwfhx.this.hk3cm();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            UhFXwfhx.this.mK94T = null;
            this.aXYSYCVY.setScaleX(1.0f);
            this.aXYSYCVY.setScaleY(1.0f);
            this.aXYSYCVY.setAlpha(1.0f);
            this.aXYSYCVY.setTranslationX(0.0f);
            this.aXYSYCVY.setTranslationY(0.0f);
            this.aXYSYCVY.setVisibility(0);
            this.eLbhX59K.setVisibility(4);
            this.eLbhX59K.setAlpha(1.0f);
            UhFXwfhx.this.ovlLw();
            Function0 function0 = this.zDWsfFRp;
            if (function0 != null) {
                function0.invoke();
            } else {
                UhFXwfhx.this.i79wcYC();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ UhFXwfhx $this_runCatching;
        final /* synthetic */ Uri $uri;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function0 {
            public AAnYcst(Object obj) {
                super(0, obj, UhFXwfhx.class, "onGalleryQRNotFound", "onGalleryQRNotFound()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m343invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m343invoke() {
                ((UhFXwfhx) this.receiver).bxY7oY();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
            public MY3jR(Object obj) {
                super(1, obj, UhFXwfhx.class, "onGalleryQRFound", "onGalleryQRFound(Lnet/one97/paytm/scanNPay/BarcodeData;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Am.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Am.MY3jR p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                ((UhFXwfhx) this.receiver).qIyFhFZs(p10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Uri uri, UhFXwfhx uhFXwfhx, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$this_runCatching = uhFXwfhx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = new HicDZW(this.$uri, this.$this_runCatching, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Uri uri = this.$uri;
            if (uri != null) {
                UhFXwfhx uhFXwfhx = this.$this_runCatching;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    uhFXwfhx.zDWsfFRp.jAMNa31d(uri, new MY3jR(uhFXwfhx), new AAnYcst(uhFXwfhx));
                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m435isFailureimpl(objM429constructorimpl);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $muted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(boolean z10, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$muted = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new JQAVH(this.$muted, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UhFXwfhx.this.zY0gbzI().yFlnvGrD(this.$muted);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        int label;

        public Jg4Z0Io9(Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new Jg4Z0Io9(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zEszJ2B0a = UhFXwfhx.this.osx7Pl0E.eszJ2B0a();
            if (zEszJ2B0a) {
                UhFXwfhx uhFXwfhx = UhFXwfhx.this;
                UhFXwfhx.bJqVw(uhFXwfhx, uhFXwfhx.aXYSYCVY.vskcqLTQ.getLottieView(), com.paytm.android.pd.scanner.ui.SFMiYa.AAnYcst.BORDER, null, null, false, null, null, null, 252, null);
            }
            UhFXwfhx.this.zY0gbzI().uGNMI(zEszJ2B0a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements androidx.lifecycle.KpPYc30.RFQ3AA8 {
        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public androidx.lifecycle.Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new ScannerSFVM();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UhFXwfhx eszJ2B0a(AppCompatActivity activity, com.paytm.android.pd.databinding.RFQ3AA8 binding, Am.N1vNRFSd scanConfig, Am.LNd998w controller, W3.Gyx10a scannerSFInterface) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
            Intrinsics.checkNotNullParameter(controller, "controller");
            Intrinsics.checkNotNullParameter(scannerSFInterface, "scannerSFInterface");
            return new UhFXwfhx(activity, binding, scanConfig, controller, scannerSFInterface, new W3.JQAVH(p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs(), p760z3.RFQ3AA8.eszJ2B0a().n84TFkA9(), p760z3.RFQ3AA8.eszJ2B0a().myMyVU(), p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY(), "scanning_QR_3"), p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs(), p760z3.RFQ3AA8.eszJ2B0a().dUI84(), new com.paytm.android.pd.scanner.usecase.JQAVH(null, 1, null), kotlinx.coroutines.Q5YIo.aXYSYCVY(), p760z3.RFQ3AA8.eszJ2B0a().wtGiK9b(), kotlinx.coroutines.Q5YIo.eLbhX59K());
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 implements androidx.lifecycle.KpPYc30.RFQ3AA8 {
        public LksRT6() {
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public androidx.lifecycle.Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            ScannerVM scannerVMEszJ2B0a = p760z3.RFQ3AA8.eszJ2B0a().fk0tr().eszJ2B0a(UhFXwfhx.this.eLbhX59K, UhFXwfhx.this.osx7Pl0E, "scanning_QR_3");
            Intrinsics.checkNotNull(scannerVMEszJ2B0a, "null cannot be cast to non-null type T of com.paytm.android.pd.scanner.ui.ScannerUIContainerV2.vm_delegate$lambda$7.<no name provided>.create");
            return scannerVMEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ UhFXwfhx njNibPNp;

            public MY3jR(UhFXwfhx uhFXwfhx) {
                this.njNibPNp = uhFXwfhx;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MotionEvent motionEvent, Continuation continuation) {
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    this.njNibPNp.z3luKc = false;
                }
                this.njNibPNp.xtQACAHT(motionEvent);
                return Unit.INSTANCE;
            }
        }

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = androidx.lifecycle.JQAVH.aXYSYCVY(UhFXwfhx.this.osx7Pl0E(), UhFXwfhx.this.eszJ2B0a.getLifecycle(), null, 2, null);
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this);
                this.label = 1;
                if (hicDZWAXYSYCVY.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.scanner.ui.UhFXwfhx$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1088MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.scanner.ui.UhFXwfhx$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1089MY3jR extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ UhFXwfhx this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1089MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super C1089MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = uhFXwfhx;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1089MY3jR c1089MY3jR = new C1089MY3jR(this.this$0, continuation);
                    c1089MY3jR.L$0 = obj;
                    return c1089MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(p008a4.MY3jR mY3jR, Continuation<? super Unit> continuation) {
                    return ((C1089MY3jR) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    p008a4.MY3jR mY3jR = (p008a4.MY3jR) this.L$0;
                    Objects.toString(mY3jR);
                    this.this$0.hOufK(mY3jR);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1088MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super C1088MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1088MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW states = this.this$0.zY0gbzI().getStates();
                    C1089MY3jR c1089MY3jR = new C1089MY3jR(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(states, c1089MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1088MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AppCompatActivity appCompatActivity = UhFXwfhx.this.eszJ2B0a;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                C1088MY3jR c1088MY3jR = new C1088MY3jR(UhFXwfhx.this, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(appCompatActivity, aAnYcst, c1088MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[b4.MY3jR.RFQ3AA8.values().length];
            try {
                iArr[b4.MY3jR.RFQ3AA8.TOP_TO_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[com.paytm.android.pd.scanner.ui.SFMiYa.MY3jR.values().length];
            try {
                iArr2[com.paytm.android.pd.scanner.ui.SFMiYa.MY3jR.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[com.paytm.android.pd.scanner.ui.SFMiYa.MY3jR.REVOKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.paytm.android.pd.scanner.ui.SFMiYa.MY3jR.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<com.paytm.utility.permission.Bv3FS, Unit> $onResolved;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return com.paytm.utility.permission.VVpVRy.aXYSYCVY(this.this$0.eszJ2B0a, "android.permission.CAMERA");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super com.paytm.utility.permission.Bv3FS> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NUIvmoc(Function1<? super com.paytm.utility.permission.Bv3FS, Unit> function1, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$onResolved = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new NUIvmoc(this.$onResolved, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKw = UhFXwfhx.this.zPJpxWz;
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.paytm.utility.permission.Bv3FS bv3FS = (com.paytm.utility.permission.Bv3FS) obj;
            Objects.toString(bv3FS);
            W3.AAnYcst aAnYcstBbHLTg0 = UhFXwfhx.this.bbHLTg0();
            Intrinsics.checkNotNull(bv3FS);
            aAnYcstBbHLTg0.qLLw0g(bv3FS);
            UhFXwfhx.this.tF6en9aP();
            this.$onResolved.invoke(bv3FS);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ UhFXwfhx this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(long j10, UhFXwfhx uhFXwfhx, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$delayMs = j10;
            this.this$0 = uhFXwfhx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new O5Z56VT6(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.$delayMs;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.q621agW(true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O5Z56VT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX INFO: renamed from: com.paytm.android.pd.scanner.ui.UhFXwfhx$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1090MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[androidx.lifecycle.VI3TfJlk.MY3jR.values().length];
                    try {
                        iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.lifecycle.VI3TfJlk.MY3jR mY3jR, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int i10 = C1090MY3jR.eszJ2B0a[((androidx.lifecycle.VI3TfJlk.MY3jR) this.L$0).ordinal()];
                if (i10 == 1) {
                    this.this$0.dUI84.mK94T();
                } else if (i10 == 2) {
                    this.this$0.eeLOeo0r();
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JJm5yZfKh = UhFXwfhx.this.zDWsfFRp.jm5yZfKh();
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(qq2TyU2JJm5yZfKh, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ androidx.fragment.app.VVpVRy gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public SFMiYa(String str, Function0 function0, androidx.fragment.app.VVpVRy vVpVRy) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = vVpVRy;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(androidx.lifecycle.RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.vo5p9AUA.invoke();
            androidx.fragment.app.VVpVRy vVpVRy = this.gmzPK;
            try {
                Result.Companion companion = Result.INSTANCE;
                vVpVRy.getLifecycle().zDWsfFRp(this);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        int label;

        public U080F(Continuation<? super U080F> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new U080F(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Toast.makeText(UhFXwfhx.this.eszJ2B0a, p760z3.VI3TfJlk.format_not_supported, 0).show();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return com.paytm.utility.permission.VVpVRy.aXYSYCVY(this.this$0.eszJ2B0a, "android.permission.CAMERA");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super com.paytm.utility.permission.Bv3FS> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new VI3TfJlk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.UjGBKKw ujGBKKw = UhFXwfhx.this.zPJpxWz;
                MY3jR mY3jR = new MY3jR(UhFXwfhx.this, null);
                this.label = 1;
                obj = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.paytm.utility.permission.Bv3FS bv3FS = (com.paytm.utility.permission.Bv3FS) obj;
            UhFXwfhx uhFXwfhx = UhFXwfhx.this;
            Intrinsics.checkNotNull(bv3FS);
            UhFXwfhx.yTRok27e(uhFXwfhx, bv3FS, false, 2, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref.BooleanRef $isLogged;
            final /* synthetic */ long $start;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ UhFXwfhx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.BooleanRef booleanRef, long j10, UhFXwfhx uhFXwfhx, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$isLogged = booleanRef;
                this.$start = j10;
                this.this$0 = uhFXwfhx;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$isLogged, this.$start, this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    Ref.BooleanRef booleanRef = this.$isLogged;
                    if (!booleanRef.element) {
                        booleanRef.element = true;
                        this.this$0.zDWsfFRp.m8rcW6(Am.XbU7b.RECENTS_DATA_LOAD_TIME, System.currentTimeMillis() - this.$start);
                    }
                    UhFXwfhx uhFXwfhx = this.this$0;
                    this.label = 1;
                    if (uhFXwfhx.cS1hSU(list, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(List<com.paytm.android.pd.scanner.usecase.NUIvmoc> list, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UhFXwfhx.this.new VVpVRy(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = UhFXwfhx.this.oZ7qYn.eszJ2B0a(2);
                MY3jR mY3jR = new MY3jR(booleanRef, jCurrentTimeMillis, UhFXwfhx.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWEszJ2B0a, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<com.paytm.android.pd.scanner.usecase.NUIvmoc> $list;
        int label;
        final /* synthetic */ UhFXwfhx this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(List<com.paytm.android.pd.scanner.usecase.NUIvmoc> list, UhFXwfhx uhFXwfhx, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$list = list;
            this.this$0 = uhFXwfhx;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$list, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x007c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Objects.toString(this.$list);
            UhFXwfhx uhFXwfhx = this.this$0;
            List<com.paytm.android.pd.scanner.usecase.NUIvmoc> list = this.$list;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (uhFXwfhx.dUI84.uTIfLNK0("NewRecentDesignOnScanner")) {
                uhFXwfhx.aXYSYCVY.nhkrxQ.setRecentImageSize(32);
                OverlappingRecentViewV2 overlappingRecentsViewInContainer = uhFXwfhx.aXYSYCVY.nhkrxQ;
                Intrinsics.checkNotNullExpressionValue(overlappingRecentsViewInContainer, "overlappingRecentsViewInContainer");
                overlappingRecentsViewInContainer.setVisibility(uhFXwfhx.aXYSYCVY.nhkrxQ.eLbhX59K(list) ? 0 : 8);
                LinearLayout recentContainer = uhFXwfhx.aXYSYCVY.c7YX1WU9;
                Intrinsics.checkNotNullExpressionValue(recentContainer, "recentContainer");
                OverlappingRecentViewV2 overlappingRecentsViewInContainer2 = uhFXwfhx.aXYSYCVY.nhkrxQ;
                Intrinsics.checkNotNullExpressionValue(overlappingRecentsViewInContainer2, "overlappingRecentsViewInContainer");
                if (overlappingRecentsViewInContainer2.getVisibility() == 0) {
                    LinearLayout layoutPermission = uhFXwfhx.aXYSYCVY.sRtu3PUY;
                    Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
                    if (layoutPermission.getVisibility() == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                recentContainer.setVisibility(z10 ? 0 : 8);
            } else {
                OverlappingRecentViewV2 overlappingRecentsView = uhFXwfhx.aXYSYCVY.kEFka3;
                Intrinsics.checkNotNullExpressionValue(overlappingRecentsView, "overlappingRecentsView");
                overlappingRecentsView.setVisibility(uhFXwfhx.aXYSYCVY.kEFka3.eLbhX59K(list) ? 0 : 8);
            }
            this.this$0.zDWsfFRp.m8rcW6(Am.XbU7b.RECENTS_UI_RENDERING_TIME, System.currentTimeMillis() - jCurrentTimeMillis);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends AnimatorListenerAdapter {
        public final /* synthetic */ ScannerZoomCylinderDialView aXYSYCVY;
        public final /* synthetic */ FrameLayout eLbhX59K;

        public XR9Xco(ScannerZoomCylinderDialView scannerZoomCylinderDialView, FrameLayout frameLayout) {
            this.aXYSYCVY = scannerZoomCylinderDialView;
            this.eLbhX59K = frameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            UhFXwfhx.this.mK94T = null;
            UhFXwfhx.this.hk3cm();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            UhFXwfhx.this.mK94T = null;
            this.aXYSYCVY.setVisibility(8);
            this.aXYSYCVY.setScaleX(1.0f);
            this.aXYSYCVY.setScaleY(1.0f);
            this.aXYSYCVY.setAlpha(1.0f);
            this.aXYSYCVY.setTranslationX(0.0f);
            this.aXYSYCVY.setTranslationY(0.0f);
            this.eLbhX59K.setVisibility(0);
            this.eLbhX59K.setAlpha(1.0f);
            UhFXwfhx.this.ovlLw();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements ScannerZoomCylinderDialView.RFQ3AA8 {
        public XbU7b() {
        }

        @Override // com.paytm.android.pd.scanner.ui.ScannerZoomCylinderDialView.RFQ3AA8
        public void aXYSYCVY(float f10, boolean z10) {
            if (z10 && !UhFXwfhx.this.jdF33N) {
                UhFXwfhx.this.jdF33N = true;
                UhFXwfhx.this.gA0EO = true;
                UhFXwfhx.this.zY0gbzI().jG8vLKI();
            }
            UhFXwfhx.this.i79wcYC();
            UhFXwfhx.this.leZeY(f10);
        }

        @Override // com.paytm.android.pd.scanner.ui.ScannerZoomCylinderDialView.RFQ3AA8
        public void eLbhX59K() {
            UhFXwfhx.this.jdF33N = false;
            UhFXwfhx.this.i79wcYC();
        }

        @Override // com.paytm.android.pd.scanner.ui.ScannerZoomCylinderDialView.RFQ3AA8
        public void eszJ2B0a(float f10, boolean z10) {
            UhFXwfhx.this.leZeY(f10);
            UhFXwfhx.this.i79wcYC();
        }
    }

    public UhFXwfhx(AppCompatActivity activity, com.paytm.android.pd.databinding.RFQ3AA8 binding, Am.N1vNRFSd scanConfig, Am.LNd998w cameraController, W3.Gyx10a scannerSFInterface, W3.W7Cnq5 scannerAnimConfig, O3.RFQ3AA8 communicator, com.paytm.android.pd.scanner.usecase.Lx1jI getRecentBubblesUseCase, com.paytm.android.pd.scanner.usecase.GU39Hcg frameTimeAnalyticsUseCase, kotlinx.coroutines.UjGBKKw ioDispatcher, kotlinx.coroutines.UjGBKKw defaultDispatcher, kotlinx.coroutines.UjGBKKw mainDispatcher) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(scannerSFInterface, "scannerSFInterface");
        Intrinsics.checkNotNullParameter(scannerAnimConfig, "scannerAnimConfig");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(getRecentBubblesUseCase, "getRecentBubblesUseCase");
        Intrinsics.checkNotNullParameter(frameTimeAnalyticsUseCase, "frameTimeAnalyticsUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = binding;
        this.eLbhX59K = scanConfig;
        this.zDWsfFRp = cameraController;
        this.ivfTYNl = scannerSFInterface;
        this.osx7Pl0E = scannerAnimConfig;
        this.dUI84 = communicator;
        this.oZ7qYn = getRecentBubblesUseCase;
        this.rjljd6i = frameTimeAnalyticsUseCase;
        this.zPJpxWz = ioDispatcher;
        this.qLLw0g = defaultDispatcher;
        this.q1ORKN = mainDispatcher;
        this.uTIfLNK0 = androidx.lifecycle.IMpOqqn.eszJ2B0a(activity);
        this.jAM6dcNA = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UhFXwfhx.b1ka9(this.njNibPNp));
            }
        });
        this.rtsRj = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.dSqtT(this.njNibPNp);
            }
        });
        this.oyaOvpOs = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.owktvLvb(this.njNibPNp);
            }
        });
        this.c1pvtY = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.PNhZ1c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.iH2Sq1o7(this.njNibPNp);
            }
        });
        this.nyeBEo = 1.0f;
        this.wtGiK9b = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.MCUSO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.hE6Cgm(this.njNibPNp);
            }
        });
        View fadeOutView = binding.i2VlO;
        Intrinsics.checkNotNullExpressionValue(fadeOutView, "fadeOutView");
        this.d3penA = fadeOutView;
        this.myMyVU = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(ScannerVM.class), new Function0() { // from class: com.paytm.android.pd.scanner.ui.HTDmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.wAaBOFLE(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.pd.scanner.ui.B7jyquGm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.c7h0nDNJ(this.njNibPNp);
            }
        }, null, 8, null);
        this.sgXstV = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(ScannerSFVM.class), new Function0() { // from class: com.paytm.android.pd.scanner.ui.IGWlX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.fgJ48(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.pd.scanner.ui.Wl27nX2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.gW1Jxr();
            }
        }, null, 8, null);
        Objects.toString(binding);
        this.f4bPf = new com.paytm.android.pd.scanner.ui.SFMiYa(cameraController, scannerAnimConfig.dUI84());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(activity), null, null, new MY3jR(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(activity), null, null, new AAnYcst(null), 3, null);
        activity.getLifecycle().eszJ2B0a(new androidx.lifecycle.XR9Xco() { // from class: com.paytm.android.pd.scanner.ui.Sk4GIh
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                UhFXwfhx.sgCXktTD(this.njNibPNp, rkdvoZ, mY3jR);
            }
        });
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(activity), null, null, new RFQ3AA8(null), 3, null);
        this.ydGaB1bU = kotlinx.coroutines.flow.RNKsLmd.eszJ2B0a(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
    }

    public static final Unit aJzbOa5L(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void aaT6EaG(UhFXwfhx uhFXwfhx, QRBoundaryImageView qRBoundaryImageView, a4.MY3jR.W7Cnq5 w7Cnq5) {
        uhFXwfhx.adXMZ(qRBoundaryImageView, w7Cnq5);
    }

    public static final Unit ahxwvx7(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final boolean b1ka9(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.dUI84.aXYSYCVY("chat_dsr_cp");
    }

    public static /* synthetic */ void bJqVw(UhFXwfhx uhFXwfhx, LottieAnimationView lottieAnimationView, com.paytm.android.pd.scanner.ui.SFMiYa.AAnYcst aAnYcst, Integer num, Integer num2, boolean z10, Function0 function0, Function0 function1, Function0 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            num2 = null;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        if ((i10 & 32) != 0) {
            function0 = null;
        }
        if ((i10 & 64) != 0) {
            function1 = null;
        }
        if ((i10 & 128) != 0) {
            function2 = null;
        }
        uhFXwfhx.gSaZIdj(lottieAnimationView, aAnYcst, num, num2, z10, function0, function1, function2);
    }

    public static final Unit bx8pGa(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.j7Fl83(false);
        uhFXwfhx.vZ7b2(uhFXwfhx.d3penA, 300L);
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 c7h0nDNJ(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.new LksRT6();
    }

    public static final Unit cC1u7(UhFXwfhx uhFXwfhx, com.paytm.utility.permission.Bv3FS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (W3.RFQ3AA8.eszJ2B0a(state)) {
            i8UtiT(uhFXwfhx, uhFXwfhx.bbHLTg0().rjljd6i(), false, 2, null);
        } else {
            yTRok27e(uhFXwfhx, state, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final void cSLNcU(UhFXwfhx uhFXwfhx, View view) {
        uhFXwfhx.zDWsfFRp.onBackPressed();
    }

    public static final void d1Kf5(ScannerZoomCylinderDialView scannerZoomCylinderDialView, UhFXwfhx uhFXwfhx, float f10, float f11, FrameLayout frameLayout, ValueAnimator va2) {
        Intrinsics.checkNotNullParameter(va2, "va");
        Object animatedValue = va2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        scannerZoomCylinderDialView.setScaleX(uhFXwfhx.um2Aw(f10, 1.0f, fFloatValue));
        scannerZoomCylinderDialView.setScaleY(uhFXwfhx.um2Aw(f11, 1.0f, fFloatValue));
        float fN40GqHTQ = uhFXwfhx.n40GqHTQ(fFloatValue, 0.08f);
        scannerZoomCylinderDialView.setAlpha(fN40GqHTQ);
        frameLayout.setAlpha(1.0f - fN40GqHTQ);
    }

    public static final com.paytm.android.pd.scanner.ui.Jg4Z0Io9 dSqtT(UhFXwfhx uhFXwfhx) {
        return com.paytm.android.pd.scanner.ui.Jg4Z0Io9.ivfTYNl.eszJ2B0a(uhFXwfhx.eszJ2B0a, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().ydGaB1bU(), uhFXwfhx.osx7Pl0E.dUI84());
    }

    public static final Unit dalcauvV(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.rjljd6i.aXYSYCVY();
        uhFXwfhx.pYrsb().eLbhX59K();
        uhFXwfhx.t6NhO2().rJCQt16();
        uhFXwfhx.aXYSYCVY.fdmP9GD.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void dqdxF(UhFXwfhx uhFXwfhx, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        uhFXwfhx.ioVdxLDA(function0);
    }

    public static final void e6rmnLZn(UhFXwfhx uhFXwfhx, View view) {
        LinearLayout recentContainer = uhFXwfhx.aXYSYCVY.c7YX1WU9;
        Intrinsics.checkNotNullExpressionValue(recentContainer, "recentContainer");
        uhFXwfhx.iu8f9oI(recentContainer);
        uhFXwfhx.vOPeUOp("recents_clicked");
    }

    public static final Unit eGN7m5(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void eeGvX4e(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final Unit eexffCIX(UhFXwfhx uhFXwfhx) {
        com.paytm.android.pd.scanner.usecase.GU39Hcg.MY3jR mY3jREszJ2B0a = uhFXwfhx.rjljd6i.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            uhFXwfhx.zY0gbzI().o8XBpFs(mY3jREszJ2B0a);
        }
        uhFXwfhx.f4bPf.rtsRj(uhFXwfhx.aXYSYCVY.vskcqLTQ.getLottieView(), uhFXwfhx.d3penA);
        com.paytm.android.pd.scanner.ui.SFMiYa sFMiYa = uhFXwfhx.f4bPf;
        LottieAnimationView fullScreenBurstLottieView = uhFXwfhx.aXYSYCVY.ca3iT;
        Intrinsics.checkNotNullExpressionValue(fullScreenBurstLottieView, "fullScreenBurstLottieView");
        sFMiYa.oZ7qYn(fullScreenBurstLottieView);
        uhFXwfhx.aXYSYCVY.i2VlO.setVisibility(8);
        uhFXwfhx.j7Fl83(true);
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.PNhZ1c fgJ48(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.eszJ2B0a.getViewModelStore();
    }

    public static final Unit gQqCm(Function0 function0, Function0 function1, Function0 function2, com.paytm.android.pd.scanner.ui.SFMiYa.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = N1vNRFSd.aXYSYCVY[event.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (function2 != null) {
                    function2.invoke();
                }
            } else if (function1 != null) {
                function1.invoke();
            }
        } else if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void gUh8W(UhFXwfhx uhFXwfhx, net.one97.paytm.design.element.VaiTyLF vaiTyLF, View view) {
        uhFXwfhx.zY0gbzI().mpAwBV(DirectFormItemType.CANCEL);
        vaiTyLF.dismiss();
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 gW1Jxr() {
        return new JmXmcSi();
    }

    public static final Xad7syi hE6Cgm(UhFXwfhx uhFXwfhx) {
        return Xad7syi.aXYSYCVY.aXYSYCVY(uhFXwfhx.dUI84.htsFy("chat_scan_zm_mult", null));
    }

    public static final void hLnhOuCL(UhFXwfhx uhFXwfhx, View view) {
        boolean z10 = !uhFXwfhx.n84TFkA9;
        uhFXwfhx.n84TFkA9 = z10;
        uhFXwfhx.t6NhO2().oyaOvpOs(z10);
        uhFXwfhx.tsmgBj0M(z10);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(uhFXwfhx.uTIfLNK0, uhFXwfhx.zPJpxWz, null, uhFXwfhx.new JQAVH(z10, null), 2, null);
    }

    public static final void hvhb3(final UhFXwfhx uhFXwfhx, boolean z10) {
        if (uhFXwfhx.aXYSYCVY.getRoot().isAttachedToWindow()) {
            if (!z10) {
                dqdxF(uhFXwfhx, null, 1, null);
                return;
            }
            final float fCoerceIn = RangesKt.coerceIn(2.0f, 1.0f, uhFXwfhx.fxjjp3L().aXYSYCVY(uhFXwfhx.ueK9oLv()));
            if (fCoerceIn > 1.0f) {
                uhFXwfhx.gA0EO = true;
            }
            uhFXwfhx.ioVdxLDA(new Function0() { // from class: com.paytm.android.pd.scanner.ui.IDClkQ0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.p7HVIC(this.njNibPNp, fCoerceIn);
                }
            });
        }
    }

    public static /* synthetic */ void i8UtiT(UhFXwfhx uhFXwfhx, W3.MY3jR mY3jR, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        uhFXwfhx.vY04b(mY3jR, z10);
    }

    public static final W3.AAnYcst iH2Sq1o7(UhFXwfhx uhFXwfhx) {
        return new W3.AAnYcst(uhFXwfhx.rJf1uA1G());
    }

    public static final boolean jAMNa31d(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.zY0gbzI().kYt7w(uhFXwfhx.osx7Pl0E.dUI84());
    }

    public static final void jG8vLKI(UhFXwfhx uhFXwfhx, View view) {
        LinearLayout zoomButton = uhFXwfhx.aXYSYCVY.gWHlGdCk;
        Intrinsics.checkNotNullExpressionValue(zoomButton, "zoomButton");
        uhFXwfhx.iu8f9oI(zoomButton);
        uhFXwfhx.zY0gbzI().xh7Miikf();
        ScannerZoomCylinderDialView zoomCylinderDial = uhFXwfhx.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        if (zoomCylinderDial.getVisibility() == 0) {
            uhFXwfhx.q621agW(true);
            return;
        }
        boolean z10 = uhFXwfhx.egsKh;
        uhFXwfhx.egsKh = true;
        uhFXwfhx.jbLylZb7(!z10 && uhFXwfhx.mam7B());
    }

    public static final Unit jHZuq(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.ziEMq();
        return Unit.INSTANCE;
    }

    public static final Unit jU0WYe(UhFXwfhx uhFXwfhx, a4.MY3jR.W7Cnq5 w7Cnq5) {
        uhFXwfhx.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
        return Unit.INSTANCE;
    }

    public static final void jZtQfzH(ScannerZoomCylinderDialView scannerZoomCylinderDialView, UhFXwfhx uhFXwfhx, float f10, float f11, FrameLayout frameLayout, ValueAnimator va2) {
        Intrinsics.checkNotNullParameter(va2, "va");
        Object animatedValue = va2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        scannerZoomCylinderDialView.setScaleX(uhFXwfhx.um2Aw(1.0f, f10, fFloatValue));
        scannerZoomCylinderDialView.setScaleY(uhFXwfhx.um2Aw(1.0f, f11, fFloatValue));
        float fN40GqHTQ = uhFXwfhx.n40GqHTQ(fFloatValue, 0.32f);
        scannerZoomCylinderDialView.setAlpha(1.0f - fN40GqHTQ);
        frameLayout.setAlpha(fN40GqHTQ);
    }

    public static final Unit jcL6PiUV(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void kD6QDVn(UhFXwfhx uhFXwfhx, View view) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            uhFXwfhx.zY0gbzI().roOlr();
            Fragment fragmentIQPti = uhFXwfhx.eszJ2B0a.getSupportFragmentManager().iQPti("PDScannerSFFrag");
            Objects.toString(fragmentIQPti);
            if (fragmentIQPti instanceof W3.VI3TfJlk) {
                ((W3.VI3TfJlk) fragmentIQPti).showMenuItems();
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public static final Unit kYt7w(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void kwniG(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR, Lc.RFQ3AA8 rfq3aa8, View view) {
        uhFXwfhx.mdZSo(((a4.MY3jR.NUIvmoc) mY3jR).eszJ2B0a());
        rfq3aa8.dismiss();
    }

    public static final Unit lAA5v0F(final QRBoundaryImageView qRBoundaryImageView, final UhFXwfhx uhFXwfhx, final a4.MY3jR.W7Cnq5 w7Cnq5) {
        qRBoundaryImageView.postDelayed(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.C7hy1o
            @Override // java.lang.Runnable
            public final void run() {
                UhFXwfhx.lLajV96G(this.njNibPNp, qRBoundaryImageView, w7Cnq5);
            }
        }, 500L);
        return Unit.INSTANCE;
    }

    public static final void lJEvO(UhFXwfhx uhFXwfhx, com.paytm.android.pd.scanner.usecase.Gyx10a gyx10a, p008a4.MY3jR mY3jR) {
        Point[] pointArr;
        LinearLayout layoutPermission = uhFXwfhx.aXYSYCVY.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
        if (layoutPermission.getVisibility() == 0) {
            uhFXwfhx.zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
            uhFXwfhx.zDWsfFRp.c7YX1WU9(((a4.MY3jR.W7Cnq5) mY3jR).dUI84(), "FRAGMENT");
            return;
        }
        a4.MY3jR.W7Cnq5 w7Cnq5 = (a4.MY3jR.W7Cnq5) mY3jR;
        w7Cnq5.osx7Pl0E();
        Point[] pointArrOsx7Pl0E = w7Cnq5.osx7Pl0E();
        if (pointArrOsx7Pl0E != null) {
            ArrayList arrayList = new ArrayList(pointArrOsx7Pl0E.length);
            for (Point point : pointArrOsx7Pl0E) {
                arrayList.add(new Point(point.x, point.y));
            }
            pointArr = (Point[]) arrayList.toArray(new Point[0]);
        } else {
            pointArr = null;
        }
        if (w7Cnq5.eszJ2B0a() && !w7Cnq5.eLbhX59K()) {
            uhFXwfhx.xaBTL6e(w7Cnq5);
        } else if (w7Cnq5.eszJ2B0a() && w7Cnq5.eLbhX59K()) {
            uhFXwfhx.lRish(w7Cnq5, pointArr);
        } else {
            uhFXwfhx.dQccS3(w7Cnq5);
        }
    }

    public static final void lLajV96G(UhFXwfhx uhFXwfhx, QRBoundaryImageView qRBoundaryImageView, a4.MY3jR.W7Cnq5 w7Cnq5) {
        uhFXwfhx.adXMZ(qRBoundaryImageView, w7Cnq5);
    }

    public static final Unit m8rcW6(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR) {
        uhFXwfhx.zDWsfFRp.c7YX1WU9(((a4.MY3jR.W7Cnq5) mY3jR).dUI84(), "FRAGMENT");
        return Unit.INSTANCE;
    }

    public static final void m9CVKvQy(UhFXwfhx uhFXwfhx, b4.MY3jR.RFQ3AA8 direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Objects.toString(direction);
        if (N1vNRFSd.eszJ2B0a[direction.ordinal()] != 1) {
            direction.name();
        } else {
            if (uhFXwfhx.mVdmkF()) {
                return;
            }
            uhFXwfhx.zY0gbzI().lfkSI();
            uhFXwfhx.zDWsfFRp.vvJ24K();
        }
    }

    public static final void mHsPVeZ1(Function0 function0, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            function0.invoke();
        }
    }

    public static final Unit mbqfW(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void mnnFu(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final Unit mpAwBV(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void mtvoSHYx(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR) {
        a4.MY3jR.SFMiYa sFMiYa = (a4.MY3jR.SFMiYa) mY3jR;
        uhFXwfhx.dUI84.fk0tr(uhFXwfhx.eszJ2B0a, sFMiYa.eszJ2B0a(), sFMiYa.zDWsfFRp(), sFMiYa.aXYSYCVY(), sFMiYa.osx7Pl0E(), sFMiYa.dUI84(), sFMiYa.eLbhX59K(), sFMiYa.oZ7qYn());
    }

    public static final void nMgzJAb(UhFXwfhx uhFXwfhx, View view) {
        OverlappingRecentViewV2 overlappingRecentsView = uhFXwfhx.aXYSYCVY.kEFka3;
        Intrinsics.checkNotNullExpressionValue(overlappingRecentsView, "overlappingRecentsView");
        uhFXwfhx.iu8f9oI(overlappingRecentsView);
        uhFXwfhx.vOPeUOp("recents_clicked");
    }

    public static final Unit nTsRtF9(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR) {
        mtvoSHYx(uhFXwfhx, mY3jR);
        return Unit.INSTANCE;
    }

    public static final void nuVNgEgU(UhFXwfhx uhFXwfhx, View view) {
        LinearLayout torchButton = uhFXwfhx.aXYSYCVY.tsE7SX;
        Intrinsics.checkNotNullExpressionValue(torchButton, "torchButton");
        uhFXwfhx.iu8f9oI(torchButton);
        uhFXwfhx.zY0gbzI().nuVNgEgU(uhFXwfhx.ceTXybVl);
        uhFXwfhx.zDWsfFRp.qfNLGfG();
    }

    public static final Unit o8XBpFs(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void ouycaSm(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final ItX6BnZf owktvLvb(final UhFXwfhx uhFXwfhx) {
        return ItX6BnZf.rtsRj.osx7Pl0E(uhFXwfhx.eszJ2B0a, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().xAepMXB(), uhFXwfhx.osx7Pl0E.dUI84(), uhFXwfhx.uTIfLNK0, uhFXwfhx.zPJpxWz, new Function0() { // from class: com.paytm.android.pd.scanner.ui.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UhFXwfhx.jAMNa31d(this.njNibPNp));
            }
        });
    }

    public static final Unit p7HVIC(final UhFXwfhx uhFXwfhx, float f10) {
        uhFXwfhx.aXYSYCVY.iAc5tE.q1ORKN(f10, 380L, new Function0() { // from class: com.paytm.android.pd.scanner.ui.FtzTzIH2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.puVo4fuE(this.njNibPNp);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void pOWyalWZ(UhFXwfhx uhFXwfhx, View view) {
        uhFXwfhx.vvJ24K();
    }

    public static final Unit puVo4fuE(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.i79wcYC();
        return Unit.INSTANCE;
    }

    public static final Unit quq9gmL(UhFXwfhx uhFXwfhx, com.paytm.utility.permission.Bv3FS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (uhFXwfhx.bsO5Vo) {
            i8UtiT(uhFXwfhx, uhFXwfhx.bbHLTg0().rjljd6i(), false, 2, null);
        } else {
            uhFXwfhx.bsO5Vo = true;
            yTRok27e(uhFXwfhx, state, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit rGuJugJ(final QRBoundaryImageView qRBoundaryImageView, final UhFXwfhx uhFXwfhx, final a4.MY3jR.W7Cnq5 w7Cnq5) {
        qRBoundaryImageView.postDelayed(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.XaeRKn
            @Override // java.lang.Runnable
            public final void run() {
                UhFXwfhx.aaT6EaG(this.njNibPNp, qRBoundaryImageView, w7Cnq5);
            }
        }, 500L);
        return Unit.INSTANCE;
    }

    public static final void rJZoEBN(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR, net.one97.paytm.design.element.VaiTyLF vaiTyLF, View view) {
        ScannerVM.mnnFu(uhFXwfhx.zY0gbzI(), ((a4.MY3jR.AXWzg4r) mY3jR).eszJ2B0a(), false, 2, null);
        uhFXwfhx.zY0gbzI().mpAwBV(p497q7.SFMiYa.PUSH_GOLD_PROCEED);
        vaiTyLF.dismiss();
    }

    public static final Unit rOicYIrx(UhFXwfhx uhFXwfhx, QRBoundaryImageView qRBoundaryImageView, a4.MY3jR.W7Cnq5 w7Cnq5) {
        uhFXwfhx.adXMZ(qRBoundaryImageView, w7Cnq5);
        return Unit.INSTANCE;
    }

    public static final void rjEcYLh(UhFXwfhx uhFXwfhx, View view) {
        uhFXwfhx.vvJ24K();
    }

    public static final void roOlr(UhFXwfhx uhFXwfhx, View view) {
        LinearLayout searchLayout = uhFXwfhx.aXYSYCVY.egwiL;
        Intrinsics.checkNotNullExpressionValue(searchLayout, "searchLayout");
        uhFXwfhx.iu8f9oI(searchLayout);
        uhFXwfhx.vOPeUOp("search_clicked");
    }

    public static final Unit sTQ00MK(UhFXwfhx uhFXwfhx, View view, boolean z10) {
        uhFXwfhx.iu8f9oI(view);
        uhFXwfhx.zY0gbzI().ytuWpJ(z10);
        try {
            by9d0b1.AAnYcst aAnYcst = uhFXwfhx.uYRSwDm;
            if (aAnYcst != null) {
                aAnYcst.aXYSYCVY("image/*");
            }
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
        return Unit.INSTANCE;
    }

    public static final void sgCXktTD(UhFXwfhx uhFXwfhx, androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Object objM429constructorimpl3;
        Object objM429constructorimpl4;
        Unit unit;
        Unit unit2;
        Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            try {
                Result.Companion companion = Result.INSTANCE;
                by9d0b1.AAnYcst aAnYcst = uhFXwfhx.yxejkub;
                if (aAnYcst != null) {
                    aAnYcst.zDWsfFRp();
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                objM429constructorimpl = Result.m429constructorimpl(unit2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            try {
                by9d0b1.AAnYcst aAnYcst2 = uhFXwfhx.uYRSwDm;
                if (aAnYcst2 != null) {
                    aAnYcst2.zDWsfFRp();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM429constructorimpl2 = Result.m429constructorimpl(unit);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl2);
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = uhFXwfhx.eImdmIyv;
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            Animator animator = uhFXwfhx.mK94T;
            if (animator != null) {
                animator.cancel();
            }
            try {
                uhFXwfhx.aXYSYCVY.iAc5tE.rJCQt16();
                objM429constructorimpl3 = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th4));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl3);
            try {
                if (uhFXwfhx.oyaOvpOs.isInitialized()) {
                    uhFXwfhx.t6NhO2().rtsRj();
                }
                if (uhFXwfhx.rtsRj.isInitialized()) {
                    uhFXwfhx.pYrsb().aXYSYCVY();
                }
                objM429constructorimpl4 = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion5 = Result.INSTANCE;
                objM429constructorimpl4 = Result.m429constructorimpl(ResultKt.createFailure(th5));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl4);
            uhFXwfhx.f4bPf.rtsRj(uhFXwfhx.aXYSYCVY.vskcqLTQ.getLottieView(), uhFXwfhx.d3penA);
            uhFXwfhx.aXYSYCVY.vskcqLTQ.getLottieView().setProgress(0.0f);
            com.paytm.android.pd.scanner.ui.SFMiYa sFMiYa = uhFXwfhx.f4bPf;
            LottieAnimationView fullScreenBurstLottieView = uhFXwfhx.aXYSYCVY.ca3iT;
            Intrinsics.checkNotNullExpressionValue(fullScreenBurstLottieView, "fullScreenBurstLottieView");
            sFMiYa.dUI84(fullScreenBurstLottieView, uhFXwfhx.d3penA);
            uhFXwfhx.j7Fl83(true);
        }
    }

    public static final boolean sjlceay(UhFXwfhx uhFXwfhx, View view, MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() >= 2) {
            return !uhFXwfhx.smw6jwGK() || uhFXwfhx.mVdmkF();
        }
        return false;
    }

    public static final Unit uGNMI(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final Unit vtWRdB6(UhFXwfhx uhFXwfhx, a4.MY3jR.W7Cnq5 w7Cnq5) {
        uhFXwfhx.vX83xAS8(w7Cnq5);
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.PNhZ1c wAaBOFLE(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.eszJ2B0a.getViewModelStore();
    }

    public static final void wbdsoq(UhFXwfhx uhFXwfhx, Uri uri) {
        Objects.toString(uri);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(uhFXwfhx.uTIfLNK0, uhFXwfhx.zPJpxWz, null, new HicDZW(uri, uhFXwfhx, null), 2, null);
    }

    public static final void wsnPLH(UhFXwfhx uhFXwfhx) {
        if (uhFXwfhx.aXYSYCVY.getRoot().isAttachedToWindow()) {
            uhFXwfhx.hob1ko();
        }
    }

    public static final void xh7Miikf(UhFXwfhx uhFXwfhx, View view) {
        LinearLayout qrButton = uhFXwfhx.aXYSYCVY.aunfN;
        Intrinsics.checkNotNullExpressionValue(qrButton, "qrButton");
        uhFXwfhx.iu8f9oI(qrButton);
        uhFXwfhx.zY0gbzI().rFPiQv6();
        uhFXwfhx.sisiEl();
    }

    public static final void yFlnvGrD(UhFXwfhx uhFXwfhx, View view) {
        uhFXwfhx.q621agW(true);
    }

    public static /* synthetic */ void yTRok27e(UhFXwfhx uhFXwfhx, com.paytm.utility.permission.Bv3FS bv3FS, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = bv3FS == com.paytm.utility.permission.Bv3FS.DENIED_CAN_ASK;
        }
        uhFXwfhx.lOS5q(bv3FS, z10);
    }

    public static final void ygu2r(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final Unit ytuWpJ(UhFXwfhx uhFXwfhx) {
        uhFXwfhx.zDWsfFRp.rD35B();
        return Unit.INSTANCE;
    }

    public static final void zqwV0(UhFXwfhx uhFXwfhx, p008a4.MY3jR mY3jR, Lc.RFQ3AA8 rfq3aa8, View view) {
        ScannerVM.mnnFu(uhFXwfhx.zY0gbzI(), ((a4.MY3jR.JmXmcSi) mY3jR).eszJ2B0a(), false, 2, null);
        rfq3aa8.dismiss();
    }

    public final void aVvcBYIN() {
        View decorView;
        try {
            Result.Companion companion = Result.INSTANCE;
            Window window = this.eszJ2B0a.getWindow();
            Result.m429constructorimpl((window == null || (decorView = window.getDecorView()) == null) ? null : Boolean.valueOf(decorView.performHapticFeedback(1, 2)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // Am.RFQ3AA8
    public void aXYSYCVY(ViewGroup parent) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Objects.toString(parent);
        try {
            Result.Companion companion = Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ViewParent parent2 = this.aXYSYCVY.getRoot().getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.aXYSYCVY.getRoot());
            }
            this.aXYSYCVY.jac3rpKK.removeAllViews();
            this.aXYSYCVY.jac3rpKK.setMinimumHeight(0);
            parent.addView(this.aXYSYCVY.getRoot());
            this.zDWsfFRp.m8rcW6(Am.XbU7b.ATTACH_CHILD_VIEW_TIME, System.currentTimeMillis() - jCurrentTimeMillis);
            c8t6q();
            lfkSI();
            tLvuDX9();
            hdY4U1I();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public final void adXMZ(QRBoundaryImageView qRBoundaryImageView, a4.MY3jR.W7Cnq5 w7Cnq5) {
        j7Fl83(false);
        p524r4.AAnYcst aAnYcstZDWsfFRp = w7Cnq5.zDWsfFRp();
        qRBoundaryImageView.animate().scaleX(aAnYcstZDWsfFRp.getScaleX()).scaleY(aAnYcstZDWsfFRp.getScaleY()).translationX(aAnYcstZDWsfFRp.getTranslateX() * aAnYcstZDWsfFRp.getScaleX()).translationY(aAnYcstZDWsfFRp.getTranslateY() * aAnYcstZDWsfFRp.getScaleY()).setDuration(aAnYcstZDWsfFRp.getDuration()).setListener(new AXWzg4r(w7Cnq5)).start();
    }

    public final void ahGz5t() {
        this.sMxPLer = true;
        try {
            p497q7.VX4rr.rjljd6i(this.eszJ2B0a);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final W3.AAnYcst bbHLTg0() {
        return (W3.AAnYcst) this.c1pvtY.getValue();
    }

    public final void bxY7oY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, this.q1ORKN, null, new U080F(null), 2, null);
    }

    public final void c8t6q() {
        TextView toolbarTitle = this.aXYSYCVY.tEbMphw;
        Intrinsics.checkNotNullExpressionValue(toolbarTitle, "toolbarTitle");
        toolbarTitle.setVisibility(0);
        TextView toolbarSubtitle = this.aXYSYCVY.hPPIn;
        Intrinsics.checkNotNullExpressionValue(toolbarSubtitle, "toolbarSubtitle");
        toolbarSubtitle.setVisibility(zY0gbzI().e6rmnLZn() ? 0 : 8);
        if (zY0gbzI().nMgzJAb() && zY0gbzI().eGN7m5()) {
            ImageView bhimUpiLogoIv = this.aXYSYCVY.gmzPK;
            Intrinsics.checkNotNullExpressionValue(bhimUpiLogoIv, "bhimUpiLogoIv");
            com.paytm.android.pd.tomobile.W7Cnq5.oyaOvpOs(bhimUpiLogoIv, zY0gbzI().lLajV96G());
        } else {
            ImageView bhimUpiLogoIv2 = this.aXYSYCVY.gmzPK;
            Intrinsics.checkNotNullExpressionValue(bhimUpiLogoIv2, "bhimUpiLogoIv");
            bhimUpiLogoIv2.setVisibility(8);
        }
        ovlLw();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, this.zPJpxWz, null, new Bv3FS(null), 2, null);
    }

    public final void cD2sVQK(Activity activity) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.eszJ2B0a.finish();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final Object cS1hSU(List list, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.q1ORKN, new W7Cnq5(list, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void csdTuPIG() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new Jg4Z0Io9(null), 3, null);
    }

    public final float dPwO8aR() {
        return fxjjp3L().eLbhX59K(5.0f);
    }

    public final void dQccS3(final a4.MY3jR.W7Cnq5 w7Cnq5) {
        com.paytm.android.pd.scanner.usecase.Gyx10a gyx10a = w7Cnq5.uYRSwDm() ? com.paytm.android.pd.scanner.usecase.Gyx10a.PaytmQr : com.paytm.android.pd.scanner.usecase.Gyx10a.ThirdPartyQr;
        jeZdGEk(w7Cnq5.oZ7qYn());
        if (w7Cnq5.ivfTYNl()) {
            vX83xAS8(w7Cnq5);
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.FALLBACK, gyx10a);
            return;
        }
        if (!w7Cnq5.qLLw0g()) {
            this.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
            this.aXYSYCVY.i2VlO.setVisibility(8);
            j7Fl83(true);
            this.aXYSYCVY.fdmP9GD.setVisibility(8);
            this.f4bPf.rtsRj(this.aXYSYCVY.vskcqLTQ.getLottieView(), this.d3penA);
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
            return;
        }
        this.aXYSYCVY.fdmP9GD.removeAllViews();
        final QRBoundaryImageView qRBoundaryImageView = new QRBoundaryImageView(this.eszJ2B0a, null, 0, w7Cnq5.zPJpxWz(), 6, null);
        qRBoundaryImageView.setVisibility(0);
        qRBoundaryImageView.setQrAtCenterInstantly(new Function0() { // from class: com.paytm.android.pd.scanner.ui.HUx1xD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.rGuJugJ(qRBoundaryImageView, this, w7Cnq5);
            }
        });
        FrameLayout frameLayout = this.aXYSYCVY.fdmP9GD;
        frameLayout.addView(qRBoundaryImageView, frameLayout.getLayoutParams());
        frameLayout.setVisibility(0);
        zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.FALLBACK, gyx10a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    @Override // Am.RFQ3AA8
    public void dUI84(boolean z10) {
        int i10;
        this.ceTXybVl = z10;
        this.aXYSYCVY.rNBr2J6.setImageResource(z10 ? p760z3.Lx1jI.torch_glow : p760z3.Lx1jI.torch_off);
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        ImageView imageView = rfq3aa8.zigsCJW;
        if (z10) {
            LinearLayout layoutPermission = rfq3aa8.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
            if (layoutPermission.getVisibility() == 0) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 8;
        }
        imageView.setVisibility(i10);
    }

    @Override // Am.RFQ3AA8
    public void eLbhX59K(Am.GU39Hcg zoomState) {
        Intrinsics.checkNotNullParameter(zoomState, "zoomState");
        Objects.toString(zoomState);
        this.eTQUrp = Float.valueOf(zoomState.eszJ2B0a());
        eS7gMnr();
        float fVBYu1 = vBYu1(this.nyeBEo);
        if (fVBYu1 == this.nyeBEo) {
            l7N8t(zoomState.aXYSYCVY());
        } else {
            neHFWC(fVBYu1);
            lyNDS(fVBYu1);
        }
    }

    public final void eS7gMnr() {
        this.aXYSYCVY.iAc5tE.oyaOvpOs(1.0f, fxjjp3L().aXYSYCVY(ueK9oLv()));
    }

    public final void eeLOeo0r() {
        if (rJf1uA1G()) {
            LinearLayout layoutPermission = this.aXYSYCVY.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
            if (layoutPermission.getVisibility() == 0) {
                boolean z10 = this.sMxPLer;
                this.sMxPLer = false;
                if (p497q7.VX4rr.aXYSYCVY(this.eszJ2B0a)) {
                    ywA25jds();
                    this.zDWsfFRp.onPermissionGranted();
                } else if (z10) {
                    x2wCHV(new Function1() { // from class: com.paytm.android.pd.scanner.ui.ZKBAd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UhFXwfhx.cC1u7(this.njNibPNp, (com.paytm.utility.permission.Bv3FS) obj);
                        }
                    });
                }
            }
        }
    }

    @Override // Am.RFQ3AA8
    public void eszJ2B0a(Am.AAnYcst error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Objects.toString(error);
        if (error instanceof Am.AAnYcst.C0005AAnYcst) {
            xAtQNfA();
            ewis9();
        }
    }

    public final void ewis9() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.fIz14cTt;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.fIz14cTt = kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this.zDWsfFRp.rVVCuD()), this.qLLw0g, null, new VVpVRy(null), 2, null);
        }
    }

    public final float f65E22u() {
        return fxjjp3L().eLbhX59K(1.0f);
    }

    public final void fRUMnd(final View view, final boolean z10) {
        com.paytm.android.pd.tomobile.W7Cnq5.eLbhX59K(view, 0L, new Function0() { // from class: com.paytm.android.pd.scanner.ui.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.sTQ00MK(this.njNibPNp, view, z10);
            }
        }, 1, null);
    }

    public final Xad7syi fxjjp3L() {
        return (Xad7syi) this.wtGiK9b.getValue();
    }

    public final void gSaZIdj(LottieAnimationView lottieAnimationView, com.paytm.android.pd.scanner.ui.SFMiYa.AAnYcst aAnYcst, Integer num, Integer num2, boolean z10, final Function0 function0, final Function0 function1, final Function0 function2) {
        this.f4bPf.rjljd6i(lottieAnimationView, aAnYcst, num, num2, null, z10, new Function1() { // from class: com.paytm.android.pd.scanner.ui.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UhFXwfhx.gQqCm(function0, function1, function2, (SFMiYa.MY3jR) obj);
            }
        });
    }

    public final void hOufK(final p008a4.MY3jR mY3jR) {
        Object objM429constructorimpl;
        SpannableStringBuilder spannableStringBuilder;
        if (mY3jR instanceof a4.MY3jR.U080F) {
            this.zDWsfFRp.r5PETn();
            p9kPGd();
            return;
        }
        if (mY3jR instanceof a4.MY3jR.W7Cnq5) {
            a4.MY3jR.W7Cnq5 w7Cnq5 = (a4.MY3jR.W7Cnq5) mY3jR;
            final com.paytm.android.pd.scanner.usecase.Gyx10a gyx10a = w7Cnq5.uYRSwDm() ? com.paytm.android.pd.scanner.usecase.Gyx10a.PaytmQr : com.paytm.android.pd.scanner.usecase.Gyx10a.ThirdPartyQr;
            p9kPGd();
            if (w7Cnq5.yxejkub()) {
                uahdTd(new Function0() { // from class: com.paytm.android.pd.scanner.ui.Db8eU7XV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UhFXwfhx.m8rcW6(this.njNibPNp, mY3jR);
                    }
                });
                return;
            }
            if ((w7Cnq5.rjljd6i() || w7Cnq5.eszJ2B0a()) && W3.NUIvmoc.zDWsfFRp()) {
                this.eszJ2B0a.runOnUiThread(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.BcXKTU
                    @Override // java.lang.Runnable
                    public final void run() {
                        UhFXwfhx.lJEvO(this.njNibPNp, gyx10a, mY3jR);
                    }
                });
                return;
            } else {
                zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
                this.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
                return;
            }
        }
        if (mY3jR instanceof a4.MY3jR.SFMiYa) {
            p9kPGd();
            if (((a4.MY3jR.SFMiYa) mY3jR).ivfTYNl()) {
                uahdTd(new Function0() { // from class: com.paytm.android.pd.scanner.ui.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UhFXwfhx.nTsRtF9(this.njNibPNp, mY3jR);
                    }
                });
                return;
            } else {
                mtvoSHYx(this, mY3jR);
                return;
            }
        }
        if (mY3jR instanceof a4.MY3jR.LNd998w) {
            a4.MY3jR.LNd998w lNd998w = (a4.MY3jR.LNd998w) mY3jR;
            this.dUI84.osx7Pl0E(this.eszJ2B0a, "paytmmp://pay?pyPh=" + lNd998w.aXYSYCVY() + "&pn=" + lNd998w.eszJ2B0a() + "&utm_medium=vCard");
            return;
        }
        if (mY3jR instanceof a4.MY3jR.RFQ3AA8) {
            this.dUI84.osx7Pl0E(this.eszJ2B0a, ((a4.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a());
            return;
        }
        if (mY3jR instanceof p008a4.MY3jR.C0269MY3jR) {
            Bundle bundle = new Bundle();
            p008a4.MY3jR.C0269MY3jR c0269MY3jR = (p008a4.MY3jR.C0269MY3jR) mY3jR;
            bundle.putString("qrCodeId", c0269MY3jR.aXYSYCVY());
            bundle.putBoolean("isFromScan", c0269MY3jR.eLbhX59K());
            this.dUI84.handleDeeplink(this.eszJ2B0a, c0269MY3jR.eszJ2B0a(), bundle);
            return;
        }
        if (mY3jR instanceof a4.MY3jR.VVpVRy) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(((a4.MY3jR.VVpVRy) mY3jR).eszJ2B0a());
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            if (intent.resolveActivity(this.eszJ2B0a.getPackageManager()) != null) {
                this.eszJ2B0a.startActivity(intent);
                return;
            }
            return;
        }
        if (mY3jR instanceof a4.MY3jR.Lx1jI) {
            try {
                this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", ((a4.MY3jR.Lx1jI) mY3jR).eszJ2B0a()));
                return;
            } catch (ActivityNotFoundException unused) {
                this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", ((a4.MY3jR.Lx1jI) mY3jR).aXYSYCVY()));
                return;
            }
        }
        if (mY3jR instanceof a4.MY3jR.JQAVH) {
            try {
                this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", ((a4.MY3jR.JQAVH) mY3jR).eszJ2B0a()));
                return;
            } catch (ActivityNotFoundException unused2) {
                this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", ((a4.MY3jR.JQAVH) mY3jR).aXYSYCVY()));
                return;
            }
        }
        if (mY3jR instanceof a4.MY3jR.XbU7b) {
            this.eszJ2B0a.startActivity(new Intent("android.intent.action.VIEW", ((a4.MY3jR.XbU7b) mY3jR).eszJ2B0a().normalizeScheme()));
            this.eszJ2B0a.finish();
            return;
        }
        if (mY3jR instanceof a4.MY3jR.GU39Hcg) {
            a4.MY3jR.GU39Hcg gU39Hcg = (a4.MY3jR.GU39Hcg) mY3jR;
            Uri uri = Uri.parse(gU39Hcg.aXYSYCVY());
            Bundle bundle2 = new Bundle();
            bundle2.putString(p497q7.SFMiYa.EDC_ACQUIRMENT_ID, uri.getQueryParameter(p497q7.SFMiYa.EDC_ACQUIRMENT_ID));
            bundle2.putString(p497q7.SFMiYa.EDC_TID, uri.getQueryParameter(p497q7.SFMiYa.EDC_TID));
            bundle2.putString("mid", uri.getQueryParameter("mid"));
            bundle2.putString("dsn", uri.getQueryParameter("dsn"));
            bundle2.putBoolean("showTitleBar", false);
            bundle2.putBoolean("showBackButton", false);
            this.dUI84.bsO5Vo(this.eszJ2B0a, gU39Hcg.eszJ2B0a(), gU39Hcg.eLbhX59K(), bundle2, false);
            return;
        }
        if (mY3jR instanceof a4.MY3jR.HicDZW) {
            this.dUI84.cNOKsX(this.eszJ2B0a, ((a4.MY3jR.HicDZW) mY3jR).eszJ2B0a());
            return;
        }
        if (mY3jR instanceof a4.MY3jR.N1vNRFSd) {
            a4.MY3jR.N1vNRFSd n1vNRFSd = (a4.MY3jR.N1vNRFSd) mY3jR;
            if (n1vNRFSd.aXYSYCVY()) {
                if (this.dUI84.handleDeeplink(this.eszJ2B0a, n1vNRFSd.eszJ2B0a(), new Bundle())) {
                    return;
                }
                this.zDWsfFRp.rD35B();
                return;
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("isGalleryScan", n1vNRFSd.eLbhX59K());
            bundle3.putBoolean("isFromScan", true);
            bundle3.putBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
            if (this.dUI84.handleDeeplink(this.eszJ2B0a, n1vNRFSd.eszJ2B0a(), bundle3)) {
                return;
            }
            zY0gbzI().nTsRtF9(n1vNRFSd.eszJ2B0a(), n1vNRFSd.eLbhX59K());
            return;
        }
        if (mY3jR instanceof a4.MY3jR.VI3TfJlk) {
            vZVj6pRS();
            this.zDWsfFRp.rD35B();
            return;
        }
        if (mY3jR instanceof a4.MY3jR.AAnYcst) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if (((a4.MY3jR.AAnYcst) mY3jR).eszJ2B0a()) {
                    net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.aXYSYCVY.ytgMq);
                } else {
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.aXYSYCVY.ytgMq);
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            Result.m428boximpl(objM429constructorimpl);
            return;
        }
        if (mY3jR instanceof a4.MY3jR.Bv3FS) {
            this.dUI84.rCZ0V(this.eszJ2B0a, ((a4.MY3jR.Bv3FS) mY3jR).eszJ2B0a());
            cD2sVQK(this.eszJ2B0a);
            return;
        }
        if (mY3jR instanceof a4.MY3jR.AXWzg4r) {
            AppCompatActivity appCompatActivity = this.eszJ2B0a;
            final net.one97.paytm.design.element.VaiTyLF vaiTyLF = new net.one97.paytm.design.element.VaiTyLF();
            String string = appCompatActivity.getString(p760z3.VI3TfJlk.on_time_confirmation_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            vaiTyLF.nZA6mbkU(string);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = appCompatActivity.getString(p760z3.VI3TfJlk.on_time_confirmation_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{((a4.MY3jR.AXWzg4r) mY3jR).eszJ2B0a()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            vaiTyLF.zQo6G(str);
            vaiTyLF.sxFvHXY(p760z3.Lx1jI.ic_external_popup_svg);
            String string3 = appCompatActivity.getString(p760z3.VI3TfJlk.mt_new_edb_proceed_btn);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            vaiTyLF.eKMa02P(string3, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.ZIAa4n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UhFXwfhx.rJZoEBN(this.njNibPNp, mY3jR, vaiTyLF, view);
                }
            });
            String string4 = appCompatActivity.getString(p760z3.VI3TfJlk.pd_text_cancel);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            vaiTyLF.ncaY0ovd(string4, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.FjjWA4N
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UhFXwfhx.gUh8W(this.njNibPNp, vaiTyLF, view);
                }
            });
            vaiTyLF.kizXFy(new Function0() { // from class: com.paytm.android.pd.scanner.ui.Ctz0A
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.kYt7w(this.njNibPNp);
                }
            });
            mVyDwN(vaiTyLF, new Function0() { // from class: com.paytm.android.pd.scanner.ui.OhhnIqrf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.eGN7m5(this.njNibPNp);
                }
            });
            vaiTyLF.show(appCompatActivity.getSupportFragmentManager(), vaiTyLF.getTag());
            return;
        }
        if (mY3jR instanceof a4.MY3jR.NUIvmoc) {
            final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
            rfq3aa8.kizXFy("");
            rfq3aa8.oBgel(((a4.MY3jR.NUIvmoc) mY3jR).eszJ2B0a());
            rfq3aa8.setCancelable(true);
            String string5 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.copy);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            rfq3aa8.ncaY0ovd(string5, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.HUwff
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UhFXwfhx.kwniG(this.njNibPNp, mY3jR, rfq3aa8, view);
                }
            });
            String string6 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.close);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            rfq3aa8.tGEOvI2(string6, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.LzHtV
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UhFXwfhx.eeGvX4e(rfq3aa8, view);
                }
            });
            rfq3aa8.zQo6G(new Function0() { // from class: com.paytm.android.pd.scanner.ui.ANa7XE
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.uGNMI(this.njNibPNp);
                }
            });
            mVyDwN(rfq3aa8, new Function0() { // from class: com.paytm.android.pd.scanner.ui.TPlO3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.o8XBpFs(this.njNibPNp);
                }
            });
            rfq3aa8.show(this.eszJ2B0a.getSupportFragmentManager(), "CopyTextDialog");
            return;
        }
        if (!(mY3jR instanceof a4.MY3jR.JmXmcSi)) {
            if (mY3jR instanceof a4.MY3jR.Jg4Z0Io9) {
                final Lc.RFQ3AA8 rfq3aa9 = new Lc.RFQ3AA8();
                rfq3aa9.mEx3H();
                rfq3aa9.oBgel(((a4.MY3jR.Jg4Z0Io9) mY3jR).eszJ2B0a());
                rfq3aa9.setCancelable(true);
                String string7 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.f4195ok);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                rfq3aa9.ncaY0ovd(string7, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.KpPYc30
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        UhFXwfhx.mnnFu(rfq3aa9, view);
                    }
                });
                rfq3aa9.zQo6G(new Function0() { // from class: com.paytm.android.pd.scanner.ui.FtRxP0tp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UhFXwfhx.mbqfW(this.njNibPNp);
                    }
                });
                mVyDwN(rfq3aa9, new Function0() { // from class: com.paytm.android.pd.scanner.ui.VaiTyLF
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UhFXwfhx.aJzbOa5L(this.njNibPNp);
                    }
                });
                rfq3aa9.show(this.eszJ2B0a.getSupportFragmentManager(), "errorDialog");
                return;
            }
            if (!(mY3jR instanceof a4.MY3jR.O5Z56VT6)) {
                if (!(mY3jR instanceof a4.MY3jR.Gyx10a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Intent intent2 = new Intent();
                a4.MY3jR.Gyx10a gyx10a2 = (a4.MY3jR.Gyx10a) mY3jR;
                intent2.putExtra(gyx10a2.eszJ2B0a(), gyx10a2.aXYSYCVY());
                this.eszJ2B0a.setResult(-1, intent2);
                cD2sVQK(this.eszJ2B0a);
                return;
            }
            final Lc.RFQ3AA8 rfq3aa10 = new Lc.RFQ3AA8();
            rfq3aa10.mEx3H();
            rfq3aa10.oBgel(((a4.MY3jR.O5Z56VT6) mY3jR).eszJ2B0a());
            rfq3aa10.setCancelable(true);
            String string8 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.f4195ok);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            rfq3aa10.ncaY0ovd(string8, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.ROakya
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UhFXwfhx.ygu2r(rfq3aa10, view);
                }
            });
            rfq3aa10.zQo6G(new Function0() { // from class: com.paytm.android.pd.scanner.ui.CPitRVD
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.mpAwBV(this.njNibPNp);
                }
            });
            mVyDwN(rfq3aa10, new Function0() { // from class: com.paytm.android.pd.scanner.ui.AjKBk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.ytuWpJ(this.njNibPNp);
                }
            });
            rfq3aa10.show(this.eszJ2B0a.getSupportFragmentManager(), "errorDialog");
            return;
        }
        a4.MY3jR.JmXmcSi jmXmcSi = (a4.MY3jR.JmXmcSi) mY3jR;
        String strAXYSYCVY = jmXmcSi.aXYSYCVY();
        String strELbhX59K = jmXmcSi.eLbhX59K();
        final Lc.RFQ3AA8 rfq3aa11 = new Lc.RFQ3AA8();
        rfq3aa11.kizXFy("");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strAXYSYCVY, strELbhX59K, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            String strSubstring = strAXYSYCVY.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            spannableStringBuilder2.append((CharSequence) strSubstring);
            spannableStringBuilder2.append((CharSequence) strELbhX59K);
            String strSubstring2 = strAXYSYCVY.substring(iIndexOf$default + strELbhX59K.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            spannableStringBuilder2.append((CharSequence) strSubstring2);
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) spannableStringBuilder2, strELbhX59K, 0, false, 6, (Object) null);
            spannableStringBuilder = spannableStringBuilder2;
            if (iIndexOf$default2 >= 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.aXYSYCVY(this.eszJ2B0a, p760z3.GU39Hcg.textPrimaryStrong, "")), iIndexOf$default2, strELbhX59K.length() + iIndexOf$default2, 18);
            }
        } else {
            spannableStringBuilder = spannableStringBuilder2;
            spannableStringBuilder.append((CharSequence) strAXYSYCVY);
        }
        rfq3aa11.oBgel(spannableStringBuilder);
        rfq3aa11.setCancelable(true);
        String string9 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.go_to);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        rfq3aa11.ncaY0ovd(string9, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.Q5YIo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.zqwV0(this.njNibPNp, mY3jR, rfq3aa11, view);
            }
        });
        String string10 = this.eszJ2B0a.getResources().getString(p760z3.VI3TfJlk.close);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        rfq3aa11.tGEOvI2(string10, new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.CuakH3s9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.ouycaSm(rfq3aa11, view);
            }
        });
        rfq3aa11.zQo6G(new Function0() { // from class: com.paytm.android.pd.scanner.ui.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.jcL6PiUV(this.njNibPNp);
            }
        });
        mVyDwN(rfq3aa11, new Function0() { // from class: com.paytm.android.pd.scanner.ui.D4KLUvX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.ahxwvx7(this.njNibPNp);
            }
        });
        rfq3aa11.show(this.eszJ2B0a.getSupportFragmentManager(), "OpenUrlDialog");
    }

    public final void hdY4U1I() {
        if (mVdmkF()) {
            q621agW(false);
        }
    }

    public final void hk3cm() {
        this.aXYSYCVY.iAc5tE.rJCQt16();
        View zoomCylinderOutsideDismissShield = this.aXYSYCVY.jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderOutsideDismissShield, "zoomCylinderOutsideDismissShield");
        zoomCylinderOutsideDismissShield.setVisibility(8);
        ScannerZoomCylinderDialView scannerZoomCylinderDialView = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNull(scannerZoomCylinderDialView);
        scannerZoomCylinderDialView.setVisibility(8);
        if (scannerZoomCylinderDialView.getWidth() > 0 && scannerZoomCylinderDialView.getHeight() > 0) {
            scannerZoomCylinderDialView.setPivotX(scannerZoomCylinderDialView.getWidth() / 2.0f);
            scannerZoomCylinderDialView.setPivotY(scannerZoomCylinderDialView.getHeight());
        }
        scannerZoomCylinderDialView.setScaleX(1.0f);
        scannerZoomCylinderDialView.setScaleY(1.0f);
        scannerZoomCylinderDialView.setTranslationX(0.0f);
        scannerZoomCylinderDialView.setTranslationY(0.0f);
        scannerZoomCylinderDialView.setAlpha(1.0f);
        FrameLayout frameLayout = this.aXYSYCVY.mmRtg;
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
        ovlLw();
    }

    public final void hob1ko() {
        final ScannerZoomCylinderDialView zoomCylinderDial = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        final FrameLayout zoomCircle = this.aXYSYCVY.mmRtg;
        Intrinsics.checkNotNullExpressionValue(zoomCircle, "zoomCircle");
        DisplayMetrics displayMetrics = zoomCylinderDial.getResources().getDisplayMetrics();
        hykDcAq();
        qTUhfZ();
        Pair pairIAHTCl = iAHTCl(RangesKt.coerceAtLeast(zoomCylinderDial.getWidth(), 1), RangesKt.coerceAtLeast(zoomCylinderDial.getHeight(), 1), displayMetrics.density);
        final float fFloatValue = ((Number) pairIAHTCl.component1()).floatValue();
        final float fFloatValue2 = ((Number) pairIAHTCl.component2()).floatValue();
        zoomCircle.setVisibility(0);
        zoomCircle.setAlpha(0.0f);
        zoomCylinderDial.setAlpha(1.0f);
        zoomCylinderDial.setScaleX(1.0f);
        zoomCylinderDial.setScaleY(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.CpUzy
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                UhFXwfhx.jZtQfzH(zoomCylinderDial, this, fFloatValue, fFloatValue2, zoomCircle, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new XR9Xco(zoomCylinderDial, zoomCircle));
        this.mK94T = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void hykDcAq() {
        Animator animator = this.mK94T;
        if (animator != null) {
            animator.cancel();
        }
        this.mK94T = null;
        this.aXYSYCVY.iAc5tE.rJCQt16();
        this.aXYSYCVY.iAc5tE.animate().cancel();
        this.aXYSYCVY.mmRtg.animate().cancel();
    }

    public final void i79wcYC() {
        ScannerZoomCylinderDialView zoomCylinderDial = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        if (zoomCylinderDial.getVisibility() == 0) {
            if (this.aXYSYCVY.iAc5tE.f4bPf()) {
                kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.eImdmIyv;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                this.eImdmIyv = null;
                return;
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ1 = this.eImdmIyv;
            if (iDClkQ1 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            Long lW3z30k = w3z30k();
            if (lW3z30k == null) {
                this.eImdmIyv = null;
            } else {
                this.eImdmIyv = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new O5Z56VT6(lW3z30k.longValue(), this, null), 3, null);
            }
        }
    }

    public final Pair iAHTCl(int i10, int i11, float f10) {
        float f11 = f10 * 42.0f;
        return TuplesKt.to(Float.valueOf(RangesKt.coerceAtMost(f11 / RangesKt.coerceAtLeast(i10, 1), 1.0f)), Float.valueOf(RangesKt.coerceAtMost(f11 / RangesKt.coerceAtLeast(i11, 1), 1.0f)));
    }

    public final void ioVdxLDA(Function0 function0) {
        final ScannerZoomCylinderDialView zoomCylinderDial = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        final FrameLayout zoomCircle = this.aXYSYCVY.mmRtg;
        Intrinsics.checkNotNullExpressionValue(zoomCircle, "zoomCircle");
        DisplayMetrics displayMetrics = zoomCylinderDial.getResources().getDisplayMetrics();
        hykDcAq();
        qTUhfZ();
        Pair pairIAHTCl = iAHTCl(RangesKt.coerceAtLeast(zoomCylinderDial.getWidth(), 1), RangesKt.coerceAtLeast(zoomCylinderDial.getHeight(), 1), displayMetrics.density);
        final float fFloatValue = ((Number) pairIAHTCl.component1()).floatValue();
        final float fFloatValue2 = ((Number) pairIAHTCl.component2()).floatValue();
        zoomCylinderDial.setScaleX(fFloatValue);
        zoomCylinderDial.setScaleY(fFloatValue2);
        zoomCylinderDial.setTranslationX(0.0f);
        zoomCylinderDial.setTranslationY(0.0f);
        zoomCylinderDial.setAlpha(0.0f);
        zoomCylinderDial.setVisibility(0);
        zoomCircle.setVisibility(0);
        zoomCircle.setAlpha(1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.paytm.android.pd.scanner.ui.GJpNs6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                UhFXwfhx.d1Kf5(zoomCylinderDial, this, fFloatValue, fFloatValue2, zoomCircle, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new H8UuVVi(zoomCylinderDial, zoomCircle, function0));
        this.mK94T = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void iqeJCB(float f10) {
        String strSgsBv = sgsBv(p5ixf7A(f10));
        this.aXYSYCVY.gWHlGdCk.setContentDescription(strSgsBv + ", " + this.eszJ2B0a.getString(p760z3.VI3TfJlk.pd_sp_zoom_label));
        this.aXYSYCVY.iAc5tE.setContentDescription(this.eszJ2B0a.getString(p760z3.VI3TfJlk.pd_a11y_zoom_dial) + ", " + strSgsBv);
    }

    public final void iu8f9oI(View view) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m429constructorimpl(Boolean.valueOf(p555s5.MY3jR.eszJ2B0a.eszJ2B0a(view, p555s5.AAnYcst.IMPACT_MEDIUM)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void j7Fl83(boolean z10) {
        this.aXYSYCVY.vzUOf.setVisibility(z10 ? 8 : 0);
        this.aXYSYCVY.vzUOf.setClickable(!z10);
    }

    public final void jbLylZb7(final boolean z10) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.eImdmIyv;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        hykDcAq();
        View zoomCylinderOutsideDismissShield = this.aXYSYCVY.jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderOutsideDismissShield, "zoomCylinderOutsideDismissShield");
        zoomCylinderOutsideDismissShield.setVisibility(0);
        this.aXYSYCVY.mmRtg.setVisibility(0);
        this.aXYSYCVY.mmRtg.setAlpha(1.0f);
        ovlLw();
        this.aXYSYCVY.iAc5tE.post(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.B7egvu
            @Override // java.lang.Runnable
            public final void run() {
                UhFXwfhx.hvhb3(this.njNibPNp, z10);
            }
        });
    }

    public final void jeZdGEk(int i10) {
        bJqVw(this, this.aXYSYCVY.vskcqLTQ.getLottieView(), com.paytm.android.pd.scanner.ui.SFMiYa.AAnYcst.PRE_SCATTER, null, Integer.valueOf(i10), false, new Function0() { // from class: com.paytm.android.pd.scanner.ui.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.bx8pGa(this.njNibPNp);
            }
        }, null, null, p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, null);
    }

    public final ScannerSFVM kHUok5hr() {
        return (ScannerSFVM) this.sgXstV.getValue();
    }

    public final void ksKCnVS() {
        Object objM429constructorimpl;
        FrameLayout frameLayout;
        try {
            Result.Companion companion = Result.INSTANCE;
            FrameLayout scannerSFFragContainer = this.aXYSYCVY.jac3rpKK;
            Intrinsics.checkNotNullExpressionValue(scannerSFFragContainer, "scannerSFFragContainer");
            scannerSFFragContainer.setVisibility(0);
            net.one97.storefront.modal.sfcommon.View viewAXYSYCVY = this.ivfTYNl.aXYSYCVY();
            Objects.toString(viewAXYSYCVY);
            Y3.MY3jR mY3jRIvfTYNl = W3.NUIvmoc.ivfTYNl(viewAXYSYCVY);
            if (mY3jRIvfTYNl != null) {
                mY3jRIvfTYNl.aXYSYCVY();
            }
            if (mY3jRIvfTYNl == null || !mY3jRIvfTYNl.aXYSYCVY()) {
                frameLayout = this.aXYSYCVY.jac3rpKK;
                frameLayout.setMinimumHeight(0);
                frameLayout.setVisibility(8);
            } else {
                if (!this.aNB31q) {
                    this.aNB31q = true;
                    zY0gbzI().eeGvX4e(mY3jRIvfTYNl.eszJ2B0a());
                }
                frameLayout = this.aXYSYCVY.jac3rpKK;
                frameLayout.setMinimumHeight(ViewUtils.convertDpToPixel(64.0f, this.eszJ2B0a));
                frameLayout.setVisibility(0);
            }
            objM429constructorimpl = Result.m429constructorimpl(frameLayout);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    public final void l7N8t(float f10) {
        if (mVdmkF() || this.aXYSYCVY.iAc5tE.f4bPf()) {
            return;
        }
        float fVBYu1 = vBYu1(RangesKt.coerceAtLeast(fxjjp3L().eszJ2B0a(f10), 1.0f));
        if (fVBYu1 == this.nyeBEo) {
            return;
        }
        if (smw6jwGK() && fVBYu1 > 1.051f) {
            this.fk0tr = true;
            if (!this.z3luKc) {
                this.z3luKc = true;
                zY0gbzI().j7Fl83();
            }
        }
        neHFWC(fVBYu1);
        this.aXYSYCVY.iAc5tE.gbFHS2(fVBYu1);
    }

    public final void lOS5q(com.paytm.utility.permission.Bv3FS bv3FS, boolean z10) {
        com.paytm.utility.permission.VVpVRy.rjljd6i(this.eszJ2B0a, new String[]{"android.permission.CAMERA"}, com.paytm.utility.permission.VVpVRy.MY3jR.CAMERA, "PAYTM_DISCOVERY", "Scanner", "Scanner", new Gyx10a(z10, bv3FS));
    }

    public final void lRish(final a4.MY3jR.W7Cnq5 w7Cnq5, Point[] pointArr) {
        com.paytm.android.pd.scanner.usecase.Gyx10a gyx10a = w7Cnq5.uYRSwDm() ? com.paytm.android.pd.scanner.usecase.Gyx10a.PaytmQr : com.paytm.android.pd.scanner.usecase.Gyx10a.ThirdPartyQr;
        jeZdGEk(w7Cnq5.oZ7qYn());
        this.aXYSYCVY.fdmP9GD.removeAllViews();
        if (w7Cnq5.ivfTYNl()) {
            QRBoundaryImageView qRBoundaryImageView = new QRBoundaryImageView(this.eszJ2B0a, null, 0, w7Cnq5.zPJpxWz(), 6, null);
            qRBoundaryImageView.setPointsWithSmoothAnimation(pointArr, w7Cnq5.q1ORKN(), w7Cnq5.aXYSYCVY(), new Function0() { // from class: com.paytm.android.pd.scanner.ui.EfnyevO
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.vtWRdB6(this.njNibPNp, w7Cnq5);
                }
            });
            FrameLayout frameLayout = this.aXYSYCVY.fdmP9GD;
            frameLayout.addView(qRBoundaryImageView);
            frameLayout.setVisibility(0);
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NORMAL, gyx10a);
            return;
        }
        if (w7Cnq5.qLLw0g()) {
            final QRBoundaryImageView qRBoundaryImageView2 = new QRBoundaryImageView(this.eszJ2B0a, null, 0, w7Cnq5.zPJpxWz(), 6, null);
            qRBoundaryImageView2.setPointsWithSmoothAnimation(pointArr, w7Cnq5.q1ORKN(), w7Cnq5.aXYSYCVY(), new Function0() { // from class: com.paytm.android.pd.scanner.ui.FOuNY
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.rOicYIrx(this.njNibPNp, qRBoundaryImageView2, w7Cnq5);
                }
            });
            FrameLayout frameLayout2 = this.aXYSYCVY.fdmP9GD;
            frameLayout2.addView(qRBoundaryImageView2);
            frameLayout2.setVisibility(0);
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NORMAL, gyx10a);
            return;
        }
        zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
        this.aXYSYCVY.fdmP9GD.setVisibility(8);
        this.f4bPf.rtsRj(this.aXYSYCVY.vskcqLTQ.getLottieView(), this.d3penA);
        this.aXYSYCVY.i2VlO.setVisibility(8);
        j7Fl83(true);
        this.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
    }

    public final void leZeY(float f10) {
        float fVBYu1 = vBYu1(f10);
        neHFWC(fVBYu1);
        lyNDS(fVBYu1);
    }

    public final void lfkSI() {
        Object objM429constructorimpl;
        Unit unit;
        this.aXYSYCVY.tsE7SX.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.I1KGSb0S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.nuVNgEgU(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.aunfN.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.CWlPQz9u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.xh7Miikf(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.gWHlGdCk.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.BgOcqi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.jG8vLKI(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.jjhZYMmG.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.FsJiNjAN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.yFlnvGrD(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.egwiL.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.Kuh1mAB7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.roOlr(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.c7YX1WU9.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.ECK8f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.e6rmnLZn(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.kEFka3.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.ZTkvew3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.nMgzJAb(this.njNibPNp, view);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            by9d0b1.AAnYcst aAnYcst = this.uYRSwDm;
            if (aAnYcst != null) {
                aAnYcst.zDWsfFRp();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        try {
            this.uYRSwDm = this.eszJ2B0a.getActivityResultRegistry().uTIfLNK0("SCANNER_GALLERY_IMAGE", new GU39Hcg(), new by9d0b1.MY3jR() { // from class: com.paytm.android.pd.scanner.ui.ZQB7k
                @Override // by9d0b1.MY3jR
                public final void eszJ2B0a(Object obj) {
                    UhFXwfhx.wbdsoq(this.eszJ2B0a, (Uri) obj);
                }
            });
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        LinearLayout galleryButton = this.aXYSYCVY.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(galleryButton, "galleryButton");
        fRUMnd(galleryButton, true);
        LinearLayout ctaUploadFromGallery = this.aXYSYCVY.dNE3s;
        Intrinsics.checkNotNullExpressionValue(ctaUploadFromGallery, "ctaUploadFromGallery");
        fRUMnd(ctaUploadFromGallery, false);
        this.aXYSYCVY.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.AL02fFI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.rjEcYLh(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.gzG2nSGx.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.VX4rr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.pOWyalWZ(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.UjGBKKw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.cSLNcU(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.qLTwSRg.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.QChIE25g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.hLnhOuCL(this.njNibPNp, view);
            }
        });
        this.aXYSYCVY.lw3QOa.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.pd.scanner.ui.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UhFXwfhx.kD6QDVn(this.njNibPNp, view);
            }
        });
        this.mTWLV = new GestureDetector(this.eszJ2B0a, new p038b4.MY3jR(new b4.MY3jR.AAnYcst() { // from class: com.paytm.android.pd.scanner.ui.O0DWnU
            @Override // b4.MY3jR.AAnYcst
            public final void eszJ2B0a(b4.MY3jR.RFQ3AA8 rfq3aa8) {
                UhFXwfhx.m9CVKvQy(this.eszJ2B0a, rfq3aa8);
            }
        }));
        pCNha();
        ksKCnVS();
        this.aXYSYCVY.getRoot().setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.scanner.ui.YcaGN
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return UhFXwfhx.sjlceay(this.njNibPNp, view, motionEvent);
            }
        });
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new Lx1jI(null), 3, null);
    }

    public final void lyNDS(float f10) {
        this.zDWsfFRp.sTQ00MK(RangesKt.coerceIn(fxjjp3L().eLbhX59K(f10), 1.0f, RangesKt.coerceAtLeast(ueK9oLv(), 1.0f)));
    }

    public final LottieAnimationView mO2eijT() {
        LottieAnimationView fullScreenBurstLottieView = this.aXYSYCVY.ca3iT;
        Intrinsics.checkNotNullExpressionValue(fullScreenBurstLottieView, "fullScreenBurstLottieView");
        fullScreenBurstLottieView.setScaleType(ImageView.ScaleType.FIT_XY);
        return fullScreenBurstLottieView;
    }

    public final boolean mVdmkF() {
        View zoomCylinderOutsideDismissShield = this.aXYSYCVY.jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderOutsideDismissShield, "zoomCylinderOutsideDismissShield");
        if (zoomCylinderOutsideDismissShield.getVisibility() == 0) {
            return true;
        }
        ScannerZoomCylinderDialView zoomCylinderDial = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        return zoomCylinderDial.getVisibility() == 0;
    }

    public final void mVyDwN(androidx.fragment.app.VVpVRy vVpVRy, Function0 function0) {
        String string = vVpVRy.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            vVpVRy.getLifecycle().eszJ2B0a(new SFMiYa(string, function0, vVpVRy));
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final boolean mam7B() {
        return this.nyeBEo <= 1.05f;
    }

    public final void mdZSo(String str) {
        try {
            Object systemService = this.eszJ2B0a.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Copied Text", str));
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public final float n40GqHTQ(float f10, float f11) {
        return RangesKt.coerceIn((f10 - f11) / RangesKt.coerceAtLeast(1.0f - f11, 1.0E-4f), 0.0f, 1.0f);
    }

    public final boolean nDrscDv() {
        return ypmo8tp.AAnYcst.eTQUrp(this.eszJ2B0a, "android.permission.CAMERA");
    }

    public final void neHFWC(float f10) {
        this.nyeBEo = f10;
        iqeJCB(f10);
        ovlLw();
    }

    @Override // Am.RFQ3AA8
    public kotlinx.coroutines.flow.AliKj1I osx7Pl0E() {
        return this.ydGaB1bU;
    }

    public final void ovlLw() {
        TextView textView = this.aXYSYCVY.xDFeab8G;
        float f10 = this.nyeBEo;
        String string = this.eszJ2B0a.getString(p760z3.VI3TfJlk.pd_sp_zoom_ratio_new, p5ixf7A(f10));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(StringsKt.replace$default(string, 'X', 'x', false, 4, (Object) null));
        textView.setTextSize(0, this.eszJ2B0a.getResources().getDimension(z4RQA(f10) ? p760z3.JQAVH.pd_scanner_zoom_chip_ratio_text_whole : p760z3.JQAVH.pd_scanner_zoom_chip_ratio_text_fractional));
        Intrinsics.checkNotNull(textView);
        FrameLayout zoomCircle = this.aXYSYCVY.mmRtg;
        Intrinsics.checkNotNullExpressionValue(zoomCircle, "zoomCircle");
        textView.setVisibility(zoomCircle.getVisibility() == 0 ? 0 : 8);
    }

    public final String p5ixf7A(float f10) {
        if (z4RQA(f10)) {
            return String.valueOf((int) Math.rint(f10));
        }
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void p9kPGd() {
        q621agW(false);
        vZVj6pRS();
    }

    public final void pCNha() {
        FragmentManager supportFragmentManager = this.eszJ2B0a.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = supportFragmentManager.rtsRj();
        uvR31TdRtsRj.n84TFkA9(this.aXYSYCVY.jac3rpKK.getId(), W3.VI3TfJlk.INSTANCE.eszJ2B0a(), "PDScannerSFFrag");
        uvR31TdRtsRj.qLLw0g();
    }

    public final String pRC4y() {
        boolean z10 = this.gA0EO;
        if (z10 && this.fk0tr) {
            return "zoom_slider and pinch_zoom";
        }
        if (z10) {
            return "zoom_slider";
        }
        if (this.fk0tr) {
            return "pinch_zoom";
        }
        return null;
    }

    public final void pVONR3() {
        if (rJf1uA1G()) {
            x2wCHV(new Function1() { // from class: com.paytm.android.pd.scanner.ui.AfGFIA
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UhFXwfhx.quq9gmL(this.njNibPNp, (com.paytm.utility.permission.Bv3FS) obj);
                }
            });
        } else {
            i8UtiT(this, bbHLTg0().rjljd6i(), false, 2, null);
        }
    }

    public final com.paytm.android.pd.scanner.ui.Jg4Z0Io9 pYrsb() {
        return (com.paytm.android.pd.scanner.ui.Jg4Z0Io9) this.rtsRj.getValue();
    }

    public final void q621agW(boolean z10) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.eImdmIyv;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        View zoomCylinderOutsideDismissShield = this.aXYSYCVY.jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderOutsideDismissShield, "zoomCylinderOutsideDismissShield");
        zoomCylinderOutsideDismissShield.setVisibility(8);
        boolean z11 = this.aXYSYCVY.iAc5tE.getVisibility() == 0 && this.aXYSYCVY.iAc5tE.getWidth() > 0 && this.aXYSYCVY.iAc5tE.getHeight() > 0;
        hykDcAq();
        if (!z10) {
            hk3cm();
            return;
        }
        if (!z11 || this.aXYSYCVY.iAc5tE.getVisibility() != 0 || this.aXYSYCVY.iAc5tE.getWidth() <= 0 || this.aXYSYCVY.iAc5tE.getHeight() <= 0) {
            hk3cm();
        } else {
            this.aXYSYCVY.iAc5tE.post(new Runnable() { // from class: com.paytm.android.pd.scanner.ui.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    UhFXwfhx.wsnPLH(this.njNibPNp);
                }
            });
        }
    }

    public final void qIyFhFZs(Am.MY3jR mY3jR) {
        Objects.toString(mY3jR);
        aVvcBYIN();
        ScannerVM.jcL6PiUV(zY0gbzI(), mY3jR, true, false, 1.0f, null, 16, null);
    }

    public final void qTUhfZ() {
        ScannerZoomCylinderDialView scannerZoomCylinderDialView = this.aXYSYCVY.iAc5tE;
        if (scannerZoomCylinderDialView.getWidth() <= 0 || scannerZoomCylinderDialView.getHeight() <= 0) {
            return;
        }
        scannerZoomCylinderDialView.setPivotX(scannerZoomCylinderDialView.getWidth() / 2.0f);
        scannerZoomCylinderDialView.setPivotY(scannerZoomCylinderDialView.getHeight());
    }

    public final void rFPiQv6() {
        FrameLayout frameLayout = this.aXYSYCVY.jac3rpKK;
        frameLayout.setMinimumHeight(0);
        frameLayout.setVisibility(8);
    }

    public final boolean rJf1uA1G() {
        return ((Boolean) this.jAM6dcNA.getValue()).booleanValue();
    }

    @Override // Am.RFQ3AA8
    public void rjljd6i(Am.MY3jR barcode) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        barcode.ivfTYNl();
        Am.W7Cnq5 w7Cnq5ZDWsfFRp = barcode.zDWsfFRp();
        barcode.aXYSYCVY();
        barcode.toString();
        Objects.toString(w7Cnq5ZDWsfFRp);
        aVvcBYIN();
        zY0gbzI().zqwV0(barcode, false, barcode.ivfTYNl(), this.nyeBEo, pRC4y());
    }

    public final String sgsBv(String str) {
        String string = this.eszJ2B0a.getString(p760z3.VI3TfJlk.pd_sp_zoom_ratio_new, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.replace$default(string, 'X', 'x', false, 4, (Object) null) + " " + this.eszJ2B0a.getString(p760z3.VI3TfJlk.pd_sp_zoom_label);
    }

    public final void sisiEl() {
        this.dUI84.osx7Pl0E(this.eszJ2B0a, zY0gbzI().rjEcYLh());
    }

    public final boolean smw6jwGK() {
        return this.dUI84.rrOpSI("chat_scan_ptz", true);
    }

    public final ItX6BnZf t6NhO2() {
        return (ItX6BnZf) this.oyaOvpOs.getValue();
    }

    public final void tF6en9aP() {
        boolean z10 = bbHLTg0().aXYSYCVY() == com.paytm.android.pd.scanner.usecase.XbU7b.OPEN_SETTINGS;
        this.aXYSYCVY.pz7TsV.setText(z10 ? p760z3.VI3TfJlk.pd_sp_open_camera_settings_cta : p760z3.VI3TfJlk.pd_sp_allow_camera_permission_cta);
        this.aXYSYCVY.pz7TsV.setContentDescription(this.eszJ2B0a.getString(z10 ? p760z3.VI3TfJlk.pd_a11y_open_camera_settings : p760z3.VI3TfJlk.pd_a11y_allow_camera_access));
    }

    public final void tLvuDX9() {
        eS7gMnr();
        this.aXYSYCVY.iAc5tE.setDialListener(new XbU7b());
    }

    public final void tsmgBj0M(boolean z10) {
        this.aXYSYCVY.qLTwSRg.setImageResource(z10 ? p760z3.Lx1jI.ic_pd_scanner_sound_off : p760z3.Lx1jI.ic_pd_scanner_sound_on);
        this.aXYSYCVY.qLTwSRg.setContentDescription(this.eszJ2B0a.getString(z10 ? p760z3.VI3TfJlk.pd_a11y_unmute_burst_sound : p760z3.VI3TfJlk.pd_a11y_mute_burst_sound));
    }

    public final void uahdTd(final Function0 function0) {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            by9d0b1.AAnYcst aAnYcst = this.yxejkub;
            if (aAnYcst != null) {
                aAnYcst.zDWsfFRp();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        O3.RFQ3AA8 rfq3aa8 = this.dUI84;
        AppCompatActivity appCompatActivity = this.eszJ2B0a;
        by9d0b1.AAnYcst aAnYcstUTIfLNK0 = appCompatActivity.getActivityResultRegistry().uTIfLNK0("SCANNER_EAS_LOGIN", new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: com.paytm.android.pd.scanner.ui.PI2oT3rO
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                UhFXwfhx.mHsPVeZ1(function0, (ActivityResult) obj);
            }
        });
        this.yxejkub = aAnYcstUTIfLNK0;
        Unit unit2 = Unit.INSTANCE;
        rfq3aa8.egsKh(appCompatActivity, aAnYcstUTIfLNK0);
    }

    public final float ueK9oLv() {
        Float f10 = this.eTQUrp;
        return RangesKt.coerceAtMost(f10 != null ? f10.floatValue() : dPwO8aR(), dPwO8aR());
    }

    public final float um2Aw(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public final float vBYu1(float f10) {
        return RangesKt.coerceIn(f10, 1.0f, fxjjp3L().aXYSYCVY(RangesKt.coerceAtLeast(ueK9oLv(), 1.0f)));
    }

    public final void vOPeUOp(String str) {
        zY0gbzI().ywA25jds(str);
        this.dUI84.hOK23P5("Search");
        if (zY0gbzI().kwniG()) {
            ziEMq();
        } else {
            uahdTd(new Function0() { // from class: com.paytm.android.pd.scanner.ui.DrXCNOo9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UhFXwfhx.jHZuq(this.njNibPNp);
                }
            });
        }
    }

    public final void vX83xAS8(final a4.MY3jR.W7Cnq5 w7Cnq5) {
        bJqVw(this, mO2eijT(), com.paytm.android.pd.scanner.ui.SFMiYa.AAnYcst.SCATTER_BURST, Integer.valueOf(w7Cnq5.uTIfLNK0()), null, w7Cnq5.eLbhX59K(), new Function0() { // from class: com.paytm.android.pd.scanner.ui.F2eIDhA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.dalcauvV(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.pd.scanner.ui.CadWAic
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.jU0WYe(this.njNibPNp, w7Cnq5);
            }
        }, new Function0() { // from class: com.paytm.android.pd.scanner.ui.MkXy0K3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.eexffCIX(this.njNibPNp);
            }
        }, 8, null);
    }

    public final void vY04b(W3.MY3jR mY3jR, boolean z10) {
        tF6en9aP();
        if (mY3jR.aXYSYCVY()) {
            zY0gbzI().xtQACAHT(z10);
        }
        com.paytm.android.pd.scanner.usecase.N1vNRFSd n1vNRFSdEszJ2B0a = mY3jR.eszJ2B0a();
        if (n1vNRFSdEszJ2B0a != null) {
            zY0gbzI().mtvoSHYx(n1vNRFSdEszJ2B0a);
        }
        com.paytm.android.pd.scanner.usecase.XbU7b xbU7bELbhX59K = mY3jR.eLbhX59K();
        if (xbU7bELbhX59K != null) {
            zY0gbzI().ygu2r(xbU7bELbhX59K);
        }
    }

    public final void vZ7b2(View view, long j10) {
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(j10).setListener(null);
    }

    public final void vZVj6pRS() {
        this.aXYSYCVY.iAc5tE.rJCQt16();
        leZeY(1.0f);
        this.aXYSYCVY.iAc5tE.gbFHS2(1.0f);
        this.gA0EO = false;
        this.fk0tr = false;
        this.z3luKc = false;
    }

    public final void vvJ24K() {
        zY0gbzI().aJzbOa5L(bbHLTg0().aXYSYCVY());
        if (bbHLTg0().aXYSYCVY() == com.paytm.android.pd.scanner.usecase.XbU7b.OPEN_SETTINGS) {
            ahGz5t();
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new VI3TfJlk(null), 3, null);
        }
    }

    public final Long w3z30k() {
        int iGA0EO = this.dUI84.gA0EO("chat_scan_zm_t", 5);
        if (iGA0EO == -1) {
            return null;
        }
        return Long.valueOf(((long) RangesKt.coerceIn(iGA0EO, 1, 120)) * 1000);
    }

    public final void x2wCHV(Function1 function1) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new NUIvmoc(function1, null), 3, null);
    }

    public final void xAtQNfA() {
        W3.AAnYcst aAnYcstBbHLTg0 = bbHLTg0();
        LinearLayout layoutPermission = this.aXYSYCVY.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
        aAnYcstBbHLTg0.zPJpxWz(!(layoutPermission.getVisibility() == 0));
        tF6en9aP();
        this.aXYSYCVY.getRoot().setBackgroundColor(p497q7.SFMiYa.QR_KEY_BLACK);
        this.f4bPf.rtsRj(this.aXYSYCVY.vskcqLTQ.getLottieView(), this.d3penA);
        CameraCutoutLayoutV2 cameraCutout = this.aXYSYCVY.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(cameraCutout, "cameraCutout");
        cameraCutout.setVisibility(8);
        LinearLayout layoutPermission2 = this.aXYSYCVY.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(layoutPermission2, "layoutPermission");
        layoutPermission2.setVisibility(0);
        yRR2N(false);
        ScannerZoomCylinderDialView zoomCylinderDial = this.aXYSYCVY.iAc5tE;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderDial, "zoomCylinderDial");
        zoomCylinderDial.setVisibility(8);
        View zoomCylinderOutsideDismissShield = this.aXYSYCVY.jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(zoomCylinderOutsideDismissShield, "zoomCylinderOutsideDismissShield");
        zoomCylinderOutsideDismissShield.setVisibility(8);
        FrameLayout scannerSFFragContainer = this.aXYSYCVY.jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(scannerSFFragContainer, "scannerSFFragContainer");
        com.paytm.android.pd.tomobile.W7Cnq5.rjljd6i(scannerSFFragContainer);
        pVONR3();
    }

    public final void xaBTL6e(final a4.MY3jR.W7Cnq5 w7Cnq5) {
        com.paytm.android.pd.scanner.usecase.Gyx10a gyx10a = w7Cnq5.uYRSwDm() ? com.paytm.android.pd.scanner.usecase.Gyx10a.PaytmQr : com.paytm.android.pd.scanner.usecase.Gyx10a.ThirdPartyQr;
        if (!w7Cnq5.rjljd6i()) {
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
            this.aXYSYCVY.i2VlO.setVisibility(8);
            j7Fl83(true);
            this.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
            return;
        }
        jeZdGEk(w7Cnq5.oZ7qYn());
        if (w7Cnq5.ivfTYNl()) {
            vX83xAS8(w7Cnq5);
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.FALLBACK, gyx10a);
            return;
        }
        if (!w7Cnq5.qLLw0g()) {
            zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.NO_ANIMATION, gyx10a);
            this.zDWsfFRp.c7YX1WU9(w7Cnq5.dUI84(), "FRAGMENT");
            this.aXYSYCVY.fdmP9GD.setVisibility(8);
            this.f4bPf.rtsRj(this.aXYSYCVY.vskcqLTQ.getLottieView(), this.d3penA);
            this.aXYSYCVY.i2VlO.setVisibility(8);
            j7Fl83(true);
            return;
        }
        this.aXYSYCVY.fdmP9GD.removeAllViews();
        final QRBoundaryImageView qRBoundaryImageView = new QRBoundaryImageView(this.eszJ2B0a, null, 0, w7Cnq5.zPJpxWz(), 6, null);
        qRBoundaryImageView.setVisibility(0);
        qRBoundaryImageView.setQrAtCenterInstantly(new Function0() { // from class: com.paytm.android.pd.scanner.ui.IGmZk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UhFXwfhx.lAA5v0F(qRBoundaryImageView, this, w7Cnq5);
            }
        });
        FrameLayout frameLayout = this.aXYSYCVY.fdmP9GD;
        frameLayout.addView(qRBoundaryImageView, frameLayout.getLayoutParams());
        frameLayout.setVisibility(0);
        zY0gbzI().mbqfW(com.paytm.android.pd.scanner.usecase.VI3TfJlk.FALLBACK, gyx10a);
    }

    public final void xtQACAHT(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        if (motionEvent == null || (gestureDetector = this.mTWLV) == null) {
            return;
        }
        gestureDetector.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    public final void yRR2N(boolean z10) {
        int i10;
        LinearLayout qrButton = this.aXYSYCVY.aunfN;
        Intrinsics.checkNotNullExpressionValue(qrButton, "qrButton");
        qrButton.setVisibility(z10 ? 0 : 8);
        LinearLayout zoomButton = this.aXYSYCVY.gWHlGdCk;
        Intrinsics.checkNotNullExpressionValue(zoomButton, "zoomButton");
        zoomButton.setVisibility(z10 ? 0 : 8);
        LinearLayout galleryButton = this.aXYSYCVY.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(galleryButton, "galleryButton");
        galleryButton.setVisibility(z10 ? 0 : 8);
        LinearLayout torchButton = this.aXYSYCVY.tsE7SX;
        Intrinsics.checkNotNullExpressionValue(torchButton, "torchButton");
        torchButton.setVisibility(z10 ? 0 : 8);
        if (!z10) {
            ImageView flashTorch = this.aXYSYCVY.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(flashTorch, "flashTorch");
            flashTorch.setVisibility(8);
            return;
        }
        com.paytm.android.pd.databinding.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        ImageView imageView = rfq3aa8.zigsCJW;
        if (this.ceTXybVl) {
            LinearLayout layoutPermission = rfq3aa8.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
            i10 = layoutPermission.getVisibility() == 0 ? 8 : 0;
        }
        imageView.setVisibility(i10);
    }

    public final void ywA25jds() {
        this.aXYSYCVY.getRoot().setBackground(null);
        CameraCutoutLayoutV2 cameraCutout = this.aXYSYCVY.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(cameraCutout, "cameraCutout");
        cameraCutout.setVisibility(0);
        if (this.rJCQt16) {
            csdTuPIG();
        }
        LinearLayout layoutPermission = this.aXYSYCVY.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(layoutPermission, "layoutPermission");
        layoutPermission.setVisibility(8);
        yRR2N(true);
        ksKCnVS();
        ewis9();
        this.aXYSYCVY.c7YX1WU9.setVisibility(0);
    }

    public final boolean z4RQA(float f10) {
        return Math.abs(f10 - ((float) Math.rint((double) f10))) < 0.05f;
    }

    @Override // Am.RFQ3AA8
    public void zDWsfFRp() {
        this.rJCQt16 = true;
        if (p497q7.VX4rr.aXYSYCVY(this.eszJ2B0a)) {
            ywA25jds();
        } else {
            xAtQNfA();
        }
        this.zDWsfFRp.tsmgBj0M(smw6jwGK());
        if (smw6jwGK()) {
            this.zDWsfFRp.oXeC8(f65E22u(), dPwO8aR());
        }
        ewis9();
    }

    public final ScannerVM zY0gbzI() {
        return (ScannerVM) this.myMyVU.getValue();
    }

    public final void ziEMq() {
        this.dUI84.osx7Pl0E(this.eszJ2B0a, zY0gbzI().pOWyalWZ());
    }

    public final View znIff() {
        return this.d3penA;
    }

    @Override // Am.RFQ3AA8
    public void ivfTYNl() {
    }

    @Override // Am.RFQ3AA8
    public void oZ7qYn() {
    }
}
