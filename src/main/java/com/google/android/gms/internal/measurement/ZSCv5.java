package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZSCv5 {
    public GMtmhHQ aXYSYCVY;
    public final ZSCv5 eszJ2B0a;
    public Map eLbhX59K = new HashMap();
    public Map zDWsfFRp = new HashMap();

    public ZSCv5(ZSCv5 zSCv5, GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = zSCv5;
        this.aXYSYCVY = gMtmhHQ;
    }

    public final O5Z56VT6 aXYSYCVY(O5Z56VT6 o5z56vt6) {
        return this.aXYSYCVY.eszJ2B0a(this, o5z56vt6);
    }

    public final boolean dUI84(String str) {
        ZSCv5 zSCv5 = this;
        while (!zSCv5.eLbhX59K.containsKey(str)) {
            zSCv5 = zSCv5.eszJ2B0a;
            if (zSCv5 == null) {
                return false;
            }
        }
        return true;
    }

    public final O5Z56VT6 eLbhX59K(String str) {
        ZSCv5 zSCv5 = this;
        while (!zSCv5.eLbhX59K.containsKey(str)) {
            zSCv5 = zSCv5.eszJ2B0a;
            if (zSCv5 == null) {
                throw new IllegalArgumentException(String.format("%s is not defined", str));
            }
        }
        return (O5Z56VT6) zSCv5.eLbhX59K.get(str);
    }

    public final O5Z56VT6 eszJ2B0a(W7Cnq5 w7Cnq5) {
        O5Z56VT6 o5z56vt6EszJ2B0a = O5Z56VT6.mTWLV;
        Iterator itCeTXybVl = w7Cnq5.ceTXybVl();
        while (itCeTXybVl.hasNext()) {
            o5z56vt6EszJ2B0a = this.aXYSYCVY.eszJ2B0a(this, w7Cnq5.mTWLV(((Integer) itCeTXybVl.next()).intValue()));
            if (o5z56vt6EszJ2B0a instanceof Bv3FS) {
                break;
            }
        }
        return o5z56vt6EszJ2B0a;
    }

    public final void ivfTYNl(String str, O5Z56VT6 o5z56vt6) {
        if (this.zDWsfFRp.containsKey(str)) {
            return;
        }
        if (o5z56vt6 == null) {
            this.eLbhX59K.remove(str);
        } else {
            this.eLbhX59K.put(str, o5z56vt6);
        }
    }

    public final void oZ7qYn(String str, O5Z56VT6 o5z56vt6) {
        ZSCv5 zSCv5;
        ZSCv5 zSCv6 = this;
        while (!zSCv6.eLbhX59K.containsKey(str) && (zSCv5 = zSCv6.eszJ2B0a) != null && zSCv5.dUI84(str)) {
            zSCv6 = zSCv6.eszJ2B0a;
        }
        if (zSCv6.zDWsfFRp.containsKey(str)) {
            return;
        }
        if (o5z56vt6 == null) {
            zSCv6.eLbhX59K.remove(str);
        } else {
            zSCv6.eLbhX59K.put(str, o5z56vt6);
        }
    }

    public final void osx7Pl0E(String str, O5Z56VT6 o5z56vt6) {
        ivfTYNl(str, o5z56vt6);
        this.zDWsfFRp.put(str, Boolean.TRUE);
    }

    public final ZSCv5 zDWsfFRp() {
        return new ZSCv5(this, this.aXYSYCVY);
    }
}
