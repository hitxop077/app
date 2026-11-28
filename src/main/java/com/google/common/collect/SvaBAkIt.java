package com.google.common.collect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SvaBAkIt extends GAJbYy {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UhFXwfhx {
        public MY3jR() {
        }

        @Override // java.util.List
        public Object get(int i10) {
            return SvaBAkIt.this.get(i10);
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return SvaBAkIt.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return SvaBAkIt.this.size();
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // com.google.common.collect.Wl27nX2
    public int copyIntoArray(Object[] objArr, int i10) {
        return asList().copyIntoArray(objArr, i10);
    }

    @Override // com.google.common.collect.GAJbYy
    public UhFXwfhx createAsList() {
        return new MY3jR();
    }

    public abstract Object get(int i10);

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return asList().iterator();
    }
}
