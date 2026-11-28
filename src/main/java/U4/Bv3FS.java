package U4;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ SFMiYa zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(Context context, SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bv3FS(this.zzzipaaa, this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Bv3FS(this.zzzipaaa, this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        PackageManager packageManager = this.zzzipaaa.getPackageManager();
        String[] strArr = SFMiYa.zDWsfFRp;
        SFMiYa sFMiYa = this.zzzipaab;
        for (String str : strArr) {
            try {
                packageManager.getPackageInfo(str, 0);
                SFMiYa.aXYSYCVY(sFMiYa, "ExposedPackage", "Exposed package detected", str);
                return Boxing.boxBoolean(true);
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception unused2) {
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(false);
    }
}
