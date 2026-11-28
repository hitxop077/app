package cfd8oos;

import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import nuw20tz.BcXKTU;
import nuw20tz.IGmZk;
import nuw20tz.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static GU39Hcg dUI84;
    public static final Object osx7Pl0E = new Object();
    public ctc37xy.MY3jR ivfTYNl;
    public final Object eszJ2B0a = new Object();
    public final Map aXYSYCVY = new HashMap();
    public final Map eLbhX59K = new HashMap();
    public final ArrayDeque zDWsfFRp = new ArrayDeque();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst implements LksRT6 {
        public final GU39Hcg njNibPNp;
        public final RkdvoZ vo5p9AUA;

        public AAnYcst(RkdvoZ rkdvoZ, GU39Hcg gU39Hcg) {
            this.vo5p9AUA = rkdvoZ;
            this.njNibPNp = gU39Hcg;
        }

        public RkdvoZ eszJ2B0a() {
            return this.vo5p9AUA;
        }

        @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
        public void onDestroy(RkdvoZ rkdvoZ) {
            this.njNibPNp.mTWLV(rkdvoZ);
        }

        @I1KGSb0S(VI3TfJlk.MY3jR.ON_START)
        public void onStart(RkdvoZ rkdvoZ) {
            this.njNibPNp.zPJpxWz(rkdvoZ);
        }

        @I1KGSb0S(VI3TfJlk.MY3jR.ON_STOP)
        public void onStop(RkdvoZ rkdvoZ) {
            this.njNibPNp.qLLw0g(rkdvoZ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MY3jR {
        public static MY3jR eszJ2B0a(RkdvoZ rkdvoZ, O5Z56VT6 o5z56vt6) {
            return new cfd8oos.MY3jR(System.identityHashCode(rkdvoZ), o5z56vt6);
        }

        public abstract O5Z56VT6 aXYSYCVY();

        public abstract int eLbhX59K();
    }

    public static GU39Hcg eLbhX59K() {
        GU39Hcg gU39Hcg;
        synchronized (osx7Pl0E) {
            try {
                if (dUI84 == null) {
                    dUI84 = new GU39Hcg();
                }
                gU39Hcg = dUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gU39Hcg;
    }

    public RFQ3AA8 aXYSYCVY(RkdvoZ rkdvoZ, o6e1e5.XbU7b xbU7b) {
        synchronized (this.eszJ2B0a) {
            try {
                wodoxfe.HicDZW.aXYSYCVY(this.aXYSYCVY.get(MY3jR.eszJ2B0a(rkdvoZ, xbU7b.ceTXybVl())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(rkdvoZ, xbU7b);
                if (xbU7b.ydGaB1bU().isEmpty()) {
                    rfq3aa8.sMxPLer();
                }
                if (rkdvoZ.getLifecycle().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
                    return rfq3aa8;
                }
                oZ7qYn(rfq3aa8);
                return rfq3aa8;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean dUI84(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(rkdvoZ);
                if (aAnYcstIvfTYNl == null) {
                    return false;
                }
                Iterator it2 = ((Set) this.eLbhX59K.get(aAnYcstIvfTYNl)).iterator();
                while (it2.hasNext()) {
                    if (!((RFQ3AA8) wodoxfe.HicDZW.dUI84((RFQ3AA8) this.aXYSYCVY.get((MY3jR) it2.next()))).oyaOvpOs().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eszJ2B0a(RFQ3AA8 rfq3aa8, IGmZk iGmZk, ctc37xy.MY3jR mY3jR) {
        synchronized (this.eszJ2B0a) {
            try {
                wodoxfe.HicDZW.eszJ2B0a(!iGmZk.qLLw0g().isEmpty());
                this.ivfTYNl = mY3jR;
                RkdvoZ rkdvoZRtsRj = rfq3aa8.rtsRj();
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(rkdvoZRtsRj);
                if (aAnYcstIvfTYNl == null) {
                    return;
                }
                Set set = (Set) this.eLbhX59K.get(aAnYcstIvfTYNl);
                ctc37xy.MY3jR mY3jR2 = this.ivfTYNl;
                if (mY3jR2 == null || mY3jR2.dUI84() != 2) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        RFQ3AA8 rfq3aa9 = (RFQ3AA8) wodoxfe.HicDZW.dUI84((RFQ3AA8) this.aXYSYCVY.get((MY3jR) it2.next()));
                        if (!rfq3aa9.equals(rfq3aa8) && !rfq3aa9.oyaOvpOs().isEmpty()) {
                            if (rfq3aa9.bsO5Vo() || iGmZk.uTIfLNK0()) {
                                throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                            }
                            rfq3aa9.eImdmIyv();
                        }
                    }
                }
                try {
                    rfq3aa8.mTWLV(iGmZk);
                    if (rkdvoZRtsRj.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
                        zPJpxWz(rkdvoZRtsRj);
                    }
                } catch (o6e1e5.XbU7b.MY3jR e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AAnYcst ivfTYNl(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                for (AAnYcst aAnYcst : this.eLbhX59K.keySet()) {
                    if (rkdvoZ.equals(aAnYcst.eszJ2B0a())) {
                        return aAnYcst;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void mTWLV(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(rkdvoZ);
                if (aAnYcstIvfTYNl == null) {
                    return;
                }
                qLLw0g(rkdvoZ);
                Iterator it2 = ((Set) this.eLbhX59K.get(aAnYcstIvfTYNl)).iterator();
                while (it2.hasNext()) {
                    this.aXYSYCVY.remove((MY3jR) it2.next());
                }
                this.eLbhX59K.remove(aAnYcstIvfTYNl);
                aAnYcstIvfTYNl.eszJ2B0a().getLifecycle().zDWsfFRp(aAnYcstIvfTYNl);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void oZ7qYn(RFQ3AA8 rfq3aa8) {
        synchronized (this.eszJ2B0a) {
            try {
                RkdvoZ rkdvoZRtsRj = rfq3aa8.rtsRj();
                MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(rkdvoZRtsRj, rfq3aa8.rJCQt16().ceTXybVl());
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(rkdvoZRtsRj);
                Set hashSet = aAnYcstIvfTYNl != null ? (Set) this.eLbhX59K.get(aAnYcstIvfTYNl) : new HashSet();
                hashSet.add(mY3jREszJ2B0a);
                this.aXYSYCVY.put(mY3jREszJ2B0a, rfq3aa8);
                if (aAnYcstIvfTYNl == null) {
                    AAnYcst aAnYcst = new AAnYcst(rkdvoZRtsRj, this);
                    this.eLbhX59K.put(aAnYcst, hashSet);
                    rkdvoZRtsRj.getLifecycle().eszJ2B0a(aAnYcst);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Collection osx7Pl0E() {
        Collection collectionUnmodifiableCollection;
        synchronized (this.eszJ2B0a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.aXYSYCVY.values());
        }
        return collectionUnmodifiableCollection;
    }

    public final void q1ORKN(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                AAnYcst aAnYcstIvfTYNl = ivfTYNl(rkdvoZ);
                if (aAnYcstIvfTYNl == null) {
                    return;
                }
                Iterator it2 = ((Set) this.eLbhX59K.get(aAnYcstIvfTYNl)).iterator();
                while (it2.hasNext()) {
                    ((RFQ3AA8) wodoxfe.HicDZW.dUI84((RFQ3AA8) this.aXYSYCVY.get((MY3jR) it2.next()))).sMxPLer();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void qLLw0g(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                this.zDWsfFRp.remove(rkdvoZ);
                q1ORKN(rkdvoZ);
                if (!this.zDWsfFRp.isEmpty()) {
                    rJCQt16((RkdvoZ) this.zDWsfFRp.peek());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rJCQt16(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                Iterator it2 = ((Set) this.eLbhX59K.get(ivfTYNl(rkdvoZ))).iterator();
                while (it2.hasNext()) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get((MY3jR) it2.next());
                    if (!((RFQ3AA8) wodoxfe.HicDZW.dUI84(rfq3aa8)).oyaOvpOs().isEmpty()) {
                        rfq3aa8.mK94T();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rjljd6i(Set set) {
        synchronized (this.eszJ2B0a) {
            if (set == null) {
                try {
                    set = this.aXYSYCVY.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (MY3jR mY3jR : set) {
                if (this.aXYSYCVY.containsKey(mY3jR)) {
                    yxejkub((RFQ3AA8) this.aXYSYCVY.get(mY3jR));
                }
            }
        }
    }

    public void uTIfLNK0(IGmZk iGmZk, Set set) {
        synchronized (this.eszJ2B0a) {
            if (set == null) {
                try {
                    set = this.aXYSYCVY.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (MY3jR mY3jR : set) {
                if (this.aXYSYCVY.containsKey(mY3jR)) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(mY3jR);
                    boolean zIsEmpty = rfq3aa8.oyaOvpOs().isEmpty();
                    rfq3aa8.c1pvtY(iGmZk);
                    if (!zIsEmpty && rfq3aa8.oyaOvpOs().isEmpty()) {
                        qLLw0g(rfq3aa8.rtsRj());
                    }
                } else {
                    BcXKTU.q1ORKN("LifecycleCameraRepository", "Attempt to unbind use cases from an invalid camera.");
                }
            }
        }
    }

    public void uYRSwDm(Set set) {
        synchronized (this.eszJ2B0a) {
            if (set == null) {
                try {
                    set = this.aXYSYCVY.keySet();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get((MY3jR) it2.next());
                if (rfq3aa8 != null) {
                    rfq3aa8.eImdmIyv();
                    qLLw0g(rfq3aa8.rtsRj());
                }
            }
        }
    }

    public final void yxejkub(RFQ3AA8 rfq3aa8) {
        synchronized (this.eszJ2B0a) {
            try {
                RkdvoZ rkdvoZRtsRj = rfq3aa8.rtsRj();
                MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(rkdvoZRtsRj, rfq3aa8.rJCQt16().ceTXybVl());
                this.aXYSYCVY.remove(mY3jREszJ2B0a);
                HashSet hashSet = new HashSet();
                for (AAnYcst aAnYcst : this.eLbhX59K.keySet()) {
                    if (rkdvoZRtsRj.equals(aAnYcst.eszJ2B0a())) {
                        Set set = (Set) this.eLbhX59K.get(aAnYcst);
                        set.remove(mY3jREszJ2B0a);
                        if (set.isEmpty()) {
                            hashSet.add(aAnYcst.eszJ2B0a());
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    mTWLV((RkdvoZ) it2.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public RFQ3AA8 zDWsfFRp(RkdvoZ rkdvoZ, O5Z56VT6 o5z56vt6) {
        RFQ3AA8 rfq3aa8;
        synchronized (this.eszJ2B0a) {
            rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(MY3jR.eszJ2B0a(rkdvoZ, o5z56vt6));
        }
        return rfq3aa8;
    }

    public void zPJpxWz(RkdvoZ rkdvoZ) {
        synchronized (this.eszJ2B0a) {
            try {
                if (dUI84(rkdvoZ)) {
                    if (this.zDWsfFRp.isEmpty()) {
                        this.zDWsfFRp.push(rkdvoZ);
                    } else {
                        ctc37xy.MY3jR mY3jR = this.ivfTYNl;
                        if (mY3jR == null || mY3jR.dUI84() != 2) {
                            RkdvoZ rkdvoZ2 = (RkdvoZ) this.zDWsfFRp.peek();
                            if (!rkdvoZ.equals(rkdvoZ2)) {
                                q1ORKN(rkdvoZ2);
                                this.zDWsfFRp.remove(rkdvoZ);
                                this.zDWsfFRp.push(rkdvoZ);
                            }
                        }
                    }
                    rJCQt16(rkdvoZ);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
