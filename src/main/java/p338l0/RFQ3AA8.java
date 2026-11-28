package p338l0;

import java.util.Iterator;
import java.util.Set;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements HicDZW {
    public final LNd998w aXYSYCVY;
    public final String eszJ2B0a;

    public RFQ3AA8(Set set, LNd998w lNd998w) {
        this.eszJ2B0a = eLbhX59K(set);
        this.aXYSYCVY = lNd998w;
    }

    public static p489q.RFQ3AA8 aXYSYCVY() {
        return p489q.RFQ3AA8.eLbhX59K(HicDZW.class).aXYSYCVY(Gyx10a.yxejkub(XbU7b.class)).osx7Pl0E(new W7Cnq5() { // from class: l0.AAnYcst
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return RFQ3AA8.eszJ2B0a(lNd998w);
            }
        }).zDWsfFRp();
    }

    public static String eLbhX59K(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b = (XbU7b) it2.next();
            sb2.append(xbU7b.aXYSYCVY());
            sb2.append('/');
            sb2.append(xbU7b.eLbhX59K());
            if (it2.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ HicDZW eszJ2B0a(LNd998w lNd998w) {
        return new RFQ3AA8(lNd998w.zDWsfFRp(XbU7b.class), LNd998w.eszJ2B0a());
    }

    @Override // p338l0.HicDZW
    public String getUserAgent() {
        if (this.aXYSYCVY.aXYSYCVY().isEmpty()) {
            return this.eszJ2B0a;
        }
        return this.eszJ2B0a + ' ' + eLbhX59K(this.aXYSYCVY.aXYSYCVY());
    }
}
