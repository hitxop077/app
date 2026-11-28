package Eq;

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
        RFQ3AA8 nativeBridge = new RFQ3AA8();
        Intrinsics.checkNotNullParameter(nativeBridge, "nativeBridge");
    }

    public final GU39Hcg aXYSYCVY() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(RFQ3AA8.eszJ2B0a(NativeInteractor.INSTANCE.getCachedhookNativeCollectSnapshot()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        HicDZW hicDZW = new HicDZW(false, false, false, false, false, false, 0, CollectionsKt.emptyList());
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = hicDZW;
        }
        HicDZW hicDZW2 = (HicDZW) objM429constructorimpl;
        int i10 = hicDZW2.dUI84;
        boolean z10 = hicDZW2.aXYSYCVY;
        LNd998w lNd998w = z10 ? LNd998w.HIGH : LNd998w.LOW;
        List list = hicDZW2.oZ7qYn;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((MY3jR) obj).eszJ2B0a, "GOT_PLT")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            MY3jR mY3jR = (MY3jR) obj2;
            arrayList2.add(mY3jR.eLbhX59K + (StringsKt.isBlank(mY3jR.zDWsfFRp) ? "" : " → " + mY3jR.zDWsfFRp));
        }
        XbU7b xbU7b = new XbU7b(z10, lNd998w, arrayList2);
        boolean z11 = hicDZW2.eLbhX59K;
        LNd998w lNd998w2 = z11 ? LNd998w.HIGH : LNd998w.LOW;
        List list2 = hicDZW2.oZ7qYn;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (Intrinsics.areEqual(((MY3jR) obj3).eszJ2B0a, "INLINE_HOOK")) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int size2 = arrayList3.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj4 = arrayList3.get(i12);
            i12++;
            MY3jR mY3jR2 = (MY3jR) obj4;
            arrayList4.add(mY3jR2.eLbhX59K + ": " + mY3jR2.zDWsfFRp);
        }
        XbU7b xbU7b2 = new XbU7b(z11, lNd998w2, arrayList4);
        boolean z12 = hicDZW2.zDWsfFRp;
        LNd998w lNd998w3 = z12 ? LNd998w.HIGH : LNd998w.LOW;
        List list3 = hicDZW2.oZ7qYn;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list3) {
            MY3jR mY3jR3 = (MY3jR) obj5;
            if (Intrinsics.areEqual(mY3jR3.eszJ2B0a, "INLINE_HOOK") || Intrinsics.areEqual(mY3jR3.eszJ2B0a, "TRAMPOLINE")) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        int size3 = arrayList5.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj6 = arrayList5.get(i13);
            i13++;
            arrayList6.add(((MY3jR) obj6).eLbhX59K);
        }
        XbU7b xbU7b3 = new XbU7b(z12, lNd998w3, arrayList6);
        boolean z13 = hicDZW2.ivfTYNl;
        LNd998w lNd998w4 = z13 ? LNd998w.HIGH : LNd998w.LOW;
        List list4 = hicDZW2.oZ7qYn;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list4) {
            if (Intrinsics.areEqual(((MY3jR) obj7).eszJ2B0a, "TRAMPOLINE")) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        int size4 = arrayList7.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj8 = arrayList7.get(i14);
            i14++;
            MY3jR mY3jR4 = (MY3jR) obj8;
            arrayList8.add(mY3jR4.eLbhX59K + ": " + mY3jR4.zDWsfFRp);
            i10 = i10;
        }
        int i15 = i10;
        XbU7b xbU7b4 = new XbU7b(z13, lNd998w4, arrayList8);
        boolean z14 = hicDZW2.osx7Pl0E;
        LNd998w lNd998w5 = z14 ? LNd998w.REVIEW : LNd998w.LOW;
        List list5 = hicDZW2.oZ7qYn;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj9 : list5) {
            MY3jR mY3jR5 = (MY3jR) obj9;
            if (Intrinsics.areEqual(mY3jR5.eszJ2B0a, "TRAMPOLINE") || Intrinsics.areEqual(mY3jR5.eszJ2B0a, "INLINE_HOOK")) {
                arrayList9.add(obj9);
            }
        }
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
        int size5 = arrayList9.size();
        int i16 = 0;
        while (i16 < size5) {
            Object obj10 = arrayList9.get(i16);
            i16++;
            arrayList10.add(((MY3jR) obj10).zDWsfFRp);
        }
        return new GU39Hcg(i15, xbU7b, xbU7b2, xbU7b3, xbU7b4, new XbU7b(z14, lNd998w5, arrayList10));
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
            LogUtil.error$default(LogUtil.INSTANCE, "MemoryDetector", "HookChecker.check() failed: " + thM432exceptionOrNullimpl.getMessage(), null, 4, null);
            LNd998w lNd998w = LNd998w.CRITICAL;
            objM429constructorimpl = new GU39Hcg(0, new XbU7b(), new XbU7b(), new XbU7b(), new XbU7b(), new XbU7b());
        }
        return (GU39Hcg) objM429constructorimpl;
    }
}
