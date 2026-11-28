package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU {
    public static final YcaGN aXYSYCVY;
    public static final YcaGN eLbhX59K;
    public static final O0DWnU eszJ2B0a;

    static {
        O0DWnU o0DWnU = new O0DWnU();
        eszJ2B0a = o0DWnU;
        aXYSYCVY = new QLaNltKD();
        eLbhX59K = o0DWnU.eLbhX59K();
    }

    public static final String aXYSYCVY(androidx.collection.MY3jR mY3jR, String value) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mY3jR.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add((String) ((Map.Entry) it2.next()).getKey());
        }
        return (String) CollectionsKt.firstOrNull((List) arrayList);
    }

    public static final void eszJ2B0a(Fragment inFragment, Fragment outFragment, boolean z10, androidx.collection.MY3jR sharedElements, boolean z11) {
        Intrinsics.checkNotNullParameter(inFragment, "inFragment");
        Intrinsics.checkNotNullParameter(outFragment, "outFragment");
        Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
        ypmo8tp.ItX6BnZf enterTransitionCallback = z10 ? outFragment.getEnterTransitionCallback() : inFragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList(sharedElements.size());
            Iterator it2 = sharedElements.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add((View) ((Map.Entry) it2.next()).getValue());
            }
            ArrayList arrayList2 = new ArrayList(sharedElements.size());
            Iterator it3 = sharedElements.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it3.next()).getKey());
            }
            if (z11) {
                enterTransitionCallback.dUI84(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.osx7Pl0E(arrayList2, arrayList, null);
            }
        }
    }

    public static final void ivfTYNl(List views, int i10) {
        Intrinsics.checkNotNullParameter(views, "views");
        Iterator it2 = views.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setVisibility(i10);
        }
    }

    public static final boolean osx7Pl0E() {
        return (aXYSYCVY == null && eLbhX59K == null) ? false : true;
    }

    public static final void zDWsfFRp(androidx.collection.MY3jR mY3jR, androidx.collection.MY3jR namedViews) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(namedViews, "namedViews");
        int size = mY3jR.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey((String) mY3jR.uYRSwDm(size))) {
                mY3jR.q1ORKN(size);
            }
        }
    }

    public final YcaGN eLbhX59K() {
        try {
            Intrinsics.checkNotNull(androidx.transition.MY3jR.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (YcaGN) androidx.transition.MY3jR.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
