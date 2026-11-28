package Bu;

import android.app.Activity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.main.N5ObrQe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ boolean jy5Wq;
    public final /* synthetic */ Activity xqdx76rP;
    public final /* synthetic */ N5ObrQe yDLVZ;
    public /* synthetic */ Object zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(N5ObrQe n5ObrQe, Activity activity, Continuation continuation, boolean z10) {
        super(2, continuation);
        this.yDLVZ = n5ObrQe;
        this.jy5Wq = z10;
        this.xqdx76rP = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LNd998w lNd998w = new LNd998w(this.yDLVZ, this.xqdx76rP, continuation, this.jy5Wq);
        lNd998w.zhrt = obj;
        return lNd998w;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LNd998w) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cb, code lost:
    
        if (kotlinx.coroutines.XbU7b.eszJ2B0a(r2, r11) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0100, code lost:
    
        if (kotlinx.coroutines.XbU7b.eszJ2B0a(r1, r11) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0102, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Bu.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
