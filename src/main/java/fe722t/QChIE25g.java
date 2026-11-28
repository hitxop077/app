package fe722t;

import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g extends ContinuationImpl {
    public Object IIO011l0l1;
    public Map IIllllIO;
    public Object O010OlO1O1;
    public JyjRhy OI0Ol00lIIll;
    public List OIII1llI0;
    public /* synthetic */ Object l01OO00l11l1;
    public int l0IIlOl1lOl0;
    public final /* synthetic */ JyjRhy l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(JyjRhy jyjRhy, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l1IIOI011llI = jyjRhy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l01OO00l11l1 = obj;
        this.l0IIlOl1lOl0 |= Integer.MIN_VALUE;
        return this.l1IIOI011llI.oZ7qYn(null, null, null, false, this);
    }
}
