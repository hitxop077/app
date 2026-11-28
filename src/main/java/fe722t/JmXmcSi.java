package fe722t;

import android.content.Context;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi extends ContinuationImpl {
    public int IIO011l0l1;
    public /* synthetic */ Object IIllllIO;
    public Context O010OlO1O1;
    public GMtmhHQ OI0Ol00lIIll;
    public final /* synthetic */ GMtmhHQ OIII1llI0;
    public int l01OO00l11l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(GMtmhHQ gMtmhHQ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.OIII1llI0 = gMtmhHQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IIllllIO = obj;
        this.l01OO00l11l1 |= Integer.MIN_VALUE;
        return this.OIII1llI0.oZ7qYn(null, this);
    }
}
