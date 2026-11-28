package androidx.room.coroutines;

import androidx.room.Qq2TyU2J;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ Qq2TyU2J vo5p9AUA;
        public final /* synthetic */ Function1 zYD7SXW6;

        /* JADX INFO: renamed from: androidx.room.coroutines.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0695MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ Qq2TyU2J vo5p9AUA;
            public final /* synthetic */ Function1 zYD7SXW6;

            /* JADX INFO: renamed from: androidx.room.coroutines.JQAVH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0696MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0696MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0695MY3jR.this.emit(null, this);
                }
            }

            public C0695MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Qq2TyU2J qq2TyU2J, boolean z10, Function1 function1) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = qq2TyU2J;
                this.gmzPK = z10;
                this.zYD7SXW6 = function1;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof androidx.room.coroutines.JQAVH.MY3jR.C0695MY3jR.C0696MY3jR
                    if (r0 == 0) goto L13
                    r0 = r9
                    androidx.room.coroutines.JQAVH$MY3jR$MY3jR$MY3jR r0 = (androidx.room.coroutines.JQAVH.MY3jR.C0695MY3jR.C0696MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.room.coroutines.JQAVH$MY3jR$MY3jR$MY3jR r0 = new androidx.room.coroutines.JQAVH$MY3jR$MY3jR$MY3jR
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L63
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.L$0
                    kotlinx.coroutines.flow.JQAVH r8 = (kotlinx.coroutines.flow.JQAVH) r8
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L57
                L3c:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.JQAVH r9 = r7.njNibPNp
                    java.util.Set r8 = (java.util.Set) r8
                    androidx.room.Qq2TyU2J r8 = r7.vo5p9AUA
                    boolean r2 = r7.gmzPK
                    kotlin.jvm.functions.Function1 r5 = r7.zYD7SXW6
                    r0.L$0 = r9
                    r0.label = r4
                    java.lang.Object r8 = androidx.room.util.AAnYcst.osx7Pl0E(r8, r4, r2, r5, r0)
                    if (r8 != r1) goto L54
                    goto L62
                L54:
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L57:
                    r2 = 0
                    r0.L$0 = r2
                    r0.label = r3
                    java.lang.Object r8 = r8.emit(r9, r0)
                    if (r8 != r1) goto L63
                L62:
                    return r1
                L63:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.JQAVH.MY3jR.C0695MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, Qq2TyU2J qq2TyU2J, boolean z10, Function1 function1) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = qq2TyU2J;
            this.gmzPK = z10;
            this.zYD7SXW6 = function1;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0695MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(Qq2TyU2J db2, boolean z10, String[] tableNames, Function1 block) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        return new MY3jR(kotlinx.coroutines.flow.Lx1jI.uTIfLNK0(db2.getInvalidationTracker().q1ORKN((String[]) Arrays.copyOf(tableNames, tableNames.length), true)), db2, z10, block);
    }
}
