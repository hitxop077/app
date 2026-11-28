package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 {
    public final Function2 aXYSYCVY;
    public final kotlinx.coroutines.channels.W7Cnq5 eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public final androidx.datastore.core.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
  0x0051: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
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
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L51
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                androidx.datastore.core.PGzD6265 r6 = androidx.datastore.core.PGzD6265.this
                androidx.datastore.core.AAnYcst r6 = androidx.datastore.core.PGzD6265.eLbhX59K(r6)
                int r6 = r6.aXYSYCVY()
                if (r6 <= 0) goto L6c
            L31:
                androidx.datastore.core.PGzD6265 r6 = androidx.datastore.core.PGzD6265.this
                kotlinx.coroutines.QLaNltKD r6 = androidx.datastore.core.PGzD6265.zDWsfFRp(r6)
                kotlinx.coroutines.YcaGN.oZ7qYn(r6)
                androidx.datastore.core.PGzD6265 r6 = androidx.datastore.core.PGzD6265.this
                kotlin.jvm.functions.Function2 r1 = androidx.datastore.core.PGzD6265.eszJ2B0a(r6)
                androidx.datastore.core.PGzD6265 r6 = androidx.datastore.core.PGzD6265.this
                kotlinx.coroutines.channels.W7Cnq5 r6 = androidx.datastore.core.PGzD6265.aXYSYCVY(r6)
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r6.sMxPLer(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                androidx.datastore.core.PGzD6265 r6 = androidx.datastore.core.PGzD6265.this
                androidx.datastore.core.AAnYcst r6 = androidx.datastore.core.PGzD6265.eLbhX59K(r6)
                int r6 = r6.eszJ2B0a()
                if (r6 != 0) goto L31
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.PGzD6265.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function1<Throwable, Unit> $onComplete;
        final /* synthetic */ Function2<Object, Throwable, Unit> $onUndeliveredElement;
        final /* synthetic */ PGzD6265 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Throwable, Unit> function1, PGzD6265 pGzD6265, Function2<Object, ? super Throwable, Unit> function2) {
            super(1);
            this.$onComplete = function1;
            this.this$0 = pGzD6265;
            this.$onUndeliveredElement = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            Unit unit;
            this.$onComplete.invoke(th2);
            this.this$0.eLbhX59K.c1pvtY(th2);
            do {
                Object objOsx7Pl0E = kotlinx.coroutines.channels.Lx1jI.osx7Pl0E(this.this$0.eLbhX59K.mTWLV());
                if (objOsx7Pl0E != null) {
                    this.$onUndeliveredElement.invoke(objOsx7Pl0E, th2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } while (unit != null);
        }
    }

    public PGzD6265(QLaNltKD scope, Function1 onComplete, Function2 onUndeliveredElement, Function2 consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = consumeMessage;
        this.eLbhX59K = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(IntCompanionObject.MAX_VALUE, null, null, 6, null);
        this.zDWsfFRp = new androidx.datastore.core.AAnYcst(0);
        IDClkQ0 iDClkQ0 = (IDClkQ0) scope.getCoroutineContext().get(IDClkQ0.eTQUrp);
        if (iDClkQ0 != null) {
            iDClkQ0.q1ORKN(new MY3jR(onComplete, this, onUndeliveredElement));
        }
    }

    public final void ivfTYNl(Object obj) throws Throwable {
        Object objELbhX59K = this.eLbhX59K.eLbhX59K(obj);
        if (objELbhX59K instanceof kotlinx.coroutines.channels.Lx1jI.MY3jR) {
            Throwable thIvfTYNl = kotlinx.coroutines.channels.Lx1jI.ivfTYNl(objELbhX59K);
            if (thIvfTYNl != null) {
                throw thIvfTYNl;
            }
            throw new kotlinx.coroutines.channels.VI3TfJlk("Channel was closed normally");
        }
        if (!kotlinx.coroutines.channels.Lx1jI.rjljd6i(objELbhX59K)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.zDWsfFRp.eLbhX59K() == 0) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new AAnYcst(null), 3, null);
        }
    }
}
