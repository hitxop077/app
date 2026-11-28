package gyka8qtx;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR extends AAnYcst {
    public C1389MY3jR[] aXYSYCVY;
    public boolean eLbhX59K = true;
    public final double[] eszJ2B0a;

    /* JADX INFO: renamed from: gyka8qtx.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1389MY3jR {
        public static double[] rtsRj = new double[91];
        public double aXYSYCVY;
        public double dUI84;
        public double eLbhX59K;
        public double[] eszJ2B0a;
        public double ivfTYNl;
        public boolean jAM6dcNA;
        public double mTWLV;
        public double oZ7qYn;
        public double osx7Pl0E;
        public double q1ORKN;
        public double qLLw0g;
        public boolean rJCQt16;
        public double rjljd6i;
        public double uTIfLNK0;
        public double uYRSwDm;
        public double yxejkub;
        public double zDWsfFRp;
        public double zPJpxWz;

        public C1389MY3jR(int i10, double d10, double d11, double d12, double d13, double d14, double d15) {
            this.jAM6dcNA = false;
            this.rJCQt16 = i10 == 1;
            this.eLbhX59K = d10;
            this.zDWsfFRp = d11;
            this.rjljd6i = 1.0d / (d11 - d10);
            if (3 == i10) {
                this.jAM6dcNA = true;
            }
            double d16 = d14 - d12;
            double d17 = d15 - d13;
            if (!this.jAM6dcNA && Math.abs(d16) >= 0.001d && Math.abs(d17) >= 0.001d) {
                this.eszJ2B0a = new double[101];
                boolean z10 = this.rJCQt16;
                this.zPJpxWz = d16 * ((double) (z10 ? -1 : 1));
                this.qLLw0g = d17 * ((double) (z10 ? 1 : -1));
                this.q1ORKN = z10 ? d14 : d12;
                this.uTIfLNK0 = z10 ? d13 : d15;
                eszJ2B0a(d12, d13, d14, d15);
                this.uYRSwDm = this.aXYSYCVY * this.rjljd6i;
                return;
            }
            this.jAM6dcNA = true;
            this.ivfTYNl = d12;
            this.osx7Pl0E = d14;
            this.dUI84 = d13;
            this.oZ7qYn = d15;
            double dHypot = Math.hypot(d17, d16);
            this.aXYSYCVY = dHypot;
            this.uYRSwDm = dHypot * this.rjljd6i;
            double d18 = this.zDWsfFRp;
            double d19 = this.eLbhX59K;
            this.q1ORKN = d16 / (d18 - d19);
            this.uTIfLNK0 = d17 / (d18 - d19);
        }

        public double aXYSYCVY() {
            double d10 = this.zPJpxWz * this.mTWLV;
            double dHypot = this.uYRSwDm / Math.hypot(d10, (-this.qLLw0g) * this.yxejkub);
            return this.rJCQt16 ? (-d10) * dHypot : d10 * dHypot;
        }

        public double dUI84(double d10) {
            double d11 = (d10 - this.eLbhX59K) * this.rjljd6i;
            double d12 = this.dUI84;
            return d12 + (d11 * (this.oZ7qYn - d12));
        }

        public double eLbhX59K() {
            double d10 = this.zPJpxWz * this.mTWLV;
            double d11 = (-this.qLLw0g) * this.yxejkub;
            double dHypot = this.uYRSwDm / Math.hypot(d10, d11);
            return this.rJCQt16 ? (-d11) * dHypot : d11 * dHypot;
        }

        public final void eszJ2B0a(double d10, double d11, double d12, double d13) {
            double d14 = d12 - d10;
            double d15 = d11 - d13;
            int i10 = 0;
            double dHypot = 0.0d;
            double d16 = 0.0d;
            double d17 = 0.0d;
            while (true) {
                double[] dArr = rtsRj;
                if (i10 >= dArr.length) {
                    break;
                }
                int i11 = i10;
                double radians = Math.toRadians((((double) i10) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d14;
                double dCos = Math.cos(radians) * d15;
                if (i11 > 0) {
                    dHypot += Math.hypot(dSin - d16, dCos - d17);
                    rtsRj[i11] = dHypot;
                }
                i10 = i11 + 1;
                d16 = dSin;
                d17 = dCos;
            }
            this.aXYSYCVY = dHypot;
            int i12 = 0;
            while (true) {
                double[] dArr2 = rtsRj;
                if (i12 >= dArr2.length) {
                    break;
                }
                dArr2[i12] = dArr2[i12] / dHypot;
                i12++;
            }
            int i13 = 0;
            while (true) {
                double[] dArr3 = this.eszJ2B0a;
                if (i13 >= dArr3.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(rtsRj, length);
                if (iBinarySearch >= 0) {
                    this.eszJ2B0a[i13] = ((double) iBinarySearch) / ((double) (rtsRj.length - 1));
                } else if (iBinarySearch == -1) {
                    this.eszJ2B0a[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr4 = rtsRj;
                    double d18 = dArr4[i15];
                    this.eszJ2B0a[i13] = (((double) i15) + ((length - d18) / (dArr4[i14 - 1] - d18))) / ((double) (dArr4.length - 1));
                }
                i13++;
            }
        }

        public double ivfTYNl(double d10) {
            return this.uTIfLNK0;
        }

        public double oZ7qYn() {
            return this.q1ORKN + (this.zPJpxWz * this.yxejkub);
        }

        public double osx7Pl0E(double d10) {
            double d11 = (d10 - this.eLbhX59K) * this.rjljd6i;
            double d12 = this.ivfTYNl;
            return d12 + (d11 * (this.osx7Pl0E - d12));
        }

        public void qLLw0g(double d10) {
            double dZPJpxWz = zPJpxWz((this.rJCQt16 ? this.zDWsfFRp - d10 : d10 - this.eLbhX59K) * this.rjljd6i) * 1.5707963267948966d;
            this.yxejkub = Math.sin(dZPJpxWz);
            this.mTWLV = Math.cos(dZPJpxWz);
        }

        public double rjljd6i() {
            return this.uTIfLNK0 + (this.qLLw0g * this.mTWLV);
        }

        public double zDWsfFRp(double d10) {
            return this.q1ORKN;
        }

        public double zPJpxWz(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.eszJ2B0a;
            double length = d10 * ((double) (dArr.length - 1));
            int i10 = (int) length;
            double d11 = length - ((double) i10);
            double d12 = dArr[i10];
            return d12 + (d11 * (dArr[i10 + 1] - d12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public MY3jR(int[] iArr, double[] dArr, double[][] dArr2) {
        this.eszJ2B0a = dArr;
        this.aXYSYCVY = new C1389MY3jR[dArr.length - 1];
        int i10 = 1;
        int i11 = 1;
        int i12 = 0;
        while (true) {
            C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
            if (i12 >= c1389MY3jRArr.length) {
                return;
            }
            int i13 = iArr[i12];
            int i14 = 3;
            if (i13 != 0) {
                if (i13 == 1) {
                    i10 = 1;
                    i14 = i10;
                } else {
                    if (i13 != 2) {
                        if (i13 != 3) {
                            i14 = i11;
                        } else {
                            if (i10 != 1) {
                                i10 = 1;
                            }
                            i14 = i10;
                        }
                    }
                    i10 = 2;
                    i14 = i10;
                }
            }
            double d10 = dArr[i12];
            int i15 = i12 + 1;
            double d11 = dArr[i15];
            double[] dArr3 = dArr2[i12];
            double d12 = dArr3[0];
            double d13 = dArr3[1];
            double[] dArr4 = dArr2[i15];
            c1389MY3jRArr[i12] = new C1389MY3jR(i14, d10, d11, d12, d13, dArr4[0], dArr4[1]);
            i12 = i15;
            i11 = i14;
        }
    }

    @Override // gyka8qtx.AAnYcst
    public void dUI84(double d10, double[] dArr) {
        C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
        double d11 = c1389MY3jRArr[0].eLbhX59K;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp) {
            d10 = c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp;
        }
        int i10 = 0;
        while (true) {
            C1389MY3jR[] c1389MY3jRArr2 = this.aXYSYCVY;
            if (i10 >= c1389MY3jRArr2.length) {
                return;
            }
            C1389MY3jR c1389MY3jR = c1389MY3jRArr2[i10];
            if (d10 <= c1389MY3jR.zDWsfFRp) {
                if (c1389MY3jR.jAM6dcNA) {
                    dArr[0] = c1389MY3jR.zDWsfFRp(d10);
                    dArr[1] = this.aXYSYCVY[i10].ivfTYNl(d10);
                    return;
                } else {
                    c1389MY3jR.qLLw0g(d10);
                    dArr[0] = this.aXYSYCVY[i10].aXYSYCVY();
                    dArr[1] = this.aXYSYCVY[i10].eLbhX59K();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // gyka8qtx.AAnYcst
    public double eLbhX59K(double d10, int i10) {
        double dDUI84;
        double dIvfTYNl;
        double dRjljd6i;
        double dELbhX59K;
        double dDUI85;
        double dIvfTYNl2;
        int i11 = 0;
        if (this.eLbhX59K) {
            C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
            C1389MY3jR c1389MY3jR = c1389MY3jRArr[0];
            double d11 = c1389MY3jR.eLbhX59K;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c1389MY3jR.jAM6dcNA) {
                    if (i10 == 0) {
                        dDUI85 = c1389MY3jR.osx7Pl0E(d11);
                        dIvfTYNl2 = this.aXYSYCVY[0].zDWsfFRp(d11);
                    } else {
                        dDUI85 = c1389MY3jR.dUI84(d11);
                        dIvfTYNl2 = this.aXYSYCVY[0].ivfTYNl(d11);
                    }
                    return dDUI85 + (d12 * dIvfTYNl2);
                }
                c1389MY3jR.qLLw0g(d11);
                if (i10 == 0) {
                    dRjljd6i = this.aXYSYCVY[0].oZ7qYn();
                    dELbhX59K = this.aXYSYCVY[0].aXYSYCVY();
                } else {
                    dRjljd6i = this.aXYSYCVY[0].rjljd6i();
                    dELbhX59K = this.aXYSYCVY[0].eLbhX59K();
                }
                return dRjljd6i + (d12 * dELbhX59K);
            }
            if (d10 > c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp) {
                double d13 = c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp;
                double d14 = d10 - d13;
                int length = c1389MY3jRArr.length - 1;
                if (i10 == 0) {
                    dDUI84 = c1389MY3jRArr[length].osx7Pl0E(d13);
                    dIvfTYNl = this.aXYSYCVY[length].zDWsfFRp(d13);
                } else {
                    dDUI84 = c1389MY3jRArr[length].dUI84(d13);
                    dIvfTYNl = this.aXYSYCVY[length].ivfTYNl(d13);
                }
                return dDUI84 + (d14 * dIvfTYNl);
            }
        } else {
            C1389MY3jR[] c1389MY3jRArr2 = this.aXYSYCVY;
            double d15 = c1389MY3jRArr2[0].eLbhX59K;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp) {
                d10 = c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp;
            }
        }
        while (true) {
            C1389MY3jR[] c1389MY3jRArr3 = this.aXYSYCVY;
            if (i11 >= c1389MY3jRArr3.length) {
                return Double.NaN;
            }
            C1389MY3jR c1389MY3jR2 = c1389MY3jRArr3[i11];
            if (d10 <= c1389MY3jR2.zDWsfFRp) {
                if (c1389MY3jR2.jAM6dcNA) {
                    return i10 == 0 ? c1389MY3jR2.osx7Pl0E(d10) : c1389MY3jR2.dUI84(d10);
                }
                c1389MY3jR2.qLLw0g(d10);
                return i10 == 0 ? this.aXYSYCVY[i11].oZ7qYn() : this.aXYSYCVY[i11].rjljd6i();
            }
            i11++;
        }
    }

    @Override // gyka8qtx.AAnYcst
    public void ivfTYNl(double d10, float[] fArr) {
        if (this.eLbhX59K) {
            C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
            C1389MY3jR c1389MY3jR = c1389MY3jRArr[0];
            double d11 = c1389MY3jR.eLbhX59K;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c1389MY3jR.jAM6dcNA) {
                    fArr[0] = (float) (c1389MY3jR.osx7Pl0E(d11) + (this.aXYSYCVY[0].zDWsfFRp(d11) * d12));
                    fArr[1] = (float) (this.aXYSYCVY[0].dUI84(d11) + (d12 * this.aXYSYCVY[0].ivfTYNl(d11)));
                    return;
                } else {
                    c1389MY3jR.qLLw0g(d11);
                    fArr[0] = (float) (this.aXYSYCVY[0].oZ7qYn() + (this.aXYSYCVY[0].aXYSYCVY() * d12));
                    fArr[1] = (float) (this.aXYSYCVY[0].rjljd6i() + (d12 * this.aXYSYCVY[0].eLbhX59K()));
                    return;
                }
            }
            if (d10 > c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp) {
                double d13 = c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp;
                double d14 = d10 - d13;
                int length = c1389MY3jRArr.length - 1;
                C1389MY3jR c1389MY3jR2 = c1389MY3jRArr[length];
                if (c1389MY3jR2.jAM6dcNA) {
                    fArr[0] = (float) (c1389MY3jR2.osx7Pl0E(d13) + (this.aXYSYCVY[length].zDWsfFRp(d13) * d14));
                    fArr[1] = (float) (this.aXYSYCVY[length].dUI84(d13) + (d14 * this.aXYSYCVY[length].ivfTYNl(d13)));
                    return;
                } else {
                    c1389MY3jR2.qLLw0g(d10);
                    fArr[0] = (float) this.aXYSYCVY[length].oZ7qYn();
                    fArr[1] = (float) this.aXYSYCVY[length].rjljd6i();
                    return;
                }
            }
        } else {
            C1389MY3jR[] c1389MY3jRArr2 = this.aXYSYCVY;
            double d15 = c1389MY3jRArr2[0].eLbhX59K;
            if (d10 < d15) {
                d10 = d15;
            } else if (d10 > c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp) {
                d10 = c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp;
            }
        }
        int i10 = 0;
        while (true) {
            C1389MY3jR[] c1389MY3jRArr3 = this.aXYSYCVY;
            if (i10 >= c1389MY3jRArr3.length) {
                return;
            }
            C1389MY3jR c1389MY3jR3 = c1389MY3jRArr3[i10];
            if (d10 <= c1389MY3jR3.zDWsfFRp) {
                if (c1389MY3jR3.jAM6dcNA) {
                    fArr[0] = (float) c1389MY3jR3.osx7Pl0E(d10);
                    fArr[1] = (float) this.aXYSYCVY[i10].dUI84(d10);
                    return;
                } else {
                    c1389MY3jR3.qLLw0g(d10);
                    fArr[0] = (float) this.aXYSYCVY[i10].oZ7qYn();
                    fArr[1] = (float) this.aXYSYCVY[i10].rjljd6i();
                    return;
                }
            }
            i10++;
        }
    }

    @Override // gyka8qtx.AAnYcst
    public double[] oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // gyka8qtx.AAnYcst
    public double osx7Pl0E(double d10, int i10) {
        C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
        int i11 = 0;
        double d11 = c1389MY3jRArr[0].eLbhX59K;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp) {
            d10 = c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp;
        }
        while (true) {
            C1389MY3jR[] c1389MY3jRArr2 = this.aXYSYCVY;
            if (i11 >= c1389MY3jRArr2.length) {
                return Double.NaN;
            }
            C1389MY3jR c1389MY3jR = c1389MY3jRArr2[i11];
            if (d10 <= c1389MY3jR.zDWsfFRp) {
                if (c1389MY3jR.jAM6dcNA) {
                    return i10 == 0 ? c1389MY3jR.zDWsfFRp(d10) : c1389MY3jR.ivfTYNl(d10);
                }
                c1389MY3jR.qLLw0g(d10);
                return i10 == 0 ? this.aXYSYCVY[i11].aXYSYCVY() : this.aXYSYCVY[i11].eLbhX59K();
            }
            i11++;
        }
    }

    @Override // gyka8qtx.AAnYcst
    public void zDWsfFRp(double d10, double[] dArr) {
        if (this.eLbhX59K) {
            C1389MY3jR[] c1389MY3jRArr = this.aXYSYCVY;
            C1389MY3jR c1389MY3jR = c1389MY3jRArr[0];
            double d11 = c1389MY3jR.eLbhX59K;
            if (d10 < d11) {
                double d12 = d10 - d11;
                if (c1389MY3jR.jAM6dcNA) {
                    dArr[0] = c1389MY3jR.osx7Pl0E(d11) + (this.aXYSYCVY[0].zDWsfFRp(d11) * d12);
                    dArr[1] = this.aXYSYCVY[0].dUI84(d11) + (d12 * this.aXYSYCVY[0].ivfTYNl(d11));
                    return;
                } else {
                    c1389MY3jR.qLLw0g(d11);
                    dArr[0] = this.aXYSYCVY[0].oZ7qYn() + (this.aXYSYCVY[0].aXYSYCVY() * d12);
                    dArr[1] = this.aXYSYCVY[0].rjljd6i() + (d12 * this.aXYSYCVY[0].eLbhX59K());
                    return;
                }
            }
            if (d10 > c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp) {
                double d13 = c1389MY3jRArr[c1389MY3jRArr.length - 1].zDWsfFRp;
                double d14 = d10 - d13;
                int length = c1389MY3jRArr.length - 1;
                C1389MY3jR c1389MY3jR2 = c1389MY3jRArr[length];
                if (c1389MY3jR2.jAM6dcNA) {
                    dArr[0] = c1389MY3jR2.osx7Pl0E(d13) + (this.aXYSYCVY[length].zDWsfFRp(d13) * d14);
                    dArr[1] = this.aXYSYCVY[length].dUI84(d13) + (d14 * this.aXYSYCVY[length].ivfTYNl(d13));
                    return;
                } else {
                    c1389MY3jR2.qLLw0g(d10);
                    dArr[0] = this.aXYSYCVY[length].oZ7qYn() + (this.aXYSYCVY[length].aXYSYCVY() * d14);
                    dArr[1] = this.aXYSYCVY[length].rjljd6i() + (d14 * this.aXYSYCVY[length].eLbhX59K());
                    return;
                }
            }
        } else {
            C1389MY3jR[] c1389MY3jRArr2 = this.aXYSYCVY;
            double d15 = c1389MY3jRArr2[0].eLbhX59K;
            if (d10 < d15) {
                d10 = d15;
            }
            if (d10 > c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp) {
                d10 = c1389MY3jRArr2[c1389MY3jRArr2.length - 1].zDWsfFRp;
            }
        }
        int i10 = 0;
        while (true) {
            C1389MY3jR[] c1389MY3jRArr3 = this.aXYSYCVY;
            if (i10 >= c1389MY3jRArr3.length) {
                return;
            }
            C1389MY3jR c1389MY3jR3 = c1389MY3jRArr3[i10];
            if (d10 <= c1389MY3jR3.zDWsfFRp) {
                if (c1389MY3jR3.jAM6dcNA) {
                    dArr[0] = c1389MY3jR3.osx7Pl0E(d10);
                    dArr[1] = this.aXYSYCVY[i10].dUI84(d10);
                    return;
                } else {
                    c1389MY3jR3.qLLw0g(d10);
                    dArr[0] = this.aXYSYCVY[i10].oZ7qYn();
                    dArr[1] = this.aXYSYCVY[i10].rjljd6i();
                    return;
                }
            }
            i10++;
        }
    }
}
