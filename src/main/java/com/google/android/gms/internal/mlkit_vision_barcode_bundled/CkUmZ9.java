package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CkUmZ9 implements SUkpKn2 {
    public final NrgHOGN aXYSYCVY;
    public final boolean eLbhX59K;
    public final FgkUs1 eszJ2B0a;
    public final IDClkQ0 zDWsfFRp;

    public CkUmZ9(NrgHOGN nrgHOGN, IDClkQ0 iDClkQ0, FgkUs1 fgkUs1) {
        this.aXYSYCVY = nrgHOGN;
        this.eLbhX59K = fgkUs1 instanceof XaeRKn;
        this.zDWsfFRp = iDClkQ0;
        this.eszJ2B0a = fgkUs1;
    }

    public static CkUmZ9 zPJpxWz(NrgHOGN nrgHOGN, IDClkQ0 iDClkQ0, FgkUs1 fgkUs1) {
        return new CkUmZ9(nrgHOGN, iDClkQ0, fgkUs1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final int aXYSYCVY(Object obj) {
        int iAXYSYCVY = ((MkXy0K3) obj).zzc.aXYSYCVY();
        return this.eLbhX59K ? iAXYSYCVY + ((XaeRKn) obj).zzb.aXYSYCVY() : iAXYSYCVY;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final boolean dUI84(Object obj, Object obj2) {
        if (!((MkXy0K3) obj).zzc.equals(((MkXy0K3) obj2).zzc)) {
            return false;
        }
        if (this.eLbhX59K) {
            return ((XaeRKn) obj).zzb.equals(((XaeRKn) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final Object eLbhX59K() {
        FgkUs1 fgkUs1 = this.eszJ2B0a;
        return fgkUs1 instanceof MkXy0K3 ? ((MkXy0K3) fgkUs1).uTIfLNK0() : fgkUs1.eLbhX59K().q1ORKN();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final int eszJ2B0a(Object obj) {
        int iHashCode = ((MkXy0K3) obj).zzc.hashCode();
        return this.eLbhX59K ? (iHashCode * 53) + ((XaeRKn) obj).zzb.eszJ2B0a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void ivfTYNl(Object obj, H2DWl h2DWl) {
        Iterator itOsx7Pl0E = ((XaeRKn) obj).zzb.osx7Pl0E();
        while (itOsx7Pl0E.hasNext()) {
            Map.Entry entry = (Map.Entry) itOsx7Pl0E.next();
            FtzTzIH2 ftzTzIH2 = (FtzTzIH2) entry.getKey();
            if (ftzTzIH2.eLbhX59K() != Sg6cNNJ.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            ftzTzIH2.ivfTYNl();
            ftzTzIH2.zDWsfFRp();
            if (entry instanceof ArqY6z) {
                ftzTzIH2.zza();
                ((ArqY6z) entry).eszJ2B0a();
                throw null;
            }
            h2DWl.bsO5Vo(ftzTzIH2.zza(), entry.getValue());
        }
        ((MkXy0K3) obj).zzc.qLLw0g(h2DWl);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[EDGE_INSN: B:61:0x00b8->B:33:0x00b8 BREAK  A[LOOP:1: B:17:0x0064->B:64:0x0064], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void oZ7qYn(Object obj, byte[] bArr, int i10, int i11, B7egvu b7egvu) throws MHwrO {
        int iZPJpxWz;
        MkXy0K3 mkXy0K3 = (MkXy0K3) obj;
        IWl30kg iWl30kgOsx7Pl0E = mkXy0K3.zzc;
        if (iWl30kgOsx7Pl0E == IWl30kg.eLbhX59K()) {
            iWl30kgOsx7Pl0E = IWl30kg.osx7Pl0E();
            mkXy0K3.zzc = iWl30kgOsx7Pl0E;
        }
        IWl30kg iWl30kg = iWl30kgOsx7Pl0E;
        HUx1xD hUx1xDEgsKh = ((XaeRKn) obj).egsKh();
        CadWAic cadWAicAXYSYCVY = null;
        while (i10 < i11) {
            int iZPJpxWz2 = Db8eU7XV.zPJpxWz(bArr, i10, b7egvu);
            int i12 = b7egvu.eszJ2B0a;
            if (i12 == 11) {
                int i13 = i11;
                B7egvu b7egvu2 = b7egvu;
                int i14 = 0;
                CPitRVD cPitRVD = null;
                while (true) {
                    if (iZPJpxWz2 >= i13) {
                        iZPJpxWz = iZPJpxWz2;
                        break;
                    }
                    iZPJpxWz = Db8eU7XV.zPJpxWz(bArr, iZPJpxWz2, b7egvu2);
                    int i15 = b7egvu2.eszJ2B0a;
                    int i16 = i15 >>> 3;
                    int i17 = i15 & 7;
                    if (i16 == 2) {
                        if (i17 != 0) {
                            if (i15 != 12) {
                                break;
                                break;
                            }
                            iZPJpxWz2 = Db8eU7XV.mTWLV(i15, bArr, iZPJpxWz, i13, b7egvu2);
                        } else {
                            iZPJpxWz2 = Db8eU7XV.zPJpxWz(bArr, iZPJpxWz, b7egvu2);
                            i14 = b7egvu2.eszJ2B0a;
                            cadWAicAXYSYCVY = b7egvu2.zDWsfFRp.aXYSYCVY(this.eszJ2B0a, i14);
                        }
                    } else {
                        if (i16 == 3) {
                            if (cadWAicAXYSYCVY != null) {
                                iZPJpxWz2 = Db8eU7XV.ivfTYNl(JyjRhy.eszJ2B0a().aXYSYCVY(cadWAicAXYSYCVY.eszJ2B0a.getClass()), bArr, iZPJpxWz, i13, b7egvu2);
                                hUx1xDEgsKh.rjljd6i(cadWAicAXYSYCVY.aXYSYCVY, b7egvu2.eLbhX59K);
                            } else if (i17 == 2) {
                                iZPJpxWz2 = Db8eU7XV.eszJ2B0a(bArr, iZPJpxWz, b7egvu2);
                                cPitRVD = (CPitRVD) b7egvu2.eLbhX59K;
                            }
                        }
                        if (i15 != 12) {
                            break;
                        } else {
                            iZPJpxWz2 = Db8eU7XV.mTWLV(i15, bArr, iZPJpxWz, i13, b7egvu2);
                        }
                    }
                }
                if (cPitRVD != null) {
                    iWl30kg.zPJpxWz((i14 << 3) | 2, cPitRVD);
                }
                i10 = iZPJpxWz;
                i11 = i13;
                b7egvu = b7egvu2;
            } else if ((i12 & 7) == 2) {
                cadWAicAXYSYCVY = b7egvu.zDWsfFRp.aXYSYCVY(this.eszJ2B0a, i12 >>> 3);
                if (cadWAicAXYSYCVY != null) {
                    i10 = Db8eU7XV.ivfTYNl(JyjRhy.eszJ2B0a().aXYSYCVY(cadWAicAXYSYCVY.eszJ2B0a.getClass()), bArr, iZPJpxWz2, i11, b7egvu);
                    hUx1xDEgsKh.rjljd6i(cadWAicAXYSYCVY.aXYSYCVY, b7egvu.eLbhX59K);
                } else {
                    i10 = Db8eU7XV.rjljd6i(i12, bArr, iZPJpxWz2, i11, iWl30kg, b7egvu);
                }
            } else {
                i10 = Db8eU7XV.mTWLV(i12, bArr, iZPJpxWz2, i11, b7egvu);
            }
        }
        if (i10 != i11) {
            throw new MHwrO("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void osx7Pl0E(Object obj, Object obj2) {
        AM305.n84TFkA9(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            AM305.oyaOvpOs(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final boolean rjljd6i(Object obj) {
        return ((XaeRKn) obj).zzb.qLLw0g();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.SUkpKn2
    public final void zDWsfFRp(Object obj) {
        this.aXYSYCVY.eszJ2B0a(obj);
        this.zDWsfFRp.eszJ2B0a(obj);
    }
}
