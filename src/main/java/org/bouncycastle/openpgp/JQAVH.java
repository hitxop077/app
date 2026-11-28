package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH {
    public static final Date aXYSYCVY = new Date(0);
    public p754yr.Jg4Z0Io9 eszJ2B0a;

    public JQAVH(p754yr.RFQ3AA8 rfq3aa8) throws IOException {
        p754yr.IMpOqqn iMpOqqnDUI84 = rfq3aa8.dUI84();
        if (iMpOqqnDUI84 instanceof p754yr.Jg4Z0Io9) {
            this.eszJ2B0a = (p754yr.Jg4Z0Io9) iMpOqqnDUI84;
            return;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqnDUI84);
    }

    public InputStream eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
