package tu88843;

import com.facebook.GraphRequest;
import dwu4u.RkdvoZ;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.IMpOqqn;
import ui8rywy.O5Z56VT6;
import y4gxcc7c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);

    public static final synchronized void eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            if (aXYSYCVY.getAndSet(true)) {
                return;
            }
            if (O5Z56VT6.mTWLV()) {
                zDWsfFRp();
            }
            AAnYcst.zDWsfFRp();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final int ivfTYNl(y4gxcc7c.RFQ3AA8 rfq3aa8, y4gxcc7c.RFQ3AA8 o10) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullExpressionValue(o10, "o2");
            return rfq3aa8.aXYSYCVY(o10);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return 0;
        }
    }

    public static final void osx7Pl0E(List validReports, IMpOqqn response) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(validReports, "$validReports");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (response.aXYSYCVY() == null) {
                    JSONObject jSONObjectZDWsfFRp = response.zDWsfFRp();
                    if (Intrinsics.areEqual(jSONObjectZDWsfFRp == null ? null : Boolean.valueOf(jSONObjectZDWsfFRp.getBoolean("success")), Boolean.TRUE)) {
                        Iterator it2 = validReports.iterator();
                        while (it2.hasNext()) {
                            ((y4gxcc7c.RFQ3AA8) it2.next()).eszJ2B0a();
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            if (RkdvoZ.yiLiUsMh()) {
                return;
            }
            File[] fileArrQ1ORKN = Lx1jI.q1ORKN();
            ArrayList arrayList = new ArrayList(fileArrQ1ORKN.length);
            for (File file : fileArrQ1ORKN) {
                arrayList.add(y4gxcc7c.RFQ3AA8.MY3jR.zDWsfFRp(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((y4gxcc7c.RFQ3AA8) obj).osx7Pl0E()) {
                    arrayList2.add(obj);
                }
            }
            final List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: tu88843.RFQ3AA8
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return N1vNRFSd.ivfTYNl((y4gxcc7c.RFQ3AA8) obj2, (y4gxcc7c.RFQ3AA8) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it2 = RangesKt.until(0, Math.min(listSortedWith.size(), 5)).iterator();
            while (it2.hasNext()) {
                jSONArray.put(listSortedWith.get(((IntIterator) it2).nextInt()));
            }
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Lx1jI.rtsRj("anr_reports", jSONArray, new GraphRequest.AAnYcst() { // from class: tu88843.LNd998w
                @Override // com.facebook.GraphRequest.AAnYcst
                public final void eszJ2B0a(IMpOqqn iMpOqqn) {
                    N1vNRFSd.osx7Pl0E(listSortedWith, iMpOqqn);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }
}
