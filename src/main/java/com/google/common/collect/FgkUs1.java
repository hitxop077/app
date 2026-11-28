package com.google.common.collect;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FgkUs1 {
    public int aXYSYCVY = -1;
    public int eLbhX59K = -1;
    public boolean eszJ2B0a;
    public TEyEX.U080F ivfTYNl;
    public com.google.common.base.XbU7b osx7Pl0E;
    public TEyEX.U080F zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        VALUE
    }

    public int aXYSYCVY() {
        int i10 = this.eLbhX59K;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    public FgkUs1 dUI84(int i10) {
        int i11 = this.aXYSYCVY;
        com.google.common.base.O5Z56VT6.n84TFkA9(i11 == -1, "initial capacity was already set to %s", i11);
        com.google.common.base.O5Z56VT6.zDWsfFRp(i10 >= 0);
        this.aXYSYCVY = i10;
        return this;
    }

    public int eLbhX59K() {
        int i10 = this.aXYSYCVY;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    public FgkUs1 eszJ2B0a(int i10) {
        int i11 = this.eLbhX59K;
        com.google.common.base.O5Z56VT6.n84TFkA9(i11 == -1, "concurrency level was already set to %s", i11);
        com.google.common.base.O5Z56VT6.zDWsfFRp(i10 > 0);
        this.eLbhX59K = i10;
        return this;
    }

    public TEyEX.U080F ivfTYNl() {
        return (TEyEX.U080F) com.google.common.base.Lx1jI.eszJ2B0a(this.zDWsfFRp, TEyEX.U080F.STRONG);
    }

    public FgkUs1 oZ7qYn(com.google.common.base.XbU7b xbU7b) {
        com.google.common.base.XbU7b xbU7b2 = this.osx7Pl0E;
        com.google.common.base.O5Z56VT6.bsO5Vo(xbU7b2 == null, "key equivalence was already set to %s", xbU7b2);
        this.osx7Pl0E = (com.google.common.base.XbU7b) com.google.common.base.O5Z56VT6.uYRSwDm(xbU7b);
        this.eszJ2B0a = true;
        return this;
    }

    public TEyEX.U080F osx7Pl0E() {
        return (TEyEX.U080F) com.google.common.base.Lx1jI.eszJ2B0a(this.ivfTYNl, TEyEX.U080F.STRONG);
    }

    public FgkUs1 q1ORKN() {
        return zPJpxWz(TEyEX.U080F.WEAK);
    }

    public FgkUs1 qLLw0g(TEyEX.U080F u080f) {
        TEyEX.U080F u080f2 = this.ivfTYNl;
        com.google.common.base.O5Z56VT6.bsO5Vo(u080f2 == null, "Value strength was already set to %s", u080f2);
        this.ivfTYNl = (TEyEX.U080F) com.google.common.base.O5Z56VT6.uYRSwDm(u080f);
        if (u080f != TEyEX.U080F.STRONG) {
            this.eszJ2B0a = true;
        }
        return this;
    }

    public ConcurrentMap rjljd6i() {
        return !this.eszJ2B0a ? new ConcurrentHashMap(eLbhX59K(), 0.75f, aXYSYCVY()) : TEyEX.create(this);
    }

    public String toString() {
        com.google.common.base.Lx1jI.AAnYcst aAnYcstAXYSYCVY = com.google.common.base.Lx1jI.aXYSYCVY(this);
        int i10 = this.aXYSYCVY;
        if (i10 != -1) {
            aAnYcstAXYSYCVY.eszJ2B0a("initialCapacity", i10);
        }
        int i11 = this.eLbhX59K;
        if (i11 != -1) {
            aAnYcstAXYSYCVY.eszJ2B0a("concurrencyLevel", i11);
        }
        TEyEX.U080F u080f = this.zDWsfFRp;
        if (u080f != null) {
            aAnYcstAXYSYCVY.aXYSYCVY("keyStrength", com.google.common.base.RFQ3AA8.ivfTYNl(u080f.toString()));
        }
        TEyEX.U080F u080f2 = this.ivfTYNl;
        if (u080f2 != null) {
            aAnYcstAXYSYCVY.aXYSYCVY("valueStrength", com.google.common.base.RFQ3AA8.ivfTYNl(u080f2.toString()));
        }
        if (this.osx7Pl0E != null) {
            aAnYcstAXYSYCVY.oZ7qYn("keyEquivalence");
        }
        return aAnYcstAXYSYCVY.toString();
    }

    public com.google.common.base.XbU7b zDWsfFRp() {
        return (com.google.common.base.XbU7b) com.google.common.base.Lx1jI.eszJ2B0a(this.osx7Pl0E, ivfTYNl().defaultEquivalence());
    }

    public FgkUs1 zPJpxWz(TEyEX.U080F u080f) {
        TEyEX.U080F u080f2 = this.zDWsfFRp;
        com.google.common.base.O5Z56VT6.bsO5Vo(u080f2 == null, "Key strength was already set to %s", u080f2);
        this.zDWsfFRp = (TEyEX.U080F) com.google.common.base.O5Z56VT6.uYRSwDm(u080f);
        if (u080f != TEyEX.U080F.STRONG) {
            this.eszJ2B0a = true;
        }
        return this;
    }
}
