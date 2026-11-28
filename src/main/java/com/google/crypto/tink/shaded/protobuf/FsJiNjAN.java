package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN implements CuakH3s9 {
    public final VaiTyLF aXYSYCVY;
    public final boolean eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public final NUIvmoc zDWsfFRp;

    public FsJiNjAN(VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, QLaNltKD qLaNltKD) {
        this.aXYSYCVY = vaiTyLF;
        this.eLbhX59K = nUIvmoc.ivfTYNl(qLaNltKD);
        this.zDWsfFRp = nUIvmoc;
        this.eszJ2B0a = qLaNltKD;
    }

    private void q1ORKN(VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, Object obj, TPlO3 tPlO3, Gyx10a gyx10a) throws Throwable {
        VaiTyLF vaiTyLF2;
        Object objOsx7Pl0E = vaiTyLF.osx7Pl0E(obj);
        JmXmcSi jmXmcSiZDWsfFRp = nUIvmoc.zDWsfFRp(obj);
        while (tPlO3.uYRSwDm() != Integer.MAX_VALUE) {
            try {
                vaiTyLF2 = vaiTyLF;
                NUIvmoc nUIvmoc2 = nUIvmoc;
                TPlO3 tPlO4 = tPlO3;
                Gyx10a gyx10a2 = gyx10a;
                try {
                    if (!uYRSwDm(tPlO4, gyx10a2, nUIvmoc2, jmXmcSiZDWsfFRp, vaiTyLF2, objOsx7Pl0E)) {
                        vaiTyLF2.yxejkub(obj, objOsx7Pl0E);
                        return;
                    }
                    tPlO3 = tPlO4;
                    gyx10a = gyx10a2;
                    nUIvmoc = nUIvmoc2;
                    vaiTyLF = vaiTyLF2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    vaiTyLF2.yxejkub(obj, objOsx7Pl0E);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                vaiTyLF2 = vaiTyLF;
            }
        }
        vaiTyLF.yxejkub(obj, objOsx7Pl0E);
    }

    private int qLLw0g(VaiTyLF vaiTyLF, Object obj) {
        return vaiTyLF.rjljd6i(vaiTyLF.dUI84(obj));
    }

    public static FsJiNjAN uTIfLNK0(VaiTyLF vaiTyLF, NUIvmoc nUIvmoc, QLaNltKD qLaNltKD) {
        return new FsJiNjAN(vaiTyLF, nUIvmoc, qLaNltKD);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public boolean aXYSYCVY(Object obj, Object obj2) {
        if (!this.aXYSYCVY.dUI84(obj).equals(this.aXYSYCVY.dUI84(obj2))) {
            return false;
        }
        if (this.eLbhX59K) {
            return this.zDWsfFRp.eLbhX59K(obj).equals(this.zDWsfFRp.eLbhX59K(obj2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public Object dUI84() {
        return this.eszJ2B0a.eLbhX59K().yxejkub();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public int eLbhX59K(Object obj) {
        int iHashCode = this.aXYSYCVY.dUI84(obj).hashCode();
        return this.eLbhX59K ? (iHashCode * 53) + this.zDWsfFRp.eLbhX59K(obj).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void eszJ2B0a(Object obj, Object obj2) {
        D4KLUvX.fk0tr(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            D4KLUvX.jdF33N(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void ivfTYNl(Object obj) {
        this.aXYSYCVY.zPJpxWz(obj);
        this.zDWsfFRp.osx7Pl0E(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void oZ7qYn(Object obj, byte[] bArr, int i10, int i11, N1vNRFSd.MY3jR mY3jR) {
        LksRT6 lksRT6 = (LksRT6) obj;
        if (lksRT6.unknownFields == ROakya.ivfTYNl()) {
            lksRT6.unknownFields = ROakya.q1ORKN();
        }
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public int osx7Pl0E(Object obj) {
        int iQLLw0g = qLLw0g(this.aXYSYCVY, obj);
        return this.eLbhX59K ? iQLLw0g + this.zDWsfFRp.eLbhX59K(obj).aXYSYCVY() : iQLLw0g;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void rjljd6i(Object obj, TPlO3 tPlO3, Gyx10a gyx10a) throws Throwable {
        q1ORKN(this.aXYSYCVY, this.zDWsfFRp, obj, tPlO3, gyx10a);
    }

    public final boolean uYRSwDm(TPlO3 tPlO3, Gyx10a gyx10a, NUIvmoc nUIvmoc, JmXmcSi jmXmcSi, VaiTyLF vaiTyLF, Object obj) throws PGzD6265 {
        int iEszJ2B0a = tPlO3.eszJ2B0a();
        if (iEszJ2B0a != ZIAa4n.eszJ2B0a) {
            if (ZIAa4n.aXYSYCVY(iEszJ2B0a) != 2) {
                return tPlO3.rJCQt16();
            }
            Object objAXYSYCVY = nUIvmoc.aXYSYCVY(gyx10a, this.eszJ2B0a, ZIAa4n.eszJ2B0a(iEszJ2B0a));
            if (objAXYSYCVY == null) {
                return vaiTyLF.uTIfLNK0(obj, tPlO3);
            }
            nUIvmoc.oZ7qYn(tPlO3, objAXYSYCVY, gyx10a, jmXmcSi);
            return true;
        }
        Object objAXYSYCVY2 = null;
        int iZDWsfFRp = 0;
        HicDZW hicDZWOZ7qYn = null;
        while (tPlO3.uYRSwDm() != Integer.MAX_VALUE) {
            int iEszJ2B0a2 = tPlO3.eszJ2B0a();
            if (iEszJ2B0a2 == ZIAa4n.eLbhX59K) {
                iZDWsfFRp = tPlO3.zDWsfFRp();
                objAXYSYCVY2 = nUIvmoc.aXYSYCVY(gyx10a, this.eszJ2B0a, iZDWsfFRp);
            } else if (iEszJ2B0a2 == ZIAa4n.zDWsfFRp) {
                if (objAXYSYCVY2 != null) {
                    nUIvmoc.oZ7qYn(tPlO3, objAXYSYCVY2, gyx10a, jmXmcSi);
                } else {
                    hicDZWOZ7qYn = tPlO3.oZ7qYn();
                }
            } else if (!tPlO3.rJCQt16()) {
                break;
            }
        }
        if (tPlO3.eszJ2B0a() != ZIAa4n.aXYSYCVY) {
            throw PGzD6265.invalidEndTag();
        }
        if (hicDZWOZ7qYn != null) {
            if (objAXYSYCVY2 != null) {
                nUIvmoc.rjljd6i(hicDZWOZ7qYn, objAXYSYCVY2, gyx10a, jmXmcSi);
            } else {
                vaiTyLF.zDWsfFRp(obj, iZDWsfFRp, hicDZWOZ7qYn);
            }
        }
        return true;
    }

    public final void yxejkub(VaiTyLF vaiTyLF, Object obj, FjjWA4N fjjWA4N) {
        vaiTyLF.rtsRj(vaiTyLF.dUI84(obj), fjjWA4N);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public final boolean zDWsfFRp(Object obj) {
        return this.zDWsfFRp.eLbhX59K(obj).ivfTYNl();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.CuakH3s9
    public void zPJpxWz(Object obj, FjjWA4N fjjWA4N) {
        Iterator itOsx7Pl0E = this.zDWsfFRp.eLbhX59K(obj).osx7Pl0E();
        if (itOsx7Pl0E.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) itOsx7Pl0E.next()).getKey());
            throw null;
        }
        yxejkub(this.aXYSYCVY, obj, fjjWA4N);
    }
}
