package Xb;

import Yb.ItemTable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p550s0.AAnYcst;
import p550s0.N1vNRFSd;
import p550s0.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final C0233MY3jR eLbhX59K = new C0233MY3jR(null);
    public static volatile MY3jR zDWsfFRp;
    public AAnYcst.N1vNRFSd aXYSYCVY;
    public AAnYcst.N1vNRFSd eszJ2B0a;

    /* JADX INFO: renamed from: Xb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0233MY3jR {
        public /* synthetic */ C0233MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY() {
            return MY3jR.zDWsfFRp;
        }

        public final void eLbhX59K(MY3jR mY3jR) {
            MY3jR.zDWsfFRp = mY3jR;
        }

        public final MY3jR eszJ2B0a() {
            if (aXYSYCVY() == null) {
                synchronized (this) {
                    try {
                        C0233MY3jR c0233MY3jR = MY3jR.eLbhX59K;
                        if (c0233MY3jR.aXYSYCVY() == null) {
                            c0233MY3jR.eLbhX59K(new MY3jR(null));
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            MY3jR mY3jRAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(mY3jRAXYSYCVY);
            return mY3jRAXYSYCVY;
        }

        public C0233MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final List dUI84() {
        AAnYcst.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd != null) {
            n1vNRFSd.aXYSYCVY();
        }
        AAnYcst.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
        List listEszJ2B0a = n1vNRFSd2 != null ? p015ac.MY3jR.eszJ2B0a.eszJ2B0a(n1vNRFSd2) : null;
        return listEszJ2B0a == null ? CollectionsKt.emptyList() : listEszJ2B0a;
    }

    public final void eLbhX59K() {
        this.aXYSYCVY = null;
    }

    public final N1vNRFSd ivfTYNl(Map map) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new p550s0.MY3jR(), 3);
        int iZPJpxWz = rfq3aa8.zPJpxWz();
        for (Map.Entry entry : map.entrySet()) {
            rfq3aa8.rjljd6i((String) entry.getKey(), (String) entry.getValue());
        }
        rfq3aa8.ivfTYNl(null, iZPJpxWz);
        rfq3aa8.osx7Pl0E();
        N1vNRFSd n1vNRFSdDUI84 = rfq3aa8.dUI84();
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdDUI84, "getBuffer(...)");
        return n1vNRFSdDUI84;
    }

    public final String oZ7qYn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strOsx7Pl0E = osx7Pl0E(this.aXYSYCVY, key);
        return strOsx7Pl0E == null ? osx7Pl0E(this.eszJ2B0a, key) : strOsx7Pl0E;
    }

    public final String osx7Pl0E(AAnYcst.N1vNRFSd n1vNRFSd, String str) {
        AAnYcst.W7Cnq5 w7Cnq5OZ7qYn;
        if (n1vNRFSd == null || (w7Cnq5OZ7qYn = n1vNRFSd.oZ7qYn(str)) == null || w7Cnq5OZ7qYn.yxejkub()) {
            return null;
        }
        return w7Cnq5OZ7qYn.oZ7qYn();
    }

    public final boolean q1ORKN() {
        return this.eszJ2B0a == null;
    }

    public final void qLLw0g(Map keyValues) {
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        if (keyValues.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        AAnYcst.N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd != null) {
            n1vNRFSd.aXYSYCVY();
        }
        AAnYcst.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
        if (n1vNRFSd2 != null) {
            AAnYcst.LNd998w lNd998wRjljd6i = n1vNRFSd2.rjljd6i();
            AAnYcst.Lx1jI lx1jIZPJpxWz = n1vNRFSd2.zPJpxWz();
            int iAXYSYCVY = n1vNRFSd2.aXYSYCVY();
            if (iAXYSYCVY >= 0) {
                int i10 = 0;
                while (true) {
                    map.put(lNd998wRjljd6i.eszJ2B0a(i10).toString(), lx1jIZPJpxWz.zDWsfFRp(i10).oZ7qYn());
                    if (i10 == iAXYSYCVY) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        map.putAll(keyValues);
        this.aXYSYCVY = AAnYcst.dUI84(ivfTYNl(map)).dUI84();
        keyValues.size();
        AAnYcst.N1vNRFSd n1vNRFSd3 = this.aXYSYCVY;
        if (n1vNRFSd3 != null) {
            n1vNRFSd3.aXYSYCVY();
        }
    }

    public final void rjljd6i(List itemTableList) {
        Intrinsics.checkNotNullParameter(itemTableList, "itemTableList");
        if (this.eszJ2B0a != null || itemTableList.isEmpty()) {
            return;
        }
        this.eszJ2B0a = AAnYcst.dUI84(zDWsfFRp(itemTableList)).dUI84();
    }

    public final N1vNRFSd zDWsfFRp(List list) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new p550s0.MY3jR(), 3);
        int iZPJpxWz = rfq3aa8.zPJpxWz();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ItemTable itemTable = (ItemTable) it2.next();
            rfq3aa8.rjljd6i(itemTable.getKeyValue(), itemTable.getValue());
        }
        rfq3aa8.ivfTYNl(null, iZPJpxWz);
        rfq3aa8.osx7Pl0E();
        N1vNRFSd n1vNRFSdDUI84 = rfq3aa8.dUI84();
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdDUI84, "getBuffer(...)");
        return n1vNRFSdDUI84;
    }

    public final void zPJpxWz(AAnYcst.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public MY3jR() {
    }
}
