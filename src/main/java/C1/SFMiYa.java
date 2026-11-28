package C1;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class SFMiYa extends AAnYcst {
    public static final Pattern qLLw0g = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final RFQ3AA8 aXYSYCVY;
    public final LNd998w eszJ2B0a;
    public G1.MY3jR ivfTYNl;
    public boolean rjljd6i;
    public K1.MY3jR zDWsfFRp;
    public boolean zPJpxWz;
    public final List eLbhX59K = new ArrayList();
    public boolean osx7Pl0E = false;
    public boolean dUI84 = false;
    public final String oZ7qYn = UUID.randomUUID().toString();

    public SFMiYa(RFQ3AA8 rfq3aa8, LNd998w lNd998w) {
        this.aXYSYCVY = rfq3aa8;
        this.eszJ2B0a = lNd998w;
        rJCQt16(null);
        this.ivfTYNl = (lNd998w.eLbhX59K() == N1vNRFSd.HTML || lNd998w.eLbhX59K() == N1vNRFSd.JAVASCRIPT) ? new G1.AAnYcst(lNd998w.zPJpxWz()) : new G1.RFQ3AA8(lNd998w.osx7Pl0E(), lNd998w.dUI84());
        this.ivfTYNl.c1pvtY();
        E1.RFQ3AA8.ivfTYNl().aXYSYCVY(this);
        this.ivfTYNl.zDWsfFRp(rfq3aa8);
    }

    public static void oZ7qYn(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    public boolean bsO5Vo() {
        return this.aXYSYCVY.aXYSYCVY();
    }

    public boolean c1pvtY() {
        return this.osx7Pl0E;
    }

    public final void dUI84() {
        if (this.rjljd6i) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    public void eImdmIyv() {
        dUI84();
        n84TFkA9().n84TFkA9();
        this.rjljd6i = true;
    }

    @Override // C1.AAnYcst
    public void eLbhX59K() {
        if (this.dUI84) {
            return;
        }
        this.zDWsfFRp.clear();
        eTQUrp();
        this.dUI84 = true;
        n84TFkA9().oyaOvpOs();
        E1.RFQ3AA8.ivfTYNl().zDWsfFRp(this);
        n84TFkA9().yxejkub();
        this.ivfTYNl = null;
    }

    public void eTQUrp() {
        if (this.dUI84) {
            return;
        }
        this.eLbhX59K.clear();
    }

    @Override // C1.AAnYcst
    public void eszJ2B0a(View view, GU39Hcg gU39Hcg, String str) {
        if (this.dUI84) {
            return;
        }
        oZ7qYn(view);
        rjljd6i(str);
        if (q1ORKN(view) == null) {
            this.eLbhX59K.add(new E1.N1vNRFSd(view, gU39Hcg, str));
        }
    }

    @Override // C1.AAnYcst
    public void ivfTYNl(View view) {
        if (this.dUI84) {
            return;
        }
        H1.W7Cnq5.zDWsfFRp(view, "AdView is null");
        if (uYRSwDm() == view) {
            return;
        }
        rJCQt16(view);
        n84TFkA9().eszJ2B0a();
        yxejkub(view);
    }

    public boolean jAM6dcNA() {
        return false;
    }

    public void mK94T() {
        uTIfLNK0();
        n84TFkA9().sMxPLer();
        this.zPJpxWz = true;
    }

    public List mTWLV() {
        return this.eLbhX59K;
    }

    public G1.MY3jR n84TFkA9() {
        return this.ivfTYNl;
    }

    @Override // C1.AAnYcst
    public void osx7Pl0E() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        E1.RFQ3AA8.ivfTYNl().osx7Pl0E(this);
        this.ivfTYNl.aXYSYCVY(E1.GU39Hcg.ivfTYNl().zDWsfFRp());
        this.ivfTYNl.q1ORKN(E1.MY3jR.eszJ2B0a().eLbhX59K());
        this.ivfTYNl.ivfTYNl(this, this.eszJ2B0a);
    }

    public boolean oyaOvpOs() {
        return this.dUI84;
    }

    public final E1.N1vNRFSd q1ORKN(View view) {
        for (E1.N1vNRFSd n1vNRFSd : this.eLbhX59K) {
            if (n1vNRFSd.eLbhX59K().get() == view) {
                return n1vNRFSd;
            }
        }
        return null;
    }

    public void qLLw0g(JSONObject jSONObject) {
        uTIfLNK0();
        n84TFkA9().uTIfLNK0(jSONObject);
        this.zPJpxWz = true;
    }

    public final void rJCQt16(View view) {
        this.zDWsfFRp = new K1.MY3jR(view);
    }

    public final void rjljd6i(String str) {
        if (str != null) {
            if (str.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!qLLw0g.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
    }

    public boolean rtsRj() {
        return this.osx7Pl0E && !this.dUI84;
    }

    public boolean sMxPLer() {
        return this.aXYSYCVY.eLbhX59K();
    }

    public final void uTIfLNK0() {
        if (this.zPJpxWz) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View uYRSwDm() {
        return (View) this.zDWsfFRp.get();
    }

    public final void yxejkub(View view) {
        Collection<SFMiYa> collectionELbhX59K = E1.RFQ3AA8.ivfTYNl().eLbhX59K();
        if (collectionELbhX59K == null || collectionELbhX59K.isEmpty()) {
            return;
        }
        for (SFMiYa sFMiYa : collectionELbhX59K) {
            if (sFMiYa != this && sFMiYa.uYRSwDm() == view) {
                sFMiYa.zDWsfFRp.clear();
            }
        }
    }

    @Override // C1.AAnYcst
    public String zDWsfFRp() {
        return this.oZ7qYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zPJpxWz(List list) {
        if (jAM6dcNA()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                View view = (View) ((K1.MY3jR) it2.next()).get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            throw null;
        }
    }
}
