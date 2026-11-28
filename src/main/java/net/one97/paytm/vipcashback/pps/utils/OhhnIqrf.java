package net.one97.paytm.vipcashback.pps.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.imageview.ShapeableImageView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.S104V;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfig;
import net.one97.paytm.common.entity.vipcashback.GoldCoinShareConfigStore;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ShareChannel;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.pps.activity.V4ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class OhhnIqrf implements net.one97.paytm.referral.utility.AAnYcst {
    public static Runnable gmzPK;
    public static final MY3jR njNibPNp = new MY3jR(null);
    public static final int vo5p9AUA = net.one97.paytm.referral.utility.MY3jR.vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AnimatorListenerAdapter {
            public final /* synthetic */ ImageView aXYSYCVY;
            public final /* synthetic */ Ref.ObjectRef eLbhX59K;
            public final /* synthetic */ View eszJ2B0a;
            public final /* synthetic */ Function1 ivfTYNl;
            public final /* synthetic */ ScratchCardData zDWsfFRp;

            public AAnYcst(View view, ImageView imageView, Ref.ObjectRef objectRef, ScratchCardData scratchCardData, Function1 function1) {
                this.eszJ2B0a = view;
                this.aXYSYCVY = imageView;
                this.eLbhX59K = objectRef;
                this.zDWsfFRp = scratchCardData;
                this.ivfTYNl = function1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                OhhnIqrf.njNibPNp.asrpyB(this.zDWsfFRp, true);
                if (StringsKt.equals("pro_tip", this.zDWsfFRp.originalRedeemptionType, true)) {
                    return;
                }
                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                int i10 = Integer.parseInt(commonUtility.aNB31q());
                int i11 = i10 + 1;
                Zp.AAnYcst aAnYcst = new Zp.AAnYcst(this.zDWsfFRp.originalRedeemptionType, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.TRUE, this.zDWsfFRp);
                Function1 function1 = this.ivfTYNl;
                if (function1 != null) {
                    function1.invoke(aAnYcst);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11);
                commonUtility.aB0u11(sb2.toString());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View viewFindViewById = this.eszJ2B0a.findViewById(Mp.W7Cnq5.tvBoostText);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                MY3jR mY3jR = OhhnIqrf.njNibPNp;
                ImageView imageView = this.aXYSYCVY;
                T element = this.eLbhX59K.element;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                MY3jR.sgXstV(mY3jR, imageView, (View) element, 0L, null, 12, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements PaytmCommonApiListener {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD njNibPNp;
            public final /* synthetic */ WeakReference vo5p9AUA;
            public final /* synthetic */ Function2 zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1<IJRPaytmDataModel, Unit> $onSuccess;
                final /* synthetic */ IJRPaytmDataModel $response;
                final /* synthetic */ WeakReference<Activity> $weakActivity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AAnYcst(WeakReference<Activity> weakReference, Function1<? super IJRPaytmDataModel, Unit> function1, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$weakActivity = weakReference;
                    this.$onSuccess = function1;
                    this.$response = iJRPaytmDataModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$weakActivity, this.$onSuccess, this.$response, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    WeakReference<Activity> weakReference = this.$weakActivity;
                    Activity activity = weakReference != null ? weakReference.get() : null;
                    if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
                        return Unit.INSTANCE;
                    }
                    Function1<IJRPaytmDataModel, Unit> function1 = this.$onSuccess;
                    if (function1 != null) {
                        function1.invoke(this.$response);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.utils.OhhnIqrf$MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2106MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ NetworkCustomError $networkError;
                final /* synthetic */ Function2<NetworkCustomError, Integer, Unit> $onError;
                final /* synthetic */ Function1<IJRPaytmDataModel, Unit> $onSuccess;
                final /* synthetic */ int $statusCode;
                final /* synthetic */ WeakReference<Activity> $weakActivity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C2106MY3jR(int i10, Function1<? super IJRPaytmDataModel, Unit> function1, WeakReference<Activity> weakReference, Function2<? super NetworkCustomError, ? super Integer, Unit> function2, NetworkCustomError networkCustomError, Continuation<? super C2106MY3jR> continuation) {
                    super(2, continuation);
                    this.$statusCode = i10;
                    this.$onSuccess = function1;
                    this.$weakActivity = weakReference;
                    this.$onError = function2;
                    this.$networkError = networkCustomError;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C2106MY3jR(this.$statusCode, this.$onSuccess, this.$weakActivity, this.$onError, this.$networkError, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.$statusCode == 200) {
                        Function1<IJRPaytmDataModel, Unit> function1 = this.$onSuccess;
                        if (function1 != null) {
                            function1.invoke(new Zp.MY3jR());
                        }
                    } else {
                        WeakReference<Activity> weakReference = this.$weakActivity;
                        Activity activity = weakReference != null ? weakReference.get() : null;
                        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
                            return Unit.INSTANCE;
                        }
                        Function2<NetworkCustomError, Integer, Unit> function2 = this.$onError;
                        if (function2 != null) {
                            function2.invoke(this.$networkError, Boxing.boxInt(this.$statusCode));
                        }
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C2106MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public LNd998w(kotlinx.coroutines.QLaNltKD qLaNltKD, WeakReference weakReference, Function1 function1, Function2 function2) {
                this.njNibPNp = qLaNltKD;
                this.vo5p9AUA = weakReference;
                this.gmzPK = function1;
                this.zYD7SXW6 = function2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkCustomError) {
                Intrinsics.checkNotNullParameter(model, "model");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.njNibPNp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new C2106MY3jR(i10, this.gmzPK, this.vo5p9AUA, this.zYD7SXW6, networkCustomError, null), 2, null);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.njNibPNp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new AAnYcst(this.vo5p9AUA, this.gmzPK, response, null), 2, null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.utils.OhhnIqrf$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C2107MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ShareChannel.values().length];
                try {
                    iArr[ShareChannel.OS_SHEET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ShareChannel.WHATSAPP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ShareChannel.DEFAULT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends AnimatorListenerAdapter {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ long eLbhX59K;
            public final /* synthetic */ View eszJ2B0a;
            public final /* synthetic */ AnimatorSet zDWsfFRp;

            public N1vNRFSd(View view, View view2, long j10, AnimatorSet animatorSet) {
                this.eszJ2B0a = view;
                this.aXYSYCVY = view2;
                this.eLbhX59K = j10;
                this.zDWsfFRp = animatorSet;
            }

            public static final void aXYSYCVY(AnimatorSet animatorSet) {
                animatorSet.start();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                OhhnIqrf.njNibPNp.ax4dV(this.eszJ2B0a, this.aXYSYCVY);
                Handler handler = new Handler();
                final AnimatorSet animatorSet = this.zDWsfFRp;
                handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.MCUSO
                    @Override // java.lang.Runnable
                    public final void run() {
                        OhhnIqrf.MY3jR.N1vNRFSd.aXYSYCVY(animatorSet);
                    }
                }, this.eLbhX59K);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AnimatorListenerAdapter {
            public final /* synthetic */ View eszJ2B0a;

            public RFQ3AA8(View view) {
                this.eszJ2B0a = view;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                OhhnIqrf.njNibPNp.ydGaB1bU(this.eszJ2B0a);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends AnimatorListenerAdapter {
            public final /* synthetic */ Function0 eszJ2B0a;

            public XbU7b(Function0 function0) {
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

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit ajI4U(View view, ScratchCardData scratchCardData, NetworkCustomError networkCustomError, int i10) {
            p662vm.XbU7b.vo5p9AUA.mnnFu(view.getContext(), "cashback_offers", "criteo_view_beacon_triggered", OhhnIqrf.njNibPNp.jdF33N(scratchCardData, "failure"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final Unit cn2fu(View view, ScratchCardData scratchCardData, IJRPaytmDataModel it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            p662vm.XbU7b.vo5p9AUA.mnnFu(view.getContext(), "cashback_offers", "criteo_click_beacon_triggered", OhhnIqrf.njNibPNp.jdF33N(scratchCardData, "success"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final Unit e13FQ6(View view, ScratchCardData scratchCardData, IJRPaytmDataModel it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            p662vm.XbU7b.vo5p9AUA.mnnFu(view.getContext(), "cashback_offers", "criteo_view_beacon_triggered", OhhnIqrf.njNibPNp.jdF33N(scratchCardData, "success"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final void egsKh(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, LottieAnimationView lottieAnimationView, AppCompatActivity appCompatActivity, ScratchCardData scratchCardData, View view, View view2, String str, Handler handler, String str2, String str3) {
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            Runnable runnable = (Runnable) objectRef.element;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            OhhnIqrf.gmzPK = null;
            MY3jR mY3jR = OhhnIqrf.njNibPNp;
            mY3jR.pGHyP(lottieAnimationView);
            if (!StringsKt.isBlank(str3)) {
                str2 = str3;
            }
            TPlO3.pl7gz.eLbhX59K(str2);
            mY3jR.f4bPf(appCompatActivity, str2, scratchCardData, view, view2, lottieAnimationView, str, true);
        }

        public static final void fk0tr(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, LottieAnimationView lottieAnimationView, AppCompatActivity appCompatActivity, ScratchCardData scratchCardData, View view, View view2, String str, Handler handler, String str2) {
            egsKh(booleanRef, objectRef, lottieAnimationView, appCompatActivity, scratchCardData, view, view2, str, handler, str2, "");
        }

        public static final void mK94T(View view, ValueAnimator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            Object animatedValue = animator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            view.setScaleX(fFloatValue);
            view.setScaleY(fFloatValue);
        }

        public static final void mTWLV(Context context, View view, LottieAnimationView lottieAnimationView, ScratchCardData scratchCardData, View view2, View view3) {
            MY3jR mY3jR = OhhnIqrf.njNibPNp;
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(lottieAnimationView);
            mY3jR.gA0EO(context, view, lottieAnimationView, scratchCardData, view2);
        }

        public static /* synthetic */ void pXVfQS(MY3jR mY3jR, Context context, View view, ScratchCardData scratchCardData, boolean z10, Function1 function1, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            mY3jR.dhljW(context, view, scratchCardData, z10, function1);
        }

        public static final Unit qCP0O(View view, ScratchCardData scratchCardData, NetworkCustomError networkCustomError, int i10) {
            p662vm.XbU7b.vo5p9AUA.mnnFu(view.getContext(), "cashback_offers", "criteo_click_beacon_triggered", OhhnIqrf.njNibPNp.jdF33N(scratchCardData, "failure"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static /* synthetic */ void sgXstV(MY3jR mY3jR, View view, View view2, long j10, Function0 function0, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                j10 = 600;
            }
            long j11 = j10;
            if ((i10 & 8) != 0) {
                function0 = null;
            }
            mY3jR.myMyVU(view, view2, j11, function0);
        }

        public static final void supclA(final ScratchCardData scratchCardData, final View view, boolean z10, View view2) {
            FragmentManager supportFragmentManager;
            ArrayList arrayList = new ArrayList();
            arrayList.add(scratchCardData.dealBrand);
            String str = scratchCardData.dealId;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
            arrayList.add(scratchCardData.dealValue);
            p662vm.XbU7b xbU7b = p662vm.XbU7b.vo5p9AUA;
            Context context = view.getContext();
            String str2 = scratchCardData.originalRedeemptionType;
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str2);
            arrayList.add("");
            arrayList.add("");
            arrayList.add("");
            arrayList.add("");
            String str3 = scratchCardData.voucher_brand_description;
            if (str3 == null) {
                str3 = "";
            }
            arrayList.add(str3);
            Unit unit = Unit.INSTANCE;
            xbU7b.mnnFu(context, "cashback_offers", "ads_deal_CTA_clicked", arrayList, z10 ? "new_mt_post_txn_screen_sdk" : "new_mt_post_txn_screen_sdk_carousel", "cashback");
            Context context2 = view.getContext();
            MY3jR mY3jR = OhhnIqrf.njNibPNp;
            xbU7b.mnnFu(context2, "cashback_offers", "criteo_click_beacon_triggered", mY3jR.jdF33N(scratchCardData, "initiated"), "/cashback-landing", "cashback");
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            String str4 = scratchCardData.onClickBeacon;
            mY3jR.rtsRj(context3, commonUtility.uTIfLNK0(str4 != null ? str4 : ""), null, new Zp.MY3jR(), new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.AjKBk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OhhnIqrf.MY3jR.cn2fu(view, scratchCardData, (IJRPaytmDataModel) obj);
                }
            }, new Function2() { // from class: net.one97.paytm.vipcashback.pps.utils.Wg91SLQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OhhnIqrf.MY3jR.qCP0O(view, scratchCardData, (NetworkCustomError) obj, ((Integer) obj2).intValue());
                }
            });
            net.one97.paytm.vipcashback.fragment.CPitRVD cPitRVDEszJ2B0a = net.one97.paytm.vipcashback.fragment.CPitRVD.INSTANCE.eszJ2B0a(scratchCardData);
            Context context4 = view.getContext();
            AppCompatActivity appCompatActivity = context4 instanceof AppCompatActivity ? (AppCompatActivity) context4 : null;
            if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                return;
            }
            cPitRVDEszJ2B0a.show(supportFragmentManager, "RedirectionBottomSheet");
        }

        public static /* synthetic */ ArrayList wtGiK9b(MY3jR mY3jR, ScratchCardData scratchCardData, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return mY3jR.nyeBEo(scratchCardData, z10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void yRhi0ouT(AppCompatButton appCompatButton, Ref.ObjectRef objectRef, ScratchCardData scratchCardData, Context context, String str, View view) {
            String strHOK23P5;
            p662vm.XbU7b xbU7b = p662vm.XbU7b.vo5p9AUA;
            Context context2 = appCompatButton.getContext();
            String str2 = (String) objectRef.element;
            boolean z10 = context instanceof V4ScratchCardCarouselActivity;
            xbU7b.mnnFu(context2, "cashback_offers", str2, wtGiK9b(OhhnIqrf.njNibPNp, scratchCardData, false, 2, null), z10 ? "new_mt_post_txn_screen_sdk_carousel" : "new_mt_post_txn_screen_sdk", "cashback");
            if (Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.zDWsfFRp().equals(str)) {
                strHOK23P5 = CommonUtility.eszJ2B0a.ydGaB1bU();
            } else if ("SUPERCASH_GAME".equals(str)) {
                strHOK23P5 = scratchCardData.redemptionCTADeeplink;
            } else {
                if (Intrinsics.areEqual("pro_tip", str)) {
                    Context context3 = appCompatButton.getContext();
                    String str3 = scratchCardData.dealValue;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = scratchCardData.redemptionCTA;
                    if (str4 == null) {
                        str4 = "";
                    }
                    xbU7b.mnnFu(context3, "cashback_voucher", "scratch_card_merged_card_cta_click", CollectionsKt.arrayListOf("GOLDCOINS", "pro_tip", str3, str4), z10 ? "new_mt_post_txn_screen_sdk_carousel" : "new_mt_post_txn_screen_sdk", "cashback");
                    strHOK23P5 = scratchCardData.redemptionCTADeeplink;
                    if (strHOK23P5 == null) {
                        strHOK23P5 = "";
                    }
                } else {
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    String str5 = scratchCardData.clientId;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = scratchCardData.clientReferenceId;
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = scratchCardData.dealId;
                    strHOK23P5 = companion.hOK23P5(str5, str6, str7 != null ? str7 : "");
                }
            }
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context, strHOK23P5);
        }

        public static final Unit z3luKc(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, LottieAnimationView lottieAnimationView, AppCompatActivity appCompatActivity, ScratchCardData scratchCardData, View view, View view2, String str, Handler handler, String str2, String brandedUrl) {
            Intrinsics.checkNotNullParameter(brandedUrl, "brandedUrl");
            egsKh(booleanRef, objectRef, lottieAnimationView, appCompatActivity, scratchCardData, view, view2, str, handler, str2, brandedUrl);
            return Unit.INSTANCE;
        }

        public static final void zlPyDfl(Context context, String str, ScratchCardData scratchCardData, boolean z10, View view) {
            OhhnIqrf.njNibPNp.jAM6dcNA(context, str, scratchCardData, z10);
        }

        public final String aNB31q(AppCompatActivity appCompatActivity) {
            return ((appCompatActivity instanceof V4ScratchCardCarouselActivity) && ((V4ScratchCardCarouselActivity) appCompatActivity).qLTwSRg()) ? "/cashback-landing" : "/pps";
        }

        public final void akPTh9t(AppCompatActivity appCompatActivity, String str, String str2) {
            int i10 = C2107MY3jR.eszJ2B0a[fIz14cTt().ordinal()];
            if (i10 == 1) {
                net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.mTWLV(str, appCompatActivity, str2);
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                kOOHmYh(appCompatActivity, str, str2);
            }
        }

        public final void asrpyB(ScratchCardData scratchCardData, boolean z10) {
            if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                return;
            }
            scratchCardData.isCardViewed = z10;
        }

        public final void ax4dV(View view, View view2) {
            view.setAlpha(0.0f);
            view.setVisibility(4);
            view2.setAlpha(0.0f);
            view2.setVisibility(0);
            view2.setRotationY(-90.0f);
        }

        public final void baBvqf(final Context context, TextView textView, String str, final String str2, final ScratchCardData scratchCardData, final boolean z10) {
            if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
                return;
            }
            textView.setVisibility(0);
            net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView, str);
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.pps.utils.BcXKTU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OhhnIqrf.MY3jR.zlPyDfl(context, str2, scratchCardData, z10, view);
                }
            });
        }

        public final void bsO5Vo(Context context, ScratchCardData scratchCardData, View view, boolean z10, Function1 function1) {
            if (TextUtils.isEmpty(scratchCardData.redemptionCTA)) {
                scratchCardData.redemptionCTA = context.getString(Mp.HicDZW.v4_collectible_cta_text);
            }
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4_scratch_card_cashback_coins_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_collectible_layout)).setVisibility(0);
            gOqrBax(view, scratchCardData);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_deal_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_blnt)).setVisibility(8);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.v4CollectibleImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            net.one97.paytm.referral.utility.RFQ3AA8.aXYSYCVY((ImageView) viewFindViewById, scratchCardData.logo, context);
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.v4CollectibleGameImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            net.one97.paytm.referral.utility.RFQ3AA8.aXYSYCVY((ImageView) viewFindViewById2, scratchCardData.redemptionIconUrl2, context);
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.v4CollectibleStepsImage);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById3;
            String str = scratchCardData.descriptiveImageUrl2;
            net.one97.paytm.referral.utility.RFQ3AA8.aXYSYCVY(imageView, str != null ? StringsKt.trim((CharSequence) str).toString() : null, context);
            ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.v4CollectibleWinningText)).setText(scratchCardData.winningText2);
            ((AppCompatTextView) view.findViewById(Mp.W7Cnq5.v4CollectibleExtraText)).setText(scratchCardData.winningSubText);
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.v4CollectibleEnterGameButton);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            baBvqf(context, (TextView) viewFindViewById4, scratchCardData.redemptionCTA, scratchCardData.redemptionCTADeeplink, scratchCardData, z10);
            if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                return;
            }
            asrpyB(scratchCardData, true);
            Zp.AAnYcst aAnYcst = new Zp.AAnYcst(scratchCardData.originalRedeemptionType, 0, 0, Boolean.FALSE, scratchCardData);
            if (function1 != null) {
                function1.invoke(aAnYcst);
            }
        }

        public final void bzHsCEa(View view, View view2) {
            float f10 = 12000 * view.getContext().getResources().getDisplayMetrics().density;
            view.setCameraDistance(f10);
            view2.setCameraDistance(f10);
            view.setVisibility(0);
            view.setAlpha(1.0f);
            view.setRotationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view2.setVisibility(0);
            view2.setAlpha(0.0f);
            view2.setRotationY(-90.0f);
            view2.setScaleX(0.95f);
            view2.setScaleY(0.95f);
        }

        public final void c1pvtY(TextView textView) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(Color.parseColor("#FFD377"));
            gradientDrawable.setStroke((int) (textView.getContext().getResources().getDisplayMetrics().density * 0.1f), Color.parseColor("#FFFFFF"));
            gradientDrawable.setCornerRadius(textView.getContext().getResources().getDisplayMetrics().density * 46.0f);
            textView.setBackground(gradientDrawable);
        }

        public final void ceTXybVl(View view, LottieAnimationView lottieAnimationView, String str) {
            zgyCN88q(lottieAnimationView);
            view.setEnabled(true);
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.tvGoldCoinShareCta);
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(str);
            }
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.ivGoldCoinShareCtaIcon);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }

        public final void d3penA(Context context, ScratchCardData scratchCardData, View view, String str, boolean z10, Function1 function1) {
            ShapeableImageView shapeableImageView;
            ViewGroup viewGroup = (ViewGroup) view.findViewById(Mp.W7Cnq5.root_v4_scratch_card_item);
            gOqrBax(view, scratchCardData);
            if (scratchCardData.isBlntProtTip) {
                ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4_scratch_card_cashback_coins_layout)).setVisibility(8);
                ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_collectible_layout)).setVisibility(8);
                ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_deal_layout)).setVisibility(8);
                ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_blnt)).setVisibility(0);
                int i10 = Mp.W7Cnq5.winTextForBlntMergeCard;
                TextView textView = (TextView) view.findViewById(i10);
                textView.setText(context.getString(Mp.HicDZW.v4_no_gold_coin_this_time));
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.cashback_color_ffffff));
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Intrinsics.checkNotNull(textView);
                companion.jwHWK(textView, Mp.XbU7b.blnt_logo, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(4));
                TextView textView2 = (TextView) view.findViewById(i10);
                textView2.setAlpha(1.0f);
                textView2.setVisibility(0);
                asrpyB(scratchCardData, true);
            } else {
                ScratchCardData childScratchCardDataItem = scratchCardData.childScratchCardDataItem;
                Intrinsics.checkNotNullExpressionValue(childScratchCardDataItem, "childScratchCardDataItem");
                String originalRedeemptionType = scratchCardData.childScratchCardDataItem.originalRedeemptionType;
                Intrinsics.checkNotNullExpressionValue(originalRedeemptionType, "originalRedeemptionType");
                n84TFkA9(context, childScratchCardDataItem, view, originalRedeemptionType, null);
            }
            View viewInflate = LayoutInflater.from(context).inflate(Mp.GU39Hcg.v4_scratch_card, (ViewGroup) null, false);
            Intrinsics.checkNotNull(viewInflate);
            String originalRedeemptionType2 = scratchCardData.originalRedeemptionType;
            Intrinsics.checkNotNullExpressionValue(originalRedeemptionType2, "originalRedeemptionType");
            gbFHS2(context, scratchCardData, viewInflate, originalRedeemptionType2, z10, function1);
            net.one97.paytm.vipcashback.utils.IJQvNt iJQvNt = net.one97.paytm.vipcashback.utils.IJQvNt.eszJ2B0a;
            Intrinsics.checkNotNull(viewInflate);
            iJQvNt.rCZ0V(viewInflate, scratchCardData);
            viewInflate.setTag("merge-deal");
            if (scratchCardData.childScratchCardDataItem != null) {
                ViewGroup.LayoutParams layoutParams = ((Button) viewInflate.findViewById(Mp.W7Cnq5.v4DealViewDetailsButton)).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).bottomMargin = p497q7.LNd998w.osx7Pl0E(43);
            }
            viewGroup.addView(viewInflate);
            ((AppCompatImageView) viewGroup.findViewById(Mp.W7Cnq5.iv_cashback_coins_img)).setVisibility(8);
            viewInflate.setTranslationY(p497q7.LNd998w.osx7Pl0E(35));
            int i11 = Mp.W7Cnq5.v4_after_bg_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewGroup.findViewById(i11);
            appCompatImageView.setScaleX(1.05f);
            appCompatImageView.setScaleY(1.03f);
            if ((context instanceof V4ScratchCardCarouselActivity) && (shapeableImageView = (ShapeableImageView) viewInflate.findViewById(i11)) != null) {
                q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().rJCQt16(0, p497q7.LNd998w.osx7Pl0E(18)).uTIfLNK0();
                Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
                shapeableImageView.setShapeAppearanceModel(sFMiYaUTIfLNK0);
                ViewGroup.LayoutParams layoutParams2 = shapeableImageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                if (layoutParams3 != null) {
                    layoutParams3.height = p497q7.LNd998w.osx7Pl0E(383);
                }
                shapeableImageView.setAdjustViewBounds(true);
                shapeableImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            TextView textView3 = (TextView) view.findViewById(Mp.W7Cnq5.winTextForMergeCard);
            textView3.setAlpha(1.0f);
            textView3.setVisibility(0);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.tvBoostText);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }

        public final void dhljW(Context mContext, View view, ScratchCardData mCardInfo, boolean z10, Function1 function1) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            String str = mCardInfo.originalRedeemptionType;
            if (str != null) {
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (mY3jR.zDWsfFRp().equals(str) || "MGV".equals(str)) {
                    OhhnIqrf.njNibPNp.gbFHS2(mContext, mCardInfo, view, str, z10, function1);
                } else if (StringsKt.equals(mY3jR.ivfTYNl(), str, true) || "SUPERCASH_GAME".equals(str) || "pro_tip".equals(str) || StringsKt.equals("PROGRAMMATIC", str, true)) {
                    if (mCardInfo.childItem == null && mCardInfo.childScratchCardDataItem == null) {
                        OhhnIqrf.njNibPNp.gbFHS2(mContext, mCardInfo, view, str, z10, function1);
                    } else {
                        OhhnIqrf.njNibPNp.d3penA(mContext, mCardInfo, view, str, z10, function1);
                    }
                } else if ("COLLECTIBLE".equals(str)) {
                    OhhnIqrf.njNibPNp.bsO5Vo(mContext, mCardInfo, view, z10, function1);
                } else if (CommonMethods.eszJ2B0a.rCZ0V(str)) {
                    if (mCardInfo.isBetterLuck) {
                        OhhnIqrf.njNibPNp.htsFy(mContext, mCardInfo, view, str, function1);
                    } else if (!Intrinsics.areEqual(mCardInfo.luckyDraw, Boolean.TRUE)) {
                        OhhnIqrf.njNibPNp.n84TFkA9(mContext, mCardInfo, view, str, function1);
                    } else if (mY3jR.zDWsfFRp().equals(str)) {
                        OhhnIqrf.njNibPNp.gbFHS2(mContext, mCardInfo, view, str, z10, function1);
                    } else if ("COLLECTIBLE".equals(str)) {
                        OhhnIqrf.njNibPNp.bsO5Vo(mContext, mCardInfo, view, z10, function1);
                    }
                }
            }
            if (mCardInfo.showExpiryTimer && mCardInfo.isCardScratched) {
                View viewFindViewById = view.findViewById(Mp.W7Cnq5.v4_locked_timer);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(4);
                }
                LzHtV.eszJ2B0a.aXYSYCVY();
            }
        }

        public final AnimatorSet eImdmIyv(final View view, long j10) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationY", -90.0f, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.5f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 0.95f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.5f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 0.95f, 1.0f);
            objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.5f));
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(1.2f));
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "translationZ", 8.0f, 0.0f);
            objectAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator(1.5f));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.05f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(j10 - ((long) 200));
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.pps.utils.ZIAa4n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    OhhnIqrf.MY3jR.mK94T(view, valueAnimator);
                }
            });
            animatorSet.setDuration(j10);
            List listMutableListOf = CollectionsKt.mutableListOf(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, valueAnimatorOfFloat);
            listMutableListOf.add(objectAnimatorOfFloat5);
            animatorSet.playTogether(listMutableListOf);
            return animatorSet;
        }

        public final View eTQUrp(View view) {
            View viewFindViewById = view.getRootView().findViewById(Mp.W7Cnq5.cardview_scratch_card_after_rootview);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
            while (view != null) {
                if (view.getId() == Mp.W7Cnq5.cardview_scratch_card_after_rootview) {
                    return view;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            return null;
        }

        public final void f4bPf(AppCompatActivity appCompatActivity, String str, ScratchCardData scratchCardData, View view, View view2, LottieAnimationView lottieAnimationView, String str2, boolean z10) {
            view2.setEnabled(false);
            try {
                GoldCoinShareConfig goldCoinShareConfigResolve = GoldCoinShareConfigStore.INSTANCE.resolve();
                String strRJCQt16 = rJCQt16(goldCoinShareConfigResolve, scratchCardData, str);
                String strReferralShareImageUrl = goldCoinShareConfigResolve.referralShareImageUrl();
                if (strReferralShareImageUrl != null) {
                    akPTh9t(appCompatActivity, strRJCQt16, strReferralShareImageUrl);
                } else {
                    wZvYQ(appCompatActivity, strRJCQt16, view);
                }
                yiLiUsMh(appCompatActivity, scratchCardData);
            } finally {
                rrOpSI(view2, lottieAnimationView, str2, z10);
            }
        }

        public final ShareChannel fIz14cTt() {
            return GoldCoinShareConfigStore.INSTANCE.resolve().getShareChannel();
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, net.one97.paytm.vipcashback.pps.utils.Ctz0A] */
        public final void gA0EO(Context context, final View shareBtn, final LottieAnimationView shareBtnLoader, final ScratchCardData card, View view) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(shareBtn, "shareBtn");
            Intrinsics.checkNotNullParameter(shareBtnLoader, "shareBtnLoader");
            Intrinsics.checkNotNullParameter(card, "card");
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity == null) {
                Context context2 = shareBtn.getContext();
                appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                if (appCompatActivity == null) {
                    return;
                }
            }
            Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
            int iM7KrVcu = n1vNRFSd.m7KrVcu();
            final String strSVizei = n1vNRFSd.sVizei();
            String strRrOpSI = n1vNRFSd.rrOpSI();
            Context context3 = shareBtn.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            final String strSVizei2 = sVizei(context3);
            final View view2 = view == null ? shareBtn : view;
            String strEszJ2B0a = TPlO3.pl7gz.eszJ2B0a();
            if (!StringsKt.isBlank(strEszJ2B0a)) {
                f4bPf(appCompatActivity, strEszJ2B0a, card, view2, shareBtn, shareBtnLoader, strSVizei2, false);
                return;
            }
            final Handler handler = new Handler(Looper.getMainLooper());
            Runnable runnable = OhhnIqrf.gmzPK;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            OhhnIqrf.gmzPK = null;
            oFBLnx7(shareBtn, shareBtnLoader);
            final AppCompatActivity appCompatActivity2 = appCompatActivity;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r10 = new Runnable() { // from class: net.one97.paytm.vipcashback.pps.utils.Ctz0A
                @Override // java.lang.Runnable
                public final void run() {
                    OhhnIqrf.MY3jR.fk0tr(booleanRef, objectRef, shareBtnLoader, appCompatActivity2, card, view2, shareBtn, strSVizei2, handler, strSVizei);
                }
            };
            objectRef.element = r10;
            OhhnIqrf.gmzPK = (Runnable) r10;
            T t10 = objectRef.element;
            Intrinsics.checkNotNull(t10);
            handler.postDelayed((Runnable) t10, iM7KrVcu);
            p662vm.XbU7b.vo5p9AUA.oyaOvpOs(appCompatActivity2, strRrOpSI, "", "CASHBACK", "scratchcard", new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.PNhZ1c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OhhnIqrf.MY3jR.z3luKc(booleanRef, objectRef, shareBtnLoader, appCompatActivity2, card, view2, shareBtn, strSVizei2, handler, strSVizei, (String) obj);
                }
            });
        }

        public final void gOqrBax(View view, ScratchCardData scratchCardData) {
            String str = scratchCardData.originalRedeemptionType;
            if (str != null) {
                if (!Intrinsics.areEqual(str, "PROGRAMMATIC")) {
                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                    if (!Intrinsics.areEqual(str, mY3jR.zDWsfFRp()) && !Intrinsics.areEqual(str, mY3jR.ivfTYNl()) && !Intrinsics.areEqual(str, "MGV") && !Intrinsics.areEqual(str, "SUPERCASH_GAME")) {
                        if (!Intrinsics.areEqual(str, "GOLDCOINS")) {
                            ((ImageView) view.findViewById(Mp.W7Cnq5.v4_after_bg_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), Mp.XbU7b.sc_combine_bg_image));
                            return;
                        } else {
                            ((ImageView) view.findViewById(Mp.W7Cnq5.v4_after_bg_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), Mp.XbU7b.sc_gold_bg_image));
                            ((AppCompatImageView) view.findViewById(Mp.W7Cnq5.iv_cashback_coins_img)).setVisibility(4);
                            return;
                        }
                    }
                }
                ((ImageView) view.findViewById(Mp.W7Cnq5.v4_after_bg_image)).setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(view.getContext(), Mp.XbU7b.sc_background));
            }
        }

        /* JADX WARN: Code duplicated, block: B:144:0x03a6  */
        /* JADX WARN: Multi-variable type inference failed */
        public final void gbFHS2(final Context context, final ScratchCardData scratchCardData, final View view, final String str, final boolean z10, Function1 function1) {
            int i10;
            String str2;
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4_scratch_card_cashback_coins_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_collectible_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_blnt)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_deal_layout)).setVisibility(0);
            gOqrBax(view, scratchCardData);
            int i11 = Mp.W7Cnq5.v4DealViewDetailsButton;
            final AppCompatButton appCompatButton = (AppCompatButton) view.findViewById(i11);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).aXYSYCVY(), scratchCardData.mThumbnail, null, 2, null);
            int i12 = Mp.W7Cnq5.v4DealBrandIcon;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, (ImageView) view.findViewById(i12), null, 2, null);
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jROsx7Pl0E = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).aXYSYCVY().aB0u11(Integer.valueOf(Mp.LNd998w.white)), scratchCardData.dealsBgImageUrl, null, 2, null).osx7Pl0E();
            int i13 = Mp.W7Cnq5.v4DealImage;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROsx7Pl0E, (ImageView) view.findViewById(i13), null, 2, null);
            if (Intrinsics.areEqual("PROGRAMMATIC", str)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).aXYSYCVY(), scratchCardData.mThumbnail, null, 2, null).oZ7qYn(), (ImageView) view.findViewById(i12), null, 2, null);
                TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.v4CriteoDiscountedPrice);
                if (textView != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView, scratchCardData.salePrice);
                }
                TextView textView2 = (TextView) view.findViewById(Mp.W7Cnq5.v4CriteoOriginalPrice);
                if (textView2 != null) {
                    textView2.setPaintFlags(textView2.getPaintFlags() | 16);
                    CommonMethods.eszJ2B0a.pfHToxF(textView2, scratchCardData.price);
                }
                TextView textView3 = (TextView) view.findViewById(Mp.W7Cnq5.v4CriteoDiscountedPercentage);
                if (textView3 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView3, scratchCardData.discount);
                }
                TextView textView4 = (TextView) view.findViewById(Mp.W7Cnq5.v4CriteoExpiringText);
                if (textView4 != null) {
                    String str3 = scratchCardData.validUpto;
                    if (str3 == null || StringsKt.isBlank(str3)) {
                        textView4.setVisibility(4);
                    } else {
                        View viewFindViewById = view.findViewById(Mp.W7Cnq5.v4CriteoExpiringTvBackgroundOnly);
                        if (viewFindViewById != null) {
                            CommonMethods.Companion.gGesuy64(CommonMethods.eszJ2B0a, viewFindViewById, Integer.valueOf(Mp.LNd998w.color_99000000), null, null, 0.0f, 0.0f, p497q7.LNd998w.osx7Pl0E(20), p497q7.LNd998w.osx7Pl0E(20), 30, null);
                        }
                        textView4.setVisibility(0);
                        String str4 = scratchCardData.validUpto;
                        if (str4 == null) {
                            str4 = "";
                        }
                        textView4.setText(str4 + " ⏳");
                    }
                }
                TextView textView5 = (TextView) view.findViewById(Mp.W7Cnq5.v4DealBrand);
                if (textView5 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView5, scratchCardData.dealBrand);
                }
                TextView textView6 = (TextView) view.findViewById(Mp.W7Cnq5.v4DealBrandDescription);
                if (textView6 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView6, scratchCardData.dealValue);
                }
                ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(i13);
                if (shapeableImageView != null && (str2 = scratchCardData.bg_color_code) != null && !StringsKt.isBlank(str2)) {
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    String str5 = scratchCardData.bg_color_code;
                    if (str5 == null) {
                        str5 = "";
                    }
                    shapeableImageView.setBackgroundColor(commonUtility.wtGiK9b(str5, "#FFFFFF"));
                }
                String str6 = scratchCardData.dealIconLabel;
                if (str6 != null && !StringsKt.isBlank(str6)) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), scratchCardData.dealIconLabel, null, 2, null), (ImageView) view.findViewById(Mp.W7Cnq5.v4CriteoSponsoredText), null, 2, null);
                }
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.pps.utils.FtRxP0tp
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        OhhnIqrf.MY3jR.supclA(scratchCardData, view, z10, view2);
                    }
                };
                AppCompatButton appCompatButton2 = (AppCompatButton) view.findViewById(i11);
                if (appCompatButton2 != null) {
                    appCompatButton2.setOnClickListener(onClickListener);
                }
                TextView textView7 = (TextView) view.findViewById(Mp.W7Cnq5.v4CriteoViewDetailText);
                if (textView7 != null) {
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    String str7 = scratchCardData.redemptionCtaText;
                    companion.pfHToxF(textView7, str7 != null ? StringsKt.take(str7, 18) : null);
                    textView7.setTextColor(CommonUtility.eszJ2B0a.wtGiK9b("#FFFFFF", "#FFFFFF"));
                    textView7.setOnClickListener(onClickListener);
                }
                if (!scratchCardData.isCriteoViewedApiCalled) {
                    scratchCardData.isCriteoViewedApiCalled = true;
                    p662vm.XbU7b.vo5p9AUA.mnnFu(view.getContext(), "cashback_offers", "criteo_view_beacon_triggered", jdF33N(scratchCardData, "initiated"), "/cashback-landing", "cashback");
                    Context context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    rtsRj(context3, CommonUtility.eszJ2B0a.uTIfLNK0(scratchCardData.onClickBeacon), null, new Zp.MY3jR(), new Function1() { // from class: net.one97.paytm.vipcashback.pps.utils.VaiTyLF
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OhhnIqrf.MY3jR.e13FQ6(view, scratchCardData, (IJRPaytmDataModel) obj);
                        }
                    }, new Function2() { // from class: net.one97.paytm.vipcashback.pps.utils.ROakya
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OhhnIqrf.MY3jR.ajI4U(view, scratchCardData, (NetworkCustomError) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context4);
                String str8 = scratchCardData.redemptionCtaIconUrl;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, str8 != null ? str8 : "", null, 2, null).oZ7qYn(), (ImageView) view.findViewById(Mp.W7Cnq5.v4CriteoViewDetailImage), null, 2, null);
                return;
            }
            if (Intrinsics.areEqual("pro_tip", str)) {
                i10 = 8;
                view.findViewById(Mp.W7Cnq5.v4DealImageContainer).setVisibility(8);
            } else {
                i10 = 8;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.v4DealBrand);
            appCompatTextView.setText(scratchCardData.dealBrand);
            if (Intrinsics.areEqual("pro_tip", str)) {
                appCompatTextView.setVisibility(i10);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.v4DealBrandDescription);
            appCompatTextView2.setMaxLines(context instanceof V4ScratchCardCarouselActivity ? 3 : 2);
            appCompatTextView2.setText(scratchCardData.dealValue);
            if (Intrinsics.areEqual("pro_tip", str)) {
                appCompatTextView2.setVisibility(8);
            }
            if (Intrinsics.areEqual("pro_tip", str)) {
                TextView textView8 = (TextView) view.findViewById(Mp.W7Cnq5.proTipDescription);
                if (textView8 != null) {
                    textView8.setText(scratchCardData.dealValue);
                }
                TextView textView9 = (TextView) view.findViewById(Mp.W7Cnq5.proTipBrand);
                if (textView9 != null) {
                    String str9 = scratchCardData.dealBrand;
                    textView9.setText((str9 == null || str9.length() == 0) ? textView9.getContext().getString(Mp.HicDZW.did_you_know_protip) : scratchCardData.dealBrand);
                    OhhnIqrf.njNibPNp.c1pvtY(textView9);
                }
                ImageView imageView = (ImageView) view.findViewById(Mp.W7Cnq5.proTipImage);
                String str10 = scratchCardData.mThumbnail;
                if (str10 == null) {
                    str10 = "";
                }
                if (str10.length() == 0) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), Integer.valueOf(Mp.XbU7b.pro_tip_default), null, 2, null), imageView, null, 2, null);
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), scratchCardData.mThumbnail, null, 2, null), imageView, null, 2, null);
                }
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if ("MGV".equals(str)) {
                objectRef.element = "gift_voucher_CTA_clicked";
            } else if ("SUPERCASH_GAME".equals(str)) {
                objectRef.element = "supercash_game_CTA_clicked";
            } else {
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR2 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (mY3jR2.zDWsfFRp().equals(str)) {
                    objectRef.element = "cross_promo_CTA_clicked";
                } else if (StringsKt.equals(mY3jR2.ivfTYNl(), str, true)) {
                    objectRef.element = (scratchCardData.childItem == null && scratchCardData.childScratchCardDataItem == null) ? "deal_View_Details_clicked" : "ads_deal_CTA_clicked";
                }
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -309623799) {
                if (iHashCode != 76284) {
                    if (iHashCode == 168505475 && str.equals("SUPERCASH_GAME")) {
                        String str11 = scratchCardData.redemptionCTA;
                        appCompatButton.setText(str11 != null ? str11 : "");
                    } else {
                        appCompatButton.setText(context.getString(Mp.HicDZW.v4_deal_button));
                    }
                } else if (str.equals("MGV")) {
                    appCompatButton.setText(context.getString(Mp.HicDZW.v4_mgv_button));
                } else {
                    appCompatButton.setText(context.getString(Mp.HicDZW.v4_deal_button));
                }
            } else if (str.equals("pro_tip")) {
                String str12 = scratchCardData.redemptionCTA;
                appCompatButton.setText(str12 != null ? str12 : "");
            } else {
                appCompatButton.setText(context.getString(Mp.HicDZW.v4_deal_button));
            }
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.pps.utils.CPitRVD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OhhnIqrf.MY3jR.yRhi0ouT(appCompatButton, objectRef, scratchCardData, context, str, view2);
                }
            });
            if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                return;
            }
            asrpyB(scratchCardData, true);
            if (Intrinsics.areEqual(str, "SUPERCASH_GAME") || Intrinsics.areEqual(str, "pro_tip")) {
                return;
            }
            CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
            int i14 = Integer.parseInt(commonUtility2.aNB31q());
            int i15 = i14 + 1;
            Zp.AAnYcst aAnYcst = new Zp.AAnYcst(scratchCardData.originalRedeemptionType, Integer.valueOf(i14), Integer.valueOf(i15), Boolean.TRUE, scratchCardData);
            if (function1 != null) {
                function1.invoke(aAnYcst);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i15);
            commonUtility2.aB0u11(sb2.toString());
        }

        public final void hOK23P5(ScratchCardData scratchCardData, Context context, boolean z10) {
            if (StringsKt.equals(scratchCardData.redemptionType, "COLLECTIBLE", true)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("");
                arrayList.add("");
                String str = scratchCardData.groupId;
                if (str != null && !StringsKt.isBlank(str)) {
                    arrayList.add(scratchCardData.groupId);
                }
                p662vm.XbU7b.vo5p9AUA.mnnFu(context, "cashback_offers", "collectible_cta_clicked", arrayList, context instanceof V4ScratchCardCarouselActivity ? "new_mt_post_txn_screen_sdk_carousel" : "new_mt_post_txn_screen_sdk", "cashback");
            }
        }

        public final void htsFy(Context context, ScratchCardData scratchCardData, View view, String str, Function1 function1) {
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_blnt)).setVisibility(0);
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.winTextForBlntMergeCard);
            textView.setText(context.getString(Mp.HicDZW.v4_no_gold_coin_this_time));
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.cashback_color_ffffff));
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Intrinsics.checkNotNull(textView);
            companion.jwHWK(textView, Mp.XbU7b.blnt_logo, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(4));
            gOqrBax(view, scratchCardData);
        }

        public final void iQPti(LottieAnimationView lottieAnimationView) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.playAnimation();
        }

        public final void jAM6dcNA(Context context, String str, ScratchCardData scratchCardData, boolean z10) {
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            hOK23P5(scratchCardData, context, z10);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context, str);
        }

        public final void jNLC3lHE(AppCompatActivity appCompatActivity, String str, Uri uri) {
            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            if (lx1jI.osx7Pl0E("com.whatsapp", appCompatActivity)) {
                lx1jI.c1pvtY(str, appCompatActivity, uri);
            } else if (uri != null) {
                lx1jI.yxejkub(str, appCompatActivity, uri);
            } else {
                lx1jI.uYRSwDm(str, appCompatActivity);
            }
        }

        public final ArrayList jdF33N(ScratchCardData mCardInfo, String firstLabel) {
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            Intrinsics.checkNotNullParameter(firstLabel, "firstLabel");
            ArrayList arrayList = new ArrayList();
            arrayList.add(firstLabel);
            String str = mCardInfo.dealId;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
            String str2 = mCardInfo.gratification_id;
            if (str2 == null) {
                str2 = "";
            }
            arrayList.add(str2);
            String str3 = mCardInfo.dealValue;
            if (str3 == null) {
                str3 = "";
            }
            arrayList.add(str3);
            String str4 = mCardInfo.campaignId;
            if (str4 == null) {
                str4 = "";
            }
            arrayList.add(str4);
            String str5 = mCardInfo.originalRedeemptionType;
            arrayList.add(str5 != null ? str5 : "");
            return arrayList;
        }

        public final void kOOHmYh(AppCompatActivity appCompatActivity, String str, String str2) {
            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            if (lx1jI.osx7Pl0E("com.whatsapp", appCompatActivity)) {
                lx1jI.sMxPLer(str, appCompatActivity, str2);
            } else {
                lx1jI.mTWLV(str, appCompatActivity, str2);
            }
        }

        public final String m7KrVcu(AppCompatActivity appCompatActivity) {
            int i10 = C2107MY3jR.eszJ2B0a[fIz14cTt().ordinal()];
            if (i10 == 1) {
                return "os_share_sheet";
            }
            if (i10 == 2 || i10 == 3) {
                return net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.osx7Pl0E("com.whatsapp", appCompatActivity) ? "whatsapp" : "whatsapp_fallback";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final void myMyVU(View frontView, View backView, long j10, Function0 function0) {
            Intrinsics.checkNotNullParameter(frontView, "frontView");
            Intrinsics.checkNotNullParameter(backView, "backView");
            bzHsCEa(frontView, backView);
            double d10 = j10;
            long j11 = (long) (0.45d * d10);
            long j12 = (long) (d10 * 0.1d);
            AnimatorSet animatorSetSMxPLer = sMxPLer(frontView, j11);
            AnimatorSet animatorSetEImdmIyv = eImdmIyv(backView, j11);
            animatorSetSMxPLer.addListener(new N1vNRFSd(frontView, backView, j12, animatorSetEImdmIyv));
            animatorSetEImdmIyv.addListener(new XbU7b(function0));
            animatorSetSMxPLer.start();
        }

        public final void n84TFkA9(Context context, ScratchCardData scratchCardData, View view, String str, Function1 function1) {
            MY3jR mY3jR;
            Integer intOrNull;
            Integer intOrNull2;
            int iIntValue = 0;
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4_scratch_card_cashback_coins_layout)).setVisibility(0);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_collectible_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_deal_layout)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.v4scratch_card_blnt)).setVisibility(8);
            gOqrBax(view, scratchCardData);
            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.iv_cashback_coins_img);
            int i10 = Mp.W7Cnq5.tv_you_won;
            TextView textView = (TextView) view.findViewById(i10);
            TextView textView2 = (TextView) view.findViewById(Mp.W7Cnq5.tv_cashback_rewards);
            TextView textView3 = (TextView) view.findViewById(Mp.W7Cnq5.tv_cashback_type_label);
            TextView textView4 = (TextView) view.findViewById(Mp.W7Cnq5.winTextForMergeCard);
            if (Intrinsics.areEqual(str, "COINS")) {
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), Mp.XbU7b.sc_coins));
                textView.setText(context.getString(Mp.HicDZW.v4_cb_you_won));
                String str2 = scratchCardData.mCashBackAmount;
                if (str2 == null) {
                    str2 = "";
                }
                textView2.setText(str2);
                String str3 = scratchCardData.mCashBackAmount;
                if (str3 != null && (intOrNull2 = StringsKt.toIntOrNull(str3)) != null) {
                    iIntValue = intOrNull2.intValue();
                }
                textView3.setText(iIntValue > 1 ? context.getString(Mp.HicDZW.v2_cashback_points) : context.getString(Mp.HicDZW.v3_cashback_point));
                String string = context.getString(Mp.HicDZW.v4_merge_cashback_you_won);
                String str4 = scratchCardData.mCashBackAmount;
                if (str4 == null) {
                    str4 = "";
                }
                CharSequence text = textView3.getText();
                if (text == null) {
                    text = "";
                }
                textView4.setText(string + str4 + " " + ((Object) text));
                if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                    String mCashBackAmount = scratchCardData.mCashBackAmount;
                    Intrinsics.checkNotNullExpressionValue(mCashBackAmount, "mCashBackAmount");
                    rCZ0V(context, str, mCashBackAmount, scratchCardData, function1);
                }
            } else {
                if (!Intrinsics.areEqual(str, "GOLDCOINS")) {
                    appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), Mp.XbU7b.sc_cashback));
                    textView.setText(context.getString(Mp.HicDZW.v4_cb_you_won));
                    int i11 = Mp.HicDZW.rupee_symbol;
                    textView2.setText(context.getString(i11) + scratchCardData.mCashBackAmount);
                    String str5 = scratchCardData.frontEndRedemptionType;
                    if (str5 == null) {
                        str5 = "";
                    }
                    textView3.setText(str5);
                    String string2 = context.getString(Mp.HicDZW.v4_merge_cashback_you_won);
                    String string3 = context.getString(i11);
                    String str6 = scratchCardData.mCashBackAmount;
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = scratchCardData.frontEndRedemptionType;
                    if (str7 == null) {
                        str7 = "";
                    }
                    textView4.setText(string2 + string3 + str6 + " " + str7);
                    if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                        String mCashBackAmount2 = scratchCardData.mCashBackAmount;
                        Intrinsics.checkNotNullExpressionValue(mCashBackAmount2, "mCashBackAmount");
                        mY3jR = this;
                        mY3jR.rCZ0V(context, str, mCashBackAmount2, scratchCardData, function1);
                    }
                    mY3jR.yxejkub(context, view, scratchCardData);
                }
                appCompatImageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), Mp.XbU7b.sc_gold_coin));
                textView.setText(context.getString(Mp.HicDZW.v4_cb_you_won));
                String str8 = scratchCardData.mCashBackAmount;
                if (str8 == null) {
                    str8 = "";
                }
                textView2.setText(str8);
                String str9 = scratchCardData.mCashBackAmount;
                textView3.setText(((str9 == null || (intOrNull = StringsKt.toIntOrNull(str9)) == null) ? 0 : intOrNull.intValue()) > 1 ? context.getString(Mp.HicDZW.cb_gold_coins) : context.getString(Mp.HicDZW.cb_gold_coin));
                String string4 = context.getString(Mp.HicDZW.v4_merge_cashback_you_won);
                String str10 = scratchCardData.mCashBackAmount;
                if (str10 == null) {
                    str10 = "";
                }
                CharSequence text2 = textView3.getText();
                if (text2 == null) {
                    text2 = "";
                }
                textView4.setText(string4 + str10 + " " + ((Object) text2));
                textView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatImageView.getContext(), Mp.LNd998w.color_222222));
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Intrinsics.checkNotNull(textView4);
                companion.jwHWK(textView4, Mp.XbU7b.cashback_ic_goldcoins, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(4));
                if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                    String mCashBackAmount3 = scratchCardData.mCashBackAmount;
                    Intrinsics.checkNotNullExpressionValue(mCashBackAmount3, "mCashBackAmount");
                    rCZ0V(context, str, mCashBackAmount3, scratchCardData, function1);
                }
                String str11 = scratchCardData.headerStrip;
                if (!(str11 == null || StringsKt.isBlank(str11))) {
                    TextView textView5 = (TextView) view.findViewById(Mp.W7Cnq5.tvBoostText);
                    textView5.setText(scratchCardData.headerStrip);
                    textView5.setVisibility(0);
                    textView5.setBackground(new Bv3FS(Color.parseColor("#432800"), Color.parseColor("#99432800"), 0.0f, 0.0f, 0.0f, null, 60, null));
                    textView5.setPadding(40, 12, 40, 16);
                }
                String str12 = scratchCardData.earnedForText;
                if (!(str12 == null || StringsKt.isBlank(str12)) && Tp.N1vNRFSd.eszJ2B0a.hdY4U1I()) {
                    TextView textView6 = (TextView) view.findViewById(Mp.W7Cnq5.tvEarnedFor);
                    View viewFindViewById = view.findViewById(Mp.W7Cnq5.cashbackSeparator);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    textView6.setVisibility(0);
                    textView6.setText(scratchCardData.earnedForText);
                    ViewGroup.LayoutParams layoutParams = view.findViewById(i10).getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = p497q7.LNd998w.osx7Pl0E(80);
                    }
                    view.requestLayout();
                }
            }
            mY3jR = this;
            mY3jR.yxejkub(context, view, scratchCardData);
        }

        public final ArrayList nyeBEo(ScratchCardData scratchCardData, boolean z10) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(scratchCardData.dealBrand);
            String str = scratchCardData.dealId;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
            arrayList.add(scratchCardData.dealValue);
            if (z10) {
                if (scratchCardData.childItem == null && scratchCardData.childScratchCardDataItem == null) {
                    arrayList.add("standalone");
                } else {
                    arrayList.add("merged");
                }
                arrayList.add(scratchCardData.type);
                if (scratchCardData.showExpiryTimer) {
                    arrayList.add("flashdeal");
                } else {
                    arrayList.add("");
                }
                arrayList.add("");
                arrayList.add("");
                String str2 = scratchCardData.voucher_brand_description;
                arrayList.add(str2 != null ? str2 : "");
            }
            return arrayList;
        }

        public final void oFBLnx7(View view, LottieAnimationView lottieAnimationView) {
            view.setEnabled(false);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.tvGoldCoinShareCta);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.ivGoldCoinShareCtaIcon);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            iQPti(lottieAnimationView);
        }

        public final boolean oqgjooY(ScratchCardData card) {
            Intrinsics.checkNotNullParameter(card, "card");
            return CommonMethods.eszJ2B0a.rD35B(card);
        }

        public final Uri oyaOvpOs(Context context, View anchorView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            View viewETQUrp = eTQUrp(anchorView);
            Uri uriRjljd6i = null;
            if (viewETQUrp == null) {
                return null;
            }
            int i10 = Mp.W7Cnq5.btnGoldCoinShareCta;
            View viewFindViewById = viewETQUrp.findViewById(i10);
            if (viewFindViewById == null) {
                viewFindViewById = anchorView.findViewById(i10);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            }
            int i11 = Mp.W7Cnq5.goldCoinShareBtnLoader;
            View viewFindViewById2 = viewETQUrp.findViewById(i11);
            if (viewFindViewById2 == null) {
                viewFindViewById2 = anchorView.findViewById(i11);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            }
            int visibility = viewFindViewById.getVisibility();
            int visibility2 = viewFindViewById2.getVisibility();
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            try {
                if (viewETQUrp.isLaidOut() && viewETQUrp.getWidth() != 0 && viewETQUrp.getHeight() != 0) {
                    uriRjljd6i = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.rjljd6i(androidx.core.view.FtRxP0tp.drawToBitmap(viewETQUrp, Bitmap.Config.ARGB_8888), context);
                }
                return uriRjljd6i;
            } catch (Exception unused) {
                return null;
            } finally {
                viewFindViewById.setVisibility(visibility);
                viewFindViewById2.setVisibility(visibility2);
            }
        }

        public final void pGHyP(LottieAnimationView lottieAnimationView) {
            zgyCN88q(lottieAnimationView);
        }

        public final void rCZ0V(Context context, String str, String str2, ScratchCardData scratchCardData, Function1 function1) {
            Exception exc;
            int i10;
            int i11;
            int i12;
            int i13 = 0;
            try {
                if (Intrinsics.areEqual(str, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl())) {
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    i13 = (int) Float.parseFloat(commonUtility.aNB31q());
                    i10 = i13 + 1;
                    try {
                        scratchCardData.endCashbackAmount = String.valueOf(i10);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i10);
                        commonUtility.aB0u11(sb2.toString());
                    } catch (Exception e10) {
                        exc = e10;
                        net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("V4PostTxnUtil", "parseCashbackAmount: failed to parse end cashback amount", exc);
                    }
                } else {
                    try {
                        if (Intrinsics.areEqual(str, "COINS")) {
                            CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                            i11 = (int) Float.parseFloat(commonUtility2.eImdmIyv());
                            i12 = Integer.parseInt(str2) + i11;
                            scratchCardData.endCashbackAmount = String.valueOf(i12);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(i12);
                            commonUtility2.yRhi0ouT(sb3.toString());
                        } else if (Intrinsics.areEqual(str, "GOLDCOINS")) {
                            CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
                            i11 = (int) Float.parseFloat(commonUtility3.z3luKc());
                            i12 = Integer.parseInt(str2) + i11;
                            scratchCardData.endCashbackAmount = String.valueOf(i12);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(i12);
                            commonUtility3.asrpyB(sb4.toString());
                        } else {
                            CommonUtility commonUtility4 = CommonUtility.eszJ2B0a;
                            i11 = (int) Float.parseFloat(commonUtility4.nyeBEo());
                            i12 = Integer.parseInt(str2) + i11;
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(i12);
                            commonUtility4.pGHyP(sb5.toString());
                            scratchCardData.endCashbackAmount = String.valueOf(i12);
                        }
                        int i14 = i11;
                        i10 = i12;
                        i13 = i14;
                    } catch (Exception e11) {
                        exc = e11;
                        i10 = i13;
                        i13 = i10;
                        net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("V4PostTxnUtil", "parseCashbackAmount: failed to parse end cashback amount", exc);
                    }
                }
            } catch (Exception e12) {
                exc = e12;
                i10 = 0;
            }
            Zp.AAnYcst aAnYcst = new Zp.AAnYcst(str, Integer.valueOf(i13), Integer.valueOf(i10), Boolean.TRUE, scratchCardData);
            asrpyB(scratchCardData, true);
            if (function1 != null) {
                function1.invoke(aAnYcst);
            }
        }

        public final String rJCQt16(GoldCoinShareConfig goldCoinShareConfig, ScratchCardData scratchCardData, String str) {
            String str2 = scratchCardData.mCashBackAmount;
            if (str2 == null) {
                str2 = "";
            }
            return StringsKt.equals("GOLDCOINS", scratchCardData.originalRedeemptionType, true) ? goldCoinShareConfig.buildGoldCoinShareMessage(str2, str) : goldCoinShareConfig.buildCashbackShareMessage(str2, str);
        }

        public final void rrOpSI(View view, LottieAnimationView lottieAnimationView, String str, boolean z10) {
            if (z10) {
                ceTXybVl(view, lottieAnimationView, str);
            } else {
                view.setEnabled(true);
            }
        }

        public final void rtsRj(Context context, String url, String str, IJRPaytmDataModel model, Function1 function1, Function2 function2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(model, "model");
            WeakReference weakReference = context instanceof Activity ? new WeakReference(context) : null;
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
            try {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(url).setRequestHeaders(companion.gOqrBax()).setModel(model).setScreenName("Silent Api call").setRequestBody(str).setPaytmCommonApiListener(new LNd998w(qLaNltKDEszJ2B0a, weakReference, function1, function2)).build();
                if (cJRCommonNetworkCallBuild != null) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                }
            } catch (Exception unused) {
            }
        }

        public final AnimatorSet sMxPLer(View view, long j10) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationY", 0.0f, 90.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.2f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.95f);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator(1.2f));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.95f);
            objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator(1.2f));
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.3f);
            objectAnimatorOfFloat4.setInterpolator(new AccelerateInterpolator(1.5f));
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "translationZ", 0.0f, 8.0f);
            objectAnimatorOfFloat5.setInterpolator(new AccelerateInterpolator(1.2f));
            animatorSet.setDuration(j10);
            List listMutableListOf = CollectionsKt.mutableListOf(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            listMutableListOf.add(objectAnimatorOfFloat5);
            animatorSet.playTogether(listMutableListOf);
            return animatorSet;
        }

        public final String sVizei(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String ctaText = GoldCoinShareConfigStore.INSTANCE.resolve().getCtaText();
            if (StringsKt.isBlank(ctaText)) {
                ctaText = null;
            }
            if (ctaText != null) {
                return ctaText;
            }
            String string = context.getString(Mp.HicDZW.v4_share_your_lucky_win);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x00bd  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, android.view.View, java.lang.Object] */
        public final void uYRSwDm(Context mContext, View view, ScratchCardData mCardInfo, Function1 function1, boolean z10) {
            String bonusRewardCard;
            View view2;
            ShapeableImageView shapeableImageView;
            int i10 = 1;
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            ViewGroup viewGroup = (ViewGroup) view.findViewById(Mp.W7Cnq5.root_v4_scratch_card_item);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? element = LayoutInflater.from(mContext).inflate(Mp.GU39Hcg.v4_scratch_card, (ViewGroup) null, false);
            objectRef.element = element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            String originalRedeemptionType = mCardInfo.originalRedeemptionType;
            Intrinsics.checkNotNullExpressionValue(originalRedeemptionType, "originalRedeemptionType");
            gbFHS2(mContext, mCardInfo, element, originalRedeemptionType, z10, function1);
            net.one97.paytm.vipcashback.utils.IJQvNt iJQvNt = net.one97.paytm.vipcashback.utils.IJQvNt.eszJ2B0a;
            T element2 = objectRef.element;
            Intrinsics.checkNotNullExpressionValue(element2, "element");
            iJQvNt.rCZ0V((View) element2, mCardInfo);
            viewGroup.addView((View) objectRef.element);
            if (mCardInfo.childScratchCardDataItem != null) {
                ViewGroup.LayoutParams layoutParams = ((Button) ((View) objectRef.element).findViewById(Mp.W7Cnq5.v4DealViewDetailsButton)).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).bottomMargin = p497q7.LNd998w.osx7Pl0E(43);
            }
            ImageView imageView = new ImageView(mContext);
            imageView.setLayoutParams(new ConstraintLayout.LayoutParams(p497q7.LNd998w.osx7Pl0E(268), p497q7.LNd998w.osx7Pl0E(416)));
            imageView.setAdjustViewBounds(true);
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
            imageView.setScaleType(scaleType);
            imageView.setImportantForAccessibility(2);
            if (Intrinsics.areEqual("pro_tip", mCardInfo.redemptionType)) {
                String str = mCardInfo.type;
                if (str == null) {
                    str = "";
                }
                if (StringsKt.equals("SUPERCASH", str, true)) {
                    bonusRewardCard = "https://webappsstatic.paytm.com/growth/assets/cb/sc_pps/goldBonusReward.webp";
                } else {
                    bonusRewardCard = CommonMethods.eszJ2B0a.oFBLnx7().getBonusRewardCard();
                }
            } else {
                bonusRewardCard = CommonMethods.eszJ2B0a.oFBLnx7().getBonusRewardCard();
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(mContext), bonusRewardCard, null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), imageView, null, 2, null);
            viewGroup.addView(imageView);
            if ((mContext instanceof V4ScratchCardCarouselActivity) && (view2 = (View) objectRef.element) != null && (shapeableImageView = (ShapeableImageView) view2.findViewById(Mp.W7Cnq5.v4_after_bg_image)) != null) {
                q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().rJCQt16(0, p497q7.LNd998w.osx7Pl0E(18)).uTIfLNK0();
                Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
                shapeableImageView.setShapeAppearanceModel(sFMiYaUTIfLNK0);
                ViewGroup.LayoutParams layoutParams2 = shapeableImageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                if (layoutParams3 != null) {
                    layoutParams3.height = p497q7.LNd998w.osx7Pl0E(383);
                }
                shapeableImageView.setAdjustViewBounds(true);
                shapeableImageView.setScaleType(scaleType);
            }
            int i11 = 278;
            ((View) objectRef.element).setTranslationY(p497q7.LNd998w.osx7Pl0E(278));
            imageView.setTranslationY(p497q7.LNd998w.osx7Pl0E(278));
            ((ImageView) view.findViewById(Mp.W7Cnq5.iv_cashback_coins_img)).setVisibility(8);
            List listListOf = CollectionsKt.listOf((Object[]) new View[]{(TextView) view.findViewById(Mp.W7Cnq5.tv_you_won), (TextView) view.findViewById(Mp.W7Cnq5.tv_cashback_rewards), (TextView) view.findViewById(Mp.W7Cnq5.tv_cashback_type_label), view.findViewById(Mp.W7Cnq5.tvEarnedFor), view.findViewById(Mp.W7Cnq5.cashbackSeparator)});
            int i12 = Mp.W7Cnq5.winTextForMergeCard;
            TextView textView = (TextView) view.findViewById(i12);
            float f10 = 0.0f;
            textView.setAlpha(0.0f);
            textView.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view.findViewById(i12), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(3500L);
            List list = listListOf;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (true) {
                float f11 = f10;
                if (!it2.hasNext()) {
                    int i13 = i11;
                    int i14 = i10;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    AnimatorSet[] animatorSetArr = (AnimatorSet[]) arrayList.toArray(new AnimatorSet[0]);
                    animatorSet2.playTogether((Animator[]) Arrays.copyOf(animatorSetArr, animatorSetArr.length));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    T t10 = objectRef.element;
                    float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(i13);
                    float fOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(35);
                    float[] fArr = new float[2];
                    fArr[0] = fOsx7Pl0E;
                    fArr[i14] = fOsx7Pl0E2;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(t10, "translationY", fArr);
                    float fOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(i13);
                    float fOsx7Pl0E4 = p497q7.LNd998w.osx7Pl0E(35);
                    float[] fArr2 = new float[2];
                    fArr2[0] = fOsx7Pl0E3;
                    fArr2[i14] = fOsx7Pl0E4;
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "translationY", fArr2);
                    Animator[] animatorArr = new Animator[2];
                    animatorArr[0] = objectAnimatorOfFloat2;
                    animatorArr[i14] = objectAnimatorOfFloat3;
                    animatorSet3.playTogether(animatorArr);
                    animatorSet3.setDuration(100L);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i14);
                    valueAnimatorOfInt.setDuration(100L);
                    valueAnimatorOfInt.addListener(new AAnYcst(view, imageView, objectRef, mCardInfo, function1));
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, i14);
                    valueAnimatorOfInt2.addListener(new RFQ3AA8(view));
                    animatorSet.play(animatorSet2).after(450L);
                    animatorSet.play(valueAnimatorOfInt2).after(animatorSet2).after(350L);
                    animatorSet.play(animatorSet3).after(100L);
                    animatorSet.play(valueAnimatorOfInt).after(1200L);
                    animatorSet.play(objectAnimatorOfFloat);
                    animatorSet.start();
                    return;
                }
                View view3 = (View) it2.next();
                int i15 = i11;
                float f12 = -p497q7.LNd998w.osx7Pl0E(20);
                int i16 = i10;
                float[] fArr3 = new float[2];
                fArr3[0] = f11;
                fArr3[i16] = f12;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "translationY", fArr3);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet4 = new AnimatorSet();
                Animator[] animatorArr2 = new Animator[2];
                animatorArr2[0] = objectAnimatorOfFloat4;
                animatorArr2[i16] = objectAnimatorOfFloat5;
                animatorSet4.playTogether(animatorArr2);
                animatorSet4.setDuration(450L);
                arrayList.add(animatorSet4);
                f10 = f11;
                i11 = i15;
                i10 = i16;
            }
        }

        public final void wZvYQ(AppCompatActivity appCompatActivity, String str, View view) {
            Uri uriOyaOvpOs = oyaOvpOs(appCompatActivity, view);
            int i10 = C2107MY3jR.eszJ2B0a[fIz14cTt().ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                jNLC3lHE(appCompatActivity, str, uriOyaOvpOs);
                return;
            }
            if (uriOyaOvpOs != null) {
                net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.yxejkub(str, appCompatActivity, uriOyaOvpOs);
            } else {
                net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.uYRSwDm(str, appCompatActivity);
            }
        }

        public final void ydGaB1bU(View topView) {
            Intrinsics.checkNotNullParameter(topView, "topView");
            AppCompatImageView appCompatImageView = (AppCompatImageView) topView.findViewById(Mp.W7Cnq5.v4_after_bg_image);
            if (appCompatImageView != null) {
                appCompatImageView.animate().scaleX(1.05f).scaleY(1.03f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            }
        }

        public final void yiLiUsMh(AppCompatActivity appCompatActivity, ScratchCardData scratchCardData) {
            String str = StringsKt.equals("GOLDCOINS", scratchCardData.originalRedeemptionType, true) ? "Goldcoin" : "Cashback";
            p662vm.XbU7b xbU7b = p662vm.XbU7b.vo5p9AUA;
            String str2 = scratchCardData.campaignId;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = scratchCardData.scratchCardId;
            xbU7b.mnnFu(appCompatActivity, "cashback_offers", "scratchcard_CTA_clicked", CollectionsKt.arrayListOf("referral", str, str2, str3 != null ? str3 : "", m7KrVcu(appCompatActivity)), aNB31q(appCompatActivity), "cashback");
        }

        public final void yxejkub(final Context context, final View view, final ScratchCardData scratchCardData) {
            final View viewFindViewById = view.findViewById(Mp.W7Cnq5.btnGoldCoinShareCta);
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.goldCoinShareBtnLoader);
            String strSVizei = sVizei(context);
            if (oqgjooY(scratchCardData)) {
                viewFindViewById.setVisibility(0);
                Intrinsics.checkNotNull(viewFindViewById);
                Intrinsics.checkNotNull(lottieAnimationView);
                ceTXybVl(viewFindViewById, lottieAnimationView, strSVizei);
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.pps.utils.FjjWA4N
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        OhhnIqrf.MY3jR.mTWLV(context, viewFindViewById, lottieAnimationView, scratchCardData, view, view2);
                    }
                });
                return;
            }
            viewFindViewById.setVisibility(8);
            viewFindViewById.setOnClickListener(null);
            Intrinsics.checkNotNull(viewFindViewById);
            Intrinsics.checkNotNull(lottieAnimationView);
            ceTXybVl(viewFindViewById, lottieAnimationView, strSVizei);
        }

        public final void zgyCN88q(LottieAnimationView lottieAnimationView) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }

        public MY3jR() {
        }
    }
}
