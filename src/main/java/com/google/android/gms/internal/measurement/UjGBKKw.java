package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw extends IMpOqqn {
    public UjGBKKw() {
        this.eszJ2B0a.add(AL02fFI.FOR_IN);
        this.eszJ2B0a.add(AL02fFI.FOR_IN_CONST);
        this.eszJ2B0a.add(AL02fFI.FOR_IN_LET);
        this.eszJ2B0a.add(AL02fFI.FOR_LET);
        this.eszJ2B0a.add(AL02fFI.FOR_OF);
        this.eszJ2B0a.add(AL02fFI.FOR_OF_CONST);
        this.eszJ2B0a.add(AL02fFI.FOR_OF_LET);
        this.eszJ2B0a.add(AL02fFI.WHILE);
    }

    public static O5Z56VT6 eLbhX59K(QLaNltKD qLaNltKD, O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        return zDWsfFRp(qLaNltKD, o5z56vt6.zzh(), o5z56vt7);
    }

    public static O5Z56VT6 ivfTYNl(QLaNltKD qLaNltKD, O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        if (o5z56vt6 instanceof Iterable) {
            return zDWsfFRp(qLaNltKD, ((Iterable) o5z56vt6).iterator(), o5z56vt7);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static O5Z56VT6 zDWsfFRp(QLaNltKD qLaNltKD, Iterator it2, O5Z56VT6 o5z56vt6) {
        if (it2 != null) {
            while (it2.hasNext()) {
                O5Z56VT6 o5z56vt6EszJ2B0a = qLaNltKD.eszJ2B0a((O5Z56VT6) it2.next()).eszJ2B0a((W7Cnq5) o5z56vt6);
                if (o5z56vt6EszJ2B0a instanceof Bv3FS) {
                    Bv3FS bv3FS = (Bv3FS) o5z56vt6EszJ2B0a;
                    if ("break".equals(bv3FS.dUI84())) {
                        return O5Z56VT6.mTWLV;
                    }
                    if ("return".equals(bv3FS.dUI84())) {
                        return bv3FS;
                    }
                }
            }
        }
        return O5Z56VT6.mTWLV;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:88:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Bv3FS bv3FS;
        switch (O0DWnU.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                NkLCk.osx7Pl0E(AL02fFI.FOR_IN, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return eLbhX59K(new BgOcqi(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 2:
                NkLCk.osx7Pl0E(AL02fFI.FOR_IN_CONST, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return eLbhX59K(new UvR31Td(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 3:
                NkLCk.osx7Pl0E(AL02fFI.FOR_IN_LET, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return eLbhX59K(new YcaGN(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 4:
                NkLCk.osx7Pl0E(AL02fFI.FOR_LET, 4, list);
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (!(o5z56vt6AXYSYCVY instanceof W7Cnq5)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) o5z56vt6AXYSYCVY;
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) list.get(1);
                O5Z56VT6 o5z56vt7 = (O5Z56VT6) list.get(2);
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(3));
                ZSCv5 zSCv5ZDWsfFRp = zSCv5.zDWsfFRp();
                for (int i10 = 0; i10 < w7Cnq5.eImdmIyv(); i10++) {
                    String strZDWsfFRp = w7Cnq5.mTWLV(i10).zDWsfFRp();
                    zSCv5ZDWsfFRp.oZ7qYn(strZDWsfFRp, zSCv5.eLbhX59K(strZDWsfFRp));
                }
                while (zSCv5.aXYSYCVY(o5z56vt6).aXYSYCVY().booleanValue()) {
                    O5Z56VT6 o5z56vt6EszJ2B0a2 = zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY2);
                    if (o5z56vt6EszJ2B0a2 instanceof Bv3FS) {
                        Bv3FS bv3FS2 = (Bv3FS) o5z56vt6EszJ2B0a2;
                        if ("break".equals(bv3FS2.dUI84())) {
                            return O5Z56VT6.mTWLV;
                        }
                        if ("return".equals(bv3FS2.dUI84())) {
                            return bv3FS2;
                        }
                    }
                    ZSCv5 zSCv5ZDWsfFRp2 = zSCv5.zDWsfFRp();
                    for (int i11 = 0; i11 < w7Cnq5.eImdmIyv(); i11++) {
                        String strZDWsfFRp2 = w7Cnq5.mTWLV(i11).zDWsfFRp();
                        zSCv5ZDWsfFRp2.oZ7qYn(strZDWsfFRp2, zSCv5ZDWsfFRp.eLbhX59K(strZDWsfFRp2));
                    }
                    zSCv5ZDWsfFRp2.aXYSYCVY(o5z56vt7);
                    zSCv5ZDWsfFRp = zSCv5ZDWsfFRp2;
                }
                return O5Z56VT6.mTWLV;
            case 5:
                NkLCk.osx7Pl0E(AL02fFI.FOR_OF, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return ivfTYNl(new BgOcqi(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 6:
                NkLCk.osx7Pl0E(AL02fFI.FOR_OF_CONST, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return ivfTYNl(new UvR31Td(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 7:
                NkLCk.osx7Pl0E(AL02fFI.FOR_OF_LET, 3, list);
                if (!(list.get(0) instanceof JmXmcSi)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return ivfTYNl(new YcaGN(zSCv5, ((O5Z56VT6) list.get(0)).zDWsfFRp()), zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)), zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)));
            case 8:
                NkLCk.osx7Pl0E(AL02fFI.WHILE, 4, list);
                O5Z56VT6 o5z56vt8 = (O5Z56VT6) list.get(0);
                O5Z56VT6 o5z56vt9 = (O5Z56VT6) list.get(1);
                O5Z56VT6 o5z56vt10 = (O5Z56VT6) list.get(2);
                O5Z56VT6 o5z56vt6AXYSYCVY3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(3));
                if (zSCv5.aXYSYCVY(o5z56vt10).aXYSYCVY().booleanValue()) {
                    O5Z56VT6 o5z56vt6EszJ2B0a3 = zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY3);
                    if (o5z56vt6EszJ2B0a3 instanceof Bv3FS) {
                        Bv3FS bv3FS3 = (Bv3FS) o5z56vt6EszJ2B0a3;
                        if (!"break".equals(bv3FS3.dUI84())) {
                            if ("return".equals(bv3FS3.dUI84())) {
                                return bv3FS3;
                            }
                            while (zSCv5.aXYSYCVY(o5z56vt8).aXYSYCVY().booleanValue()) {
                                o5z56vt6EszJ2B0a = zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY3);
                                if (o5z56vt6EszJ2B0a instanceof Bv3FS) {
                                    bv3FS = (Bv3FS) o5z56vt6EszJ2B0a;
                                    if (!"break".equals(bv3FS.dUI84())) {
                                        if ("return".equals(bv3FS.dUI84())) {
                                            return bv3FS;
                                        }
                                    }
                                }
                                zSCv5.aXYSYCVY(o5z56vt9);
                            }
                        }
                    } else {
                        while (zSCv5.aXYSYCVY(o5z56vt8).aXYSYCVY().booleanValue()) {
                            o5z56vt6EszJ2B0a = zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY3);
                            if (o5z56vt6EszJ2B0a instanceof Bv3FS) {
                                bv3FS = (Bv3FS) o5z56vt6EszJ2B0a;
                                if (!"break".equals(bv3FS.dUI84())) {
                                    if ("return".equals(bv3FS.dUI84())) {
                                        return bv3FS;
                                    }
                                }
                            }
                            zSCv5.aXYSYCVY(o5z56vt9);
                        }
                    }
                } else {
                    while (zSCv5.aXYSYCVY(o5z56vt8).aXYSYCVY().booleanValue()) {
                        o5z56vt6EszJ2B0a = zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY3);
                        if (o5z56vt6EszJ2B0a instanceof Bv3FS) {
                            bv3FS = (Bv3FS) o5z56vt6EszJ2B0a;
                            if (!"break".equals(bv3FS.dUI84())) {
                                if ("return".equals(bv3FS.dUI84())) {
                                    return bv3FS;
                                }
                            }
                        }
                        zSCv5.aXYSYCVY(o5z56vt9);
                    }
                }
                return O5Z56VT6.mTWLV;
            default:
                return super.eszJ2B0a(str);
        }
    }
}
