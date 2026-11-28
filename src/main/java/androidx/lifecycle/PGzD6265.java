package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 extends VI3TfJlk {
    public static final MY3jR qLLw0g = new MY3jR(null);
    public final boolean aXYSYCVY;
    public boolean dUI84;
    public j8gbpy.MY3jR eLbhX59K;
    public final WeakReference ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public ArrayList rjljd6i;
    public VI3TfJlk.AAnYcst zDWsfFRp;
    public final kotlinx.coroutines.flow.ItX6BnZf zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public XR9Xco aXYSYCVY;
        public VI3TfJlk.AAnYcst eszJ2B0a;

        public AAnYcst(LksRT6 lksRT6, VI3TfJlk.AAnYcst initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.checkNotNull(lksRT6);
            this.aXYSYCVY = GMtmhHQ.osx7Pl0E(lksRT6);
            this.eszJ2B0a = initialState;
        }

        public final VI3TfJlk.AAnYcst aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final void eszJ2B0a(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(event, "event");
            VI3TfJlk.AAnYcst targetState = event.getTargetState();
            this.eszJ2B0a = PGzD6265.qLLw0g.aXYSYCVY(this.eszJ2B0a, targetState);
            XR9Xco xR9Xco = this.aXYSYCVY;
            Intrinsics.checkNotNull(rkdvoZ);
            xR9Xco.onStateChanged(rkdvoZ, event);
            this.eszJ2B0a = targetState;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk.AAnYcst aXYSYCVY(VI3TfJlk.AAnYcst state1, VI3TfJlk.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (aAnYcst == null || aAnYcst.compareTo(state1) >= 0) ? state1 : aAnYcst;
        }

        public final PGzD6265 eszJ2B0a(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new PGzD6265(owner, false, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ PGzD6265(RkdvoZ rkdvoZ, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rkdvoZ, z10);
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public VI3TfJlk.AAnYcst aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void dUI84(String str) {
        if (!this.aXYSYCVY || ItX6BnZf.eszJ2B0a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public void eszJ2B0a(LksRT6 observer) {
        RkdvoZ rkdvoZ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        dUI84("addObserver");
        VI3TfJlk.AAnYcst aAnYcst = this.zDWsfFRp;
        VI3TfJlk.AAnYcst aAnYcst2 = VI3TfJlk.AAnYcst.DESTROYED;
        if (aAnYcst != aAnYcst2) {
            aAnYcst2 = VI3TfJlk.AAnYcst.INITIALIZED;
        }
        AAnYcst aAnYcst3 = new AAnYcst(observer, aAnYcst2);
        if (((AAnYcst) this.eLbhX59K.qLLw0g(observer, aAnYcst3)) == null && (rkdvoZ = (RkdvoZ) this.ivfTYNl.get()) != null) {
            boolean z10 = this.osx7Pl0E != 0 || this.dUI84;
            VI3TfJlk.AAnYcst aAnYcstOsx7Pl0E = osx7Pl0E(observer);
            this.osx7Pl0E++;
            while (aAnYcst3.aXYSYCVY().compareTo(aAnYcstOsx7Pl0E) < 0 && this.eLbhX59K.contains(observer)) {
                uTIfLNK0(aAnYcst3.aXYSYCVY());
                VI3TfJlk.MY3jR mY3jRELbhX59K = VI3TfJlk.MY3jR.Companion.eLbhX59K(aAnYcst3.aXYSYCVY());
                if (mY3jRELbhX59K == null) {
                    throw new IllegalStateException("no event up from " + aAnYcst3.aXYSYCVY());
                }
                aAnYcst3.eszJ2B0a(rkdvoZ, mY3jRELbhX59K);
                q1ORKN();
                aAnYcstOsx7Pl0E = osx7Pl0E(observer);
            }
            if (!z10) {
                yxejkub();
            }
            this.osx7Pl0E--;
        }
    }

    public final void ivfTYNl(RkdvoZ rkdvoZ) {
        Iterator itDescendingIterator = this.eLbhX59K.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.oZ7qYn) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            Intrinsics.checkNotNull(entry);
            LksRT6 lksRT6 = (LksRT6) entry.getKey();
            AAnYcst aAnYcst = (AAnYcst) entry.getValue();
            while (aAnYcst.aXYSYCVY().compareTo(this.zDWsfFRp) > 0 && !this.oZ7qYn && this.eLbhX59K.contains(lksRT6)) {
                VI3TfJlk.MY3jR mY3jREszJ2B0a = VI3TfJlk.MY3jR.Companion.eszJ2B0a(aAnYcst.aXYSYCVY());
                if (mY3jREszJ2B0a == null) {
                    throw new IllegalStateException("no event down from " + aAnYcst.aXYSYCVY());
                }
                uTIfLNK0(mY3jREszJ2B0a.getTargetState());
                aAnYcst.eszJ2B0a(rkdvoZ, mY3jREszJ2B0a);
                q1ORKN();
            }
        }
    }

    public final void oZ7qYn(RkdvoZ rkdvoZ) {
        j8gbpy.AAnYcst.LNd998w lNd998wZDWsfFRp = this.eLbhX59K.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(lNd998wZDWsfFRp, "iteratorWithAdditions(...)");
        while (lNd998wZDWsfFRp.hasNext() && !this.oZ7qYn) {
            Map.Entry entry = (Map.Entry) lNd998wZDWsfFRp.next();
            LksRT6 lksRT6 = (LksRT6) entry.getKey();
            AAnYcst aAnYcst = (AAnYcst) entry.getValue();
            while (aAnYcst.aXYSYCVY().compareTo(this.zDWsfFRp) < 0 && !this.oZ7qYn && this.eLbhX59K.contains(lksRT6)) {
                uTIfLNK0(aAnYcst.aXYSYCVY());
                VI3TfJlk.MY3jR mY3jRELbhX59K = VI3TfJlk.MY3jR.Companion.eLbhX59K(aAnYcst.aXYSYCVY());
                if (mY3jRELbhX59K == null) {
                    throw new IllegalStateException("no event up from " + aAnYcst.aXYSYCVY());
                }
                aAnYcst.eszJ2B0a(rkdvoZ, mY3jRELbhX59K);
                q1ORKN();
            }
        }
    }

    public final VI3TfJlk.AAnYcst osx7Pl0E(LksRT6 lksRT6) {
        AAnYcst aAnYcst;
        Map.Entry entryYxejkub = this.eLbhX59K.yxejkub(lksRT6);
        VI3TfJlk.AAnYcst aAnYcst2 = null;
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = (entryYxejkub == null || (aAnYcst = (AAnYcst) entryYxejkub.getValue()) == null) ? null : aAnYcst.aXYSYCVY();
        if (!this.rjljd6i.isEmpty()) {
            ArrayList arrayList = this.rjljd6i;
            aAnYcst2 = (VI3TfJlk.AAnYcst) arrayList.get(arrayList.size() - 1);
        }
        MY3jR mY3jR = qLLw0g;
        return mY3jR.aXYSYCVY(mY3jR.aXYSYCVY(this.zDWsfFRp, aAnYcstAXYSYCVY), aAnYcst2);
    }

    public final void q1ORKN() {
        ArrayList arrayList = this.rjljd6i;
        arrayList.remove(arrayList.size() - 1);
    }

    public final void qLLw0g(VI3TfJlk.AAnYcst aAnYcst) {
        if (this.zDWsfFRp == aAnYcst) {
            return;
        }
        AliKj1I.eszJ2B0a((RkdvoZ) this.ivfTYNl.get(), this.zDWsfFRp, aAnYcst);
        this.zDWsfFRp = aAnYcst;
        if (this.dUI84 || this.osx7Pl0E != 0) {
            this.oZ7qYn = true;
            return;
        }
        this.dUI84 = true;
        yxejkub();
        this.dUI84 = false;
        if (this.zDWsfFRp == VI3TfJlk.AAnYcst.DESTROYED) {
            this.eLbhX59K = new j8gbpy.MY3jR();
        }
    }

    public void rjljd6i(VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dUI84("handleLifecycleEvent");
        qLLw0g(event.getTargetState());
    }

    public final void uTIfLNK0(VI3TfJlk.AAnYcst aAnYcst) {
        this.rjljd6i.add(aAnYcst);
    }

    public void uYRSwDm(VI3TfJlk.AAnYcst state) {
        Intrinsics.checkNotNullParameter(state, "state");
        dUI84("setCurrentState");
        qLLw0g(state);
    }

    public final void yxejkub() {
        RkdvoZ rkdvoZ = (RkdvoZ) this.ivfTYNl.get();
        if (rkdvoZ == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!zPJpxWz()) {
            this.oZ7qYn = false;
            VI3TfJlk.AAnYcst aAnYcst = this.zDWsfFRp;
            Map.Entry entryAXYSYCVY = this.eLbhX59K.aXYSYCVY();
            Intrinsics.checkNotNull(entryAXYSYCVY);
            if (aAnYcst.compareTo(((AAnYcst) entryAXYSYCVY.getValue()).aXYSYCVY()) < 0) {
                ivfTYNl(rkdvoZ);
            }
            Map.Entry entryIvfTYNl = this.eLbhX59K.ivfTYNl();
            if (!this.oZ7qYn && entryIvfTYNl != null && this.zDWsfFRp.compareTo(((AAnYcst) entryIvfTYNl.getValue()).aXYSYCVY()) > 0) {
                oZ7qYn(rkdvoZ);
            }
        }
        this.oZ7qYn = false;
        this.zPJpxWz.setValue(aXYSYCVY());
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public void zDWsfFRp(LksRT6 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        dUI84("removeObserver");
        this.eLbhX59K.q1ORKN(observer);
    }

    public final boolean zPJpxWz() {
        if (this.eLbhX59K.size() == 0) {
            return true;
        }
        Map.Entry entryAXYSYCVY = this.eLbhX59K.aXYSYCVY();
        Intrinsics.checkNotNull(entryAXYSYCVY);
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = ((AAnYcst) entryAXYSYCVY.getValue()).aXYSYCVY();
        Map.Entry entryIvfTYNl = this.eLbhX59K.ivfTYNl();
        Intrinsics.checkNotNull(entryIvfTYNl);
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY2 = ((AAnYcst) entryIvfTYNl.getValue()).aXYSYCVY();
        return aAnYcstAXYSYCVY == aAnYcstAXYSYCVY2 && this.zDWsfFRp == aAnYcstAXYSYCVY2;
    }

    public PGzD6265(RkdvoZ rkdvoZ, boolean z10) {
        this.aXYSYCVY = z10;
        this.eLbhX59K = new j8gbpy.MY3jR();
        VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.INITIALIZED;
        this.zDWsfFRp = aAnYcst;
        this.rjljd6i = new ArrayList();
        this.ivfTYNl = new WeakReference(rkdvoZ);
        this.zPJpxWz = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(aAnYcst);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PGzD6265(RkdvoZ provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
