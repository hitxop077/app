package M5;

import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc extends SuspendLambda implements Function2 {
    public HashMap zzzipaaa;
    public int zzzipaab;
    public /* synthetic */ Object zzzipaac;
    public final /* synthetic */ DeviceIntegrityObserver zzzipaad;
    public final /* synthetic */ List zzzipaae;
    public final /* synthetic */ boolean zzzipaaf;
    public final /* synthetic */ Function2 zzzipaag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(DeviceIntegrityObserver deviceIntegrityObserver, List list, boolean z10, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzzipaad = deviceIntegrityObserver;
        this.zzzipaae = list;
        this.zzzipaaf = z10;
        this.zzzipaag = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NUIvmoc nUIvmoc = new NUIvmoc(this.zzzipaad, this.zzzipaae, this.zzzipaaf, this.zzzipaag, continuation);
        nUIvmoc.zzzipaac = obj;
        return nUIvmoc;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NUIvmoc) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0151, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r14, r6, r13) == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0171, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r14, r0, r13) == r1) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: M5.NUIvmoc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
