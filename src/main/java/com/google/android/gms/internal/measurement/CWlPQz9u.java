package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CWlPQz9u extends IMpOqqn {
    public CWlPQz9u() {
        this.eszJ2B0a.add(AL02fFI.ADD);
        this.eszJ2B0a.add(AL02fFI.DIVIDE);
        this.eszJ2B0a.add(AL02fFI.MODULUS);
        this.eszJ2B0a.add(AL02fFI.MULTIPLY);
        this.eszJ2B0a.add(AL02fFI.NEGATE);
        this.eszJ2B0a.add(AL02fFI.POST_DECREMENT);
        this.eszJ2B0a.add(AL02fFI.POST_INCREMENT);
        this.eszJ2B0a.add(AL02fFI.PRE_DECREMENT);
        this.eszJ2B0a.add(AL02fFI.PRE_INCREMENT);
        this.eszJ2B0a.add(AL02fFI.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        switch (Kuh1mAB7.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                NkLCk.osx7Pl0E(AL02fFI.ADD, 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                if (!(o5z56vt6AXYSYCVY instanceof VVpVRy) && !(o5z56vt6AXYSYCVY instanceof JmXmcSi) && !(o5z56vt6AXYSYCVY2 instanceof VVpVRy) && !(o5z56vt6AXYSYCVY2 instanceof JmXmcSi)) {
                    return new Lx1jI(Double.valueOf(o5z56vt6AXYSYCVY.eLbhX59K().doubleValue() + o5z56vt6AXYSYCVY2.eLbhX59K().doubleValue()));
                }
                return new JmXmcSi(o5z56vt6AXYSYCVY.zDWsfFRp() + o5z56vt6AXYSYCVY2.zDWsfFRp());
            case 2:
                NkLCk.osx7Pl0E(AL02fFI.DIVIDE, 2, list);
                return new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() / zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()));
            case 3:
                NkLCk.osx7Pl0E(AL02fFI.MODULUS, 2, list);
                return new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() % zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()));
            case 4:
                NkLCk.osx7Pl0E(AL02fFI.MULTIPLY, 2, list);
                return new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() * zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()));
            case 5:
                NkLCk.osx7Pl0E(AL02fFI.NEGATE, 1, list);
                return new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() * (-1.0d)));
            case 6:
            case 7:
                NkLCk.dUI84(str, 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                return o5z56vt6AXYSYCVY3;
            case 8:
            case 9:
                NkLCk.dUI84(str, 1, list);
                return zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
            case 10:
                NkLCk.osx7Pl0E(AL02fFI.SUBTRACT, 2, list);
                return new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue() + new Lx1jI(Double.valueOf(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue() * (-1.0d))).eLbhX59K().doubleValue()));
            default:
                return super.eszJ2B0a(str);
        }
    }
}
