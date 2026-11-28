package Z9;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Pjwub extends SuspendLambda implements Function2 {
    public HashMap ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Context xqdx76rP;
    public int yDLVZ;
    public List zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pjwub(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = rule;
        this.xqdx76rP = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Pjwub(this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Pjwub(this.jy5Wq, this.xqdx76rP, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        ?? r10;
        String installerPackageName;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r11 = this.yDLVZ;
        try {
            if (r11 == 0) {
                ResultKt.throwOnFailure(obj);
                HashMap map = new HashMap();
                List<Params> addparmsList = this.jy5Wq.getAddparmsList();
                if (addparmsList != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = addparmsList.iterator();
                    while (it2.hasNext()) {
                        String addpar1 = ((Params) it2.next()).getAddpar1();
                        if (addpar1 != null) {
                            arrayList.add(addpar1);
                        }
                    }
                    EmptyList = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        String str = (String) obj2;
                        if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                            EmptyList.add(obj2);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt.emptyList();
                }
                Context context = this.xqdx76rP;
                this.ihueSqAL = map;
                this.zhrt = EmptyList;
                this.yDLVZ = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new QYn9P(context, null), this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r10 = EmptyList;
                obj = objDUI84;
                r11 = map;
            } else {
                if (r11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = this.zhrt;
                HashMap map2 = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                r10 = list;
                r11 = map2;
            }
            List list2 = (List) obj;
            if (!list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    String str2 = ((AccessibilityServiceInfo) it3.next()).getResolveInfo().serviceInfo.packageName;
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Intrinsics.checkNotNull(str2);
                    String strAx4dV = Ncz6mJ.ax4dV(str2);
                    if (Build.VERSION.SDK_INT >= 30) {
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallSourceInfo(str2).getInstallingPackageName();
                    } else {
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        installerPackageName = NVYHbAY.yDLVZ().getPackageManager().getInstallerPackageName(str2);
                    }
                    if (installerPackageName == null) {
                        installerPackageName = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
                    }
                    if (!Intrinsics.areEqual(strAx4dV, "SAFE") && !r10.contains(installerPackageName)) {
                        LogUtil.INSTANCE.getClass();
                        r11.put(str2, strAx4dV);
                    }
                }
            }
            return r11;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            logUtil.error("ScanUtils", ">>>>>>>>>>>> getAppsWithAccessibilityPermission: Error: " + e10, e10);
            return r11;
        }
    }
}
