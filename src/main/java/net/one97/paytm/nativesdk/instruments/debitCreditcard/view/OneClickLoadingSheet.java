package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.databinding.OneClickBottomSheetBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u001d\u0010!\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u0005J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010-R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010?\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickTransactionInfo;", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/TranscationListener;", "<init>", "()V", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "Lkotlinx/coroutines/flow/HicDZW;", "timer", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLayoutId", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "show", "(Landroid/content/Context;)V", "initView", "dismissSheet", "Lkotlin/Function0;", "value", "redirect", "(Lkotlin/jvm/functions/Function0;)V", "onDestroy", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/State;", "state", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/ProcessingInfo;", "processingInfo", "oneClickProgressInfo", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/State;Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/ProcessingInfo;)V", "updateView", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/ProcessingInfo;)V", "cardType", "I", "Lkotlinx/coroutines/IMpOqqn;", "parentJob", "Lkotlinx/coroutines/IMpOqqn;", "Lkotlinx/coroutines/IDClkQ0;", "processJob", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlinx/coroutines/QLaNltKD;", "transactionMaxTime", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingHelper;", "oneClickHelper", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingHelper;", "Lnet/one97/paytm/nativesdk/databinding/OneClickBottomSheetBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/OneClickBottomSheetBinding;", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "Lkotlinx/coroutines/QChIE25g;", "getExceptionHandler", "()Lkotlinx/coroutines/QChIE25g;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OneClickLoadingSheet extends BaseBottomSheetDialogFragment implements OneClickTransactionInfo, TranscationListener {
    public static final String CARD_TYPE = "channel code";
    public static final String TAG = "OneClickLoadingSheet";
    private OneClickBottomSheetBinding binding;
    private int cardType = -1;
    private final QChIE25g exceptionHandler;
    private OneClickLoadingHelper oneClickHelper;
    private final kotlinx.coroutines.IMpOqqn parentJob;
    private IDClkQ0 processJob;
    private final QLaNltKD scope;
    private final int transactionMaxTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", CJRPGTransactionRequestUtils.CARD_TYPE, "getInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingSheet;", "type", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final OneClickLoadingSheet getInstance(int type) {
            OneClickLoadingSheet oneClickLoadingSheet = new OneClickLoadingSheet();
            Bundle bundle = new Bundle();
            bundle.putInt("channel code", type);
            oneClickLoadingSheet.setArguments(bundle);
            return oneClickLoadingSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$initView$2", f = "OneClickLoadingSheet.kt", i = {}, l = {73, 73}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneClickLoadingSheet.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (((kotlinx.coroutines.flow.HicDZW) r5).collect(r1, r4) == r0) goto L15;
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
                goto L42
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.this
                int r1 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.access$getTransactionMaxTime$p(r5)
                r4.label = r3
                java.lang.Object r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.access$timer(r5, r1, r4)
                if (r5 != r0) goto L30
                goto L41
            L30:
                kotlinx.coroutines.flow.HicDZW r5 = (kotlinx.coroutines.flow.HicDZW) r5
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$initView$2$1 r1 = new net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$initView$2$1
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet r3 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.this
                r1.<init>()
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$timer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/JQAVH;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/JQAVH;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet$timer$2", f = "OneClickLoadingSheet.kt", i = {0, 0, 1, 1}, l = {98, 99}, m = "invokeSuspend", n = {"$this$flow", "start", "$this$flow", "start"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class C26222 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.JQAVH, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $time;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26222(int i10, Continuation<? super C26222> continuation) {
            super(2, continuation);
            this.$time = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C26222 c26222 = new C26222(this.$time, continuation);
            c26222.L$0 = obj;
            return c26222;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0036  */
        /* JADX WARN: Code duplicated, block: B:16:0x0049  */
        /* JADX WARN: Code duplicated, block: B:20:0x005a  */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000, r7) == r0) goto L19;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0057 -> B:7:0x0017). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                int r1 = r7.I$0
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.flow.JQAVH r4 = (kotlinx.coroutines.flow.JQAVH) r4
                kotlin.ResultKt.throwOnFailure(r8)
            L17:
                r8 = r4
                goto L34
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L21:
                int r1 = r7.I$0
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.flow.JQAVH r4 = (kotlinx.coroutines.flow.JQAVH) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4b
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.flow.JQAVH r8 = (kotlinx.coroutines.flow.JQAVH) r8
                int r1 = r7.$time
            L34:
                if (r1 == 0) goto L5a
                int r4 = r1 + (-1)
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r7.L$0 = r8
                r7.I$0 = r4
                r7.label = r3
                java.lang.Object r1 = r8.emit(r1, r7)
                if (r1 != r0) goto L49
                goto L59
            L49:
                r1 = r4
                r4 = r8
            L4b:
                r7.L$0 = r4
                r7.I$0 = r1
                r7.label = r2
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r7)
                if (r8 != r0) goto L17
            L59:
                return r0
            L5a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingSheet.C26222.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((C26222) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OneClickLoadingSheet() {
        kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = S104V.aXYSYCVY(null, 1, null);
        this.parentJob = iMpOqqnAXYSYCVY;
        this.scope = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K().plus(iMpOqqnAXYSYCVY));
        Integer num = GTMLoader.getInt(SDKConstants.KEY_SCP_TRANSACTION_MAX_TIME);
        this.transactionMaxTime = num != null ? num.intValue() : 44;
        this.exceptionHandler = new OneClickLoadingSheet$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T);
    }

    @JvmStatic
    public static final OneClickLoadingSheet getInstance(int i10) {
        return INSTANCE.getInstance(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit redirect$lambda$4$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object timer(int i10, Continuation<? super kotlinx.coroutines.flow.HicDZW> continuation) {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new C26222(i10, null));
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.TranscationListener
    public void dismissSheet() {
        dismissAllowingStateLoss();
        OneClickLoadingHelper oneClickLoadingHelper = this.oneClickHelper;
        if (oneClickLoadingHelper != null) {
            oneClickLoadingHelper.onDestroy();
        }
    }

    public final QChIE25g getExceptionHandler() {
        return this.exceptionHandler;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.one_click_bottom_sheet;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        DirectPaymentBL.getInstance().setOneClickTranscationListener(this);
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        OneClickLoadingHelper oneClickLoadingHelper = new OneClickLoadingHelper(appContext, this.cardType);
        oneClickLoadingHelper.start();
        this.oneClickHelper = oneClickLoadingHelper;
        this.processJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, this.exceptionHandler, null, new AnonymousClass2(null), 2, null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        if (savedInstanceState != null) {
            this.cardType = savedInstanceState.getInt("channel code");
        }
        disableUiInteraction();
        setCancelable(false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OneClickBottomSheetBinding oneClickBottomSheetBindingInflate = OneClickBottomSheetBinding.inflate(inflater);
        this.binding = oneClickBottomSheetBindingInflate;
        if (oneClickBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oneClickBottomSheetBindingInflate = null;
        }
        setMView(oneClickBottomSheetBindingInflate.getRoot());
        return getMView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        try {
            IDClkQ0.MY3jR.eszJ2B0a(this.parentJob, null, 1, null);
        } catch (Exception e10) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("OneClickLoadingSheet", "Coroutine clear exception caught", e10);
            }
        } catch (Throwable th2) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("OneClickLoadingSheet", "Coroutine verify exception caught", th2);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo
    public void oneClickProgressInfo(State state, ProcessingInfo processingInfo) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(processingInfo, "processingInfo");
        int i10 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i10 == 1 || i10 == 2) {
            updateView(processingInfo);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.TranscationListener
    public void redirect(final Function0<Unit> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        OneClickLoadingHelper oneClickLoadingHelper = this.oneClickHelper;
        if (oneClickLoadingHelper != null) {
            oneClickLoadingHelper.redirect(new Function0() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OneClickLoadingSheet.redirect$lambda$4$lambda$3(value);
                }
            });
        } else {
            value.invoke();
        }
    }

    public final void show(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof AppCompatActivity) {
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            show(supportFragmentManager, "OneClickLoadingSheet");
        } else if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            show(supportFragmentManager2, "OneClickLoadingSheet");
        }
    }

    public final void updateView(ProcessingInfo processingInfo) {
        Intrinsics.checkNotNullParameter(processingInfo, "processingInfo");
        if (!isAdded() || getMView() == null) {
            return;
        }
        OneClickBottomSheetBinding oneClickBottomSheetBinding = this.binding;
        OneClickBottomSheetBinding oneClickBottomSheetBinding2 = null;
        if (oneClickBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oneClickBottomSheetBinding = null;
        }
        oneClickBottomSheetBinding.info.setText(processingInfo.getText());
        Integer numValueOf = Integer.valueOf(processingInfo.getRightImageUrl());
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            OneClickBottomSheetBinding oneClickBottomSheetBinding3 = this.binding;
            if (oneClickBottomSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                oneClickBottomSheetBinding2 = oneClickBottomSheetBinding3;
            }
            AppCompatImageView rightImage = oneClickBottomSheetBinding2.rightImage;
            Intrinsics.checkNotNullExpressionValue(rightImage, "rightImage");
            ExtensionsKt.gone(rightImage);
            return;
        }
        int iIntValue = numValueOf.intValue();
        OneClickBottomSheetBinding oneClickBottomSheetBinding4 = this.binding;
        if (oneClickBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oneClickBottomSheetBinding4 = null;
        }
        AppCompatImageView rightImage2 = oneClickBottomSheetBinding4.rightImage;
        Intrinsics.checkNotNullExpressionValue(rightImage2, "rightImage");
        ExtensionsKt.visible(rightImage2);
        OneClickBottomSheetBinding oneClickBottomSheetBinding5 = this.binding;
        if (oneClickBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            oneClickBottomSheetBinding2 = oneClickBottomSheetBinding5;
        }
        oneClickBottomSheetBinding2.rightImage.setImageResource(iIntValue);
    }
}
