package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class EY5bX extends AfGFIA {
    private j8gbpy.AAnYcst mSources;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RNKsLmd {
        public int gmzPK = -1;
        public final ZKBAd njNibPNp;
        public final RNKsLmd vo5p9AUA;

        public MY3jR(ZKBAd zKBAd, RNKsLmd rNKsLmd) {
            this.njNibPNp = zKBAd;
            this.vo5p9AUA = rNKsLmd;
        }

        public void aXYSYCVY() {
            this.njNibPNp.removeObserver(this);
        }

        public void eszJ2B0a() {
            this.njNibPNp.observeForever(this);
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object obj) {
            if (this.gmzPK != this.njNibPNp.getVersion()) {
                this.gmzPK = this.njNibPNp.getVersion();
                this.vo5p9AUA.onChanged(obj);
            }
        }
    }

    public EY5bX() {
        this.mSources = new j8gbpy.AAnYcst();
    }

    public <S> void addSource(ZKBAd zKBAd, RNKsLmd rNKsLmd) {
        if (zKBAd == null) {
            throw new NullPointerException("source cannot be null");
        }
        MY3jR mY3jR = new MY3jR(zKBAd, rNKsLmd);
        MY3jR mY3jR2 = (MY3jR) this.mSources.qLLw0g(zKBAd, mY3jR);
        if (mY3jR2 != null && mY3jR2.vo5p9AUA != rNKsLmd) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (mY3jR2 == null && hasActiveObservers()) {
            mY3jR.eszJ2B0a();
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void onActive() {
        Iterator it2 = this.mSources.iterator();
        while (it2.hasNext()) {
            ((MY3jR) ((Map.Entry) it2.next()).getValue()).eszJ2B0a();
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void onInactive() {
        Iterator it2 = this.mSources.iterator();
        while (it2.hasNext()) {
            ((MY3jR) ((Map.Entry) it2.next()).getValue()).aXYSYCVY();
        }
    }

    public <S> void removeSource(ZKBAd zKBAd) {
        MY3jR mY3jR = (MY3jR) this.mSources.q1ORKN(zKBAd);
        if (mY3jR != null) {
            mY3jR.aXYSYCVY();
        }
    }

    public EY5bX(Object obj) {
        super(obj);
        this.mSources = new j8gbpy.AAnYcst();
    }
}
