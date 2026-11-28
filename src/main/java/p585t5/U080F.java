package p585t5;

import N5.SFMiYa;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.integrity.frida.FridaChecker;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p675w5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class U080F extends SuspendLambda implements Function2 {
    public final /* synthetic */ List zzzipaaa;
    public final /* synthetic */ AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(List list, AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = list;
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new U080F(this.zzzipaaa, this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new U080F(this.zzzipaaa, this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        FridaChecker fridaChecker = SFMiYa.eszJ2B0a;
        if (SFMiYa.eszJ2B0a(this.zzzipaaa)) {
            AAnYcst.nyeBEo(AAnYcst.eszJ2B0a, SMGb.LYgGSavS, SMGb.LYgGSavS, null, 4, null);
            this.zzzipaab.eszJ2B0a();
        } else {
            this.zzzipaab.aXYSYCVY();
        }
        return Unit.INSTANCE;
    }
}
