package vu;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Gyx10a extends ContinuationImpl {
    public XbU7b ihueSqAL;
    public /* synthetic */ Object jy5Wq;
    public int qrcgs;
    public final /* synthetic */ XbU7b xqdx76rP;
    public ArrayList yDLVZ;
    public Ref.IntRef zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(XbU7b xbU7b, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.xqdx76rP = xbU7b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.jy5Wq = obj;
        this.qrcgs |= Integer.MIN_VALUE;
        return this.xqdx76rP.aXYSYCVY(this);
    }
}
