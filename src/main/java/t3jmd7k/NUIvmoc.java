package t3jmd7k;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc {
    public final U080F aXYSYCVY;
    public boolean dUI84;
    public final AAnYcst eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final ArrayDeque ivfTYNl;
    public final ArrayDeque osx7Pl0E;
    public final CopyOnWriteArraySet zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(Object obj, VVpVRy vVpVRy);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void invoke(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public VVpVRy.AAnYcst aXYSYCVY = new VVpVRy.AAnYcst();
        public boolean eLbhX59K;
        public final Object eszJ2B0a;
        public boolean zDWsfFRp;

        public RFQ3AA8(Object obj) {
            this.eszJ2B0a = obj;
        }

        public void aXYSYCVY(AAnYcst aAnYcst) {
            if (this.zDWsfFRp || !this.eLbhX59K) {
                return;
            }
            VVpVRy vVpVRyIvfTYNl = this.aXYSYCVY.ivfTYNl();
            this.aXYSYCVY = new VVpVRy.AAnYcst();
            this.eLbhX59K = false;
            aAnYcst.eszJ2B0a(this.eszJ2B0a, vVpVRyIvfTYNl);
        }

        public void eLbhX59K(AAnYcst aAnYcst) {
            this.zDWsfFRp = true;
            if (this.eLbhX59K) {
                aAnYcst.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY.ivfTYNl());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || RFQ3AA8.class != obj.getClass()) {
                return false;
            }
            return this.eszJ2B0a.equals(((RFQ3AA8) obj).eszJ2B0a);
        }

        public void eszJ2B0a(int i10, MY3jR mY3jR) {
            if (this.zDWsfFRp) {
                return;
            }
            if (i10 != -1) {
                this.aXYSYCVY.eszJ2B0a(i10);
            }
            this.eLbhX59K = true;
            mY3jR.invoke(this.eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    public NUIvmoc(Looper looper, LNd998w lNd998w, AAnYcst aAnYcst) {
        this(new CopyOnWriteArraySet(), looper, lNd998w, aAnYcst);
    }

    public static /* synthetic */ void eszJ2B0a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, MY3jR mY3jR) {
        Iterator it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).eszJ2B0a(i10, mY3jR);
        }
    }

    public final boolean dUI84(Message message) {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).aXYSYCVY(this.eLbhX59K);
            if (this.aXYSYCVY.eLbhX59K(0)) {
                return true;
            }
        }
        return true;
    }

    public void eLbhX59K(Object obj) {
        if (this.dUI84) {
            return;
        }
        t3jmd7k.MY3jR.ivfTYNl(obj);
        this.zDWsfFRp.add(new RFQ3AA8(obj));
    }

    public NUIvmoc ivfTYNl(Looper looper, AAnYcst aAnYcst) {
        return zDWsfFRp(looper, this.eszJ2B0a, aAnYcst);
    }

    public void oZ7qYn(final int i10, final MY3jR mY3jR) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.zDWsfFRp);
        this.osx7Pl0E.add(new Runnable() { // from class: t3jmd7k.VI3TfJlk
            @Override // java.lang.Runnable
            public final void run() {
                NUIvmoc.eszJ2B0a(copyOnWriteArraySet, i10, mY3jR);
            }
        });
    }

    public void osx7Pl0E() {
        if (this.osx7Pl0E.isEmpty()) {
            return;
        }
        if (!this.aXYSYCVY.eLbhX59K(0)) {
            U080F u080f = this.aXYSYCVY;
            u080f.aXYSYCVY(u080f.eszJ2B0a(0));
        }
        boolean zIsEmpty = this.ivfTYNl.isEmpty();
        this.ivfTYNl.addAll(this.osx7Pl0E);
        this.osx7Pl0E.clear();
        if (zIsEmpty) {
            while (!this.ivfTYNl.isEmpty()) {
                ((Runnable) this.ivfTYNl.peekFirst()).run();
                this.ivfTYNl.removeFirst();
            }
        }
    }

    public void qLLw0g(int i10, MY3jR mY3jR) {
        oZ7qYn(i10, mY3jR);
        osx7Pl0E();
    }

    public void rjljd6i() {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).eLbhX59K(this.eLbhX59K);
        }
        this.zDWsfFRp.clear();
        this.dUI84 = true;
    }

    public NUIvmoc zDWsfFRp(Looper looper, LNd998w lNd998w, AAnYcst aAnYcst) {
        return new NUIvmoc(this.zDWsfFRp, looper, lNd998w, aAnYcst);
    }

    public void zPJpxWz(Object obj) {
        for (RFQ3AA8 rfq3aa8 : this.zDWsfFRp) {
            if (rfq3aa8.eszJ2B0a.equals(obj)) {
                rfq3aa8.eLbhX59K(this.eLbhX59K);
                this.zDWsfFRp.remove(rfq3aa8);
            }
        }
    }

    public NUIvmoc(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, LNd998w lNd998w, AAnYcst aAnYcst) {
        this.eszJ2B0a = lNd998w;
        this.zDWsfFRp = copyOnWriteArraySet;
        this.eLbhX59K = aAnYcst;
        this.ivfTYNl = new ArrayDeque();
        this.osx7Pl0E = new ArrayDeque();
        this.aXYSYCVY = lNd998w.zDWsfFRp(looper, new Handler.Callback() { // from class: t3jmd7k.Gyx10a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.njNibPNp.dUI84(message);
            }
        });
    }
}
