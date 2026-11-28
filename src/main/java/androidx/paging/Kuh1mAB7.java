package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ Function2 vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.Kuh1mAB7$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0649MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0649MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Function2 function2) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof androidx.paging.Kuh1mAB7.AAnYcst.MY3jR.C0649MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    androidx.paging.Kuh1mAB7$AAnYcst$MY3jR$MY3jR r0 = (androidx.paging.Kuh1mAB7.AAnYcst.MY3jR.C0649MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.paging.Kuh1mAB7$AAnYcst$MY3jR$MY3jR r0 = new androidx.paging.Kuh1mAB7$AAnYcst$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5f
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r7 = (kotlinx.coroutines.flow.JQAVH) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L53
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlinx.coroutines.flow.JQAVH r8 = r6.njNibPNp
                    androidx.paging.RNKsLmd r7 = (androidx.paging.RNKsLmd) r7
                    kotlin.jvm.functions.Function2 r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = r7.eLbhX59K(r2, r0)
                    if (r7 != r1) goto L50
                    goto L5e
                L50:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L53:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L5f
                L5e:
                    return r1
                L5f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.Kuh1mAB7.AAnYcst.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Function2 vo5p9AUA;

        /* JADX INFO: renamed from: androidx.paging.Kuh1mAB7$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0650MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ Function2 vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.Kuh1mAB7$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0651MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0651MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0650MY3jR.this.emit(null, this);
                }
            }

            public C0650MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Function2 function2) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof androidx.paging.Kuh1mAB7.MY3jR.C0650MY3jR.C0651MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    androidx.paging.Kuh1mAB7$MY3jR$MY3jR$MY3jR r0 = (androidx.paging.Kuh1mAB7.MY3jR.C0650MY3jR.C0651MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.paging.Kuh1mAB7$MY3jR$MY3jR$MY3jR r0 = new androidx.paging.Kuh1mAB7$MY3jR$MY3jR$MY3jR
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5f
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r7 = (kotlinx.coroutines.flow.JQAVH) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L53
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    kotlinx.coroutines.flow.JQAVH r8 = r6.njNibPNp
                    androidx.paging.RNKsLmd r7 = (androidx.paging.RNKsLmd) r7
                    kotlin.jvm.functions.Function2 r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = r7.eszJ2B0a(r2, r0)
                    if (r7 != r1) goto L50
                    goto L5e
                L50:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L53:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L5f
                L5e:
                    return r1
                L5f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.Kuh1mAB7.MY3jR.C0650MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, Function2 function2) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = function2;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0650MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ CWlPQz9u aXYSYCVY(CWlPQz9u cWlPQz9u, KpPYc30 terminalSeparatorType, Function3 generator) {
        Intrinsics.checkNotNullParameter(cWlPQz9u, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(generator, "generator");
        return new CWlPQz9u(Db8eU7XV.eLbhX59K(cWlPQz9u.zDWsfFRp(), terminalSeparatorType, generator), cWlPQz9u.osx7Pl0E(), cWlPQz9u.ivfTYNl(), null, 8, null);
    }

    public static /* synthetic */ CWlPQz9u eLbhX59K(CWlPQz9u cWlPQz9u, KpPYc30 kpPYc30, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kpPYc30 = KpPYc30.FULLY_COMPLETE;
        }
        return aXYSYCVY(cWlPQz9u, kpPYc30, function3);
    }

    public static final /* synthetic */ CWlPQz9u eszJ2B0a(CWlPQz9u cWlPQz9u, Function2 predicate) {
        Intrinsics.checkNotNullParameter(cWlPQz9u, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new CWlPQz9u(new MY3jR(cWlPQz9u.zDWsfFRp(), predicate), cWlPQz9u.osx7Pl0E(), cWlPQz9u.ivfTYNl(), null, 8, null);
    }

    public static final /* synthetic */ CWlPQz9u zDWsfFRp(CWlPQz9u cWlPQz9u, Function2 transform) {
        Intrinsics.checkNotNullParameter(cWlPQz9u, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new CWlPQz9u(new AAnYcst(cWlPQz9u.zDWsfFRp(), transform), cWlPQz9u.osx7Pl0E(), cWlPQz9u.ivfTYNl(), null, 8, null);
    }
}
