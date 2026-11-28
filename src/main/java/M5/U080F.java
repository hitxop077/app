package M5;

import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ DeviceIntegrityObserver zzzipaab;
    public final /* synthetic */ HashMap zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(DeviceIntegrityObserver deviceIntegrityObserver, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = deviceIntegrityObserver;
        this.zzzipaac = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new U080F(this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new U080F(this.zzzipaab, this.zzzipaac, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceIntegrityObserver deviceIntegrityObserver = this.zzzipaab;
            this.zzzipaaa = 1;
            obj = DeviceIntegrityObserver.rjljd6i(deviceIntegrityObserver, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.zzzipaac.put(MY3jR.ACTIVE_SCREEN_RECORDING, (Boolean) obj);
        return Unit.INSTANCE;
    }
}
