package fe722t;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S extends ContinuationImpl {
    public Function0 IIO011l0l1;
    public Exception IIllllIO;
    public int IOI0lIIO0I;
    public String O010OlO1O1;
    public GMtmhHQ OI0Ol00lIIll;
    public int OIII1llI0;
    public int l01OO00l11l1;
    public final /* synthetic */ GMtmhHQ l0IIlOl1lOl0;
    public /* synthetic */ Object l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1KGSb0S(GMtmhHQ gMtmhHQ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l0IIlOl1lOl0 = gMtmhHQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l1IIOI011llI = obj;
        this.IOI0lIIO0I |= Integer.MIN_VALUE;
        return this.l0IIlOl1lOl0.yxejkub(null, null, this);
    }
}
