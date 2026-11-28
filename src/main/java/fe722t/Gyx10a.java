package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a extends ContinuationImpl {
    public final /* synthetic */ RNKsLmd IIO011l0l1;
    public int IIllllIO;
    public /* synthetic */ Object O010OlO1O1;
    public RNKsLmd OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(RNKsLmd rNKsLmd, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIO011l0l1 = rNKsLmd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.O010OlO1O1 = obj;
        this.IIllllIO |= Integer.MIN_VALUE;
        return RNKsLmd.zPJpxWz(this.IIO011l0l1, this);
    }
}
