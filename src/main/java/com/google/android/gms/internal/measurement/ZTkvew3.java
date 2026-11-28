package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZTkvew3 extends IMpOqqn {
    public ZTkvew3() {
        this.eszJ2B0a.add(AL02fFI.ASSIGN);
        this.eszJ2B0a.add(AL02fFI.CONST);
        this.eszJ2B0a.add(AL02fFI.CREATE_ARRAY);
        this.eszJ2B0a.add(AL02fFI.CREATE_OBJECT);
        this.eszJ2B0a.add(AL02fFI.EXPRESSION_LIST);
        this.eszJ2B0a.add(AL02fFI.GET);
        this.eszJ2B0a.add(AL02fFI.GET_INDEX);
        this.eszJ2B0a.add(AL02fFI.GET_PROPERTY);
        this.eszJ2B0a.add(AL02fFI.NULL);
        this.eszJ2B0a.add(AL02fFI.SET_PROPERTY);
        this.eszJ2B0a.add(AL02fFI.TYPEOF);
        this.eszJ2B0a.add(AL02fFI.UNDEFINED);
        this.eszJ2B0a.add(AL02fFI.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        String str2;
        int i10 = 0;
        switch (ECK8f.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                NkLCk.osx7Pl0E(AL02fFI.ASSIGN, 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (!(o5z56vt6AXYSYCVY instanceof JmXmcSi)) {
                    throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", o5z56vt6AXYSYCVY.getClass().getCanonicalName()));
                }
                if (!zSCv5.dUI84(o5z56vt6AXYSYCVY.zDWsfFRp())) {
                    throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", o5z56vt6AXYSYCVY.zDWsfFRp()));
                }
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                zSCv5.oZ7qYn(o5z56vt6AXYSYCVY.zDWsfFRp(), o5z56vt6AXYSYCVY2);
                return o5z56vt6AXYSYCVY2;
            case 2:
                NkLCk.zPJpxWz(AL02fFI.CONST, 2, list);
                if (list.size() % 2 != 0) {
                    throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
                }
                while (i10 < list.size() - 1) {
                    O5Z56VT6 o5z56vt6AXYSYCVY3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10));
                    if (!(o5z56vt6AXYSYCVY3 instanceof JmXmcSi)) {
                        throw new IllegalArgumentException(String.format("Expected string for const name. got %s", o5z56vt6AXYSYCVY3.getClass().getCanonicalName()));
                    }
                    zSCv5.osx7Pl0E(o5z56vt6AXYSYCVY3.zDWsfFRp(), zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10 + 1)));
                    i10 += 2;
                }
                return O5Z56VT6.mTWLV;
            case 3:
                if (list.isEmpty()) {
                    return new W7Cnq5();
                }
                W7Cnq5 w7Cnq5 = new W7Cnq5();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    O5Z56VT6 o5z56vt6AXYSYCVY4 = zSCv5.aXYSYCVY((O5Z56VT6) it2.next());
                    if (o5z56vt6AXYSYCVY4 instanceof Bv3FS) {
                        throw new IllegalStateException("Failed to evaluate array element");
                    }
                    w7Cnq5.fk0tr(i10, o5z56vt6AXYSYCVY4);
                    i10++;
                }
                return w7Cnq5;
            case 4:
                if (list.isEmpty()) {
                    return new NUIvmoc();
                }
                if (list.size() % 2 != 0) {
                    throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
                }
                NUIvmoc nUIvmoc = new NUIvmoc();
                while (i10 < list.size() - 1) {
                    O5Z56VT6 o5z56vt6AXYSYCVY5 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10));
                    O5Z56VT6 o5z56vt6AXYSYCVY6 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10 + 1));
                    if ((o5z56vt6AXYSYCVY5 instanceof Bv3FS) || (o5z56vt6AXYSYCVY6 instanceof Bv3FS)) {
                        throw new IllegalStateException("Failed to evaluate map entry");
                    }
                    nUIvmoc.q1ORKN(o5z56vt6AXYSYCVY5.zDWsfFRp(), o5z56vt6AXYSYCVY6);
                    i10 += 2;
                }
                return nUIvmoc;
            case 5:
                NkLCk.zPJpxWz(AL02fFI.EXPRESSION_LIST, 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY7 = O5Z56VT6.mTWLV;
                while (i10 < list.size()) {
                    o5z56vt6AXYSYCVY7 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(i10));
                    if (o5z56vt6AXYSYCVY7 instanceof Bv3FS) {
                        throw new IllegalStateException("ControlValue cannot be in an expression list");
                    }
                    i10++;
                }
                return o5z56vt6AXYSYCVY7;
            case 6:
                NkLCk.osx7Pl0E(AL02fFI.GET, 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY8 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (o5z56vt6AXYSYCVY8 instanceof JmXmcSi) {
                    return zSCv5.eLbhX59K(o5z56vt6AXYSYCVY8.zDWsfFRp());
                }
                throw new IllegalArgumentException(String.format("Expected string for get var. got %s", o5z56vt6AXYSYCVY8.getClass().getCanonicalName()));
            case 7:
            case 8:
                NkLCk.osx7Pl0E(AL02fFI.GET_PROPERTY, 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY9 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                O5Z56VT6 o5z56vt6AXYSYCVY10 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                if ((o5z56vt6AXYSYCVY9 instanceof W7Cnq5) && NkLCk.q1ORKN(o5z56vt6AXYSYCVY10)) {
                    return ((W7Cnq5) o5z56vt6AXYSYCVY9).mTWLV(o5z56vt6AXYSYCVY10.eLbhX59K().intValue());
                }
                if (o5z56vt6AXYSYCVY9 instanceof VVpVRy) {
                    return ((VVpVRy) o5z56vt6AXYSYCVY9).dUI84(o5z56vt6AXYSYCVY10.zDWsfFRp());
                }
                if (o5z56vt6AXYSYCVY9 instanceof JmXmcSi) {
                    if ("length".equals(o5z56vt6AXYSYCVY10.zDWsfFRp())) {
                        return new Lx1jI(Double.valueOf(o5z56vt6AXYSYCVY9.zDWsfFRp().length()));
                    }
                    if (NkLCk.q1ORKN(o5z56vt6AXYSYCVY10) && o5z56vt6AXYSYCVY10.eLbhX59K().doubleValue() < o5z56vt6AXYSYCVY9.zDWsfFRp().length()) {
                        return new JmXmcSi(String.valueOf(o5z56vt6AXYSYCVY9.zDWsfFRp().charAt(o5z56vt6AXYSYCVY10.eLbhX59K().intValue())));
                    }
                }
                return O5Z56VT6.mTWLV;
            case 9:
                NkLCk.osx7Pl0E(AL02fFI.NULL, 0, list);
                return O5Z56VT6.rJCQt16;
            case 10:
                NkLCk.osx7Pl0E(AL02fFI.SET_PROPERTY, 3, list);
                O5Z56VT6 o5z56vt6AXYSYCVY11 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                O5Z56VT6 o5z56vt6AXYSYCVY12 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                O5Z56VT6 o5z56vt6AXYSYCVY13 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
                if (o5z56vt6AXYSYCVY11 == O5Z56VT6.mTWLV || o5z56vt6AXYSYCVY11 == O5Z56VT6.rJCQt16) {
                    throw new IllegalStateException(String.format("Can't set property %s of %s", o5z56vt6AXYSYCVY12.zDWsfFRp(), o5z56vt6AXYSYCVY11.zDWsfFRp()));
                }
                if ((o5z56vt6AXYSYCVY11 instanceof W7Cnq5) && (o5z56vt6AXYSYCVY12 instanceof Lx1jI)) {
                    ((W7Cnq5) o5z56vt6AXYSYCVY11).fk0tr(o5z56vt6AXYSYCVY12.eLbhX59K().intValue(), o5z56vt6AXYSYCVY13);
                    return o5z56vt6AXYSYCVY13;
                }
                if (o5z56vt6AXYSYCVY11 instanceof VVpVRy) {
                    ((VVpVRy) o5z56vt6AXYSYCVY11).q1ORKN(o5z56vt6AXYSYCVY12.zDWsfFRp(), o5z56vt6AXYSYCVY13);
                }
                return o5z56vt6AXYSYCVY13;
            case 11:
                NkLCk.osx7Pl0E(AL02fFI.TYPEOF, 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY14 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (o5z56vt6AXYSYCVY14 instanceof RkdvoZ) {
                    str2 = "undefined";
                } else if (o5z56vt6AXYSYCVY14 instanceof GU39Hcg) {
                    str2 = "boolean";
                } else if (o5z56vt6AXYSYCVY14 instanceof Lx1jI) {
                    str2 = "number";
                } else if (o5z56vt6AXYSYCVY14 instanceof JmXmcSi) {
                    str2 = "string";
                } else if (o5z56vt6AXYSYCVY14 instanceof AXWzg4r) {
                    str2 = "function";
                } else {
                    if ((o5z56vt6AXYSYCVY14 instanceof Jg4Z0Io9) || (o5z56vt6AXYSYCVY14 instanceof Bv3FS)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", o5z56vt6AXYSYCVY14));
                    }
                    str2 = p497q7.SFMiYa.PARAM_TYPE_OBJECT;
                }
                return new JmXmcSi(str2);
            case 12:
                NkLCk.osx7Pl0E(AL02fFI.UNDEFINED, 0, list);
                return O5Z56VT6.mTWLV;
            case 13:
                NkLCk.zPJpxWz(AL02fFI.VAR, 1, list);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    O5Z56VT6 o5z56vt6AXYSYCVY15 = zSCv5.aXYSYCVY((O5Z56VT6) it3.next());
                    if (!(o5z56vt6AXYSYCVY15 instanceof JmXmcSi)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", o5z56vt6AXYSYCVY15.getClass().getCanonicalName()));
                    }
                    zSCv5.ivfTYNl(o5z56vt6AXYSYCVY15.zDWsfFRp(), O5Z56VT6.mTWLV);
                }
                return O5Z56VT6.mTWLV;
            default:
                return super.eszJ2B0a(str);
        }
    }
}
