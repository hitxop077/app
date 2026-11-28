package M5;

import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ DeviceIntegrityObserver zzzipaab;
    public final /* synthetic */ HashMap zzzipaac;
    public final /* synthetic */ boolean zzzipaad;
    public final /* synthetic */ HashMap zzzipaae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(DeviceIntegrityObserver deviceIntegrityObserver, HashMap map, boolean z10, HashMap map2, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = deviceIntegrityObserver;
        this.zzzipaac = map;
        this.zzzipaad = z10;
        this.zzzipaae = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SFMiYa(this.zzzipaab, this.zzzipaac, this.zzzipaad, this.zzzipaae, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SFMiYa) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceIntegrityObserver deviceIntegrityObserver = this.zzzipaab;
            this.zzzipaaa = 1;
            obj = DeviceIntegrityObserver.zDWsfFRp(deviceIntegrityObserver, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        Boolean bool = (Boolean) pair.component1();
        String str = (String) pair.component2();
        HashMap map = this.zzzipaac;
        MY3jR mY3jR = MY3jR.ACCESSIBILITY_APP;
        map.put(mY3jR, bool);
        if (this.zzzipaad && str != null) {
            this.zzzipaae.put(mY3jR, str);
        }
        return Unit.INSTANCE;
    }
}
