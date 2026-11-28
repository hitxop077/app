package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 extends ContinuationImpl {
    public /* synthetic */ Object IIO011l0l1;
    public final /* synthetic */ O4Wup9pT IIllllIO;
    public byte[] O010OlO1O1;
    public byte[] OI0Ol00lIIll;
    public int OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(O4Wup9pT o4Wup9pT, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIllllIO = o4Wup9pT;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IIO011l0l1 = obj;
        this.OIII1llI0 |= Integer.MIN_VALUE;
        return this.IIllllIO.eszJ2B0a(null, null, this);
    }
}
