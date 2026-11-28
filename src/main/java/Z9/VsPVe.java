package Z9;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VsPVe extends SuspendLambda implements Function2 {
    public ArrayList ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public int yDLVZ;
    public ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VsPVe(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = rule;
    }

    public static final void ihueSqAL(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
    }

    public static final void jy5Wq(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
    }

    public static final void yDLVZ(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
    }

    public static final void zhrt(xu.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.notifyDataSetChanged();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VsPVe(this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VsPVe(this.jy5Wq, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ArrayList arrayList;
        List<Params> listEmptyList;
        ArrayList arrayList2;
        Activity currentActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.yDLVZ;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                new ArrayList();
                List<Params> addparmsList = this.jy5Wq.getAddparmsList();
                if (addparmsList == null || addparmsList.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = this.jy5Wq.getAddparmsList();
                    Intrinsics.checkNotNull(listEmptyList);
                }
                Iterator<Params> it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    String addpar1 = it2.next().getAddpar1();
                    Intrinsics.checkNotNull(addpar1);
                    arrayList.add(addpar1);
                }
                ArrayList arrayList3 = new ArrayList();
                tf9n8a5.O4Wup9pT o4Wup9pT = tf9n8a5.O4Wup9pT.eszJ2B0a;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                Context contextYDLVZ = NVYHbAY.yDLVZ();
                this.ihueSqAL = arrayList;
                this.zhrt = arrayList3;
                this.yDLVZ = 1;
                Object objAXYSYCVY = o4Wup9pT.aXYSYCVY(contextYDLVZ, this);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                arrayList2 = arrayList3;
                obj = objAXYSYCVY;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList2 = this.zhrt;
                arrayList = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            List<PackageInfo> list = (List) obj;
            if (arrayList.isEmpty()) {
                LogUtil logUtil = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                logUtil.getClass();
            } else {
                for (PackageInfo packageInfo : list) {
                    if (!Ncz6mJ.ceTXybVl(packageInfo) && arrayList.contains(packageInfo.packageName) && !arrayList2.contains(packageInfo.packageName)) {
                        arrayList2.add(packageInfo.packageName);
                    }
                }
                ArrayList arrayList4 = ANa7XE.oyaOvpOs;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
            }
            ArrayList arrayList5 = ANa7XE.oyaOvpOs;
            if (arrayList5.isEmpty()) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                logUtil2.getClass();
                Ncz6mJ.rtsRj(this.jy5Wq.getRuleid());
                Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
            } else {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Rule rule = this.jy5Wq;
                String json = new Gson().toJson(arrayList2);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                Ncz6mJ.xAepMXB(rule, json);
                if (ANa7XE.hOK23P5()) {
                    Ncz6mJ.aB0u11(this.jy5Wq.getRuleid(), new ArrayList(arrayList5));
                }
            }
            if (arrayList5.isEmpty()) {
                arrayList5.clear();
                if (ANa7XE.pGHyP()) {
                    xu.N1vNRFSd n1vNRFSd = V9.CuakH3s9.gbFHS2;
                    if (n1vNRFSd != null && n1vNRFSd.fdmP9GD.size() != 0) {
                        n1vNRFSd.fdmP9GD.clear();
                        Activity currentActivity2 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity2);
                        final Rule rule2 = this.jy5Wq;
                        currentActivity2.runOnUiThread(new Runnable() { // from class: Z9.SbVH8J
                            @Override // java.lang.Runnable
                            public final void run() {
                                VsPVe.ihueSqAL(rule2);
                            }
                        });
                    }
                    final xu.N1vNRFSd n1vNRFSd2 = V9.CuakH3s9.gbFHS2;
                    if (n1vNRFSd2 != null && (currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity()) != null) {
                        currentActivity.runOnUiThread(new Runnable() { // from class: Z9.U7YhE89I
                            @Override // java.lang.Runnable
                            public final void run() {
                                VsPVe.yDLVZ(n1vNRFSd2);
                            }
                        });
                    }
                    Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
                } else {
                    Ic4QO ic4QO = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO);
                    final xu.N1vNRFSd n1vNRFSd3 = ic4QO.yxejkub;
                    if (n1vNRFSd3 != null) {
                        Rule rule3 = this.jy5Wq;
                        n1vNRFSd3.fdmP9GD.clear();
                        Activity currentActivity3 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity3 != null) {
                            currentActivity3.runOnUiThread(new Runnable() { // from class: Z9.OeX8efFe
                                @Override // java.lang.Runnable
                                public final void run() {
                                    VsPVe.jy5Wq(n1vNRFSd3);
                                }
                            });
                        }
                        Ncz6mJ.oyaOvpOs(rule3.getRuleid(), rule3);
                    }
                }
            } else {
                int i11 = 0;
                if (ANa7XE.pGHyP()) {
                    final xu.N1vNRFSd n1vNRFSd4 = V9.CuakH3s9.gbFHS2;
                    if (n1vNRFSd4 != null && !arrayList5.isEmpty()) {
                        n1vNRFSd4.fdmP9GD.clear();
                        int size = arrayList5.size();
                        while (i11 < size) {
                            Object obj2 = arrayList5.get(i11);
                            i11++;
                            String str = (String) obj2;
                            if (!n1vNRFSd4.fdmP9GD.contains(str)) {
                                n1vNRFSd4.fdmP9GD.add(str);
                            }
                        }
                        Activity currentActivity4 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity4);
                        currentActivity4.runOnUiThread(new Runnable() { // from class: Z9.GSI43m
                            @Override // java.lang.Runnable
                            public final void run() {
                                VsPVe.ihueSqAL(n1vNRFSd4);
                            }
                        });
                    }
                } else {
                    Ic4QO ic4QO2 = N5ObrQe.b21f;
                    Intrinsics.checkNotNull(ic4QO2);
                    final xu.N1vNRFSd n1vNRFSd5 = ic4QO2.yxejkub;
                    if (n1vNRFSd5 != null) {
                        n1vNRFSd5.fdmP9GD.clear();
                        int size2 = arrayList5.size();
                        while (i11 < size2) {
                            Object obj3 = arrayList5.get(i11);
                            i11++;
                            String str2 = (String) obj3;
                            if (!n1vNRFSd5.fdmP9GD.contains(str2)) {
                                n1vNRFSd5.fdmP9GD.add(str2);
                            }
                        }
                        Activity currentActivity5 = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity5 != null) {
                            currentActivity5.runOnUiThread(new Runnable() { // from class: Z9.D04vrp
                                @Override // java.lang.Runnable
                                public final void run() {
                                    VsPVe.zhrt(n1vNRFSd5);
                                }
                            });
                        }
                    }
                }
            }
        } catch (Exception e10) {
            if (e10.getMessage() != null) {
                LogUtil logUtil3 = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                e10.getMessage();
                logUtil3.getClass();
            }
        }
        return Unit.INSTANCE;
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
