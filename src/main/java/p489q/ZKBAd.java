package p489q;

import M.RFQ3AA8;
import Q.AAnYcst;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZKBAd implements LNd998w {
    public final Set aXYSYCVY;
    public final LNd998w dUI84;
    public final Set eLbhX59K;
    public final Set eszJ2B0a;
    public final Set ivfTYNl;
    public final Set osx7Pl0E;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR implements RFQ3AA8 {
        public final RFQ3AA8 aXYSYCVY;
        public final Set eszJ2B0a;

        public MY3jR(Set set, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = set;
            this.aXYSYCVY = rfq3aa8;
        }
    }

    public ZKBAd(RFQ3AA8 rfq3aa8, LNd998w lNd998w) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (Gyx10a gyx10a : rfq3aa8.dUI84()) {
            if (gyx10a.ivfTYNl()) {
                if (gyx10a.dUI84()) {
                    hashSet4.add(gyx10a.eLbhX59K());
                } else {
                    hashSet.add(gyx10a.eLbhX59K());
                }
            } else if (gyx10a.zDWsfFRp()) {
                hashSet3.add(gyx10a.eLbhX59K());
            } else if (gyx10a.dUI84()) {
                hashSet5.add(gyx10a.eLbhX59K());
            } else {
                hashSet2.add(gyx10a.eLbhX59K());
            }
        }
        if (!rfq3aa8.qLLw0g().isEmpty()) {
            hashSet.add(GMtmhHQ.aXYSYCVY(RFQ3AA8.class));
        }
        this.eszJ2B0a = Collections.unmodifiableSet(hashSet);
        this.aXYSYCVY = Collections.unmodifiableSet(hashSet2);
        this.eLbhX59K = Collections.unmodifiableSet(hashSet3);
        this.zDWsfFRp = Collections.unmodifiableSet(hashSet4);
        this.ivfTYNl = Collections.unmodifiableSet(hashSet5);
        this.osx7Pl0E = rfq3aa8.qLLw0g();
        this.dUI84 = lNd998w;
    }

    @Override // p489q.LNd998w
    public Q.MY3jR aXYSYCVY(GMtmhHQ gMtmhHQ) {
        if (this.eLbhX59K.contains(gMtmhHQ)) {
            return this.dUI84.aXYSYCVY(gMtmhHQ);
        }
        throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency Deferred<%s>.", gMtmhHQ));
    }

    @Override // p489q.LNd998w
    public AAnYcst dUI84(Class cls) {
        return oZ7qYn(GMtmhHQ.aXYSYCVY(cls));
    }

    @Override // p489q.LNd998w
    public AAnYcst eLbhX59K(GMtmhHQ gMtmhHQ) {
        if (this.ivfTYNl.contains(gMtmhHQ)) {
            return this.dUI84.eLbhX59K(gMtmhHQ);
        }
        throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", gMtmhHQ));
    }

    @Override // p489q.LNd998w
    public Object eszJ2B0a(Class cls) {
        if (!this.eszJ2B0a.contains(GMtmhHQ.aXYSYCVY(cls))) {
            throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objEszJ2B0a = this.dUI84.eszJ2B0a(cls);
        return !cls.equals(RFQ3AA8.class) ? objEszJ2B0a : new MY3jR(this.osx7Pl0E, (RFQ3AA8) objEszJ2B0a);
    }

    @Override // p489q.LNd998w
    public Object ivfTYNl(GMtmhHQ gMtmhHQ) {
        if (this.eszJ2B0a.contains(gMtmhHQ)) {
            return this.dUI84.ivfTYNl(gMtmhHQ);
        }
        throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency %s.", gMtmhHQ));
    }

    @Override // p489q.LNd998w
    public AAnYcst oZ7qYn(GMtmhHQ gMtmhHQ) {
        if (this.aXYSYCVY.contains(gMtmhHQ)) {
            return this.dUI84.oZ7qYn(gMtmhHQ);
        }
        throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency Provider<%s>.", gMtmhHQ));
    }

    @Override // p489q.LNd998w
    public Set osx7Pl0E(GMtmhHQ gMtmhHQ) {
        if (this.zDWsfFRp.contains(gMtmhHQ)) {
            return this.dUI84.osx7Pl0E(gMtmhHQ);
        }
        throw new O5Z56VT6(String.format("Attempting to request an undeclared dependency Set<%s>.", gMtmhHQ));
    }

    @Override // p489q.LNd998w
    public Q.MY3jR rjljd6i(Class cls) {
        return aXYSYCVY(GMtmhHQ.aXYSYCVY(cls));
    }
}
