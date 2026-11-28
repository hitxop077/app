package org.bouncycastle.openpgp;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS {
    public p754yr.H8UuVVi eszJ2B0a;

    public Bv3FS(p754yr.RFQ3AA8 rfq3aa8) throws IOException {
        p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
        if (iMpOqqnDUI84 instanceof p754yr.H8UuVVi) {
            this.eszJ2B0a = (p754yr.H8UuVVi) iMpOqqnDUI84;
            return;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqnDUI84);
    }
}
