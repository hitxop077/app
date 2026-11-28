package p189g5;

import Ac.RFQ3AA8;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p312k5.AAnYcst;
import p343l5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static void aXYSYCVY(List list, p128e5.LNd998w lNd998w) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(Long.valueOf(((MY3jR) list.get(i10)).dUI84()));
        }
        arrayList.toString();
        lNd998w.eszJ2B0a(arrayList);
    }

    public static Map eLbhX59K(List list, p220h5.MY3jR mY3jR, p128e5.LNd998w lNd998w) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            MY3jR mY3jR2 = (MY3jR) list.get(i10);
            try {
                mY3jR2.zDWsfFRp();
                JsonObject asJsonObject = JsonParser.parseString(mY3jR2.zDWsfFRp()).getAsJsonObject();
                if (mY3jR.uYRSwDm() && asJsonObject.has("verticalName") && mY3jR.ivfTYNl().contains(asJsonObject.get("verticalName").getAsString().toLowerCase())) {
                    arrayList2.add(mY3jR2);
                    arrayList2.toString();
                    aXYSYCVY(arrayList2, lNd998w);
                } else {
                    arrayList.add(mY3jR2);
                    arrayList.toString();
                }
            } catch (Exception e10) {
                arrayList.add(mY3jR2);
                e10.getMessage();
            }
        }
        map.put(RFQ3AA8.GTM_POSTPAID_OCL, arrayList);
        return map;
    }

    public static AAnYcst eszJ2B0a(List list, p220h5.MY3jR mY3jR, p312k5.MY3jR mY3jR2) {
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.aXYSYCVY(mY3jR.zPJpxWz());
        aAnYcst.eLbhX59K(mY3jR2.eszJ2B0a());
        aAnYcst.zDWsfFRp(mY3jR2.aXYSYCVY());
        aAnYcst.osx7Pl0E(mY3jR2.zDWsfFRp());
        aAnYcst.dUI84(mY3jR2.eLbhX59K());
        aAnYcst.oZ7qYn(mY3jR.rjljd6i());
        aAnYcst.eszJ2B0a(mY3jR.oZ7qYn());
        aAnYcst.ivfTYNl(list);
        return aAnYcst;
    }

    public static AAnYcst zDWsfFRp(Context context, List list, p220h5.MY3jR mY3jR) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        p312k5.MY3jR mY3jRELbhX59K = AAnYcst.eLbhX59K(context);
        for (int i10 = 0; i10 < size; i10++) {
            Object objFromJson = new Gson().fromJson(((MY3jR) list.get(i10)).zDWsfFRp(), (Class<Object>) Object.class);
            Objects.toString(objFromJson);
            arrayList.add(objFromJson);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        AAnYcst aAnYcstEszJ2B0a = eszJ2B0a(arrayList, mY3jR, mY3jRELbhX59K);
        Objects.toString(aAnYcstEszJ2B0a);
        return aAnYcstEszJ2B0a;
    }
}
