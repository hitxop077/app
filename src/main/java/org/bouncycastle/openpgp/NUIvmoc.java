package org.bouncycastle.openpgp;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import p754yr.Kuh1mAB7;
import p754yr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc {
    public static final int[] qLLw0g = {19, 18, 17, 16, 31};
    public YcaGN aXYSYCVY;
    public List dUI84;
    public List eLbhX59K;
    public p754yr.AliKj1I eszJ2B0a;
    public List ivfTYNl;
    public long oZ7qYn;
    public List osx7Pl0E;
    public byte[] rjljd6i;
    public List zDWsfFRp;
    public int zPJpxWz;

    public NUIvmoc(p754yr.AliKj1I aliKj1I, YcaGN ycaGN, List list, Es.MY3jR mY3jR) {
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new ArrayList();
        this.ivfTYNl = new ArrayList();
        this.osx7Pl0E = new ArrayList();
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = ycaGN;
        this.dUI84 = list;
        ivfTYNl(mY3jR);
    }

    public long aXYSYCVY() {
        return this.oZ7qYn;
    }

    public p754yr.AliKj1I eLbhX59K() {
        return this.eszJ2B0a;
    }

    public int eszJ2B0a() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final void ivfTYNl(Es.MY3jR mY3jR) {
        int iN84TFkA9;
        BigInteger bigIntegerELbhX59K;
        p754yr.GMtmhHQ gMtmhHQ;
        p754yr.LNd998w lNd998wZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
        this.rjljd6i = mY3jR.eszJ2B0a(this.eszJ2B0a);
        if (this.eszJ2B0a.ivfTYNl() > 3) {
            byte[] bArr = this.rjljd6i;
            this.oZ7qYn = (((long) (bArr[bArr.length - 3] & UByte.MAX_VALUE)) << 16) | (((long) (bArr[bArr.length - 8] & UByte.MAX_VALUE)) << 56) | (((long) (bArr[bArr.length - 7] & UByte.MAX_VALUE)) << 48) | (((long) (bArr[bArr.length - 6] & UByte.MAX_VALUE)) << 40) | (((long) (bArr[bArr.length - 5] & UByte.MAX_VALUE)) << 32) | (((long) (bArr[bArr.length - 4] & UByte.MAX_VALUE)) << 24) | (((long) (bArr[bArr.length - 2] & UByte.MAX_VALUE)) << 8) | ((long) (bArr[bArr.length - 1] & UByte.MAX_VALUE));
            if (lNd998wZDWsfFRp instanceof p754yr.GMtmhHQ) {
                gMtmhHQ = (p754yr.GMtmhHQ) lNd998wZDWsfFRp;
            } else {
                if (lNd998wZDWsfFRp instanceof p754yr.JQAVH) {
                    bigIntegerELbhX59K = ((p754yr.JQAVH) lNd998wZDWsfFRp).eLbhX59K();
                } else if (lNd998wZDWsfFRp instanceof p754yr.NUIvmoc) {
                    bigIntegerELbhX59K = ((p754yr.NUIvmoc) lNd998wZDWsfFRp).eLbhX59K();
                } else {
                    if (!(lNd998wZDWsfFRp instanceof p754yr.SFMiYa)) {
                        return;
                    }
                    p725xr.GU39Hcg gU39HcgZDWsfFRp = p725xr.RFQ3AA8.zDWsfFRp(((p754yr.SFMiYa) lNd998wZDWsfFRp).aXYSYCVY());
                    iN84TFkA9 = gU39HcgZDWsfFRp != null ? gU39HcgZDWsfFRp.zDWsfFRp().n84TFkA9() : -1;
                }
                iN84TFkA9 = bigIntegerELbhX59K.bitLength();
            }
            this.zPJpxWz = iN84TFkA9;
        }
        gMtmhHQ = (p754yr.GMtmhHQ) lNd998wZDWsfFRp;
        this.oZ7qYn = gMtmhHQ.aXYSYCVY().longValue();
        bigIntegerELbhX59K = gMtmhHQ.aXYSYCVY();
        iN84TFkA9 = bigIntegerELbhX59K.bitLength();
        this.zPJpxWz = iN84TFkA9;
    }

    public Iterator zDWsfFRp() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != this.zDWsfFRp.size(); i10++) {
            if (this.zDWsfFRp.get(i10) instanceof Kuh1mAB7) {
                arrayList.add(((Kuh1mAB7) this.zDWsfFRp.get(i10)).aXYSYCVY());
            }
        }
        return arrayList.iterator();
    }

    public NUIvmoc(p754yr.AliKj1I aliKj1I, YcaGN ycaGN, List list, List list2, List list3, List list4, Es.MY3jR mY3jR) {
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new ArrayList();
        this.ivfTYNl = new ArrayList();
        new ArrayList();
        this.dUI84 = null;
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = ycaGN;
        this.eLbhX59K = list;
        this.zDWsfFRp = list2;
        this.ivfTYNl = list3;
        this.osx7Pl0E = list4;
        ivfTYNl(mY3jR);
    }
}
