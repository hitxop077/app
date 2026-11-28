package Z9;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import klo.yui.bnm.NativeInteractor;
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
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmDWKvbs extends SuspendLambda implements Function2 {
    public List ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Context xqdx76rP;
    public int yDLVZ;
    public HashMap zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmDWKvbs(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = rule;
        this.xqdx76rP = context;
    }

    public static final void ihueSqAL(Rule rule) {
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
            V9.D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = V9.CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JmDWKvbs(this.jy5Wq, this.xqdx76rP, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JmDWKvbs(this.jy5Wq, this.xqdx76rP, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        HashMap map;
        ?? r10;
        xu.N1vNRFSd n1vNRFSd;
        String installerPackageName;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.yDLVZ;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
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
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        String str = (String) obj2;
                        if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                            EmptyList.add(obj2);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt.emptyList();
                }
                ?? r11 = EmptyList;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                vu.U080F.oZ7qYn(ANa7XE.owktvLvb(this.jy5Wq));
                HashMap map2 = new HashMap();
                Context context = this.xqdx76rP;
                this.ihueSqAL = r11;
                this.zhrt = map2;
                this.yDLVZ = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new QYn9P(context, null), this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = map2;
                obj = objDUI84;
                r10 = r11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = this.zhrt;
                List list = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                r10 = list;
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
                        LogUtil logUtil = LogUtil.INSTANCE;
                        ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                        logUtil.getClass();
                        map.put(str2, strAx4dV);
                    }
                }
            }
            if (map.isEmpty()) {
                if (ANa7XE.pGHyP() && (n1vNRFSd = V9.CuakH3s9.htsFy) != null && n1vNRFSd.fdmP9GD.size() != 0) {
                    n1vNRFSd.fdmP9GD.clear();
                    Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    final Rule rule = this.jy5Wq;
                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.WEiZIW
                        @Override // java.lang.Runnable
                        public final void run() {
                            JmDWKvbs.ihueSqAL(rule);
                        }
                    });
                }
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
            } else {
                String json = new Gson().toJson(map);
                ArrayList arrayList2 = ANa7XE.osx7Pl0E;
                Intrinsics.checkNotNull(json);
                arrayList2.add(json);
                LogUtil logUtil2 = LogUtil.INSTANCE;
                Objects.toString(ANa7XE.ivfTYNl);
                arrayList2.toString();
                logUtil2.getClass();
                if (ANa7XE.hOK23P5() && !arrayList2.isEmpty()) {
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.aB0u11(this.jy5Wq.getRuleid(), new ArrayList(map.keySet()));
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new QwG7ExJ(this.jy5Wq, json, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            logUtil3.error("ScanCore", ">>>>>>>>>>>>isAnyAppHaveAccessibilityPermission: Error: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
