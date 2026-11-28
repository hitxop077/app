package w1kfa9;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class OKFkKs {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final Range osx7Pl0E = new Range(120, 120);
    public final Lazy aXYSYCVY;
    public final Lazy eLbhX59K;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ eszJ2B0a;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(Collection attachedSurfaces, Collection newUseCaseConfigs) {
            boolean z10;
            Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
            Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
            Collection collection = attachedSurfaces;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((androidx.camera.core.impl.XbU7b) it2.next()).osx7Pl0E()));
            }
            Collection collection2 = newUseCaseConfigs;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
            Iterator it3 = collection2.iterator();
            while (true) {
                z10 = false;
                if (!it3.hasNext()) {
                    break;
                }
                arrayList2.add(Integer.valueOf(((androidx.camera.core.impl.Ncz6mJ) it3.next()).q1ORKN(0)));
            }
            List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
            boolean z11 = listPlus instanceof Collection;
            if (!z11 || !listPlus.isEmpty()) {
                Iterator it4 = listPlus.iterator();
                while (it4.hasNext()) {
                    if (((Number) it4.next()).intValue() == 1) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (!z10 || (z11 && listPlus.isEmpty())) {
                return z10;
            }
            Iterator it5 = listPlus.iterator();
            while (it5.hasNext()) {
                if (((Number) it5.next()).intValue() != 1) {
                    throw new IllegalArgumentException("All sessionTypes should be high-speed when any of them is high-speed");
                }
            }
            return z10;
        }

        public MY3jR() {
        }
    }

    public OKFkKs(androidx.camera.camera2.internal.compat.GMtmhHQ characteristics) {
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        this.eszJ2B0a = characteristics;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: w1kfa9.SUkpKn2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(OKFkKs.uYRSwDm(this.njNibPNp));
            }
        });
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: w1kfa9.EcP69
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OKFkKs.yxejkub(this.njNibPNp);
            }
        });
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: w1kfa9.AM305
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OKFkKs.mTWLV(this.njNibPNp);
            }
        });
    }

    public static final List mTWLV(OKFkKs oKFkKs) {
        List listFilterNotNull;
        Size[] sizeArrELbhX59K = oKFkKs.eszJ2B0a.ivfTYNl().eLbhX59K();
        return (sizeArrELbhX59K == null || (listFilterNotNull = ArraysKt.filterNotNull(sizeArrELbhX59K)) == null) ? CollectionsKt.emptyList() : listFilterNotNull;
    }

    public static final boolean q1ORKN(Collection collection, Collection collection2) {
        return ivfTYNl.eszJ2B0a(collection, collection2);
    }

    public static final boolean uYRSwDm(OKFkKs oKFkKs) {
        int[] iArr = (int[]) oKFkKs.eszJ2B0a.eszJ2B0a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final Size yxejkub(OKFkKs oKFkKs) {
        List listQLLw0g = oKFkKs.qLLw0g();
        if (listQLLw0g.isEmpty()) {
            listQLLw0g = null;
        }
        if (listQLLw0g == null) {
            return null;
        }
        Iterator it2 = listQLLw0g.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            int iELbhX59K = jo3h9.LNd998w.eLbhX59K((Size) next);
            do {
                Object next2 = it2.next();
                int iELbhX59K2 = jo3h9.LNd998w.eLbhX59K((Size) next2);
                if (iELbhX59K < iELbhX59K2) {
                    next = next2;
                    iELbhX59K = iELbhX59K2;
                }
            } while (it2.hasNext());
        }
        return (Size) next;
    }

    public final List dUI84(Size size) {
        Object objM429constructorimpl;
        List listFilterNotNull;
        List list;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(this.eszJ2B0a.ivfTYNl().aXYSYCVY(size));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Range[] rangeArr = (Range[]) objM429constructorimpl;
        return (rangeArr == null || (listFilterNotNull = ArraysKt.filterNotNull(rangeArr)) == null || (list = CollectionsKt.toList(listFilterNotNull)) == null) ? CollectionsKt.emptyList() : list;
    }

    public final List ivfTYNl(List list) {
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.first(list));
        Iterator it2 = CollectionsKt.drop(list, 1).iterator();
        while (it2.hasNext()) {
            mutableList.retainAll((List) it2.next());
        }
        return mutableList;
    }

    public final int oZ7qYn(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        List listDUI84 = dUI84(size);
        if (listDUI84.isEmpty()) {
            listDUI84 = null;
        }
        if (listDUI84 == null) {
            nuw20tz.BcXKTU.q1ORKN("HighSpeedResolver", "No supported high speed  fps for " + size);
            return 0;
        }
        Iterator it2 = listDUI84.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Integer num = (Integer) ((Range) it2.next()).getUpper();
        while (it2.hasNext()) {
            Integer num2 = (Integer) ((Range) it2.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(num, "maxOf(...)");
        return num.intValue();
    }

    public final Range[] osx7Pl0E(List surfaceSizes) {
        Intrinsics.checkNotNullParameter(surfaceSizes, "surfaceSizes");
        int size = surfaceSizes.size();
        if (1 > size || size >= 3 || CollectionsKt.distinct(surfaceSizes).size() != 1) {
            return null;
        }
        List listDUI84 = dUI84((Size) surfaceSizes.get(0));
        if (listDUI84.isEmpty()) {
            listDUI84 = null;
        }
        if (listDUI84 == null) {
            return null;
        }
        if (surfaceSizes.size() == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDUI84) {
                Range range = (Range) obj;
                if (Intrinsics.areEqual(range.getLower(), range.getUpper())) {
                    arrayList.add(obj);
                }
            }
            listDUI84 = arrayList;
        }
        return (Range[]) listDUI84.toArray(new Range[0]);
    }

    public final List qLLw0g() {
        return (List) this.zDWsfFRp.getValue();
    }

    public final Size rjljd6i() {
        return (Size) this.eLbhX59K.getValue();
    }

    public final boolean uTIfLNK0() {
        return ((Boolean) this.aXYSYCVY.getValue()).booleanValue();
    }

    public final Map zDWsfFRp(Map sizesMap) {
        Intrinsics.checkNotNullParameter(sizesMap, "sizesMap");
        List listIvfTYNl = ivfTYNl(CollectionsKt.toList(sizesMap.values()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listIvfTYNl) {
            if (qLLw0g().contains((Size) obj)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(sizesMap.size()));
        for (Map.Entry entry : sizesMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (arrayList.contains((Size) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashMap.put(key, arrayList2);
        }
        return linkedHashMap;
    }

    public final List zPJpxWz(List sizesList) {
        Intrinsics.checkNotNullParameter(sizesList, "sizesList");
        if (sizesList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Size> listIvfTYNl = ivfTYNl(sizesList);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIvfTYNl, 10));
        for (Size size : listIvfTYNl) {
            int size2 = sizesList.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i10 = 0; i10 < size2; i10++) {
                arrayList2.add(size);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }
}
