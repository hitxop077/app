package Fq;

import java.util.ArrayList;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 {
    public W7Cnq5() {
        MY3jR nativeBridge = new MY3jR();
        Intrinsics.checkNotNullParameter(nativeBridge, "nativeBridge");
    }

    public final AAnYcst aXYSYCVY() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(MY3jR.eszJ2B0a(NativeInteractor.INSTANCE.getCachedMapsNativeCollectSnapshot()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        GU39Hcg gU39Hcg = new GU39Hcg(false, false, false, false, false, CollectionsKt.emptyList());
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = gU39Hcg;
        }
        GU39Hcg gU39Hcg2 = (GU39Hcg) objM429constructorimpl;
        boolean z10 = gU39Hcg2.aXYSYCVY;
        LNd998w lNd998w = z10 ? LNd998w.HIGH : LNd998w.LOW;
        List list = gU39Hcg2.osx7Pl0E;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((HicDZW) obj).eszJ2B0a, "TEXT_SECTION")) {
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
            arrayList2.add(((HicDZW) obj2).zDWsfFRp);
        }
        XbU7b xbU7b = new XbU7b(z10, lNd998w, arrayList2);
        boolean z11 = gU39Hcg2.eLbhX59K;
        LNd998w lNd998w2 = z11 ? LNd998w.HIGH : LNd998w.LOW;
        List list2 = gU39Hcg2.osx7Pl0E;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (StringsKt.contains$default((CharSequence) ((HicDZW) obj3).eLbhX59K, (CharSequence) "Anonymous executable", false, 2, (Object) null)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int size2 = arrayList3.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj4 = arrayList3.get(i12);
            i12++;
            arrayList4.add(((HicDZW) obj4).zDWsfFRp);
        }
        XbU7b xbU7b2 = new XbU7b(z11, lNd998w2, arrayList4);
        boolean z12 = gU39Hcg2.zDWsfFRp;
        LNd998w lNd998w3 = z12 ? LNd998w.REVIEW : LNd998w.LOW;
        List list3 = gU39Hcg2.osx7Pl0E;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list3) {
            if (Intrinsics.areEqual(((HicDZW) obj5).eLbhX59K, "Swapped executable pages")) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj6 = arrayList5.get(i13);
            i13++;
            arrayList6.add(((HicDZW) obj6).zDWsfFRp);
        }
        XbU7b xbU7b3 = new XbU7b(z12, lNd998w3, arrayList6);
        boolean z13 = gU39Hcg2.ivfTYNl;
        LNd998w lNd998w4 = z13 ? LNd998w.HIGH : LNd998w.LOW;
        List list4 = gU39Hcg2.osx7Pl0E;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list4) {
            if (Intrinsics.areEqual(((HicDZW) obj7).eLbhX59K, "Shared-dirty system code")) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        int size4 = arrayList7.size();
        while (i10 < size4) {
            Object obj8 = arrayList7.get(i10);
            i10++;
            arrayList8.add(((HicDZW) obj8).zDWsfFRp);
        }
        return new AAnYcst(xbU7b, xbU7b2, xbU7b3, new XbU7b(z13, lNd998w4, arrayList8));
    }

    public final AAnYcst eszJ2B0a() {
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
            LogUtil.error$default(LogUtil.INSTANCE, "MemoryDetector", "MapsAnomalyChecker.check() failed: " + thM432exceptionOrNullimpl.getMessage(), null, 4, null);
            LNd998w lNd998w = LNd998w.CRITICAL;
            objM429constructorimpl = new AAnYcst(new XbU7b(), new XbU7b(), new XbU7b(), new XbU7b());
        }
        return (AAnYcst) objM429constructorimpl;
    }
}
