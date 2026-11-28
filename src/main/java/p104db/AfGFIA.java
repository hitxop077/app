package p104db;

import android.content.pm.PackageManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AfGFIA extends ContinuationImpl {
    public JmXmcSi ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ JmXmcSi xqdx76rP;
    public PackageManager yDLVZ;
    public String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfGFIA(JmXmcSi jmXmcSi, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = jmXmcSi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.eLbhX59K(null, this);
    }
}
