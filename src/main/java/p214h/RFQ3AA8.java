package p214h;

import Q.AAnYcst;
import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p306k.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 {
    public final String aXYSYCVY;
    public Integer eLbhX59K = null;
    public final AAnYcst eszJ2B0a;

    public RFQ3AA8(Context context, AAnYcst aAnYcst, String str) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = str;
    }

    public static List eLbhX59K(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(AAnYcst.aXYSYCVY((Map) it2.next()));
        }
        return arrayList;
    }

    public final void aXYSYCVY(List list) {
        ArrayDeque arrayDeque = new ArrayDeque(osx7Pl0E());
        int iRjljd6i = rjljd6i();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            while (arrayDeque.size() >= iRjljd6i) {
                qLLw0g(((MY3jR.RFQ3AA8) arrayDeque.pollFirst()).aXYSYCVY);
            }
            MY3jR.RFQ3AA8 rfq3aa8Osx7Pl0E = aAnYcst.osx7Pl0E(this.aXYSYCVY);
            eszJ2B0a(rfq3aa8Osx7Pl0E);
            arrayDeque.offer(rfq3aa8Osx7Pl0E);
        }
    }

    public final ArrayList dUI84(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            if (!zDWsfFRp(list2, aAnYcst)) {
                arrayList.add(aAnYcst);
            }
        }
        return arrayList;
    }

    public final void eszJ2B0a(MY3jR.RFQ3AA8 rfq3aa8) {
        ((MY3jR) this.eszJ2B0a.get()).eszJ2B0a(rfq3aa8);
    }

    public List ivfTYNl() throws MY3jR {
        yxejkub();
        List listOsx7Pl0E = osx7Pl0E();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listOsx7Pl0E.iterator();
        while (it2.hasNext()) {
            arrayList.add(AAnYcst.eszJ2B0a((MY3jR.RFQ3AA8) it2.next()));
        }
        return arrayList;
    }

    public final ArrayList oZ7qYn(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it2.next();
            if (!zDWsfFRp(list2, aAnYcst)) {
                arrayList.add(aAnYcst.osx7Pl0E(this.aXYSYCVY));
            }
        }
        return arrayList;
    }

    public final List osx7Pl0E() {
        return ((MY3jR) this.eszJ2B0a.get()).osx7Pl0E(this.aXYSYCVY, "");
    }

    public final void q1ORKN(Collection collection) {
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            qLLw0g(((MY3jR.RFQ3AA8) it2.next()).aXYSYCVY);
        }
    }

    public final void qLLw0g(String str) {
        ((MY3jR) this.eszJ2B0a.get()).clearConditionalUserProperty(str, null, null);
    }

    public final int rjljd6i() {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = Integer.valueOf(((MY3jR) this.eszJ2B0a.get()).ivfTYNl(this.aXYSYCVY));
        }
        return this.eLbhX59K.intValue();
    }

    public void uTIfLNK0(List list) throws MY3jR {
        yxejkub();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        uYRSwDm(eLbhX59K(list));
    }

    public final void uYRSwDm(List list) throws MY3jR {
        if (list.isEmpty()) {
            zPJpxWz();
            return;
        }
        List listIvfTYNl = ivfTYNl();
        q1ORKN(oZ7qYn(listIvfTYNl, list));
        aXYSYCVY(dUI84(list, listIvfTYNl));
    }

    public final void yxejkub() throws MY3jR {
        if (this.eszJ2B0a.get() == null) {
            throw new MY3jR("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    public final boolean zDWsfFRp(List list, AAnYcst aAnYcst) {
        String strELbhX59K = aAnYcst.eLbhX59K();
        String strIvfTYNl = aAnYcst.ivfTYNl();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AAnYcst aAnYcst2 = (AAnYcst) it2.next();
            if (aAnYcst2.eLbhX59K().equals(strELbhX59K) && aAnYcst2.ivfTYNl().equals(strIvfTYNl)) {
                return true;
            }
        }
        return false;
    }

    public void zPJpxWz() throws MY3jR {
        yxejkub();
        q1ORKN(osx7Pl0E());
    }
}
