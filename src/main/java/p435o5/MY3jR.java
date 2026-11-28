package p435o5;

import android.content.Context;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p128e5.LNd998w;
import p220h5.RFQ3AA8;
import p312k5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public p220h5.MY3jR aXYSYCVY;
    public Context eLbhX59K;
    public LNd998w eszJ2B0a;
    public Map zDWsfFRp;

    public MY3jR(Context context, LNd998w lNd998w, p220h5.MY3jR mY3jR, Map map) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = context;
        this.zDWsfFRp = map;
    }

    public final boolean aXYSYCVY(AAnYcst aAnYcst, List list, String str) throws p404n5.MY3jR {
        RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(aAnYcst, str);
        if (rfq3aa8ELbhX59K == null || !rfq3aa8ELbhX59K.eszJ2B0a()) {
            if (rfq3aa8ELbhX59K == null || (!rfq3aa8ELbhX59K.eLbhX59K() && rfq3aa8ELbhX59K.aXYSYCVY())) {
                throw new p404n5.MY3jR();
            }
            if (!rfq3aa8ELbhX59K.eLbhX59K()) {
                return false;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(Long.valueOf(((p343l5.MY3jR) list.get(i10)).dUI84()));
        }
        this.eszJ2B0a.eszJ2B0a(arrayList);
        return true;
    }

    public final RFQ3AA8 eLbhX59K(AAnYcst aAnYcst, String str) throws p404n5.MY3jR {
        try {
            RFQ3AA8 rfq3aa8ELbhX59K = this.eszJ2B0a.eLbhX59K(this.eLbhX59K, aAnYcst, str, this.zDWsfFRp);
            Objects.toString(rfq3aa8ELbhX59K);
            return rfq3aa8ELbhX59K;
        } catch (p039b5.MY3jR e10) {
            throw new p404n5.MY3jR(e10.getMessage());
        } catch (MalformedURLException e11) {
            throw new p404n5.MY3jR(e11.getMessage());
        }
    }

    public boolean eszJ2B0a(boolean z10) {
        int iOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        List listAXYSYCVY = this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E);
        if (listAXYSYCVY != null && listAXYSYCVY.size() < iOsx7Pl0E && !z10) {
            return false;
        }
        Objects.toString(listAXYSYCVY);
        while (true) {
            if (listAXYSYCVY == null || listAXYSYCVY.isEmpty()) {
                break;
            }
            try {
                Map mapELbhX59K = p189g5.LNd998w.eLbhX59K(listAXYSYCVY, this.aXYSYCVY, this.eszJ2B0a);
                List list = (List) mapELbhX59K.get(Ac.RFQ3AA8.GTM_POSTPAID_OCL);
                List list2 = (List) mapELbhX59K.get("ppbl");
                AAnYcst aAnYcstZDWsfFRp = p189g5.LNd998w.zDWsfFRp(this.eLbhX59K, list, this.aXYSYCVY);
                AAnYcst aAnYcstZDWsfFRp2 = p189g5.LNd998w.zDWsfFRp(this.eLbhX59K, list2, this.aXYSYCVY);
                list.size();
                Objects.toString(aAnYcstZDWsfFRp);
                Objects.toString(list2);
                Objects.toString(aAnYcstZDWsfFRp2);
                if (aAnYcstZDWsfFRp == null) {
                    throw new p404n5.AAnYcst("Events are invalid");
                }
                if (!(list.size() > 0 ? aXYSYCVY(aAnYcstZDWsfFRp, list, this.aXYSYCVY.q1ORKN()) : true)) {
                    return false;
                }
            } catch (p404n5.AAnYcst e10) {
                e10.getMessage();
            }
            listAXYSYCVY.size();
            listAXYSYCVY = this.eszJ2B0a.aXYSYCVY(iOsx7Pl0E);
        }
        return true;
    }
}
