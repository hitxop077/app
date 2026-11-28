package org.slf4j.event;

import java.util.ArrayList;
import java.util.List;
import ku.XbU7b;
import org.slf4j.helpers.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements LNd998w {
    public List aXYSYCVY;
    public Object[] dUI84;
    public String eLbhX59K;
    public RFQ3AA8 eszJ2B0a;
    public String ivfTYNl;
    public long oZ7qYn;
    public String osx7Pl0E;
    public Throwable rjljd6i;
    public VVpVRy zDWsfFRp;

    public RFQ3AA8 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public void dUI84(String str) {
        this.eLbhX59K = str;
    }

    public VVpVRy eLbhX59K() {
        return this.zDWsfFRp;
    }

    public void eszJ2B0a(XbU7b xbU7b) {
        if (xbU7b == null) {
            return;
        }
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new ArrayList(2);
        }
        this.aXYSYCVY.add(xbU7b);
    }

    public void ivfTYNl(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
    }

    public void oZ7qYn(String str) {
        this.osx7Pl0E = str;
    }

    public void osx7Pl0E(VVpVRy vVpVRy) {
        this.zDWsfFRp = vVpVRy;
    }

    public void qLLw0g(long j10) {
        this.oZ7qYn = j10;
    }

    public void rjljd6i(String str) {
        this.ivfTYNl = str;
    }

    public void zDWsfFRp(Object[] objArr) {
        this.dUI84 = objArr;
    }

    public void zPJpxWz(Throwable th2) {
        this.rjljd6i = th2;
    }
}
