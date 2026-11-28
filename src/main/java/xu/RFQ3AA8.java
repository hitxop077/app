package xu;

import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ListOfUnsecuredApps;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ XbU7b jy5Wq;
    public final /* synthetic */ Response xqdx76rP;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(MY3jR mY3jR, String str, XbU7b xbU7b, Response response, Continuation continuation) {
        super(2, continuation);
        this.zhrt = mY3jR;
        this.yDLVZ = str;
        this.jy5Wq = xbU7b;
        this.xqdx76rP = response;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RFQ3AA8(this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RFQ3AA8) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = this.zhrt;
                PackageInfo packageInfo = mY3jR.eszJ2B0a.getPackageManager().getPackageInfo(this.yDLVZ, 128);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                String strEszJ2B0a = MY3jR.eszJ2B0a(this.zhrt, packageInfo);
                if (strEszJ2B0a.length() != 0) {
                    MY3jR mY3jR2 = this.zhrt;
                    String packageName = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    Drawable applicationIcon = mY3jR2.eszJ2B0a.getPackageManager().getApplicationIcon(packageName);
                    Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                    ListOfUnsecuredApps listOfUnsecuredApps = new ListOfUnsecuredApps();
                    MY3jR mY3jR3 = this.zhrt;
                    Response response = this.xqdx76rP;
                    listOfUnsecuredApps.setAppIName(strEszJ2B0a);
                    listOfUnsecuredApps.setAppIcon(applicationIcon);
                    listOfUnsecuredApps.setAppPackageName(packageInfo.packageName);
                    LNd998w lNd998w = mY3jR3.aXYSYCVY;
                    listOfUnsecuredApps.setTypeOfPermission(LNd998w.eszJ2B0a(response.getVulnerabilityCode()));
                    return listOfUnsecuredApps;
                }
                XbU7b xbU7b = this.jy5Wq;
                String str = this.yDLVZ;
                this.ihueSqAL = 1;
                if (xbU7b.invoke(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return null;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("AppInfoResolver", "error:", e10);
            return null;
        }
    }
}
