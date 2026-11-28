package com.paytm.sprint.sdk;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/SprintBackgroundRefresher;", "", "<init>", "()V", "", "key", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "warm", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lkotlinx/coroutines/QLaNltKD;", "", "inFlight", "Ljava/util/Set;", "Llb/MY3jR;", "lock", "Llb/MY3jR;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintBackgroundRefresher {
    public static final SprintBackgroundRefresher INSTANCE = new SprintBackgroundRefresher();
    private static final kotlinx.coroutines.QLaNltKD scope = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.eszJ2B0a()));
    private static final Set<String> inFlight = new LinkedHashSet();
    private static final p349lb.MY3jR lock = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintBackgroundRefresher$warm$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintBackgroundRefresher$warm$1", f = "SprintBackgroundRefresher.kt", i = {0, 2, 3, 4}, l = {54, 39, 65, 65, 65}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$0", "L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        final /* synthetic */ String $key;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, this.$key, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            p349lb.MY3jR mY3jR;
            String str;
            String str2;
            p349lb.MY3jR mY3jR2;
            String str3;
            String str4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int iOsx7Pl0E = 4;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        p349lb.MY3jR mY3jR3 = SprintBackgroundRefresher.lock;
                        str2 = this.$key;
                        this.L$0 = mY3jR3;
                        this.L$1 = str2;
                        this.label = 1;
                        if (mY3jR3.osx7Pl0E(null, this) != coroutine_suspended) {
                            mY3jR2 = mY3jR3;
                        }
                        return coroutine_suspended;
                    }
                    try {
                        if (i10 == 1) {
                            str2 = (String) this.L$1;
                            mY3jR2 = (p349lb.MY3jR) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i10 == 2) {
                                ResultKt.throwOnFailure(obj);
                                mY3jR = SprintBackgroundRefresher.lock;
                                str3 = this.$key;
                                this.L$0 = mY3jR;
                                this.L$1 = str3;
                                this.label = 3;
                                iOsx7Pl0E = mY3jR.osx7Pl0E(null, this);
                                if (iOsx7Pl0E != coroutine_suspended) {
                                    str4 = str3;
                                }
                                return coroutine_suspended;
                            }
                            if (i10 != 3) {
                                if (i10 == 4) {
                                    str = (String) this.L$1;
                                    mY3jR = (p349lb.MY3jR) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    try {
                                        SprintBackgroundRefresher.inFlight.remove(str);
                                        return Unit.INSTANCE;
                                    } finally {
                                        mY3jR.dUI84(null);
                                    }
                                }
                                if (i10 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                String str5 = (String) this.L$2;
                                p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) this.L$1;
                                Throwable th2 = (Throwable) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                try {
                                    SprintBackgroundRefresher.inFlight.remove(str5);
                                    throw th2;
                                } finally {
                                    mY3jR4.dUI84(null);
                                }
                            }
                            str4 = (String) this.L$1;
                            mY3jR = (p349lb.MY3jR) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        SprintBackgroundRefresher.inFlight.remove(str4);
                        return Unit.INSTANCE;
                    } finally {
                        mY3jR.dUI84(null);
                    }
                    boolean zAdd = SprintBackgroundRefresher.inFlight.contains(str2) ? false : SprintBackgroundRefresher.inFlight.add(str2);
                    mY3jR2.dUI84(null);
                    if (!zAdd) {
                        return Unit.INSTANCE;
                    }
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (function1.invoke(this) != coroutine_suspended) {
                        mY3jR = SprintBackgroundRefresher.lock;
                        str3 = this.$key;
                        this.L$0 = mY3jR;
                        this.L$1 = str3;
                        this.label = 3;
                        iOsx7Pl0E = mY3jR.osx7Pl0E(null, this);
                        if (iOsx7Pl0E != coroutine_suspended) {
                            str4 = str3;
                            SprintBackgroundRefresher.inFlight.remove(str4);
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    mY3jR2.dUI84(null);
                    throw th3;
                }
            } catch (Throwable unused) {
                mY3jR = SprintBackgroundRefresher.lock;
                String str6 = this.$key;
                this.L$0 = mY3jR;
                this.L$1 = str6;
                this.label = iOsx7Pl0E;
                if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                    str = str6;
                }
                return coroutine_suspended;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private SprintBackgroundRefresher() {
    }

    public final void warm(String key, Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new AnonymousClass1(block, key, null), 3, null);
    }
}
