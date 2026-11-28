package com.google.common.collect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PI2oT3rO extends KeEzd6Yp {
    private final KeEzd6Yp forward;

    public PI2oT3rO(KeEzd6Yp keEzd6Yp) {
        super(TYys0Y.from(keEzd6Yp.comparator()).reverse());
        this.forward = keEzd6Yp;
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object ceiling(Object obj) {
        return this.forward.floor(obj);
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return this.forward.contains(obj);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object floor(Object obj) {
        return this.forward.ceiling(obj);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp headSetImpl(Object obj, boolean z10) {
        return this.forward.tailSet(obj, z10).descendingSet();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object higher(Object obj) {
        return this.forward.lower(obj);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public int indexOf(Object obj) {
        int iIndexOf = this.forward.indexOf(obj);
        return iIndexOf == -1 ? iIndexOf : (size() - 1) - iIndexOf;
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Object lower(Object obj) {
        return this.forward.higher(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.forward.size();
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp subSetImpl(Object obj, boolean z10, Object obj2, boolean z11) {
        return this.forward.subSet(obj2, z11, obj, z10).descendingSet();
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp tailSetImpl(Object obj, boolean z10) {
        return this.forward.headSet(obj, z10).descendingSet();
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Acgsei descendingIterator() {
        return this.forward.iterator();
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public KeEzd6Yp descendingSet() {
        return this.forward;
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return this.forward.descendingIterator();
    }
}
