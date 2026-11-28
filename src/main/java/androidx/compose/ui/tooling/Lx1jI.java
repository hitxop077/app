package androidx.compose.ui.tooling;

import androidx.compose.ui.layout.IMpOqqn;
import fxz8mb.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final SFMiYa aXYSYCVY;
    public final List eLbhX59K;
    public Lx1jI eszJ2B0a;
    public final Sequence zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = Lx1jI.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:18:0x006a->B:28:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
        
            if (r1.yield(r6, r5) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r5.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r5.L$0
                kotlin.sequences.SequenceScope r3 = (kotlin.sequences.SequenceScope) r3
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6a
            L1a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L22:
                java.lang.Object r1 = r5.L$0
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3f
            L2a:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
                androidx.compose.ui.tooling.Lx1jI r6 = androidx.compose.ui.tooling.Lx1jI.this
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r1.yield(r6, r5)
                if (r6 != r0) goto L3f
                goto L82
            L3f:
                androidx.compose.ui.tooling.Lx1jI r6 = androidx.compose.ui.tooling.Lx1jI.this
                java.util.List r6 = r6.eLbhX59K()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r6 = r6.iterator()
            L50:
                boolean r4 = r6.hasNext()
                if (r4 == 0) goto L64
                java.lang.Object r4 = r6.next()
                androidx.compose.ui.tooling.Lx1jI r4 = (androidx.compose.ui.tooling.Lx1jI) r4
                kotlin.sequences.Sequence r4 = r4.aXYSYCVY()
                kotlin.collections.CollectionsKt.addAll(r3, r4)
                goto L50
            L64:
                java.util.Iterator r6 = r3.iterator()
                r3 = r1
                r1 = r6
            L6a:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L83
                java.lang.Object r6 = r1.next()
                androidx.compose.ui.tooling.Lx1jI r6 = (androidx.compose.ui.tooling.Lx1jI) r6
                r5.L$0 = r3
                r5.L$1 = r1
                r5.label = r2
                java.lang.Object r6 = r3.yield(r6, r5)
                if (r6 != r0) goto L6a
            L82:
                return r0
            L83:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.tooling.Lx1jI.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super Lx1jI> sequenceScope, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(Lx1jI lx1jI, SFMiYa sFMiYa) {
        this.eszJ2B0a = lx1jI;
        this.aXYSYCVY = sFMiYa;
        List listELbhX59K = sFMiYa.eLbhX59K();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listELbhX59K, 10));
        Iterator it2 = listELbhX59K.iterator();
        while (it2.hasNext()) {
            arrayList.add(new Lx1jI(this, (SFMiYa) it2.next()));
        }
        this.eLbhX59K = CollectionsKt.toMutableList((Collection) arrayList);
        this.zDWsfFRp = SequencesKt.sequence(new MY3jR(null));
    }

    public final Sequence aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public final Lx1jI eszJ2B0a() {
        Lx1jI lx1jI = this.eszJ2B0a;
        if (lx1jI == null) {
            return this;
        }
        Intrinsics.checkNotNull(lx1jI);
        return lx1jI.eszJ2B0a();
    }

    public final void ivfTYNl(Lx1jI lx1jI) {
        List list;
        Lx1jI lx1jI2 = this.eszJ2B0a;
        if (lx1jI2 != null && (list = lx1jI2.eLbhX59K) != null) {
            list.remove(this);
        }
        lx1jI.eLbhX59K.add(this);
        this.eszJ2B0a = lx1jI;
    }

    public final SFMiYa osx7Pl0E() {
        String strZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
        int iOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        VI3TfJlk vI3TfJlkAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        tmwql.JQAVH jqavhDUI84 = this.aXYSYCVY.dUI84();
        List list = this.eLbhX59K;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Lx1jI) it2.next()).osx7Pl0E());
        }
        return new SFMiYa(strZDWsfFRp, iOsx7Pl0E, vI3TfJlkAXYSYCVY, jqavhDUI84, arrayList, this.aXYSYCVY.ivfTYNl());
    }

    public final IMpOqqn zDWsfFRp() {
        Object objIvfTYNl = this.aXYSYCVY.ivfTYNl();
        if (objIvfTYNl instanceof IMpOqqn) {
            return (IMpOqqn) objIvfTYNl;
        }
        return null;
    }

    public Lx1jI(SFMiYa sFMiYa) {
        this(null, sFMiYa);
    }
}
