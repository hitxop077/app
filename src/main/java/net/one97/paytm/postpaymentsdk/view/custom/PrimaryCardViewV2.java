package net.one97.paytm.postpaymentsdk.view.custom;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\rJ\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010\u0013J\u000f\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010\rJ)\u0010/\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0002¢\u0006\u0004\b:\u0010\rJ\u0015\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u000b2\b\b\u0002\u0010G\u001a\u000201¢\u0006\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020R8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/PrimaryCardViewV2;", "Landroidx/cardview/widget/CardView;", "Lnet/one97/paytm/postpaymentsdk/view/custom/Ln4GY;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "bsO5Vo", "()V", "sgXstV", "d3penA", "", "referenceNo", "eImdmIyv", "(Ljava/lang/String;)V", "wtGiK9b", "ceTXybVl", "egsKh", "fk0tr", "gA0EO", "eTQUrp", "(Landroid/content/Context;)V", "", "getVibrationDuration", "()J", "getVibrationIntensityV2", "()I", "fIz14cTt", "", "it", HawkEyeUtils.FILE_NAME, "jdF33N", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "z3luKc", "sparkFileText", "aNB31q", "ydGaB1bU", "Landroid/widget/TextView;", "textView", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "position", "oyaOvpOs", "(Landroid/widget/TextView;Lnet/one97/paytm/postpaymentsdk/model/CTA;I)V", "", "nyeBEo", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;)Z", "sMxPLer", "(Landroid/widget/TextView;Lnet/one97/paytm/postpaymentsdk/model/CTA;)V", "color", "Landroid/graphics/drawable/Drawable;", "mK94T", "(I)Landroid/graphics/drawable/Drawable;", "m7KrVcu", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "sharedViewModel", "setEventViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "setAnalyticsViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "setData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "makeBlueStripVisible", "setBottomStripSeparator", "(Z)V", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "zigsCJW", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "ca3iT", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "Lnet/one97/paytm/postpaymentsdk/view/custom/EqoNERY;", "bBHqyf", "Lkotlin/Lazy;", "getStickyAnchors", "()Lnet/one97/paytm/postpaymentsdk/view/custom/EqoNERY;", "stickyAnchors", "LTk/PGzD6265;", "xnFvJEz", "getBinding", "()LTk/PGzD6265;", "binding", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrimaryCardViewV2 extends CardView implements Ln4GY {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy stickyAnchors;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardViewV2 njNibPNp;

            public MY3jR(PrimaryCardViewV2 primaryCardViewV2) {
                this.njNibPNp = primaryCardViewV2;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    this.njNibPNp.fk0tr();
                }
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardViewV2.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardViewV2.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (successLvAnimationStatus = postPaymentEventSharedViewModel.getSuccessLvAnimationStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardViewV2.this);
                this.label = 1;
                if (successLvAnimationStatus.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $eventName;
            final /* synthetic */ String $fileName;
            final /* synthetic */ String $fileText;
            int label;
            final /* synthetic */ PrimaryCardViewV2 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PrimaryCardViewV2 primaryCardViewV2, String str, String str2, String str3, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = primaryCardViewV2;
                this.$fileText = str;
                this.$eventName = str2;
                this.$fileName = str3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(PrimaryCardViewV2 primaryCardViewV2, String str, Throwable th2) throws wndzh.MY3jR {
                Intrinsics.checkNotNull(th2);
                primaryCardViewV2.jdF33N(th2, str);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$fileText, this.$eventName, this.$fileName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws wndzh.MY3jR {
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
                kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.this$0.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (showTickAnimation = postPaymentEventSharedViewModel.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
                    this.this$0.getBinding().kEFka3.setVisibility(4);
                } else {
                    this.this$0.getBinding().kEFka3.setVisibility(0);
                }
                try {
                    this.this$0.getBinding().kEFka3.setAnimationFromJson(this.$fileText, null);
                    this.this$0.getBinding().kEFka3.setRepeatCount(-1);
                    LottieAnimationView lottieAnimationView = this.this$0.getBinding().kEFka3;
                    final PrimaryCardViewV2 primaryCardViewV2 = this.this$0;
                    final String str = this.$fileName;
                    lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: net.one97.paytm.postpaymentsdk.view.custom.W8ZYB
                        @Override // com.airbnb.lottie.YcaGN
                        public final void onResult(Object obj2) throws wndzh.MY3jR {
                            PrimaryCardViewV2.GU39Hcg.MY3jR.invokeSuspend$lambda$0(primaryCardViewV2, str, (Throwable) obj2);
                        }
                    });
                    this.this$0.getBinding().kEFka3.playAnimation();
                    if (this.$eventName.length() != 0 && (postPaymentAnalyticsViewModel = this.this$0.analyticsViewModel) != null) {
                        Context context = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.jG8vLKI(context, this.this$0.uiDataModel, this.$eventName);
                    }
                } catch (Exception e10) {
                    this.this$0.jdF33N(e10, this.$fileName);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = PrimaryCardViewV2.this.new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context context = PrimaryCardViewV2.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pairN84TFkA9 = mY3jR.n84TFkA9(context);
            String str = (String) pairN84TFkA9.getFirst();
            String str2 = (String) pairN84TFkA9.getSecond();
            Context context2 = PrimaryCardViewV2.this.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (mY3jR.qLLw0g(context2, str)) {
                String strUYRSwDm = mY3jR.uYRSwDm(PrimaryCardViewV2.this.getContext(), str);
                if (!TextUtils.isEmpty(strUYRSwDm)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(PrimaryCardViewV2.this, strUYRSwDm, str2, str, null), 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $fileName;
        final /* synthetic */ Context $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$it = context;
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$it, this.$fileName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context context = this.$it;
            Intrinsics.checkNotNull(context);
            mY3jR.zPJpxWz(context, this.$fileName);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ PrimaryCardViewV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, PrimaryCardViewV2 primaryCardViewV2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = primaryCardViewV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object systemService = this.$context.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            Vibrator vibrator = (Vibrator) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(this.this$0.getVibrationDuration(), this.this$0.getVibrationIntensityV2()));
            } else {
                vibrator.vibrate(this.this$0.getVibrationDuration());
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.this$0.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                postPaymentAnalyticsViewModel.aaT6EaG(this.this$0.uiDataModel, this.this$0.getVibrationIntensityV2(), this.$context);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardViewV2.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            N1vNRFSd n1vNRFSd;
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                Context context = PrimaryCardViewV2.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strRtsRj = p266il.MY3jR.eszJ2B0a.rtsRj();
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = PrimaryCardViewV2.this.analyticsViewModel;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = PrimaryCardViewV2.this.uiDataModel;
                this.label = 1;
                n1vNRFSd = this;
                obj = o5z56vt6.vtWRdB6(context, strRtsRj, postPaymentAnalyticsViewModel2, postPaymentTransactionUIDataModel, n1vNRFSd);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n1vNRFSd = this;
            }
            if (((Boolean) obj).booleanValue() && (postPaymentAnalyticsViewModel = PrimaryCardViewV2.this.analyticsViewModel) != null) {
                Context context2 = PrimaryCardViewV2.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                postPaymentAnalyticsViewModel.ywA25jds(context2, PrimaryCardViewV2.this.uiDataModel);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardViewV2 njNibPNp;

            public MY3jR(PrimaryCardViewV2 primaryCardViewV2) {
                this.njNibPNp = primaryCardViewV2;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                    LottieAnimationView successLv = this.njNibPNp.getBinding().kEFka3;
                    Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
                    mY3jR.qLLw0g(successLv);
                    this.njNibPNp.fIz14cTt();
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardViewV2.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardViewV2.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (showTickAnimation = postPaymentEventSharedViewModel.getShowTickAnimation()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardViewV2.this);
                this.label = 1;
                if (showTickAnimation.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Animator.AnimatorListener {
        public final /* synthetic */ LottieAnimationView eszJ2B0a;

        public W7Cnq5(LottieAnimationView lottieAnimationView) {
            this.eszJ2B0a = lottieAnimationView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.removeAllAnimatorListeners();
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
    public static final class XbU7b implements B7.RFQ3AA8 {
        public XbU7b() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            TextView receiverInstrumentDescTv = PrimaryCardViewV2.this.getBinding().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            o5z56vt6.uTIfLNK0(drawable, receiverInstrumentDescTv, PrimaryCardViewV2.this.eventViewModel);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = PrimaryCardViewV2.this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context = PrimaryCardViewV2.this.getContext();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = PrimaryCardViewV2.this.uiDataModel;
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, context, PostPaymentConstants.HAWK_PPS_SCREEN, "PrimaryCard", "setReceiverInstrumentIcon failed with url = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null), null, null, null, 112, null);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardViewV2(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void aNB31q(String sparkFileText) {
        LottieAnimationView lottieAnimationView = getBinding().pz7TsV;
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setRepeatCount(50);
        lottieAnimationView.setAnimationFromJson(sparkFileText, null);
        lottieAnimationView.addAnimatorListener(new W7Cnq5(lottieAnimationView));
        lottieAnimationView.playAnimation();
    }

    public static final Tk.PGzD6265 c1pvtY(Context context, PrimaryCardViewV2 primaryCardViewV2) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return Tk.PGzD6265.eLbhX59K(((LayoutInflater) systemService).cloneInContext(new ContextThemeWrapper(context, Kc.Lx1jI.Theme_Paytm_Pro_Light_NoActionBar)), primaryCardViewV2, true);
    }

    private final void ceTXybVl() {
        SpannableString bankInstrumentDesSpannable;
        String bankInstrumentDesString;
        String receiverInstrumentDesc;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String string = null;
        String string2 = (postPaymentTransactionUIDataModel == null || (receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
        if (string2 == null || string2.length() == 0) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView receiverInstrumentDescTv = getBinding().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            mY3jR.eszJ2B0a(receiverInstrumentDescTv);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        TextView receiverInstrumentDescTv2 = getBinding().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv2, "receiverInstrumentDescTv");
        mY3jR2.qLLw0g(receiverInstrumentDescTv2);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getBankInstrumentDesSpannable() : null) != null) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            if (Intrinsics.areEqual((postPaymentEventSharedViewModel2 == null || (bankInstrumentDesString = postPaymentEventSharedViewModel2.getBankInstrumentDesString()) == null) ? null : StringsKt.trim((CharSequence) bankInstrumentDesString).toString(), string2)) {
                TextView textView = getBinding().xnFvJEz;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                textView.setText(postPaymentEventSharedViewModel3 != null ? postPaymentEventSharedViewModel3.getBankInstrumentDesSpannable() : null);
                TextView textView2 = getBinding().xnFvJEz;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel4 = this.eventViewModel;
                if (postPaymentEventSharedViewModel4 != null && (bankInstrumentDesSpannable = postPaymentEventSharedViewModel4.getBankInstrumentDesSpannable()) != null) {
                    string = bankInstrumentDesSpannable.toString();
                }
                textView2.setContentDescription(string);
                return;
            }
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel5 = this.eventViewModel;
        if (postPaymentEventSharedViewModel5 != null) {
            postPaymentEventSharedViewModel5.saveBankInstrumentDesString$PaytmPps_release(string2 == null ? "" : string2);
        }
        p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
        TextView receiverInstrumentDescTv3 = getBinding().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv3, "receiverInstrumentDescTv");
        n1vNRFSd.oZ7qYn(receiverInstrumentDescTv3, string2, p297jl.W7Cnq5.PRIMARY_CARD);
        egsKh();
    }

    private final void egsKh() {
        String receiverInstrumentLogoUrl;
        Integer receiverInstrumentLogoRes;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            String receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc();
            String string = receiverInstrumentDesc != null ? StringsKt.trim((CharSequence) receiverInstrumentDesc).toString() : null;
            if (string == null || string.length() == 0) {
                return;
            }
            if (postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes() != null && ((receiverInstrumentLogoRes = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes()) == null || receiverInstrumentLogoRes.intValue() != 0)) {
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes().intValue());
                net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                TextView receiverInstrumentDescTv = getBinding().xnFvJEz;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
                o5z56vt6.uTIfLNK0(drawableOsx7Pl0E, receiverInstrumentDescTv, this.eventViewModel);
                return;
            }
            String receiverInstrumentLogoUrl2 = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl();
            String string2 = receiverInstrumentLogoUrl2 != null ? StringsKt.trim((CharSequence) receiverInstrumentLogoUrl2).toString() : null;
            if (string2 == null || string2.length() == 0 || (receiverInstrumentLogoUrl = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl()) == null) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), receiverInstrumentLogoUrl, null, 2, null).gbFHS2(null, new XbU7b());
        }
    }

    public static final void f4bPf(PrimaryCardViewV2 primaryCardViewV2, String str, View view) {
        primaryCardViewV2.eImdmIyv(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fIz14cTt() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new GU39Hcg(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fk0tr() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.getHasSuccessActionPlayed();
        }
        synchronized (this) {
            try {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
                if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS) {
                    fIz14cTt();
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
                    if (postPaymentEventSharedViewModel2 != null && !postPaymentEventSharedViewModel2.getHasSuccessActionPlayed()) {
                        p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (mY3jR.eszJ2B0a(context)) {
                            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                            if (postPaymentEventSharedViewModel3 != null) {
                                postPaymentEventSharedViewModel3.updateSuccessActionPlayed$PaytmPps_release(true);
                            }
                            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel4 = this.eventViewModel;
                            if (postPaymentEventSharedViewModel4 != null) {
                                postPaymentEventSharedViewModel4.updateSuccessAnimationStatus$PaytmPps_release(false);
                            }
                            gA0EO();
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            eTQUrp(context2);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void gA0EO() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new N1vNRFSd(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getVibrationDuration() {
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (mY3jR.nyeBEo() == 0) {
            return 50L;
        }
        return mY3jR.nyeBEo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getVibrationIntensityV2() {
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (mY3jR.wtGiK9b() == 0) {
            return 50;
        }
        return mY3jR.wtGiK9b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jdF33N(Throwable it2, String fileName) throws wndzh.MY3jR {
        it2.getMessage();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new LNd998w(getContext(), fileName, null), 3, null);
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: startSuccessAnim() :: exception : " + it2.getMessage(), null, null, null, 48, null);
    }

    public static final void myMyVU(PrimaryCardViewV2 primaryCardViewV2, String str, View view) {
        primaryCardViewV2.eImdmIyv(str);
    }

    public static final void n84TFkA9(PrimaryCardViewV2 primaryCardViewV2, CTA cta, int i10, View view) {
        CTA cta2;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardViewV2.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = primaryCardViewV2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cta2 = cta;
            PostPaymentAnalyticsViewModel.uGNMI(postPaymentAnalyticsViewModel, cta2, context, primaryCardViewV2.uiDataModel, i10, null, 16, null);
        } else {
            cta2 = cta;
        }
        if (StringsKt.equals(cta2.getLabel(), "SHARE", true)) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardViewV2.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.sharedCtaClicked$PaytmPps_release(cta2);
                return;
            }
            return;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = primaryCardViewV2.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.ctaClicked$PaytmPps_release(cta2);
        }
    }

    private final void oyaOvpOs(TextView textView, final CTA cta, final int position) {
        Drawable drawableNCkWf;
        kotlinx.coroutines.flow.CWlPQz9u isPredefinedTxnIdFlow;
        if (cta != null) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            String deeplink = cta.getDeeplink();
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            boolean z10 = false;
            if (postPaymentEventSharedViewModel != null && (isPredefinedTxnIdFlow = postPaymentEventSharedViewModel.getIsPredefinedTxnIdFlow()) != null && ((Boolean) isPredefinedTxnIdFlow.getValue()).booleanValue()) {
                z10 = true;
            }
            if (!o5z56vt6.ueK9oLv(deeplink, z10)) {
                p236hl.MY3jR.eszJ2B0a.eszJ2B0a(textView);
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            boolean zIsSuccessScreenRevampEnabled = o5z56vt6.isSuccessScreenRevampEnabled(context, this.uiDataModel);
            if (StringsKt.equals(cta.getDeeplink(), "SHARE_RECEIPT", true) && Wk.MY3jR.eszJ2B0a.zgyCN88q()) {
                if (zIsSuccessScreenRevampEnabled && cta.getTheme() == PostPaymentCTATheme.PRIMARY_CIRCULAR_RECT_GREEN) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    drawableNCkWf = o5z56vt6.nZaGFW(context2);
                } else {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    drawableNCkWf = o5z56vt6.nCkWf(context3);
                }
                if (drawableNCkWf != null) {
                    textView.setCompoundDrawablePadding(getResources().getDimensionPixelSize(Sk.RFQ3AA8.dimen_5dp));
                    textView.setCompoundDrawables(drawableNCkWf, null, null, null);
                }
            }
            if (zIsSuccessScreenRevampEnabled) {
                sMxPLer(textView, cta);
            } else {
                p236hl.MY3jR.eszJ2B0a.zDWsfFRp(textView, cta.getTheme(), zIsSuccessScreenRevampEnabled);
            }
            p236hl.MY3jR.eszJ2B0a.qLLw0g(textView);
            textView.setText(cta.getLabel());
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.YcfoFJkg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrimaryCardViewV2.n84TFkA9(this.njNibPNp, cta, position, view);
                }
            });
        }
    }

    public static final void rrOpSI(PrimaryCardViewV2 primaryCardViewV2) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardViewV2.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.triggerPrimaryCardV2RenderedEvent(true);
        }
    }

    public static final EqoNERY sVizei(PrimaryCardViewV2 primaryCardViewV2) {
        return new EqoNERY(primaryCardViewV2.getBinding().gmzPK, primaryCardViewV2.getBinding().cOkM2, primaryCardViewV2.getBinding().kEFka3);
    }

    public static /* synthetic */ void setBottomStripSeparator$default(PrimaryCardViewV2 primaryCardViewV2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            Context context = primaryCardViewV2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            z10 = mY3jR.pGHyP(o5z56vt6.isScratchCardRevampEnabled(context));
        }
        primaryCardViewV2.setBottomStripSeparator(z10);
    }

    private final void sgXstV() {
        kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            setCardBackgroundColor(p205gl.O5Z56VT6.cn2fu());
            getBinding().getRoot().setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
            bsO5Vo();
            TextView receiverNameTv = getBinding().cOkM2;
            Intrinsics.checkNotNullExpressionValue(receiverNameTv, "receiverNameTv");
            p236hl.AAnYcst.osx7Pl0E(receiverNameTv, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{postPaymentTransactionUIDataModel.getReceiverTitlePrefix(), postPaymentTransactionUIDataModel.getReceiversName()}), " ", null, null, 0, null, null, 62, null));
            HashMap<String, String> extraInfo = postPaymentTransactionUIDataModel.getExtraInfo();
            String str = extraInfo != null ? extraInfo.get("convenience_fee_hint") : null;
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView txnConvenienceFeeTV = getBinding().gzG2nSGx;
            Intrinsics.checkNotNullExpressionValue(txnConvenienceFeeTV, "txnConvenienceFeeTV");
            mY3jR.zPJpxWz(txnConvenienceFeeTV, str);
            if (str != null && !StringsKt.isBlank(str) && (postPaymentAnalyticsViewModel = this.analyticsViewModel) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                postPaymentAnalyticsViewModel.dQccS3(context, this.uiDataModel);
            }
            TextView textView = getBinding().nhkrxQ;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            textView.setText(o5z56vt6.getDateFromMiliSeconds(Long.valueOf(o5z56vt6.lLajV96G(postPaymentTransactionUIDataModel.getTimeStamp())), "dd MMM, hh:mm a"));
            getBinding().gmzPK.setText(getContext().getString(Sk.GU39Hcg.rupees_with_unicode_amount, StringsKt.trim((CharSequence) postPaymentTransactionUIDataModel.getAmountInInr()).toString()));
            String string = getBinding().gmzPK.getText().toString();
            Context context2 = getBinding().gmzPK.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            o5z56vt6.hOK23P5(string, context2, postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getCurrency() : null, getBinding().gmzPK, true);
            ceTXybVl();
            d3penA();
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.setLottieViewLocation$PaytmPps_release(getBinding().kEFka3);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            if (postPaymentEventSharedViewModel2 == null || (showTickAnimation = postPaymentEventSharedViewModel2.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) {
                getBinding().kEFka3.setVisibility(4);
            } else {
                getBinding().kEFka3.setVisibility(0);
                if (!getBinding().kEFka3.isAnimating()) {
                    getBinding().kEFka3.resumeAnimation();
                }
            }
            z3luKc();
            ydGaB1bU();
            setBottomStripSeparator$default(this, false, 1, null);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (o5z56vt6.vBYu1(context3, postPaymentTransactionUIDataModel)) {
                getBinding().xINpNt2d.setVisibility(8);
            } else {
                getBinding().xINpNt2d.setVisibility(0);
            }
            m7KrVcu();
        }
    }

    private final void wtGiK9b() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new AAnYcst(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new RFQ3AA8(null), 3, null);
    }

    private final void ydGaB1bU() {
        ArrayList<CTA> ctaList;
        Object obj;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && (ctaList = postPaymentTransactionUIDataModel.getCtaList()) != null) {
            if (ctaList.isEmpty()) {
                Tk.PGzD6265 binding = getBinding();
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView primaryLeftCtaBtn = binding.ca3iT;
                Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
                mY3jR.eszJ2B0a(primaryLeftCtaBtn);
                TextView primaryCenterCtaBtn = binding.zigsCJW;
                Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn, "primaryCenterCtaBtn");
                mY3jR.eszJ2B0a(primaryCenterCtaBtn);
                TextView primaryRightCtaBtn = binding.bBHqyf;
                Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn, "primaryRightCtaBtn");
                mY3jR.eszJ2B0a(primaryRightCtaBtn);
                obj = binding;
            } else {
                int i10 = 0;
                for (Object obj2 : ctaList) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CTA cta = (CTA) obj2;
                    if (i10 == 0) {
                        TextView primaryLeftCtaBtn2 = getBinding().ca3iT;
                        Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn2, "primaryLeftCtaBtn");
                        oyaOvpOs(primaryLeftCtaBtn2, cta, i10);
                    } else if (i10 == 1) {
                        TextView primaryCenterCtaBtn2 = getBinding().zigsCJW;
                        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn2, "primaryCenterCtaBtn");
                        oyaOvpOs(primaryCenterCtaBtn2, cta, i10);
                    } else if (i10 == 2) {
                        TextView primaryRightCtaBtn2 = getBinding().bBHqyf;
                        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn2, "primaryRightCtaBtn");
                        oyaOvpOs(primaryRightCtaBtn2, cta, i10);
                    }
                    i10 = i11;
                }
                obj = Unit.INSTANCE;
            }
            if (obj != null) {
                return;
            }
        }
        Tk.PGzD6265 binding2 = getBinding();
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        TextView primaryLeftCtaBtn3 = binding2.ca3iT;
        Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn3, "primaryLeftCtaBtn");
        mY3jR2.eszJ2B0a(primaryLeftCtaBtn3);
        TextView primaryCenterCtaBtn3 = binding2.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn3, "primaryCenterCtaBtn");
        mY3jR2.eszJ2B0a(primaryCenterCtaBtn3);
        TextView primaryRightCtaBtn3 = binding2.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn3, "primaryRightCtaBtn");
        mY3jR2.eszJ2B0a(primaryRightCtaBtn3);
    }

    private final void z3luKc() {
        Context context;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel == null || !postPaymentTransactionUIDataModel.isUPILiteExpEnabled()) {
            return;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) == TransactionStatus.PROCESSING || (context = getContext()) == null) {
            return;
        }
        p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
        String strUYRSwDm = mY3jR.uYRSwDm(context, mY3jR.jAM6dcNA());
        if (TextUtils.isEmpty(strUYRSwDm)) {
            return;
        }
        aNB31q(strUYRSwDm);
    }

    public final void bsO5Vo() {
        TextView textView = getBinding().cOkM2;
        p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(o5z56vt6.kOOHmYh(context));
        TextView textView2 = getBinding().xnFvJEz;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setTextColor(o5z56vt6.kOOHmYh(context2));
        TextView textView3 = getBinding().gmzPK;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setTextColor(o5z56vt6.kOOHmYh(context3));
        TextView textView4 = getBinding().gzG2nSGx;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setTextColor(o5z56vt6.jNLC3lHE(context4));
        TextView textView5 = getBinding().nhkrxQ;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        textView5.setTextColor(o5z56vt6.jNLC3lHE(context5));
        TextView textView6 = getBinding().aunfN;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        textView6.setTextColor(o5z56vt6.jNLC3lHE(context6));
        TextView textView7 = getBinding().sRtu3PUY;
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        textView7.setTextColor(o5z56vt6.jNLC3lHE(context7));
        ImageView imageView = getBinding().ytgMq;
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        androidx.core.widget.W7Cnq5.eLbhX59K(imageView, ColorStateList.valueOf(o5z56vt6.gA0EO(context8)));
    }

    public final void d3penA() {
        TxnMeta txnMeta;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
            String str = null;
            TxnReferenceInfo txnReferenceInfo = (txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null) ? null : txnMeta.getTxnReferenceInfo();
            final String referenceNo = txnReferenceInfo != null ? txnReferenceInfo.getReferenceNo() : null;
            if (referenceNo != null && referenceNo.length() != 0) {
                str = getContext().getString(Sk.GU39Hcg.pps_ref_no) + " " + referenceNo;
            }
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView referenceID = getBinding().sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(referenceID, "referenceID");
            mY3jR.zPJpxWz(referenceID, str);
            getBinding().ytgMq.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.IxACKa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrimaryCardViewV2.f4bPf(this.njNibPNp, referenceNo, view);
                }
            });
            getBinding().sRtu3PUY.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.B56B0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PrimaryCardViewV2.myMyVU(this.njNibPNp, referenceNo, view);
                }
            });
        }
    }

    public final void eImdmIyv(String referenceNo) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
        if (referenceNo != null) {
            Context context = getContext();
            if (context != null && (postPaymentAnalyticsViewModel = this.analyticsViewModel) != null) {
                postPaymentAnalyticsViewModel.nMgzJAb(context, this.uiDataModel);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.copyTextToClipBoard(referenceNo);
            }
        }
    }

    public final void eTQUrp(Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new MY3jR(context, this, null), 3, null);
    }

    public final Tk.PGzD6265 getBinding() {
        return (Tk.PGzD6265) this.binding.getValue();
    }

    @Override // net.one97.paytm.postpaymentsdk.view.custom.Ln4GY
    public EqoNERY getStickyAnchors() {
        return (EqoNERY) this.stickyAnchors.getValue();
    }

    public final void m7KrVcu() {
        getBinding().getRoot().post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ZSCv5
            @Override // java.lang.Runnable
            public final void run() {
                PrimaryCardViewV2.rrOpSI(this.njNibPNp);
            }
        });
    }

    public final Drawable mK94T(int color) {
        Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), Sk.LNd998w.bg_pps_primary_white_btn_no_stroke);
        Drawable drawableMutate = drawableAXYSYCVY != null ? drawableAXYSYCVY.mutate() : null;
        if (drawableMutate instanceof GradientDrawable) {
            ((GradientDrawable) drawableMutate).setColor(color);
        }
        if (drawableMutate != null) {
            return drawableMutate;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(getResources().getDimension(Sk.RFQ3AA8.dimen_100dp));
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    public final boolean nyeBEo(CTA cta) {
        return StringsKt.equals(cta.getDeeplink(), "SHARE_RECEIPT", true);
    }

    public final void sMxPLer(TextView textView, CTA cta) {
        if (nyeBEo(cta)) {
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            textView.setBackground(mK94T(o5z56vt6.aNB31q()));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(o5z56vt6.zlPyDfl(context));
            return;
        }
        p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setBackground(mK94T(o5z56vt7.wtGiK9b(context2)));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setTextColor(o5z56vt7.kOOHmYh(context3));
    }

    public final void setAnalyticsViewModel(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.analyticsViewModel = analyticsViewModel;
    }

    public final void setBottomStripSeparator(boolean makeBlueStripVisible) {
        Context context = getContext();
        if (context != null) {
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            View relLightBlue = getBinding().zYD7SXW6.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(relLightBlue, "relLightBlue");
            View relDarkBlue = getBinding().zYD7SXW6.gmzPK;
            Intrinsics.checkNotNullExpressionValue(relDarkBlue, "relDarkBlue");
            o5z56vt6.eszJ2B0a(relLightBlue, relDarkBlue, context);
        }
        if (makeBlueStripVisible) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout relBottom = getBinding().zYD7SXW6.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
            mY3jR.qLLw0g(relBottom);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        LinearLayout relBottom2 = getBinding().zYD7SXW6.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom2, "relBottom");
        mY3jR2.eszJ2B0a(relBottom2);
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
            return;
        }
        this.uiDataModel = data;
        p236hl.MY3jR.eszJ2B0a.qLLw0g(this);
        sgXstV();
    }

    public final void setEventViewModel(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.eventViewModel = sharedViewModel;
        wtGiK9b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PrimaryCardViewV2(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryCardViewV2(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stickyAnchors = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Mck3C6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrimaryCardViewV2.sVizei(this.njNibPNp);
            }
        });
        setCardBackgroundColor(p205gl.O5Z56VT6.cn2fu());
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DbVfpSJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PrimaryCardViewV2.c1pvtY(context, this);
            }
        });
    }
}
