package androidx.paging;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Db8eU7XV {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3<Object, Object, Continuation<Object>, Object> $generator;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<Object, Object, ? super Continuation<Object>, ? extends Object> function3, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$generator = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Object obj3 = this.L$1;
            Function3<Object, Object, Continuation<Object>, Object> function3 = this.$generator;
            this.L$0 = null;
            this.label = 1;
            Object objInvoke = function3.invoke(obj2, obj3, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Continuation<Object> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$generator, continuation);
            aAnYcst.L$0 = obj;
            aAnYcst.L$1 = obj2;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ B7egvu vo5p9AUA;

        /* JADX INFO: renamed from: androidx.paging.Db8eU7XV$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0637MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ B7egvu vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.Db8eU7XV$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0638MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0638MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0637MY3jR.this.emit(null, this);
                }
            }

            public C0637MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, B7egvu b7egvu) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = b7egvu;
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
                    boolean r0 = r8 instanceof androidx.paging.Db8eU7XV.MY3jR.C0637MY3jR.C0638MY3jR
                    if (r0 == 0) goto L13
                    r0 = r8
                    androidx.paging.Db8eU7XV$MY3jR$MY3jR$MY3jR r0 = (androidx.paging.Db8eU7XV.MY3jR.C0637MY3jR.C0638MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.paging.Db8eU7XV$MY3jR$MY3jR$MY3jR r0 = new androidx.paging.Db8eU7XV$MY3jR$MY3jR$MY3jR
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
                    androidx.paging.B7egvu r2 = r6.vo5p9AUA
                    r0.L$0 = r8
                    r0.label = r4
                    java.lang.Object r7 = r2.eLbhX59K(r7, r0)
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
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.Db8eU7XV.MY3jR.C0637MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, B7egvu b7egvu) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = b7egvu;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0637MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Db8eU7XV.zDWsfFRp(null, null, this);
        }
    }

    public static final void aXYSYCVY(List list, Object obj, int[] originalPageOffsets, int i10, int i11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        if (obj == null) {
            return;
        }
        list.add(ivfTYNl(obj, originalPageOffsets, i10, i11));
    }

    public static final kotlinx.coroutines.flow.HicDZW eLbhX59K(kotlinx.coroutines.flow.HicDZW hicDZW, KpPYc30 terminalSeparatorType, Function3 generator) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(generator, "generator");
        return new MY3jR(hicDZW, new B7egvu(terminalSeparatorType, new AAnYcst(generator, null)));
    }

    public static final void eszJ2B0a(List list, Object obj, FtRxP0tp ftRxP0tp, FtRxP0tp ftRxP0tp2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int[] iArrIvfTYNl = ftRxP0tp != null ? ftRxP0tp.ivfTYNl() : null;
        int[] iArrIvfTYNl2 = ftRxP0tp2 != null ? ftRxP0tp2.ivfTYNl() : null;
        if (iArrIvfTYNl != null && iArrIvfTYNl2 != null) {
            iArrIvfTYNl = CollectionsKt.toIntArray(CollectionsKt.sorted(ArraysKt.distinct(ArraysKt.plus(iArrIvfTYNl, iArrIvfTYNl2))));
        } else if (iArrIvfTYNl == null && iArrIvfTYNl2 != null) {
            iArrIvfTYNl = iArrIvfTYNl2;
        } else if (iArrIvfTYNl == null || iArrIvfTYNl2 != null) {
            throw new IllegalArgumentException("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
        }
        aXYSYCVY(list, obj, iArrIvfTYNl, i10, i11);
    }

    public static final FtRxP0tp ivfTYNl(Object separator, int[] originalPageOffsets, int i10, int i11) {
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(originalPageOffsets, "originalPageOffsets");
        return new FtRxP0tp(originalPageOffsets, CollectionsKt.listOf(separator), i10, CollectionsKt.listOf(Integer.valueOf(i11)));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d1 -> B:12:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object zDWsfFRp(androidx.paging.FtRxP0tp r11, kotlin.jvm.functions.Function3 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.Db8eU7XV.zDWsfFRp(androidx.paging.FtRxP0tp, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
