package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd extends IMpOqqn {
    public RNKsLmd() {
        this.eszJ2B0a.add(AL02fFI.AND);
        this.eszJ2B0a.add(AL02fFI.NOT);
        this.eszJ2B0a.add(AL02fFI.OR);
    }

    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        int i10 = QChIE25g.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()];
        if (i10 == 1) {
            NkLCk.osx7Pl0E(AL02fFI.AND, 2, list);
            O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
            return !o5z56vt6AXYSYCVY.aXYSYCVY().booleanValue() ? o5z56vt6AXYSYCVY : zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
        }
        if (i10 == 2) {
            NkLCk.osx7Pl0E(AL02fFI.NOT, 1, list);
            return new GU39Hcg(Boolean.valueOf(!zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).aXYSYCVY().booleanValue()));
        }
        if (i10 != 3) {
            return super.eszJ2B0a(str);
        }
        NkLCk.osx7Pl0E(AL02fFI.OR, 2, list);
        O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
        return o5z56vt6AXYSYCVY2.aXYSYCVY().booleanValue() ? o5z56vt6AXYSYCVY2 : zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
    }
}
