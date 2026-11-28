package fe722t;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends ContinuationImpl {
    public Map IIO011l0l1;
    public Iterator IIllllIO;
    public Map O010OlO1O1;
    public Context OI0Ol00lIIll;
    public List OIII1llI0;
    public /* synthetic */ Object l01OO00l11l1;
    public int l0IIlOl1lOl0;
    public final /* synthetic */ JyjRhy l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(JyjRhy jyjRhy, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l1IIOI011llI = jyjRhy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l01OO00l11l1 = obj;
        this.l0IIlOl1lOl0 |= Integer.MIN_VALUE;
        return this.l1IIOI011llI.qLLw0g(null, null, this);
    }
}
