package N5;

import com.paytm.integrity.frida.FridaChecker;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public /* synthetic */ Object zzzipaab;

    public U080F(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        U080F u080f = new U080F(continuation);
        u080f.zzzipaab = obj;
        return u080f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        U080F u080f = new U080F((Continuation) obj2);
        u080f.zzzipaab = (QLaNltKD) obj;
        return u080f.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QLaNltKD qLaNltKD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            qLaNltKD = (QLaNltKD) this.zzzipaab;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qLaNltKD = (QLaNltKD) this.zzzipaab;
            ResultKt.throwOnFailure(obj);
        }
        while (YcaGN.rjljd6i(qLaNltKD)) {
            FridaChecker fridaChecker = SFMiYa.eszJ2B0a;
            if (SFMiYa.eszJ2B0a(CollectionsKt.arrayListOf(A5.LNd998w.CHECK_FRIDA_PIPES, A5.LNd998w.CHECK_FRIDA_THREADS, A5.LNd998w.CHECK_FRIDA_WEBSOCKET))) {
                Iterator it2 = VI3TfJlk.eszJ2B0a.iterator();
                while (it2.hasNext()) {
                    ((O5.N1vNRFSd) it2.next()).eszJ2B0a();
                }
                if (!VI3TfJlk.aXYSYCVY) {
                    break;
                }
                IDClkQ0 iDClkQ0 = VI3TfJlk.eLbhX59K;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                VI3TfJlk.eLbhX59K = null;
                VI3TfJlk.aXYSYCVY = false;
                break;
            }
            this.zzzipaab = qLaNltKD;
            this.zzzipaaa = 1;
            if (VX4rr.aXYSYCVY(SprintConfig.DEFAULT_CACHE_TIMEOUT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
