package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.CpUzy;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 implements EY5bX, List, RandomAccess, KMutableList {
    public AfGFIA njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Collection<Object> $elements;
        final /* synthetic */ int $index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, Collection<Object> collection) {
            super(1);
            this.$index = i10;
            this.$elements = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(List<Object> list) {
            return Boolean.valueOf(list.addAll(this.$index, this.$elements));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AfGFIA {
        public ltl6b3m.N1vNRFSd eLbhX59K;
        public int ivfTYNl;
        public int zDWsfFRp;

        public MY3jR(ltl6b3m.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K = n1vNRFSd;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public void eLbhX59K(AfGFIA afGFIA) {
            synchronized (XR9Xco.eszJ2B0a) {
                Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
                this.eLbhX59K = ((MY3jR) afGFIA).eLbhX59K;
                this.zDWsfFRp = ((MY3jR) afGFIA).zDWsfFRp;
                this.ivfTYNl = ((MY3jR) afGFIA).ivfTYNl;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void q1ORKN(ltl6b3m.N1vNRFSd n1vNRFSd) {
            this.eLbhX59K = n1vNRFSd;
        }

        public final int qLLw0g() {
            return this.ivfTYNl;
        }

        public final ltl6b3m.N1vNRFSd rjljd6i() {
            return this.eLbhX59K;
        }

        public final void uTIfLNK0(int i10) {
            this.zDWsfFRp = i10;
        }

        public final void uYRSwDm(int i10) {
            this.ivfTYNl = i10;
        }

        @Override // androidx.compose.runtime.snapshots.AfGFIA
        public AfGFIA zDWsfFRp() {
            return new MY3jR(this.eLbhX59K);
        }

        public final int zPJpxWz() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Collection<Object> $elements;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Collection<Object> collection) {
            super(1);
            this.$elements = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(List<Object> list) {
            return Boolean.valueOf(list.retainAll(this.$elements));
        }
    }

    public Jg4Z0Io9() {
        ltl6b3m.N1vNRFSd n1vNRFSdAXYSYCVY = ltl6b3m.MY3jR.aXYSYCVY();
        MY3jR mY3jR = new MY3jR(n1vNRFSdAXYSYCVY);
        if (Lx1jI.ivfTYNl.ivfTYNl()) {
            MY3jR mY3jR2 = new MY3jR(n1vNRFSdAXYSYCVY);
            mY3jR2.oZ7qYn(1);
            mY3jR.dUI84(mY3jR2);
        }
        this.njNibPNp = mY3jR;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdAdd = n1vNRFSdRjljd6i.add(obj);
            z10 = false;
            if (Intrinsics.areEqual(n1vNRFSdAdd, n1vNRFSdRjljd6i)) {
                return false;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdAdd);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        z10 = true;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        return qLLw0g(new AAnYcst(i10, collection));
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0083 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c1pvtY(int r8, int r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = androidx.compose.runtime.snapshots.XR9Xco.eszJ2B0a()
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.AfGFIA r1 = r7.sMxPLer()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.Jg4Z0Io9$MY3jR r1 = (androidx.compose.runtime.snapshots.Jg4Z0Io9.MY3jR) r1     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.AfGFIA r1 = androidx.compose.runtime.snapshots.VI3TfJlk.fk0tr(r1)     // Catch: java.lang.Throwable -> L8a
            androidx.compose.runtime.snapshots.Jg4Z0Io9$MY3jR r1 = (androidx.compose.runtime.snapshots.Jg4Z0Io9.MY3jR) r1     // Catch: java.lang.Throwable -> L8a
            int r2 = r1.zPJpxWz()     // Catch: java.lang.Throwable -> L8a
            ltl6b3m.N1vNRFSd r1 = r1.rjljd6i()     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            ltl6b3m.N1vNRFSd$MY3jR r0 = r1.builder()
            java.util.List r3 = r0.subList(r8, r9)
            r3.clear()
            ltl6b3m.N1vNRFSd r0 = r0.build()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L89
            androidx.compose.runtime.snapshots.AfGFIA r1 = r7.sMxPLer()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            androidx.compose.runtime.snapshots.Jg4Z0Io9$MY3jR r1 = (androidx.compose.runtime.snapshots.Jg4Z0Io9.MY3jR) r1
            androidx.compose.runtime.snapshots.VI3TfJlk.d3penA()
            java.lang.Object r3 = androidx.compose.runtime.snapshots.VI3TfJlk.ceTXybVl()
            monitor-enter(r3)
            androidx.compose.runtime.snapshots.Lx1jI$MY3jR r4 = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.Lx1jI r4 = r4.eLbhX59K()     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.AfGFIA r1 = androidx.compose.runtime.snapshots.VI3TfJlk.oFBLnx7(r1, r7, r4)     // Catch: java.lang.Throwable -> L83
            androidx.compose.runtime.snapshots.Jg4Z0Io9$MY3jR r1 = (androidx.compose.runtime.snapshots.Jg4Z0Io9.MY3jR) r1     // Catch: java.lang.Throwable -> L83
            java.lang.Object r5 = androidx.compose.runtime.snapshots.XR9Xco.eszJ2B0a()     // Catch: java.lang.Throwable -> L83
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L83
            int r6 = r1.zPJpxWz()     // Catch: java.lang.Throwable -> L78
            if (r6 != r2) goto L7a
            r1.q1ORKN(r0)     // Catch: java.lang.Throwable -> L78
            int r0 = r1.zPJpxWz()     // Catch: java.lang.Throwable -> L78
            r2 = 1
            int r0 = r0 + r2
            r1.uTIfLNK0(r0)     // Catch: java.lang.Throwable -> L78
            int r0 = r1.qLLw0g()     // Catch: java.lang.Throwable -> L78
            int r0 = r0 + r2
            r1.uYRSwDm(r0)     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r8 = move-exception
            goto L85
        L7a:
            r2 = 0
        L7b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r3)
            androidx.compose.runtime.snapshots.VI3TfJlk.sVizei(r4, r7)
            if (r2 == 0) goto L0
            goto L89
        L83:
            r8 = move-exception
            goto L87
        L85:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            throw r8     // Catch: java.lang.Throwable -> L83
        L87:
            monitor-exit(r3)
            throw r8
        L89:
            return
        L8a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.Jg4Z0Io9.c1pvtY(int, int):void");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        Lx1jI lx1jIELbhX59K;
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        MY3jR mY3jR = (MY3jR) afGFIASMxPLer;
        VI3TfJlk.d3penA();
        synchronized (VI3TfJlk.ceTXybVl()) {
            lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
            MY3jR mY3jR2 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR, this, lx1jIELbhX59K);
            synchronized (XR9Xco.eszJ2B0a) {
                mY3jR2.q1ORKN(ltl6b3m.MY3jR.aXYSYCVY());
                mY3jR2.uTIfLNK0(mY3jR2.zPJpxWz() + 1);
                mY3jR2.uYRSwDm(mY3jR2.qLLw0g() + 1);
            }
        }
        VI3TfJlk.sVizei(lx1jIELbhX59K, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return eLbhX59K().rjljd6i().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return eLbhX59K().rjljd6i().containsAll(collection);
    }

    public final int dUI84() {
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer)).qLLw0g();
    }

    public final int eImdmIyv(Collection collection, int i10, int i11) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        int size = size();
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd.MY3jR mY3jRBuilder = n1vNRFSdRjljd6i.builder();
            mY3jRBuilder.subList(i10, i11).retainAll(collection);
            ltl6b3m.N1vNRFSd n1vNRFSdBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(n1vNRFSdBuild, n1vNRFSdRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdBuild);
                        z10 = true;
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return size - size();
    }

    public final MY3jR eLbhX59K() {
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (MY3jR) VI3TfJlk.jNLC3lHE((MY3jR) afGFIASMxPLer, this);
    }

    @Override // java.util.List
    public Object get(int i10) {
        return eLbhX59K().rjljd6i().get(i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return eLbhX59K().rjljd6i().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return eLbhX59K().rjljd6i().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    public int ivfTYNl() {
        return eLbhX59K().rjljd6i().size();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return eLbhX59K().rjljd6i().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new PGzD6265(this, 0);
    }

    public Object mTWLV(int i10) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        Object obj = get(i10);
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdPRC4y = n1vNRFSdRjljd6i.pRC4y(i10);
            if (Intrinsics.areEqual(n1vNRFSdPRC4y, n1vNRFSdRjljd6i)) {
                return obj;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdPRC4y);
                        z10 = true;
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return obj;
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public void q1ORKN(AfGFIA afGFIA) {
        afGFIA.dUI84(sMxPLer());
        Intrinsics.checkNotNull(afGFIA, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.njNibPNp = (MY3jR) afGFIA;
    }

    public final boolean qLLw0g(Function1 function1) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        Object objInvoke;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd.MY3jR mY3jRBuilder = n1vNRFSdRjljd6i.builder();
            objInvoke = function1.invoke(mY3jRBuilder);
            ltl6b3m.N1vNRFSd n1vNRFSdBuild = mY3jRBuilder.build();
            if (Intrinsics.areEqual(n1vNRFSdBuild, n1vNRFSdRjljd6i)) {
                break;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdBuild);
                        z10 = true;
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return mTWLV(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdRemoveAll = n1vNRFSdRjljd6i.removeAll(collection);
            z10 = false;
            if (Intrinsics.areEqual(n1vNRFSdRemoveAll, n1vNRFSdRjljd6i)) {
                return false;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdRemoveAll);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        z10 = true;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        return qLLw0g(new RFQ3AA8(collection));
    }

    @Override // androidx.compose.runtime.snapshots.EY5bX
    public AfGFIA sMxPLer() {
        return this.njNibPNp;
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        Object obj2 = get(i10);
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSd = n1vNRFSdRjljd6i.set(i10, obj);
            if (Intrinsics.areEqual(n1vNRFSd, n1vNRFSdRjljd6i)) {
                return obj2;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSd);
                        z10 = true;
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return ivfTYNl();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            CpUzy.eszJ2B0a("fromIndex or toIndex are out of bounds");
        }
        return new RNKsLmd(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public String toString() {
        AfGFIA afGFIASMxPLer = sMxPLer();
        Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer)).rjljd6i() + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdAddAll = n1vNRFSdRjljd6i.addAll(collection);
            z10 = false;
            if (Intrinsics.areEqual(n1vNRFSdAddAll, n1vNRFSdRjljd6i)) {
                return false;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdAddAll);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        z10 = true;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new PGzD6265(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        boolean z10;
        Lx1jI lx1jIELbhX59K;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdRemove = n1vNRFSdRjljd6i.remove(obj);
            z10 = false;
            if (Intrinsics.areEqual(n1vNRFSdRemove, n1vNRFSdRjljd6i)) {
                return false;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdRemove);
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                        z10 = true;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        int iZPJpxWz;
        ltl6b3m.N1vNRFSd n1vNRFSdRjljd6i;
        Lx1jI lx1jIELbhX59K;
        boolean z10;
        do {
            synchronized (XR9Xco.eszJ2B0a) {
                AfGFIA afGFIASMxPLer = sMxPLer();
                Intrinsics.checkNotNull(afGFIASMxPLer, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                MY3jR mY3jR = (MY3jR) VI3TfJlk.fk0tr((MY3jR) afGFIASMxPLer);
                iZPJpxWz = mY3jR.zPJpxWz();
                n1vNRFSdRjljd6i = mY3jR.rjljd6i();
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(n1vNRFSdRjljd6i);
            ltl6b3m.N1vNRFSd n1vNRFSdAdd = n1vNRFSdRjljd6i.add(i10, obj);
            if (Intrinsics.areEqual(n1vNRFSdAdd, n1vNRFSdRjljd6i)) {
                return;
            }
            AfGFIA afGFIASMxPLer2 = sMxPLer();
            Intrinsics.checkNotNull(afGFIASMxPLer2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            MY3jR mY3jR2 = (MY3jR) afGFIASMxPLer2;
            VI3TfJlk.d3penA();
            synchronized (VI3TfJlk.ceTXybVl()) {
                lx1jIELbhX59K = Lx1jI.ivfTYNl.eLbhX59K();
                MY3jR mY3jR3 = (MY3jR) VI3TfJlk.oFBLnx7(mY3jR2, this, lx1jIELbhX59K);
                synchronized (XR9Xco.eszJ2B0a) {
                    if (mY3jR3.zPJpxWz() == iZPJpxWz) {
                        mY3jR3.q1ORKN(n1vNRFSdAdd);
                        z10 = true;
                        mY3jR3.uYRSwDm(mY3jR3.qLLw0g() + 1);
                        mY3jR3.uTIfLNK0(mY3jR3.zPJpxWz() + 1);
                    } else {
                        z10 = false;
                    }
                }
            }
            VI3TfJlk.sVizei(lx1jIELbhX59K, this);
        } while (!z10);
    }
}
