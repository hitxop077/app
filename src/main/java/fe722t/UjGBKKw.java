package fe722t;

import android.content.Context;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends ContinuationImpl {
    public /* synthetic */ Object IIO011l0l1;
    public final /* synthetic */ JyjRhy IIllllIO;
    public Iterator O010OlO1O1;
    public Context OI0Ol00lIIll;
    public int OIII1llI0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(JyjRhy jyjRhy, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIllllIO = jyjRhy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IIO011l0l1 = obj;
        this.OIII1llI0 |= Integer.MIN_VALUE;
        return this.IIllllIO.q1ORKN(null, null, this);
    }
}
