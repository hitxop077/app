package com.paytm.scannerx.feature;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final C1199MY3jR aXYSYCVY = new C1199MY3jR(null);
    public final CWlPQz9u eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst(continuation);
            aAnYcst.Z$0 = ((Boolean) obj).booleanValue();
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            if (r5.eszJ2B0a(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        
            if (r5.aXYSYCVY(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L42
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                boolean r5 = r4.Z$0
                if (r5 == 0) goto L32
                com.paytm.scannerx.feature.MY3jR r5 = com.paytm.scannerx.feature.MY3jR.this
                r5.getClass()
                com.paytm.scannerx.feature.MY3jR r5 = com.paytm.scannerx.feature.MY3jR.this
                r4.label = r3
                java.lang.Object r5 = r5.eszJ2B0a(r4)
                if (r5 != r0) goto L42
                goto L41
            L32:
                com.paytm.scannerx.feature.MY3jR r5 = com.paytm.scannerx.feature.MY3jR.this
                r5.getClass()
                com.paytm.scannerx.feature.MY3jR r5 = com.paytm.scannerx.feature.MY3jR.this
                r4.label = r2
                java.lang.Object r5 = r5.aXYSYCVY(r4)
                if (r5 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.feature.MY3jR.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.feature.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1199MY3jR {
        public /* synthetic */ C1199MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1199MY3jR() {
        }
    }

    public MY3jR(CWlPQz9u isEnabled) {
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        this.eszJ2B0a = isEnabled;
    }

    public static /* synthetic */ Object eLbhX59K(MY3jR mY3jR, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public Object aXYSYCVY(Continuation continuation) {
        return eLbhX59K(this, continuation);
    }

    public abstract Object eszJ2B0a(Continuation continuation);

    public final Object zDWsfFRp(Continuation continuation) {
        Object objQLLw0g = Lx1jI.qLLw0g(this.eszJ2B0a, new AAnYcst(null), continuation);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }
}
