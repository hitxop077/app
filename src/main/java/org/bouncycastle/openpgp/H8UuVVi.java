package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p754yr.AfGFIA;
import p754yr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi extends GU39Hcg implements Iterable {
    public List njNibPNp = new ArrayList();
    public List vo5p9AUA = new ArrayList();

    public H8UuVVi(InputStream inputStream, Es.MY3jR mY3jR) throws IOException {
        List list;
        Object nUIvmoc;
        p754yr.RFQ3AA8 rfq3aa8IvfTYNl = GU39Hcg.ivfTYNl(inputStream);
        int iEszJ2B0a = rfq3aa8IvfTYNl.eszJ2B0a();
        if (iEszJ2B0a != 5 && iEszJ2B0a != 7) {
            throw new IOException("secret key ring doesn't start with secret key tag: tag 0x" + Integer.toHexString(iEszJ2B0a));
        }
        p754yr.Qq2TyU2J qq2TyU2J = (p754yr.Qq2TyU2J) rfq3aa8IvfTYNl.dUI84();
        while (rfq3aa8IvfTYNl.eszJ2B0a() == 61) {
            rfq3aa8IvfTYNl.dUI84();
        }
        YcaGN ycaGNAXYSYCVY = GU39Hcg.aXYSYCVY(rfq3aa8IvfTYNl);
        List listELbhX59K = GU39Hcg.eLbhX59K(rfq3aa8IvfTYNl);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        GU39Hcg.zDWsfFRp(rfq3aa8IvfTYNl, arrayList, arrayList2, arrayList3);
        this.njNibPNp.add(new XR9Xco(qq2TyU2J, new NUIvmoc(qq2TyU2J.ivfTYNl(), ycaGNAXYSYCVY, listELbhX59K, arrayList, arrayList2, arrayList3, mY3jR)));
        while (true) {
            if (rfq3aa8IvfTYNl.eszJ2B0a() != 7 && rfq3aa8IvfTYNl.eszJ2B0a() != 14) {
                return;
            }
            if (rfq3aa8IvfTYNl.eszJ2B0a() == 7) {
                AfGFIA afGFIA = (AfGFIA) rfq3aa8IvfTYNl.dUI84();
                while (rfq3aa8IvfTYNl.eszJ2B0a() == 61) {
                    rfq3aa8IvfTYNl.dUI84();
                }
                YcaGN ycaGNAXYSYCVY2 = GU39Hcg.aXYSYCVY(rfq3aa8IvfTYNl);
                List listELbhX59K2 = GU39Hcg.eLbhX59K(rfq3aa8IvfTYNl);
                list = this.njNibPNp;
                nUIvmoc = new XR9Xco(afGFIA, new NUIvmoc(afGFIA.ivfTYNl(), ycaGNAXYSYCVY2, listELbhX59K2, mY3jR));
            } else {
                p754yr.ItX6BnZf itX6BnZf = (p754yr.ItX6BnZf) rfq3aa8IvfTYNl.dUI84();
                YcaGN ycaGNAXYSYCVY3 = GU39Hcg.aXYSYCVY(rfq3aa8IvfTYNl);
                List listELbhX59K3 = GU39Hcg.eLbhX59K(rfq3aa8IvfTYNl);
                list = this.vo5p9AUA;
                nUIvmoc = new NUIvmoc(itX6BnZf, ycaGNAXYSYCVY3, listELbhX59K3, mY3jR);
            }
            list.add(nUIvmoc);
        }
    }

    public NUIvmoc dUI84() {
        return ((XR9Xco) this.njNibPNp.get(0)).ivfTYNl();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return q1ORKN();
    }

    public Iterator q1ORKN() {
        return Collections.unmodifiableList(this.njNibPNp).iterator();
    }

    public XR9Xco qLLw0g(long j10) {
        for (int i10 = 0; i10 != this.njNibPNp.size(); i10++) {
            XR9Xco xR9Xco = (XR9Xco) this.njNibPNp.get(i10);
            if (j10 == xR9Xco.zDWsfFRp()) {
                return xR9Xco;
            }
        }
        return null;
    }
}
