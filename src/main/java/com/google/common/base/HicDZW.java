package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends XbU7b implements Serializable {
    private static final long serialVersionUID = 0;
    private final GU39Hcg function;
    private final XbU7b resultEquivalence;

    public HicDZW(GU39Hcg gU39Hcg, XbU7b xbU7b) {
        this.function = (GU39Hcg) O5Z56VT6.uYRSwDm(gU39Hcg);
        this.resultEquivalence = (XbU7b) O5Z56VT6.uYRSwDm(xbU7b);
    }

    @Override // com.google.common.base.XbU7b
    public boolean doEquivalent(Object obj, Object obj2) {
        return this.resultEquivalence.equivalent(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // com.google.common.base.XbU7b
    public int doHash(Object obj) {
        return this.resultEquivalence.hash(this.function.apply(obj));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            HicDZW hicDZW = (HicDZW) obj;
            if (this.function.equals(hicDZW.function) && this.resultEquivalence.equals(hicDZW.resultEquivalence)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return VVpVRy.aXYSYCVY(this.function, this.resultEquivalence);
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }
}
