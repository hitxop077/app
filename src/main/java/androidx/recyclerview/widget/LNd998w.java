package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final Executor oZ7qYn = new RFQ3AA8();
    public final androidx.recyclerview.widget.RFQ3AA8 aXYSYCVY;
    public int dUI84;
    public Executor eLbhX59K;
    public final NUIvmoc eszJ2B0a;
    public List ivfTYNl;
    public List osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void eszJ2B0a(List list, List list2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ List vo5p9AUA;
        public final /* synthetic */ Runnable zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public final /* synthetic */ JQAVH.N1vNRFSd njNibPNp;

            public AAnYcst(JQAVH.N1vNRFSd n1vNRFSd) {
                this.njNibPNp = n1vNRFSd;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR mY3jR = MY3jR.this;
                LNd998w lNd998w = LNd998w.this;
                if (lNd998w.dUI84 == mY3jR.gmzPK) {
                    lNd998w.eLbhX59K(mY3jR.vo5p9AUA, this.njNibPNp, mY3jR.zYD7SXW6);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0682MY3jR extends JQAVH.AAnYcst {
            public C0682MY3jR() {
            }

            @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = MY3jR.this.njNibPNp.get(i10);
                Object obj2 = MY3jR.this.vo5p9AUA.get(i11);
                if (obj != null && obj2 != null) {
                    return LNd998w.this.aXYSYCVY.aXYSYCVY().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = MY3jR.this.njNibPNp.get(i10);
                Object obj2 = MY3jR.this.vo5p9AUA.get(i11);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return LNd998w.this.aXYSYCVY.aXYSYCVY().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
            public Object getChangePayload(int i10, int i11) {
                Object obj = MY3jR.this.njNibPNp.get(i10);
                Object obj2 = MY3jR.this.vo5p9AUA.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return LNd998w.this.aXYSYCVY.aXYSYCVY().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
            public int getNewListSize() {
                return MY3jR.this.vo5p9AUA.size();
            }

            @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
            public int getOldListSize() {
                return MY3jR.this.njNibPNp.size();
            }
        }

        public MY3jR(List list, List list2, int i10, Runnable runnable) {
            this.njNibPNp = list;
            this.vo5p9AUA = list2;
            this.gmzPK = i10;
            this.zYD7SXW6 = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            LNd998w.this.eLbhX59K.execute(new AAnYcst(JQAVH.aXYSYCVY(new C0682MY3jR())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Executor {
        public final Handler njNibPNp = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.njNibPNp.post(runnable);
        }
    }

    public LNd998w(RecyclerView.GU39Hcg gU39Hcg, JQAVH.XbU7b xbU7b) {
        this(new androidx.recyclerview.widget.AAnYcst(gU39Hcg), new androidx.recyclerview.widget.RFQ3AA8.MY3jR(xbU7b).eszJ2B0a());
    }

    public List aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public void eLbhX59K(List list, JQAVH.N1vNRFSd n1vNRFSd, Runnable runnable) {
        List list2 = this.osx7Pl0E;
        this.ivfTYNl = list;
        this.osx7Pl0E = Collections.unmodifiableList(list);
        n1vNRFSd.eLbhX59K(this.eszJ2B0a);
        zDWsfFRp(list2, runnable);
    }

    public void eszJ2B0a(AAnYcst aAnYcst) {
        this.zDWsfFRp.add(aAnYcst);
    }

    public void ivfTYNl(List list) {
        osx7Pl0E(list, null);
    }

    public void osx7Pl0E(List list, Runnable runnable) {
        int i10 = this.dUI84 + 1;
        this.dUI84 = i10;
        List list2 = this.ivfTYNl;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.osx7Pl0E;
        if (list == null) {
            int size = list2.size();
            this.ivfTYNl = null;
            this.osx7Pl0E = Collections.EMPTY_LIST;
            this.eszJ2B0a.aXYSYCVY(0, size);
            zDWsfFRp(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.aXYSYCVY.eszJ2B0a().execute(new MY3jR(list2, list, i10, runnable));
            return;
        }
        this.ivfTYNl = list;
        this.osx7Pl0E = Collections.unmodifiableList(list);
        this.eszJ2B0a.eszJ2B0a(0, list.size());
        zDWsfFRp(list3, runnable);
    }

    public final void zDWsfFRp(List list, Runnable runnable) {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).eszJ2B0a(list, this.osx7Pl0E);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public LNd998w(NUIvmoc nUIvmoc, androidx.recyclerview.widget.RFQ3AA8 rfq3aa8) {
        this.zDWsfFRp = new CopyOnWriteArrayList();
        this.osx7Pl0E = Collections.EMPTY_LIST;
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = rfq3aa8;
        if (rfq3aa8.eLbhX59K() != null) {
            this.eLbhX59K = rfq3aa8.eLbhX59K();
        } else {
            this.eLbhX59K = oZ7qYn;
        }
    }
}
