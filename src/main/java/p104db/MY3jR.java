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
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;
import vu.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public final /* synthetic */ PackageInfo ihueSqAL;
    public final /* synthetic */ ItX6BnZf zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(PackageInfo packageInfo, ItX6BnZf itX6BnZf, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = packageInfo;
        this.zhrt = itX6BnZf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MY3jR(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            BlackListAppInfo blackListAppInfo = new BlackListAppInfo(null, null, null, null, null, null, 63, null);
            ApplicationInfo applicationInfo = this.ihueSqAL.applicationInfo;
            Intrinsics.checkNotNull(applicationInfo);
            blackListAppInfo.setAppName(applicationInfo.packageName);
            ApplicationInfo applicationInfo2 = this.ihueSqAL.applicationInfo;
            Intrinsics.checkNotNull(applicationInfo2);
            blackListAppInfo.setAppPackage(applicationInfo2.packageName);
            blackListAppInfo.setAppVersion(this.ihueSqAL.versionName);
            if (N5ObrQe.fih7CMk != null) {
                ApplicationInfo applicationInfo3 = this.ihueSqAL.applicationInfo;
                Intrinsics.checkNotNull(applicationInfo3);
                String key = applicationInfo3.packageName;
                Intrinsics.checkNotNullExpressionValue(key, "packageName");
                Intrinsics.checkNotNullParameter(key, "key");
                HashMap map = vu.MY3jR.eszJ2B0a;
                Intrinsics.checkNotNullParameter(key, "key");
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new RFQ3AA8(blackListAppInfo, key, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ItX6BnZf itX6BnZf = this.zhrt;
            ItX6BnZf itX6BnZf2 = ItX6BnZf.zDWsfFRp;
            itX6BnZf.getClass();
            LogUtil.error$default(logUtil, "AppBlockListing", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
