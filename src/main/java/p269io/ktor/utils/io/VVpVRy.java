package p269io.ktor.utils.io;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import p591tb.Gyx10a;
import p709xa.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1, SuspendFunction {
        public AAnYcst(Object obj) {
            super(1, obj, HicDZW.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((HicDZW) this.receiver).aXYSYCVY(continuation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<ItX6BnZf, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ p269io.ktor.utils.io.MY3jR $channel;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function2<? super ItX6BnZf, ? super Continuation<? super Unit>, ? extends Object> function2, p269io.ktor.utils.io.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$channel = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$block, this.$channel, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x009e A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:29:0x008d, B:31:0x009e, B:26:0x006d), top: B:68:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:49:0x0105  */
        /* JADX WARN: Code duplicated, block: B:61:0x012f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.IDClkQ0, kotlinx.coroutines.IMpOqqn] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            p269io.ktor.utils.io.MY3jR mY3jR;
            p269io.ktor.utils.io.MY3jR mY3jR2;
            Throwable th2;
            Throwable th3;
            QLaNltKD qLaNltKD;
            p269io.ktor.utils.io.MY3jR mY3jR3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r10 = this.label;
            try {
                try {
                    switch (r10) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            qLaNltKD = (QLaNltKD) this.L$0;
                            IMpOqqn iMpOqqnEszJ2B0a = FtzTzIH2.eszJ2B0a(FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()));
                            Function2<ItX6BnZf, Continuation<? super Unit>, Object> function2 = this.$block;
                            ItX6BnZf itX6BnZf = new ItX6BnZf(this.$channel, qLaNltKD.getCoroutineContext().plus(iMpOqqnEszJ2B0a));
                            this.L$0 = qLaNltKD;
                            this.L$1 = iMpOqqnEszJ2B0a;
                            this.label = 1;
                            r10 = iMpOqqnEszJ2B0a;
                            if (function2.invoke(itX6BnZf, this) != coroutine_suspended) {
                                r10.ivfTYNl();
                                if (FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()).isCancelled()) {
                                    this.$channel.osx7Pl0E(FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()).eTQUrp());
                                }
                                this.L$0 = qLaNltKD;
                                this.L$1 = null;
                                this.label = 2;
                                if (r10.rrOpSI(this) != coroutine_suspended) {
                                    mY3jR3 = this.$channel;
                                    Result.Companion companion = Result.INSTANCE;
                                    this.L$0 = null;
                                    this.label = 3;
                                    if (mY3jR3.aXYSYCVY(this) == coroutine_suspended) {
                                    }
                                    Result.m429constructorimpl(Unit.INSTANCE);
                                    return Unit.INSTANCE;
                                }
                                break;
                            }
                            return coroutine_suspended;
                        case 1:
                            IMpOqqn iMpOqqn = (IMpOqqn) this.L$1;
                            qLaNltKD = (QLaNltKD) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            r10 = iMpOqqn;
                            r10.ivfTYNl();
                            if (FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()).isCancelled()) {
                                this.$channel.osx7Pl0E(FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()).eTQUrp());
                                break;
                            }
                            this.L$0 = qLaNltKD;
                            this.L$1 = null;
                            this.label = 2;
                            if (r10.rrOpSI(this) != coroutine_suspended) {
                                mY3jR3 = this.$channel;
                                Result.Companion companion2 = Result.INSTANCE;
                                this.L$0 = null;
                                this.label = 3;
                                if (mY3jR3.aXYSYCVY(this) == coroutine_suspended) {
                                }
                                Result.m429constructorimpl(Unit.INSTANCE);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        case 2:
                            ResultKt.throwOnFailure(obj);
                            mY3jR3 = this.$channel;
                            Result.Companion companion3 = Result.INSTANCE;
                            this.L$0 = null;
                            this.label = 3;
                            if (mY3jR3.aXYSYCVY(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.m429constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 3:
                            ResultKt.throwOnFailure(obj);
                            Result.m429constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 4:
                            ResultKt.throwOnFailure(obj);
                            mY3jR = this.$channel;
                            Result.Companion companion4 = Result.INSTANCE;
                            this.L$0 = null;
                            this.label = 5;
                            if (mY3jR.aXYSYCVY(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.m429constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 5:
                            ResultKt.throwOnFailure(obj);
                            Result.m429constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 6:
                            Throwable th4 = (Throwable) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            th = th4;
                            mY3jR2 = this.$channel;
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                this.L$0 = th;
                                this.L$1 = null;
                                this.label = 7;
                                if (mY3jR2.aXYSYCVY(this) != coroutine_suspended) {
                                    th2 = th;
                                    Result.m429constructorimpl(Unit.INSTANCE);
                                    throw th2;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th5) {
                                th2 = th;
                                th3 = th5;
                                Result.Companion companion6 = Result.INSTANCE;
                                Result.m429constructorimpl(ResultKt.createFailure(th3));
                                throw th2;
                            }
                        case 7:
                            th2 = (Throwable) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                Result.m429constructorimpl(Unit.INSTANCE);
                                throw th2;
                            } catch (Throwable th6) {
                                th3 = th6;
                                Result.Companion companion7 = Result.INSTANCE;
                                Result.m429constructorimpl(ResultKt.createFailure(th3));
                                throw th2;
                            }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th7) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th7));
                }
            } catch (Throwable th8) {
                try {
                    FtzTzIH2.zDWsfFRp(r10, "Exception thrown while writing to channel", th8);
                    this.$channel.osx7Pl0E(th8);
                    this.L$0 = qLaNltKD;
                    this.L$1 = null;
                    this.label = 4;
                    if (r10.rrOpSI(this) != coroutine_suspended) {
                        mY3jR = this.$channel;
                        Result.Companion companion9 = Result.INSTANCE;
                        this.L$0 = null;
                        this.label = 5;
                        if (mY3jR.aXYSYCVY(this) == coroutine_suspended) {
                        }
                        Result.m429constructorimpl(Unit.INSTANCE);
                    }
                } catch (Throwable th9) {
                    th = th9;
                    this.L$0 = qLaNltKD;
                    this.L$1 = th;
                    this.label = 6;
                    if (r10.rrOpSI(this) != coroutine_suspended) {
                        mY3jR2 = this.$channel;
                        Result.Companion companion10 = Result.INSTANCE;
                        this.L$0 = th;
                        this.L$1 = null;
                        this.label = 7;
                        if (mY3jR2.aXYSYCVY(this) != coroutine_suspended) {
                            th2 = th;
                            Result.m429constructorimpl(Unit.INSTANCE);
                            throw th2;
                        }
                    }
                }
                return coroutine_suspended;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VVpVRy.qLLw0g(null, null, this);
        }
    }

    public static final boolean dUI84(SFMiYa sFMiYa) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        return sFMiYa.eszJ2B0a().yxejkub();
    }

    public static final void eLbhX59K(HicDZW hicDZW, Throwable th2) throws Throwable {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        if (th2 == null) {
            zDWsfFRp(new AAnYcst(hicDZW));
        } else {
            hicDZW.osx7Pl0E(th2);
        }
    }

    public static final void ivfTYNl(SFMiYa sFMiYa, final Function0 block) {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        sFMiYa.eszJ2B0a().q1ORKN(new Function1() { // from class: io.ktor.utils.io.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.osx7Pl0E(block, (Throwable) obj);
            }
        });
    }

    public static final Object oZ7qYn(HicDZW hicDZW, byte b10, Continuation continuation) {
        hicDZW.zDWsfFRp().oZuW0(b10);
        Object objEszJ2B0a = JQAVH.eszJ2B0a(hicDZW, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(Function0 function0, Throwable th2) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final AliKj1I q1ORKN(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, final p269io.ktor.utils.io.MY3jR channel, Function2 block) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(block, "block");
        IDClkQ0 iDClkQ0ZDWsfFRp = Lx1jI.zDWsfFRp(qLaNltKD, coroutineContext, null, new LNd998w(block, channel, null), 2, null);
        iDClkQ0ZDWsfFRp.q1ORKN(new Function1() { // from class: io.ktor.utils.io.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.yxejkub(channel, (Throwable) obj);
            }
        });
        return new AliKj1I(channel, iDClkQ0ZDWsfFRp);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object qLLw0g(HicDZW hicDZW, Gyx10a gyx10a, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gyx10a gyx10a2 = (Gyx10a) rfq3aa8.L$1;
            HicDZW hicDZW2 = (HicDZW) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            gyx10a = gyx10a2;
            hicDZW = hicDZW2;
        }
        while (!gyx10a.d3penA()) {
            hicDZW.zDWsfFRp().ax4dV(gyx10a, N1vNRFSd.aXYSYCVY(gyx10a));
            rfq3aa8.L$0 = hicDZW;
            rfq3aa8.L$1 = gyx10a;
            rfq3aa8.label = 1;
            if (JQAVH.eszJ2B0a(hicDZW, rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object rjljd6i(HicDZW hicDZW, byte[] bArr, int i10, int i11, Continuation continuation) {
        hicDZW.zDWsfFRp().write(bArr, i10, i11);
        Object objEszJ2B0a = JQAVH.eszJ2B0a(hicDZW, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public static final AliKj1I uTIfLNK0(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, boolean z10, Function2 block) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(block, "block");
        return q1ORKN(qLaNltKD, coroutineContext, new p269io.ktor.utils.io.MY3jR(false, 1, null), block);
    }

    public static /* synthetic */ AliKj1I uYRSwDm(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return uTIfLNK0(qLaNltKD, coroutineContext, z10, function2);
    }

    public static final Unit yxejkub(p269io.ktor.utils.io.MY3jR mY3jR, Throwable th2) {
        if (th2 != null && !mY3jR.eLbhX59K()) {
            mY3jR.osx7Pl0E(th2);
        }
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(Function1 function1) throws Throwable {
        Intrinsics.checkNotNullParameter(function1, "<this>");
        p287jb.MY3jR.eLbhX59K(function1, eszJ2B0a);
    }

    public static /* synthetic */ Object zPJpxWz(HicDZW hicDZW, byte[] bArr, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return rjljd6i(hicDZW, bArr, i10, i11, continuation);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Continuation {
        public final CoroutineContext njNibPNp = EmptyCoroutineContext.INSTANCE;

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return this.njNibPNp;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }
}
