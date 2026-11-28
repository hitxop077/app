package fe722t;

import android.content.Context;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J extends ContinuationImpl {
    public final /* synthetic */ GMtmhHQ IIO011l0l1;
    public int IIllllIO;
    public /* synthetic */ Object O010OlO1O1;
    public Context OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qq2TyU2J(GMtmhHQ gMtmhHQ, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.IIO011l0l1 = gMtmhHQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.O010OlO1O1 = obj;
        this.IIllllIO |= Integer.MIN_VALUE;
        return this.IIO011l0l1.dUI84(null, this);
    }
}
