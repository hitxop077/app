package Gb;

import V9.CuakH3s9;
import V9.D4KLUvX;
import Z9.ANa7XE;
import Z9.Ncz6mJ;
import android.app.Activity;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 {
    public final AAnYcst aXYSYCVY;
    public final U080F eLbhX59K;
    public final Gson eszJ2B0a;

    public PGzD6265(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = new Gson();
        this.aXYSYCVY = new AAnYcst(context);
        this.eLbhX59K = new U080F();
    }

    public static List aXYSYCVY(Rule rule) {
        List<Params> addparmsList = rule.getAddparmsList();
        if (addparmsList == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = addparmsList.iterator();
        while (it2.hasNext()) {
            String addpar1 = ((Params) it2.next()).getAddpar1();
            if (addpar1 != null) {
                arrayList.add(addpar1);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!Intrinsics.areEqual((String) obj, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static void ivfTYNl(final Rule rule) {
        final xu.N1vNRFSd n1vNRFSd;
        ANa7XE.q1ORKN.clear();
        if (ANa7XE.pGHyP() && (n1vNRFSd = CuakH3s9.iQPti) != null && !n1vNRFSd.fdmP9GD.isEmpty()) {
            n1vNRFSd.fdmP9GD.clear();
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.runOnUiThread(new Runnable() { // from class: Gb.IMpOqqn
                    @Override // java.lang.Runnable
                    public final void run() {
                        PGzD6265.zDWsfFRp(n1vNRFSd, rule);
                    }
                });
            }
        }
        LogUtil.INSTANCE.getClass();
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
    }

    public static final void zDWsfFRp(xu.N1vNRFSd n1vNRFSd, Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        n1vNRFSd.notifyDataSetChanged();
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = CuakH3s9.eLbhX59K;
            D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    public final void eLbhX59K(Rule rule, ArrayList arrayList) {
        LogUtil logUtil = LogUtil.INSTANCE;
        arrayList.size();
        logUtil.getClass();
        if (!arrayList.isEmpty()) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            String json = this.eszJ2B0a.toJson(arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Ncz6mJ.xAepMXB(rule, json);
        }
        if (!ANa7XE.hOK23P5() || arrayList.isEmpty()) {
            return;
        }
        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
        int ruleid = rule.getRuleid();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((InstalledAppMetaData) obj).getPackageName());
        }
        Ncz6mJ.aB0u11(ruleid, new ArrayList(CollectionsKt.distinct(arrayList2)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Rule rule, ContinuationImpl continuationImpl) throws Throwable {
        ZKBAd zKBAd;
        ArrayList arrayList;
        PGzD6265 pGzD6265;
        Rule rule2;
        Throwable th2;
        ArrayList arrayList2;
        Object objAXYSYCVY;
        PGzD6265 pGzD6266;
        ArrayList arrayList3;
        if (continuationImpl instanceof ZKBAd) {
            zKBAd = (ZKBAd) continuationImpl;
            int i10 = zKBAd.g7XfShe;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zKBAd.g7XfShe = i10 - Integer.MIN_VALUE;
            } else {
                zKBAd = new ZKBAd(this, continuationImpl);
            }
        } else {
            zKBAd = new ZKBAd(this, continuationImpl);
        }
        Object obj = zKBAd.xqdx76rP;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = zKBAd.g7XfShe;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            try {
                List listAXYSYCVY = aXYSYCVY(rule);
                arrayList.clear();
                AAnYcst aAnYcst = this.aXYSYCVY;
                zKBAd.ihueSqAL = this;
                zKBAd.zhrt = rule;
                zKBAd.yDLVZ = arrayList;
                zKBAd.jy5Wq = arrayList;
                zKBAd.g7XfShe = 1;
                objAXYSYCVY = aAnYcst.eszJ2B0a.aXYSYCVY(listAXYSYCVY, zKBAd);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pGzD6266 = this;
                arrayList3 = arrayList;
                arrayList.addAll((Collection) objAXYSYCVY);
                pGzD6266.osx7Pl0E(rule);
                return arrayList3;
            } catch (Exception unused) {
                pGzD6265 = this;
                arrayList2 = arrayList;
                pGzD6265.osx7Pl0E(rule);
                return arrayList2;
            } catch (Throwable th3) {
                pGzD6265 = this;
                rule2 = rule;
                th2 = th3;
                pGzD6265.osx7Pl0E(rule2);
                throw th2;
            }
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ArrayList arrayList4 = zKBAd.jy5Wq;
        arrayList2 = zKBAd.yDLVZ;
        rule2 = zKBAd.zhrt;
        pGzD6265 = zKBAd.ihueSqAL;
        try {
            ResultKt.throwOnFailure(obj);
            arrayList = arrayList4;
            rule = rule2;
            arrayList3 = arrayList2;
            pGzD6266 = pGzD6265;
            objAXYSYCVY = obj;
            try {
                arrayList.addAll((Collection) objAXYSYCVY);
                pGzD6266.osx7Pl0E(rule);
                return arrayList3;
            } catch (Exception unused2) {
                pGzD6265 = pGzD6266;
                arrayList2 = arrayList3;
                pGzD6265.osx7Pl0E(rule);
                return arrayList2;
            } catch (Throwable th4) {
                rule2 = rule;
                th2 = th4;
                pGzD6265 = pGzD6266;
                pGzD6265.osx7Pl0E(rule2);
                throw th2;
            }
        } catch (Exception unused3) {
            rule = rule2;
            pGzD6265.osx7Pl0E(rule);
            return arrayList2;
        } catch (Throwable th5) {
            th2 = th5;
            pGzD6265.osx7Pl0E(rule2);
            throw th2;
        }
    }

    public final void osx7Pl0E(Rule rule) {
        try {
            ArrayList arrayList = ANa7XE.q1ORKN;
            if (arrayList.isEmpty()) {
                ivfTYNl(rule);
                return;
            }
            if (ANa7XE.pGHyP()) {
                this.eLbhX59K.getClass();
                U080F.eLbhX59K(arrayList);
            } else {
                this.eLbhX59K.getClass();
                U080F.eszJ2B0a(arrayList);
            }
            eLbhX59K(rule, arrayList);
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "I4CUseCase", e10.toString(), null, 4, null);
        }
    }
}
