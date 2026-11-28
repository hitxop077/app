package org.bouncycastle.openpgp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p754yr.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements Iterable {
    public List njNibPNp = new ArrayList();
    public p754yr.JmXmcSi vo5p9AUA;

    public N1vNRFSd(p754yr.RFQ3AA8 rfq3aa8) throws IOException {
        List list;
        RFQ3AA8 o5z56vt6;
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (rfq3aa8.eszJ2B0a() != 1 && rfq3aa8.eszJ2B0a() != 3) {
                break;
            } else {
                arrayList.add(rfq3aa8.dUI84());
            }
        }
        p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
        if (!(iMpOqqnDUI84 instanceof p754yr.JmXmcSi)) {
            throw new IOException("unexpected packet in stream: " + iMpOqqnDUI84);
        }
        this.vo5p9AUA = (p754yr.JmXmcSi) iMpOqqnDUI84;
        for (int i10 = 0; i10 != arrayList.size(); i10++) {
            if (arrayList.get(i10) instanceof QLaNltKD) {
                list = this.njNibPNp;
                o5z56vt6 = new VI3TfJlk((QLaNltKD) arrayList.get(i10), this.vo5p9AUA);
            } else {
                list = this.njNibPNp;
                o5z56vt6 = new O5Z56VT6((p754yr.PGzD6265) arrayList.get(i10), this.vo5p9AUA);
            }
            list.add(o5z56vt6);
        }
    }

    public Iterator aXYSYCVY() {
        return this.njNibPNp.iterator();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return aXYSYCVY();
    }

    public int size() {
        return this.njNibPNp.size();
    }
}
