package tf9n8a5;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IvVqPzQ extends ContinuationImpl {
    public TEyEX ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ TEyEX xqdx76rP;
    public long yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IvVqPzQ(TEyEX tEyEX, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = tEyEX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.eszJ2B0a(0, this);
    }
}
