package org.bouncycastle.crypto.ec;

import p638us.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class ECPair {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final HicDZW f4106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final HicDZW f4107y;

    public ECPair(HicDZW hicDZW, HicDZW hicDZW2) {
        this.f4106x = hicDZW;
        this.f4107y = hicDZW2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public HicDZW getX() {
        return this.f4106x;
    }

    public HicDZW getY() {
        return this.f4107y;
    }

    public int hashCode() {
        return this.f4106x.hashCode() + (this.f4107y.hashCode() * 37);
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().ivfTYNl(getX()) && eCPair.getY().ivfTYNl(getY());
    }
}
