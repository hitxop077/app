package Z9;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco extends ContinuationImpl {
    public int g7XfShe;
    public String ihueSqAL;
    public int jEgI;
    public double jy5Wq;
    public int qrcgs;
    public final /* synthetic */ B7jyquGm tJtGp6b;
    public int xqdx76rP;
    public double yDLVZ;
    public /* synthetic */ Object yfQ3r;
    public ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(B7jyquGm b7jyquGm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.tJtGp6b = b7jyquGm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.yfQ3r = obj;
        this.jEgI |= Integer.MIN_VALUE;
        return this.tJtGp6b.eszJ2B0a(null, null, this);
    }
}
