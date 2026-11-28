package fe722t;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IWF8xU2q extends SuspendLambda implements Function2 {
    public final /* synthetic */ RNKsLmd O010OlO1O1;
    public int OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IWF8xU2q(RNKsLmd rNKsLmd, Continuation continuation) {
        super(2, continuation);
        this.O010OlO1O1 = rNKsLmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IWF8xU2q(this.O010OlO1O1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new IWF8xU2q(this.O010OlO1O1, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r5.rjljd6i(r1, r4) == r0) goto L15;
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
            int r1 = r4.OI0Ol00lIIll
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3f
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L30
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            fe722t.JyjRhy r5 = fe722t.JyjRhy.eszJ2B0a
            fe722t.RNKsLmd r1 = r4.O010OlO1O1
            android.content.Context r1 = r1.aXYSYCVY
            r4.OI0Ol00lIIll = r3
            java.lang.Object r5 = r5.uTIfLNK0(r1, r4)
            if (r5 != r0) goto L30
            goto L3e
        L30:
            fe722t.GMtmhHQ r5 = fe722t.GMtmhHQ.eszJ2B0a
            fe722t.RNKsLmd r1 = r4.O010OlO1O1
            android.content.Context r1 = r1.aXYSYCVY
            r4.OI0Ol00lIIll = r2
            java.lang.Object r5 = r5.rjljd6i(r1, r4)
            if (r5 != r0) goto L3f
        L3e:
            return r0
        L3f:
            fe722t.RNKsLmd r5 = r4.O010OlO1O1
            r0 = 0
            r5.zDWsfFRp = r0
            fe722t.RNKsLmd r5 = r4.O010OlO1O1
            r5.ivfTYNl = r0
            fe722t.RNKsLmd r5 = r4.O010OlO1O1
            r1 = 0
            r5.oZ7qYn = r1
            fe722t.RNKsLmd r5 = r4.O010OlO1O1
            r5.osx7Pl0E = r0
            r5.dUI84 = r0
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.IWF8xU2q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
