package U4;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context zzzipaaa;
    public final /* synthetic */ SFMiYa zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Context context, SFMiYa sFMiYa, Continuation continuation) {
        super(2, continuation);
        this.zzzipaaa = context;
        this.zzzipaab = sFMiYa;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HicDZW(this.zzzipaaa, this.zzzipaab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new HicDZW(this.zzzipaaa, this.zzzipaab, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            List<PackageInfo> installedPackages = this.zzzipaaa.getPackageManager().getInstalledPackages(4096);
            Intrinsics.checkNotNull(installedPackages);
            SFMiYa sFMiYa = this.zzzipaab;
            for (PackageInfo packageInfo : installedPackages) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr != null) {
                    String[] strArr2 = SFMiYa.eLbhX59K;
                    int length = strArr2.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            String packageName = packageInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                            SFMiYa.aXYSYCVY(sFMiYa, "MagiskDetected", "Magisk package detected", packageName);
                            return Boxing.boxBoolean(true);
                        }
                        if (!ArraysKt.contains(strArr, strArr2[i10])) {
                            break;
                        }
                        i10++;
                    }
                }
            }
            return Boxing.boxBoolean(false);
        } catch (Exception unused) {
            return Boxing.boxBoolean(false);
        }
    }
}
