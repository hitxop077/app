package p104db;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import vu.MY3jR;
import vu.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy extends SuspendLambda implements Function2 {
    public final /* synthetic */ PackageInfo ihueSqAL;
    public final /* synthetic */ String jy5Wq;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(PackageInfo packageInfo, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = packageInfo;
        this.zhrt = str;
        this.yDLVZ = str2;
        this.jy5Wq = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VVpVRy(this.ihueSqAL, this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VVpVRy) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BlackListAppInfo blackListAppInfo = new BlackListAppInfo(null, null, null, null, null, null, 63, null);
        ApplicationInfo applicationInfo = this.ihueSqAL.applicationInfo;
        Intrinsics.checkNotNull(applicationInfo);
        blackListAppInfo.setAppName(applicationInfo.packageName);
        ApplicationInfo applicationInfo2 = this.ihueSqAL.applicationInfo;
        Intrinsics.checkNotNull(applicationInfo2);
        blackListAppInfo.setAppPackage(applicationInfo2.packageName);
        blackListAppInfo.setAppVersion(this.ihueSqAL.versionName);
        blackListAppInfo.setAppHashOne(this.zhrt);
        blackListAppInfo.setAppHashTwo(this.yDLVZ);
        blackListAppInfo.setAppHashThree(this.jy5Wq);
        if (N5ObrQe.fih7CMk != null) {
            ApplicationInfo applicationInfo3 = this.ihueSqAL.applicationInfo;
            Intrinsics.checkNotNull(applicationInfo3);
            String key = applicationInfo3.packageName;
            Intrinsics.checkNotNullExpressionValue(key, "packageName");
            Intrinsics.checkNotNullParameter(key, "key");
            HashMap map = MY3jR.eszJ2B0a;
            Intrinsics.checkNotNullParameter(key, "key");
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(blackListAppInfo, key, null), 2, null);
        }
        return Unit.INSTANCE;
    }
}
