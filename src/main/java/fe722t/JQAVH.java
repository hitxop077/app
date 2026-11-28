package fe722t;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH extends ContinuationImpl {
    public Iterator IIO011l0l1;
    public NUIvmoc IIllllIO;
    public Context O010OlO1O1;
    public JyjRhy OI0Ol00lIIll;
    public List OIII1llI0;
    public /* synthetic */ Object l01OO00l11l1;
    public int l0IIlOl1lOl0;
    public final /* synthetic */ JyjRhy l1IIOI011llI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(JyjRhy jyjRhy, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l1IIOI011llI = jyjRhy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l01OO00l11l1 = obj;
        this.l0IIlOl1lOl0 |= Integer.MIN_VALUE;
        return this.l1IIOI011llI.zDWsfFRp(null, null, this);
    }
}
