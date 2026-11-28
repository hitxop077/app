package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0014\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001bR\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001bR\u0014\u00104\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001bR$\u00108\u001a\u0012\u0012\u0004\u0012\u00020605j\b\u0012\u0004\u0012\u000206`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u0004\u0018\u00010:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickLoadingHelper;", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/TranscationListener;", "Landroid/content/Context;", "context", "", "rightImageRes", "<init>", "(Landroid/content/Context;I)V", "", "initializeVariables", "()V", PaytmDbTables$EventLogColumns.COLUMN_TIME, "Lkotlinx/coroutines/flow/HicDZW;", "timer", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "initView", "dismissSheet", "Lkotlin/Function0;", "suspendFunction", "redirect", "(Lkotlin/jvm/functions/Function0;)V", "redirectToBankPage", "onDestroy", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "I", "getRightImageRes", "()I", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickTransactionInfo;", "kotlin.jvm.PlatformType", "paytmSdkCallback", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickTransactionInfo;", "getPaytmSdkCallback", "()Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickTransactionInfo;", "setPaytmSdkCallback", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/OneClickTransactionInfo;)V", "Lkotlinx/coroutines/IMpOqqn;", "parentJob", "Lkotlinx/coroutines/IMpOqqn;", "Lkotlinx/coroutines/IDClkQ0;", "processJob", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlinx/coroutines/QLaNltKD;", "flowExitedTime", "", "interrupt", "Z", "transactionMaxTime", "messageSwitchTime", "Ljava/util/HashSet;", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/ProcessingInfo;", "Lkotlin/collections/HashSet;", "descriptionTextMap", "Ljava/util/HashSet;", "", "redirectingText", "Ljava/lang/String;", "Lkotlinx/coroutines/QChIE25g;", "getExceptionHandler", "()Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OneClickLoadingHelper implements TranscationListener {
    public static final String CARD_TYPE = "channel code";
    public static final String TAG = "OneClickLoadingSheet";
    private final Context context;
    private final HashSet<ProcessingInfo> descriptionTextMap;
    private int flowExitedTime;
    private boolean interrupt;
    private final int messageSwitchTime;
    private final kotlinx.coroutines.IMpOqqn parentJob;
    private OneClickTransactionInfo paytmSdkCallback;
    private IDClkQ0 processJob;
    private final String redirectingText;
    private final int rightImageRes;
    private final QLaNltKD scope;
    private final int transactionMaxTime;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$initView$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$initView$1", f = "OneClickLoadingHelper.kt", i = {0, 0}, l = {58, 58}, m = "invokeSuspend", n = {p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "rightImageDrawable"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Iterator<ProcessingInfo>> $iterator;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<Iterator<ProcessingInfo>> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$iterator = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneClickLoadingHelper.this.new AnonymousClass1(this.$iterator, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
        
            if (((kotlinx.coroutines.flow.HicDZW) r11).collect(r4, r10) == r0) goto L19;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L81
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                java.lang.Object r1 = r10.L$1
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
                java.lang.Object r3 = r10.L$0
                kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
                kotlin.ResultKt.throwOnFailure(r11)
                goto L68
            L26:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
                r11.<init>()
                java.lang.String r1 = ""
                r11.element = r1
                kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
                r1.<init>()
                r4 = -1
                r1.element = r4
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r4 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo r4 = r4.getPaytmSdkCallback()
                if (r4 == 0) goto L52
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.State r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.State.STARTED
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.ProcessingInfo r6 = new net.one97.paytm.nativesdk.instruments.debitCreditcard.view.ProcessingInfo
                T r7 = r11.element
                java.lang.String r7 = (java.lang.String) r7
                int r8 = r1.element
                r6.<init>(r7, r8)
                r4.oneClickProgressInfo(r5, r6)
            L52:
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r4 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                int r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.access$getTransactionMaxTime$p(r4)
                r10.L$0 = r11
                r10.L$1 = r1
                r10.label = r3
                java.lang.Object r3 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.access$timer(r4, r5, r10)
                if (r3 != r0) goto L65
                goto L80
            L65:
                r9 = r3
                r3 = r11
                r11 = r9
            L68:
                kotlinx.coroutines.flow.HicDZW r11 = (kotlinx.coroutines.flow.HicDZW) r11
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$initView$1$1 r4 = new net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$initView$1$1
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                kotlin.jvm.internal.Ref$ObjectRef<java.util.Iterator<net.one97.paytm.nativesdk.instruments.debitCreditcard.view.ProcessingInfo>> r6 = r10.$iterator
                r4.<init>()
                r1 = 0
                r10.L$0 = r1
                r10.L$1 = r1
                r10.label = r2
                java.lang.Object r11 = r11.collect(r4, r10)
                if (r11 != r0) goto L81
            L80:
                return r0
            L81:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$redirectToBankPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$redirectToBankPage$1", f = "OneClickLoadingHelper.kt", i = {}, l = {115, 115}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26211 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $suspendFunction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26211(Function0<Unit> function0, Continuation<? super C26211> continuation) {
            super(2, continuation);
            this.$suspendFunction = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneClickLoadingHelper.this.new C26211(this.$suspendFunction, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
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
                goto L46
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L34
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                int r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.access$getMessageSwitchTime$p(r5)
                int r5 = r5 + 10
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r1 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                r4.label = r3
                java.lang.Object r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.access$timer(r1, r5, r4)
                if (r5 != r0) goto L34
                goto L45
            L34:
                kotlinx.coroutines.flow.HicDZW r5 = (kotlinx.coroutines.flow.HicDZW) r5
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$redirectToBankPage$1$1 r1 = new net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$redirectToBankPage$1$1
                kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r4.$suspendFunction
                r1.<init>()
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper r5 = net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.this
                r5.onDestroy()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.C26211.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C26211) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$timer$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/JQAVH;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/JQAVH;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper$timer$2", f = "OneClickLoadingHelper.kt", i = {0, 0, 1, 1}, l = {95, 96}, m = "invokeSuspend", n = {"$this$flow", "start", "$this$flow", "start"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.JQAVH, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $time;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i10, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$time = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$time, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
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
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickLoadingHelper.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OneClickLoadingHelper(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.rightImageRes = i10;
        this.paytmSdkCallback = DirectPaymentBL.getInstance().getOneClickTranscationListener();
        kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = S104V.aXYSYCVY(null, 1, null);
        this.parentJob = iMpOqqnAXYSYCVY;
        this.scope = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K().plus(iMpOqqnAXYSYCVY));
        Integer num = GTMLoader.getInt(SDKConstants.KEY_SCP_TRANSACTION_MAX_TIME);
        this.transactionMaxTime = num != null ? num.intValue() : 44;
        Integer num2 = GTMLoader.getInt(SDKConstants.KEY_SCP_TRANSACTION_STATE_CHANGE_TIME);
        this.messageSwitchTime = num2 != null ? num2.intValue() : 4;
        this.descriptionTextMap = new HashSet<>();
        this.redirectingText = GTMLoader.getString(SDKConstants.KEY_SCP_PAYMENT_PROCESSING_TEXT_3);
    }

    private final QChIE25g getExceptionHandler() {
        return new OneClickLoadingHelper$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T);
    }

    private final void initializeVariables() {
        String string = this.context.getString(R.string.pg_processing_text_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.pg_processing_text_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.descriptionTextMap.add(new ProcessingInfo(string, this.rightImageRes));
        this.descriptionTextMap.add(new ProcessingInfo(string2, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit redirect$lambda$3(OneClickLoadingHelper oneClickLoadingHelper, Function0 function0, Throwable th2) {
        oneClickLoadingHelper.redirectToBankPage(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object timer(int i10, Continuation<? super kotlinx.coroutines.flow.HicDZW> continuation) {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new AnonymousClass2(i10, null));
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.TranscationListener
    public void dismissSheet() {
        onDestroy();
    }

    public final Context getContext() {
        return this.context;
    }

    public final OneClickTransactionInfo getPaytmSdkCallback() {
        return this.paytmSdkCallback;
    }

    public final int getRightImageRes() {
        return this.rightImageRes;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.util.Iterator] */
    public final void initView() {
        this.interrupt = false;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? it2 = this.descriptionTextMap.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        objectRef.element = it2;
        this.processJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, getExceptionHandler(), null, new AnonymousClass1(objectRef, null), 2, null);
    }

    public final void onDestroy() {
        try {
            IDClkQ0.MY3jR.eszJ2B0a(this.parentJob, null, 1, null);
        } catch (Exception e10) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("OneClickLoadingHelper", "Coroutine clear exception caught", e10);
            }
        } catch (Throwable th2) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("OneClickLoadingHelper", "Coroutine verify exception caught", th2);
            }
        }
        OneClickTransactionInfo oneClickTransactionInfo = this.paytmSdkCallback;
        if (oneClickTransactionInfo != null) {
            oneClickTransactionInfo.oneClickProgressInfo(State.FINISHED, new ProcessingInfo("", -1));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.TranscationListener
    public void redirect(final Function0<Unit> suspendFunction) {
        Intrinsics.checkNotNullParameter(suspendFunction, "suspendFunction");
        this.interrupt = true;
        IDClkQ0 iDClkQ0 = this.processJob;
        if (iDClkQ0 != null) {
            iDClkQ0.q1ORKN(new Function1() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.PGzD6265
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OneClickLoadingHelper.redirect$lambda$3(this.njNibPNp, suspendFunction, (Throwable) obj);
                }
            });
        }
    }

    public final void redirectToBankPage(Function0<Unit> suspendFunction) {
        Intrinsics.checkNotNullParameter(suspendFunction, "suspendFunction");
        String string = this.redirectingText;
        if (string == null) {
            string = this.context.getString(R.string.pg_redirecting_to_bank);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        OneClickTransactionInfo oneClickTransactionInfo = this.paytmSdkCallback;
        if (oneClickTransactionInfo != null) {
            oneClickTransactionInfo.oneClickProgressInfo(State.PROCESSING, new ProcessingInfo(string, -1));
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, getExceptionHandler(), null, new C26211(suspendFunction, null), 2, null);
    }

    public final void setPaytmSdkCallback(OneClickTransactionInfo oneClickTransactionInfo) {
        this.paytmSdkCallback = oneClickTransactionInfo;
    }

    public final void start() {
        initializeVariables();
        initView();
    }

    public /* synthetic */ OneClickLoadingHelper(Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? -1 : i10);
    }
}
