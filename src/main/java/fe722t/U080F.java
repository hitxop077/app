package fe722t;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends SuspendLambda implements Function2 {
    public String IIO011l0l1;
    public String IIllllIO;
    public String O010OlO1O1;
    public RNKsLmd OI0Ol00lIIll;
    public boolean OIII1llI0;
    public int l01OO00l11l1;
    public final /* synthetic */ String l0IIlOl1lOl0;
    public final /* synthetic */ RNKsLmd l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(RNKsLmd rNKsLmd, String str, Continuation continuation) {
        super(2, continuation);
        this.l1IIOI011llI = rNKsLmd;
        this.l0IIlOl1lOl0 = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new U080F(this.l1IIOI011llI, this.l0IIlOl1lOl0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new U080F(this.l1IIOI011llI, this.l0IIlOl1lOl0, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x011f, code lost:
    
        if (r4.q1ORKN(r7, r8, r12) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.U080F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
