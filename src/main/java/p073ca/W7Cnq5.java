package p073ca;

import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public W7Cnq5() {
        RFQ3AA8 nativeBridge = new RFQ3AA8();
        Intrinsics.checkNotNullParameter(nativeBridge, "nativeBridge");
    }

    public final GU39Hcg aXYSYCVY() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(RFQ3AA8.eszJ2B0a(NativeInteractor.INSTANCE.getCachedfdNativeCollectSnapshot()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        HicDZW hicDZW = new HicDZW(false, false, false, false, false, CollectionsKt.emptyList());
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = hicDZW;
        }
        HicDZW hicDZW2 = (HicDZW) objM429constructorimpl;
        boolean z10 = hicDZW2.aXYSYCVY;
        LNd998w lNd998w = z10 ? LNd998w.HIGH : LNd998w.LOW;
        List list = hicDZW2.osx7Pl0E;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((MY3jR) obj).eszJ2B0a, "DELETED_SO")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            arrayList2.add(((MY3jR) obj2).zDWsfFRp);
        }
        XbU7b xbU7b = new XbU7b(z10, lNd998w, arrayList2);
        boolean z11 = hicDZW2.eLbhX59K;
        LNd998w lNd998w2 = z11 ? LNd998w.CRITICAL : LNd998w.LOW;
        List list2 = hicDZW2.osx7Pl0E;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (Intrinsics.areEqual(((MY3jR) obj3).eszJ2B0a, "SUSPICIOUS_MEMFD")) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int size2 = arrayList3.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj4 = arrayList3.get(i12);
            i12++;
            arrayList4.add(((MY3jR) obj4).zDWsfFRp);
        }
        XbU7b xbU7b2 = new XbU7b(z11, lNd998w2, arrayList4);
        boolean z12 = hicDZW2.zDWsfFRp;
        LNd998w lNd998w3 = z12 ? LNd998w.HIGH : LNd998w.LOW;
        List list3 = hicDZW2.osx7Pl0E;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list3) {
            if (Intrinsics.areEqual(((MY3jR) obj5).eszJ2B0a, "EXEC_ASHMEM")) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj6 = arrayList5.get(i13);
            i13++;
            arrayList6.add(((MY3jR) obj6).zDWsfFRp);
        }
        XbU7b xbU7b3 = new XbU7b(z12, lNd998w3, arrayList6);
        boolean z13 = hicDZW2.ivfTYNl;
        LNd998w lNd998w4 = z13 ? LNd998w.HIGH : LNd998w.LOW;
        List list4 = hicDZW2.osx7Pl0E;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list4) {
            if (Intrinsics.areEqual(((MY3jR) obj7).eszJ2B0a, "DEV_ZERO_EXEC")) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        int size4 = arrayList7.size();
        while (i10 < size4) {
            Object obj8 = arrayList7.get(i10);
            i10++;
            arrayList8.add(((MY3jR) obj8).zDWsfFRp);
        }
        return new GU39Hcg(xbU7b, xbU7b2, xbU7b3, new XbU7b(z13, lNd998w4, arrayList8));
    }

    public final GU39Hcg eszJ2B0a() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(aXYSYCVY());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil.error$default(LogUtil.INSTANCE, "MemoryDetector", "FdChecker.check() failed: " + thM432exceptionOrNullimpl.getMessage(), null, 4, null);
            LNd998w lNd998w = LNd998w.CRITICAL;
            objM429constructorimpl = new GU39Hcg(new XbU7b(), new XbU7b(), new XbU7b(), new XbU7b());
        }
        return (GU39Hcg) objM429constructorimpl;
    }
}
