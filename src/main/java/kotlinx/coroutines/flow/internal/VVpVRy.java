package kotlinx.coroutines.flow.internal;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Object[]> $arrayFactory;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW[] $flows;
        final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_combineInternal;
        final /* synthetic */ Function3<kotlinx.coroutines.flow.JQAVH, Object[], Continuation<? super Unit>, Object> $transform;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1524MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW[] $flows;
            final /* synthetic */ int $i;
            final /* synthetic */ AtomicInteger $nonClosed;
            final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $resultChannel;
            int label;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1525MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 njNibPNp;
                public final /* synthetic */ int vo5p9AUA;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1526MY3jR extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public C1526MY3jR(Continuation<? super C1526MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1525MY3jR.this.emit(null, this);
                    }
                }

                public C1525MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, int i10) {
                    this.njNibPNp = w7Cnq5;
                    this.vo5p9AUA = i10;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
                
                    if (kotlinx.coroutines.DfHk7.eszJ2B0a(r0) == r1) goto L21;
                 */
                @Override // kotlinx.coroutines.flow.JQAVH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof kotlinx.coroutines.flow.internal.VVpVRy.MY3jR.C1524MY3jR.C1525MY3jR.C1526MY3jR
                        if (r0 == 0) goto L13
                        r0 = r8
                        kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR$MY3jR$MY3jR r0 = (kotlinx.coroutines.flow.internal.VVpVRy.MY3jR.C1524MY3jR.C1525MY3jR.C1526MY3jR) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR$MY3jR$MY3jR r0 = new kotlinx.coroutines.flow.internal.VVpVRy$MY3jR$MY3jR$MY3jR$MY3jR
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L4d
                    L38:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.channels.W7Cnq5 r8 = r6.njNibPNp
                        kotlin.collections.IndexedValue r2 = new kotlin.collections.IndexedValue
                        int r5 = r6.vo5p9AUA
                        r2.<init>(r5, r7)
                        r0.label = r4
                        java.lang.Object r7 = r8.nyeBEo(r2, r0)
                        if (r7 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.label = r3
                        java.lang.Object r7 = kotlinx.coroutines.DfHk7.eszJ2B0a(r0)
                        if (r7 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.VVpVRy.MY3jR.C1524MY3jR.C1525MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1524MY3jR(kotlinx.coroutines.flow.HicDZW[] hicDZWArr, int i10, AtomicInteger atomicInteger, kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Continuation<? super C1524MY3jR> continuation) {
                super(2, continuation);
                this.$flows = hicDZWArr;
                this.$i = i10;
                this.$nonClosed = atomicInteger;
                this.$resultChannel = w7Cnq5;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1524MY3jR(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.flow.HicDZW[] hicDZWArr = this.$flows;
                        int i11 = this.$i;
                        kotlinx.coroutines.flow.HicDZW hicDZW = hicDZWArr[i11];
                        C1525MY3jR c1525MY3jR = new C1525MY3jR(this.$resultChannel, i11);
                        this.label = 1;
                        if (hicDZW.collect(c1525MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (this.$nonClosed.decrementAndGet() == 0) {
                        kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$resultChannel, null, 1, null);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    if (this.$nonClosed.decrementAndGet() == 0) {
                        kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$resultChannel, null, 1, null);
                    }
                    throw th2;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1524MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(kotlinx.coroutines.flow.HicDZW[] hicDZWArr, Function0<Object[]> function0, Function3<? super kotlinx.coroutines.flow.JQAVH, ? super Object[], ? super Continuation<? super Unit>, ? extends Object> function3, kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$flows = hicDZWArr;
            this.$arrayFactory = function0;
            this.$transform = function3;
            this.$this_combineInternal = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e6 A[EDGE_INSN: B:35:0x00e6->B:44:0x0129 BREAK  A[LOOP:0: B:28:0x00c1->B:47:?]] */
        /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:41:0x0109  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x0109
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.VVpVRy.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object eszJ2B0a(kotlinx.coroutines.flow.JQAVH jqavh, kotlinx.coroutines.flow.HicDZW[] hicDZWArr, Function0 function0, Function3 function3, Continuation continuation) {
        Object objEszJ2B0a = VI3TfJlk.eszJ2B0a(new MY3jR(hicDZWArr, function0, function3, jqavh, null), continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }
}
