package net.one97.paytm.vipcashback.helper;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.FtRxP0tp;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.view.CustomScratchableRelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class EY5bX {
    public final FragmentActivity aXYSYCVY;
    public View dUI84;
    public final p411nc.LNd998w eLbhX59K;
    public final ViewGroup eszJ2B0a;
    public p411nc.Jg4Z0Io9 ivfTYNl;
    public int mTWLV;
    public final String oZ7qYn;
    public ArrayList osx7Pl0E;
    public float q1ORKN;
    public int qLLw0g;
    public int rjljd6i;
    public float uTIfLNK0;
    public androidx.lifecycle.AfGFIA uYRSwDm;
    public ArrayList yxejkub;
    public ScratchCardViewModel zDWsfFRp;
    public String zPJpxWz;
    public static final MY3jR rJCQt16 = new MY3jR(null);
    public static final int jAM6dcNA = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<Bitmap> $cards;
        final /* synthetic */ long $delay;
        Object L$0;
        int label;
        final /* synthetic */ EY5bX this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ArrayList<Bitmap> arrayList, EY5bX eY5bX, long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$cards = arrayList;
            this.this$0 = eY5bX;
            this.$delay = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$cards, this.this$0, this.$delay, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ViewGroup viewGroupMK94T;
            LottieAnimationView lottieAnimationView;
            EY5bX eY5bX;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$cards.isEmpty() && (viewGroupMK94T = this.this$0.mK94T()) != null && (lottieAnimationView = (LottieAnimationView) viewGroupMK94T.findViewById(Mp.W7Cnq5.loadScratchConfetii)) != null) {
                    EY5bX eY5bX2 = this.this$0;
                    ArrayList<Bitmap> arrayList = this.$cards;
                    long j10 = this.$delay;
                    eY5bX2.bsO5Vo(lottieAnimationView, arrayList);
                    this.L$0 = eY5bX2;
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eY5bX = eY5bX2;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eY5bX = (EY5bX) this.L$0;
            ResultKt.throwOnFailure(obj);
            eY5bX.rrOpSI();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ View aXYSYCVY;

        public LNd998w(View view) {
            this.aXYSYCVY = view;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            AppCompatImageView appCompatImageView;
            View view = this.aXYSYCVY;
            if (view != null && (appCompatImageView = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.scratch_image)) != null) {
                Intrinsics.checkNotNull(bitmap);
                appCompatImageView.setImageBitmap(bitmap);
            }
            androidx.lifecycle.AfGFIA afGFIA = EY5bX.this.uYRSwDm;
            EY5bX.this.mTWLV++;
            afGFIA.postValue(Integer.valueOf(EY5bX.this.mTWLV));
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            androidx.lifecycle.AfGFIA afGFIA = EY5bX.this.uYRSwDm;
            EY5bX.this.mTWLV++;
            afGFIA.postValue(Integer.valueOf(EY5bX.this.mTWLV));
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
    public static final class N1vNRFSd implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ ArrayList vo5p9AUA;

        public N1vNRFSd(ArrayList arrayList) {
            this.vo5p9AUA = arrayList;
        }

        public static final void aXYSYCVY(EY5bX eY5bX, N1vNRFSd n1vNRFSd) {
            ViewTreeObserver viewTreeObserver;
            ViewGroup viewGroupMK94T = eY5bX.mK94T();
            if (viewGroupMK94T == null || (viewTreeObserver = viewGroupMK94T.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
                return;
            }
            eY5bX.mK94T().getViewTreeObserver().removeOnGlobalLayoutListener(n1vNRFSd);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            ViewGroup viewGroup = (ViewGroup) EY5bX.this.mK94T().findViewWithTag(EY5bX.this.zPJpxWz);
            if (viewGroup == null) {
                final EY5bX eY5bX = EY5bX.this;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.helper.Qq2TyU2J
                    @Override // java.lang.Runnable
                    public final void run() {
                        EY5bX.N1vNRFSd.aXYSYCVY(eY5bX, this);
                    }
                }, SprintConfig.DEFAULT_CACHE_TIMEOUT);
                return;
            }
            EY5bX eY5bX2 = EY5bX.this;
            ArrayList arrayList = this.vo5p9AUA;
            ViewGroup viewGroupMK94T = eY5bX2.mK94T();
            if (viewGroupMK94T != null && (viewTreeObserver = viewGroupMK94T.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                eY5bX2.mK94T().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            Objects.toString(viewGroup.getTag());
            eY5bX2.m7KrVcu(arrayList, viewGroup);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Animator.AnimatorListener {
        public final /* synthetic */ LottieAnimationView aXYSYCVY;

        public RFQ3AA8(LottieAnimationView lottieAnimationView) {
            this.aXYSYCVY = lottieAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            com.airbnb.lottie.AXWzg4r.q1ORKN(EY5bX.this.eImdmIyv().getApplicationContext());
            this.aXYSYCVY.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<ScratchCardData> $it;
        int label;
        final /* synthetic */ EY5bX this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Integer $cardCount;
            final /* synthetic */ FrameLayout $emptyCardContainer;
            final /* synthetic */ ArrayList<ScratchCardData> $it;
            final /* synthetic */ ArrayList<Bitmap> $list;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ EY5bX this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ArrayList<ScratchCardData> arrayList, Integer num, EY5bX eY5bX, FrameLayout frameLayout, ArrayList<Bitmap> arrayList2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$it = arrayList;
                this.$cardCount = num;
                this.this$0 = eY5bX;
                this.$emptyCardContainer = frameLayout;
                this.$list = arrayList2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$it, this.$cardCount, this.this$0, this.$emptyCardContainer, this.$list, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:31:0x0100  */
            /* JADX WARN: Code duplicated, block: B:33:0x0113  */
            /* JADX WARN: Code duplicated, block: B:35:0x0117  */
            /* JADX WARN: Code duplicated, block: B:38:0x0137  */
            /* JADX WARN: Code duplicated, block: B:41:0x014a  */
            /* JADX WARN: Code duplicated, block: B:43:0x0155  */
            /* JADX WARN: Code duplicated, block: B:45:0x0160  */
            /* JADX WARN: Code duplicated, block: B:47:0x016b  */
            /* JADX WARN: Code duplicated, block: B:49:0x0172  */
            /* JADX WARN: Code duplicated, block: B:51:0x0179  */
            /* JADX WARN: Code duplicated, block: B:59:0x01d3  */
            /* JADX WARN: Code duplicated, block: B:62:0x01f1  */
            /* JADX WARN: Code duplicated, block: B:65:0x0202  */
            /* JADX WARN: Code duplicated, block: B:67:0x020d  */
            /* JADX WARN: Code duplicated, block: B:69:0x0218  */
            /* JADX WARN: Code duplicated, block: B:71:0x021f  */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0252, code lost:
            
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r13) == r0) goto L75;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    Method dump skipped, instruction units count: 656
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.helper.EY5bX.W7Cnq5.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ArrayList<ScratchCardData> arrayList, EY5bX eY5bX, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$it = arrayList;
            this.this$0 = eY5bX;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ArrayList arrayList, EY5bX eY5bX, FrameLayout frameLayout, ArrayList arrayList2, Integer num) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new MY3jR(arrayList, num, eY5bX, frameLayout, arrayList2, null), 3, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final FrameLayout frameLayout;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ArrayList<ScratchCardData> arrayList = this.$it;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (this.this$0.sVizei(this.$it) > 0) {
                        CommonUtility.eszJ2B0a.pfHToxF(Boxing.boxInt(1));
                        net.one97.paytm.vipcashback.helper.LNd998w.njNibPNp.osx7Pl0E();
                    }
                    if (this.$it.size() > 0) {
                        this.this$0.fIz14cTt();
                    }
                    ViewGroup viewGroupMK94T = this.this$0.mK94T();
                    if (viewGroupMK94T != null && (frameLayout = (FrameLayout) viewGroupMK94T.findViewById(Mp.W7Cnq5.empty_card_container)) != null) {
                        final EY5bX eY5bX = this.this$0;
                        final ArrayList<ScratchCardData> arrayList2 = this.$it;
                        final ArrayList arrayList3 = new ArrayList();
                        eY5bX.eTQUrp(arrayList2);
                        eY5bX.uYRSwDm.observe(eY5bX.eImdmIyv(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.AfGFIA
                            @Override // androidx.lifecycle.RNKsLmd
                            public final void onChanged(Object obj2) {
                                EY5bX.W7Cnq5.invokeSuspend$lambda$1$lambda$0(arrayList2, eY5bX, frameLayout, arrayList3, (Integer) obj2);
                            }
                        });
                    }
                }
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ScratchCardController", "onScratchComplete: exception in scratch completion callback", e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public EY5bX(ViewGroup decorView, FragmentActivity activity, p411nc.LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = decorView;
        this.aXYSYCVY = activity;
        this.eLbhX59K = lNd998w;
        this.oZ7qYn = "Cashback";
        this.rjljd6i = 1;
        this.zPJpxWz = "cashbackPostTransaction";
        this.qLLw0g = Tp.N1vNRFSd.eszJ2B0a.k1RnCK1W();
        this.uTIfLNK0 = 1.0f;
        this.uYRSwDm = new androidx.lifecycle.AfGFIA();
        this.yxejkub = new ArrayList();
    }

    public static final void ceTXybVl(EY5bX eY5bX, ArrayList arrayList) {
        if (arrayList != null) {
            while (arrayList.size() > 3) {
                arrayList.remove(2);
            }
        }
        eY5bX.rjljd6i = arrayList.size();
        View view = eY5bX.dUI84;
        if (view != null) {
            eY5bX.eszJ2B0a.removeView(view);
        }
        ViewGroup viewGroup = (ViewGroup) eY5bX.eszJ2B0a.findViewWithTag(eY5bX.zPJpxWz);
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            eY5bX.uTIfLNK0 = 1.0f;
            eY5bX.q1ORKN = 1.0f;
            View viewInflate = LayoutInflater.from(eY5bX.aXYSYCVY).inflate(Mp.GU39Hcg.posttxn_scratchcard_dynamic_layout, (ViewGroup) null);
            eY5bX.dUI84 = viewInflate;
            viewGroup.addView(viewInflate);
            Intrinsics.checkNotNull(arrayList);
            eY5bX.aNB31q(arrayList, viewGroup);
        }
    }

    public static final void d3penA(EY5bX eY5bX, NetworkCustomError networkCustomError) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        CommonMethods.Companion.e13FQ6(companion, networkCustomError, eY5bX.aXYSYCVY, Boolean.FALSE, null, 8, null);
    }

    public static final void f4bPf(EY5bX eY5bX, CJRCommonNetworkCall cJRCommonNetworkCall) {
        CommonMethods.eszJ2B0a.pwNLHN6(eY5bX.aXYSYCVY, cJRCommonNetworkCall, false);
    }

    public static final void fk0tr(EY5bX eY5bX, NetworkCustomError networkCustomError) {
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        CommonMethods.Companion.e13FQ6(companion, networkCustomError, eY5bX.aXYSYCVY, Boolean.FALSE, null, 8, null);
    }

    public static final Bitmap sMxPLer(ArrayList arrayList, Ref.IntRef intRef, com.airbnb.lottie.QLaNltKD qLaNltKD) {
        Object obj = arrayList.get(intRef.element);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Bitmap bitmap = (Bitmap) obj;
        intRef.element++;
        return bitmap;
    }

    public static final void z3luKc(EY5bX eY5bX, CJRCommonNetworkCall cJRCommonNetworkCall) {
        CommonMethods.eszJ2B0a.pwNLHN6(eY5bX.aXYSYCVY, cJRCommonNetworkCall, false);
    }

    public final void aNB31q(ArrayList arrayList, ViewGroup viewGroup) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new W7Cnq5(arrayList, this, null), 3, null);
    }

    public final void bsO5Vo(View view, final ArrayList arrayList) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view;
        lottieAnimationView.setVisibility(0);
        int size = this.yxejkub.size();
        if (size == 1) {
            lottieAnimationView.setAnimation("v2_1_card.json");
        } else if (size == 2) {
            lottieAnimationView.setAnimation("v2_2_card.json");
        } else if (size != 3) {
            return;
        } else {
            lottieAnimationView.setAnimation("v2_3_card.json");
        }
        lottieAnimationView.setSpeed(1.0f);
        final Ref.IntRef intRef = new Ref.IntRef();
        lottieAnimationView.setImageAssetDelegate(new com.airbnb.lottie.RFQ3AA8() { // from class: net.one97.paytm.vipcashback.helper.ZKBAd
            @Override // com.airbnb.lottie.RFQ3AA8
            public final Bitmap eszJ2B0a(com.airbnb.lottie.QLaNltKD qLaNltKD) {
                return EY5bX.sMxPLer(arrayList, intRef, qLaNltKD);
            }
        });
        lottieAnimationView.addAnimatorListener(new RFQ3AA8(lottieAnimationView));
        lottieAnimationView.playAnimation();
    }

    public final void c1pvtY(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ScratchCardController", "checkParentAndRemoveView: failed to remove view", e10);
            }
        }
    }

    public final FragmentActivity eImdmIyv() {
        return this.aXYSYCVY;
    }

    public final void eTQUrp(ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ScratchCardData scratchCardData = (ScratchCardData) it2.next();
            View viewJdF33N = jdF33N(scratchCardData);
            if (viewJdF33N == null) {
                androidx.lifecycle.AfGFIA afGFIA = this.uYRSwDm;
                int i10 = this.mTWLV + 1;
                this.mTWLV = i10;
                afGFIA.postValue(Integer.valueOf(i10));
            } else {
                this.yxejkub.add(viewJdF33N);
            }
            if (scratchCardData.isScratchCard || scratchCardData.isLockedCard) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.aXYSYCVY), scratchCardData.scratch_card_image, null, 2, null).aXYSYCVY().gbFHS2(null, new LNd998w(viewJdF33N));
            } else {
                androidx.lifecycle.AfGFIA afGFIA2 = this.uYRSwDm;
                int i11 = this.mTWLV + 1;
                this.mTWLV = i11;
                afGFIA2.postValue(Integer.valueOf(i11));
            }
        }
    }

    public final void egsKh() {
        androidx.lifecycle.AfGFIA showNetworkError;
        androidx.lifecycle.ZKBAd zKBAdRjEcYLh;
        androidx.lifecycle.ZKBAd zKBAdRFPiQv6;
        ScratchCardViewModel scratchCardViewModel = this.zDWsfFRp;
        if (scratchCardViewModel != null && (zKBAdRFPiQv6 = scratchCardViewModel.rFPiQv6()) != null) {
            zKBAdRFPiQv6.observe(this.aXYSYCVY, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.AliKj1I
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    EY5bX.ceTXybVl(this.njNibPNp, (ArrayList) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel2 = this.zDWsfFRp;
        if (scratchCardViewModel2 != null && (zKBAdRjEcYLh = scratchCardViewModel2.rjEcYLh()) != null) {
            zKBAdRjEcYLh.observe(this.aXYSYCVY, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.ItX6BnZf
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    EY5bX.d3penA(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel3 = this.zDWsfFRp;
        if (scratchCardViewModel3 == null || (showNetworkError = scratchCardViewModel3.getShowNetworkError()) == null) {
            return;
        }
        showNetworkError.observe(this.aXYSYCVY, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.GMtmhHQ
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                EY5bX.f4bPf(this.njNibPNp, (CJRCommonNetworkCall) obj);
            }
        });
    }

    public final void fIz14cTt() {
        Context applicationContext;
        FragmentActivity fragmentActivity = this.aXYSYCVY;
        if (fragmentActivity == null || (applicationContext = fragmentActivity.getApplicationContext()) == null) {
            return;
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(applicationContext, "post_transaction", "scratch_card_loaded", null, null, "/postorder", "cashback");
    }

    public final void gA0EO(ArrayList arrayList) {
        ViewTreeObserver viewTreeObserver;
        androidx.lifecycle.AfGFIA showNetworkError;
        androidx.lifecycle.ZKBAd zKBAdRjEcYLh;
        this.rjljd6i = arrayList.size();
        View view = this.dUI84;
        if (view != null) {
            this.eszJ2B0a.removeView(view);
        }
        ViewGroup viewGroup = (ViewGroup) this.eszJ2B0a.findViewWithTag(this.zPJpxWz);
        if (viewGroup != null) {
            m7KrVcu(arrayList, viewGroup);
        } else {
            ViewGroup viewGroup2 = this.eszJ2B0a;
            if (viewGroup2 != null && (viewTreeObserver = viewGroup2.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new N1vNRFSd(arrayList));
            }
        }
        ScratchCardViewModel scratchCardViewModel = this.zDWsfFRp;
        if (scratchCardViewModel != null && (zKBAdRjEcYLh = scratchCardViewModel.rjEcYLh()) != null) {
            zKBAdRjEcYLh.observe(this.aXYSYCVY, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.IMpOqqn
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    EY5bX.fk0tr(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        ScratchCardViewModel scratchCardViewModel2 = this.zDWsfFRp;
        if (scratchCardViewModel2 == null || (showNetworkError = scratchCardViewModel2.getShowNetworkError()) == null) {
            return;
        }
        showNetworkError.observe(this.aXYSYCVY, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.vipcashback.helper.PGzD6265
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                EY5bX.z3luKc(this.njNibPNp, (CJRCommonNetworkCall) obj);
            }
        });
    }

    public final View jdF33N(ScratchCardData scratchCardData) {
        try {
            return net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a.dUI84(scratchCardData, this.aXYSYCVY, false, true, null);
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ScratchCardController", "getScratchViewForPosition: failed to inflate scratch view", e10);
            return null;
        }
    }

    public final void m7KrVcu(ArrayList arrayList, ViewGroup viewGroup) {
        viewGroup.setVisibility(0);
        this.uTIfLNK0 = 1.0f;
        this.q1ORKN = 1.0f;
        View viewInflate = LayoutInflater.from(this.aXYSYCVY).inflate(Mp.GU39Hcg.posttxn_scratchcard_dynamic_layout, (ViewGroup) null);
        this.dUI84 = viewInflate;
        viewGroup.addView(viewInflate);
        aNB31q(arrayList, viewGroup);
    }

    public final ViewGroup mK94T() {
        return this.eszJ2B0a;
    }

    public final Bitmap myMyVU(View view) {
        if (view != null) {
            CustomScratchableRelativeLayout customScratchableRelativeLayout = (CustomScratchableRelativeLayout) view.findViewById(Mp.W7Cnq5.scratch_view);
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_after_rootview);
            if (view.isLaidOut()) {
                if (customScratchableRelativeLayout != null && customScratchableRelativeLayout.isLaidOut()) {
                    return nyeBEo(FtRxP0tp.drawToBitmap$default(customScratchableRelativeLayout, null, 1, null), 206, 322);
                }
                if (constraintLayout != null && constraintLayout.isLaidOut()) {
                    return nyeBEo(FtRxP0tp.drawToBitmap$default(constraintLayout, null, 1, null), 206, 322);
                }
            }
        }
        return null;
    }

    public final void n84TFkA9(ArrayList arrayList, long j10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new AAnYcst(arrayList, this, j10, null), 3, null);
    }

    public final Bitmap nyeBEo(Bitmap bitmap, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i10 / width, i11 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmap.recycle();
        return wtGiK9b(bitmapCreateBitmap, 10);
    }

    public final void rrOpSI() {
        p411nc.LNd998w lNd998w = this.eLbhX59K;
        if (lNd998w instanceof p411nc.HicDZW) {
            ((p411nc.HicDZW) lNd998w).eszJ2B0a(this.oZ7qYn, true);
        } else if (lNd998w != null) {
            lNd998w.aXYSYCVY(this.oZ7qYn);
        }
    }

    public final int sVizei(ArrayList it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        try {
            Iterator it3 = it2.iterator();
            while (it3.hasNext()) {
                if (((ScratchCardData) it3.next()).isScratchCard) {
                    return 1;
                }
            }
            return 0;
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("ScratchCardController", "getScratchCardCount: failed to get count", e10);
            return 0;
        }
    }

    public final void sgXstV(ArrayList arrayList) {
        if (arrayList != null) {
            while (arrayList.size() > 3) {
                arrayList.remove(2);
            }
            gA0EO(arrayList);
        }
    }

    public final Bitmap wtGiK9b(Bitmap bitmap, int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f10 = i10;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public final void ydGaB1bU(p411nc.Jg4Z0Io9 jg4Z0Io9, ArrayList arrayList) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new XbU7b(null), 3, null);
        this.ivfTYNl = jg4Z0Io9;
        this.osx7Pl0E = arrayList;
        Fp.RFQ3AA8 rfq3aa8EszJ2B0a = Fp.MY3jR.eszJ2B0a().aXYSYCVY(new p752yp.JQAVH(this.aXYSYCVY)).eLbhX59K(new Gp.MY3jR(this.aXYSYCVY)).eszJ2B0a();
        ScratchCardViewModel scratchCardViewModelIvfTYNl = rfq3aa8EszJ2B0a.ivfTYNl();
        this.zDWsfFRp = scratchCardViewModelIvfTYNl;
        Intrinsics.checkNotNull(scratchCardViewModelIvfTYNl);
        rfq3aa8EszJ2B0a.eszJ2B0a(scratchCardViewModelIvfTYNl);
        egsKh();
        ScratchCardViewModel scratchCardViewModel = this.zDWsfFRp;
        if (scratchCardViewModel != null) {
            scratchCardViewModel.aVvcBYIN(jg4Z0Io9, arrayList, CommonMethods.eszJ2B0a.zlPyDfl());
        }
    }
}
