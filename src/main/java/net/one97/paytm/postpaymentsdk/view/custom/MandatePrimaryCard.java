package net.one97.paytm.postpaymentsdk.view.custom;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateItemList;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 V2\u00020\u0001:\u0001WB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010!\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010$J\u001f\u0010*\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u0010$J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010$J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010$J\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010$J\u001d\u00106\u001a\u00020\f2\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0002¢\u0006\u0004\b6\u00107J'\u00109\u001a\u00020\f2\u0006\u00108\u001a\u0002042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010$J)\u0010?\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010O\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/MandatePrimaryCard;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "", "setData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "sharedViewModel", "setEventViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "setAnalyticsViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;)V", "", "fileURL", "", "mK94T", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/widget/TextView;", "textView", "text", "rJCQt16", "(Landroid/graphics/drawable/Drawable;Landroid/widget/TextView;Ljava/lang/String;)V", "egsKh", "()V", "oyaOvpOs", "sMxPLer", "eImdmIyv", "fk0tr", "flag", "bsO5Vo", "(Landroid/widget/TextView;Z)V", "gA0EO", "(Landroid/widget/TextView;)V", "jdF33N", "c1pvtY", "wtGiK9b", "nyeBEo", "eTQUrp", "", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateItemList;", "metaInfo", "rtsRj", "(Ljava/util/List;)V", "rowData", "z3luKc", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentMandateItemList;Landroid/widget/TextView;Ljava/lang/String;)V", "d3penA", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "cta", "position", "yxejkub", "(Landroid/widget/TextView;Lnet/one97/paytm/postpaymentsdk/model/CTA;I)V", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "zigsCJW", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "ca3iT", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "bBHqyf", "I", "getDrawableSpanHeight", "()I", "setDrawableSpanHeight", "(I)V", "drawableSpanHeight", "LTk/H8UuVVi;", "xnFvJEz", "Lkotlin/Lazy;", "getBinding", "()LTk/H8UuVVi;", "binding", "cOkM2", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MandatePrimaryCard extends CardView {
    public static final int sRtu3PUY = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int drawableSpanHeight;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePrimaryCard.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MandatePrimaryCard mandatePrimaryCard = MandatePrimaryCard.this;
                Context context = mandatePrimaryCard.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strRtsRj = p266il.MY3jR.eszJ2B0a.rtsRj();
                this.label = 1;
                obj = mandatePrimaryCard.mK94T(context, strRtsRj, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && (postPaymentAnalyticsViewModel = MandatePrimaryCard.this.analyticsViewModel) != null) {
                Context context2 = MandatePrimaryCard.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                postPaymentAnalyticsViewModel.ywA25jds(context2, MandatePrimaryCard.this.uiDataModel);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileURL;
        int label;
        final /* synthetic */ MandatePrimaryCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Context context, MandatePrimaryCard mandatePrimaryCard, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$fileURL = str;
            this.$context = context;
            this.this$0 = mandatePrimaryCard;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MandatePrimaryCard mandatePrimaryCard, Context context, Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = mandatePrimaryCard.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                postPaymentAnalyticsViewModel.j7Fl83(context, mandatePrimaryCard.uiDataModel, "playSound(context) :: exceptioin occur message :: " + exc.getMessage());
            }
            net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(path) :: exception occur message :: " + exc.getMessage(), null, null, mandatePrimaryCard.uiDataModel, 48, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$fileURL, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws wndzh.MY3jR {
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$fileURL;
            if (str == null) {
                str = "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav";
            }
            p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
            Context applicationContext = this.$context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (mY3jR.qLLw0g(applicationContext, str)) {
                net.one97.paytm.postpaymentsdk.util.W7Cnq5 w7Cnq5 = net.one97.paytm.postpaymentsdk.util.W7Cnq5.eszJ2B0a;
                Context applicationContext2 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                Context applicationContext3 = this.$context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                String strUTIfLNK0 = mY3jR.uTIfLNK0(applicationContext3, str);
                final MandatePrimaryCard mandatePrimaryCard = this.this$0;
                final Context context = this.$context;
                w7Cnq5.eLbhX59K(applicationContext2, strUTIfLNK0, new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.custom.KpPYc30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MandatePrimaryCard.N1vNRFSd.invokeSuspend$lambda$0(mandatePrimaryCard, context, (Exception) obj2);
                    }
                });
                z10 = true;
            } else {
                PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.this$0.analyticsViewModel;
                if (postPaymentAnalyticsViewModel != null) {
                    postPaymentAnalyticsViewModel.xtQACAHT(this.$context, this.this$0.uiDataModel, "Sound file not exist");
                }
                net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, this.$context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, "Primary Card View:: playSound(context, fileUrl) :: file not exist", null, null, this.this$0.uiDataModel, 48, null);
                z10 = false;
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MandatePrimaryCard njNibPNp;

            public MY3jR(MandatePrimaryCard mandatePrimaryCard) {
                this.njNibPNp = mandatePrimaryCard;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                if (z10) {
                    this.njNibPNp.nyeBEo();
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePrimaryCard.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.CWlPQz9u successLvAnimationStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = MandatePrimaryCard.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (successLvAnimationStatus = postPaymentEventSharedViewModel.getSuccessLvAnimationStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(MandatePrimaryCard.this);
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
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MandatePrimaryCard njNibPNp;

            public MY3jR(MandatePrimaryCard mandatePrimaryCard) {
                this.njNibPNp = mandatePrimaryCard;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                MandatePrimaryCard mandatePrimaryCard = this.njNibPNp;
                TextView tvMandateSubtitle = mandatePrimaryCard.getBinding().zigsCJW;
                Intrinsics.checkNotNullExpressionValue(tvMandateSubtitle, "tvMandateSubtitle");
                mandatePrimaryCard.bsO5Vo(tvMandateSubtitle, z10);
                return Unit.INSTANCE;
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MandatePrimaryCard.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.Qq2TyU2J bottomSheetStatus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = MandatePrimaryCard.this.eventViewModel;
                if (postPaymentEventSharedViewModel == null || (bottomSheetStatus = postPaymentEventSharedViewModel.getBottomSheetStatus()) == null) {
                    return Unit.INSTANCE;
                }
                MY3jR mY3jR = new MY3jR(MandatePrimaryCard.this);
                this.label = 1;
                if (bottomSheetStatus.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MandatePrimaryCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void ceTXybVl(MandatePrimaryCard mandatePrimaryCard, View view) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = mandatePrimaryCard.eventViewModel;
        if (postPaymentEventSharedViewModel == null || !postPaymentEventSharedViewModel.isValidateCTAClickTwoSecond$PaytmPps_release()) {
            return;
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = mandatePrimaryCard.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = mandatePrimaryCard.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.pYrsb(context, mandatePrimaryCard.uiDataModel);
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = mandatePrimaryCard.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.showBottomSheet$PaytmPps_release(true);
        }
    }

    private final void egsKh() {
        ArrayList itemList;
        String header;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setCardBackgroundColor(o5z56vt6.osx7Pl0E(context));
            PostPaymentMandateInfoDataModel mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo();
            if (mandateInfo != null && (header = mandateInfo.getHeader()) != null) {
                TextView tvMandateStatusTitle = getBinding().i2VlO;
                Intrinsics.checkNotNullExpressionValue(tvMandateStatusTitle, "tvMandateStatusTitle");
                p236hl.AAnYcst.osx7Pl0E(tvMandateStatusTitle, header);
            }
            TextView textView = getBinding().i2VlO;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(o5z56vt6.kOOHmYh(context2));
            TextView textView2 = getBinding().zigsCJW;
            PostPaymentMandateInfoDataModel mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo();
            textView2.setText(mandateInfo2 != null ? mandateInfo2.getSubHeader() : null);
            TextView textView3 = getBinding().zigsCJW;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(o5z56vt6.oqgjooY(context3));
            TextView textView4 = getBinding().zigsCJW;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setCompoundDrawableTintList(ColorStateList.valueOf(o5z56vt6.oqgjooY(context4)));
            PostPaymentMandateInfoDataModel mandateInfo3 = postPaymentTransactionUIDataModel.getMandateInfo();
            String headerLogo = mandateInfo3 != null ? mandateInfo3.getHeaderLogo() : null;
            if (headerLogo != null && !StringsKt.isBlank(headerLogo)) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl = mY3jR.eszJ2B0a(context5).ivfTYNl(B7.AAnYcst.ALL);
                PostPaymentMandateInfoDataModel mandateInfo4 = postPaymentTransactionUIDataModel.getMandateInfo();
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRIvfTYNl, mandateInfo4 != null ? mandateInfo4.getHeaderLogo() : null, null, 2, null).gbFHS2(null, new GU39Hcg(postPaymentTransactionUIDataModel, this));
            }
            PostPaymentMandateInfoDataModel mandateInfo5 = postPaymentTransactionUIDataModel.getMandateInfo();
            if (mandateInfo5 != null && (itemList = mandateInfo5.getItemList()) != null) {
                rtsRj(itemList);
            }
            nyeBEo();
            getBinding().zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.CuakH3s9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MandatePrimaryCard.ceTXybVl(this.njNibPNp, view);
                }
            });
            d3penA();
            oyaOvpOs();
            int i10 = AAnYcst.eszJ2B0a[postPaymentTransactionUIDataModel.getTxnStatus().ordinal()];
            if (i10 == 1) {
                eImdmIyv();
            } else {
                if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                sMxPLer();
            }
        }
    }

    public static final void jAM6dcNA(Drawable drawable, TextView textView, MandatePrimaryCard mandatePrimaryCard, String str) {
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - mandatePrimaryCard.drawableSpanHeight;
            textView.getHeight();
            SpannableString spannableString = new SpannableString(net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.pGHyP(str + "&nbsp; "));
            int lastIndex = StringsKt.getLastIndex(spannableString);
            drawable.setBounds(0, 0, height, height);
            spannableString.setSpan(new ImageSpan(drawable, 1), lastIndex, lastIndex + 1, 17);
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
    }

    public static final void mTWLV(MandatePrimaryCard mandatePrimaryCard, CTA cta, int i10, View view) {
        CTA cta2;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = mandatePrimaryCard.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = mandatePrimaryCard.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cta2 = cta;
            postPaymentAnalyticsViewModel.eeGvX4e(cta2, context, mandatePrimaryCard.uiDataModel, i10, null);
        } else {
            cta2 = cta;
        }
        if (StringsKt.equals(cta2.getDeeplink(), "SHARE_RECEIPT", true)) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = mandatePrimaryCard.eventViewModel;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.sharedCtaClicked$PaytmPps_release(cta2);
                return;
            }
            return;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = mandatePrimaryCard.eventViewModel;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.ctaClicked$PaytmPps_release(cta2);
        }
    }

    public static final Tk.H8UuVVi n84TFkA9(Context context, MandatePrimaryCard mandatePrimaryCard) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return Tk.H8UuVVi.eLbhX59K((LayoutInflater) systemService, mandatePrimaryCard, true);
    }

    public final void bsO5Vo(TextView textView, boolean flag) {
        if (flag) {
            gA0EO(textView);
        } else {
            jdF33N(textView);
        }
    }

    public final void c1pvtY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new RFQ3AA8(null), 3, null);
    }

    public final void d3penA() {
        ArrayList<CTA> ctaList;
        Object obj;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && (ctaList = postPaymentTransactionUIDataModel.getCtaList()) != null) {
            if (ctaList.isEmpty()) {
                Tk.H8UuVVi binding = getBinding();
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView primaryLeftCtaBtn = binding.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
                mY3jR.eszJ2B0a(primaryLeftCtaBtn);
                TextView primaryCenterCtaBtn = binding.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn, "primaryCenterCtaBtn");
                mY3jR.eszJ2B0a(primaryCenterCtaBtn);
                TextView primaryRightCtaBtn = binding.pz7TsV;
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
                        TextView primaryLeftCtaBtn2 = getBinding().vskcqLTQ;
                        Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn2, "primaryLeftCtaBtn");
                        yxejkub(primaryLeftCtaBtn2, cta, i10);
                    } else if (i10 == 1) {
                        TextView primaryCenterCtaBtn2 = getBinding().fdmP9GD;
                        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn2, "primaryCenterCtaBtn");
                        yxejkub(primaryCenterCtaBtn2, cta, i10);
                    } else if (i10 == 2) {
                        TextView primaryRightCtaBtn2 = getBinding().pz7TsV;
                        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn2, "primaryRightCtaBtn");
                        yxejkub(primaryRightCtaBtn2, cta, i10);
                    }
                    i10 = i11;
                }
                obj = Unit.INSTANCE;
            }
            if (obj != null) {
                return;
            }
        }
        Tk.H8UuVVi binding2 = getBinding();
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        TextView primaryLeftCtaBtn3 = binding2.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn3, "primaryLeftCtaBtn");
        mY3jR2.eszJ2B0a(primaryLeftCtaBtn3);
        TextView primaryCenterCtaBtn3 = binding2.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn3, "primaryCenterCtaBtn");
        mY3jR2.eszJ2B0a(primaryCenterCtaBtn3);
        TextView primaryRightCtaBtn3 = binding2.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn3, "primaryRightCtaBtn");
        mY3jR2.eszJ2B0a(primaryRightCtaBtn3);
    }

    public final void eImdmIyv() {
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        LinearLayout relBottom = getBinding().vo5p9AUA.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        mY3jR.qLLw0g(relBottom);
        wtGiK9b();
    }

    public final void eTQUrp() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new LNd998w(null), 3, null);
    }

    public final void fk0tr() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.aXYSYCVY(), null, null, new XbU7b(null), 3, null);
    }

    public final void gA0EO(TextView textView) {
        Drawable drawable = textView.getCompoundDrawables()[2];
        RotateDrawable rotateDrawable = drawable instanceof RotateDrawable ? (RotateDrawable) drawable : null;
        if (rotateDrawable != null) {
            rotateDrawable.setFromDegrees(0.0f);
            rotateDrawable.setToDegrees(180.0f);
            ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
        }
    }

    public final Tk.H8UuVVi getBinding() {
        return (Tk.H8UuVVi) this.binding.getValue();
    }

    public final int getDrawableSpanHeight() {
        return this.drawableSpanHeight;
    }

    public final void jdF33N(TextView textView) {
        Drawable drawable = textView.getCompoundDrawables()[2];
        RotateDrawable rotateDrawable = drawable instanceof RotateDrawable ? (RotateDrawable) drawable : null;
        if (rotateDrawable != null) {
            rotateDrawable.setFromDegrees(180.0f);
            rotateDrawable.setToDegrees(0.0f);
            ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
        }
    }

    public final Object mK94T(Context context, String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new N1vNRFSd(str, context, this, null), continuation);
    }

    public final void nyeBEo() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
        synchronized (this) {
            try {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
                if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS && (postPaymentEventSharedViewModel = this.eventViewModel) != null && !postPaymentEventSharedViewModel.getHasSuccessActionPlayed()) {
                    p266il.MY3jR mY3jR = p266il.MY3jR.eszJ2B0a;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (mY3jR.aXYSYCVY(context)) {
                        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
                        if (postPaymentEventSharedViewModel2 != null) {
                            postPaymentEventSharedViewModel2.updateSuccessActionPlayed$PaytmPps_release(true);
                        }
                        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                        if (postPaymentEventSharedViewModel3 != null) {
                            postPaymentEventSharedViewModel3.updateSuccessAnimationStatus$PaytmPps_release(false);
                        }
                        eTQUrp();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oyaOvpOs() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
        View relLightBlue = getBinding().vo5p9AUA.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(relLightBlue, "relLightBlue");
        View relDarkBlue = getBinding().vo5p9AUA.gmzPK;
        Intrinsics.checkNotNullExpressionValue(relDarkBlue, "relDarkBlue");
        o5z56vt6.eszJ2B0a(relLightBlue, relDarkBlue, context);
    }

    public final void rJCQt16(final Drawable drawable, final TextView textView, final String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Resources resources = getResources();
            this.drawableSpanHeight = (int) (resources != null ? resources.getDimension(Sk.RFQ3AA8.dimen_5dp) : net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.fIz14cTt(5.0f));
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            this.drawableSpanHeight = (int) net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.fIz14cTt(5.0f);
        }
        textView.post(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.IJQvNt
            @Override // java.lang.Runnable
            public final void run() {
                MandatePrimaryCard.jAM6dcNA(drawable, textView, this, text);
            }
        });
    }

    public final void rtsRj(List metaInfo) {
        List list = metaInfo;
        if (list == null || list.isEmpty()) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout clMandateInfoContainer = getBinding().gmzPK;
            Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer, "clMandateInfoContainer");
            mY3jR.eszJ2B0a(clMandateInfoContainer);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        LinearLayout clMandateInfoContainer2 = getBinding().gmzPK;
        Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer2, "clMandateInfoContainer");
        mY3jR2.qLLw0g(clMandateInfoContainer2);
        getBinding().gmzPK.removeAllViews();
        int i10 = 0;
        for (Object obj : metaInfo) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PostPaymentMandateItemList postPaymentMandateItemList = (PostPaymentMandateItemList) obj;
            LinearLayout clMandateInfoContainer3 = getBinding().gmzPK;
            Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer3, "clMandateInfoContainer");
            View viewIvfTYNl = p236hl.AAnYcst.ivfTYNl(clMandateInfoContainer3, Sk.XbU7b.view_mandate_item, false, 2, null);
            Tk.XR9Xco xR9XcoEszJ2B0a = Tk.XR9Xco.eszJ2B0a(viewIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(xR9XcoEszJ2B0a, "bind(...)");
            String title = postPaymentMandateItemList.getTitle();
            if (title != null) {
                TextView tvTitle = xR9XcoEszJ2B0a.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                p236hl.AAnYcst.osx7Pl0E(tvTitle, title);
            }
            TextView textView = xR9XcoEszJ2B0a.xINpNt2d;
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(o5z56vt6.kOOHmYh(context));
            String value = postPaymentMandateItemList.getValue();
            if (value != null) {
                TextView tvValue = xR9XcoEszJ2B0a.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(tvValue, "tvValue");
                z3luKc(postPaymentMandateItemList, tvValue, value);
            }
            TextView textView2 = xR9XcoEszJ2B0a.fdmP9GD;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(o5z56vt6.kOOHmYh(context2));
            String subTitle = postPaymentMandateItemList.getSubTitle();
            String str = subTitle == null || StringsKt.isBlank(subTitle) ? null : subTitle;
            if (str != null) {
                p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
                TextView tvSubText = xR9XcoEszJ2B0a.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(tvSubText, "tvSubText");
                mY3jR3.qLLw0g(tvSubText);
                TextView tvSubText2 = xR9XcoEszJ2B0a.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(tvSubText2, "tvSubText");
                p236hl.AAnYcst.osx7Pl0E(tvSubText2, str);
            }
            TextView textView3 = xR9XcoEszJ2B0a.zYD7SXW6;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(o5z56vt6.bzHsCEa(context3));
            getBinding().gmzPK.addView(viewIvfTYNl);
            i10 = i11;
        }
    }

    public final void sMxPLer() {
        p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
        LinearLayout relBottom = getBinding().vo5p9AUA.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        mY3jR.eszJ2B0a(relBottom);
    }

    public final void setAnalyticsViewModel(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.analyticsViewModel = analyticsViewModel;
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
            return;
        }
        this.uiDataModel = data;
        p236hl.MY3jR.eszJ2B0a.qLLw0g(this);
        egsKh();
    }

    public final void setDrawableSpanHeight(int i10) {
        this.drawableSpanHeight = i10;
    }

    public final void setEventViewModel(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.eventViewModel = sharedViewModel;
        c1pvtY();
        fk0tr();
    }

    public final void wtGiK9b() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getMandateInfo() : null) == null || (postPaymentEventSharedViewModel = this.eventViewModel) == null) {
            return;
        }
        postPaymentEventSharedViewModel.requestOpenNotificationAlertBS();
    }

    public final void yxejkub(TextView textView, final CTA cta, final int position) {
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
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            mY3jR.qLLw0g(textView);
            textView.setText(cta.getLabel());
            p236hl.MY3jR.ivfTYNl(mY3jR, textView, cta.getTheme(), false, 2, null);
            p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackgroundTintList(ColorStateList.valueOf(o5z56vt7.mTWLV(context)));
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(o5z56vt7.zlPyDfl(context2));
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.D4KLUvX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MandatePrimaryCard.mTWLV(this.njNibPNp, cta, position, view);
                }
            });
        }
    }

    public final void z3luKc(PostPaymentMandateItemList rowData, TextView textView, String text) {
        String defaultLogo;
        String defaultLogo2;
        String logo;
        p236hl.AAnYcst.osx7Pl0E(textView, text);
        String str = "";
        if (rowData == null || (logo = rowData.getLogo()) == null || StringsKt.isBlank(logo) ? !(rowData == null || (defaultLogo = rowData.getDefaultLogo()) == null || StringsKt.isBlank(defaultLogo) || rowData == null || (defaultLogo2 = rowData.getDefaultLogo()) == null) : !(rowData == null || (defaultLogo2 = rowData.getLogo()) == null)) {
            str = defaultLogo2;
        }
        if (StringsKt.isBlank(str)) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).ivfTYNl(B7.AAnYcst.ALL), str, null, 2, null).gbFHS2(null, new W7Cnq5(textView, text));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MandatePrimaryCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MandatePrimaryCard(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MandatePrimaryCard(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.drawableSpanHeight = 13;
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.Q5YIo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MandatePrimaryCard.n84TFkA9(context, this);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements B7.RFQ3AA8 {
        public final /* synthetic */ MandatePrimaryCard aXYSYCVY;
        public final /* synthetic */ PostPaymentTransactionUIDataModel eszJ2B0a;

        public GU39Hcg(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, MandatePrimaryCard mandatePrimaryCard) {
            this.eszJ2B0a = postPaymentTransactionUIDataModel;
            this.aXYSYCVY = mandatePrimaryCard;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            String header;
            PostPaymentMandateInfoDataModel mandateInfo = this.eszJ2B0a.getMandateInfo();
            if (mandateInfo == null || (header = mandateInfo.getHeader()) == null) {
                return;
            }
            MandatePrimaryCard mandatePrimaryCard = this.aXYSYCVY;
            TextView tvMandateStatusTitle = mandatePrimaryCard.getBinding().i2VlO;
            Intrinsics.checkNotNullExpressionValue(tvMandateStatusTitle, "tvMandateStatusTitle");
            mandatePrimaryCard.rJCQt16(drawable, tvMandateStatusTitle, header);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements B7.RFQ3AA8 {
        public final /* synthetic */ TextView aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public W7Cnq5(TextView textView, String str) {
            this.aXYSYCVY = textView;
            this.eLbhX59K = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            MandatePrimaryCard.this.rJCQt16(drawable, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
