package fe6rs;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import arfdww15.ROakya;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements AAnYcst {
    public final TPlO3 aXYSYCVY;
    public final VX4rr eLbhX59K;
    public final GMtmhHQ eszJ2B0a;
    public final Handler ivfTYNl = new Handler(Looper.getMainLooper());
    public final EY5bX zDWsfFRp;

    public GU39Hcg(GMtmhHQ gMtmhHQ, TPlO3 tPlO3, VX4rr vX4rr, EY5bX eY5bX) {
        this.eszJ2B0a = gMtmhHQ;
        this.aXYSYCVY = tPlO3;
        this.eLbhX59K = vX4rr;
        this.zDWsfFRp = eY5bX;
    }

    public static List q1ORKN(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Locale) it2.next()).toLanguageTag());
        }
        return arrayList;
    }

    @Override // fe6rs.AAnYcst
    public final Task aXYSYCVY(List list) {
        this.zDWsfFRp.eLbhX59K(list);
        return this.eszJ2B0a.ivfTYNl(list);
    }

    @Override // fe6rs.AAnYcst
    public final boolean dUI84(N1vNRFSd n1vNRFSd, Activity activity, int i10) {
        return rjljd6i(n1vNRFSd, new CuakH3s9(this, activity), i10);
    }

    @Override // fe6rs.AAnYcst
    public final Task eLbhX59K(List list) {
        return this.eszJ2B0a.zDWsfFRp(list);
    }

    @Override // fe6rs.AAnYcst
    public final synchronized void eszJ2B0a(XbU7b xbU7b) {
        this.aXYSYCVY.aXYSYCVY(xbU7b);
    }

    @Override // fe6rs.AAnYcst
    public final Task ivfTYNl() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // fe6rs.AAnYcst
    public final Set oZ7qYn() {
        return this.eLbhX59K.eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    @Override // fe6rs.AAnYcst
    public final Task osx7Pl0E(LNd998w lNd998w) {
        Set setZDWsfFRp;
        ROakya rOakya = new ROakya();
        rOakya.aXYSYCVY(1);
        lNd998w.eszJ2B0a().isEmpty();
        List listEszJ2B0a = lNd998w.eszJ2B0a();
        if (!listEszJ2B0a.isEmpty() && (setZDWsfFRp = this.eLbhX59K.zDWsfFRp()) != null) {
            HashSet hashSet = new HashSet();
            Iterator it2 = listEszJ2B0a.iterator();
            while (it2.hasNext()) {
                hashSet.add(((Locale) it2.next()).getLanguage());
            }
            if (setZDWsfFRp.containsAll(hashSet)) {
                if (this.eLbhX59K.eLbhX59K().containsAll(lNd998w.aXYSYCVY()) && Collections.disjoint(lNd998w.aXYSYCVY(), this.zDWsfFRp.eszJ2B0a())) {
                    this.ivfTYNl.post(new Q5YIo(this, lNd998w));
                    return a4dh7ol.Lx1jI.osx7Pl0E(0);
                }
            }
        } else if (this.eLbhX59K.eLbhX59K().containsAll(lNd998w.aXYSYCVY())) {
            this.ivfTYNl.post(new Q5YIo(this, lNd998w));
            return a4dh7ol.Lx1jI.osx7Pl0E(0);
        }
        this.zDWsfFRp.zDWsfFRp(lNd998w.aXYSYCVY());
        return this.eszJ2B0a.dUI84(lNd998w.aXYSYCVY(), q1ORKN(lNd998w.eszJ2B0a()), rOakya);
    }

    public final boolean rjljd6i(N1vNRFSd n1vNRFSd, uqdv3pcz.MY3jR mY3jR, int i10) {
        if (n1vNRFSd.rjljd6i() != 8 || n1vNRFSd.dUI84() == null) {
            return false;
        }
        mY3jR.eszJ2B0a(n1vNRFSd.dUI84().getIntentSender(), i10, null, 0, 0, 0, null);
        return true;
    }

    @Override // fe6rs.AAnYcst
    public final Task zDWsfFRp(int i10) {
        return this.eszJ2B0a.eLbhX59K(i10);
    }
}
