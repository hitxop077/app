package Z9;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XHtY1tQ extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XHtY1tQ(Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XHtY1tQ(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XHtY1tQ(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HashMap map = new HashMap();
        Object systemService = this.ihueSqAL.getSystemService("device_policy");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        List<ComponentName> activeAdmins = ((DevicePolicyManager) systemService).getActiveAdmins();
        if (activeAdmins != null && !activeAdmins.isEmpty()) {
            for (ComponentName componentName : activeAdmins) {
                if (!Intrinsics.areEqual(this.ihueSqAL.getPackageName(), componentName.getPackageName())) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    String packageName = componentName.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    String strAx4dV = Ncz6mJ.ax4dV(packageName);
                    if (!Intrinsics.areEqual(strAx4dV, "SAFE")) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                        componentName.getPackageName();
                        logUtil.getClass();
                        String packageName2 = componentName.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                        map.put(packageName2, strAx4dV);
                    }
                }
            }
        }
        return map;
    }
}
