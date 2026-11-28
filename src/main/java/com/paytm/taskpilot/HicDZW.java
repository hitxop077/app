package com.paytm.taskpilot;

import android.content.Context;
import androidx.work.O0DWnU;
import androidx.work.PGzD6265;
import androidx.work.QLaNltKD;
import com.paytm.taskpilot.helper.TaskPilotHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public O0DWnU aXYSYCVY;
    public final p253i7.AAnYcst eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final p253i7.MY3jR zDWsfFRp;

    public HicDZW(Context context, O0DWnU workContinuation, p253i7.AAnYcst taskEnqueueSpec, p253i7.MY3jR taskEnqueueMetrics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workContinuation, "workContinuation");
        Intrinsics.checkNotNullParameter(taskEnqueueSpec, "taskEnqueueSpec");
        Intrinsics.checkNotNullParameter(taskEnqueueMetrics, "taskEnqueueMetrics");
        this.eszJ2B0a = context;
        this.aXYSYCVY = workContinuation;
        this.eLbhX59K = taskEnqueueSpec;
        this.zDWsfFRp = taskEnqueueMetrics;
        this.ivfTYNl = HicDZW.class.getSimpleName();
    }

    public static final Unit eLbhX59K(HicDZW hicDZW) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.eszJ2B0a(hicDZW.zDWsfFRp.aXYSYCVY(), hicDZW.zDWsfFRp.ivfTYNl(), hicDZW.zDWsfFRp.eLbhX59K(), hicDZW.zDWsfFRp.eszJ2B0a(), hicDZW.zDWsfFRp.osx7Pl0E(), hicDZW.zDWsfFRp.zDWsfFRp());
        }
        return Unit.INSTANCE;
    }

    public final p191g7.N1vNRFSd aXYSYCVY() {
        p191g7.N1vNRFSd n1vNRFSd;
        if (TaskPilotHelper.eszJ2B0a.zDWsfFRp().contains(this.eLbhX59K.aXYSYCVY().getUniqueName())) {
            this.eLbhX59K.aXYSYCVY().getUniqueName();
            this.zDWsfFRp.oZ7qYn("blacklist");
            n1vNRFSd = new p191g7.N1vNRFSd(p161f7.MY3jR.EnumC1366MY3jR.FAILED, null, null);
        } else {
            this.eLbhX59K.aXYSYCVY().getUniqueName();
            this.zDWsfFRp.oZ7qYn("enqueue");
            PGzD6265 pGzD6265EszJ2B0a = this.aXYSYCVY.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(pGzD6265EszJ2B0a, "enqueue(...)");
            p161f7.MY3jR.EnumC1366MY3jR enumC1366MY3jR = p161f7.MY3jR.EnumC1366MY3jR.SUCCESS;
            Object obj = this.aXYSYCVY.aXYSYCVY().get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList.add(((QLaNltKD) it2.next()).eszJ2B0a());
            }
            n1vNRFSd = new p191g7.N1vNRFSd(enumC1366MY3jR, arrayList, pGzD6265EszJ2B0a);
        }
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.eLbhX59K(this.njNibPNp);
            }
        });
        return n1vNRFSd;
    }

    public final HicDZW ivfTYNl(p437o7.MY3jR.C2138MY3jR workRequest) {
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        this.aXYSYCVY = this.aXYSYCVY.eLbhX59K(p406n7.N1vNRFSd.eLbhX59K.eszJ2B0a(this.eszJ2B0a).zDWsfFRp(workRequest, this.eLbhX59K, this.zDWsfFRp));
        return this;
    }

    public final HicDZW zDWsfFRp(List workRequests) {
        Intrinsics.checkNotNullParameter(workRequests, "workRequests");
        List list = workRequests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(p406n7.N1vNRFSd.eLbhX59K.eszJ2B0a(this.eszJ2B0a).zDWsfFRp((p437o7.MY3jR.C2138MY3jR) it2.next(), this.eLbhX59K, this.zDWsfFRp));
        }
        this.aXYSYCVY = this.aXYSYCVY.zDWsfFRp(arrayList);
        return this;
    }
}
