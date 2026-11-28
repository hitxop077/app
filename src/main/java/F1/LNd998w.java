package F1;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements MY3jR {
    public final int[] eszJ2B0a = new int[2];

    @Override // F1.MY3jR
    public void aXYSYCVY(View view, JSONObject jSONObject, MY3jR.InterfaceC0041MY3jR interfaceC0041MY3jR, boolean z10, boolean z11) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z10) {
                zDWsfFRp(viewGroup, jSONObject, interfaceC0041MY3jR, z11);
            } else {
                eLbhX59K(viewGroup, jSONObject, interfaceC0041MY3jR, z11);
            }
        }
    }

    public final void eLbhX59K(ViewGroup viewGroup, JSONObject jSONObject, MY3jR.InterfaceC0041MY3jR interfaceC0041MY3jR, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            interfaceC0041MY3jR.eszJ2B0a(viewGroup.getChildAt(i10), this, jSONObject, z10);
        }
    }

    @Override // F1.MY3jR
    public JSONObject eszJ2B0a(View view) {
        if (view == null) {
            return H1.RFQ3AA8.eLbhX59K(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.eszJ2B0a);
        int[] iArr = this.eszJ2B0a;
        return H1.RFQ3AA8.eLbhX59K(iArr[0], iArr[1], width, height);
    }

    public final void zDWsfFRp(ViewGroup viewGroup, JSONObject jSONObject, MY3jR.InterfaceC0041MY3jR interfaceC0041MY3jR, boolean z10) {
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ArrayList arrayList = (ArrayList) map.get(Float.valueOf(childAt.getZ()));
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(Float.valueOf(childAt.getZ()), arrayList);
            }
            arrayList.add(childAt);
        }
        ArrayList arrayList2 = new ArrayList(map.keySet());
        Collections.sort(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((ArrayList) map.get((Float) it2.next())).iterator();
            while (it3.hasNext()) {
                interfaceC0041MY3jR.eszJ2B0a((View) it3.next(), this, jSONObject, z10);
            }
        }
    }
}
