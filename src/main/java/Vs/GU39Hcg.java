package Vs;

import java.lang.reflect.Array;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends N1vNRFSd {
    public short[][][] dNE3s;
    public short[][][] fdmP9GD;
    public short[][][] i2VlO;
    public short[][][] pz7TsV;
    public short[][][] vskcqLTQ;
    public byte[] xINpNt2d;
    public short[][][] zYD7SXW6;

    public GU39Hcg(XbU7b xbU7b, byte[] bArr) {
        super(false, xbU7b);
        int iZDWsfFRp = xbU7b.zDWsfFRp();
        int iIvfTYNl = xbU7b.ivfTYNl();
        JQAVH jqavhRjljd6i = aXYSYCVY().rjljd6i();
        JQAVH jqavh = JQAVH.CLASSIC;
        Class cls = Short.TYPE;
        if (jqavhRjljd6i != jqavh) {
            this.xINpNt2d = wt.MY3jR.c1pvtY(bArr, 0, xbU7b.aXYSYCVY());
            this.fdmP9GD = (short[][][]) Array.newInstance((Class<?>) cls, xbU7b.osx7Pl0E(), xbU7b.oZ7qYn(), xbU7b.dUI84());
            this.vskcqLTQ = (short[][][]) Array.newInstance((Class<?>) cls, xbU7b.osx7Pl0E(), xbU7b.osx7Pl0E(), xbU7b.osx7Pl0E());
            this.pz7TsV = (short[][][]) Array.newInstance((Class<?>) cls, xbU7b.osx7Pl0E(), xbU7b.osx7Pl0E(), xbU7b.dUI84());
            this.dNE3s = (short[][][]) Array.newInstance((Class<?>) cls, xbU7b.osx7Pl0E(), xbU7b.dUI84(), xbU7b.dUI84());
            this.i2VlO = (short[][][]) Array.newInstance((Class<?>) cls, xbU7b.dUI84(), xbU7b.dUI84(), xbU7b.dUI84());
            int iAXYSYCVY = xbU7b.aXYSYCVY();
            int iRjljd6i = iAXYSYCVY + HicDZW.rjljd6i(this.fdmP9GD, bArr, iAXYSYCVY, false);
            int iRjljd6i2 = iRjljd6i + HicDZW.rjljd6i(this.vskcqLTQ, bArr, iRjljd6i, true);
            int iRjljd6i3 = iRjljd6i2 + HicDZW.rjljd6i(this.pz7TsV, bArr, iRjljd6i2, false);
            int iRjljd6i4 = iRjljd6i3 + HicDZW.rjljd6i(this.dNE3s, bArr, iRjljd6i3, true);
            if (iRjljd6i4 + HicDZW.rjljd6i(this.i2VlO, bArr, iRjljd6i4, true) != bArr.length) {
                throw new IllegalArgumentException("unparsed data in key encoding");
            }
            return;
        }
        this.zYD7SXW6 = (short[][][]) Array.newInstance((Class<?>) cls, iZDWsfFRp, iIvfTYNl, iIvfTYNl);
        int i10 = 0;
        for (int i11 = 0; i11 < iIvfTYNl; i11++) {
            for (int i12 = 0; i12 < iIvfTYNl; i12++) {
                for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
                    short[][][] sArr = this.zYD7SXW6;
                    if (i11 > i12) {
                        sArr[i13][i11][i12] = 0;
                    } else {
                        sArr[i13][i11][i12] = (short) (bArr[i10] & UByte.MAX_VALUE);
                        i10++;
                    }
                }
            }
        }
    }

    public byte[] getEncoded() {
        return aXYSYCVY().rjljd6i() != JQAVH.CLASSIC ? wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(this.xINpNt2d, HicDZW.osx7Pl0E(this.fdmP9GD, false)), HicDZW.osx7Pl0E(this.vskcqLTQ, true)), HicDZW.osx7Pl0E(this.pz7TsV, false)), HicDZW.osx7Pl0E(this.dNE3s, true)), HicDZW.osx7Pl0E(this.i2VlO, true)) : HicDZW.osx7Pl0E(this.zYD7SXW6, true);
    }
}
