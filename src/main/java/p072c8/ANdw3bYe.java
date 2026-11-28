package p072c8;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface ANdw3bYe {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: c8.ANdw3bYe$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0784MY3jR extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f604a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f605b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f606c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f607d;

            public C0784MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f606c = obj;
                this.f607d |= Integer.MIN_VALUE;
                return MY3jR.eszJ2B0a(null, null, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
        
            if (r5.eszJ2B0a(r6, r0) == r1) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object eszJ2B0a(p072c8.ANdw3bYe r5, java.util.List r6, kotlin.coroutines.Continuation r7) {
            /*
                boolean r0 = r7 instanceof c8.ANdw3bYe.MY3jR.C0784MY3jR
                if (r0 == 0) goto L13
                r0 = r7
                c8.ANdw3bYe$MY3jR$MY3jR r0 = (c8.ANdw3bYe.MY3jR.C0784MY3jR) r0
                int r1 = r0.f607d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f607d = r1
                goto L18
            L13:
                c8.ANdw3bYe$MY3jR$MY3jR r0 = new c8.ANdw3bYe$MY3jR$MY3jR
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f606c
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.f607d
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5f
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.f605b
                r6 = r5
                java.util.List r6 = (java.util.List) r6
                java.lang.Object r5 = r0.f604a
                c8.ANdw3bYe r5 = (p072c8.ANdw3bYe) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L51
            L41:
                kotlin.ResultKt.throwOnFailure(r7)
                r0.f604a = r5
                r0.f605b = r6
                r0.f607d = r4
                java.lang.Object r7 = r5.eLbhX59K(r0)
                if (r7 != r1) goto L51
                goto L5e
            L51:
                r7 = 0
                r0.f604a = r7
                r0.f605b = r7
                r0.f607d = r3
                java.lang.Object r5 = r5.eszJ2B0a(r6, r0)
                if (r5 != r1) goto L5f
            L5e:
                return r1
            L5f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: c8.ANdw3bYe.MY3jR.eszJ2B0a(c8.ANdw3bYe, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    HicDZW a();

    Object aXYSYCVY(List list, Continuation continuation);

    Object eLbhX59K(Continuation continuation);

    Object eszJ2B0a(List list, Continuation continuation);
}
