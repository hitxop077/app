package Rt;

import Tm.Ulw.WLAGPlVMjw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public String aXYSYCVY;
    public boolean eszJ2B0a = true;
    public int eLbhX59K = 1;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;
    public int osx7Pl0E = 0;

    public W7Cnq5(String str) {
        qLLw0g(str);
    }

    public static void q1ORKN(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException();
        }
    }

    public static void uTIfLNK0(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException();
        }
    }

    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public void dUI84(boolean z10) {
        eszJ2B0a();
        this.zDWsfFRp = z10;
    }

    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public void eszJ2B0a() {
        if (!this.eszJ2B0a) {
            throw new IllegalStateException();
        }
    }

    public boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public void oZ7qYn(int i10) {
        eszJ2B0a();
        q1ORKN(i10);
        this.eLbhX59K = i10;
    }

    public boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public void qLLw0g(String str) {
        eszJ2B0a();
        str.getClass();
        this.aXYSYCVY = str;
    }

    public void rjljd6i(boolean z10) {
        eszJ2B0a();
        this.ivfTYNl = z10;
    }

    public String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public void zPJpxWz(int i10) {
        eszJ2B0a();
        uTIfLNK0(i10);
        this.osx7Pl0E = i10;
    }

    public String toString() {
        return "MqttSubscription [mutable=" + this.eszJ2B0a + WLAGPlVMjw.rBwtEk + this.aXYSYCVY + ", qos=" + this.eLbhX59K + ", noLocal=" + this.zDWsfFRp + ", retainAsPublished=" + this.ivfTYNl + ", retainHandling=" + this.osx7Pl0E + "]";
    }

    public W7Cnq5(String str, int i10) {
        qLLw0g(str);
        oZ7qYn(i10);
    }
}
