package f5kfo1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA {
    public int aXYSYCVY = -1;
    public float eLbhX59K;
    public final FtRxP0tp eszJ2B0a;

    public AfGFIA(FtRxP0tp ftRxP0tp) {
        this.eszJ2B0a = ftRxP0tp;
    }

    public final float aXYSYCVY(int i10) {
        return eszJ2B0a(i10, false, false, true);
    }

    public final float eLbhX59K(int i10) {
        return eszJ2B0a(i10, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final float eszJ2B0a(int i10, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        int i11 = 1;
        if (z10) {
            int iEszJ2B0a = I1KGSb0S.eszJ2B0a(this.eszJ2B0a.rjljd6i(), i10, z10);
            int iBsO5Vo = this.eszJ2B0a.bsO5Vo(iEszJ2B0a);
            int iMTWLV = this.eszJ2B0a.mTWLV(iEszJ2B0a);
            if (i10 == iBsO5Vo || i10 == iMTWLV) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        int i12 = i10 * 4;
        if (!z12) {
            i11 = z13 ? 2 : 3;
        } else if (z13) {
            i11 = 0;
        }
        int i13 = i12 + i11;
        if (this.aXYSYCVY == i13) {
            return this.eLbhX59K;
        }
        float fETQUrp = z12 ? this.eszJ2B0a.eTQUrp(i10, z10) : this.eszJ2B0a.jdF33N(i10, z10);
        if (z11) {
            this.aXYSYCVY = i13;
            this.eLbhX59K = fETQUrp;
        }
        return fETQUrp;
    }

    public final float ivfTYNl(int i10) {
        return eszJ2B0a(i10, true, true, false);
    }

    public final float zDWsfFRp(int i10) {
        return eszJ2B0a(i10, false, false, false);
    }
}
