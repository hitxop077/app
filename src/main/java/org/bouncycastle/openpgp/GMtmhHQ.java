package org.bouncycastle.openpgp;

import p754yr.BgOcqi;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ {
    public BgOcqi[] eszJ2B0a;

    public GMtmhHQ(BgOcqi[] bgOcqiArr) {
        this.eszJ2B0a = bgOcqiArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GMtmhHQ)) {
            return false;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
        if (gMtmhHQ.eszJ2B0a.length != this.eszJ2B0a.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            BgOcqi[] bgOcqiArr = this.eszJ2B0a;
            if (i10 == bgOcqiArr.length) {
                return true;
            }
            if (!gMtmhHQ.eszJ2B0a[i10].equals(bgOcqiArr[i10])) {
                return false;
            }
            i10++;
        }
    }

    public int hashCode() {
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            BgOcqi[] bgOcqiArr = this.eszJ2B0a;
            if (i10 == bgOcqiArr.length) {
                return iHashCode;
            }
            iHashCode ^= bgOcqiArr[i10].hashCode();
            i10++;
        }
    }
}
