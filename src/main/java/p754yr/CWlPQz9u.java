package p754yr;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class CWlPQz9u extends HicDZW {
    public BgOcqi[] njNibPNp;

    public CWlPQz9u(RFQ3AA8 rfq3aa8) throws IOException {
        FsJiNjAN fsJiNjAN = new FsJiNjAN(rfq3aa8);
        Vector vector = new Vector();
        while (true) {
            BgOcqi bgOcqiIvfTYNl = fsJiNjAN.ivfTYNl();
            if (bgOcqiIvfTYNl == null) {
                break;
            } else {
                vector.addElement(bgOcqiIvfTYNl);
            }
        }
        this.njNibPNp = new BgOcqi[vector.size()];
        int i10 = 0;
        while (true) {
            BgOcqi[] bgOcqiArr = this.njNibPNp;
            if (i10 == bgOcqiArr.length) {
                return;
            }
            bgOcqiArr[i10] = (BgOcqi) vector.elementAt(i10);
            i10++;
        }
    }

    public BgOcqi[] aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (true) {
            BgOcqi[] bgOcqiArr = this.njNibPNp;
            if (i10 == bgOcqiArr.length) {
                xbU7b.rjljd6i(17, byteArrayOutputStream.toByteArray(), false);
                return;
            } else {
                bgOcqiArr[i10].eszJ2B0a(byteArrayOutputStream);
                i10++;
            }
        }
    }
}
