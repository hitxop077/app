package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends XbU7b implements Serializable {
    private static final long serialVersionUID = 1;
    final XbU7b elementEquivalence;

    public VI3TfJlk(XbU7b xbU7b) {
        this.elementEquivalence = (XbU7b) O5Z56VT6.uYRSwDm(xbU7b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof VI3TfJlk) {
            return this.elementEquivalence.equals(((VI3TfJlk) obj).elementEquivalence);
        }
        return false;
    }

    public int hashCode() {
        return this.elementEquivalence.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.elementEquivalence + ".pairwise()";
    }

    @Override // com.google.common.base.XbU7b
    public boolean doEquivalent(Iterable<Object> iterable, Iterable<Object> iterable2) {
        Iterator<Object> it2 = iterable.iterator();
        Iterator<Object> it3 = iterable2.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            if (!this.elementEquivalence.equivalent(it2.next(), it3.next())) {
                return false;
            }
        }
        return (it2.hasNext() || it3.hasNext()) ? false : true;
    }

    @Override // com.google.common.base.XbU7b
    public int doHash(Iterable<Object> iterable) {
        Iterator<Object> it2 = iterable.iterator();
        int iHash = 78721;
        while (it2.hasNext()) {
            iHash = (iHash * 24943) + this.elementEquivalence.hash(it2.next());
        }
        return iHash;
    }
}
