package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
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
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\rJ\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u000201¢\u0006\u0004\b3\u00104R\u001a\u0010:\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR/\u0010K\u001a\u0004\u0018\u00010C2\b\u0010D\u001a\u0004\u0018\u00010C8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR+\u0010P\u001a\u0002012\u0006\u0010D\u001a\u0002018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010N\"\u0004\bO\u00104R/\u0010U\u001a\u0004\u0018\u00010\u00142\b\u0010D\u001a\u0004\u0018\u00010\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010F\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0017R/\u0010Y\u001a\u0004\u0018\u00010\u00142\b\u0010D\u001a\u0004\u0018\u00010\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010F\u001a\u0004\bW\u0010S\"\u0004\bX\u0010\u0017R+\u0010]\u001a\u0002012\u0006\u0010D\u001a\u0002018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010F\u001a\u0004\b[\u0010N\"\u0004\b\\\u00104R+\u0010a\u001a\u0002012\u0006\u0010D\u001a\u0002018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b^\u0010F\u001a\u0004\b_\u0010N\"\u0004\b`\u00104R\u0016\u0010d\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/PrimaryCardRevampView;", "Landroid/widget/FrameLayout;", "Lnet/one97/paytm/postpaymentsdk/view/custom/Ln4GY;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "mK94T", "()V", "jAM6dcNA", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "position", "n84TFkA9", "(Lnet/one97/paytm/postpaymentsdk/model/CTA;I)V", "", "referenceNo", "rtsRj", "(Ljava/lang/String;)V", "sMxPLer", "eImdmIyv", "c1pvtY", "oyaOvpOs", "(Landroid/content/Context;)V", "", "getVibrationDuration", "()J", "getVibrationIntensityV2", "()I", "eTQUrp", "bsO5Vo", "nyeBEo", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "sharedViewModel", "setEventViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "setAnalyticsViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "setData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "", "makeBlueStripVisible", "setBottomStripSeparator", "(Z)V", "Lnet/one97/paytm/postpaymentsdk/view/custom/EqoNERY;", "njNibPNp", "Lnet/one97/paytm/postpaymentsdk/view/custom/EqoNERY;", "getStickyAnchors", "()Lnet/one97/paytm/postpaymentsdk/view/custom/EqoNERY;", "stickyAnchors", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "zYD7SXW6", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "Lnet/one97/paytm/postpaymentsdk/view/custom/Kzoay5;", "<set-?>", "xINpNt2d", "Landroidx/compose/runtime/FjjWA4N;", "getUiState", "()Lnet/one97/paytm/postpaymentsdk/view/custom/Kzoay5;", "setUiState", "(Lnet/one97/paytm/postpaymentsdk/view/custom/Kzoay5;)V", "uiState", "fdmP9GD", "getShowTickAnimation", "()Z", "setShowTickAnimation", "showTickAnimation", "vskcqLTQ", "getSuccessAnimJson", "()Ljava/lang/String;", "setSuccessAnimJson", "successAnimJson", "pz7TsV", "getSparkAnimJson", "setSparkAnimJson", "sparkAnimJson", "dNE3s", "getShowBrandBand", "setShowBrandBand", "showBrandBand", "i2VlO", "getShowBottomSpacer", "setShowBottomSpacer", "showBottomSpacer", "zigsCJW", "Z", "hasRenderedEventFired", "Landroidx/compose/ui/platform/ComposeView;", "ca3iT", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrimaryCardRevampView extends FrameLayout implements Ln4GY {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ComposeView composeView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showBrandBand;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showTickAnimation;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N showBottomSpacer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final EqoNERY stickyAnchors;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N sparkAnimJson;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N successAnimJson;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final androidx.compose.runtime.FjjWA4N uiState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean hasRenderedEventFired;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ PrimaryCardRevampView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, PrimaryCardRevampView primaryCardRevampView, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = primaryCardRevampView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.this$0, continuation);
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ PrimaryCardRevampView njNibPNp;

            public MY3jR(PrimaryCardRevampView primaryCardRevampView) {
                this.njNibPNp = primaryCardRevampView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                this.njNibPNp.setShowTickAnimation(z10);
                if (z10) {
                    this.njNibPNp.eTQUrp();
                }
                return Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardRevampView.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardRevampView.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (showTickAnimation = postPaymentEventSharedViewModel.getShowTickAnimation()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardRevampView.this);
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {

        /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1912MY3jR implements Function2 {
            public final /* synthetic */ PrimaryCardRevampView njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1913MY3jR implements Function2 {
                public final /* synthetic */ PrimaryCardRevampView njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView$MY3jR$MY3jR$MY3jR$AAnYcst */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
                    public AAnYcst(Object obj) {
                        super(1, obj, PrimaryCardRevampView.class, "copyReferenceClicked", "copyReferenceClicked(Ljava/lang/String;)V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str) {
                        ((PrimaryCardRevampView) this.receiver).rtsRj(str);
                    }
                }

                /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class C1914MY3jR extends FunctionReferenceImpl implements Function2 {
                    public C1914MY3jR(Object obj) {
                        super(2, obj, PrimaryCardRevampView.class, "handleCtaClick", "handleCtaClick(Lnet/one97/paytm/postpaymentsdk/model/CTA;I)V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((CTA) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(CTA p10, int i10) {
                        Intrinsics.checkNotNullParameter(p10, "p0");
                        ((PrimaryCardRevampView) this.receiver).n84TFkA9(p10, i10);
                    }
                }

                /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView$MY3jR$MY3jR$MY3jR$RFQ3AA8 */
                /* JADX INFO: compiled from: Obfuscated */
                public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function0 {
                    public RFQ3AA8(Object obj) {
                        super(0, obj, PrimaryCardRevampView.class, "triggerRenderedEventAfterLayout", "triggerRenderedEventAfterLayout()V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1989invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1989invoke() {
                        ((PrimaryCardRevampView) this.receiver).nyeBEo();
                    }
                }

                public C1913MY3jR(PrimaryCardRevampView primaryCardRevampView) {
                    this.njNibPNp = primaryCardRevampView;
                }

                public static final Unit dUI84(PrimaryCardRevampView primaryCardRevampView, boolean z10) {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardRevampView.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = primaryCardRevampView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.nTsRtF9(context, primaryCardRevampView.uiDataModel, z10);
                    }
                    return Unit.INSTANCE;
                }

                public static final Unit ivfTYNl(PrimaryCardRevampView primaryCardRevampView) {
                    PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = primaryCardRevampView.analyticsViewModel;
                    if (postPaymentAnalyticsViewModel != null) {
                        Context context = primaryCardRevampView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        postPaymentAnalyticsViewModel.dQccS3(context, primaryCardRevampView.uiDataModel);
                    }
                    return Unit.INSTANCE;
                }

                public static final Unit osx7Pl0E(PrimaryCardRevampView primaryCardRevampView) {
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardRevampView.eventViewModel;
                    if (postPaymentEventSharedViewModel != null) {
                        postPaymentEventSharedViewModel.showConversionDetailsSheet$PaytmPps_release();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    kotlinx.coroutines.flow.CWlPQz9u isPredefinedTxnIdFlow;
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-775140561, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView.bindComposeContent.<anonymous>.<anonymous>.<anonymous> (PrimaryCardRevampView.kt:120)");
                    }
                    Kzoay5 uiState = this.njNibPNp.getUiState();
                    if (uiState == null) {
                        new Exception();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                            return;
                        }
                        return;
                    }
                    EqoNERY stickyAnchors = this.njNibPNp.getStickyAnchors();
                    PrimaryCardRevampView primaryCardRevampView = this.njNibPNp;
                    sFMiYa.rJCQt16(1565667789);
                    boolean zANB31q = sFMiYa.aNB31q(primaryCardRevampView);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new C1914MY3jR(primaryCardRevampView);
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    Function2 function2 = (Function2) ((KFunction) objSgXstV);
                    PrimaryCardRevampView primaryCardRevampView2 = this.njNibPNp;
                    sFMiYa.rJCQt16(1565669843);
                    boolean zANB31q2 = sFMiYa.aNB31q(primaryCardRevampView2);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new AAnYcst(primaryCardRevampView2);
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    Function1 function1 = (Function1) ((KFunction) objSgXstV2);
                    PrimaryCardRevampView primaryCardRevampView3 = this.njNibPNp;
                    sFMiYa.rJCQt16(1565671934);
                    boolean zANB31q3 = sFMiYa.aNB31q(primaryCardRevampView3);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new RFQ3AA8(primaryCardRevampView3);
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    Function0 function0 = (Function0) ((KFunction) objSgXstV3);
                    sFMiYa.rJCQt16(1565674826);
                    boolean zANB31q4 = sFMiYa.aNB31q(this.njNibPNp);
                    final PrimaryCardRevampView primaryCardRevampView4 = this.njNibPNp;
                    Object objSgXstV4 = sFMiYa.sgXstV();
                    if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.JWMyM
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PrimaryCardRevampView.MY3jR.C1912MY3jR.C1913MY3jR.ivfTYNl(primaryCardRevampView4);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV4);
                    }
                    Function0 function3 = (Function0) objSgXstV4;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(1565681069);
                    boolean zANB31q5 = sFMiYa.aNB31q(this.njNibPNp);
                    final PrimaryCardRevampView primaryCardRevampView5 = this.njNibPNp;
                    Object objSgXstV5 = sFMiYa.sgXstV();
                    if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.GOAYge
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PrimaryCardRevampView.MY3jR.C1912MY3jR.C1913MY3jR.osx7Pl0E(primaryCardRevampView5);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV5);
                    }
                    Function0 function4 = (Function0) objSgXstV5;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(1565684849);
                    boolean zANB31q6 = sFMiYa.aNB31q(this.njNibPNp);
                    final PrimaryCardRevampView primaryCardRevampView6 = this.njNibPNp;
                    Object objSgXstV6 = sFMiYa.sgXstV();
                    if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Y1YjOjK6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PrimaryCardRevampView.MY3jR.C1912MY3jR.C1913MY3jR.dUI84(primaryCardRevampView6, ((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV6);
                    }
                    sFMiYa.uYRSwDm();
                    JnxaAci jnxaAci = new JnxaAci(function2, function1, function0, function3, function4, (Function1) objSgXstV6);
                    boolean showTickAnimation = this.njNibPNp.getShowTickAnimation();
                    String sparkAnimJson = this.njNibPNp.getSparkAnimJson();
                    String successAnimJson = this.njNibPNp.getSuccessAnimJson();
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.njNibPNp.eventViewModel;
                    boolean z10 = false;
                    if (postPaymentEventSharedViewModel != null && (isPredefinedTxnIdFlow = postPaymentEventSharedViewModel.getIsPredefinedTxnIdFlow()) != null && ((Boolean) isPredefinedTxnIdFlow.getValue()).booleanValue()) {
                        z10 = true;
                    }
                    net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    Context context = this.njNibPNp.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Acgsei.ixFdeR(uiState, stickyAnchors, jnxaAci, showTickAnimation, sparkAnimJson, successAnimJson, z10, o5z56vt6.isSuccessScreenRevampEnabled(context, this.njNibPNp.uiDataModel), null, sFMiYa, 0, 256);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }

            public C1912MY3jR(PrimaryCardRevampView primaryCardRevampView) {
                this.njNibPNp = primaryCardRevampView;
            }

            public static final Unit eLbhX59K(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-844085592, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView.bindComposeContent.<anonymous>.<anonymous> (PrimaryCardRevampView.kt:115)");
                }
                sFMiYa.rJCQt16(-2088564263);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Ic4QO
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PrimaryCardRevampView.MY3jR.C1912MY3jR.eLbhX59K((Throwable) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                Acgsei.k85yoboL((Function1) objSgXstV, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-775140561, true, new C1913MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 54);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2086928270, i10, -1, "net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView.bindComposeContent.<anonymous> (PrimaryCardRevampView.kt:114)");
            }
            Xc.XbU7b.zPJpxWz(true, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-844085592, true, new C1912MY3jR(PrimaryCardRevampView.this), sFMiYa, 54), sFMiYa, 54);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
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
            return PrimaryCardRevampView.this.new N1vNRFSd(continuation);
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
                Context context = PrimaryCardRevampView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strRtsRj = p266il.MY3jR.eszJ2B0a.rtsRj();
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = PrimaryCardRevampView.this.analyticsViewModel;
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = PrimaryCardRevampView.this.uiDataModel;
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
            if (((Boolean) obj).booleanValue() && (postPaymentAnalyticsViewModel = PrimaryCardRevampView.this.analyticsViewModel) != null) {
                Context context2 = PrimaryCardRevampView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                postPaymentAnalyticsViewModel.ywA25jds(context2, PrimaryCardRevampView.this.uiDataModel);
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
            public final /* synthetic */ PrimaryCardRevampView njNibPNp;

            public MY3jR(PrimaryCardRevampView primaryCardRevampView) {
                this.njNibPNp = primaryCardRevampView;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    this.njNibPNp.eImdmIyv();
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PrimaryCardRevampView.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = PrimaryCardRevampView.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (successLvAnimationStatus = postPaymentEventSharedViewModel.getSuccessLvAnimationStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(PrimaryCardRevampView.this);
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $eventName;
            final /* synthetic */ String $fileText;
            int label;
            final /* synthetic */ PrimaryCardRevampView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(PrimaryCardRevampView primaryCardRevampView, String str, String str2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = primaryCardRevampView;
                this.$fileText = str;
                this.$eventName = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$fileText, this.$eventName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.flow.CWlPQz9u showTickAnimation;
                kotlinx.coroutines.flow.CWlPQz9u showTickAnimation2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PrimaryCardRevampView primaryCardRevampView = this.this$0;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardRevampView.eventViewModel;
                primaryCardRevampView.setSuccessAnimJson((postPaymentEventSharedViewModel == null || (showTickAnimation2 = postPaymentEventSharedViewModel.getShowTickAnimation()) == null || !((Boolean) showTickAnimation2.getValue()).booleanValue()) ? null : this.$fileText);
                LottieAnimationView lottieAnimationViewELbhX59K = this.this$0.getStickyAnchors().eLbhX59K();
                if (lottieAnimationViewELbhX59K != null) {
                    PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.this$0.eventViewModel;
                    lottieAnimationViewELbhX59K.setVisibility((postPaymentEventSharedViewModel2 == null || (showTickAnimation = postPaymentEventSharedViewModel2.getShowTickAnimation()) == null || !((Boolean) showTickAnimation.getValue()).booleanValue()) ? 4 : 0);
                }
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.this$0.eventViewModel;
                if (postPaymentEventSharedViewModel3 != null) {
                    postPaymentEventSharedViewModel3.setLottieViewLocation$PaytmPps_release(this.this$0.getStickyAnchors().eLbhX59K());
                }
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.this$0.analyticsViewModel;
                if (postPaymentAnalyticsViewModel != null) {
                    Context context = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    postPaymentAnalyticsViewModel.jG8vLKI(context, this.this$0.uiDataModel, this.$eventName);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = PrimaryCardRevampView.this.new XbU7b(continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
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
            String strBsO5Vo = mY3jR.bsO5Vo(PrimaryCardRevampView.this.getContext());
            mY3jR.nyeBEo();
            if (!TextUtils.isEmpty(strBsO5Vo)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(PrimaryCardRevampView.this, strBsO5Vo, "new_tick_animation", null), 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardRevampView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void c1pvtY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new N1vNRFSd(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eImdmIyv() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.getHasSuccessActionPlayed();
        }
        synchronized (this) {
            try {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
                if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS) {
                    eTQUrp();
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
                            c1pvtY();
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            oyaOvpOs(context2);
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eTQUrp() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new XbU7b(null), 3, null);
    }

    private final boolean getShowBottomSpacer() {
        return ((Boolean) this.showBottomSpacer.getValue()).booleanValue();
    }

    private final boolean getShowBrandBand() {
        return ((Boolean) this.showBrandBand.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShowTickAnimation() {
        return ((Boolean) this.showTickAnimation.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSparkAnimJson() {
        return (String) this.sparkAnimJson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSuccessAnimJson() {
        return (String) this.successAnimJson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Kzoay5 getUiState() {
        return (Kzoay5) this.uiState.getValue();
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
    public final void nyeBEo() {
        if (this.hasRenderedEventFired) {
            return;
        }
        this.hasRenderedEventFired = true;
        post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.RVhqXS
            @Override // java.lang.Runnable
            public final void run() {
                PrimaryCardRevampView.wtGiK9b(this.njNibPNp);
            }
        });
    }

    private final void oyaOvpOs(Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new AAnYcst(context, this, null), 3, null);
    }

    private final void sMxPLer() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new RFQ3AA8(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new LNd998w(null), 3, null);
    }

    private final void setShowBottomSpacer(boolean z10) {
        this.showBottomSpacer.setValue(Boolean.valueOf(z10));
    }

    private final void setShowBrandBand(boolean z10) {
        this.showBrandBand.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowTickAnimation(boolean z10) {
        this.showTickAnimation.setValue(Boolean.valueOf(z10));
    }

    private final void setSparkAnimJson(String str) {
        this.sparkAnimJson.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSuccessAnimJson(String str) {
        this.successAnimJson.setValue(str);
    }

    private final void setUiState(Kzoay5 kzoay5) {
        this.uiState.setValue(kzoay5);
    }

    public static final void wtGiK9b(PrimaryCardRevampView primaryCardRevampView) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = primaryCardRevampView.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.triggerPrimaryCardV2RenderedEvent(true);
        }
    }

    public final void bsO5Vo() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && postPaymentTransactionUIDataModel.isUPILiteExpEnabled()) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) != TransactionStatus.PROCESSING) {
                p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
                String strUYRSwDm = mY3jR.uYRSwDm(getContext(), mY3jR.jAM6dcNA());
                setSparkAnimJson(TextUtils.isEmpty(strUYRSwDm) ? null : strUYRSwDm);
                getSparkAnimJson();
                return;
            }
        }
        setSparkAnimJson(null);
    }

    @Override // net.one97.paytm.postpaymentsdk.view.custom.Ln4GY
    public EqoNERY getStickyAnchors() {
        return this.stickyAnchors;
    }

    public final void jAM6dcNA() {
        this.composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2086928270, true, new MY3jR()));
    }

    public final void mK94T() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel == null) {
            return;
        }
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setShowBottomSpacer(!o5z56vt6.vBYu1(context, postPaymentTransactionUIDataModel));
        ZCSXESq zCSXESq = ZCSXESq.eszJ2B0a;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setUiState(zCSXESq.eszJ2B0a(context2, postPaymentTransactionUIDataModel, getShowBrandBand(), getShowBottomSpacer()));
    }

    public final void n84TFkA9(CTA cta, int position) {
        CTA cta2;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cta2 = cta;
            PostPaymentAnalyticsViewModel.uGNMI(postPaymentAnalyticsViewModel, cta2, context, this.uiDataModel, position, null, 16, null);
        } else {
            cta2 = cta;
        }
        if (StringsKt.equals(cta2.getLabel(), "SHARE", true)) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.sharedCtaClicked$PaytmPps_release(cta2);
                return;
            }
            return;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.ctaClicked$PaytmPps_release(cta2);
        }
    }

    public final void rtsRj(String referenceNo) {
        if (referenceNo != null) {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                postPaymentAnalyticsViewModel.nMgzJAb(context, this.uiDataModel);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.copyTextToClipBoard(referenceNo);
            }
        }
    }

    public final void setAnalyticsViewModel(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.analyticsViewModel = analyticsViewModel;
    }

    public final void setBottomStripSeparator(boolean makeBlueStripVisible) {
        setShowBrandBand(makeBlueStripVisible);
        mK94T();
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
            setUiState(null);
            return;
        }
        this.uiDataModel = data;
        p236hl.MY3jR.eszJ2B0a.qLLw0g(this);
        mK94T();
        bsO5Vo();
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.setLottieViewLocation$PaytmPps_release(getStickyAnchors().eLbhX59K());
        }
        this.hasRenderedEventFired = false;
    }

    public final void setEventViewModel(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.eventViewModel = sharedViewModel;
        sMxPLer();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimaryCardRevampView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setBottomStripSeparator$default(PrimaryCardRevampView primaryCardRevampView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            Context context = primaryCardRevampView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, unxpZGuGQEiNMG.gRosGrH);
            z10 = mY3jR.pGHyP(o5z56vt6.isScratchCardRevampEnabled(context));
        }
        primaryCardRevampView.setBottomStripSeparator(z10);
    }

    public /* synthetic */ PrimaryCardRevampView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryCardRevampView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stickyAnchors = new EqoNERY(null, null, null, 7, null);
        this.uiState = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.showTickAnimation = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.successAnimJson = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.sparkAnimJson = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.showBrandBand = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.showBottomSpacer = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        addView(composeView, new FrameLayout.LayoutParams(-1, -2));
        this.composeView = composeView;
        setBackgroundColor(0);
        jAM6dcNA();
    }
}
