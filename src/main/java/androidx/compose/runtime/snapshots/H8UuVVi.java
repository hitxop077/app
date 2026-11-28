package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi implements EY5bX, Map, KMutableMap {
    public final Set gmzPK;
    public AfGFIA njNibPNp;
    public final Set vo5p9AUA;
    public final Collection zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AfGFIA {
        public ltl6b3m.XbU7b eLbhX59K;
        public int zDWsfFRp;

        public MY3jR(ltl6b3m.XbU7b xbU7b) {
            this.eLbhX59K = xbU7b;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(AfGFIA afGFIA) {
            Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            MY3jR mY3jR = (MY3jR) afGFIA;
            synchronized (LksRT6.eszJ2B0a) {
                this.eLbhX59K = mY3jR.eLbhX59K;
                this.zDWsfFRp = mY3jR.zDWsfFRp;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void q1ORKN(int i10) {
            this.zDWsfFRp = i10;
        }

        public final void qLLw0g(ltl6b3m.XbU7b xbU7b) {
            this.eLbhX59K = xbU7b;
        }

        public final ltl6b3m.XbU7b rjljd6i() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public AfGFIA zDWsfFRp() {
            return new MY3jR(this.eLbhX59K);
        }

        public final int zPJpxWz() {
            return this.zDWsfFRp;
        }
    }

    public H8UuVVi() {
        ltl6b3m.XbU7b xbU7bEszJ2B0a = ltl6b3m.MY3jR.eszJ2B0a();
        MY3jR mY3jR = new MY3jR(xbU7bEszJ2B0a);
        if (Lx1jI.ivfTYNl.ivfTYNl()) {
            MY3jR mY3jR2 = new MY3jR(xbU7bEszJ2B0a);
            mY3jR2.oZ7qYn(1);
            mY3jR.dUI84(mY3jR2);
        }
        this.njNibPNp = mY3jR;
        this.vo5p9AUA = new Gyx10a(this);
        this.gmzPK = new NUIvmoc(this);
        this.zYD7SXW6 = new AXWzg4r(this);
    }

    @Override // java.util.Map
    public void clear() {
        Lx1jI lx1jIELbhX59K;
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
        mY3jR.rjljd6i();
        ltl6b3m.XbU7b xbU7bEszJ2B0a = ltl6b3m.MY3jR.eszJ2B0a();
        if (xbU7bEszJ2B0a != mY3jR.rjljd6i()) {
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (LksRT6.eszJ2B0a) {
                    mY3jR3.qLLw0g(xbU7bEszJ2B0a);
                    mY3jR3.q1ORKN(mY3jR3.zPJpxWz() + 1);
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return oZ7qYn().rjljd6i().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return oZ7qYn().rjljd6i().containsValue(obj);
    }

    public final int dUI84() {
        return oZ7qYn().zPJpxWz();
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return eszJ2B0a();
    }

    public Set eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return oZ7qYn().rjljd6i().get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return oZ7qYn().rjljd6i().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return osx7Pl0E();
    }

    public final MY3jR oZ7qYn() {
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (MY3jR) VI3TfJlk.jNLC3lHE((MY3jR) afGFIASMxPLer, this);
    }

    public Set osx7Pl0E() {
        return this.gmzPK;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        ltl6b3m.XbU7b xbU7bRjljd6i;
        int iZPJpxWz;
        Object objPut;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        do {
            synchronized (LksRT6.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                xbU7bRjljd6i = mY3jR.rjljd6i();
                iZPJpxWz = mY3jR.zPJpxWz();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(xbU7bRjljd6i);
            ltl6b3m.XbU7b.MY3jR mY3jRBuilder = xbU7bRjljd6i.builder();
            objPut = mY3jRBuilder.put(obj, obj2);
            ltl6b3m.XbU7b xbU7bBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(xbU7bBuild, xbU7bRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (LksRT6.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.qLLw0g(xbU7bBuild);
                        z10 = true;
                        mY3jR3.q1ORKN(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0077 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.LksRT6.eszJ2B0a()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.AfGFIA r1 = r7.sMxPLer()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.snapshots.H8UuVVi$MY3jR r1 = (androidx.compose.runtime.snapshots.H8UuVVi.MY3jR) r1     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.snapshots.AfGFIA r1 = androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(r1)     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.snapshots.H8UuVVi$MY3jR r1 = (androidx.compose.runtime.snapshots.H8UuVVi.MY3jR) r1     // Catch: java.lang.Throwable -> L7e
            ltl6b3m.XbU7b r2 = r1.rjljd6i()     // Catch: java.lang.Throwable -> L7e
            int r1 = r1.zPJpxWz()     // Catch: java.lang.Throwable -> L7e
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            ltl6b3m.XbU7b$MY3jR r0 = r2.builder()
            r0.putAll(r8)
            ltl6b3m.XbU7b r0 = r0.build()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r2 != 0) goto L7d
            androidx.compose.runtime.snapshots.AfGFIA r2 = r7.sMxPLer()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.compose.runtime.snapshots.H8UuVVi$MY3jR r2 = (androidx.compose.runtime.snapshots.H8UuVVi.MY3jR) r2
            androidx.compose.runtime.snapshots.VI3TfJlk.d3penA()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Lx1jI$MY3jR r4 = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl     // Catch: java.lang.Throwable -> L77
            androidx.compose.runtime.snapshots.Lx1jI r4 = r4.eLbhX59K()     // Catch: java.lang.Throwable -> L77
            androidx.compose.runtime.snapshots.AfGFIA r2 = androidx.compose.runtime.snapshots.VI3TfJlk.oFBLnx7(r2, r7, r4)     // Catch: java.lang.Throwable -> L77
            androidx.compose.runtime.snapshots.H8UuVVi$MY3jR r2 = (androidx.compose.runtime.snapshots.H8UuVVi.MY3jR) r2     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = androidx.compose.runtime.snapshots.LksRT6.eszJ2B0a()     // Catch: java.lang.Throwable -> L77
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L77
            int r6 = r2.zPJpxWz()     // Catch: java.lang.Throwable -> L6c
            if (r6 != r1) goto L6e
            r2.qLLw0g(r0)     // Catch: java.lang.Throwable -> L6c
            int r0 = r2.zPJpxWz()     // Catch: java.lang.Throwable -> L6c
            r1 = 1
            int r0 = r0 + r1
            r2.q1ORKN(r0)     // Catch: java.lang.Throwable -> L6c
            goto L6f
        L6c:
            r8 = move-exception
            goto L79
        L6e:
            r1 = 0
        L6f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r3)
            androidx.compose.runtime.snapshots.VI3TfJlk.sVizei(r4, r7)
            if (r1 == 0) goto L0
            goto L7d
        L77:
            r8 = move-exception
            goto L7b
        L79:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            throw r8     // Catch: java.lang.Throwable -> L77
        L7b:
            monitor-exit(r3)
            throw r8
        L7d:
            return
        L7e:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.H8UuVVi.putAll(java.util.Map):void");
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(AfGFIA afGFIA) {
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.njNibPNp = (MY3jR) afGFIA;
    }

    public final boolean qLLw0g(Object obj) {
        Object next;
        Iterator it2 = entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        ltl6b3m.XbU7b xbU7bRjljd6i;
        int iZPJpxWz;
        Object objRemove;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        do {
            synchronized (LksRT6.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                xbU7bRjljd6i = mY3jR.rjljd6i();
                iZPJpxWz = mY3jR.zPJpxWz();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(xbU7bRjljd6i);
            ltl6b3m.XbU7b.MY3jR mY3jRBuilder = xbU7bRjljd6i.builder();
            objRemove = mY3jRBuilder.remove(obj);
            ltl6b3m.XbU7b xbU7bBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(xbU7bBuild, xbU7bRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (LksRT6.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.qLLw0g(xbU7bBuild);
                        z10 = true;
                        mY3jR3.q1ORKN(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return objRemove;
    }

    public int rjljd6i() {
        return oZ7qYn().rjljd6i().size();
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public AfGFIA sMxPLer() {
        return this.njNibPNp;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return rjljd6i();
    }

    public String toString() {
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer)).rjljd6i() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return zPJpxWz();
    }

    public Collection zPJpxWz() {
        return this.zYD7SXW6;
    }
}
