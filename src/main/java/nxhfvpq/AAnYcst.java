package nxhfvpq;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(XbU7b xbU7b, olb60wb.LNd998w lNd998w, ArrayList arrayList, int i10) {
        int i11;
        RFQ3AA8[] rfq3aa8Arr;
        int i12;
        if (i10 == 0) {
            i11 = xbU7b.e0iijGfH;
            rfq3aa8Arr = xbU7b.kuaYnerb;
            i12 = 0;
        } else {
            i11 = xbU7b.fJF5ikJ;
            rfq3aa8Arr = xbU7b.xtDvlagA;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            RFQ3AA8 rfq3aa8 = rfq3aa8Arr[i13];
            rfq3aa8.eszJ2B0a();
            if (arrayList == null || arrayList.contains(rfq3aa8.eszJ2B0a)) {
                eszJ2B0a(xbU7b, lNd998w, i10, i12, rfq3aa8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v28 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [olb60wb.LNd998w] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [olb60wb.LNd998w] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [nxhfvpq.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [olb60wb.HicDZW] */
    public static void eszJ2B0a(XbU7b xbU7b, olb60wb.LNd998w lNd998w, int i10, int i11, RFQ3AA8 rfq3aa8) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r10;
        LNd998w lNd998w2;
        olb60wb.HicDZW hicDZW;
        olb60wb.HicDZW hicDZW2;
        int i12;
        LNd998w lNd998w3;
        olb60wb.HicDZW hicDZW3;
        int i13;
        LNd998w[] lNd998wArr;
        int i14;
        LNd998w lNd998w4;
        LNd998w lNd998w5;
        olb60wb.HicDZW hicDZW4;
        LNd998w lNd998w6;
        Object obj;
        int size;
        LNd998w lNd998w7;
        int i15;
        int i16 = i10;
        N1vNRFSd n1vNRFSd = rfq3aa8.eszJ2B0a;
        N1vNRFSd n1vNRFSd2 = rfq3aa8.eLbhX59K;
        N1vNRFSd n1vNRFSd3 = rfq3aa8.aXYSYCVY;
        N1vNRFSd n1vNRFSd4 = rfq3aa8.zDWsfFRp;
        N1vNRFSd n1vNRFSd5 = rfq3aa8.ivfTYNl;
        float f11 = rfq3aa8.qLLw0g;
        boolean z13 = xbU7b.oqgjooY[i16] == N1vNRFSd.AAnYcst.WRAP_CONTENT;
        if (i16 == 0) {
            int i17 = n1vNRFSd5.o2Yc6s8;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i18 = n1vNRFSd5.cSo0B;
            z10 = i18 == 0;
            z11 = i18 == 1;
            if (i18 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        ?? r14 = n1vNRFSd;
        boolean z14 = false;
        while (true) {
            f10 = f11;
            Object obj2 = null;
            if (z14) {
                break;
            }
            LNd998w lNd998w8 = r14.kOOHmYh[i11];
            int i19 = z12 ? 1 : 4;
            int iOsx7Pl0E = lNd998w8.osx7Pl0E();
            N1vNRFSd.AAnYcst aAnYcst = r14.oqgjooY[i16];
            boolean z15 = z13;
            N1vNRFSd.AAnYcst aAnYcst2 = N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
            boolean z16 = aAnYcst == aAnYcst2 && r14.eImdmIyv[i16] == 0;
            boolean z17 = z12;
            LNd998w lNd998w9 = lNd998w8.osx7Pl0E;
            if (lNd998w9 != null && r14 != n1vNRFSd) {
                iOsx7Pl0E += lNd998w9.osx7Pl0E();
            }
            int i20 = iOsx7Pl0E;
            if (z17 && r14 != n1vNRFSd && r14 != n1vNRFSd3) {
                i19 = 8;
            }
            boolean z18 = z16;
            LNd998w lNd998w10 = lNd998w8.osx7Pl0E;
            if (lNd998w10 != null) {
                if (r14 == n1vNRFSd3) {
                    lNd998w.oZ7qYn(lNd998w8.rjljd6i, lNd998w10.rjljd6i, i20, 6);
                } else {
                    lNd998w.oZ7qYn(lNd998w8.rjljd6i, lNd998w10.rjljd6i, i20, 8);
                }
                if (z18 && !z17) {
                    i19 = 5;
                }
                lNd998w.ivfTYNl(lNd998w8.rjljd6i, lNd998w8.osx7Pl0E.rjljd6i, i20, (r14 == n1vNRFSd3 && z17 && r14.qCP0O(i16)) ? 5 : i19);
            } else {
                z14 = z14;
                z10 = z10;
            }
            if (z15) {
                if (r14.wZvYQ() == 8 || r14.oqgjooY[i16] != aAnYcst2) {
                    i15 = 0;
                } else {
                    LNd998w[] lNd998wArr2 = r14.kOOHmYh;
                    i15 = 0;
                    lNd998w.oZ7qYn(lNd998wArr2[i11 + 1].rjljd6i, lNd998wArr2[i11].rjljd6i, 0, 5);
                }
                lNd998w.oZ7qYn(r14.kOOHmYh[i11].rjljd6i, xbU7b.kOOHmYh[i11].rjljd6i, i15, 8);
            }
            LNd998w lNd998w11 = r14.kOOHmYh[i11 + 1].osx7Pl0E;
            if (lNd998w11 != null) {
                N1vNRFSd n1vNRFSd6 = lNd998w11.zDWsfFRp;
                LNd998w lNd998w12 = n1vNRFSd6.kOOHmYh[i11].osx7Pl0E;
                if (lNd998w12 != null && lNd998w12.zDWsfFRp == r14) {
                    obj2 = n1vNRFSd6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z14 = z14;
            } else {
                z14 = true;
            }
            f11 = f10;
            z13 = z15;
            z12 = z17;
            z10 = z10;
            r14 = r14;
        }
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z10;
        if (n1vNRFSd4 != null) {
            int i21 = i11 + 1;
            if (n1vNRFSd2.kOOHmYh[i21].osx7Pl0E != null) {
                LNd998w lNd998w13 = n1vNRFSd4.kOOHmYh[i21];
                if (n1vNRFSd4.oqgjooY[i16] == N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && n1vNRFSd4.eImdmIyv[i16] == 0 && !z20) {
                    LNd998w lNd998w14 = lNd998w13.osx7Pl0E;
                    if (lNd998w14.zDWsfFRp == xbU7b) {
                        lNd998w.ivfTYNl(lNd998w13.rjljd6i, lNd998w14.rjljd6i, -lNd998w13.osx7Pl0E(), 5);
                    } else if (z20) {
                        lNd998w7 = lNd998w13.osx7Pl0E;
                        if (lNd998w7.zDWsfFRp == xbU7b) {
                            lNd998w.ivfTYNl(lNd998w13.rjljd6i, lNd998w7.rjljd6i, -lNd998w13.osx7Pl0E(), 4);
                        }
                    }
                } else if (z20) {
                    lNd998w7 = lNd998w13.osx7Pl0E;
                    if (lNd998w7.zDWsfFRp == xbU7b) {
                        lNd998w.ivfTYNl(lNd998w13.rjljd6i, lNd998w7.rjljd6i, -lNd998w13.osx7Pl0E(), 4);
                    }
                }
                lNd998w.zPJpxWz(lNd998w13.rjljd6i, n1vNRFSd2.kOOHmYh[i21].osx7Pl0E.rjljd6i, -lNd998w13.osx7Pl0E(), 6);
            }
        }
        if (z19) {
            int i22 = i11 + 1;
            olb60wb.HicDZW hicDZW5 = xbU7b.kOOHmYh[i22].rjljd6i;
            LNd998w lNd998w15 = n1vNRFSd2.kOOHmYh[i22];
            lNd998w.oZ7qYn(hicDZW5, lNd998w15.rjljd6i, lNd998w15.osx7Pl0E(), 8);
        }
        ArrayList arrayList = rfq3aa8.oZ7qYn;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f12 = (!rfq3aa8.jAM6dcNA || rfq3aa8.oyaOvpOs) ? f10 : rfq3aa8.zPJpxWz;
            float f13 = 0.0f;
            float f14 = 0.0f;
            N1vNRFSd n1vNRFSd7 = null;
            int i23 = 0;
            while (i23 < size) {
                N1vNRFSd n1vNRFSd8 = (N1vNRFSd) arrayList.get(i23);
                float f15 = n1vNRFSd8.rD35B[i16];
                if (f15 < f13) {
                    if (rfq3aa8.oyaOvpOs) {
                        LNd998w[] lNd998wArr3 = n1vNRFSd8.kOOHmYh;
                        f13 = f13;
                        lNd998w.ivfTYNl(lNd998wArr3[i11 + 1].rjljd6i, lNd998wArr3[i11].rjljd6i, 0, 4);
                    } else {
                        f15 = 1.0f;
                    }
                    arrayList = arrayList;
                    i23++;
                    f13 = f13;
                    arrayList = arrayList;
                }
                float f16 = f15;
                if (f16 == f13) {
                    LNd998w[] lNd998wArr4 = n1vNRFSd8.kOOHmYh;
                    lNd998w.ivfTYNl(lNd998wArr4[i11 + 1].rjljd6i, lNd998wArr4[i11].rjljd6i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (n1vNRFSd7 != null) {
                        LNd998w[] lNd998wArr5 = n1vNRFSd7.kOOHmYh;
                        olb60wb.HicDZW hicDZW6 = lNd998wArr5[i11].rjljd6i;
                        int i24 = i11 + 1;
                        olb60wb.HicDZW hicDZW7 = lNd998wArr5[i24].rjljd6i;
                        LNd998w[] lNd998wArr6 = n1vNRFSd8.kOOHmYh;
                        olb60wb.HicDZW hicDZW8 = lNd998wArr6[i11].rjljd6i;
                        olb60wb.HicDZW hicDZW9 = lNd998wArr6[i24].rjljd6i;
                        olb60wb.AAnYcst aAnYcstJAM6dcNA = lNd998w.jAM6dcNA();
                        aAnYcstJAM6dcNA.q1ORKN(f14, f12, f16, hicDZW6, hicDZW7, hicDZW8, hicDZW9);
                        lNd998w.zDWsfFRp(aAnYcstJAM6dcNA);
                    }
                    n1vNRFSd7 = n1vNRFSd8;
                    f14 = f16;
                }
                i23++;
                f13 = f13;
                arrayList = arrayList;
            }
        }
        if (n1vNRFSd3 != null && (n1vNRFSd3 == n1vNRFSd4 || z20)) {
            LNd998w lNd998w16 = n1vNRFSd.kOOHmYh[i11];
            int i25 = i11 + 1;
            LNd998w lNd998w17 = n1vNRFSd2.kOOHmYh[i25];
            LNd998w lNd998w18 = lNd998w16.osx7Pl0E;
            olb60wb.HicDZW hicDZW10 = lNd998w18 != null ? lNd998w18.rjljd6i : null;
            LNd998w lNd998w19 = lNd998w17.osx7Pl0E;
            olb60wb.HicDZW hicDZW11 = lNd998w19 != null ? lNd998w19.rjljd6i : null;
            LNd998w lNd998w20 = n1vNRFSd3.kOOHmYh[i11];
            if (n1vNRFSd4 != null) {
                lNd998w17 = n1vNRFSd4.kOOHmYh[i25];
            }
            if (hicDZW10 != null && hicDZW11 != null) {
                lNd998w.eLbhX59K(lNd998w20.rjljd6i, hicDZW10, lNd998w20.osx7Pl0E(), i16 == 0 ? n1vNRFSd5.rCZ0V : n1vNRFSd5.pGHyP, hicDZW11, lNd998w17.rjljd6i, lNd998w17.osx7Pl0E(), 7);
            }
        } else {
            if (!z21 || n1vNRFSd3 == null) {
                if (z11 && n1vNRFSd3 != null) {
                    int i26 = rfq3aa8.zPJpxWz;
                    boolean z22 = i26 > 0 && rfq3aa8.rjljd6i == i26;
                    N1vNRFSd n1vNRFSd9 = n1vNRFSd3;
                    N1vNRFSd n1vNRFSd10 = n1vNRFSd9;
                    while (n1vNRFSd9 != null) {
                        N1vNRFSd n1vNRFSd11 = n1vNRFSd9.h50zL1N[i10];
                        while (n1vNRFSd11 != null && n1vNRFSd11.wZvYQ() == 8) {
                            n1vNRFSd11 = n1vNRFSd11.h50zL1N[i10];
                        }
                        if (n1vNRFSd9 != n1vNRFSd3 && n1vNRFSd9 != n1vNRFSd4 && n1vNRFSd11 != null) {
                            if (n1vNRFSd11 == n1vNRFSd4) {
                                n1vNRFSd11 = null;
                            }
                            LNd998w lNd998w21 = n1vNRFSd9.kOOHmYh[i11];
                            olb60wb.HicDZW hicDZW12 = lNd998w21.rjljd6i;
                            LNd998w lNd998w22 = lNd998w21.osx7Pl0E;
                            if (lNd998w22 != null) {
                                olb60wb.HicDZW hicDZW13 = lNd998w22.rjljd6i;
                            }
                            int i27 = i11 + 1;
                            olb60wb.HicDZW hicDZW14 = n1vNRFSd10.kOOHmYh[i27].rjljd6i;
                            int iOsx7Pl0E2 = lNd998w21.osx7Pl0E();
                            int iOsx7Pl0E3 = n1vNRFSd9.kOOHmYh[i27].osx7Pl0E();
                            if (n1vNRFSd11 != null) {
                                lNd998w2 = n1vNRFSd11.kOOHmYh[i11];
                                hicDZW = lNd998w2.rjljd6i;
                                LNd998w lNd998w23 = lNd998w2.osx7Pl0E;
                                hicDZW2 = lNd998w23 != null ? lNd998w23.rjljd6i : null;
                            } else {
                                lNd998w2 = n1vNRFSd4.kOOHmYh[i11];
                                hicDZW = lNd998w2 != null ? lNd998w2.rjljd6i : null;
                                hicDZW2 = n1vNRFSd9.kOOHmYh[i27].rjljd6i;
                            }
                            if (lNd998w2 != null) {
                                iOsx7Pl0E3 += lNd998w2.osx7Pl0E();
                            }
                            int iOsx7Pl0E4 = iOsx7Pl0E2 + n1vNRFSd10.kOOHmYh[i27].osx7Pl0E();
                            int i28 = z22 ? 8 : 4;
                            if (hicDZW12 != null && hicDZW14 != null && hicDZW != null && hicDZW2 != null) {
                                lNd998w.eLbhX59K(hicDZW12, hicDZW14, iOsx7Pl0E4, 0.5f, hicDZW, hicDZW2, iOsx7Pl0E3, i28);
                            }
                            n1vNRFSd11 = n1vNRFSd11;
                        }
                        if (n1vNRFSd9.wZvYQ() != 8) {
                            n1vNRFSd10 = n1vNRFSd9;
                        }
                        n1vNRFSd9 = n1vNRFSd11;
                    }
                    LNd998w lNd998w24 = n1vNRFSd3.kOOHmYh[i11];
                    LNd998w lNd998w25 = n1vNRFSd.kOOHmYh[i11].osx7Pl0E;
                    int i29 = i11 + 1;
                    LNd998w lNd998w26 = n1vNRFSd4.kOOHmYh[i29];
                    LNd998w lNd998w27 = n1vNRFSd2.kOOHmYh[i29].osx7Pl0E;
                    if (lNd998w25 == null) {
                        r10 = lNd998w;
                    } else {
                        if (n1vNRFSd3 != n1vNRFSd4) {
                            lNd998w.ivfTYNl(lNd998w24.rjljd6i, lNd998w25.rjljd6i, lNd998w24.osx7Pl0E(), 5);
                        } else if (lNd998w27 != null) {
                            olb60wb.LNd998w lNd998w28 = lNd998w;
                            lNd998w28.eLbhX59K(lNd998w24.rjljd6i, lNd998w25.rjljd6i, lNd998w24.osx7Pl0E(), 0.5f, lNd998w26.rjljd6i, lNd998w27.rjljd6i, lNd998w26.osx7Pl0E(), 5);
                            r10 = lNd998w28;
                        }
                        r10 = lNd998w;
                    }
                    if (lNd998w27 != null && n1vNRFSd3 != n1vNRFSd4) {
                        r10.ivfTYNl(lNd998w26.rjljd6i, lNd998w27.rjljd6i, -lNd998w26.osx7Pl0E(), 5);
                    }
                }
                if ((z21 && !z11) || n1vNRFSd3 == null || n1vNRFSd3 == n1vNRFSd4) {
                    return;
                }
                lNd998wArr = n1vNRFSd3.kOOHmYh;
                LNd998w lNd998w29 = lNd998wArr[i11];
                if (n1vNRFSd4 == null) {
                    n1vNRFSd4 = n1vNRFSd3;
                }
                i14 = i11 + 1;
                lNd998w4 = n1vNRFSd4.kOOHmYh[i14];
                lNd998w5 = lNd998w29.osx7Pl0E;
                if (lNd998w5 != null) {
                    hicDZW4 = lNd998w5.rjljd6i;
                } else {
                    hicDZW4 = null;
                }
                lNd998w6 = lNd998w4.osx7Pl0E;
                if (lNd998w6 != null) {
                    obj = lNd998w6.rjljd6i;
                } else {
                    obj = null;
                }
                if (n1vNRFSd2 != n1vNRFSd4) {
                    LNd998w lNd998w30 = n1vNRFSd2.kOOHmYh[i14].osx7Pl0E;
                    obj = lNd998w30 != null ? lNd998w30.rjljd6i : null;
                }
                if (n1vNRFSd3 == n1vNRFSd4) {
                    lNd998w4 = lNd998wArr[i14];
                }
                if (hicDZW4 != null || obj == null) {
                }
                r10.eLbhX59K(lNd998w29.rjljd6i, hicDZW4, lNd998w29.osx7Pl0E(), 0.5f, obj, lNd998w4.rjljd6i, n1vNRFSd4.kOOHmYh[i14].osx7Pl0E(), 5);
                return;
            }
            int i30 = rfq3aa8.zPJpxWz;
            boolean z23 = i30 > 0 && rfq3aa8.rjljd6i == i30;
            N1vNRFSd n1vNRFSd12 = n1vNRFSd3;
            N1vNRFSd n1vNRFSd13 = n1vNRFSd12;
            while (n1vNRFSd12 != null) {
                N1vNRFSd n1vNRFSd14 = n1vNRFSd12.h50zL1N[i16];
                while (true) {
                    if (n1vNRFSd14 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (n1vNRFSd14.wZvYQ() != 8) {
                        break;
                    } else {
                        n1vNRFSd14 = n1vNRFSd14.h50zL1N[i16];
                    }
                }
                if (n1vNRFSd14 != null || n1vNRFSd12 == n1vNRFSd4) {
                    LNd998w lNd998w31 = n1vNRFSd12.kOOHmYh[i11];
                    olb60wb.HicDZW hicDZW15 = lNd998w31.rjljd6i;
                    LNd998w lNd998w32 = lNd998w31.osx7Pl0E;
                    olb60wb.HicDZW hicDZW16 = lNd998w32 != null ? lNd998w32.rjljd6i : null;
                    if (n1vNRFSd13 != n1vNRFSd12) {
                        hicDZW16 = n1vNRFSd13.kOOHmYh[i11 + 1].rjljd6i;
                    } else if (n1vNRFSd12 == n1vNRFSd3) {
                        LNd998w lNd998w33 = n1vNRFSd.kOOHmYh[i11].osx7Pl0E;
                        hicDZW16 = lNd998w33 != null ? lNd998w33.rjljd6i : null;
                    }
                    int iOsx7Pl0E5 = lNd998w31.osx7Pl0E();
                    int i31 = i11 + 1;
                    int iOsx7Pl0E6 = n1vNRFSd12.kOOHmYh[i31].osx7Pl0E();
                    if (n1vNRFSd14 != null) {
                        lNd998w3 = n1vNRFSd14.kOOHmYh[i11];
                        hicDZW3 = lNd998w3.rjljd6i;
                    } else {
                        lNd998w3 = n1vNRFSd2.kOOHmYh[i31].osx7Pl0E;
                        hicDZW3 = lNd998w3 != null ? lNd998w3.rjljd6i : null;
                    }
                    olb60wb.HicDZW hicDZW17 = n1vNRFSd12.kOOHmYh[i31].rjljd6i;
                    if (lNd998w3 != null) {
                        iOsx7Pl0E6 += lNd998w3.osx7Pl0E();
                    }
                    int iOsx7Pl0E7 = iOsx7Pl0E5 + n1vNRFSd13.kOOHmYh[i31].osx7Pl0E();
                    if (hicDZW15 == null || hicDZW16 == null || hicDZW3 == null || hicDZW17 == null) {
                        i13 = 8;
                    } else {
                        if (n1vNRFSd12 == n1vNRFSd3) {
                            iOsx7Pl0E7 = n1vNRFSd3.kOOHmYh[i11].osx7Pl0E();
                        }
                        if (n1vNRFSd12 == n1vNRFSd4) {
                            iOsx7Pl0E6 = n1vNRFSd4.kOOHmYh[i31].osx7Pl0E();
                        }
                        n1vNRFSd14 = n1vNRFSd14;
                        i13 = 8;
                        lNd998w.eLbhX59K(hicDZW15, hicDZW16, iOsx7Pl0E7, 0.5f, hicDZW3, hicDZW17, iOsx7Pl0E6, z23 ? 8 : 5);
                    }
                    if (n1vNRFSd12.wZvYQ() != i13) {
                        n1vNRFSd13 = n1vNRFSd12;
                    }
                    i16 = i10;
                    n1vNRFSd12 = n1vNRFSd14;
                } else {
                    i13 = i12;
                }
                if (n1vNRFSd12.wZvYQ() != i13) {
                    n1vNRFSd13 = n1vNRFSd12;
                }
                i16 = i10;
                n1vNRFSd12 = n1vNRFSd14;
            }
        }
        r10 = lNd998w;
        if (z21) {
        }
        lNd998wArr = n1vNRFSd3.kOOHmYh;
        LNd998w lNd998w210 = lNd998wArr[i11];
        if (n1vNRFSd4 == null) {
            n1vNRFSd4 = n1vNRFSd3;
        }
        i14 = i11 + 1;
        lNd998w4 = n1vNRFSd4.kOOHmYh[i14];
        lNd998w5 = lNd998w210.osx7Pl0E;
        if (lNd998w5 != null) {
            hicDZW4 = lNd998w5.rjljd6i;
        } else {
            hicDZW4 = null;
        }
        lNd998w6 = lNd998w4.osx7Pl0E;
        if (lNd998w6 != null) {
            obj = lNd998w6.rjljd6i;
        } else {
            obj = null;
        }
        if (n1vNRFSd2 != n1vNRFSd4) {
            LNd998w lNd998w34 = n1vNRFSd2.kOOHmYh[i14].osx7Pl0E;
            obj = lNd998w34 != null ? lNd998w34.rjljd6i : null;
        }
        if (n1vNRFSd3 == n1vNRFSd4) {
            lNd998w4 = lNd998wArr[i14];
        }
        if (hicDZW4 != null) {
        }
    }
}
