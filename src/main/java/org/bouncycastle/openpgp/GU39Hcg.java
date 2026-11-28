package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import p754yr.CWlPQz9u;
import p754yr.Kuh1mAB7;
import p754yr.RNKsLmd;
import p754yr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg {
    public static YcaGN aXYSYCVY(p754yr.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.eszJ2B0a() == 12) {
            return (YcaGN) rfq3aa8.dUI84();
        }
        return null;
    }

    public static List eLbhX59K(p754yr.RFQ3AA8 rfq3aa8) {
        try {
            ArrayList arrayList = new ArrayList();
            while (rfq3aa8.eszJ2B0a() == 2) {
                arrayList.add(new RkdvoZ((RNKsLmd) rfq3aa8.dUI84(), aXYSYCVY(rfq3aa8)));
            }
            return arrayList;
        } catch (XbU7b e10) {
            throw new IOException("can't create signature object: " + e10.getMessage() + ", cause: " + e10.getUnderlyingException().toString());
        }
    }

    public static p754yr.RFQ3AA8 ivfTYNl(InputStream inputStream) {
        return inputStream instanceof p754yr.RFQ3AA8 ? (p754yr.RFQ3AA8) inputStream : new p754yr.RFQ3AA8(inputStream);
    }

    public static void zDWsfFRp(p754yr.RFQ3AA8 rfq3aa8, List list, List list2, List list3) {
        while (true) {
            if (rfq3aa8.eszJ2B0a() != 13 && rfq3aa8.eszJ2B0a() != 17) {
                return;
            }
            p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
            if (iMpOqqnDUI84 instanceof Kuh1mAB7) {
                list.add((Kuh1mAB7) iMpOqqnDUI84);
            } else {
                list.add(new GMtmhHQ(((CWlPQz9u) iMpOqqnDUI84).aXYSYCVY()));
            }
            list2.add(aXYSYCVY(rfq3aa8));
            list3.add(eLbhX59K(rfq3aa8));
        }
    }
}
