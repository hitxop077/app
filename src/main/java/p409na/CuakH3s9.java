package p409na;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p499qa.H8UuVVi;
import p499qa.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CuakH3s9 {
    public static final void aXYSYCVY(LksRT6 lksRT6, H8UuVVi h8UuVVi) {
        for (String str : h8UuVVi.names()) {
            List listEszJ2B0a = h8UuVVi.eszJ2B0a(str);
            if (listEszJ2B0a == null) {
                listEszJ2B0a = CollectionsKt.emptyList();
            }
            String strUTIfLNK0 = XbU7b.uTIfLNK0(str, false, 1, null);
            List list = listEszJ2B0a;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(XbU7b.yxejkub((String) it2.next()));
            }
            lksRT6.eLbhX59K(strUTIfLNK0, arrayList);
        }
    }

    public static final ZKBAd eLbhX59K(LksRT6 parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        EY5bX eY5bXAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, null);
        eszJ2B0a(eY5bXAXYSYCVY, parameters);
        return eY5bXAXYSYCVY.build();
    }

    public static final void eszJ2B0a(LksRT6 lksRT6, LksRT6 lksRT7) {
        for (String str : lksRT7.names()) {
            List listEszJ2B0a = lksRT7.eszJ2B0a(str);
            if (listEszJ2B0a == null) {
                listEszJ2B0a = CollectionsKt.emptyList();
            }
            String strQLLw0g = XbU7b.qLLw0g(str, 0, 0, false, null, 15, null);
            List list = listEszJ2B0a;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(XbU7b.qLLw0g((String) it2.next(), 0, 0, true, null, 11, null));
            }
            lksRT6.eLbhX59K(strQLLw0g, arrayList);
        }
    }

    public static final EY5bX zDWsfFRp(H8UuVVi parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        EY5bX eY5bXAXYSYCVY = RNKsLmd.aXYSYCVY(0, 1, null);
        aXYSYCVY(eY5bXAXYSYCVY, parameters);
        return eY5bXAXYSYCVY;
    }
}
