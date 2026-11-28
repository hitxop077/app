package Z9;

import android.os.HandlerThread;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EfnyevO extends ContinuationImpl {
    public Object ihueSqAL;
    public int jy5Wq;
    public /* synthetic */ Object yDLVZ;
    public HandlerThread zhrt;

    public EfnyevO(ContinuationImpl continuationImpl) {
        super(continuationImpl);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yDLVZ = obj;
        this.jy5Wq |= Integer.MIN_VALUE;
        return RImouE.eszJ2B0a(null, this);
    }
}
