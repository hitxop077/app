package rygu31;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends VI3TfJlk {
    public int q1ORKN;
    public ArrayList qLLw0g;

    public RFQ3AA8(nxhfvpq.N1vNRFSd n1vNRFSd, int i10) {
        super(n1vNRFSd);
        this.qLLw0g = new ArrayList();
        this.osx7Pl0E = i10;
        rJCQt16();
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // rygu31.VI3TfJlk, rygu31.LNd998w
    public void eszJ2B0a(LNd998w lNd998w) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.oZ7qYn.zPJpxWz && this.rjljd6i.zPJpxWz) {
            nxhfvpq.N1vNRFSd n1vNRFSdYdGaB1bU = this.aXYSYCVY.ydGaB1bU();
            boolean zFxjjp3L = n1vNRFSdYdGaB1bU instanceof nxhfvpq.XbU7b ? ((nxhfvpq.XbU7b) n1vNRFSdYdGaB1bU).fxjjp3L() : false;
            int i20 = this.rjljd6i.dUI84 - this.oZ7qYn.dUI84;
            int size = this.qLLw0g.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (((VI3TfJlk) this.qLLw0g.get(i21)).aXYSYCVY.wZvYQ() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (((VI3TfJlk) this.qLLw0g.get(i23)).aXYSYCVY.wZvYQ() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zFxjjp3L;
                    f10 = 0.0f;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    VI3TfJlk vI3TfJlk = (VI3TfJlk) this.qLLw0g.get(i25);
                    if (vI3TfJlk.aXYSYCVY.wZvYQ() == i11) {
                        z11 = zFxjjp3L;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += vI3TfJlk.oZ7qYn.osx7Pl0E;
                        }
                        W7Cnq5 w7Cnq5 = vI3TfJlk.ivfTYNl;
                        int i27 = w7Cnq5.dUI84;
                        boolean z12 = vI3TfJlk.zDWsfFRp != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.osx7Pl0E;
                            if (i28 == 0 && !vI3TfJlk.aXYSYCVY.ivfTYNl.ivfTYNl.zPJpxWz) {
                                return;
                            }
                            if (i28 == 1 && !vI3TfJlk.aXYSYCVY.osx7Pl0E.ivfTYNl.zPJpxWz) {
                                return;
                            } else {
                                z11 = zFxjjp3L;
                            }
                        } else {
                            z11 = zFxjjp3L;
                            if (vI3TfJlk.eszJ2B0a == 1 && i24 == 0) {
                                i27 = w7Cnq5.uTIfLNK0;
                                i14++;
                            } else if (w7Cnq5.zPJpxWz) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = vI3TfJlk.aXYSYCVY.rD35B[this.osx7Pl0E];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -vI3TfJlk.rjljd6i.osx7Pl0E;
                        }
                    }
                    i25++;
                    zFxjjp3L = z11;
                    i11 = 8;
                }
                z10 = zFxjjp3L;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zFxjjp3L = z10;
                    i11 = 8;
                }
            }
            int i29 = this.oZ7qYn.dUI84;
            if (z10) {
                i29 = this.rjljd6i.dUI84;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    VI3TfJlk vI3TfJlk2 = (VI3TfJlk) this.qLLw0g.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (vI3TfJlk2.aXYSYCVY.wZvYQ() != 8 && vI3TfJlk2.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                        W7Cnq5 w7Cnq6 = vI3TfJlk2.ivfTYNl;
                        if (w7Cnq6.zPJpxWz) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((vI3TfJlk2.aXYSYCVY.rD35B[this.osx7Pl0E] * f15) / f11) + f16) : i30;
                            if (this.osx7Pl0E == 0) {
                                nxhfvpq.N1vNRFSd n1vNRFSd = vI3TfJlk2.aXYSYCVY;
                                i18 = n1vNRFSd.eTQUrp;
                                i19 = n1vNRFSd.mK94T;
                            } else {
                                nxhfvpq.N1vNRFSd n1vNRFSd2 = vI3TfJlk2.aXYSYCVY;
                                i18 = n1vNRFSd2.jdF33N;
                                i19 = n1vNRFSd2.wtGiK9b;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, vI3TfJlk2.eszJ2B0a == 1 ? Math.min(i34, w7Cnq6.uTIfLNK0) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            vI3TfJlk2.ivfTYNl.zDWsfFRp(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i36 = i32;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        VI3TfJlk vI3TfJlk3 = (VI3TfJlk) this.qLLw0g.get(i37);
                        if (vI3TfJlk3.aXYSYCVY.wZvYQ() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += vI3TfJlk3.oZ7qYn.osx7Pl0E;
                            }
                            i13 += vI3TfJlk3.ivfTYNl.dUI84;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -vI3TfJlk3.rjljd6i.osx7Pl0E;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.q1ORKN == 2 && i36 == 0) {
                    i16 = 0;
                    this.q1ORKN = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.q1ORKN = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.q1ORKN = i17;
            }
            int i38 = this.q1ORKN;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i39 = i16;
                }
                int i40 = i15;
                while (i16 < size) {
                    VI3TfJlk vI3TfJlk4 = (VI3TfJlk) this.qLLw0g.get(z10 ? size - (i16 + 1) : i16);
                    if (vI3TfJlk4.aXYSYCVY.wZvYQ() == 8) {
                        vI3TfJlk4.oZ7qYn.zDWsfFRp(i40);
                        vI3TfJlk4.rjljd6i.zDWsfFRp(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - vI3TfJlk4.oZ7qYn.osx7Pl0E : i40 + vI3TfJlk4.oZ7qYn.osx7Pl0E;
                        }
                        if (z10) {
                            vI3TfJlk4.rjljd6i.zDWsfFRp(i40);
                        } else {
                            vI3TfJlk4.oZ7qYn.zDWsfFRp(i40);
                        }
                        W7Cnq5 w7Cnq7 = vI3TfJlk4.ivfTYNl;
                        int i41 = w7Cnq7.dUI84;
                        if (vI3TfJlk4.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && vI3TfJlk4.eszJ2B0a == 1) {
                            i41 = w7Cnq7.uTIfLNK0;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            vI3TfJlk4.oZ7qYn.zDWsfFRp(i40);
                        } else {
                            vI3TfJlk4.rjljd6i.zDWsfFRp(i40);
                        }
                        vI3TfJlk4.dUI84 = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-vI3TfJlk4.rjljd6i.osx7Pl0E) : i40 + (-vI3TfJlk4.rjljd6i.osx7Pl0E);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = i16;
                }
                int i43 = i15;
                while (i16 < size) {
                    VI3TfJlk vI3TfJlk5 = (VI3TfJlk) this.qLLw0g.get(z10 ? size - (i16 + 1) : i16);
                    if (vI3TfJlk5.aXYSYCVY.wZvYQ() == 8) {
                        vI3TfJlk5.oZ7qYn.zDWsfFRp(i43);
                        vI3TfJlk5.rjljd6i.zDWsfFRp(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - vI3TfJlk5.oZ7qYn.osx7Pl0E : i44 + vI3TfJlk5.oZ7qYn.osx7Pl0E;
                        }
                        if (z10) {
                            vI3TfJlk5.rjljd6i.zDWsfFRp(i44);
                        } else {
                            vI3TfJlk5.oZ7qYn.zDWsfFRp(i44);
                        }
                        W7Cnq5 w7Cnq8 = vI3TfJlk5.ivfTYNl;
                        int iMin = w7Cnq8.dUI84;
                        if (vI3TfJlk5.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && vI3TfJlk5.eszJ2B0a == 1) {
                            iMin = Math.min(iMin, w7Cnq8.uTIfLNK0);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            vI3TfJlk5.oZ7qYn.zDWsfFRp(i43);
                        } else {
                            vI3TfJlk5.rjljd6i.zDWsfFRp(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-vI3TfJlk5.rjljd6i.osx7Pl0E) : i43 + (-vI3TfJlk5.rjljd6i.osx7Pl0E);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fETQUrp = this.osx7Pl0E == 0 ? this.aXYSYCVY.eTQUrp() : this.aXYSYCVY.gOqrBax();
                if (z10) {
                    fETQUrp = 1.0f - fETQUrp;
                }
                int i45 = (int) (((i20 - i13) * fETQUrp) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = i16;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    VI3TfJlk vI3TfJlk6 = (VI3TfJlk) this.qLLw0g.get(z10 ? size - (i16 + 1) : i16);
                    if (vI3TfJlk6.aXYSYCVY.wZvYQ() == 8) {
                        vI3TfJlk6.oZ7qYn.zDWsfFRp(i46);
                        vI3TfJlk6.rjljd6i.zDWsfFRp(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - vI3TfJlk6.oZ7qYn.osx7Pl0E : i46 + vI3TfJlk6.oZ7qYn.osx7Pl0E;
                        }
                        if (z10) {
                            vI3TfJlk6.rjljd6i.zDWsfFRp(i46);
                        } else {
                            vI3TfJlk6.oZ7qYn.zDWsfFRp(i46);
                        }
                        W7Cnq5 w7Cnq9 = vI3TfJlk6.ivfTYNl;
                        int i47 = w7Cnq9.dUI84;
                        if (vI3TfJlk6.zDWsfFRp == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && vI3TfJlk6.eszJ2B0a == 1) {
                            i47 = w7Cnq9.uTIfLNK0;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            vI3TfJlk6.oZ7qYn.zDWsfFRp(i46);
                        } else {
                            vI3TfJlk6.rjljd6i.zDWsfFRp(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-vI3TfJlk6.rjljd6i.osx7Pl0E) : i46 + (-vI3TfJlk6.rjljd6i.osx7Pl0E);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // rygu31.VI3TfJlk
    public void ivfTYNl() {
        for (int i10 = 0; i10 < this.qLLw0g.size(); i10++) {
            ((VI3TfJlk) this.qLLw0g.get(i10)).ivfTYNl();
        }
    }

    public final nxhfvpq.N1vNRFSd jAM6dcNA() {
        for (int i10 = 0; i10 < this.qLLw0g.size(); i10++) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) this.qLLw0g.get(i10);
            if (vI3TfJlk.aXYSYCVY.wZvYQ() != 8) {
                return vI3TfJlk.aXYSYCVY;
            }
        }
        return null;
    }

    @Override // rygu31.VI3TfJlk
    public void osx7Pl0E() {
        this.eLbhX59K = null;
        Iterator it2 = this.qLLw0g.iterator();
        while (it2.hasNext()) {
            ((VI3TfJlk) it2.next()).osx7Pl0E();
        }
    }

    public final void rJCQt16() {
        nxhfvpq.N1vNRFSd n1vNRFSd;
        nxhfvpq.N1vNRFSd n1vNRFSd2 = this.aXYSYCVY;
        nxhfvpq.N1vNRFSd n1vNRFSdANB31q = n1vNRFSd2.aNB31q(this.osx7Pl0E);
        while (true) {
            nxhfvpq.N1vNRFSd n1vNRFSd3 = n1vNRFSdANB31q;
            n1vNRFSd = n1vNRFSd2;
            n1vNRFSd2 = n1vNRFSd3;
            if (n1vNRFSd2 == null) {
                break;
            } else {
                n1vNRFSdANB31q = n1vNRFSd2.aNB31q(this.osx7Pl0E);
            }
        }
        this.aXYSYCVY = n1vNRFSd;
        this.qLLw0g.add(n1vNRFSd.sVizei(this.osx7Pl0E));
        nxhfvpq.N1vNRFSd n1vNRFSdSgXstV = n1vNRFSd.sgXstV(this.osx7Pl0E);
        while (n1vNRFSdSgXstV != null) {
            this.qLLw0g.add(n1vNRFSdSgXstV.sVizei(this.osx7Pl0E));
            n1vNRFSdSgXstV = n1vNRFSdSgXstV.sgXstV(this.osx7Pl0E);
        }
        for (VI3TfJlk vI3TfJlk : this.qLLw0g) {
            int i10 = this.osx7Pl0E;
            if (i10 == 0) {
                vI3TfJlk.aXYSYCVY.eLbhX59K = this;
            } else if (i10 == 1) {
                vI3TfJlk.aXYSYCVY.zDWsfFRp = this;
            }
        }
        if (this.osx7Pl0E == 0 && ((nxhfvpq.XbU7b) this.aXYSYCVY.ydGaB1bU()).fxjjp3L() && this.qLLw0g.size() > 1) {
            ArrayList arrayList = this.qLLw0g;
            this.aXYSYCVY = ((VI3TfJlk) arrayList.get(arrayList.size() - 1)).aXYSYCVY;
        }
        this.q1ORKN = this.osx7Pl0E == 0 ? this.aXYSYCVY.nyeBEo() : this.aXYSYCVY.bzHsCEa();
    }

    public final nxhfvpq.N1vNRFSd rtsRj() {
        for (int size = this.qLLw0g.size() - 1; size >= 0; size--) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) this.qLLw0g.get(size);
            if (vI3TfJlk.aXYSYCVY.wZvYQ() != 8) {
                return vI3TfJlk.aXYSYCVY;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.osx7Pl0E == 0 ? "horizontal : " : "vertical : ");
        for (VI3TfJlk vI3TfJlk : this.qLLw0g) {
            sb2.append("<");
            sb2.append(vI3TfJlk);
            sb2.append("> ");
        }
        return sb2.toString();
    }

    @Override // rygu31.VI3TfJlk
    public boolean uTIfLNK0() {
        int size = this.qLLw0g.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((VI3TfJlk) this.qLLw0g.get(i10)).uTIfLNK0()) {
                return false;
            }
        }
        return true;
    }

    @Override // rygu31.VI3TfJlk
    public void zDWsfFRp() {
        Iterator it2 = this.qLLw0g.iterator();
        while (it2.hasNext()) {
            ((VI3TfJlk) it2.next()).zDWsfFRp();
        }
        int size = this.qLLw0g.size();
        if (size < 1) {
            return;
        }
        nxhfvpq.N1vNRFSd n1vNRFSd = ((VI3TfJlk) this.qLLw0g.get(0)).aXYSYCVY;
        nxhfvpq.N1vNRFSd n1vNRFSd2 = ((VI3TfJlk) this.qLLw0g.get(size - 1)).aXYSYCVY;
        if (this.osx7Pl0E == 0) {
            nxhfvpq.LNd998w lNd998w = n1vNRFSd.sVizei;
            nxhfvpq.LNd998w lNd998w2 = n1vNRFSd2.rrOpSI;
            XbU7b xbU7bRjljd6i = rjljd6i(lNd998w, 0);
            int iOsx7Pl0E = lNd998w.osx7Pl0E();
            nxhfvpq.N1vNRFSd n1vNRFSdJAM6dcNA = jAM6dcNA();
            if (n1vNRFSdJAM6dcNA != null) {
                iOsx7Pl0E = n1vNRFSdJAM6dcNA.sVizei.osx7Pl0E();
            }
            if (xbU7bRjljd6i != null) {
                aXYSYCVY(this.oZ7qYn, xbU7bRjljd6i, iOsx7Pl0E);
            }
            XbU7b xbU7bRjljd6i2 = rjljd6i(lNd998w2, 0);
            int iOsx7Pl0E2 = lNd998w2.osx7Pl0E();
            nxhfvpq.N1vNRFSd n1vNRFSdRtsRj = rtsRj();
            if (n1vNRFSdRtsRj != null) {
                iOsx7Pl0E2 = n1vNRFSdRtsRj.rrOpSI.osx7Pl0E();
            }
            if (xbU7bRjljd6i2 != null) {
                aXYSYCVY(this.rjljd6i, xbU7bRjljd6i2, -iOsx7Pl0E2);
            }
        } else {
            nxhfvpq.LNd998w lNd998w3 = n1vNRFSd.m7KrVcu;
            nxhfvpq.LNd998w lNd998w4 = n1vNRFSd2.hOK23P5;
            XbU7b xbU7bRjljd6i3 = rjljd6i(lNd998w3, 1);
            int iOsx7Pl0E3 = lNd998w3.osx7Pl0E();
            nxhfvpq.N1vNRFSd n1vNRFSdJAM6dcNA2 = jAM6dcNA();
            if (n1vNRFSdJAM6dcNA2 != null) {
                iOsx7Pl0E3 = n1vNRFSdJAM6dcNA2.m7KrVcu.osx7Pl0E();
            }
            if (xbU7bRjljd6i3 != null) {
                aXYSYCVY(this.oZ7qYn, xbU7bRjljd6i3, iOsx7Pl0E3);
            }
            XbU7b xbU7bRjljd6i4 = rjljd6i(lNd998w4, 1);
            int iOsx7Pl0E4 = lNd998w4.osx7Pl0E();
            nxhfvpq.N1vNRFSd n1vNRFSdRtsRj2 = rtsRj();
            if (n1vNRFSdRtsRj2 != null) {
                iOsx7Pl0E4 = n1vNRFSdRtsRj2.hOK23P5.osx7Pl0E();
            }
            if (xbU7bRjljd6i4 != null) {
                aXYSYCVY(this.rjljd6i, xbU7bRjljd6i4, -iOsx7Pl0E4);
            }
        }
        this.oZ7qYn.eszJ2B0a = this;
        this.rjljd6i.eszJ2B0a = this;
    }

    @Override // rygu31.VI3TfJlk
    public long zPJpxWz() {
        int size = this.qLLw0g.size();
        long jZPJpxWz = 0;
        for (int i10 = 0; i10 < size; i10++) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) this.qLLw0g.get(i10);
            jZPJpxWz = jZPJpxWz + ((long) vI3TfJlk.oZ7qYn.osx7Pl0E) + vI3TfJlk.zPJpxWz() + ((long) vI3TfJlk.rjljd6i.osx7Pl0E);
        }
        return jZPJpxWz;
    }
}
