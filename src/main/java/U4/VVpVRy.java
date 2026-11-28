package U4;

import android.content.Context;
import java.util.Objects;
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
public final class VVpVRy extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ String zzzipaab;
    public final /* synthetic */ SFMiYa zzzipaac;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(Context context, String str, SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = str;
        this.zzzipaac = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VVpVRy(this.zzzipaaa, this.zzzipaab, this.zzzipaac, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VVpVRy) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        System.currentTimeMillis();
        Pair pairEszJ2B0a = C5.MY3jR.eszJ2B0a.eszJ2B0a(this.zzzipaaa, this.zzzipaab);
        Object first = pairEszJ2B0a.getFirst();
        System.currentTimeMillis();
        Objects.toString(first);
        SFMiYa.aXYSYCVY(this.zzzipaac, "DeviceFingerPrint", (String) pairEszJ2B0a.getFirst(), (String) pairEszJ2B0a.getSecond());
        try {
            SFMiYa.aXYSYCVY(this.zzzipaac, "DeviceFingerPrintEnc", String.valueOf(D5.MY3jR.aXYSYCVY(this.zzzipaaa, this.zzzipaab, null, 4, null)), D5.MY3jR.eLbhX59K());
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
