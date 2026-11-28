package Z9;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EmRtIy extends SuspendLambda implements Function2 {
    public HashMap ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmRtIy(Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EmRtIy(this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new EmRtIy(this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        Exception e10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HashMap map2 = new HashMap();
            try {
                Context context = this.yDLVZ;
                this.ihueSqAL = map2;
                this.zhrt = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new QYn9P(context, null), this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = map2;
                obj = objDUI84;
            } catch (Exception e11) {
                map = map2;
                e10 = e11;
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.error("ScanCore", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e10, e10);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = this.ihueSqAL;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e12) {
                e10 = e12;
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                logUtil2.error("ScanCore", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e10, e10);
                return map;
            }
        }
        List list = (List) obj;
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = ((AccessibilityServiceInfo) it2.next()).getResolveInfo().serviceInfo.packageName;
                try {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
                    Intrinsics.checkNotNull(str);
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Intrinsics.checkNotNull(packageInfo);
                    boolean zCeTXybVl = Ncz6mJ.ceTXybVl(packageInfo);
                    if (!zCeTXybVl) {
                        map.put(str, String.valueOf(zCeTXybVl));
                    }
                } catch (Exception e13) {
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                    logUtil3.error("ScanCore", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e13, e13);
                }
            }
        } else if (!map.isEmpty()) {
            map.clear();
        }
        return map;
    }
}
