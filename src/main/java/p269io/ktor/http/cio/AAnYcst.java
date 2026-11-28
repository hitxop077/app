package p269io.ktor.http.cio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public List eszJ2B0a = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = AAnYcst.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0040  */
        /* JADX WARN: Code duplicated, block: B:22:0x007c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0040 -> B:12:0x004a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:21:0x0077). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:20:0x0072). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 != r3) goto L20
                int r1 = r9.I$1
                int r4 = r9.I$0
                java.lang.Object r5 = r9.L$2
                int[] r5 = (int[]) r5
                java.lang.Object r6 = r9.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r9.L$0
                kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
                kotlin.ResultKt.throwOnFailure(r10)
                goto L72
            L20:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L28:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
                io.ktor.http.cio.AAnYcst r1 = p269io.ktor.http.cio.AAnYcst.this
                java.util.List r1 = p269io.ktor.http.cio.AAnYcst.eszJ2B0a(r1)
                java.util.Iterator r1 = r1.iterator()
                r4 = r2
            L3a:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L7f
                java.lang.Object r5 = r1.next()
                int[] r5 = (int[]) r5
                r6 = r5
                r5 = r4
                r4 = r1
                r1 = r2
            L4a:
                int r7 = r6.length
                if (r1 >= r7) goto L7c
                io.ktor.http.cio.AAnYcst r7 = p269io.ktor.http.cio.AAnYcst.this
                int r7 = r7.eLbhX59K(r5)
                r8 = -1
                if (r7 == r8) goto L77
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                r9.L$0 = r10
                r9.L$1 = r4
                r9.L$2 = r6
                r9.I$0 = r5
                r9.I$1 = r1
                r9.label = r3
                java.lang.Object r7 = r10.yield(r7, r9)
                if (r7 != r0) goto L6d
                return r0
            L6d:
                r7 = r6
                r6 = r4
                r4 = r5
                r5 = r7
                r7 = r10
            L72:
                r10 = r5
                r5 = r4
                r4 = r6
                r6 = r10
                r10 = r7
            L77:
                int r1 = r1 + 6
                int r5 = r5 + 6
                goto L4a
            L7c:
                r1 = r4
                r4 = r5
                goto L3a
            L7f:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a.size();
    }

    public final void dUI84(int i10, int i11) {
        ((int[]) this.eszJ2B0a.get(i10 / 768))[i10 % 768] = i11;
    }

    public final int eLbhX59K(int i10) {
        return ((int[]) this.eszJ2B0a.get(i10 / 768))[i10 % 768];
    }

    public final void ivfTYNl(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.eszJ2B0a.add(LNd998w.eszJ2B0a.nTsRtF9());
        }
    }

    public final void osx7Pl0E() {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            LNd998w.eszJ2B0a.nyeBEo((int[]) it2.next());
        }
        this.eszJ2B0a.clear();
    }

    public final Sequence zDWsfFRp() {
        return SequencesKt.sequence(new MY3jR(null));
    }
}
