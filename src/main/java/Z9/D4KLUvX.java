package Z9;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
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
public final class D4KLUvX extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList g7XfShe;
    public int ihueSqAL;
    public final /* synthetic */ ArrayList jy5Wq;
    public final /* synthetic */ HashMap qrcgs;
    public final /* synthetic */ ArrayList xqdx76rP;
    public final /* synthetic */ Rule yDLVZ;
    public final /* synthetic */ Context zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4KLUvX(Context context, Rule rule, ArrayList arrayList, ArrayList arrayList2, HashMap map, ArrayList arrayList3, Continuation continuation) {
        super(2, continuation);
        this.zhrt = context;
        this.yDLVZ = rule;
        this.jy5Wq = arrayList;
        this.xqdx76rP = arrayList2;
        this.qrcgs = map;
        this.g7XfShe = arrayList3;
    }

    public static final boolean ihueSqAL(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final void zhrt(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new D4KLUvX(this.zhrt, this.yDLVZ, this.jy5Wq, this.xqdx76rP, this.qrcgs, this.g7XfShe, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((D4KLUvX) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAXYSYCVY;
        int i10;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.ihueSqAL;
        int i12 = 1;
        try {
            try {
                try {
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ANa7XE.e13FQ6().clear();
                        tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
                        Context context = this.zhrt;
                        this.ihueSqAL = 1;
                        objAXYSYCVY = o4Wup9pT.aXYSYCVY(context, this);
                        if (objAXYSYCVY == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objAXYSYCVY = obj;
                    }
                    List list2 = (List) objAXYSYCVY;
                    List<Params> addparmsList = this.yDLVZ.getAddparmsList();
                    if (addparmsList != null) {
                        ArrayList arrayList = this.jy5Wq;
                        ArrayList arrayList2 = this.g7XfShe;
                        ArrayList arrayList3 = this.xqdx76rP;
                        for (Params params : addparmsList) {
                            String addpar1 = params.getAddpar1();
                            if (addpar1 != null && !Intrinsics.areEqual(addpar1, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                                arrayList.add(addpar1);
                            }
                            String addpar2 = params.getAddpar2();
                            if (addpar2 != null && !Intrinsics.areEqual(addpar2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                                arrayList2.add(addpar2);
                            }
                            String addpar3 = params.getAddpar3();
                            if (addpar3 != null && !Intrinsics.areEqual(addpar3, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                                arrayList3.add(addpar3);
                            }
                        }
                    }
                    int size = list2.size();
                    int i13 = 0;
                    while (i13 < size) {
                        PackageInfo packageInfo = (PackageInfo) list2.get(i13);
                        if (Ncz6mJ.ceTXybVl(packageInfo) || Intrinsics.areEqual(this.zhrt.getPackageName(), packageInfo.packageName)) {
                            i10 = size;
                            list = list2;
                        } else {
                            PackageInfo packageInfo2 = this.zhrt.getPackageManager().getPackageInfo(packageInfo.packageName, 4096);
                            String packageName = packageInfo2.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                            String strAXYSYCVY = Ncz6mJ.aXYSYCVY(packageName);
                            if (Intrinsics.areEqual(strAXYSYCVY, "SAFE")) {
                                i10 = size;
                                list = list2;
                            } else {
                                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                                String packagename = packageInfo2.packageName;
                                Intrinsics.checkNotNullExpressionValue(packagename, "packageName");
                                Intrinsics.checkNotNullParameter(packagename, "packagename");
                                tf9n8a5.O4Wup9pT o4Wup9pT2 = tf9n8a5.O4Wup9pT.eszJ2B0a;
                                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                                String strZDWsfFRp = tf9n8a5.O4Wup9pT.zDWsfFRp(NVYHbAY.yDLVZ(), packagename, null, null);
                                if (strZDWsfFRp == null || ANa7XE.e13FQ6().contains(packageInfo2.packageName)) {
                                    i10 = size;
                                    list = list2;
                                } else {
                                    ArrayList arrayList4 = this.jy5Wq;
                                    ArrayList arrayList5 = new ArrayList();
                                    int size2 = arrayList4.size();
                                    int i14 = 0;
                                    while (i14 < size2) {
                                        Object obj2 = arrayList4.get(i14);
                                        i14 += i12;
                                        String packageName2 = packageInfo2.packageName;
                                        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                                        int i15 = size;
                                        if (StringsKt.contains((CharSequence) packageName2, (CharSequence) obj2, true)) {
                                            arrayList5.add(obj2);
                                        }
                                        size = i15;
                                        i12 = 1;
                                    }
                                    i10 = size;
                                    HashMap map = this.qrcgs;
                                    int size3 = arrayList5.size();
                                    int i16 = 0;
                                    while (i16 < size3) {
                                        Object obj3 = arrayList5.get(i16);
                                        i16++;
                                        String packageName3 = packageInfo2.packageName;
                                        Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                                        map.put(packageName3, strZDWsfFRp + "#" + packageInfo2.packageName + "|" + ((String) obj3) + "#" + strAXYSYCVY);
                                        list2 = list2;
                                    }
                                    list = list2;
                                    ArrayList arrayList6 = this.xqdx76rP;
                                    ArrayList arrayList7 = new ArrayList();
                                    int size4 = arrayList6.size();
                                    int i17 = 0;
                                    while (i17 < size4) {
                                        Object obj4 = arrayList6.get(i17);
                                        i17++;
                                        if (StringsKt.contains((CharSequence) strZDWsfFRp, (CharSequence) obj4, true)) {
                                            arrayList7.add(obj4);
                                        }
                                    }
                                    HashMap map2 = this.qrcgs;
                                    int size5 = arrayList7.size();
                                    int i18 = 0;
                                    while (i18 < size5) {
                                        Object obj5 = arrayList7.get(i18);
                                        i18++;
                                        String packageName4 = packageInfo2.packageName;
                                        Intrinsics.checkNotNullExpressionValue(packageName4, "packageName");
                                        map2.put(packageName4, strZDWsfFRp + "#" + packageInfo2.packageName + "|" + ((String) obj5) + "#" + strAXYSYCVY);
                                        arrayList7 = arrayList7;
                                    }
                                    ArrayList arrayList8 = arrayList7;
                                    if (!arrayList5.isEmpty() || !arrayList8.isEmpty()) {
                                        LogUtil logUtil = LogUtil.INSTANCE;
                                        ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                                        logUtil.getClass();
                                        ArrayList arrayListE13FQ6 = ANa7XE.e13FQ6();
                                        String packageName5 = packageInfo2.packageName;
                                        Intrinsics.checkNotNullExpressionValue(packageName5, "packageName");
                                        arrayListE13FQ6.add(packageName5);
                                    }
                                }
                            }
                        }
                        i13++;
                        size = i10;
                        list2 = list;
                        i12 = 1;
                    }
                    if (Ncz6mJ.oG3PNj()) {
                        NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                        LinkedHashMap linkedHashMapMTWLV = Ncz6mJ.mTWLV(NVYHbAY.yDLVZ(), ANa7XE.e13FQ6());
                        CollectionsKt.removeAll((List) ANa7XE.e13FQ6(), (Function1) new SQB1Upd(linkedHashMapMTWLV, this.g7XfShe));
                        Set setEntrySet = this.qrcgs.entrySet();
                        final HTDmd hTDmd = new HTDmd(linkedHashMapMTWLV, this.g7XfShe);
                        setEntrySet.removeIf(new Predicate() { // from class: Z9.TPlO3
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj6) {
                                return D4KLUvX.ihueSqAL(hTDmd, obj6);
                            }
                        });
                        ArrayList arrayListE13FQ7 = ANa7XE.e13FQ6();
                        HashMap map3 = this.qrcgs;
                        int size6 = arrayListE13FQ7.size();
                        int i19 = 0;
                        while (i19 < size6) {
                            Object obj6 = arrayListE13FQ7.get(i19);
                            i19++;
                            String str = (String) obj6;
                            map3.put(str, map3.get(str) + "#" + linkedHashMapMTWLV.get(str));
                        }
                    }
                    if (ANa7XE.e13FQ6().isEmpty()) {
                        if (ANa7XE.pGHyP()) {
                            ArrayList arrayList9 = V9.CuakH3s9.eLbhX59K;
                            xu.N1vNRFSd n1vNRFSdIvfTYNl = V9.D4KLUvX.ivfTYNl();
                            if (n1vNRFSdIvfTYNl != null && n1vNRFSdIvfTYNl.rjljd6i().size() != 0) {
                                n1vNRFSdIvfTYNl.rjljd6i().clear();
                                Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity);
                                final Rule rule = this.yDLVZ;
                                currentActivity.runOnUiThread(new Runnable() { // from class: Z9.IJQvNt
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        D4KLUvX.ihueSqAL(rule);
                                    }
                                });
                            }
                        }
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
                    } else {
                        if (ANa7XE.pGHyP()) {
                            ArrayList arrayList10 = V9.CuakH3s9.eLbhX59K;
                            final xu.N1vNRFSd n1vNRFSdIvfTYNl2 = V9.D4KLUvX.ivfTYNl();
                            if (n1vNRFSdIvfTYNl2 != null && !ANa7XE.e13FQ6().isEmpty()) {
                                n1vNRFSdIvfTYNl2.rjljd6i().clear();
                                ArrayList arrayListE13FQ8 = ANa7XE.e13FQ6();
                                int size7 = arrayListE13FQ8.size();
                                int i20 = 0;
                                while (i20 < size7) {
                                    Object obj7 = arrayListE13FQ8.get(i20);
                                    i20++;
                                    String str2 = (String) obj7;
                                    if (!n1vNRFSdIvfTYNl2.rjljd6i().contains(str2)) {
                                        n1vNRFSdIvfTYNl2.rjljd6i().add(str2);
                                    }
                                }
                                Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                Intrinsics.checkNotNull(currentActivity2);
                                currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.Q5YIo
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        D4KLUvX.ihueSqAL(n1vNRFSdIvfTYNl2);
                                    }
                                });
                            }
                        } else {
                            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                            Ic4QO ic4QOJy5Wq = NVYHbAY.jy5Wq();
                            Intrinsics.checkNotNull(ic4QOJy5Wq);
                            final xu.N1vNRFSd n1vNRFSd = ic4QOJy5Wq.rtsRj;
                            if (n1vNRFSd != null) {
                                n1vNRFSd.rjljd6i().clear();
                                ArrayList arrayListE13FQ9 = ANa7XE.e13FQ6();
                                int size8 = arrayListE13FQ9.size();
                                int i21 = 0;
                                while (i21 < size8) {
                                    Object obj8 = arrayListE13FQ9.get(i21);
                                    i21++;
                                    String str3 = (String) obj8;
                                    if (!n1vNRFSd.rjljd6i().contains(str3)) {
                                        n1vNRFSd.rjljd6i().add(str3);
                                    }
                                }
                                Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                                if (currentActivity3 != null) {
                                    currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.CuakH3s9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            D4KLUvX.zhrt(n1vNRFSd);
                                        }
                                    });
                                }
                            }
                        }
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        ANa7XE.e13FQ6().size();
                        logUtil2.getClass();
                        if (ANa7XE.e13FQ6().size() != 0) {
                            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.xAepMXB(this.yDLVZ, this.qrcgs.values().toString());
                        }
                    }
                } catch (Exception e10) {
                    LogUtil logUtil3 = LogUtil.INSTANCE;
                    ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                    LogUtil.error$default(logUtil3, "ScanCore", e10.toString(), null, 4, null);
                }
            } catch (Exception e11) {
                LogUtil logUtil4 = LogUtil.INSTANCE;
                ANa7XE aNa7XE4 = ANa7XE.eszJ2B0a;
                LogUtil.error$default(logUtil4, "ScanCore", String.valueOf(e11.getMessage()), null, 4, null);
                if (ANa7XE.e13FQ6().isEmpty()) {
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList11 = V9.CuakH3s9.eLbhX59K;
                        xu.N1vNRFSd n1vNRFSdIvfTYNl3 = V9.D4KLUvX.ivfTYNl();
                        if (n1vNRFSdIvfTYNl3 != null && n1vNRFSdIvfTYNl3.rjljd6i().size() != 0) {
                            n1vNRFSdIvfTYNl3.rjljd6i().clear();
                            Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity4);
                            final Rule rule2 = this.yDLVZ;
                            currentActivity4.runOnUiThread(new Runnable() { // from class: Z9.IJQvNt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    D4KLUvX.ihueSqAL(rule2);
                                }
                            });
                        }
                    }
                    logUtil4.getClass();
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
                } else {
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList12 = V9.CuakH3s9.eLbhX59K;
                        final xu.N1vNRFSd n1vNRFSdIvfTYNl4 = V9.D4KLUvX.ivfTYNl();
                        if (n1vNRFSdIvfTYNl4 != null && !ANa7XE.e13FQ6().isEmpty()) {
                            n1vNRFSdIvfTYNl4.rjljd6i().clear();
                            ArrayList arrayListE13FQ10 = ANa7XE.e13FQ6();
                            int size9 = arrayListE13FQ10.size();
                            int i22 = 0;
                            while (i22 < size9) {
                                Object obj9 = arrayListE13FQ10.get(i22);
                                i22++;
                                String str4 = (String) obj9;
                                if (!n1vNRFSdIvfTYNl4.rjljd6i().contains(str4)) {
                                    n1vNRFSdIvfTYNl4.rjljd6i().add(str4);
                                }
                            }
                            Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity5);
                            currentActivity5.runOnUiThread(new Runnable() { // from class: Z9.Q5YIo
                                @Override // java.lang.Runnable
                                public final void run() {
                                    D4KLUvX.ihueSqAL(n1vNRFSdIvfTYNl4);
                                }
                            });
                        }
                    } else {
                        NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
                        Ic4QO ic4QOJy5Wq2 = NVYHbAY.jy5Wq();
                        Intrinsics.checkNotNull(ic4QOJy5Wq2);
                        final xu.N1vNRFSd n1vNRFSd2 = ic4QOJy5Wq2.rtsRj;
                        if (n1vNRFSd2 != null) {
                            n1vNRFSd2.rjljd6i().clear();
                            ArrayList arrayListE13FQ11 = ANa7XE.e13FQ6();
                            int size10 = arrayListE13FQ11.size();
                            int i23 = 0;
                            while (i23 < size10) {
                                Object obj10 = arrayListE13FQ11.get(i23);
                                i23++;
                                String str5 = (String) obj10;
                                if (!n1vNRFSd2.rjljd6i().contains(str5)) {
                                    n1vNRFSd2.rjljd6i().add(str5);
                                }
                            }
                            Activity currentActivity6 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            if (currentActivity6 != null) {
                                currentActivity6.runOnUiThread(new Runnable() { // from class: Z9.CuakH3s9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        D4KLUvX.zhrt(n1vNRFSd2);
                                    }
                                });
                            }
                        }
                    }
                    LogUtil logUtil5 = LogUtil.INSTANCE;
                    ANa7XE.e13FQ6().size();
                    logUtil5.getClass();
                    if (ANa7XE.e13FQ6().size() != 0) {
                        Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.yDLVZ, this.qrcgs.values().toString());
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            try {
                if (ANa7XE.e13FQ6().isEmpty()) {
                    if (ANa7XE.pGHyP()) {
                        ArrayList arrayList13 = V9.CuakH3s9.eLbhX59K;
                        xu.N1vNRFSd n1vNRFSdIvfTYNl5 = V9.D4KLUvX.ivfTYNl();
                        if (n1vNRFSdIvfTYNl5 != null && n1vNRFSdIvfTYNl5.rjljd6i().size() != 0) {
                            n1vNRFSdIvfTYNl5.rjljd6i().clear();
                            Activity currentActivity7 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity7);
                            final Rule rule3 = this.yDLVZ;
                            currentActivity7.runOnUiThread(new Runnable() { // from class: Z9.IJQvNt
                                @Override // java.lang.Runnable
                                public final void run() {
                                    D4KLUvX.ihueSqAL(rule3);
                                }
                            });
                        }
                    }
                    LogUtil.INSTANCE.getClass();
                    Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
                    throw th2;
                }
                if (ANa7XE.pGHyP()) {
                    ArrayList arrayList14 = V9.CuakH3s9.eLbhX59K;
                    final xu.N1vNRFSd n1vNRFSdIvfTYNl6 = V9.D4KLUvX.ivfTYNl();
                    if (n1vNRFSdIvfTYNl6 != null && !ANa7XE.e13FQ6().isEmpty()) {
                        n1vNRFSdIvfTYNl6.rjljd6i().clear();
                        ArrayList arrayListE13FQ12 = ANa7XE.e13FQ6();
                        int size11 = arrayListE13FQ12.size();
                        int i24 = 0;
                        while (i24 < size11) {
                            Object obj11 = arrayListE13FQ12.get(i24);
                            i24++;
                            String str6 = (String) obj11;
                            if (!n1vNRFSdIvfTYNl6.rjljd6i().contains(str6)) {
                                n1vNRFSdIvfTYNl6.rjljd6i().add(str6);
                            }
                        }
                        Activity currentActivity8 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity8);
                        currentActivity8.runOnUiThread(new Runnable() { // from class: Z9.Q5YIo
                            @Override // java.lang.Runnable
                            public final void run() {
                                D4KLUvX.ihueSqAL(n1vNRFSdIvfTYNl6);
                            }
                        });
                    }
                } else {
                    NVYHbAY nVYHbAY5 = N5ObrQe.zhrt;
                    Ic4QO ic4QOJy5Wq3 = NVYHbAY.jy5Wq();
                    Intrinsics.checkNotNull(ic4QOJy5Wq3);
                    final xu.N1vNRFSd n1vNRFSd3 = ic4QOJy5Wq3.rtsRj;
                    if (n1vNRFSd3 != null) {
                        n1vNRFSd3.rjljd6i().clear();
                        ArrayList arrayListE13FQ13 = ANa7XE.e13FQ6();
                        int size12 = arrayListE13FQ13.size();
                        int i25 = 0;
                        while (i25 < size12) {
                            Object obj12 = arrayListE13FQ13.get(i25);
                            i25++;
                            String str7 = (String) obj12;
                            if (!n1vNRFSd3.rjljd6i().contains(str7)) {
                                n1vNRFSd3.rjljd6i().add(str7);
                            }
                        }
                        Activity currentActivity9 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity9 != null) {
                            currentActivity9.runOnUiThread(new Runnable() { // from class: Z9.CuakH3s9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    D4KLUvX.zhrt(n1vNRFSd3);
                                }
                            });
                        }
                    }
                }
                LogUtil logUtil6 = LogUtil.INSTANCE;
                ANa7XE.e13FQ6().size();
                logUtil6.getClass();
                if (ANa7XE.e13FQ6().size() == 0) {
                    throw th2;
                }
                Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.yDLVZ, this.qrcgs.values().toString());
                throw th2;
            } catch (Exception e12) {
                LogUtil logUtil7 = LogUtil.INSTANCE;
                ANa7XE aNa7XE5 = ANa7XE.eszJ2B0a;
                LogUtil.error$default(logUtil7, "ScanCore", e12.toString(), null, 4, null);
                throw th2;
            }
        }
    }

    public static final void ihueSqAL(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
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
}
