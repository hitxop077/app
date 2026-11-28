package fe722t;

import java.security.Key;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SvaBAkIt extends ContinuationImpl {
    public /* synthetic */ Object IIO011l0l1;
    public final /* synthetic */ O4Wup9pT IIllllIO;
    public Key O010OlO1O1;
    public Object OI0Ol00lIIll;
    public int OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SvaBAkIt(O4Wup9pT o4Wup9pT, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIllllIO = o4Wup9pT;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IIO011l0l1 = obj;
        this.OIII1llI0 |= Integer.MIN_VALUE;
        return this.IIllllIO.aXYSYCVY(null, null, this);
    }
}
