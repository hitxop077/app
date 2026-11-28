package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ Object njNibPNp;

        public AAnYcst(Object obj) {
            this.njNibPNp = obj;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objEmit = jqavh.emit(this.njNibPNp, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements HicDZW {
        public final /* synthetic */ Object[] njNibPNp;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        public static final class C1504MY3jR extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public C1504MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.collect(null, this);
            }
        }

        public MY3jR(Object[] objArr) {
            this.njNibPNp = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:19:0x0060). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlinx.coroutines.flow.HicDZW
        public java.lang.Object collect(kotlinx.coroutines.flow.JQAVH r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof kotlinx.coroutines.flow.Bv3FS.MY3jR.C1504MY3jR
                if (r0 == 0) goto L13
                r0 = r8
                kotlinx.coroutines.flow.Bv3FS$MY3jR$MY3jR r0 = (kotlinx.coroutines.flow.Bv3FS.MY3jR.C1504MY3jR) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                kotlinx.coroutines.flow.Bv3FS$MY3jR$MY3jR r0 = new kotlinx.coroutines.flow.Bv3FS$MY3jR$MY3jR
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r7 = r0.I$1
                int r2 = r0.I$0
                java.lang.Object r4 = r0.L$1
                kotlinx.coroutines.flow.JQAVH r4 = (kotlinx.coroutines.flow.JQAVH) r4
                java.lang.Object r5 = r0.L$0
                kotlinx.coroutines.flow.Bv3FS$MY3jR r5 = (kotlinx.coroutines.flow.Bv3FS.MY3jR) r5
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r4
                goto L60
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object[] r8 = r6.njNibPNp
                int r8 = r8.length
                r2 = 0
                r5 = r8
                r8 = r7
                r7 = r5
                r5 = r6
            L49:
                if (r2 >= r7) goto L62
                java.lang.Object[] r4 = r5.njNibPNp
                r4 = r4[r2]
                r0.L$0 = r5
                r0.L$1 = r8
                r0.I$0 = r2
                r0.I$1 = r7
                r0.label = r3
                java.lang.Object r4 = r8.emit(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                int r2 = r2 + r3
                goto L49
            L62:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.Bv3FS.MY3jR.collect(kotlinx.coroutines.flow.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final HicDZW aXYSYCVY(Function2 function2) {
        return new XbU7b(function2, null, 0, null, 14, null);
    }

    public static final HicDZW eLbhX59K() {
        return GU39Hcg.njNibPNp;
    }

    public static final HicDZW eszJ2B0a(Function2 function2) {
        return new kotlinx.coroutines.flow.AAnYcst(function2, null, 0, null, 14, null);
    }

    public static final HicDZW ivfTYNl(Object obj) {
        return new AAnYcst(obj);
    }

    public static final HicDZW osx7Pl0E(Object... objArr) {
        return new MY3jR(objArr);
    }

    public static final HicDZW zDWsfFRp(Function2 function2) {
        return new EY5bX(function2);
    }
}
