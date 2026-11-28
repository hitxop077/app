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
public final class T7aDR extends SuspendLambda implements Function2 {
    public HashMap ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T7aDR(Context context, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new T7aDR(this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new T7aDR(this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045 A[Catch: Exception -> 0x0011, TryCatch #1 {Exception -> 0x0011, blocks: (B:6:0x000d, B:17:0x003d, B:19:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x007a, B:25:0x0082, B:27:0x0088), top: B:35:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[Catch: Exception -> 0x0011, TryCatch #1 {Exception -> 0x0011, blocks: (B:6:0x000d, B:17:0x003d, B:19:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x007a, B:25:0x0082, B:27:0x0088), top: B:35:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0082 A[Catch: Exception -> 0x0011, TryCatch #1 {Exception -> 0x0011, blocks: (B:6:0x000d, B:17:0x003d, B:19:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x007a, B:25:0x0082, B:27:0x0088), top: B:35:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0088 A[Catch: Exception -> 0x0011, TRY_LEAVE, TryCatch #1 {Exception -> 0x0011, blocks: (B:6:0x000d, B:17:0x003d, B:19:0x0045, B:20:0x0049, B:22:0x004f, B:24:0x007a, B:25:0x0082, B:27:0x0088), top: B:35:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0049 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        HashMap map2;
        List list;
        Iterator it2;
        String str;
        boolean zCeTXybVl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map2 = this.ihueSqAL;
            try {
                ResultKt.throwOnFailure(obj);
                list = (List) obj;
                if (!list.isEmpty()) {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        str = ((AccessibilityServiceInfo) it2.next()).getResolveInfo().serviceInfo.packageName;
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
                        Intrinsics.checkNotNull(str);
                        PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Intrinsics.checkNotNull(packageInfo);
                        zCeTXybVl = Ncz6mJ.ceTXybVl(packageInfo);
                        if (!zCeTXybVl) {
                            map2.put(str, String.valueOf(zCeTXybVl));
                        }
                    }
                } else if (!map2.isEmpty()) {
                    map2.clear();
                }
                return map2;
            } catch (Exception e10) {
                e = e10;
                map = map2;
                LogUtil logUtil = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                logUtil.error("ScanUtils", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e, e);
                return map;
            }
        }
        ResultKt.throwOnFailure(obj);
        map = new HashMap();
        try {
            Context context = this.yDLVZ;
            this.ihueSqAL = map;
            this.zhrt = 1;
            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new QYn9P(context, null), this);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            map2 = map;
            obj = objDUI84;
            list = (List) obj;
            if (!list.isEmpty()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    str = ((AccessibilityServiceInfo) it2.next()).getResolveInfo().serviceInfo.packageName;
                    NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                    PackageManager packageManager2 = NVYHbAY.yDLVZ().getPackageManager();
                    Intrinsics.checkNotNull(str);
                    PackageInfo packageInfo2 = packageManager2.getPackageInfo(str, 0);
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Intrinsics.checkNotNull(packageInfo2);
                    zCeTXybVl = Ncz6mJ.ceTXybVl(packageInfo2);
                    if (!zCeTXybVl) {
                        map2.put(str, String.valueOf(zCeTXybVl));
                    }
                }
            } else if (!map2.isEmpty()) {
                map2.clear();
            }
            return map2;
        } catch (Exception e11) {
            e = e11;
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
            logUtil2.error("ScanUtils", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e, e);
            return map;
        }
    }
}
