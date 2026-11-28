package Gb;

import Z9.ANa7XE;
import android.content.Context;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.InstalledAppMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 {
    public final Gson aXYSYCVY;
    public final HicDZW eLbhX59K;
    public final Context eszJ2B0a;

    public LksRT6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new Gson();
        this.eLbhX59K = new HicDZW();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(List list, ContinuationImpl continuationImpl) {
        ItX6BnZf itX6BnZf;
        LksRT6 lksRT6;
        List list2;
        Object objDUI84;
        if (continuationImpl instanceof ItX6BnZf) {
            itX6BnZf = (ItX6BnZf) continuationImpl;
            int i10 = itX6BnZf.xqdx76rP;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                itX6BnZf.xqdx76rP = i10 - Integer.MIN_VALUE;
            } else {
                itX6BnZf = new ItX6BnZf(this, continuationImpl);
            }
        } else {
            itX6BnZf = new ItX6BnZf(this, continuationImpl);
        }
        Object objEszJ2B0a = itX6BnZf.yDLVZ;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = itX6BnZf.xqdx76rP;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            ANa7XE.q1ORKN.clear();
            GMtmhHQ gMtmhHQ = RFQ3AA8.dUI84;
            Context context = this.eszJ2B0a;
            itX6BnZf.ihueSqAL = this;
            itX6BnZf.xqdx76rP = 1;
            objEszJ2B0a = gMtmhHQ.eszJ2B0a(context, list, itX6BnZf);
            if (objEszJ2B0a != coroutine_suspended) {
                lksRT6 = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            LksRT6 lksRT7 = itX6BnZf.ihueSqAL;
            ResultKt.throwOnFailure(objEszJ2B0a);
            lksRT6 = lksRT7;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objEszJ2B0a);
                return objEszJ2B0a;
            }
            list2 = itX6BnZf.zhrt;
            lksRT6 = itX6BnZf.ihueSqAL;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        lksRT6.eLbhX59K.eszJ2B0a.getClass();
        if (O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_good_apps").toString()).isEmpty()) {
            return list2;
        }
        HicDZW hicDZW = lksRT6.eLbhX59K;
        itX6BnZf.ihueSqAL = null;
        itX6BnZf.zhrt = null;
        itX6BnZf.xqdx76rP = 3;
        hicDZW.getClass();
        objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new NUIvmoc(hicDZW, list2, null), itX6BnZf);
        if (objDUI84 != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objDUI84;
        list2 = (List) objEszJ2B0a;
        lksRT6.eLbhX59K.aXYSYCVY.getClass();
        Set setEszJ2B0a = O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_bad_pkg_names").toString());
        if (!setEszJ2B0a.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (setEszJ2B0a.contains(((InstalledAppMetaData) obj).getPackageName())) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                ANa7XE.q1ORKN.addAll(arrayList);
                LogUtil logUtil = LogUtil.INSTANCE;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    arrayList2.add(((InstalledAppMetaData) obj2).getPackageName());
                }
                arrayList2.toString();
                logUtil.getClass();
            }
        }
        HicDZW hicDZW2 = lksRT6.eLbhX59K;
        itX6BnZf.ihueSqAL = lksRT6;
        itX6BnZf.zhrt = list2;
        itX6BnZf.xqdx76rP = 2;
        LNd998w lNd998w = hicDZW2.eszJ2B0a;
        lNd998w.getClass();
        Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new N1vNRFSd(list2, lNd998w, null), itX6BnZf);
        if (objDUI85 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objDUI85 = Unit.INSTANCE;
        }
        if (objDUI85 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objDUI85 = Unit.INSTANCE;
        }
        if (objDUI85 != coroutine_suspended) {
            lksRT6.eLbhX59K.eszJ2B0a.getClass();
            if (O5Z56VT6.eszJ2B0a(vu.U080F.aXYSYCVY("", "app_protectt_i4c_good_apps").toString()).isEmpty()) {
                return list2;
            }
            HicDZW hicDZW3 = lksRT6.eLbhX59K;
            itX6BnZf.ihueSqAL = null;
            itX6BnZf.zhrt = null;
            itX6BnZf.xqdx76rP = 3;
            hicDZW3.getClass();
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new NUIvmoc(hicDZW3, list2, null), itX6BnZf);
            if (objDUI84 != coroutine_suspended) {
                return objDUI84;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e A[LOOP:1: B:58:0x0128->B:60:0x012e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:68:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if (r11 == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016c, code lost:
    
        if (r14 == r1) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(java.util.List r11, java.util.List r12, p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Gb.LksRT6.eszJ2B0a(java.util.List, java.util.List, ai.protectt.app.security.shouldnotobfuscated.dto.Rule, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
