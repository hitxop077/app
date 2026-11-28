package net.one97.paytm.nativesdk.Utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0015\u0010\u0012J#\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/NativeSDKJavaCoroutine;", "", "<init>", "()V", "Lkotlinx/coroutines/QLaNltKD;", "scope", "", "timeInMillis", "Lkotlinx/coroutines/UjGBKKw;", "dispatcher", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "execute", "(Lkotlinx/coroutines/QLaNltKD;JLkotlinx/coroutines/UjGBKKw;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "executeMainThread", "(Lkotlin/jvm/functions/Function0;)V", "executeOnMainThreadWithDelay", "(JLkotlin/jvm/functions/Function0;)V", "executeBackgroundThread", "executeBackgroundThreadWithDelay", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKJavaCoroutine {
    public static final int $stable = 0;
    public static final NativeSDKJavaCoroutine INSTANCE = new NativeSDKJavaCoroutine();

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$execute$1", f = "NativeSDKJavaCoroutine.kt", i = {}, l = {46, 47}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ long $timeInMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j10, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeInMillis = j10;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$timeInMillis, this.$block, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r7.invoke(r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L37
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                long r4 = r6.$timeInMillis
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L2c
                goto L36
            L2c:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$block
                r6.label = r2
                java.lang.Object r7 = r7.invoke(r6)
                if (r7 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$executeBackgroundThread$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C25971 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public C25971(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeBackgroundThread$suspendConversion0$1(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return NativeSDKJavaCoroutine.executeBackgroundThread$suspendConversion0$1((Function0) this.receiver, continuation);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$executeBackgroundThreadWithDelay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C25981 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public C25981(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeBackgroundThreadWithDelay$suspendConversion0$2(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return NativeSDKJavaCoroutine.executeBackgroundThreadWithDelay$suspendConversion0$2((Function0) this.receiver, continuation);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$executeMainThread$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C25991 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public C25991(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeMainThread$suspendConversion0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return NativeSDKJavaCoroutine.executeMainThread$suspendConversion0((Function0) this.receiver, continuation);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.Utils.NativeSDKJavaCoroutine$executeOnMainThreadWithDelay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C26001 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public C26001(Object obj) {
            super(1, obj, Intrinsics.Kotlin.class, "suspendConversion0", "executeOnMainThreadWithDelay$suspendConversion0$0(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return NativeSDKJavaCoroutine.executeOnMainThreadWithDelay$suspendConversion0$0((Function0) this.receiver, continuation);
        }
    }

    private NativeSDKJavaCoroutine() {
    }

    private final void execute(QLaNltKD scope, long timeInMillis, UjGBKKw dispatcher, Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, dispatcher, null, new AnonymousClass1(timeInMillis, block, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object executeBackgroundThread$suspendConversion0$1(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object executeBackgroundThreadWithDelay$suspendConversion0$2(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object executeMainThread$suspendConversion0(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object executeOnMainThreadWithDelay$suspendConversion0$0(Function0 function0, Continuation continuation) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void executeBackgroundThread(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        execute(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), 0L, Q5YIo.aXYSYCVY(), new C25971(block));
    }

    public final void executeBackgroundThreadWithDelay(long timeInMillis, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        execute(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), timeInMillis, Q5YIo.aXYSYCVY(), new C25981(block));
    }

    public final void executeMainThread(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        execute(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), 0L, Q5YIo.eLbhX59K(), new C25991(block));
    }

    public final void executeOnMainThreadWithDelay(long timeInMillis, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        execute(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), timeInMillis, Q5YIo.eLbhX59K(), new C26001(block));
    }
}
