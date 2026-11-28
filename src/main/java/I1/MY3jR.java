package I1;

import C1.SFMiYa;
import H1.GU39Hcg;
import H1.XbU7b;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements F1.MY3jR.InterfaceC0041MY3jR {
    public int aXYSYCVY;
    public long oZ7qYn;
    public static MY3jR rjljd6i = new MY3jR();
    public static Handler zPJpxWz = new Handler(Looper.getMainLooper());
    public static Handler qLLw0g = null;
    public static final Runnable q1ORKN = new AAnYcst();
    public static final Runnable uTIfLNK0 = new RFQ3AA8();
    public List eszJ2B0a = new ArrayList();
    public boolean eLbhX59K = false;
    public final List zDWsfFRp = new ArrayList();
    public I1.AAnYcst osx7Pl0E = new I1.AAnYcst();
    public F1.AAnYcst ivfTYNl = new F1.AAnYcst();
    public I1.RFQ3AA8 dUI84 = new I1.RFQ3AA8(new J1.RFQ3AA8());

    public class AAnYcst implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            MY3jR.mTWLV().n84TFkA9();
        }
    }

    /* JADX INFO: renamed from: I1.MY3jR$MY3jR, reason: collision with other inner class name */
    public class RunnableC0076MY3jR implements Runnable {
        public RunnableC0076MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR.this.dUI84.eLbhX59K();
        }
    }

    public class RFQ3AA8 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (MY3jR.qLLw0g != null) {
                MY3jR.qLLw0g.post(MY3jR.q1ORKN);
                MY3jR.qLLw0g.postDelayed(MY3jR.uTIfLNK0, 200L);
            }
        }
    }

    public static MY3jR mTWLV() {
        return rjljd6i;
    }

    public final boolean dUI84(View view, JSONObject jSONObject) {
        I1.AAnYcst.MY3jR mY3jRRjljd6i = this.osx7Pl0E.rjljd6i(view);
        if (mY3jRRjljd6i == null) {
            return false;
        }
        H1.RFQ3AA8.osx7Pl0E(jSONObject, mY3jRRjljd6i);
        return true;
    }

    @Override // F1.MY3jR.InterfaceC0041MY3jR
    public void eszJ2B0a(View view, F1.MY3jR mY3jR, JSONObject jSONObject, boolean z10) {
        LNd998w lNd998wUTIfLNK0;
        MY3jR mY3jR2;
        if (GU39Hcg.zDWsfFRp(view) && (lNd998wUTIfLNK0 = this.osx7Pl0E.uTIfLNK0(view)) != LNd998w.UNDERLYING_VIEW) {
            JSONObject jSONObjectEszJ2B0a = mY3jR.eszJ2B0a(view);
            H1.RFQ3AA8.zPJpxWz(jSONObject, jSONObjectEszJ2B0a);
            if (zPJpxWz(view, jSONObjectEszJ2B0a)) {
                mY3jR2 = this;
            } else {
                boolean z11 = z10 || dUI84(view, jSONObjectEszJ2B0a);
                if (this.eLbhX59K && lNd998wUTIfLNK0 == LNd998w.OBSTRUCTION_VIEW && !z11) {
                    this.zDWsfFRp.add(new K1.MY3jR(view));
                }
                mY3jR2 = this;
                mY3jR2.ivfTYNl(view, mY3jR, jSONObjectEszJ2B0a, lNd998wUTIfLNK0, z11);
            }
            mY3jR2.aXYSYCVY++;
        }
    }

    public final void ivfTYNl(View view, F1.MY3jR mY3jR, JSONObject jSONObject, LNd998w lNd998w, boolean z10) {
        mY3jR.aXYSYCVY(view, jSONObject, this, lNd998w == LNd998w.PARENT_VIEW, z10);
    }

    public final void jAM6dcNA() {
        if (qLLw0g == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            qLLw0g = handler;
            handler.post(q1ORKN);
            qLLw0g.postDelayed(uTIfLNK0, 200L);
        }
    }

    public final void n84TFkA9() {
        uTIfLNK0();
        uYRSwDm();
        q1ORKN();
    }

    public final void osx7Pl0E(String str, View view, JSONObject jSONObject) {
        F1.MY3jR mY3jRAXYSYCVY = this.ivfTYNl.aXYSYCVY();
        String strDUI84 = this.osx7Pl0E.dUI84(str);
        if (strDUI84 != null) {
            JSONObject jSONObjectEszJ2B0a = mY3jRAXYSYCVY.eszJ2B0a(view);
            H1.RFQ3AA8.oZ7qYn(jSONObjectEszJ2B0a, str);
            H1.RFQ3AA8.uYRSwDm(jSONObjectEszJ2B0a, strDUI84);
            H1.RFQ3AA8.zPJpxWz(jSONObject, jSONObjectEszJ2B0a);
        }
    }

    public final void oyaOvpOs() {
        Handler handler = qLLw0g;
        if (handler != null) {
            handler.removeCallbacks(uTIfLNK0);
            qLLw0g = null;
        }
    }

    public final void q1ORKN() {
        zDWsfFRp(XbU7b.aXYSYCVY() - this.oZ7qYn);
    }

    public void rJCQt16() {
        jAM6dcNA();
    }

    public void rtsRj() {
        yxejkub();
        this.eszJ2B0a.clear();
        zPJpxWz.post(new RunnableC0076MY3jR());
    }

    public final void uTIfLNK0() {
        this.aXYSYCVY = 0;
        this.zDWsfFRp.clear();
        this.eLbhX59K = false;
        Iterator it2 = E1.RFQ3AA8.ivfTYNl().eszJ2B0a().iterator();
        while (it2.hasNext()) {
            if (((SFMiYa) it2.next()).jAM6dcNA()) {
                this.eLbhX59K = true;
                break;
            }
        }
        this.oZ7qYn = XbU7b.aXYSYCVY();
    }

    public void uYRSwDm() {
        MY3jR mY3jR;
        this.osx7Pl0E.uYRSwDm();
        long jAXYSYCVY = XbU7b.aXYSYCVY();
        F1.MY3jR mY3jREszJ2B0a = this.ivfTYNl.eszJ2B0a();
        if (this.osx7Pl0E.oZ7qYn().size() > 0) {
            for (String str : this.osx7Pl0E.oZ7qYn()) {
                JSONObject jSONObjectEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a(null);
                osx7Pl0E(str, this.osx7Pl0E.eszJ2B0a(str), jSONObjectEszJ2B0a);
                H1.RFQ3AA8.uTIfLNK0(jSONObjectEszJ2B0a);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.dUI84.aXYSYCVY(jSONObjectEszJ2B0a, hashSet, jAXYSYCVY);
            }
        }
        if (this.osx7Pl0E.zPJpxWz().size() > 0) {
            JSONObject jSONObjectEszJ2B0a2 = mY3jREszJ2B0a.eszJ2B0a(null);
            mY3jR = this;
            mY3jR.ivfTYNl(null, mY3jREszJ2B0a, jSONObjectEszJ2B0a2, LNd998w.PARENT_VIEW, false);
            H1.RFQ3AA8.uTIfLNK0(jSONObjectEszJ2B0a2);
            mY3jR.dUI84.zDWsfFRp(jSONObjectEszJ2B0a2, mY3jR.osx7Pl0E.zPJpxWz(), jAXYSYCVY);
            if (mY3jR.eLbhX59K) {
                Iterator it2 = E1.RFQ3AA8.ivfTYNl().eszJ2B0a().iterator();
                while (it2.hasNext()) {
                    ((SFMiYa) it2.next()).zPJpxWz(mY3jR.zDWsfFRp);
                }
            }
        } else {
            mY3jR = this;
            mY3jR.dUI84.eLbhX59K();
        }
        mY3jR.osx7Pl0E.eLbhX59K();
    }

    public void yxejkub() {
        oyaOvpOs();
    }

    public final void zDWsfFRp(long j10) {
        if (this.eszJ2B0a.size() > 0) {
            Iterator it2 = this.eszJ2B0a.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                TimeUnit.NANOSECONDS.toMillis(j10);
                throw null;
            }
        }
    }

    public final boolean zPJpxWz(View view, JSONObject jSONObject) {
        String strQLLw0g = this.osx7Pl0E.qLLw0g(view);
        if (strQLLw0g == null) {
            return false;
        }
        H1.RFQ3AA8.oZ7qYn(jSONObject, strQLLw0g);
        H1.RFQ3AA8.dUI84(jSONObject, Boolean.valueOf(this.osx7Pl0E.yxejkub(view)));
        this.osx7Pl0E.q1ORKN();
        return true;
    }
}
