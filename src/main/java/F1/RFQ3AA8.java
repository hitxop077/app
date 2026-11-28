package F1;

import C1.SFMiYa;
import H1.GU39Hcg;
import H1.N1vNRFSd;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements MY3jR {
    public final MY3jR eszJ2B0a;

    public RFQ3AA8(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // F1.MY3jR
    public void aXYSYCVY(View view, JSONObject jSONObject, MY3jR.InterfaceC0041MY3jR interfaceC0041MY3jR, boolean z10, boolean z11) {
        Iterator it2 = eLbhX59K().iterator();
        while (it2.hasNext()) {
            interfaceC0041MY3jR.eszJ2B0a((View) it2.next(), this.eszJ2B0a, jSONObject, z11);
        }
    }

    public ArrayList eLbhX59K() {
        View rootView;
        ArrayList arrayList = new ArrayList();
        E1.RFQ3AA8 rfq3aa8IvfTYNl = E1.RFQ3AA8.ivfTYNl();
        if (rfq3aa8IvfTYNl != null) {
            Collection collectionEszJ2B0a = rfq3aa8IvfTYNl.eszJ2B0a();
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionEszJ2B0a.size() * 2) + 3);
            Iterator it2 = collectionEszJ2B0a.iterator();
            while (it2.hasNext()) {
                View viewUYRSwDm = ((SFMiYa) it2.next()).uYRSwDm();
                if (viewUYRSwDm != null && GU39Hcg.ivfTYNl(viewUYRSwDm) && (rootView = viewUYRSwDm.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fELbhX59K = GU39Hcg.eLbhX59K(rootView);
                    int size = arrayList.size();
                    while (size > 0 && GU39Hcg.eLbhX59K((View) arrayList.get(size - 1)) > fELbhX59K) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // F1.MY3jR
    public JSONObject eszJ2B0a(View view) {
        JSONObject jSONObjectELbhX59K = H1.RFQ3AA8.eLbhX59K(0, 0, 0, 0);
        H1.RFQ3AA8.ivfTYNl(jSONObjectELbhX59K, N1vNRFSd.eszJ2B0a());
        return jSONObjectELbhX59K;
    }
}
