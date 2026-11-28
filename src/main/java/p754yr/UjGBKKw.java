package p754yr;

import Ar.Bv3FS;
import Ar.GU39Hcg;
import Ar.Gyx10a;
import Ar.HicDZW;
import Ar.JQAVH;
import Ar.LNd998w;
import Ar.Lx1jI;
import Ar.N1vNRFSd;
import Ar.NUIvmoc;
import Ar.RFQ3AA8;
import Ar.SFMiYa;
import Ar.U080F;
import Ar.VI3TfJlk;
import Ar.VVpVRy;
import Ar.W7Cnq5;
import Ar.XbU7b;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import wt.MY3jR;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class UjGBKKw extends InputStream {
    public final InputStream njNibPNp;
    public final int vo5p9AUA;

    public UjGBKKw(InputStream inputStream) {
        this(inputStream, QChIE25g.eszJ2B0a(inputStream));
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    public final byte[] eszJ2B0a(byte[] bArr, int i10, int i11, String str) throws EOFException {
        if (i11 == i10) {
            return MY3jR.c1pvtY(bArr, 0, i10);
        }
        throw new EOFException("truncated " + str + " subpacket data.");
    }

    public I1KGSb0S ivfTYNl() {
        boolean z10;
        String str;
        int i10 = read();
        if (i10 < 0) {
            return null;
        }
        if (i10 < 192) {
            z10 = false;
        } else if (i10 <= 223) {
            i10 = ((i10 - 192) << 8) + this.njNibPNp.read() + 192;
            z10 = false;
        } else {
            if (i10 != 255) {
                throw new IOException("unexpected length header");
            }
            i10 = (this.njNibPNp.read() << 24) | (this.njNibPNp.read() << 16) | (this.njNibPNp.read() << 8) | this.njNibPNp.read();
            z10 = true;
        }
        int i11 = this.njNibPNp.read();
        if (i11 < 0) {
            throw new EOFException("unexpected EOF reading signature sub packet");
        }
        if (i10 <= 0 || (i10 > this.vo5p9AUA && i10 > 2048)) {
            throw new EOFException("out of range data found in signature sub packet");
        }
        int i12 = i10 - 1;
        byte[] bArrEszJ2B0a = new byte[i12];
        int iOsx7Pl0E = AAnYcst.osx7Pl0E(this.njNibPNp, bArrEszJ2B0a);
        boolean z11 = (i11 & 128) != 0;
        int i13 = i11 & 127;
        if (iOsx7Pl0E != i12) {
            if (i13 == 2) {
                str = "Signature Creation Time";
            } else if (i13 == 3) {
                str = "Signature Expiration Time";
            } else if (i13 == 9) {
                str = "Signature Key Expiration Time";
            } else {
                if (i13 != 16) {
                    throw new EOFException("truncated subpacket data.");
                }
                bArrEszJ2B0a = eszJ2B0a(bArrEszJ2B0a, 8, iOsx7Pl0E, "Issuer");
            }
            bArrEszJ2B0a = eszJ2B0a(bArrEszJ2B0a, 4, iOsx7Pl0E, str);
        }
        if (i13 == 2) {
            return new SFMiYa(z11, z10, bArrEszJ2B0a);
        }
        if (i13 == 3) {
            return new U080F(z11, z10, bArrEszJ2B0a);
        }
        if (i13 == 4) {
            return new Ar.AAnYcst(z11, z10, bArrEszJ2B0a);
        }
        if (i13 == 5) {
            return new NUIvmoc(z11, z10, bArrEszJ2B0a);
        }
        if (i13 == 7) {
            return new Bv3FS(z11, z10, bArrEszJ2B0a);
        }
        if (i13 == 9) {
            return new W7Cnq5(z11, z10, bArrEszJ2B0a);
        }
        if (i13 != 11) {
            if (i13 == 16) {
                return new XbU7b(z11, z10, bArrEszJ2B0a);
            }
            if (i13 == 25) {
                return new Lx1jI(z11, z10, bArrEszJ2B0a);
            }
            switch (i13) {
                case 20:
                    return new HicDZW(z11, z10, bArrEszJ2B0a);
                case 21:
                case 22:
                    break;
                default:
                    switch (i13) {
                        case 27:
                            return new GU39Hcg(z11, z10, bArrEszJ2B0a);
                        case 28:
                            return new Gyx10a(z11, z10, bArrEszJ2B0a);
                        case 29:
                            return new VVpVRy(z11, z10, bArrEszJ2B0a);
                        case 30:
                            return new RFQ3AA8(z11, z10, bArrEszJ2B0a);
                        case 31:
                            return new VI3TfJlk(z11, z10, bArrEszJ2B0a);
                        case 32:
                            return new Ar.MY3jR(z11, z10, bArrEszJ2B0a);
                        case 33:
                            return new N1vNRFSd(z11, z10, bArrEszJ2B0a);
                        case 34:
                            break;
                        case 35:
                            return new LNd998w(z11, z10, bArrEszJ2B0a);
                        default:
                            return new I1KGSb0S(i13, z11, z10, bArrEszJ2B0a);
                    }
                    break;
            }
        }
        return new JQAVH(i13, z11, z10, bArrEszJ2B0a);
    }

    @Override // java.io.InputStream
    public int read() {
        return this.njNibPNp.read();
    }

    public UjGBKKw(InputStream inputStream, int i10) {
        this.njNibPNp = inputStream;
        this.vo5p9AUA = i10;
    }
}
