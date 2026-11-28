package vl88n6;

import java.io.EOFException;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p090cr.GU39Hcg;
import p090cr.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends RFQ3AA8 {
    public String bBHqyf;
    public int ca3iT;
    public final p090cr.N1vNRFSd dNE3s;
    public int i2VlO = 0;
    public final W7Cnq5 pz7TsV;
    public long zigsCJW;
    public static final GU39Hcg xnFvJEz = GU39Hcg.encodeUtf8("'\\");
    public static final GU39Hcg cOkM2 = GU39Hcg.encodeUtf8("\"\\");
    public static final GU39Hcg sRtu3PUY = GU39Hcg.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final GU39Hcg ytgMq = GU39Hcg.encodeUtf8("\n\r");
    public static final GU39Hcg lw3QOa = GU39Hcg.encodeUtf8("*/");

    public N1vNRFSd(W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            throw new NullPointerException("source == null");
        }
        this.pz7TsV = w7Cnq5;
        this.dNE3s = w7Cnq5.leZeY();
        jAM6dcNA(6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.i2VlO = 0;
        this.vo5p9AUA[0] = 8;
        this.njNibPNp = 1;
        this.dNE3s.eszJ2B0a();
        this.pz7TsV.close();
    }

    public final void cn2fu() throws EOFException {
        long jMbqfW = this.pz7TsV.mbqfW(ytgMq);
        p090cr.N1vNRFSd n1vNRFSd = this.dNE3s;
        n1vNRFSd.skip(jMbqfW != -1 ? jMbqfW + 1 : n1vNRFSd.size());
    }

    @Override // vl88n6.RFQ3AA8
    public void dUI84() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N != 4) {
            throw new MY3jR("Expected END_ARRAY but was " + rJCQt16() + " at path " + getPath());
        }
        int i10 = this.njNibPNp;
        this.njNibPNp = i10 - 1;
        int[] iArr = this.zYD7SXW6;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.i2VlO = 0;
    }

    public final void eTQUrp() throws AAnYcst {
        if (!this.xINpNt2d) {
            throw mK94T("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    public final int egsKh(boolean z10) throws AAnYcst, EOFException {
        byte bUYRSwDm;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.pz7TsV.request(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bUYRSwDm = this.dNE3s.uYRSwDm(i10);
                if (bUYRSwDm == 10 || bUYRSwDm == 32 || bUYRSwDm == 13 || bUYRSwDm == 9) {
                    i10 = i11;
                }
            }
            this.dNE3s.skip(i10);
            if (bUYRSwDm == 47) {
                if (this.pz7TsV.request(2L)) {
                    eTQUrp();
                    byte bUYRSwDm2 = this.dNE3s.uYRSwDm(1L);
                    if (bUYRSwDm2 == 42) {
                        this.dNE3s.readByte();
                        this.dNE3s.readByte();
                        if (!gbFHS2()) {
                            throw mK94T("Unterminated comment");
                        }
                    } else if (bUYRSwDm2 == 47) {
                        this.dNE3s.readByte();
                        this.dNE3s.readByte();
                        cn2fu();
                    }
                }
                return bUYRSwDm;
            }
            if (bUYRSwDm != 35) {
                return bUYRSwDm;
            }
            eTQUrp();
            cn2fu();
        }
    }

    public final String f4bPf(GU39Hcg gU39Hcg) throws AAnYcst, EOFException {
        StringBuilder sb2 = null;
        while (true) {
            long jMbqfW = this.pz7TsV.mbqfW(gU39Hcg);
            if (jMbqfW == -1) {
                throw mK94T("Unterminated string");
            }
            if (this.dNE3s.uYRSwDm(jMbqfW) != 92) {
                if (sb2 == null) {
                    String strSgCXktTD = this.dNE3s.sgCXktTD(jMbqfW);
                    this.dNE3s.readByte();
                    return strSgCXktTD;
                }
                sb2.append(this.dNE3s.sgCXktTD(jMbqfW));
                this.dNE3s.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.dNE3s.sgCXktTD(jMbqfW));
            this.dNE3s.readByte();
            sb2.append(wZvYQ());
        }
    }

    public final String fIz14cTt() {
        long jMbqfW = this.pz7TsV.mbqfW(sRtu3PUY);
        return jMbqfW != -1 ? this.dNE3s.sgCXktTD(jMbqfW) : this.dNE3s.jdF33N();
    }

    public final int gA0EO(String str, RFQ3AA8.MY3jR mY3jR) {
        int length = mY3jR.eszJ2B0a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(mY3jR.eszJ2B0a[i10])) {
                this.i2VlO = 0;
                this.gmzPK[this.njNibPNp - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final int gOqrBax() throws EOFException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.pz7TsV.request(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bUYRSwDm = this.dNE3s.uYRSwDm(i11);
            i10 = 0;
            if (bUYRSwDm != 43) {
                if (bUYRSwDm == 69 || bUYRSwDm == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bUYRSwDm != 45) {
                    if (bUYRSwDm != 46) {
                        if (bUYRSwDm < 48 || bUYRSwDm > 57) {
                            if (!z3luKc(bUYRSwDm)) {
                                break;
                            }
                            return 0;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bUYRSwDm - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bUYRSwDm - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
        if (c10 == 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
            if (!z11) {
                j11 = -j11;
            }
            this.zigsCJW = j11;
            this.dNE3s.skip(i11);
            this.i2VlO = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.ca3iT = i11;
        this.i2VlO = 17;
        return 17;
    }

    public final boolean gbFHS2() throws EOFException {
        W7Cnq5 w7Cnq5 = this.pz7TsV;
        GU39Hcg gU39Hcg = lw3QOa;
        long jYtuWpJ = w7Cnq5.ytuWpJ(gU39Hcg);
        boolean z10 = jYtuWpJ != -1;
        p090cr.N1vNRFSd n1vNRFSd = this.dNE3s;
        n1vNRFSd.skip(z10 ? jYtuWpJ + ((long) gU39Hcg.size()) : n1vNRFSd.size());
        return z10;
    }

    @Override // vl88n6.RFQ3AA8
    public void ivfTYNl() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 3) {
            jAM6dcNA(1);
            this.zYD7SXW6[this.njNibPNp - 1] = 0;
            this.i2VlO = 0;
        } else {
            throw new MY3jR("Expected BEGIN_ARRAY but was " + rJCQt16() + " at path " + getPath());
        }
    }

    public final int jdF33N() throws AAnYcst, EOFException {
        int[] iArr = this.vo5p9AUA;
        int i10 = this.njNibPNp;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iEgsKh = egsKh(true);
            this.dNE3s.readByte();
            if (iEgsKh != 44) {
                if (iEgsKh != 59) {
                    if (iEgsKh != 93) {
                        throw mK94T("Unterminated array");
                    }
                    this.i2VlO = 4;
                    return 4;
                }
                eTQUrp();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iEgsKh2 = egsKh(true);
                    this.dNE3s.readByte();
                    if (iEgsKh2 != 44) {
                        if (iEgsKh2 != 59) {
                            if (iEgsKh2 != 125) {
                                throw mK94T("Unterminated object");
                            }
                            this.i2VlO = 2;
                            return 2;
                        }
                        eTQUrp();
                    }
                }
                int iEgsKh3 = egsKh(true);
                if (iEgsKh3 == 34) {
                    this.dNE3s.readByte();
                    this.i2VlO = 13;
                    return 13;
                }
                if (iEgsKh3 == 39) {
                    this.dNE3s.readByte();
                    eTQUrp();
                    this.i2VlO = 12;
                    return 12;
                }
                if (iEgsKh3 != 125) {
                    eTQUrp();
                    if (!z3luKc((char) iEgsKh3)) {
                        throw mK94T("Expected name");
                    }
                    this.i2VlO = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw mK94T("Expected name");
                }
                this.dNE3s.readByte();
                this.i2VlO = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iEgsKh4 = egsKh(true);
                this.dNE3s.readByte();
                if (iEgsKh4 != 58) {
                    if (iEgsKh4 != 61) {
                        throw mK94T("Expected ':'");
                    }
                    eTQUrp();
                    if (this.pz7TsV.request(1L) && this.dNE3s.uYRSwDm(0L) == 62) {
                        this.dNE3s.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (egsKh(false) == -1) {
                    this.i2VlO = 18;
                    return 18;
                }
                eTQUrp();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iEgsKh5 = egsKh(true);
        if (iEgsKh5 == 34) {
            this.dNE3s.readByte();
            this.i2VlO = 9;
            return 9;
        }
        if (iEgsKh5 == 39) {
            eTQUrp();
            this.dNE3s.readByte();
            this.i2VlO = 8;
            return 8;
        }
        if (iEgsKh5 != 44 && iEgsKh5 != 59) {
            if (iEgsKh5 == 91) {
                this.dNE3s.readByte();
                this.i2VlO = 3;
                return 3;
            }
            if (iEgsKh5 != 93) {
                if (iEgsKh5 == 123) {
                    this.dNE3s.readByte();
                    this.i2VlO = 1;
                    return 1;
                }
                int iRrOpSI = rrOpSI();
                if (iRrOpSI != 0) {
                    return iRrOpSI;
                }
                int iGOqrBax = gOqrBax();
                if (iGOqrBax != 0) {
                    return iGOqrBax;
                }
                if (!z3luKc(this.dNE3s.uYRSwDm(0L))) {
                    throw mK94T("Expected value");
                }
                eTQUrp();
                this.i2VlO = 10;
                return 10;
            }
            if (i11 == 1) {
                this.dNE3s.readByte();
                this.i2VlO = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw mK94T("Unexpected value");
        }
        eTQUrp();
        this.i2VlO = 7;
        return 7;
    }

    @Override // vl88n6.RFQ3AA8
    public void n84TFkA9() throws AAnYcst, EOFException {
        if (this.fdmP9GD) {
            throw new MY3jR("Cannot skip unexpected " + rJCQt16() + " at " + getPath());
        }
        int i10 = 0;
        do {
            int iJdF33N = this.i2VlO;
            if (iJdF33N == 0) {
                iJdF33N = jdF33N();
            }
            if (iJdF33N == 3) {
                jAM6dcNA(1);
            } else {
                if (iJdF33N == 1) {
                    jAM6dcNA(3);
                } else if (iJdF33N == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new MY3jR("Expected a value but was " + rJCQt16() + " at path " + getPath());
                    }
                    this.njNibPNp--;
                } else if (iJdF33N == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new MY3jR("Expected a value but was " + rJCQt16() + " at path " + getPath());
                    }
                    this.njNibPNp--;
                } else if (iJdF33N == 14 || iJdF33N == 10) {
                    qCP0O();
                } else if (iJdF33N == 9 || iJdF33N == 13) {
                    zlPyDfl(cOkM2);
                } else if (iJdF33N == 8 || iJdF33N == 12) {
                    zlPyDfl(xnFvJEz);
                } else if (iJdF33N == 17) {
                    this.dNE3s.skip(this.ca3iT);
                } else if (iJdF33N == 18) {
                    throw new MY3jR("Expected a value but was " + rJCQt16() + " at path " + getPath());
                }
                this.i2VlO = 0;
            }
            i10++;
            this.i2VlO = 0;
        } while (i10 != 0);
        int[] iArr = this.zYD7SXW6;
        int i11 = this.njNibPNp;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.gmzPK[i11 - 1] = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
    }

    @Override // vl88n6.RFQ3AA8
    public void oZ7qYn() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N != 2) {
            throw new MY3jR("Expected END_OBJECT but was " + rJCQt16() + " at path " + getPath());
        }
        int i10 = this.njNibPNp;
        int i11 = i10 - 1;
        this.njNibPNp = i11;
        this.gmzPK[i11] = null;
        int[] iArr = this.zYD7SXW6;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.i2VlO = 0;
    }

    @Override // vl88n6.RFQ3AA8
    public void osx7Pl0E() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 1) {
            jAM6dcNA(3);
            this.i2VlO = 0;
            return;
        }
        throw new MY3jR("Expected BEGIN_OBJECT but was " + rJCQt16() + " at path " + getPath());
    }

    @Override // vl88n6.RFQ3AA8
    public void oyaOvpOs() throws AAnYcst, EOFException {
        if (this.fdmP9GD) {
            throw new MY3jR("Cannot skip unexpected " + rJCQt16() + " at " + getPath());
        }
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 14) {
            qCP0O();
        } else if (iJdF33N == 13) {
            zlPyDfl(cOkM2);
        } else if (iJdF33N == 12) {
            zlPyDfl(xnFvJEz);
        } else if (iJdF33N != 15) {
            throw new MY3jR("Expected a name but was " + rJCQt16() + " at path " + getPath());
        }
        this.i2VlO = 0;
        this.gmzPK[this.njNibPNp - 1] = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
    }

    @Override // vl88n6.RFQ3AA8
    public int q1ORKN() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 16) {
            long j10 = this.zigsCJW;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.i2VlO = 0;
                int[] iArr = this.zYD7SXW6;
                int i11 = this.njNibPNp - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new MY3jR("Expected an int but was " + this.zigsCJW + " at path " + getPath());
        }
        if (iJdF33N == 17) {
            this.bBHqyf = this.dNE3s.sgCXktTD(this.ca3iT);
        } else if (iJdF33N == 9 || iJdF33N == 8) {
            String strF4bPf = iJdF33N == 9 ? f4bPf(cOkM2) : f4bPf(xnFvJEz);
            this.bBHqyf = strF4bPf;
            try {
                int i12 = Integer.parseInt(strF4bPf);
                this.i2VlO = 0;
                int[] iArr2 = this.zYD7SXW6;
                int i13 = this.njNibPNp - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iJdF33N != 11) {
            throw new MY3jR("Expected an int but was " + rJCQt16() + " at path " + getPath());
        }
        this.i2VlO = 11;
        try {
            double d10 = Double.parseDouble(this.bBHqyf);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.bBHqyf = null;
                this.i2VlO = 0;
                int[] iArr3 = this.zYD7SXW6;
                int i15 = this.njNibPNp - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new MY3jR("Expected an int but was " + this.bBHqyf + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new MY3jR("Expected an int but was " + this.bBHqyf + " at path " + getPath());
        }
    }

    public final void qCP0O() throws EOFException {
        long jMbqfW = this.pz7TsV.mbqfW(sRtu3PUY);
        p090cr.N1vNRFSd n1vNRFSd = this.dNE3s;
        if (jMbqfW == -1) {
            jMbqfW = n1vNRFSd.size();
        }
        n1vNRFSd.skip(jMbqfW);
    }

    @Override // vl88n6.RFQ3AA8
    public double qLLw0g() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 16) {
            this.i2VlO = 0;
            int[] iArr = this.zYD7SXW6;
            int i10 = this.njNibPNp - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.zigsCJW;
        }
        if (iJdF33N == 17) {
            this.bBHqyf = this.dNE3s.sgCXktTD(this.ca3iT);
        } else if (iJdF33N == 9) {
            this.bBHqyf = f4bPf(cOkM2);
        } else if (iJdF33N == 8) {
            this.bBHqyf = f4bPf(xnFvJEz);
        } else if (iJdF33N == 10) {
            this.bBHqyf = fIz14cTt();
        } else if (iJdF33N != 11) {
            throw new MY3jR("Expected a double but was " + rJCQt16() + " at path " + getPath());
        }
        this.i2VlO = 11;
        try {
            double d10 = Double.parseDouble(this.bBHqyf);
            if (this.xINpNt2d || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.bBHqyf = null;
                this.i2VlO = 0;
                int[] iArr2 = this.zYD7SXW6;
                int i11 = this.njNibPNp - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new AAnYcst("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new MY3jR("Expected a double but was " + this.bBHqyf + " at path " + getPath());
        }
    }

    @Override // vl88n6.RFQ3AA8
    public RFQ3AA8.AAnYcst rJCQt16() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        switch (iJdF33N) {
            case 1:
                return RFQ3AA8.AAnYcst.BEGIN_OBJECT;
            case 2:
                return RFQ3AA8.AAnYcst.END_OBJECT;
            case 3:
                return RFQ3AA8.AAnYcst.BEGIN_ARRAY;
            case 4:
                return RFQ3AA8.AAnYcst.END_ARRAY;
            case 5:
            case 6:
                return RFQ3AA8.AAnYcst.BOOLEAN;
            case 7:
                return RFQ3AA8.AAnYcst.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return RFQ3AA8.AAnYcst.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return RFQ3AA8.AAnYcst.NAME;
            case 16:
            case 17:
                return RFQ3AA8.AAnYcst.NUMBER;
            case 18:
                return RFQ3AA8.AAnYcst.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // vl88n6.RFQ3AA8
    public boolean rjljd6i() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        return (iJdF33N == 2 || iJdF33N == 4 || iJdF33N == 18) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int rrOpSI() throws EOFException {
        String str;
        String str2;
        int i10;
        byte bUYRSwDm = this.dNE3s.uYRSwDm(0L);
        if (bUYRSwDm == 116 || bUYRSwDm == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bUYRSwDm == 102 || bUYRSwDm == 70) {
            str = SDKConstants.FALSE;
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bUYRSwDm != 110 && bUYRSwDm != 78) {
                return 0;
            }
            str = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.pz7TsV.request(i12)) {
                return 0;
            }
            byte bUYRSwDm2 = this.dNE3s.uYRSwDm(i11);
            if (bUYRSwDm2 != str.charAt(i11) && bUYRSwDm2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.pz7TsV.request(length + 1) && z3luKc(this.dNE3s.uYRSwDm(length))) {
            return 0;
        }
        this.dNE3s.skip(length);
        this.i2VlO = i10;
        return i10;
    }

    @Override // vl88n6.RFQ3AA8
    public int rtsRj(RFQ3AA8.MY3jR mY3jR) throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N < 12 || iJdF33N > 15) {
            return -1;
        }
        if (iJdF33N == 15) {
            return gA0EO(this.bBHqyf, mY3jR);
        }
        int iMpAwBV = this.pz7TsV.mpAwBV(mY3jR.aXYSYCVY);
        if (iMpAwBV != -1) {
            this.i2VlO = 0;
            this.gmzPK[this.njNibPNp - 1] = mY3jR.eszJ2B0a[iMpAwBV];
            return iMpAwBV;
        }
        String str = this.gmzPK[this.njNibPNp - 1];
        String strUTIfLNK0 = uTIfLNK0();
        int iGA0EO = gA0EO(strUTIfLNK0, mY3jR);
        if (iGA0EO == -1) {
            this.i2VlO = 15;
            this.bBHqyf = strUTIfLNK0;
            this.gmzPK[this.njNibPNp - 1] = str;
        }
        return iGA0EO;
    }

    public String toString() {
        return "JsonReader(" + this.pz7TsV + ")";
    }

    @Override // vl88n6.RFQ3AA8
    public String uTIfLNK0() throws AAnYcst, EOFException {
        String strF4bPf;
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 14) {
            strF4bPf = fIz14cTt();
        } else if (iJdF33N == 13) {
            strF4bPf = f4bPf(cOkM2);
        } else if (iJdF33N == 12) {
            strF4bPf = f4bPf(xnFvJEz);
        } else {
            if (iJdF33N != 15) {
                throw new MY3jR("Expected a name but was " + rJCQt16() + " at path " + getPath());
            }
            strF4bPf = this.bBHqyf;
        }
        this.i2VlO = 0;
        this.gmzPK[this.njNibPNp - 1] = strF4bPf;
        return strF4bPf;
    }

    @Override // vl88n6.RFQ3AA8
    public String uYRSwDm() throws AAnYcst, EOFException {
        String strSgCXktTD;
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 10) {
            strSgCXktTD = fIz14cTt();
        } else if (iJdF33N == 9) {
            strSgCXktTD = f4bPf(cOkM2);
        } else if (iJdF33N == 8) {
            strSgCXktTD = f4bPf(xnFvJEz);
        } else if (iJdF33N == 11) {
            strSgCXktTD = this.bBHqyf;
            this.bBHqyf = null;
        } else if (iJdF33N == 16) {
            strSgCXktTD = Long.toString(this.zigsCJW);
        } else {
            if (iJdF33N != 17) {
                throw new MY3jR("Expected a string but was " + rJCQt16() + " at path " + getPath());
            }
            strSgCXktTD = this.dNE3s.sgCXktTD(this.ca3iT);
        }
        this.i2VlO = 0;
        int[] iArr = this.zYD7SXW6;
        int i10 = this.njNibPNp - 1;
        iArr[i10] = iArr[i10] + 1;
        return strSgCXktTD;
    }

    public final char wZvYQ() throws AAnYcst, EOFException {
        int i10;
        if (!this.pz7TsV.request(1L)) {
            throw mK94T("Unterminated escape sequence");
        }
        byte b10 = this.dNE3s.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.xINpNt2d) {
                return (char) b10;
            }
            throw mK94T("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.pz7TsV.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bUYRSwDm = this.dNE3s.uYRSwDm(i11);
            char c11 = (char) (c10 << 4);
            if (bUYRSwDm >= 48 && bUYRSwDm <= 57) {
                i10 = bUYRSwDm - 48;
            } else if (bUYRSwDm >= 97 && bUYRSwDm <= 102) {
                i10 = bUYRSwDm - 87;
            } else {
                if (bUYRSwDm < 65 || bUYRSwDm > 70) {
                    throw mK94T("\\u" + this.dNE3s.sgCXktTD(4L));
                }
                i10 = bUYRSwDm - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.dNE3s.skip(4L);
        return c10;
    }

    public final boolean z3luKc(int i10) throws AAnYcst {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        eTQUrp();
        return false;
    }

    @Override // vl88n6.RFQ3AA8
    public boolean zPJpxWz() throws AAnYcst, EOFException {
        int iJdF33N = this.i2VlO;
        if (iJdF33N == 0) {
            iJdF33N = jdF33N();
        }
        if (iJdF33N == 5) {
            this.i2VlO = 0;
            int[] iArr = this.zYD7SXW6;
            int i10 = this.njNibPNp - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iJdF33N == 6) {
            this.i2VlO = 0;
            int[] iArr2 = this.zYD7SXW6;
            int i11 = this.njNibPNp - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new MY3jR("Expected a boolean but was " + rJCQt16() + " at path " + getPath());
    }

    public final void zlPyDfl(GU39Hcg gU39Hcg) throws AAnYcst, EOFException {
        while (true) {
            long jMbqfW = this.pz7TsV.mbqfW(gU39Hcg);
            if (jMbqfW == -1) {
                throw mK94T("Unterminated string");
            }
            if (this.dNE3s.uYRSwDm(jMbqfW) != 92) {
                this.dNE3s.skip(jMbqfW + 1);
                return;
            } else {
                this.dNE3s.skip(jMbqfW + 1);
                wZvYQ();
            }
        }
    }
}
