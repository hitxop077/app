package M5;

import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import java.util.HashMap;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk extends SuspendLambda implements Function2 {
    public final /* synthetic */ DeviceIntegrityObserver zzzipaaa;
    public final /* synthetic */ HashMap zzzipaab;
    public final /* synthetic */ HashMap zzzipaac;
    public final /* synthetic */ Function2 zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(DeviceIntegrityObserver deviceIntegrityObserver, HashMap map, HashMap map2, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = deviceIntegrityObserver;
        this.zzzipaab = map;
        this.zzzipaac = map2;
        this.zzzipaad = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VI3TfJlk(this.zzzipaaa, this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VI3TfJlk) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DeviceIntegrityObserver.eLbhX59K(this.zzzipaaa);
        HashMap map = this.zzzipaab;
        HashMap map2 = this.zzzipaac;
        Objects.toString(map);
        Objects.toString(map2);
        this.zzzipaad.invoke(this.zzzipaab, this.zzzipaac);
        return Unit.INSTANCE;
    }
}
