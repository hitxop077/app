package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf extends IMpOqqn {
    public ItX6BnZf() {
        this.eszJ2B0a.add(AL02fFI.EQUALS);
        this.eszJ2B0a.add(AL02fFI.GREATER_THAN);
        this.eszJ2B0a.add(AL02fFI.GREATER_THAN_EQUALS);
        this.eszJ2B0a.add(AL02fFI.IDENTITY_EQUALS);
        this.eszJ2B0a.add(AL02fFI.IDENTITY_NOT_EQUALS);
        this.eszJ2B0a.add(AL02fFI.LESS_THAN);
        this.eszJ2B0a.add(AL02fFI.LESS_THAN_EQUALS);
        this.eszJ2B0a.add(AL02fFI.NOT_EQUALS);
    }

    public static boolean eLbhX59K(O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        O5Z56VT6 lx1jI;
        O5Z56VT6 lx1jI2;
        while (!o5z56vt6.getClass().equals(o5z56vt7.getClass())) {
            if (((o5z56vt6 instanceof RkdvoZ) || (o5z56vt6 instanceof Gyx10a)) && ((o5z56vt7 instanceof RkdvoZ) || (o5z56vt7 instanceof Gyx10a))) {
                return true;
            }
            boolean z10 = o5z56vt6 instanceof Lx1jI;
            if (z10 && (o5z56vt7 instanceof JmXmcSi)) {
                lx1jI2 = new Lx1jI(o5z56vt7.eLbhX59K());
            } else {
                boolean z11 = o5z56vt6 instanceof JmXmcSi;
                if (z11 && (o5z56vt7 instanceof Lx1jI)) {
                    lx1jI = new Lx1jI(o5z56vt6.eLbhX59K());
                } else if (o5z56vt6 instanceof GU39Hcg) {
                    lx1jI = new Lx1jI(o5z56vt6.eLbhX59K());
                } else if (o5z56vt7 instanceof GU39Hcg) {
                    lx1jI2 = new Lx1jI(o5z56vt7.eLbhX59K());
                } else if ((z11 || z10) && (o5z56vt7 instanceof VVpVRy)) {
                    lx1jI2 = new JmXmcSi(o5z56vt7.zDWsfFRp());
                } else {
                    if (!(o5z56vt6 instanceof VVpVRy) || (!(o5z56vt7 instanceof JmXmcSi) && !(o5z56vt7 instanceof Lx1jI))) {
                        return false;
                    }
                    lx1jI = new JmXmcSi(o5z56vt6.zDWsfFRp());
                }
                o5z56vt6 = lx1jI;
            }
            o5z56vt7 = lx1jI2;
        }
        if ((o5z56vt6 instanceof RkdvoZ) || (o5z56vt6 instanceof Gyx10a)) {
            return true;
        }
        if (o5z56vt6 instanceof Lx1jI) {
            return (Double.isNaN(o5z56vt6.eLbhX59K().doubleValue()) || Double.isNaN(o5z56vt7.eLbhX59K().doubleValue()) || o5z56vt6.eLbhX59K().doubleValue() != o5z56vt7.eLbhX59K().doubleValue()) ? false : true;
        }
        if (o5z56vt6 instanceof JmXmcSi) {
            return o5z56vt6.zDWsfFRp().equals(o5z56vt7.zDWsfFRp());
        }
        if (o5z56vt6 instanceof GU39Hcg) {
            return o5z56vt6.aXYSYCVY().equals(o5z56vt7.aXYSYCVY());
        }
        return o5z56vt6 == o5z56vt7;
    }

    public static boolean ivfTYNl(O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        if (o5z56vt6 instanceof VVpVRy) {
            o5z56vt6 = new JmXmcSi(o5z56vt6.zDWsfFRp());
        }
        if (o5z56vt7 instanceof VVpVRy) {
            o5z56vt7 = new JmXmcSi(o5z56vt7.zDWsfFRp());
        }
        return (((o5z56vt6 instanceof JmXmcSi) && (o5z56vt7 instanceof JmXmcSi)) || !(Double.isNaN(o5z56vt6.eLbhX59K().doubleValue()) || Double.isNaN(o5z56vt7.eLbhX59K().doubleValue()))) && !zDWsfFRp(o5z56vt7, o5z56vt6);
    }

    public static boolean zDWsfFRp(O5Z56VT6 o5z56vt6, O5Z56VT6 o5z56vt7) {
        if (o5z56vt6 instanceof VVpVRy) {
            o5z56vt6 = new JmXmcSi(o5z56vt6.zDWsfFRp());
        }
        if (o5z56vt7 instanceof VVpVRy) {
            o5z56vt7 = new JmXmcSi(o5z56vt7.zDWsfFRp());
        }
        if ((o5z56vt6 instanceof JmXmcSi) && (o5z56vt7 instanceof JmXmcSi)) {
            return o5z56vt6.zDWsfFRp().compareTo(o5z56vt7.zDWsfFRp()) < 0;
        }
        double dDoubleValue = o5z56vt6.eLbhX59K().doubleValue();
        double dDoubleValue2 = o5z56vt7.eLbhX59K().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        boolean zELbhX59K;
        boolean zOZ7qYn;
        NkLCk.osx7Pl0E(NkLCk.eLbhX59K(str), 2, list);
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
        O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
        switch (EY5bX.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                zELbhX59K = eLbhX59K(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                return zELbhX59K ? O5Z56VT6.n84TFkA9 : O5Z56VT6.bsO5Vo;
            case 2:
                zELbhX59K = zDWsfFRp(o5z56vt6AXYSYCVY2, o5z56vt6AXYSYCVY);
                if (zELbhX59K) {
                }
            case 3:
                zELbhX59K = ivfTYNl(o5z56vt6AXYSYCVY2, o5z56vt6AXYSYCVY);
                if (zELbhX59K) {
                }
            case 4:
                zELbhX59K = NkLCk.oZ7qYn(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                if (zELbhX59K) {
                }
            case 5:
                zOZ7qYn = NkLCk.oZ7qYn(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                zELbhX59K = !zOZ7qYn;
                if (zELbhX59K) {
                }
            case 6:
                zELbhX59K = zDWsfFRp(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                if (zELbhX59K) {
                }
            case 7:
                zELbhX59K = ivfTYNl(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                if (zELbhX59K) {
                }
            case 8:
                zOZ7qYn = eLbhX59K(o5z56vt6AXYSYCVY, o5z56vt6AXYSYCVY2);
                zELbhX59K = !zOZ7qYn;
                if (zELbhX59K) {
                }
            default:
                return super.eszJ2B0a(str);
        }
    }
}
