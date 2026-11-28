package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd extends IMpOqqn {
    public ZKBAd() {
        this.eszJ2B0a.add(AL02fFI.APPLY);
        this.eszJ2B0a.add(AL02fFI.BLOCK);
        this.eszJ2B0a.add(AL02fFI.BREAK);
        this.eszJ2B0a.add(AL02fFI.CASE);
        this.eszJ2B0a.add(AL02fFI.DEFAULT);
        this.eszJ2B0a.add(AL02fFI.CONTINUE);
        this.eszJ2B0a.add(AL02fFI.DEFINE_FUNCTION);
        this.eszJ2B0a.add(AL02fFI.FN);
        this.eszJ2B0a.add(AL02fFI.IF);
        this.eszJ2B0a.add(AL02fFI.QUOTE);
        this.eszJ2B0a.add(AL02fFI.RETURN);
        this.eszJ2B0a.add(AL02fFI.SWITCH);
        this.eszJ2B0a.add(AL02fFI.TERNARY);
    }

    public static O5Z56VT6 eLbhX59K(ZSCv5 zSCv5, List list) {
        NkLCk.zPJpxWz(AL02fFI.FN, 2, list);
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
        O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
        if (!(o5z56vt6AXYSYCVY2 instanceof W7Cnq5)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", o5z56vt6AXYSYCVY2.getClass().getCanonicalName()));
        }
        List listD3penA = ((W7Cnq5) o5z56vt6AXYSYCVY2).d3penA();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new AXWzg4r(o5z56vt6AXYSYCVY.zDWsfFRp(), listD3penA, arrayList, zSCv5);
    }

    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        switch (AfGFIA.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                NkLCk.osx7Pl0E(AL02fFI.APPLY, 3, list);
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).zDWsfFRp();
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
                if (!(o5z56vt6AXYSYCVY2 instanceof W7Cnq5)) {
                    throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", o5z56vt6AXYSYCVY2.getClass().getCanonicalName()));
                }
                if (strZDWsfFRp.isEmpty()) {
                    throw new IllegalArgumentException("Function name for apply is undefined");
                }
                return o5z56vt6AXYSYCVY.ivfTYNl(strZDWsfFRp, zSCv5, ((W7Cnq5) o5z56vt6AXYSYCVY2).d3penA());
            case 2:
                return zSCv5.zDWsfFRp().eszJ2B0a(new W7Cnq5(list));
            case 3:
                NkLCk.osx7Pl0E(AL02fFI.BREAK, 0, list);
                return O5Z56VT6.rtsRj;
            case 4:
            case 5:
                if (!list.isEmpty()) {
                    O5Z56VT6 o5z56vt6AXYSYCVY3 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                    if (o5z56vt6AXYSYCVY3 instanceof W7Cnq5) {
                        return zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY3);
                    }
                }
                return O5Z56VT6.mTWLV;
            case 6:
                NkLCk.osx7Pl0E(AL02fFI.BREAK, 0, list);
                return O5Z56VT6.jAM6dcNA;
            case 7:
                NkLCk.zPJpxWz(AL02fFI.DEFINE_FUNCTION, 2, list);
                AXWzg4r aXWzg4r = (AXWzg4r) eLbhX59K(zSCv5, list);
                if (aXWzg4r.oZ7qYn() == null) {
                    zSCv5.oZ7qYn("", aXWzg4r);
                    return aXWzg4r;
                }
                zSCv5.oZ7qYn(aXWzg4r.oZ7qYn(), aXWzg4r);
                return aXWzg4r;
            case 8:
                return eLbhX59K(zSCv5, list);
            case 9:
                NkLCk.zPJpxWz(AL02fFI.IF, 2, list);
                O5Z56VT6 o5z56vt6AXYSYCVY4 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                O5Z56VT6 o5z56vt6AXYSYCVY5 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                O5Z56VT6 o5z56vt6AXYSYCVY6 = list.size() > 2 ? zSCv5.aXYSYCVY((O5Z56VT6) list.get(2)) : null;
                O5Z56VT6 o5z56vt6 = O5Z56VT6.mTWLV;
                O5Z56VT6 o5z56vt6EszJ2B0a = o5z56vt6AXYSYCVY4.aXYSYCVY().booleanValue() ? zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY5) : o5z56vt6AXYSYCVY6 != null ? zSCv5.eszJ2B0a((W7Cnq5) o5z56vt6AXYSYCVY6) : o5z56vt6;
                return o5z56vt6EszJ2B0a instanceof Bv3FS ? o5z56vt6EszJ2B0a : o5z56vt6;
            case 10:
                return new W7Cnq5(list);
            case 11:
                if (list.isEmpty()) {
                    return O5Z56VT6.oyaOvpOs;
                }
                NkLCk.osx7Pl0E(AL02fFI.RETURN, 1, list);
                return new Bv3FS("return", zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)));
            case 12:
                NkLCk.osx7Pl0E(AL02fFI.SWITCH, 3, list);
                O5Z56VT6 o5z56vt6AXYSYCVY7 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                O5Z56VT6 o5z56vt6AXYSYCVY8 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                O5Z56VT6 o5z56vt6AXYSYCVY9 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
                if (!(o5z56vt6AXYSYCVY8 instanceof W7Cnq5)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(o5z56vt6AXYSYCVY9 instanceof W7Cnq5)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                W7Cnq5 w7Cnq5 = (W7Cnq5) o5z56vt6AXYSYCVY8;
                W7Cnq5 w7Cnq6 = (W7Cnq5) o5z56vt6AXYSYCVY9;
                boolean z10 = false;
                for (int i10 = 0; i10 < w7Cnq5.eImdmIyv(); i10++) {
                    if (z10 || o5z56vt6AXYSYCVY7.equals(zSCv5.aXYSYCVY(w7Cnq5.mTWLV(i10)))) {
                        O5Z56VT6 o5z56vt6AXYSYCVY10 = zSCv5.aXYSYCVY(w7Cnq6.mTWLV(i10));
                        if (o5z56vt6AXYSYCVY10 instanceof Bv3FS) {
                            if (!((Bv3FS) o5z56vt6AXYSYCVY10).dUI84().equals("break")) {
                                return o5z56vt6AXYSYCVY10;
                            }
                            return O5Z56VT6.mTWLV;
                        }
                        z10 = true;
                    }
                }
                if (w7Cnq5.eImdmIyv() + 1 == w7Cnq6.eImdmIyv()) {
                    O5Z56VT6 o5z56vt6AXYSYCVY11 = zSCv5.aXYSYCVY(w7Cnq6.mTWLV(w7Cnq5.eImdmIyv()));
                    if (o5z56vt6AXYSYCVY11 instanceof Bv3FS) {
                        String strDUI84 = ((Bv3FS) o5z56vt6AXYSYCVY11).dUI84();
                        if (strDUI84.equals("return") || strDUI84.equals("continue")) {
                            return o5z56vt6AXYSYCVY11;
                        }
                    }
                }
                return O5Z56VT6.mTWLV;
            case 13:
                NkLCk.osx7Pl0E(AL02fFI.TERNARY, 3, list);
                return zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).aXYSYCVY().booleanValue() ? zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)) : zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
            default:
                return super.eszJ2B0a(str);
        }
    }
}
