package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r extends O5Z56VT6 {
    public AXWzg4r(H8UuVVi h8UuVVi) {
        super(h8UuVVi);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) dUI84(obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) qLLw0g(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return eLbhX59K().containsValue(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            if (!eLbhX59K().containsValue(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public Void dUI84(Object obj) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public ZKBAd iterator() {
        return new ZKBAd(eLbhX59K(), ((ltl6b3m.LNd998w) eLbhX59K().oZ7qYn().rjljd6i().entrySet()).iterator());
    }

    public Void qLLw0g(Collection collection) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return eLbhX59K().qLLw0g(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        ltl6b3m.XbU7b xbU7bRjljd6i;
        int iZPJpxWz;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        Set set = CollectionsKt.toSet(collection);
        H8UuVVi h8UuVViELbhX59K = eLbhX59K();
        boolean z11 = false;
        do {
            synchronized (LksRT6.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = h8UuVViELbhX59K.sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                H8UuVVi.MY3jR mY3jR = (H8UuVVi.MY3jR) VI3TfJlk.fk0tr((H8UuVVi.MY3jR) afGFIASMxPLer);
                xbU7bRjljd6i = mY3jR.rjljd6i();
                iZPJpxWz = mY3jR.zPJpxWz();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(xbU7bRjljd6i);
            ltl6b3m.XbU7b.MY3jR mY3jRBuilder = xbU7bRjljd6i.builder();
            Iterator it2 = h8UuVViELbhX59K.entrySet().iterator();
            while (true) {
                z10 = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (set.contains(entry.getValue())) {
                    mY3jRBuilder.remove(entry.getKey());
                    z11 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            ltl6b3m.XbU7b xbU7bBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(xbU7bBuild, xbU7bRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = h8UuVViELbhX59K.sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            H8UuVVi.MY3jR mY3jR2 = (H8UuVVi.MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                H8UuVVi.MY3jR mY3jR3 = (H8UuVVi.MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, h8UuVViELbhX59K, lx1jIELbhX59K);
                synchronized (LksRT6.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.qLLw0g(xbU7bBuild);
                        mY3jR3.q1ORKN(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, h8UuVViELbhX59K);
        } while (!z10);
        return z11;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        ltl6b3m.XbU7b xbU7bRjljd6i;
        int iZPJpxWz;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        Set set = CollectionsKt.toSet(collection);
        H8UuVVi h8UuVViELbhX59K = eLbhX59K();
        boolean z11 = false;
        do {
            synchronized (LksRT6.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = h8UuVViELbhX59K.sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                H8UuVVi.MY3jR mY3jR = (H8UuVVi.MY3jR) VI3TfJlk.fk0tr((H8UuVVi.MY3jR) afGFIASMxPLer);
                xbU7bRjljd6i = mY3jR.rjljd6i();
                iZPJpxWz = mY3jR.zPJpxWz();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(xbU7bRjljd6i);
            ltl6b3m.XbU7b.MY3jR mY3jRBuilder = xbU7bRjljd6i.builder();
            Iterator it2 = h8UuVViELbhX59K.entrySet().iterator();
            while (true) {
                z10 = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (!set.contains(entry.getValue())) {
                    mY3jRBuilder.remove(entry.getKey());
                    z11 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            ltl6b3m.XbU7b xbU7bBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(xbU7bBuild, xbU7bRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = h8UuVViELbhX59K.sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            H8UuVVi.MY3jR mY3jR2 = (H8UuVVi.MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                H8UuVVi.MY3jR mY3jR3 = (H8UuVVi.MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, h8UuVViELbhX59K, lx1jIELbhX59K);
                synchronized (LksRT6.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.qLLw0g(xbU7bBuild);
                        mY3jR3.q1ORKN(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, h8UuVViELbhX59K);
        } while (!z10);
        return z11;
    }
}
