package net.one97.paytm.vipcashback.fragment;

import Jk.lHPv.dmEsJK;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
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
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherDetailsResponse;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.ScratchCardImagesList;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView;
import net.one97.paytm.v2.features.scratchcard.v2.GradientTextView;
import net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.pps.utils.OhhnIqrf;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Db8eU7XV {
    public static CashbackVoucherDetailsResponse aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
            public final /* synthetic */ AppCompatTextView gmzPK;
            public final /* synthetic */ AppCompatTextView njNibPNp;
            public final /* synthetic */ ScratchCardData vo5p9AUA;
            public final /* synthetic */ ImageView xINpNt2d;
            public final /* synthetic */ Context zYD7SXW6;

            public AAnYcst(AppCompatTextView appCompatTextView, ScratchCardData scratchCardData, AppCompatTextView appCompatTextView2, Context context, ImageView imageView) {
                this.njNibPNp = appCompatTextView;
                this.vo5p9AUA = scratchCardData;
                this.gmzPK = appCompatTextView2;
                this.zYD7SXW6 = context;
                this.xINpNt2d = imageView;
            }

            public static final void aXYSYCVY(Context context, ScratchCardData scratchCardData, ImageView imageView) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), scratchCardData.mThumbnail, null, 2, null), imageView, null, 2, null);
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.njNibPNp.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int lineCount = this.njNibPNp.getLineCount();
                if (this.vo5p9AUA.isCardScratched) {
                    return;
                }
                if (lineCount <= 1) {
                    this.njNibPNp.setMaxLines(1);
                    MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                    AppCompatTextView appCompatTextView = this.gmzPK;
                    Intrinsics.checkNotNull(appCompatTextView);
                    mY3jR.yiLiUsMh(appCompatTextView, 32.0f, 0.0f);
                    AppCompatTextView appCompatTextView2 = this.njNibPNp;
                    Intrinsics.checkNotNull(appCompatTextView2);
                    mY3jR.yiLiUsMh(appCompatTextView2, 0.0f, 32.0f);
                } else {
                    this.njNibPNp.setMaxLines(2);
                    MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
                    AppCompatTextView appCompatTextView3 = this.gmzPK;
                    Intrinsics.checkNotNull(appCompatTextView3);
                    mY3jR2.yiLiUsMh(appCompatTextView3, 17.0f, 0.0f);
                    AppCompatTextView appCompatTextView4 = this.njNibPNp;
                    Intrinsics.checkNotNull(appCompatTextView4);
                    mY3jR2.yiLiUsMh(appCompatTextView4, 0.0f, 17.0f);
                }
                AppCompatTextView appCompatTextView5 = this.njNibPNp;
                final Context context = this.zYD7SXW6;
                final ScratchCardData scratchCardData = this.vo5p9AUA;
                final ImageView imageView = this.xINpNt2d;
                appCompatTextView5.post(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.TPlO3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Db8eU7XV.MY3jR.AAnYcst.aXYSYCVY(context, scratchCardData, imageView);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.Db8eU7XV$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2091MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD njNibPNp;
            public final /* synthetic */ WeakReference vo5p9AUA;
            public final /* synthetic */ Function2 zYD7SXW6;

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.Db8eU7XV$MY3jR$MY3jR$AAnYcst */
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

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Activity activity;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        WeakReference<Activity> weakReference = this.$weakActivity;
                        if (weakReference != null) {
                            activity = weakReference.get();
                        } else {
                            activity = null;
                        }
                        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
                            return Unit.INSTANCE;
                        }
                        Function1<IJRPaytmDataModel, Unit> function1 = this.$onSuccess;
                        if (function1 != null) {
                            function1.invoke(this.$response);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException(dmEsJK.XyN);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.Db8eU7XV$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2092MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ NetworkCustomError $networkError;
                final /* synthetic */ Function2<NetworkCustomError, Integer, Unit> $onError;
                final /* synthetic */ Function1<IJRPaytmDataModel, Unit> $onSuccess;
                final /* synthetic */ int $statusCode;
                final /* synthetic */ WeakReference<Activity> $weakActivity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C2092MY3jR(int i10, Function1<? super IJRPaytmDataModel, Unit> function1, WeakReference<Activity> weakReference, Function2<? super NetworkCustomError, ? super Integer, Unit> function2, NetworkCustomError networkCustomError, Continuation<? super C2092MY3jR> continuation) {
                    super(2, continuation);
                    this.$statusCode = i10;
                    this.$onSuccess = function1;
                    this.$weakActivity = weakReference;
                    this.$onError = function2;
                    this.$networkError = networkCustomError;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C2092MY3jR(this.$statusCode, this.$onSuccess, this.$weakActivity, this.$onError, this.$networkError, continuation);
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
                    return ((C2092MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C2091MY3jR(kotlinx.coroutines.QLaNltKD qLaNltKD, WeakReference weakReference, Function1 function1, Function2 function2) {
                this.njNibPNp = qLaNltKD;
                this.vo5p9AUA = weakReference;
                this.gmzPK = function1;
                this.zYD7SXW6 = function2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel model, NetworkCustomError networkCustomError) {
                Intrinsics.checkNotNullParameter(model, "model");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.njNibPNp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new C2092MY3jR(i10, this.gmzPK, this.vo5p9AUA, this.zYD7SXW6, networkCustomError, null), 2, null);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.njNibPNp, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new AAnYcst(this.vo5p9AUA, this.gmzPK, response, null), 2, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 implements Animator.AnimatorListener {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ Context eLbhX59K;
            public final /* synthetic */ ScratchCardData eszJ2B0a;
            public final /* synthetic */ LottieAnimationView ivfTYNl;
            public final /* synthetic */ Function1 zDWsfFRp;

            public W7Cnq5(ScratchCardData scratchCardData, View view, Context context, Function1 function1, LottieAnimationView lottieAnimationView) {
                this.eszJ2B0a = scratchCardData;
                this.aXYSYCVY = view;
                this.eLbhX59K = context;
                this.zDWsfFRp = function1;
                this.ivfTYNl = lottieAnimationView;
            }

            public static final void aXYSYCVY(ScratchCardData scratchCardData, View view, Context context, Function1 function1) {
                Db8eU7XV.eszJ2B0a.yRhi0ouT(scratchCardData, view, context, function1);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                this.ivfTYNl.setProgress(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                Handler handler = new Handler(Looper.getMainLooper());
                final ScratchCardData scratchCardData = this.eszJ2B0a;
                final View view = this.aXYSYCVY;
                final Context context = this.eLbhX59K;
                final Function1 function1 = this.zDWsfFRp;
                handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.KpPYc30
                    @Override // java.lang.Runnable
                    public final void run() {
                        Db8eU7XV.MY3jR.W7Cnq5.aXYSYCVY(scratchCardData, view, context, function1);
                    }
                }, 1000L);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit baBvqf(ConstraintLayout constraintLayout, ScratchCardData scratchCardData, NetworkCustomError networkCustomError, int i10) {
            p662vm.XbU7b.vo5p9AUA.mnnFu(constraintLayout.getContext(), "cashback_offers", "criteo_view_beacon_triggered", Db8eU7XV.eszJ2B0a.myMyVU(scratchCardData, "failure"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final void cn2fu(LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, ConstraintLayout constraintLayout, Function1 function1, ScratchCardData scratchCardData, View view) {
            ScratchCardData scratchCardData2;
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Intrinsics.checkNotNull(lottieAnimationView);
            Intrinsics.checkNotNull(lottieAnimationView2);
            if (mY3jR.ydGaB1bU(lottieAnimationView, lottieAnimationView2)) {
                return;
            }
            view.setVisibility(4);
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.rejectionVoucherLottie));
            if (function1 != null) {
                scratchCardData2 = scratchCardData;
                function1.invoke(new Zp.AAnYcst("deal_do_not_want_clicked", 0, 0, Boolean.FALSE, scratchCardData2));
            } else {
                scratchCardData2 = scratchCardData;
            }
            Context context = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mY3jR.rrOpSI(context, "cashback_offers", "unlike_ads_deal", d3penA(mY3jR, scratchCardData2, false, 2, null));
        }

        public static /* synthetic */ ArrayList d3penA(MY3jR mY3jR, ScratchCardData scratchCardData, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return mY3jR.ceTXybVl(scratchCardData, z10);
        }

        public static final Unit dhljW(ConstraintLayout constraintLayout, ScratchCardData scratchCardData, NetworkCustomError networkCustomError, int i10) {
            p662vm.XbU7b.vo5p9AUA.mnnFu(constraintLayout.getContext(), "cashback_offers", "criteo_click_beacon_triggered", Db8eU7XV.eszJ2B0a.myMyVU(scratchCardData, "failure"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final void e13FQ6(ScratchCardData scratchCardData, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, Function1 function1, View view) {
            if (scratchCardData.voucherSavedState != 1) {
                MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                Intrinsics.checkNotNull(lottieAnimationView);
                Intrinsics.checkNotNull(lottieAnimationView2);
                if (mY3jR.ydGaB1bU(lottieAnimationView, lottieAnimationView2)) {
                    return;
                }
                view.setVisibility(4);
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
                if (function1 != null) {
                    function1.invoke(new Zp.AAnYcst("deal_save_to_my_voucher_clicked", 0, 0, Boolean.FALSE, scratchCardData));
                }
                Context context = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mY3jR.rrOpSI(context, "cashback_offers", "ads_savetomyvoucher_clicked", d3penA(mY3jR, scratchCardData, false, 2, null));
                return;
            }
            MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
            Context context2 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            mY3jR2.rrOpSI(context2, "cashback_offers", "ads_saved_clicked", d3penA(mY3jR2, scratchCardData, false, 2, null));
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String str = scratchCardData.clientId;
            if (str == null) {
                str = "";
            }
            String str2 = scratchCardData.clientReferenceId;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = scratchCardData.dealId;
            String strHOK23P5 = companion.hOK23P5(str, str2, str3 != null ? str3 : "");
            if (strHOK23P5 != null) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), strHOK23P5);
            }
        }

        public static final void eTQUrp(ImageView imageView, ScratchCardData scratchCardData, View view) {
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mY3jR.c1pvtY(context, scratchCardData.redemptionCTADeeplink, scratchCardData);
        }

        public static final void fk0tr(View view, ConstraintLayout constraintLayout, ScratchCardData scratchCardData, Function1 function1, Context context, ImageView imageView) {
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Intrinsics.checkNotNull(constraintLayout);
            mY3jR.akPTh9t(view, constraintLayout, scratchCardData, function1);
            Intrinsics.checkNotNull(imageView);
            mY3jR.egsKh(context, constraintLayout, imageView, view, scratchCardData, function1);
        }

        public static final void gA0EO(final Context context, final View view, final ConstraintLayout constraintLayout, final ScratchCardData scratchCardData, final Function1 function1, final ImageView imageView) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, Mp.MY3jR.bottom_up);
            int i10 = Mp.W7Cnq5.dealFrameContainer;
            ((ConstraintLayout) view.findViewById(i10)).startAnimation(animationLoadAnimation);
            ((ConstraintLayout) view.findViewById(i10)).setVisibility(0);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    Db8eU7XV.MY3jR.fk0tr(view, constraintLayout, scratchCardData, function1, context, imageView);
                }
            }, 500L);
        }

        public static final Unit gbFHS2(Button button, ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            Context context = button.getContext();
            String str = scratchCardData.dealBrand;
            String str2 = str == null ? "" : str;
            String str3 = scratchCardData.campaignId;
            hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "cross_promo_CTA_clicked", CollectionsKt.arrayListOf(str2, "", str3 == null ? "" : str3, "", "", scratchCardData.showExpiryTimer ? "flashdeal" : ""), null, "/cashback-landing", "cashback");
            String strYdGaB1bU = CommonUtility.eszJ2B0a.ydGaB1bU();
            if (strYdGaB1bU != null) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), strYdGaB1bU);
            }
            return Unit.INSTANCE;
        }

        public static final Unit htsFy(ConstraintLayout constraintLayout, ScratchCardData scratchCardData, IJRPaytmDataModel it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            p662vm.XbU7b.vo5p9AUA.mnnFu(constraintLayout.getContext(), "cashback_offers", "criteo_click_beacon_triggered", Db8eU7XV.eszJ2B0a.myMyVU(scratchCardData, "success"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final void kOOHmYh(TextView textView, String str, ScratchCardData scratchCardData, View view) {
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mY3jR.c1pvtY(context, str, scratchCardData);
        }

        public static final Unit oFBLnx7(Button button, ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            Context context = button.getContext();
            String str = scratchCardData.dealBrand;
            String str2 = str == null ? "" : str;
            String str3 = scratchCardData.dealId;
            String str4 = scratchCardData.dealValue;
            hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "gift_voucher_CTA_clicked", CollectionsKt.arrayListOf(str2, str3, str4 == null ? "" : str4, "", "", scratchCardData.showExpiryTimer ? "flashdeal" : ""), null, "/cashback-landing", "cashback");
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
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), companion.hOK23P5(str5, str6, str7 != null ? str7 : ""));
            return Unit.INSTANCE;
        }

        public static final Unit pXVfQS(ConstraintLayout constraintLayout, ScratchCardData scratchCardData, IJRPaytmDataModel it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            p662vm.XbU7b.vo5p9AUA.mnnFu(constraintLayout.getContext(), "cashback_offers", "criteo_view_beacon_triggered", Db8eU7XV.eszJ2B0a.myMyVU(scratchCardData, "success"), "/cashback-landing", "cashback");
            return Unit.INSTANCE;
        }

        public static final void qCP0O(ScratchCardData scratchCardData, ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2, TextView textView, Function1 function1, View view) {
            if (scratchCardData.voucherSavedState != 1) {
                MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                Intrinsics.checkNotNull(lottieAnimationView);
                Intrinsics.checkNotNull(lottieAnimationView2);
                if (mY3jR.ydGaB1bU(lottieAnimationView, lottieAnimationView2)) {
                    return;
                }
                textView.setVisibility(8);
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
                if (function1 != null) {
                    function1.invoke(new Zp.AAnYcst("deal_save_to_my_voucher_clicked", 0, 0, Boolean.FALSE, scratchCardData));
                }
                Context context = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mY3jR.rrOpSI(context, "cashback_offers", "ads_savetomyvoucher_clicked", d3penA(mY3jR, scratchCardData, false, 2, null));
                return;
            }
            MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
            Context context2 = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            mY3jR2.rrOpSI(context2, "cashback_offers", "ads_saved_clicked", d3penA(mY3jR2, scratchCardData, false, 2, null));
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String str = scratchCardData.clientId;
            if (str == null) {
                str = "";
            }
            String str2 = scratchCardData.clientReferenceId;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = scratchCardData.dealId;
            String strHOK23P5 = companion.hOK23P5(str, str2, str3 != null ? str3 : "");
            if (strHOK23P5 != null) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), strHOK23P5);
            }
        }

        public static final Unit supclA(ScratchCardData scratchCardData, Button button, ConstraintLayout constraintLayout) {
            String str;
            String str2;
            String str3;
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context context = button.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mY3jR.z3luKc(scratchCardData, context, "btn_cta_clicked");
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String str4 = "";
            if (scratchCardData == null || (str = scratchCardData.clientId) == null) {
                str = "";
            }
            if (scratchCardData == null || (str2 = scratchCardData.clientReferenceId) == null) {
                str2 = "";
            }
            if (scratchCardData != null && (str3 = scratchCardData.dealId) != null) {
                str4 = str3;
            }
            String strHOK23P5 = companion.hOK23P5(str, str2, str4);
            if (strHOK23P5 != null) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), strHOK23P5);
            }
            return Unit.INSTANCE;
        }

        public static final Unit zlPyDfl(Button button, ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            Context context = button.getContext();
            String str = scratchCardData.dealBrand;
            hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "supercash_game_CTA_clicked", CollectionsKt.arrayListOf(str == null ? "" : str, "", "", "", "", scratchCardData.showExpiryTimer ? "flashdeal" : ""), null, "/cashback-landing", "cashback");
            String str2 = scratchCardData.redemptionCTADeeplink;
            if (str2 != null && str2.length() != 0) {
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(constraintLayout.getContext(), str2);
            }
            return Unit.INSTANCE;
        }

        public final void aNB31q(Context context, ScratchCardData scratchCardData, View view, String str, Function1 function1) {
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout3)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout4)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout1)).setVisibility(0);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.centerLottieAnimation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById;
            if (Intrinsics.areEqual(str, "COINS")) {
                lottieAnimationView.setAnimation("new_chest_animation.json");
            } else if (Intrinsics.areEqual(str, "GOLDCOINS")) {
                lottieAnimationView.setAnimation("gold_coins_chest_animation.json");
            } else {
                lottieAnimationView.setAnimation("locker.json");
            }
            lottieAnimationView.setSpeed(1.0f);
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.addAnimatorListener(new W7Cnq5(scratchCardData, view, context, function1, lottieAnimationView));
            if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                lottieAnimationView.playAnimation();
                return;
            }
            if (scratchCardData.isCardViewed) {
                if (scratchCardData.childItem == null && scratchCardData.childScratchCardDataItem == null) {
                    lottieAnimationView.setProgress(1.0f);
                    Db8eU7XV.eszJ2B0a.yRhi0ouT(scratchCardData, view, context, null);
                    return;
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealFrameContainer);
                constraintLayout.setVisibility(0);
                ((ImageView) constraintLayout.findViewById(Mp.W7Cnq5.dealTopView)).setVisibility(8);
                MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                Intrinsics.checkNotNull(constraintLayout);
                mY3jR.akPTh9t(view, constraintLayout, scratchCardData, function1);
                mY3jR.iQPti(scratchCardData, view, context);
            }
        }

        public final void ajI4U(ScratchCardData scratchCardData, boolean z10) {
            if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                return;
            }
            scratchCardData.isCardViewed = z10;
        }

        /* JADX WARN: Code duplicated, block: B:232:0x08e2  */
        public final void akPTh9t(View view, final ConstraintLayout constraintLayout, final ScratchCardData scratchCardData, final Function1 function1) {
            int color;
            final ScratchCardData scratchCardData2;
            int i10;
            final ConstraintLayout constraintLayout2;
            int i11;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            MY3jR mY3jR;
            String str6;
            int i12;
            int iMTWLV = Intrinsics.areEqual(scratchCardData.originalRedeemptionType, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.zDWsfFRp()) ? p497q7.Lx1jI.mTWLV(275.0f, constraintLayout.getContext()) : p497q7.Lx1jI.mTWLV(164.0f, constraintLayout.getContext());
            int iMTWLV2 = p497q7.Lx1jI.mTWLV(28.0f, constraintLayout.getContext());
            int i13 = Mp.W7Cnq5.dealDetailTopImage;
            ((ImageView) constraintLayout.findViewById(i13)).getLayoutParams().height = iMTWLV;
            ImageView imageView = (ImageView) constraintLayout.findViewById(i13);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR2.eszJ2B0a(context);
            int i14 = Mp.LNd998w.white;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a.aB0u11(Integer.valueOf(i14)), scratchCardData.dealsBgImageUrl, null, 2, null).aXYSYCVY().gbFHS2(imageView, new HicDZW(scratchCardData, constraintLayout));
            imageView.setClipToOutline(true);
            ImageView imageView2 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.dealIcon);
            String str7 = scratchCardData.mThumbnail;
            if (str7 != null && str7.length() != 0) {
                imageView2.setBackground(CommonUtility.q1ORKN(CommonUtility.eszJ2B0a, fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), i14), 0, null, 6, null));
                Context context2 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), scratchCardData.mThumbnail, null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(imageView2, new Lx1jI(scratchCardData, constraintLayout));
            }
            ConstraintLayout constraintLayout3 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealDetailRoot);
            ViewGroup.LayoutParams layoutParams = constraintLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iMTWLV - iMTWLV2;
            try {
                color = Color.parseColor(scratchCardData.bg_color_code);
            } catch (Exception unused) {
                color = Color.parseColor("#00B8F5");
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().logNonFatalExceptionFromCashback(scratchCardData.dealId + " - Color parsing fail " + scratchCardData.bg_color_code);
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color, color});
            gradientDrawable.setCornerRadii(new float[]{25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f, 25.0f});
            constraintLayout3.setBackground(gradientDrawable);
            String str8 = "";
            if (StringsKt.equals("PROGRAMMATIC", scratchCardData.originalRedeemptionType, true)) {
                String str9 = scratchCardData.dealIconLabel;
                if (str9 != null && !StringsKt.isBlank(str9)) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context3 = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context3), scratchCardData.dealIconLabel, null, 2, null), (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoSponsoredText), null, 2, null);
                }
                String str10 = scratchCardData.dealValue;
                if (str10 != null) {
                    if (str10.length() != 0) {
                        TextView textView = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.dealValue);
                        textView.setText(str10);
                        textView.setMaxLines(2);
                        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_282828));
                    }
                    Unit unit = Unit.INSTANCE;
                }
                String str11 = scratchCardData.dealBrand;
                if (str11 != null) {
                    TextView textView2 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.dealBrand);
                    if (str11.length() > 0) {
                        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        int i15 = ((LinearLayout.LayoutParams) layoutParams2).topMargin;
                        ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((LinearLayout.LayoutParams) layoutParams3).topMargin = p497q7.LNd998w.osx7Pl0E(12);
                        textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_282828));
                        textView2.setText(str11);
                        q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = new q2br1ibc.SFMiYa().bsO5Vo().rJCQt16(0, textView2.getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_24dp)).uTIfLNK0();
                        Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
                        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(sFMiYaUTIfLNK0);
                        hicDZW.oqgjooY(fc6oya3h.RFQ3AA8.zDWsfFRp(textView2.getContext(), Mp.LNd998w.color_1A000000));
                        androidx.core.view.B7egvu.ax4dV(textView2, hicDZW);
                        textView2.setText(str11);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                ImageView imageView3 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.dealIcon);
                String str12 = scratchCardData.mThumbnail;
                if (str12 != null && str12.length() != 0) {
                    imageView3.setBackground(CommonUtility.q1ORKN(CommonUtility.eszJ2B0a, fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.white), 0, null, 6, null));
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context4 = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(context4), scratchCardData.mThumbnail, null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(imageView3, new NUIvmoc(scratchCardData, constraintLayout));
                }
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.ECK8f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Db8eU7XV.MY3jR.oqgjooY(scratchCardData, constraintLayout, view2);
                    }
                };
                if (!scratchCardData.isCriteoViewedApiCalled) {
                    scratchCardData.isCriteoViewedApiCalled = true;
                    Unit unit3 = Unit.INSTANCE;
                    p662vm.XbU7b.vo5p9AUA.mnnFu(constraintLayout.getContext(), "cashback_offers", "criteo_view_beacon_triggered", OhhnIqrf.njNibPNp.jdF33N(scratchCardData, "initiated"), "/cashback-landing", "cashback");
                    Context context5 = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    eImdmIyv(context5, CommonUtility.eszJ2B0a.uTIfLNK0(scratchCardData.onClickBeacon), null, new Zp.MY3jR(), new Function1() { // from class: net.one97.paytm.vipcashback.fragment.ZTkvew3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Db8eU7XV.MY3jR.pXVfQS(constraintLayout, scratchCardData, (IJRPaytmDataModel) obj);
                        }
                    }, new Function2() { // from class: net.one97.paytm.vipcashback.fragment.ZQB7k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Db8eU7XV.MY3jR.baBvqf(constraintLayout, scratchCardData, (NetworkCustomError) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
                constraintLayout.findViewById(Mp.W7Cnq5.dashedLineView).setBackground(Db8eU7XV.eszJ2B0a.nyeBEo(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_C8C8C8), fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.transparent_bg)));
                TextView textView3 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoDiscountedPrice);
                if (textView3 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView3, scratchCardData.salePrice);
                }
                TextView textView4 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoOriginalPrice);
                if (textView4 != null) {
                    textView4.setPaintFlags(textView4.getPaintFlags() | 16);
                    CommonMethods.eszJ2B0a.pfHToxF(textView4, scratchCardData.price);
                }
                TextView textView5 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoDiscountedPercentage);
                if (textView5 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView5, scratchCardData.discount);
                }
                TextView textView6 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoExpiringText);
                if (textView6 != null) {
                    String str13 = scratchCardData.validUpto;
                    if (str13 == null || StringsKt.isBlank(str13)) {
                        textView6.setVisibility(4);
                    } else {
                        textView6.setVisibility(0);
                        String str14 = scratchCardData.validUpto;
                        if (str14 == null) {
                            str14 = "";
                        }
                        textView6.setText(str14 + " ⏳");
                    }
                }
                TextView textView7 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoViewDetailText);
                if (textView7 != null) {
                    CommonMethods.eszJ2B0a.pfHToxF(textView7, scratchCardData.redemptionCtaText);
                    textView7.setTextColor(CommonUtility.eszJ2B0a.wtGiK9b("#FFFFFF", "#FFFFFF"));
                    textView7.setOnClickListener(onClickListener);
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR5 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context6 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a2 = mY3jR5.eszJ2B0a(context6);
                String str15 = scratchCardData.redemptionCtaIconUrl;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a2, str15 != null ? str15 : "", null, 2, null).oZ7qYn(), (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.v2CriteoViewDetailImage), null, 2, null);
                Button button = (Button) constraintLayout.findViewById(Mp.W7Cnq5.saveDealButton);
                ViewGroup.LayoutParams layoutParams4 = button.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).height = p497q7.LNd998w.osx7Pl0E(48);
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Context context7 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                button.setBackground(companion.oqgjooY(context7, CommonUtility.eszJ2B0a.wtGiK9b("#004299", "#004299"), 80.0f, 80.0f));
                button.setText(scratchCardData.redemptionCTA);
                button.setOnClickListener(onClickListener);
                return;
            }
            ImageView imageView4 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.dealIcon);
            String str16 = scratchCardData.mThumbnail;
            if (str16 != null && str16.length() != 0) {
                imageView4.setBackground(CommonUtility.q1ORKN(CommonUtility.eszJ2B0a, fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.white), 0, null, 6, null));
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR6 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context8 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR6.eszJ2B0a(context8), scratchCardData.mThumbnail, null, 2, null).aXYSYCVY().oZ7qYn().gbFHS2(imageView4, new JQAVH(scratchCardData, constraintLayout));
            }
            int i16 = Mp.W7Cnq5.saveDealButton;
            final Button button2 = (Button) constraintLayout.findViewById(i16);
            if ("SUPERCASH_GAME".equals(scratchCardData.originalRedeemptionType)) {
                CommonMethods.Companion companion2 = CommonMethods.eszJ2B0a;
                Context context9 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                button2.setBackground(companion2.oqgjooY(context9, Mp.LNd998w.white, 55.0f, 55.0f));
                button2.setText(scratchCardData.redemptionCTA);
                button2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_00B8F5));
                Intrinsics.checkNotNull(button2);
                CommonMethods.Companion.bsO5Vo(companion2, button2, 0L, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.AL02fFI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.MY3jR.zlPyDfl(button2, scratchCardData, constraintLayout);
                    }
                }, 1, null);
            } else if ("MGV".equals(scratchCardData.originalRedeemptionType)) {
                CommonMethods.Companion companion3 = CommonMethods.eszJ2B0a;
                Context context10 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                button2.setBackground(companion3.oqgjooY(context10, Mp.LNd998w.white, 55.0f, 55.0f));
                button2.setText(constraintLayout.getContext().getString(Mp.HicDZW.mgv_view_detail));
                button2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_00B8F5));
                Intrinsics.checkNotNull(button2);
                CommonMethods.Companion.bsO5Vo(companion3, button2, 0L, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.VX4rr
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.MY3jR.oFBLnx7(button2, scratchCardData, constraintLayout);
                    }
                }, 1, null);
            } else if (scratchCardData.originalRedeemptionType.equals(Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.zDWsfFRp())) {
                CommonMethods.Companion companion4 = CommonMethods.eszJ2B0a;
                Context context11 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                button2.setBackground(companion4.oqgjooY(context11, Mp.LNd998w.white, 55.0f, 55.0f));
                button2.setText(constraintLayout.getContext().getString(Mp.HicDZW.cross_promo_view_my_voucher));
                button2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_00B8F5));
                Intrinsics.checkNotNull(button2);
                CommonMethods.Companion.bsO5Vo(companion4, button2, 0L, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.MY3jR.gbFHS2(button2, scratchCardData, constraintLayout);
                    }
                }, 1, null);
            } else {
                CommonMethods.Companion companion5 = CommonMethods.eszJ2B0a;
                Context context12 = constraintLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                button2.setBackground(companion5.oqgjooY(context12, Mp.LNd998w.white, 55.0f, 55.0f));
                button2.setText(!scratchCardData.addToMyVoucher ? constraintLayout.getContext().getString(Mp.HicDZW.cashback_view_my_voucher) : "");
                button2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.color_00B8F5));
                Intrinsics.checkNotNull(button2);
                CommonMethods.Companion.bsO5Vo(companion5, button2, 0L, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Db8eU7XV.MY3jR.supclA(scratchCardData, button2, constraintLayout);
                    }
                }, 1, null);
            }
            TextView textView8 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.iDoNotWantThisDealText);
            final TextView textView9 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.save_to_voucher_text);
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.saveVoucherLottie);
            final LottieAnimationView lottieAnimationView2 = (LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.rejectionVoucherLottie);
            if (scratchCardData.addToMyVoucher) {
                textView8.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.B7egvu
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Db8eU7XV.MY3jR.cn2fu(lottieAnimationView, lottieAnimationView2, constraintLayout, function1, scratchCardData, view2);
                    }
                });
                Button button3 = (Button) constraintLayout.findViewById(i16);
                scratchCardData2 = scratchCardData;
                i10 = 0;
                button3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.O0DWnU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Db8eU7XV.MY3jR.qCP0O(scratchCardData2, constraintLayout, lottieAnimationView, lottieAnimationView2, textView9, function1, view2);
                    }
                });
                constraintLayout2 = constraintLayout;
                textView9.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.QLaNltKD
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Db8eU7XV.MY3jR.e13FQ6(scratchCardData2, constraintLayout2, lottieAnimationView, lottieAnimationView2, function1, view2);
                    }
                });
                int i17 = scratchCardData2.voucherSavedState;
                if (i17 == 0) {
                    rCZ0V(view, scratchCardData2, function1);
                } else if (i17 == 1) {
                    zgyCN88q(view, scratchCardData2, function1);
                } else if (i17 == 2) {
                    pGHyP(view, scratchCardData2, function1);
                }
            } else {
                textView8.setVisibility(8);
                textView9.setVisibility(8);
                constraintLayout2 = constraintLayout;
                scratchCardData2 = scratchCardData;
                i10 = 0;
            }
            constraintLayout2.findViewById(Mp.W7Cnq5.dashedLineView).setBackground(Db8eU7XV.eszJ2B0a.nyeBEo(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout2.getContext(), Mp.LNd998w.color_66FFFFFF), fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout2.getContext(), Mp.LNd998w.transparent_bg)));
            String str17 = scratchCardData2.dealValue;
            if (str17 != null) {
                if (str17.length() == 0) {
                    i11 = 1;
                } else {
                    if (scratchCardData2.childScratchCardDataItem == null && scratchCardData2.childItem == null) {
                        ((TextView) constraintLayout2.findViewById(Mp.W7Cnq5.dealValue)).setMaxLines(3);
                    } else {
                        ((TextView) constraintLayout2.findViewById(Mp.W7Cnq5.dealValue)).setMaxLines(2);
                    }
                    ((TextView) constraintLayout2.findViewById(Mp.W7Cnq5.dealValue)).setText(str17);
                    i11 = i10;
                }
                Unit unit4 = Unit.INSTANCE;
            } else {
                i11 = i10;
            }
            String str18 = scratchCardData2.dealBrand;
            if (str18 != null) {
                TextView textView10 = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.dealBrand);
                if (str18.length() > 0) {
                    textView10.setText(str18);
                    q2br1ibc.SFMiYa sFMiYaUTIfLNK1 = new q2br1ibc.SFMiYa().bsO5Vo().rJCQt16(i10, textView10.getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_24dp)).uTIfLNK0();
                    Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK1, "build(...)");
                    q2br1ibc.HicDZW hicDZW2 = new q2br1ibc.HicDZW(sFMiYaUTIfLNK1);
                    hicDZW2.oqgjooY(fc6oya3h.RFQ3AA8.zDWsfFRp(textView10.getContext(), Mp.LNd998w.color_59000000));
                    hicDZW2.supclA(0.5f, fc6oya3h.RFQ3AA8.eLbhX59K(textView10.getContext(), Mp.LNd998w.black));
                    androidx.core.view.B7egvu.ax4dV(textView10, hicDZW2);
                } else {
                    i11 = 1;
                }
                Unit unit5 = Unit.INSTANCE;
            }
            TextView textView11 = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.dealValidity);
            String str19 = scratchCardData2.validUpto;
            if (str19 == null || str19.length() == 0) {
                textView11.setVisibility(8);
                i11 = 1;
            } else {
                textView11.setText(scratchCardData2.validUpto);
                textView11.setVisibility(i10);
            }
            String str20 = scratchCardData2.voucher_brand_description;
            if (str20 == null || str20.length() == 0 || "".length() != 0) {
                str = "";
                str2 = str;
            } else {
                str = scratchCardData2.voucher_brand_description;
                str2 = scratchCardData2.voucher_brand_description_img_url;
            }
            String str21 = scratchCardData2.why_buy_redemption_min_order_amount;
            if (str21 == null || str21.length() == 0) {
                str3 = "";
                str4 = str3;
            } else {
                if (str.length() == 0) {
                    str = scratchCardData2.why_buy_redemption_min_order_amount;
                    str2 = scratchCardData2.why_buy_redemption_min_order_amount_img_url;
                } else if ("".length() == 0) {
                    str3 = scratchCardData2.why_buy_redemption_min_order_amount;
                    str4 = scratchCardData2.why_buy_redemption_min_order_amount_img_url;
                }
                str3 = "";
                str4 = str3;
            }
            String str22 = scratchCardData2.why_buy_sale_acceptance;
            if (str22 == null || str22.length() == 0) {
                str5 = "";
            } else {
                if (str.length() == 0) {
                    str = scratchCardData2.why_buy_sale_acceptance;
                    str2 = scratchCardData2.why_buy_sale_acceptance_img_url;
                } else if (str3.length() == 0) {
                    str3 = scratchCardData2.why_buy_sale_acceptance;
                    str4 = scratchCardData2.why_buy_sale_acceptance_img_url;
                } else if ("".length() == 0) {
                    str8 = scratchCardData2.why_buy_sale_acceptance;
                    str5 = scratchCardData2.why_buy_sale_acceptance_img_url;
                }
                str5 = "";
            }
            String str23 = scratchCardData2.why_buy_usagecondition;
            if (str23 != null && str23.length() != 0) {
                if (str.length() == 0) {
                    str = scratchCardData2.why_buy_usagecondition;
                    str2 = scratchCardData2.why_buy_usagecondition_img_url;
                } else if (str3.length() == 0) {
                    str3 = scratchCardData2.why_buy_usagecondition;
                    str4 = scratchCardData2.why_buy_usagecondition_img_url;
                } else if (str8.length() == 0) {
                    str8 = scratchCardData2.why_buy_usagecondition;
                    str5 = scratchCardData2.why_buy_usagecondition_img_url;
                }
            }
            String str24 = scratchCardData2.why_buy_applicability;
            if (str24 != null && str24.length() != 0) {
                if (str.length() == 0) {
                    str = scratchCardData2.why_buy_applicability;
                    str2 = scratchCardData2.why_buy_applicability_img_url;
                } else if (str3.length() == 0) {
                    str3 = scratchCardData2.why_buy_applicability;
                    str4 = scratchCardData2.why_buy_applicability_img_url;
                } else if (str8.length() == 0) {
                    str8 = scratchCardData2.why_buy_applicability;
                    str5 = scratchCardData2.why_buy_applicability_img_url;
                }
            }
            TextView textView12 = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.voucherTypeText);
            ImageView imageView5 = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.voucherTypeImage);
            TextView textView13 = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.minimumOrderText);
            ImageView imageView6 = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.minimumOrderImage);
            TextView textView14 = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.redeemableText);
            int i18 = i11;
            ImageView imageView7 = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.redeemableImage);
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0 && str8 != null && str8.length() != 0) {
                textView12.setText(str);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR7 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context13 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR7.eszJ2B0a(context13), str2, null, 2, null).aXYSYCVY().gbFHS2(imageView5, new Bv3FS(scratchCardData2, constraintLayout2));
                textView13.setText(str3);
                Context context14 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR7.eszJ2B0a(context14), str4, null, 2, null).aXYSYCVY().gbFHS2(imageView6, new VVpVRy(scratchCardData2, constraintLayout2));
                textView14.setText(str8);
                Context context15 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR7.eszJ2B0a(context15), str5, null, 2, null).aXYSYCVY().gbFHS2(imageView7, new SFMiYa(scratchCardData2, constraintLayout2));
                mY3jR = this;
                str6 = "text";
            } else {
                if (str == null || str.length() == 0 || str3 == null || str3.length() == 0) {
                    mY3jR = this;
                    str6 = "text";
                    if (str == null || str.length() == 0) {
                        textView12.setVisibility(8);
                        imageView5.setVisibility(8);
                        textView13.setVisibility(8);
                        imageView6.setVisibility(8);
                        textView14.setVisibility(8);
                        imageView7.setVisibility(8);
                        Unit unit6 = Unit.INSTANCE;
                        i12 = 1;
                    } else {
                        textView13.setText(str);
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR8 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context16 = constraintLayout2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context16, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR8.eszJ2B0a(context16), str2, null, 2, null).aXYSYCVY().gbFHS2(imageView6, new Gyx10a(scratchCardData2, constraintLayout2));
                        Context context17 = constraintLayout2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context17, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData2, context17, str6);
                        Context context18 = constraintLayout2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context18, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData2, context18, str6);
                        Unit unit7 = Unit.INSTANCE;
                    }
                    if (i12 != 0) {
                        Context context19 = constraintLayout2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context19, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData2, context19, str6);
                    }
                    mY3jR.ajI4U(scratchCardData2, true);
                }
                textView12.setText(str);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR9 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context20 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context20, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR9.eszJ2B0a(context20), str2, null, 2, null).aXYSYCVY().gbFHS2(imageView5, new U080F(scratchCardData2, constraintLayout2));
                textView13.setText(str3);
                Context context21 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context21, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR9.eszJ2B0a(context21), str4, null, 2, null).aXYSYCVY().gbFHS2(imageView6, new VI3TfJlk(scratchCardData2, constraintLayout2));
                Context context22 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context22, "getContext(...)");
                mY3jR = this;
                str6 = "text";
                mY3jR.z3luKc(scratchCardData2, context22, str6);
                Unit unit8 = Unit.INSTANCE;
            }
            i12 = i18;
            if (i12 != 0) {
                Context context110 = constraintLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context110, "getContext(...)");
                mY3jR.z3luKc(scratchCardData2, context110, str6);
            }
            mY3jR.ajI4U(scratchCardData2, true);
        }

        public final void bzHsCEa(Context mContext, View view, ScratchCardData mCardInfo, Function1 function1) {
            String str;
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            String str2 = mCardInfo.originalRedeemptionType;
            if (str2 != null) {
                if (mCardInfo.isPostTransactionFlow) {
                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                    if (mY3jR.ivfTYNl().equals(str2) || mY3jR.zDWsfFRp().equals(str2) || "COLLECTIBLE".equals(str2) || "MGV".equals(str2)) {
                        Db8eU7XV.eszJ2B0a.fIz14cTt(mCardInfo, view, mContext);
                        return;
                    }
                }
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR2 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (StringsKt.equals(mY3jR2.ivfTYNl(), str2, true) || "SUPERCASH_GAME".equals(str2)) {
                    if (mCardInfo.childItem == null && mCardInfo.childScratchCardDataItem == null) {
                        Db8eU7XV.eszJ2B0a.wtGiK9b(mContext, mCardInfo, view, function1);
                        return;
                    }
                    MY3jR mY3jR3 = Db8eU7XV.eszJ2B0a;
                    ScratchCardData scratchCardData = mCardInfo.childScratchCardDataItem;
                    if (scratchCardData == null || (str = scratchCardData.originalRedeemptionType) == null) {
                        str = "";
                    }
                    mY3jR3.aNB31q(mContext, mCardInfo, view, str, function1);
                    return;
                }
                if (mY3jR2.zDWsfFRp().equals(str2) || "MGV".equals(str2)) {
                    Db8eU7XV.eszJ2B0a.wtGiK9b(mContext, mCardInfo, view, function1);
                    return;
                }
                if ("COLLECTIBLE".equals(str2)) {
                    if (mCardInfo.isAssured) {
                        return;
                    }
                    Db8eU7XV.eszJ2B0a.mK94T(mContext, mCardInfo, view, function1);
                    return;
                }
                if (CommonMethods.eszJ2B0a.rCZ0V(str2)) {
                    if (mCardInfo.isBetterLuck) {
                        Db8eU7XV.eszJ2B0a.gOqrBax(mCardInfo, mContext, view);
                        return;
                    }
                    if (!Intrinsics.areEqual(mCardInfo.luckyDraw, Boolean.TRUE)) {
                        Db8eU7XV.eszJ2B0a.aNB31q(mContext, mCardInfo, view, str2, function1);
                        return;
                    }
                    if (mY3jR2.zDWsfFRp().equals(str2)) {
                        Db8eU7XV.eszJ2B0a.wtGiK9b(mContext, mCardInfo, view, function1);
                    } else if ("COLLECTIBLE".equals(str2)) {
                        Db8eU7XV.eszJ2B0a.mK94T(mContext, mCardInfo, view, function1);
                    } else {
                        Db8eU7XV.eszJ2B0a.aNB31q(mContext, mCardInfo, view, str2, function1);
                    }
                }
            }
        }

        public final void c1pvtY(Context context, String str, ScratchCardData scratchCardData) {
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            m7KrVcu(scratchCardData, context);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(context, str);
        }

        public final ArrayList ceTXybVl(ScratchCardData mCardInfo, boolean z10) {
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            ArrayList arrayList = new ArrayList();
            arrayList.add(mCardInfo.dealBrand);
            String str = mCardInfo.dealId;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
            arrayList.add(mCardInfo.dealValue);
            if (z10) {
                if (mCardInfo.childItem == null && mCardInfo.childScratchCardDataItem == null) {
                    arrayList.add("standalone");
                } else {
                    arrayList.add("merged");
                }
                arrayList.add(mCardInfo.type);
                if (mCardInfo.showExpiryTimer) {
                    arrayList.add("flashdeal");
                } else {
                    arrayList.add("");
                }
                arrayList.add("");
                arrayList.add("");
                String str2 = mCardInfo.voucher_brand_description;
                arrayList.add(str2 != null ? str2 : "");
            }
            return arrayList;
        }

        public final void eImdmIyv(Context context, String url, String str, IJRPaytmDataModel model, Function1 function1, Function2 function2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(model, "model");
            WeakReference weakReference = context instanceof Activity ? new WeakReference(context) : null;
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
            try {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                CJRCommonNetworkCall cJRCommonNetworkCallBuild = companion.aNB31q().setType(CJRCommonNetworkCall.MethodType.GET).setUrl(url).setRequestHeaders(companion.gOqrBax()).setModel(model).setScreenName("Silent Api call").setRequestBody(str).setPaytmCommonApiListener(new C2091MY3jR(qLaNltKDEszJ2B0a, weakReference, function1, function2)).build();
                if (cJRCommonNetworkCallBuild != null) {
                    cJRCommonNetworkCallBuild.performNetworkRequest();
                }
            } catch (Exception unused) {
            }
        }

        public final void egsKh(Context context, View visibleView, View inVisibleView, View view, ScratchCardData mCardInfo, Function1 function1) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(visibleView, "visibleView");
            Intrinsics.checkNotNullParameter(inVisibleView, "inVisibleView");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            try {
                visibleView.setVisibility(0);
                float f10 = 8000 * context.getResources().getDisplayMetrics().density;
                visibleView.setCameraDistance(f10);
                inVisibleView.setCameraDistance(f10);
                Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, Mp.AAnYcst.flip_out);
                Intrinsics.checkNotNull(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
                AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
                animatorSet.setTarget(inVisibleView);
                Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, Mp.AAnYcst.flip_in);
                Intrinsics.checkNotNull(animatorLoadAnimator2, "null cannot be cast to non-null type android.animation.AnimatorSet");
                AnimatorSet animatorSet2 = (AnimatorSet) animatorLoadAnimator2;
                animatorSet2.setTarget(visibleView);
                animatorSet.start();
                animatorSet2.start();
                animatorSet2.addListener(new XbU7b(inVisibleView, mCardInfo, function1));
                iQPti(mCardInfo, view, context);
            } catch (Exception e10) {
                net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("PostTxnUtil", "updateGratificationCard: failed to update merge gratification text", e10);
            }
        }

        public final CashbackVoucherDetailsResponse f4bPf() {
            return Db8eU7XV.aXYSYCVY;
        }

        public final void fIz14cTt(ScratchCardData scratchCardData, View view, Context context) {
            String postTxnDeal;
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout1)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout3)).setVisibility(8);
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout4);
            constraintLayout.setVisibility(0);
            ImageView imageView = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.backgroundCardImage);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            if (companion.zlPyDfl() != null && (postTxnDeal = companion.zlPyDfl().getPostTxnDeal()) != null && !StringsKt.isBlank(postTxnDeal)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context);
                if (Build.VERSION.SDK_INT < 26) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int i10 = layoutParams != null ? layoutParams.height : 0;
                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                    c1237MY3jREszJ2B0a.pv6OM(i10, layoutParams2 != null ? layoutParams2.width : 0);
                }
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, companion.zlPyDfl().getPostTxnDeal(), null, 2, null), imageView, null, 2, null);
            }
            int i11 = Mp.W7Cnq5.postTxnText;
            ((AppCompatTextView) constraintLayout.findViewById(i11)).setText(scratchCardData.dealBrand);
            int i12 = Mp.W7Cnq5.postTxnSubText;
            ((AppCompatTextView) constraintLayout.findViewById(i12)).setText(scratchCardData.dealValue);
            ImageView imageView2 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.postTxnImage);
            String str = scratchCardData.mThumbnail;
            if (str != null && !StringsKt.isBlank(str)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), scratchCardData.mThumbnail, null, 2, null), imageView2, null, 2, null);
            }
            String str2 = scratchCardData.originalRedeemptionType;
            if (str2 != null) {
                Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                if (mY3jR.ivfTYNl().equals(str2) || mY3jR.zDWsfFRp().equals(str2)) {
                    ((AppCompatTextView) constraintLayout.findViewById(i11)).setVisibility(8);
                    ViewGroup.LayoutParams layoutParams3 = ((AppCompatTextView) constraintLayout.findViewById(i12)).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.topMargin = 2;
                    ((AppCompatTextView) constraintLayout.findViewById(i12)).setLayoutParams(marginLayoutParams);
                }
            }
        }

        public final void gOqrBax(ScratchCardData scratchCardData, Context context, View view) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout1);
            ((TextView) view.findViewById(Mp.W7Cnq5.youWonText)).setVisibility(8);
            ((GradientTextView) view.findViewById(Mp.W7Cnq5.cashbackText)).setVisibility(8);
            ((TextView) view.findViewById(Mp.W7Cnq5.plusText)).setVisibility(8);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.betterLuckCardContainer);
            constraintLayout2.setVisibility(0);
            ImageView imageView = (ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.betterLuckImage);
            String str = scratchCardData.mThumbnail;
            if (str != null && str.length() != 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), scratchCardData.mThumbnail, null, 2, null), imageView, null, 2, null);
            }
            ((TextView) constraintLayout2.findViewById(Mp.W7Cnq5.noLuckText)).setText(context.getString(Mp.HicDZW.no_luck));
            TextView textView = (TextView) constraintLayout2.findViewById(Mp.W7Cnq5.noLuckSubtext);
            textView.setText(textView.getContext().getString(Mp.HicDZW.better_luck_next_time));
            TextPaint paint = textView.getPaint();
            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            paint.setShader(mY3jR.sgXstV(context2));
            sVizei(context, scratchCardData);
        }

        public final void hOK23P5(CashbackVoucherDetailsResponse cashbackVoucherDetailsResponse) {
            Db8eU7XV.aXYSYCVY = cashbackVoucherDetailsResponse;
        }

        public final void iQPti(ScratchCardData scratchCardData, View view, Context context) {
            ScratchCardData scratchCardData2;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            if (scratchCardData == null || (scratchCardData2 = scratchCardData.childScratchCardDataItem) == null) {
                return;
            }
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.youWonText);
            textView.setText(context.getString(Mp.HicDZW.cashback_you_won));
            textView.setVisibility(0);
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.cashbackText);
            String str7 = scratchCardData2.originalRedeemptionType;
            if (str7 != null) {
                String str8 = "";
                if (Intrinsics.areEqual(str7, "GOLDCOINS")) {
                    ScratchCardData scratchCardData3 = scratchCardData.childScratchCardDataItem;
                    if (scratchCardData3 == null || (str5 = scratchCardData3.mCashBackAmount) == null) {
                        str5 = "";
                    }
                    if (scratchCardData3 != null && (str6 = scratchCardData3.frontEndRedemptionType) != null) {
                        str8 = str6;
                    }
                    ((GradientTextView) viewFindViewById).setText(" " + str5 + " " + str8);
                } else if (Intrinsics.areEqual(str7, "COINS")) {
                    ScratchCardData scratchCardData4 = scratchCardData.childScratchCardDataItem;
                    if (scratchCardData4 == null || (str3 = scratchCardData4.mCashBackAmount) == null) {
                        str3 = "";
                    }
                    if (scratchCardData4 != null && (str4 = scratchCardData4.frontEndRedemptionType) != null) {
                        str8 = str4;
                    }
                    ((GradientTextView) viewFindViewById).setText(" " + str3 + " " + str8);
                } else {
                    ScratchCardData scratchCardData5 = scratchCardData.childScratchCardDataItem;
                    if (scratchCardData5 == null || (str = scratchCardData5.mCashBackAmount) == null) {
                        str = "";
                    }
                    if (scratchCardData5 != null && (str2 = scratchCardData5.frontEndRedemptionType) != null) {
                        str8 = str2;
                    }
                    ((GradientTextView) viewFindViewById).setText(" " + context.getString(Mp.HicDZW.rupee_symbol) + str + " " + str8);
                }
                ((GradientTextView) viewFindViewById).setVisibility(0);
            }
            TextView textView2 = (TextView) view.findViewById(Mp.W7Cnq5.plusText);
            textView2.setText(" +");
            textView2.setVisibility(0);
        }

        public final void jNLC3lHE(final TextView textView, String str, final String str2, final ScratchCardData scratchCardData) {
            if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
                return;
            }
            textView.setVisibility(0);
            net.one97.paytm.referral.utility.RFQ3AA8.osx7Pl0E(textView, str);
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.CWlPQz9u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Db8eU7XV.MY3jR.kOOHmYh(textView, str2, scratchCardData, view);
                }
            });
        }

        public final void jdF33N(final View view, final Context context, final ScratchCardData mCardInfo, final Function1 function1) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            mCardInfo.isDealCardAnimationPlayed = true;
            final ImageView imageView = (ImageView) view.findViewById(Mp.W7Cnq5.dealTopView);
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), CommonMethods.eszJ2B0a.zlPyDfl().getDealCard(), null, 2, null), imageView, null, 2, null);
            final ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealDetailView);
            float f10 = 8000 * view.getContext().getResources().getDisplayMetrics().density;
            constraintLayout.setCameraDistance(f10);
            imageView.setCameraDistance(f10);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    Db8eU7XV.MY3jR.gA0EO(context, view, constraintLayout, mCardInfo, function1, imageView);
                }
            }, 500L);
        }

        public final void m7KrVcu(ScratchCardData scratchCardData, Context context) {
            if (scratchCardData == null || !Intrinsics.areEqual(scratchCardData.redemptionType, "COLLECTIBLE")) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            arrayList.add("");
            String str = scratchCardData.groupId;
            if (str != null && !StringsKt.isBlank(str)) {
                arrayList.add(scratchCardData.groupId);
            }
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "collectible_cta_clicked", arrayList, null, "/cashback-landing", "cashback");
        }

        public final void mK94T(Context context, final ScratchCardData scratchCardData, View view, Function1 function1) {
            String collectibleBg;
            net.one97.paytm.v2.features.cashbacklanding.model.LNd998w lNd998w;
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout1)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).setVisibility(8);
            ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout4)).setVisibility(8);
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout3);
            ImageView imageView = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.collectible_top_image);
            ImageView imageView2 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.collectible_sticker_image);
            final ImageView imageView3 = (ImageView) constraintLayout.findViewById(Mp.W7Cnq5.collectible_bottom_image);
            TextView textView = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.collectibleCta);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            HashMap mapM7KrVcu = companion.m7KrVcu();
            AppCompatTextView appCompatTextView = (AppCompatTextView) constraintLayout.findViewById(Mp.W7Cnq5.collectible_top_text);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) constraintLayout.findViewById(Mp.W7Cnq5.collectible_bottom_text);
            boolean z10 = false;
            constraintLayout.setVisibility(0);
            if (mapM7KrVcu.containsKey(scratchCardData.groupId) && (lNd998w = (net.one97.paytm.v2.features.cashbacklanding.model.LNd998w) mapM7KrVcu.get(scratchCardData.groupId)) != null && lNd998w.isDlIcnFlScrn()) {
                z10 = true;
            }
            String str = scratchCardData.frontEndRedemptionType;
            if (str != null && !StringsKt.isBlank(str)) {
                String str2 = scratchCardData.frontEndRedemptionType;
                if (str2 == null) {
                    str2 = "";
                }
                String upperCase = str2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                appCompatTextView2.setText(upperCase);
                appCompatTextView2.setTextColor(context.getColor(Mp.LNd998w.white));
                if (z10) {
                    appCompatTextView2.setMaxLines(1);
                } else {
                    appCompatTextView2.getViewTreeObserver().addOnGlobalLayoutListener(new AAnYcst(appCompatTextView2, scratchCardData, appCompatTextView, context, imageView2));
                }
            }
            if (z10) {
                String str3 = scratchCardData.mThumbnail;
                if (str3 != null && str3.length() != 0) {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), scratchCardData.mThumbnail, null, 2, null).aB0u11(Integer.valueOf(Mp.LNd998w.color_11273F)), imageView, null, 2, null);
                }
            } else {
                ScratchCardImagesList scratchCardImagesListZlPyDfl = companion.zlPyDfl();
                if (scratchCardImagesListZlPyDfl == null || (collectibleBg = scratchCardImagesListZlPyDfl.getCollectibleBg()) == null) {
                    collectibleBg = "";
                }
                if (StringsKt.isBlank(collectibleBg)) {
                    imageView.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0133: INVOKE 
                          (r7v1 'imageView' android.widget.ImageView)
                          (wrap int:0x012f: INVOKE (r4v0 android.content.Context), (wrap int:0x012d: SGET  A[WRAPPED] (LINE:30) Mp.LNd998w.color_00B8F5 int) STATIC call: fc6oya3h.RFQ3AA8.eLbhX59K(android.content.Context, int):int A[MD:(android.content.Context, int):int (m), WRAPPED] (LINE:30))
                         VIRTUAL call: android.view.View.setBackgroundColor(int):void A[MD:(int):void (c)] (LINE:30) in method: net.one97.paytm.vipcashback.fragment.Db8eU7XV.MY3jR.mK94T(android.content.Context, net.one97.paytm.common.entity.vipcashback.ScratchCardData, android.view.View, kotlin.jvm.functions.Function1):void, file: classes4.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 android.content.Context
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 446
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.vipcashback.fragment.Db8eU7XV.MY3jR.mK94T(android.content.Context, net.one97.paytm.common.entity.vipcashback.ScratchCardData, android.view.View, kotlin.jvm.functions.Function1):void");
                }

                public final ArrayList myMyVU(ScratchCardData mCardInfo, String firstLabel) {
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

                public final Drawable nyeBEo(int i10, int i11) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadii(new float[]{24.0f, 24.0f, 24.0f, 24.0f, 24.0f, 24.0f, 24.0f, 24.0f});
                    gradientDrawable.setColor(i11);
                    gradientDrawable.setStroke(5, i10, 10.0f, 10.0f);
                    return gradientDrawable;
                }

                public final void pGHyP(View view, ScratchCardData mCardInfo, Function1 function1) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
                    ConstraintLayout constraintLayout = mCardInfo.childScratchCardDataItem != null ? (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealFrameContainer) : (ConstraintLayout) ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).findViewById(Mp.W7Cnq5.dealFrameContainer);
                    TextView textView = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.iDoNotWantThisDealText);
                    TextView textView2 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.save_to_voucher_text);
                    textView.setVisibility(8);
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.rejectionVoucherLottie));
                    textView2.setVisibility(0);
                    int i10 = Mp.W7Cnq5.saveDealButton;
                    Button button = (Button) constraintLayout.findViewById(i10);
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    Context context = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    button.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_66FFFFFF, 55.0f, 55.0f));
                    textView2.setText(constraintLayout.getContext().getString(Mp.HicDZW.cashback_rejected_save_button));
                    textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.white));
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    textView2.setOnClickListener(null);
                    ((Button) constraintLayout.findViewById(i10)).setOnClickListener(null);
                }

                public final void rCZ0V(View view, ScratchCardData mCardInfo, Function1 function1) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
                    ConstraintLayout constraintLayout = mCardInfo.childScratchCardDataItem != null ? (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealFrameContainer) : (ConstraintLayout) ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).findViewById(Mp.W7Cnq5.dealFrameContainer);
                    TextView textView = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.iDoNotWantThisDealText);
                    ((TextView) constraintLayout.findViewById(Mp.W7Cnq5.save_to_voucher_text)).setVisibility(0);
                    textView.setVisibility(0);
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.rejectionVoucherLottie));
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.saveVoucherLottie));
                }

                public final void rrOpSI(Context mContext, String category, String action, ArrayList labels) {
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    Intrinsics.checkNotNullParameter(category, "category");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(labels, "labels");
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(mContext, category, action, labels, null, "/cashback-landing", "cashback");
                }

                public final void sMxPLer(View view, Context context, ScratchCardData mCardInfo, Function1 function1) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
                    iQPti(mCardInfo, view, context);
                    jdF33N(view, context, mCardInfo, function1);
                }

                public final void sVizei(Context context, ScratchCardData scratchCardData) {
                    if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                        return;
                    }
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "BLNT_viewed", null, null, "/cashback-landing", "cashback");
                }

                public final Shader sgXstV(Context context) {
                    return new LinearGradient(0.0f, 580.0f, 0.0f, 0.0f, new int[]{fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.color_9C5718), fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.color_FFB900)}, (float[]) null, Shader.TileMode.REPEAT);
                }

                public final void wZvYQ(View view, Context context, String str, String str2, ScratchCardData scratchCardData, Function1 function1) {
                    View viewFindViewById = view.findViewById(Mp.W7Cnq5.counterView);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) viewFindViewById;
                    View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.counterViewLine);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    int i10 = -1;
                    boolean z10 = true;
                    try {
                        try {
                            if (!Intrinsics.areEqual(str, "GOLDCOINS")) {
                                if (Intrinsics.areEqual(str, "COINS")) {
                                    i10 = Mp.LNd998w.color_FFEE5D;
                                    if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                                        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                                        int i11 = (int) Float.parseFloat(commonUtility.eImdmIyv());
                                        intRef.element = i11;
                                        int i12 = i11 + Integer.parseInt(str2);
                                        intRef2.element = i12;
                                        scratchCardData.endCashbackAmount = String.valueOf(i12);
                                        int i13 = intRef2.element;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(i13);
                                        commonUtility.yRhi0ouT(sb2.toString());
                                    } else if (scratchCardData.isCardViewed) {
                                        String endCashbackAmount = scratchCardData.endCashbackAmount;
                                        Intrinsics.checkNotNullExpressionValue(endCashbackAmount, "endCashbackAmount");
                                        intRef.element = Integer.parseInt(endCashbackAmount);
                                        String endCashbackAmount2 = scratchCardData.endCashbackAmount;
                                        Intrinsics.checkNotNullExpressionValue(endCashbackAmount2, "endCashbackAmount");
                                        intRef2.element = Integer.parseInt(endCashbackAmount2);
                                    }
                                } else {
                                    i10 = Mp.LNd998w.color_B6EB01;
                                    if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                                        CommonUtility commonUtility2 = CommonUtility.eszJ2B0a;
                                        int i14 = (int) Float.parseFloat(commonUtility2.nyeBEo());
                                        intRef.element = i14;
                                        int i15 = i14 + Integer.parseInt(str2);
                                        intRef2.element = i15;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(i15);
                                        commonUtility2.pGHyP(sb3.toString());
                                        scratchCardData.endCashbackAmount = String.valueOf(intRef2.element);
                                    } else if (scratchCardData.isCardViewed) {
                                        String endCashbackAmount3 = scratchCardData.endCashbackAmount;
                                        Intrinsics.checkNotNullExpressionValue(endCashbackAmount3, "endCashbackAmount");
                                        intRef.element = Integer.parseInt(endCashbackAmount3);
                                        String endCashbackAmount4 = scratchCardData.endCashbackAmount;
                                        Intrinsics.checkNotNullExpressionValue(endCashbackAmount4, "endCashbackAmount");
                                        intRef2.element = Integer.parseInt(endCashbackAmount4);
                                    }
                                }
                                if ((context instanceof V2ScratchCardCarouselActivity) && intRef.element == 0) {
                                    viewFindViewById2.setVisibility(8);
                                    View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_cashback_rewards_label);
                                    Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                                    ((TextView) viewFindViewById3).setVisibility(8);
                                    return;
                                }
                                viewFindViewById2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
                                viewFindViewById2.setVisibility(0);
                                counterAnimationTextView.setVisibility(0);
                                counterAnimationTextView.oyaOvpOs(z10).q1ORKN(500L).rtsRj(viewFindViewById2).mTWLV(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.color_11273F)).uYRSwDm(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10)).qLLw0g(intRef.element, intRef2.element);
                                counterAnimationTextView.jAM6dcNA(new GU39Hcg(scratchCardData, str, intRef, intRef2, function1, view, context));
                            }
                            i10 = Mp.LNd998w.color_FFEE5D;
                            if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                                CommonUtility commonUtility3 = CommonUtility.eszJ2B0a;
                                int i16 = (int) Float.parseFloat(commonUtility3.z3luKc());
                                intRef.element = i16;
                                int i17 = i16 + Integer.parseInt(str2);
                                intRef2.element = i17;
                                scratchCardData.endCashbackAmount = String.valueOf(i17);
                                int i18 = intRef2.element;
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(i18);
                                commonUtility3.asrpyB(sb4.toString());
                            } else if (scratchCardData.isCardViewed) {
                                String endCashbackAmount5 = scratchCardData.endCashbackAmount;
                                Intrinsics.checkNotNullExpressionValue(endCashbackAmount5, "endCashbackAmount");
                                intRef.element = Integer.parseInt(endCashbackAmount5);
                                String endCashbackAmount6 = scratchCardData.endCashbackAmount;
                                Intrinsics.checkNotNullExpressionValue(endCashbackAmount6, "endCashbackAmount");
                                intRef2.element = Integer.parseInt(endCashbackAmount6);
                            }
                            z10 = false;
                        } catch (Exception e10) {
                            e = e10;
                            z10 = false;
                            net.one97.paytm.vipcashback.utils.H8UuVVi.eszJ2B0a("PostTxnUtil", "parseCashbackAmount: failed to parse end cashback amount", e);
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                    if (context instanceof V2ScratchCardCarouselActivity) {
                    }
                    viewFindViewById2.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
                    viewFindViewById2.setVisibility(0);
                    counterAnimationTextView.setVisibility(0);
                    counterAnimationTextView.oyaOvpOs(z10).q1ORKN(500L).rtsRj(viewFindViewById2).mTWLV(fc6oya3h.RFQ3AA8.eLbhX59K(context, Mp.LNd998w.color_11273F)).uYRSwDm(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10)).qLLw0g(intRef.element, intRef2.element);
                    counterAnimationTextView.jAM6dcNA(new GU39Hcg(scratchCardData, str, intRef, intRef2, function1, view, context));
                }

                public final void wtGiK9b(Context context, ScratchCardData scratchCardData, View view, Function1 function1) {
                    ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout1)).setVisibility(8);
                    ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout3)).setVisibility(8);
                    ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout4)).setVisibility(8);
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2);
                    constraintLayout.setVisibility(0);
                    View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.centerLottieAnimation);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById;
                    if (context != null && (context instanceof Activity) && !((Activity) context).isDestroyed()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).aXYSYCVY(), scratchCardData.mThumbnail, null, 2, null).oZ7qYn().gbFHS2(null, new LNd998w(lottieAnimationView));
                    }
                    lottieAnimationView.setAnimation("envelope.json");
                    lottieAnimationView.setSpeed(1.0f);
                    lottieAnimationView.removeAllAnimatorListeners();
                    lottieAnimationView.addAnimatorListener(new N1vNRFSd(scratchCardData, constraintLayout, function1, lottieAnimationView, context));
                    if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                        lottieAnimationView.playAnimation();
                        return;
                    }
                    if (scratchCardData.isCardViewed) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealFrameContainer);
                        constraintLayout2.setVisibility(0);
                        ((ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.dealTopView)).setVisibility(8);
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        Intrinsics.checkNotNull(constraintLayout);
                        Intrinsics.checkNotNull(constraintLayout2);
                        mY3jR.akPTh9t(constraintLayout, constraintLayout2, scratchCardData, function1);
                    }
                }

                public final void yRhi0ouT(ScratchCardData scratchCardData, View view, Context context, Function1 function1) {
                    String str;
                    ScratchCardData scratchCardData2;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    View viewFindViewById = view.findViewById(Mp.W7Cnq5.tv_you_won_text);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.tv_cashback_rewards);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                    View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_cashback_type_label);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                    View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.tv_cashback_rewards_label);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                    if (scratchCardData == null || (str = scratchCardData.originalRedeemptionType) == null) {
                        return;
                    }
                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                    String str9 = "";
                    if (!mY3jR.ivfTYNl().equals(str)) {
                        if (CommonMethods.eszJ2B0a.rCZ0V(str)) {
                            if (Intrinsics.areEqual(str, "GOLDCOINS")) {
                                ((TextView) viewFindViewById).setVisibility(0);
                                GradientTextView gradientTextView = (GradientTextView) viewFindViewById2;
                                gradientTextView.setVisibility(0);
                                String str10 = scratchCardData.mCashBackAmount;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                gradientTextView.setText(str10);
                                TextView textView = (TextView) viewFindViewById3;
                                String str11 = scratchCardData.frontEndRedemptionType;
                                textView.setText(str11 != null ? str11 : "");
                                TextView textView2 = (TextView) viewFindViewById4;
                                textView2.setText(context.getString(Mp.HicDZW.gold_coin_available_coin));
                                gradientTextView.setVisibility(0);
                                textView.setVisibility(0);
                                textView2.setVisibility(0);
                                Db8eU7XV.eszJ2B0a.wZvYQ(view, context, str, str10, scratchCardData, function1);
                                return;
                            }
                            if (Intrinsics.areEqual(str, "COINS")) {
                                ((TextView) viewFindViewById).setVisibility(0);
                                GradientTextView gradientTextView2 = (GradientTextView) viewFindViewById2;
                                gradientTextView2.setVisibility(0);
                                String str12 = scratchCardData.mCashBackAmount;
                                if (str12 == null) {
                                    str12 = "";
                                }
                                gradientTextView2.setText(str12);
                                TextView textView3 = (TextView) viewFindViewById3;
                                String str13 = scratchCardData.frontEndRedemptionType;
                                textView3.setText(str13 != null ? str13 : "");
                                TextView textView4 = (TextView) viewFindViewById4;
                                textView4.setText(context.getString(Mp.HicDZW.cashback_available_point));
                                gradientTextView2.setVisibility(0);
                                textView3.setVisibility(0);
                                textView4.setVisibility(0);
                                Db8eU7XV.eszJ2B0a.wZvYQ(view, context, str, str12, scratchCardData, function1);
                                return;
                            }
                            ((TextView) viewFindViewById).setVisibility(0);
                            GradientTextView gradientTextView3 = (GradientTextView) viewFindViewById2;
                            gradientTextView3.setVisibility(0);
                            String str14 = scratchCardData.mCashBackAmount;
                            if (str14 == null) {
                                str14 = "";
                            }
                            gradientTextView3.setText(context.getString(Mp.HicDZW.rupee_symbol) + str14);
                            gradientTextView3.eLbhX59K(context.getColor(Mp.LNd998w.color_69AD01)).aXYSYCVY(context.getColor(Mp.LNd998w.color_B6EB01));
                            TextView textView5 = (TextView) viewFindViewById3;
                            String str15 = scratchCardData.frontEndRedemptionType;
                            textView5.setText(str15 != null ? str15 : "");
                            TextView textView6 = (TextView) viewFindViewById4;
                            textView6.setText(context.getString(Mp.HicDZW.cashback_total_cashback));
                            gradientTextView3.setVisibility(0);
                            textView5.setVisibility(0);
                            textView6.setVisibility(0);
                            Db8eU7XV.eszJ2B0a.wZvYQ(view, context, mY3jR.eszJ2B0a(), str14, scratchCardData, function1);
                            return;
                        }
                        return;
                    }
                    if ((scratchCardData.childItem == null && scratchCardData.childScratchCardDataItem == null) || (scratchCardData2 = scratchCardData.childScratchCardDataItem) == null || (str2 = scratchCardData2.originalRedeemptionType) == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(str2, "GOLDCOINS")) {
                        ((TextView) viewFindViewById).setVisibility(0);
                        GradientTextView gradientTextView4 = (GradientTextView) viewFindViewById2;
                        gradientTextView4.setVisibility(0);
                        ScratchCardData scratchCardData3 = scratchCardData.childScratchCardDataItem;
                        if (scratchCardData3 == null || (str7 = scratchCardData3.mCashBackAmount) == null) {
                            str7 = "";
                        }
                        gradientTextView4.setText(str7);
                        gradientTextView4.eLbhX59K(context.getColor(Mp.LNd998w.color_69AD01)).aXYSYCVY(context.getColor(Mp.LNd998w.color_B6EB01));
                        TextView textView7 = (TextView) viewFindViewById3;
                        ScratchCardData scratchCardData4 = scratchCardData.childScratchCardDataItem;
                        if (scratchCardData4 != null && (str8 = scratchCardData4.frontEndRedemptionType) != null) {
                            str9 = str8;
                        }
                        textView7.setText(str9);
                        TextView textView8 = (TextView) viewFindViewById4;
                        textView8.setText(context.getString(Mp.HicDZW.gold_coin_available_coin));
                        gradientTextView4.setVisibility(0);
                        textView7.setVisibility(0);
                        textView8.setVisibility(0);
                        Db8eU7XV.eszJ2B0a.wZvYQ(view, context, str2, str7, scratchCardData, function1);
                        return;
                    }
                    if (!Intrinsics.areEqual(str2, mY3jR.eszJ2B0a())) {
                        if (Intrinsics.areEqual(str2, "COINS")) {
                            ((TextView) viewFindViewById).setVisibility(0);
                            GradientTextView gradientTextView5 = (GradientTextView) viewFindViewById2;
                            gradientTextView5.setVisibility(0);
                            ScratchCardData scratchCardData5 = scratchCardData.childScratchCardDataItem;
                            if (scratchCardData5 == null || (str3 = scratchCardData5.mCashBackAmount) == null) {
                                str3 = "";
                            }
                            gradientTextView5.setText(str3);
                            TextView textView9 = (TextView) viewFindViewById3;
                            ScratchCardData scratchCardData6 = scratchCardData.childScratchCardDataItem;
                            if (scratchCardData6 != null && (str4 = scratchCardData6.frontEndRedemptionType) != null) {
                                str9 = str4;
                            }
                            textView9.setText(str9);
                            TextView textView10 = (TextView) viewFindViewById4;
                            textView10.setText(context.getString(Mp.HicDZW.cashback_available_point));
                            gradientTextView5.setVisibility(0);
                            textView9.setVisibility(0);
                            textView10.setVisibility(0);
                            Db8eU7XV.eszJ2B0a.wZvYQ(view, context, str2, str3, scratchCardData, function1);
                            return;
                        }
                        return;
                    }
                    ((TextView) viewFindViewById).setVisibility(0);
                    GradientTextView gradientTextView6 = (GradientTextView) viewFindViewById2;
                    gradientTextView6.setVisibility(0);
                    ScratchCardData scratchCardData7 = scratchCardData.childScratchCardDataItem;
                    if (scratchCardData7 == null || (str5 = scratchCardData7.mCashBackAmount) == null) {
                        str5 = "";
                    }
                    gradientTextView6.setText(context.getString(Mp.HicDZW.rupee_symbol) + str5);
                    gradientTextView6.eLbhX59K(context.getColor(Mp.LNd998w.color_69AD01)).aXYSYCVY(context.getColor(Mp.LNd998w.color_B6EB01));
                    TextView textView11 = (TextView) viewFindViewById3;
                    ScratchCardData scratchCardData8 = scratchCardData.childScratchCardDataItem;
                    if (scratchCardData8 != null && (str6 = scratchCardData8.frontEndRedemptionType) != null) {
                        str9 = str6;
                    }
                    textView11.setText(str9);
                    TextView textView12 = (TextView) viewFindViewById4;
                    textView12.setText(context.getString(Mp.HicDZW.cashback_total_cashback));
                    gradientTextView6.setVisibility(0);
                    textView11.setVisibility(0);
                    textView12.setVisibility(0);
                    Db8eU7XV.eszJ2B0a.wZvYQ(view, context, str2, str5, scratchCardData, function1);
                }

                public final boolean ydGaB1bU(LottieAnimationView lottieAnimationView, LottieAnimationView lottieAnimationView2) {
                    return lottieAnimationView.isAnimating() || lottieAnimationView2.isAnimating();
                }

                public final void yiLiUsMh(TextView textView, float f10, float f11) {
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.setMarginStart(p497q7.Lx1jI.mTWLV(17.0f, textView.getContext()));
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = p497q7.Lx1jI.mTWLV(f10, textView.getContext());
                    layoutParams2.setMarginEnd(p497q7.Lx1jI.mTWLV(17.0f, textView.getContext()));
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = p497q7.Lx1jI.mTWLV(f11, textView.getContext());
                }

                public final void z3luKc(ScratchCardData scratchCardData, Context context, String str) {
                    String str2;
                    if (scratchCardData == null || (str2 = scratchCardData.type) == null) {
                        return;
                    }
                    if ((str2.length() == 0 || !StringsKt.equals("ads", str2, true)) && !StringsKt.equals("Paytm.Ads", str2, false)) {
                        if (str2.length() != 0 && StringsKt.equals("supercash", str2, true) && Intrinsics.areEqual(str, "btn_cta_clicked")) {
                            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "deal_View_Details_clicked", d3penA(Db8eU7XV.eszJ2B0a, scratchCardData, false, 2, null), null, "/cashback-landing", "cashback");
                            return;
                        }
                        return;
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode == 3556653) {
                        if (str.equals("text")) {
                            ArrayList arrayListCeTXybVl = Db8eU7XV.eszJ2B0a.ceTXybVl(scratchCardData, false);
                            if (arrayListCeTXybVl != null) {
                                arrayListCeTXybVl.add("text");
                            }
                            arrayListCeTXybVl.add(scratchCardData.type);
                            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "ads_deal_rendering_failed", arrayListCeTXybVl, null, "/cashback-landing", "cashback");
                            return;
                        }
                        return;
                    }
                    if (iHashCode != 100313435) {
                        if (iHashCode == 1228397461 && str.equals("btn_cta_clicked")) {
                            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "ads_deal_CTA_clicked", d3penA(Db8eU7XV.eszJ2B0a, scratchCardData, false, 2, null), null, "/cashback-landing", "cashback");
                            return;
                        }
                        return;
                    }
                    if (str.equals("image")) {
                        ArrayList arrayListCeTXybVl2 = Db8eU7XV.eszJ2B0a.ceTXybVl(scratchCardData, false);
                        if (arrayListCeTXybVl2 != null) {
                            arrayListCeTXybVl2.add("image");
                        }
                        arrayListCeTXybVl2.add(scratchCardData.type);
                        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "ads_deal_rendering_failed", arrayListCeTXybVl2, null, "/cashback-landing", "cashback");
                    }
                }

                public final void zgyCN88q(View view, ScratchCardData mCardInfo, Function1 function1) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
                    ConstraintLayout constraintLayout = mCardInfo.childScratchCardDataItem != null ? (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealFrameContainer) : (ConstraintLayout) ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_layout2)).findViewById(Mp.W7Cnq5.dealFrameContainer);
                    TextView textView = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.iDoNotWantThisDealText);
                    TextView textView2 = (TextView) constraintLayout.findViewById(Mp.W7Cnq5.save_to_voucher_text);
                    textView.setVisibility(8);
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) constraintLayout.findViewById(Mp.W7Cnq5.saveVoucherLottie));
                    textView2.setVisibility(0);
                    Button button = (Button) constraintLayout.findViewById(Mp.W7Cnq5.saveDealButton);
                    CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                    Context context = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    button.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_66FFFFFF, 55.0f, 55.0f));
                    textView2.setText(constraintLayout.getContext().getString(Mp.HicDZW.cashback_saved_voucher));
                    textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(constraintLayout.getContext(), Mp.LNd998w.white));
                    textView2.setCompoundDrawablesWithIntrinsicBounds(fc6oya3h.RFQ3AA8.osx7Pl0E(constraintLayout.getContext(), Mp.XbU7b.ic_saved_voucher_tick), (Drawable) null, (Drawable) null, (Drawable) null);
                }

                public MY3jR() {
                }

                public static final void oqgjooY(final ScratchCardData scratchCardData, final ConstraintLayout constraintLayout, View view) {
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
                    Context context = constraintLayout.getContext();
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
                    arrayList.add(str3 != null ? str3 : "");
                    Unit unit = Unit.INSTANCE;
                    xbU7b.mnnFu(context, "cashback_offers", "ads_deal_CTA_clicked", arrayList, "/cashback-landing", "cashback");
                    MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                    Context context2 = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                    mY3jR.eImdmIyv(context2, commonUtility.uTIfLNK0(scratchCardData.onClickBeacon), null, new Zp.MY3jR(), new Function1() { // from class: net.one97.paytm.vipcashback.fragment.BgOcqi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Db8eU7XV.MY3jR.htsFy(constraintLayout, scratchCardData, (IJRPaytmDataModel) obj);
                        }
                    }, new Function2() { // from class: net.one97.paytm.vipcashback.fragment.FsJiNjAN
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Db8eU7XV.MY3jR.dhljW(constraintLayout, scratchCardData, (NetworkCustomError) obj, ((Integer) obj2).intValue());
                        }
                    });
                    CPitRVD cPitRVDEszJ2B0a = CPitRVD.INSTANCE.eszJ2B0a(scratchCardData);
                    Context context3 = constraintLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    AppCompatActivity appCompatActivityUYRSwDm = commonUtility.uYRSwDm(context3);
                    if (appCompatActivityUYRSwDm == null || (supportFragmentManager = appCompatActivityUYRSwDm.getSupportFragmentManager()) == null) {
                        return;
                    }
                    cPitRVDEszJ2B0a.show(supportFragmentManager, qYkcJkCHDCbfS.LmnlbRJrD);
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class N1vNRFSd implements Animator.AnimatorListener {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ Function1 eLbhX59K;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;
                    public final /* synthetic */ Context ivfTYNl;
                    public final /* synthetic */ LottieAnimationView zDWsfFRp;

                    public N1vNRFSd(ScratchCardData scratchCardData, ConstraintLayout constraintLayout, Function1 function1, LottieAnimationView lottieAnimationView, Context context) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                        this.eLbhX59K = function1;
                        this.zDWsfFRp = lottieAnimationView;
                        this.ivfTYNl = context;
                    }

                    public static final void eLbhX59K(final ScratchCardData scratchCardData, final ConstraintLayout constraintLayout, final Function1 function1, final LottieAnimationView lottieAnimationView, Context context) {
                        String str = scratchCardData.originalRedeemptionType;
                        if (str != null) {
                            if ("SUPERCASH_GAME".equals(str)) {
                                ((TextView) constraintLayout.findViewById(Mp.W7Cnq5.tv_voucher_label)).setVisibility(4);
                                constraintLayout.findViewById(Mp.W7Cnq5.counterViewLine).setVisibility(4);
                                ((CounterAnimationTextView) constraintLayout.findViewById(Mp.W7Cnq5.counterView)).setVisibility(4);
                                if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.IJQvNt
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Db8eU7XV.MY3jR.N1vNRFSd.zDWsfFRp(lottieAnimationView, constraintLayout, scratchCardData, function1);
                                        }
                                    }, 100L);
                                    return;
                                }
                                if (scratchCardData.isCardViewed) {
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealFrameContainer);
                                    constraintLayout2.setVisibility(0);
                                    MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                                    Intrinsics.checkNotNull(constraintLayout);
                                    Intrinsics.checkNotNull(constraintLayout2);
                                    mY3jR.akPTh9t(constraintLayout, constraintLayout2, scratchCardData, function1);
                                    return;
                                }
                                return;
                            }
                            ((TextView) constraintLayout.findViewById(Mp.W7Cnq5.tv_voucher_label)).setVisibility(0);
                            int i10 = Mp.W7Cnq5.counterViewLine;
                            View viewFindViewById = constraintLayout.findViewById(i10);
                            viewFindViewById.setVisibility(0);
                            int i11 = Mp.LNd998w.color_00B8F5;
                            viewFindViewById.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
                            CounterAnimationTextView counterAnimationTextView = (CounterAnimationTextView) constraintLayout.findViewById(Mp.W7Cnq5.counterView);
                            Ref.IntRef intRef = new Ref.IntRef();
                            Ref.IntRef intRef2 = new Ref.IntRef();
                            if (scratchCardData.isCardScratched && !scratchCardData.isCardViewed) {
                                CommonUtility commonUtility = CommonUtility.eszJ2B0a;
                                intRef.element = Integer.parseInt(commonUtility.aNB31q());
                                if (scratchCardData.addToMyVoucher) {
                                    intRef2.element = Integer.parseInt(commonUtility.aNB31q());
                                } else {
                                    intRef2.element = Integer.parseInt(commonUtility.aNB31q()) + 1;
                                }
                                scratchCardData.endCashbackAmount = String.valueOf(intRef2.element);
                                int i12 = intRef2.element;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(i12);
                                commonUtility.aB0u11(sb2.toString());
                            } else if (scratchCardData.isCardViewed) {
                                String endCashbackAmount = scratchCardData.endCashbackAmount;
                                Intrinsics.checkNotNullExpressionValue(endCashbackAmount, "endCashbackAmount");
                                intRef.element = Integer.parseInt(endCashbackAmount);
                                String endCashbackAmount2 = scratchCardData.endCashbackAmount;
                                Intrinsics.checkNotNullExpressionValue(endCashbackAmount2, "endCashbackAmount");
                                intRef2.element = Integer.parseInt(endCashbackAmount2);
                            }
                            counterAnimationTextView.setVisibility(0);
                            CounterAnimationTextView counterAnimationTextViewOyaOvpOs = counterAnimationTextView.oyaOvpOs(false);
                            View viewFindViewById2 = constraintLayout.findViewById(i10);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                            counterAnimationTextViewOyaOvpOs.rtsRj(viewFindViewById2).q1ORKN(500L).mTWLV(fc6oya3h.RFQ3AA8.eLbhX59K(counterAnimationTextView.getContext(), Mp.LNd998w.color_11273F)).uYRSwDm(fc6oya3h.RFQ3AA8.eLbhX59K(counterAnimationTextView.getContext(), i11)).qLLw0g(intRef.element, intRef2.element);
                            counterAnimationTextView.jAM6dcNA(new C2093MY3jR(scratchCardData, intRef, intRef2, function1, constraintLayout, counterAnimationTextView));
                        }
                    }

                    public static final void zDWsfFRp(LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, ScratchCardData scratchCardData, Function1 function1) {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(lottieAnimationView.getContext(), Mp.MY3jR.bottom_up);
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealFrameContainer);
                        constraintLayout2.startAnimation(animationLoadAnimation);
                        constraintLayout2.setVisibility(0);
                        ((ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.dealTopView)).setVisibility(8);
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        Intrinsics.checkNotNull(constraintLayout);
                        Intrinsics.checkNotNull(constraintLayout2);
                        mY3jR.akPTh9t(constraintLayout, constraintLayout2, scratchCardData, function1);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Handler handler = new Handler(Looper.getMainLooper());
                        final ScratchCardData scratchCardData = this.eszJ2B0a;
                        final ConstraintLayout constraintLayout = this.aXYSYCVY;
                        final Function1 function1 = this.eLbhX59K;
                        final LottieAnimationView lottieAnimationView = this.zDWsfFRp;
                        final Context context = this.ivfTYNl;
                        handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.CuakH3s9
                            @Override // java.lang.Runnable
                            public final void run() {
                                Db8eU7XV.MY3jR.N1vNRFSd.eLbhX59K(scratchCardData, constraintLayout, function1, lottieAnimationView, context);
                            }
                        }, 800L);
                    }

                    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.fragment.Db8eU7XV$MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C2093MY3jR implements CounterAnimationTextView.AAnYcst {
                        public final /* synthetic */ Ref.IntRef aXYSYCVY;
                        public final /* synthetic */ Ref.IntRef eLbhX59K;
                        public final /* synthetic */ ScratchCardData eszJ2B0a;
                        public final /* synthetic */ ConstraintLayout ivfTYNl;
                        public final /* synthetic */ CounterAnimationTextView osx7Pl0E;
                        public final /* synthetic */ Function1 zDWsfFRp;

                        public C2093MY3jR(ScratchCardData scratchCardData, Ref.IntRef intRef, Ref.IntRef intRef2, Function1 function1, ConstraintLayout constraintLayout, CounterAnimationTextView counterAnimationTextView) {
                            this.eszJ2B0a = scratchCardData;
                            this.aXYSYCVY = intRef;
                            this.eLbhX59K = intRef2;
                            this.zDWsfFRp = function1;
                            this.ivfTYNl = constraintLayout;
                            this.osx7Pl0E = counterAnimationTextView;
                        }

                        public static final void zDWsfFRp(CounterAnimationTextView counterAnimationTextView, ConstraintLayout constraintLayout, ScratchCardData scratchCardData, Function1 function1) {
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(counterAnimationTextView.getContext(), Mp.MY3jR.bottom_up);
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealFrameContainer);
                            constraintLayout2.startAnimation(animationLoadAnimation);
                            constraintLayout2.setVisibility(0);
                            ((ImageView) constraintLayout2.findViewById(Mp.W7Cnq5.dealTopView)).setVisibility(8);
                            MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                            Intrinsics.checkNotNull(constraintLayout);
                            Intrinsics.checkNotNull(constraintLayout2);
                            mY3jR.akPTh9t(constraintLayout, constraintLayout2, scratchCardData, function1);
                        }

                        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
                        public void aXYSYCVY(Object obj) {
                            ScratchCardData scratchCardData = this.eszJ2B0a;
                            if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                                if (scratchCardData.isCardViewed) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) this.ivfTYNl.findViewById(Mp.W7Cnq5.dealFrameContainer);
                                    constraintLayout.setVisibility(0);
                                    MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                                    ConstraintLayout constraintLayout2 = this.ivfTYNl;
                                    Intrinsics.checkNotNull(constraintLayout2);
                                    Intrinsics.checkNotNull(constraintLayout);
                                    mY3jR.akPTh9t(constraintLayout2, constraintLayout, this.eszJ2B0a, this.zDWsfFRp);
                                    return;
                                }
                                return;
                            }
                            Zp.AAnYcst aAnYcst = new Zp.AAnYcst(this.eszJ2B0a.originalRedeemptionType, Integer.valueOf(this.aXYSYCVY.element), Integer.valueOf(this.eLbhX59K.element), Boolean.TRUE, this.eszJ2B0a);
                            Function1 function1 = this.zDWsfFRp;
                            if (function1 != null) {
                                function1.invoke(aAnYcst);
                            }
                            Handler handler = new Handler(Looper.getMainLooper());
                            final CounterAnimationTextView counterAnimationTextView = this.osx7Pl0E;
                            final ConstraintLayout constraintLayout3 = this.ivfTYNl;
                            final ScratchCardData scratchCardData2 = this.eszJ2B0a;
                            final Function1 function2 = this.zDWsfFRp;
                            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.D4KLUvX
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Db8eU7XV.MY3jR.N1vNRFSd.C2093MY3jR.zDWsfFRp(counterAnimationTextView, constraintLayout3, scratchCardData2, function2);
                                }
                            }, 100L);
                        }

                        @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
                        public void eszJ2B0a(Object obj) {
                        }
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class GU39Hcg implements CounterAnimationTextView.AAnYcst {
                    public final /* synthetic */ String aXYSYCVY;
                    public final /* synthetic */ Context dUI84;
                    public final /* synthetic */ Ref.IntRef eLbhX59K;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;
                    public final /* synthetic */ Function1 ivfTYNl;
                    public final /* synthetic */ View osx7Pl0E;
                    public final /* synthetic */ Ref.IntRef zDWsfFRp;

                    public GU39Hcg(ScratchCardData scratchCardData, String str, Ref.IntRef intRef, Ref.IntRef intRef2, Function1 function1, View view, Context context) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = str;
                        this.eLbhX59K = intRef;
                        this.zDWsfFRp = intRef2;
                        this.ivfTYNl = function1;
                        this.osx7Pl0E = view;
                        this.dUI84 = context;
                    }

                    @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
                    public void aXYSYCVY(Object obj) {
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        if (!scratchCardData.isCardScratched || scratchCardData.isCardViewed) {
                            return;
                        }
                        if ((scratchCardData != null ? scratchCardData.childScratchCardDataItem : null) == null) {
                            Zp.AAnYcst aAnYcst = new Zp.AAnYcst(this.aXYSYCVY, Integer.valueOf(this.eLbhX59K.element), Integer.valueOf(this.zDWsfFRp.element), Boolean.TRUE, this.eszJ2B0a);
                            Db8eU7XV.eszJ2B0a.ajI4U(this.eszJ2B0a, true);
                            Function1 function1 = this.ivfTYNl;
                            if (function1 != null) {
                                function1.invoke(aAnYcst);
                                return;
                            }
                            return;
                        }
                        Zp.AAnYcst aAnYcst2 = new Zp.AAnYcst(this.aXYSYCVY, Integer.valueOf(this.eLbhX59K.element), Integer.valueOf(this.zDWsfFRp.element), Boolean.TRUE, this.eszJ2B0a);
                        Function1 function2 = this.ivfTYNl;
                        if (function2 != null) {
                            function2.invoke(aAnYcst2);
                        }
                        ScratchCardData scratchCardData2 = this.eszJ2B0a;
                        if ((scratchCardData2 != null ? scratchCardData2.childScratchCardDataItem : null) == null || scratchCardData2 == null || scratchCardData2.isDealCardAnimationPlayed) {
                            return;
                        }
                        Db8eU7XV.eszJ2B0a.jdF33N(this.osx7Pl0E, this.dUI84, scratchCardData2, this.ivfTYNl);
                    }

                    @Override // net.one97.paytm.v2.features.scratchcard.v2.CounterAnimationTextView.AAnYcst
                    public void eszJ2B0a(Object obj) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class LNd998w implements B7.RFQ3AA8 {
                    public final /* synthetic */ LottieAnimationView eszJ2B0a;

                    public LNd998w(LottieAnimationView lottieAnimationView) {
                        this.eszJ2B0a = lottieAnimationView;
                    }

                    public static final void eLbhX59K(Bitmap bitmap, LottieAnimationView lottieAnimationView, com.airbnb.lottie.HicDZW hicDZW) {
                        lottieAnimationView.updateBitmap("image_0", bitmap != null ? Bitmap.createScaledBitmap(bitmap, p497q7.SFMiYa.NO_COST_EMI_REQUEST, p497q7.SFMiYa.NO_COST_EMI_REQUEST, false) : null);
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
                        final LottieAnimationView lottieAnimationView = this.eszJ2B0a;
                        lottieAnimationView.addLottieOnCompositionLoadedListener(new com.airbnb.lottie.BgOcqi() { // from class: net.one97.paytm.vipcashback.fragment.Q5YIo
                            @Override // com.airbnb.lottie.BgOcqi
                            public final void nuVNgEgU(com.airbnb.lottie.HicDZW hicDZW) {
                                Db8eU7XV.MY3jR.LNd998w.eLbhX59K(bitmap, lottieAnimationView, hicDZW);
                            }
                        });
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class XbU7b implements Animator.AnimatorListener {
                    public final /* synthetic */ ScratchCardData aXYSYCVY;
                    public final /* synthetic */ Function1 eLbhX59K;
                    public final /* synthetic */ View eszJ2B0a;

                    public XbU7b(View view, ScratchCardData scratchCardData, Function1 function1) {
                        this.eszJ2B0a = view;
                        this.aXYSYCVY = scratchCardData;
                        this.eLbhX59K = function1;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ScratchCardData scratchCardData;
                        String str;
                        Function1 function1;
                        this.eszJ2B0a.setVisibility(8);
                        ScratchCardData scratchCardData2 = this.aXYSYCVY;
                        if (scratchCardData2 == null || (scratchCardData = scratchCardData2.childScratchCardDataItem) == null || (str = scratchCardData.originalRedeemptionType) == null) {
                            return;
                        }
                        if (Intrinsics.areEqual(str, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.eszJ2B0a())) {
                            Function1 function2 = this.eLbhX59K;
                            if (function2 != null) {
                                function2.invoke(new Zp.AAnYcst(str, 0, 0, Boolean.FALSE, this.aXYSYCVY));
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(str, "COINS")) {
                            Function1 function3 = this.eLbhX59K;
                            if (function3 != null) {
                                function3.invoke(new Zp.AAnYcst(str, 0, 0, Boolean.FALSE, this.aXYSYCVY));
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(str, "GOLDCOINS") || (function1 = this.eLbhX59K) == null) {
                            return;
                        }
                        function1.invoke(new Zp.AAnYcst(str, 0, 0, Boolean.FALSE, this.aXYSYCVY));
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
                public static final class Bv3FS implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public Bv3FS(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class Gyx10a implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public Gyx10a(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class HicDZW implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public HicDZW(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class JQAVH implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public JQAVH(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class Lx1jI implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public Lx1jI(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class NUIvmoc implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public NUIvmoc(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class RFQ3AA8 implements B7.RFQ3AA8 {
                    public final /* synthetic */ ScratchCardData aXYSYCVY;
                    public final /* synthetic */ TextView eszJ2B0a;

                    public RFQ3AA8(TextView textView, ScratchCardData scratchCardData) {
                        this.eszJ2B0a = textView;
                        this.aXYSYCVY = scratchCardData;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        TextView textView = this.eszJ2B0a;
                        Intrinsics.checkNotNull(textView);
                        ScratchCardData scratchCardData = this.aXYSYCVY;
                        mY3jR.jNLC3lHE(textView, scratchCardData != null ? scratchCardData.redemptionCTA : null, scratchCardData != null ? scratchCardData.redemptionCTADeeplink : null, scratchCardData);
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class SFMiYa implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public SFMiYa(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class U080F implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public U080F(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class VI3TfJlk implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public VI3TfJlk(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }

                /* JADX INFO: compiled from: Obfuscated */
                public static final class VVpVRy implements B7.RFQ3AA8 {
                    public final /* synthetic */ ConstraintLayout aXYSYCVY;
                    public final /* synthetic */ ScratchCardData eszJ2B0a;

                    public VVpVRy(ScratchCardData scratchCardData, ConstraintLayout constraintLayout) {
                        this.eszJ2B0a = scratchCardData;
                        this.aXYSYCVY = constraintLayout;
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception exc) {
                        MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                        ScratchCardData scratchCardData = this.eszJ2B0a;
                        Context context = this.aXYSYCVY.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        mY3jR.z3luKc(scratchCardData, context, "image");
                    }

                    @Override // B7.RFQ3AA8
                    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
                    }
                }
            }
        }
