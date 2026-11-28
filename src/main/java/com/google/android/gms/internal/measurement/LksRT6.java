package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 extends IMpOqqn {
    public LksRT6() {
        this.eszJ2B0a.add(AL02fFI.BITWISE_AND);
        this.eszJ2B0a.add(AL02fFI.BITWISE_LEFT_SHIFT);
        this.eszJ2B0a.add(AL02fFI.BITWISE_NOT);
        this.eszJ2B0a.add(AL02fFI.BITWISE_OR);
        this.eszJ2B0a.add(AL02fFI.BITWISE_RIGHT_SHIFT);
        this.eszJ2B0a.add(AL02fFI.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.eszJ2B0a.add(AL02fFI.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.IMpOqqn
    public final O5Z56VT6 aXYSYCVY(String str, ZSCv5 zSCv5, List list) {
        switch (PGzD6265.eszJ2B0a[NkLCk.eLbhX59K(str).ordinal()]) {
            case 1:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_AND, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) & NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue())));
            case 2:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_LEFT_SHIFT, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) << ((int) (NkLCk.uTIfLNK0(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()) & 31))));
            case 3:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_NOT, 1, list);
                return new Lx1jI(Double.valueOf(~NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue())));
            case 4:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_OR, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) | NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue())));
            case 5:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_RIGHT_SHIFT, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) >> ((int) (NkLCk.uTIfLNK0(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()) & 31))));
            case 6:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.uTIfLNK0(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) >>> ((int) (NkLCk.uTIfLNK0(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue()) & 31))));
            case 7:
                NkLCk.osx7Pl0E(AL02fFI.BITWISE_XOR, 2, list);
                return new Lx1jI(Double.valueOf(NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).eLbhX59K().doubleValue()) ^ NkLCk.rjljd6i(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue())));
            default:
                return super.eszJ2B0a(str);
        }
    }
}
