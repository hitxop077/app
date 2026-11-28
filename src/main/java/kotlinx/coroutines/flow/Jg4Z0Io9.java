package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.oZ7qYn(null, null, this);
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
            return new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(true);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, Continuation<? super Boolean> continuation) {
            return ((LNd998w) create(th2, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ Function3 vo5p9AUA;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.Jg4Z0Io9$MY3jR$MY3jR, reason: collision with other inner class name */
        public static final class C1513MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public C1513MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.collect(null, this);
            }
        }

        public MY3jR(HicDZW hicDZW, Function3 function3) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r6 == r1) goto L24;
         */
        @Override // kotlinx.coroutines.flow.HicDZW
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object collect(kotlinx.coroutines.flow.JQAVH r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof kotlinx.coroutines.flow.Jg4Z0Io9.MY3jR.C1513MY3jR
                if (r0 == 0) goto L13
                r0 = r7
                kotlinx.coroutines.flow.Jg4Z0Io9$MY3jR$MY3jR r0 = (kotlinx.coroutines.flow.Jg4Z0Io9.MY3jR.C1513MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.Jg4Z0Io9$MY3jR$MY3jR r0 = new kotlinx.coroutines.flow.Jg4Z0Io9$MY3jR$MY3jR
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                java.lang.Object r6 = r0.L$1
                kotlinx.coroutines.flow.JQAVH r6 = (kotlinx.coroutines.flow.JQAVH) r6
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.flow.Jg4Z0Io9$MY3jR r2 = (kotlinx.coroutines.flow.Jg4Z0Io9.MY3jR) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L40:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.HicDZW r7 = r5.njNibPNp
                r0.L$0 = r5
                r0.L$1 = r6
                r0.label = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.oZ7qYn(r7, r6, r0)
                if (r7 != r1) goto L52
                goto L6e
            L52:
                r2 = r5
            L53:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L6f
                kotlin.jvm.functions.Function3 r2 = r2.vo5p9AUA
                r4 = 0
                r0.L$0 = r4
                r0.L$1 = r4
                r0.label = r3
                r3 = 6
                kotlin.jvm.internal.InlineMarker.mark(r3)
                java.lang.Object r6 = r2.invoke(r6, r7, r0)
                r7 = 7
                kotlin.jvm.internal.InlineMarker.mark(r7)
                if (r6 != r1) goto L6f
            L6e:
                return r1
            L6f:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Jg4Z0Io9.MY3jR.collect(kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function4 {
        final /* synthetic */ Function2<Throwable, Continuation<? super Boolean>, Object> $predicate;
        final /* synthetic */ long $retries;
        /* synthetic */ long J$0;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(long j10, Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super N1vNRFSd> continuation) {
            super(4, continuation);
            this.$retries = j10;
            this.$predicate = function2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((JQAVH) obj, (Throwable) obj2, ((Number) obj3).longValue(), (Continuation<? super Boolean>) obj4);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th2 = (Throwable) this.L$0;
                if (this.J$0 < this.$retries) {
                    Function2<Throwable, Continuation<? super Boolean>, Object> function2 = this.$predicate;
                    this.label = 1;
                    obj = function2.invoke(th2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(z);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = ((Boolean) obj).booleanValue();
            return Boxing.boxBoolean(z10);
        }

        public final Object invoke(JQAVH jqavh, Throwable th2, long j10, Continuation<? super Boolean> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$retries, this.$predicate, continuation);
            n1vNRFSd.L$0 = th2;
            n1vNRFSd.J$0 = j10;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ JQAVH njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.emit(null, this);
            }
        }

        public RFQ3AA8(JQAVH jqavh, Ref.ObjectRef objectRef) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
            MY3jR mY3jR;
            RFQ3AA8 rfq3aa8;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj2 = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    rfq3aa8.vo5p9AUA.element = th;
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj2);
            try {
                JQAVH jqavh = this.njNibPNp;
                mY3jR.L$0 = this;
                mY3jR.label = 1;
                if (jqavh.emit(obj, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                rfq3aa8 = this;
                rfq3aa8.vo5p9AUA.element = th;
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ Function4 vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            int I$0;
            long J$0;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return XbU7b.this.collect(null, this);
            }
        }

        public XbU7b(HicDZW hicDZW, Function4 function4) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function4;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0078  */
        /* JADX WARN: Code duplicated, block: B:26:0x0097  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[PHI: r2 r5 r7 r12
  0x00a6: PHI (r2v5 kotlinx.coroutines.flow.JQAVH) = (r2v1 kotlinx.coroutines.flow.JQAVH), (r2v6 kotlinx.coroutines.flow.JQAVH) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r5v3 long) = (r5v1 long), (r5v5 long) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r7v4 kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b) = (r7v0 kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b), (r7v5 kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a6: PHI (r12v7 int) = (r12v1 int), (r12v12 int) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlinx.coroutines.flow.HicDZW
        public java.lang.Object collect(kotlinx.coroutines.flow.JQAVH r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof kotlinx.coroutines.flow.Jg4Z0Io9.XbU7b.MY3jR
                if (r0 == 0) goto L13
                r0 = r13
                kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b$MY3jR r0 = (kotlinx.coroutines.flow.Jg4Z0Io9.XbU7b.MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b$MY3jR r0 = new kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b$MY3jR
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L52
                if (r2 == r4) goto L42
                if (r2 != r3) goto L3a
                long r5 = r0.J$0
                java.lang.Object r12 = r0.L$2
                java.lang.Throwable r12 = (java.lang.Throwable) r12
                java.lang.Object r2 = r0.L$1
                kotlinx.coroutines.flow.JQAVH r2 = (kotlinx.coroutines.flow.JQAVH) r2
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b r7 = (kotlinx.coroutines.flow.Jg4Z0Io9.XbU7b) r7
                kotlin.ResultKt.throwOnFailure(r13)
                goto L9a
            L3a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L42:
                int r12 = r0.I$0
                long r5 = r0.J$0
                java.lang.Object r2 = r0.L$1
                kotlinx.coroutines.flow.JQAVH r2 = (kotlinx.coroutines.flow.JQAVH) r2
                java.lang.Object r7 = r0.L$0
                kotlinx.coroutines.flow.Jg4Z0Io9$XbU7b r7 = (kotlinx.coroutines.flow.Jg4Z0Io9.XbU7b) r7
                kotlin.ResultKt.throwOnFailure(r13)
                goto L74
            L52:
                kotlin.ResultKt.throwOnFailure(r13)
                r5 = 0
                r13 = r11
            L58:
                kotlinx.coroutines.flow.HicDZW r2 = r13.njNibPNp
                r0.L$0 = r13
                r0.L$1 = r12
                r7 = 0
                r0.L$2 = r7
                r0.J$0 = r5
                r7 = 0
                r0.I$0 = r7
                r0.label = r4
                java.lang.Object r2 = kotlinx.coroutines.flow.Lx1jI.oZ7qYn(r2, r12, r0)
                if (r2 != r1) goto L6f
                goto L96
            L6f:
                r10 = r2
                r2 = r12
                r12 = r7
                r7 = r13
                r13 = r10
            L74:
                java.lang.Throwable r13 = (java.lang.Throwable) r13
                if (r13 == 0) goto La6
                kotlin.jvm.functions.Function4 r12 = r7.vo5p9AUA
                java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                r0.L$0 = r7
                r0.L$1 = r2
                r0.L$2 = r13
                r0.J$0 = r5
                r0.label = r3
                r9 = 6
                kotlin.jvm.internal.InlineMarker.mark(r9)
                java.lang.Object r12 = r12.invoke(r2, r13, r8, r0)
                r8 = 7
                kotlin.jvm.internal.InlineMarker.mark(r8)
                if (r12 != r1) goto L97
            L96:
                return r1
            L97:
                r10 = r13
                r13 = r12
                r12 = r10
            L9a:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto La8
                r12 = 1
                long r5 = r5 + r12
                r12 = r4
            La6:
                r13 = r7
                goto La9
            La8:
                throw r12
            La9:
                if (r12 != 0) goto Lae
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            Lae:
                r12 = r2
                goto L58
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Jg4Z0Io9.XbU7b.collect(kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object aXYSYCVY(HicDZW hicDZW, JQAVH jqavh, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        Ref.ObjectRef objectRef;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                JQAVH rfq3aa8 = new RFQ3AA8(jqavh, objectRef2);
                aAnYcst.L$0 = objectRef2;
                aAnYcst.label = 1;
                if (hicDZW.collect(rfq3aa8, aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                objectRef = objectRef2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aAnYcst.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) objectRef.element;
        if (zDWsfFRp(th, th4) || eLbhX59K(th, aAnYcst.get$context())) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            ExceptionsKt.addSuppressed(th4, th);
            throw th4;
        }
        ExceptionsKt.addSuppressed(th, th4);
        throw th;
    }

    public static final HicDZW dUI84(HicDZW hicDZW, Function4 function4) {
        return new XbU7b(hicDZW, function4);
    }

    public static final boolean eLbhX59K(Throwable th2, CoroutineContext coroutineContext) {
        IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        if (iDClkQ0 == null || !iDClkQ0.isCancelled()) {
            return false;
        }
        return zDWsfFRp(th2, iDClkQ0.eTQUrp());
    }

    public static final HicDZW eszJ2B0a(HicDZW hicDZW, Function3 function3) {
        return new MY3jR(hicDZW, function3);
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW, long j10, Function2 function2) {
        if (j10 > 0) {
            return Lx1jI.kOOHmYh(hicDZW, new N1vNRFSd(j10, function2, null));
        }
        throw new IllegalArgumentException(("Expected positive amount of retries, but had " + j10).toString());
    }

    public static /* synthetic */ HicDZW osx7Pl0E(HicDZW hicDZW, long j10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = LongCompanionObject.MAX_VALUE;
        }
        if ((i10 & 2) != 0) {
            function2 = new LNd998w(null);
        }
        return Lx1jI.bzHsCEa(hicDZW, j10, function2);
    }

    public static final boolean zDWsfFRp(Throwable th2, Throwable th3) {
        return th3 != null && Intrinsics.areEqual(th3, th2);
    }
}
