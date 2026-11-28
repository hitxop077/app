package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p754yr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r extends GU39Hcg implements Iterable {
    public List njNibPNp = new ArrayList();

    public AXWzg4r(InputStream inputStream, Es.MY3jR mY3jR) throws IOException {
        p754yr.RFQ3AA8 rfq3aa8IvfTYNl = GU39Hcg.ivfTYNl(inputStream);
        int iEszJ2B0a = rfq3aa8IvfTYNl.eszJ2B0a();
        if (iEszJ2B0a != 6 && iEszJ2B0a != 14) {
            throw new IOException("public key ring doesn't start with public key tag: tag 0x" + Integer.toHexString(iEszJ2B0a));
        }
        p754yr.AliKj1I aliKj1IYxejkub = yxejkub(rfq3aa8IvfTYNl);
        YcaGN ycaGNAXYSYCVY = GU39Hcg.aXYSYCVY(rfq3aa8IvfTYNl);
        List listELbhX59K = GU39Hcg.eLbhX59K(rfq3aa8IvfTYNl);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        GU39Hcg.zDWsfFRp(rfq3aa8IvfTYNl, arrayList, arrayList2, arrayList3);
        try {
            this.njNibPNp.add(new NUIvmoc(aliKj1IYxejkub, ycaGNAXYSYCVY, listELbhX59K, arrayList, arrayList2, arrayList3, mY3jR));
            while (rfq3aa8IvfTYNl.eszJ2B0a() == 14) {
                this.njNibPNp.add(mTWLV(rfq3aa8IvfTYNl, mY3jR));
            }
        } catch (XbU7b e10) {
            throw new IOException("processing exception: " + e10.toString());
        }
    }

    public static NUIvmoc mTWLV(p754yr.RFQ3AA8 rfq3aa8, Es.MY3jR mY3jR) {
        return new NUIvmoc(yxejkub(rfq3aa8), GU39Hcg.aXYSYCVY(rfq3aa8), GU39Hcg.eLbhX59K(rfq3aa8), mY3jR);
    }

    public static p754yr.AliKj1I yxejkub(p754yr.RFQ3AA8 rfq3aa8) throws IOException {
        p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
        if (iMpOqqnDUI84 instanceof p754yr.AliKj1I) {
            return (p754yr.AliKj1I) iMpOqqnDUI84;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqnDUI84);
    }

    public NUIvmoc dUI84() {
        return (NUIvmoc) this.njNibPNp.get(0);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return q1ORKN();
    }

    public Iterator q1ORKN() {
        return Collections.unmodifiableList(this.njNibPNp).iterator();
    }

    public NUIvmoc qLLw0g(long j10) {
        for (int i10 = 0; i10 != this.njNibPNp.size(); i10++) {
            NUIvmoc nUIvmoc = (NUIvmoc) this.njNibPNp.get(i10);
            if (j10 == nUIvmoc.aXYSYCVY()) {
                return nUIvmoc;
            }
        }
        return null;
    }
}
