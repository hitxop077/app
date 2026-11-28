package plf9c;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import t3jmd7k.GMtmhHQ;
import zo31g.N1vNRFSd;
import zo31g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    public static Metadata eLbhX59K(GMtmhHQ gMtmhHQ) {
        gMtmhHQ.jAM6dcNA(12);
        int iZDWsfFRp = (gMtmhHQ.zDWsfFRp() + gMtmhHQ.oZ7qYn(12)) - 4;
        gMtmhHQ.jAM6dcNA(44);
        gMtmhHQ.rtsRj(gMtmhHQ.oZ7qYn(12));
        gMtmhHQ.jAM6dcNA(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strQ1ORKN = null;
            if (gMtmhHQ.zDWsfFRp() >= iZDWsfFRp) {
                break;
            }
            gMtmhHQ.jAM6dcNA(48);
            int iOZ7qYn = gMtmhHQ.oZ7qYn(8);
            gMtmhHQ.jAM6dcNA(4);
            int iZDWsfFRp2 = gMtmhHQ.zDWsfFRp() + gMtmhHQ.oZ7qYn(12);
            String strQ1ORKN2 = null;
            while (gMtmhHQ.zDWsfFRp() < iZDWsfFRp2) {
                int iOZ7qYn2 = gMtmhHQ.oZ7qYn(8);
                int iOZ7qYn3 = gMtmhHQ.oZ7qYn(8);
                int iZDWsfFRp3 = gMtmhHQ.zDWsfFRp() + iOZ7qYn3;
                if (iOZ7qYn2 == 2) {
                    int iOZ7qYn4 = gMtmhHQ.oZ7qYn(16);
                    gMtmhHQ.jAM6dcNA(8);
                    if (iOZ7qYn4 == 3) {
                        while (gMtmhHQ.zDWsfFRp() < iZDWsfFRp3) {
                            strQ1ORKN = gMtmhHQ.q1ORKN(gMtmhHQ.oZ7qYn(8), com.google.common.base.N1vNRFSd.eszJ2B0a);
                            int iOZ7qYn5 = gMtmhHQ.oZ7qYn(8);
                            for (int i10 = 0; i10 < iOZ7qYn5; i10++) {
                                gMtmhHQ.rtsRj(gMtmhHQ.oZ7qYn(8));
                            }
                        }
                    }
                } else if (iOZ7qYn2 == 21) {
                    strQ1ORKN2 = gMtmhHQ.q1ORKN(iOZ7qYn3, com.google.common.base.N1vNRFSd.eszJ2B0a);
                }
                gMtmhHQ.mTWLV(iZDWsfFRp3 * 8);
            }
            gMtmhHQ.mTWLV(iZDWsfFRp2 * 8);
            if (strQ1ORKN != null && strQ1ORKN2 != null) {
                arrayList.add(new AppInfoTable(iOZ7qYn, strQ1ORKN2.length() != 0 ? strQ1ORKN.concat(strQ1ORKN2) : new String(strQ1ORKN)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // zo31g.N1vNRFSd
    public Metadata aXYSYCVY(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return eLbhX59K(new GMtmhHQ(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
