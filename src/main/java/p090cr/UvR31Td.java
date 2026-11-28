package p090cr;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UvR31Td {
    public RFQ3AA8[] aXYSYCVY = new RFQ3AA8[8];
    public int eszJ2B0a;

    public final RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY[1];
    }

    public final void eLbhX59K(int i10, RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9;
        while (true) {
            int i11 = i10 << 1;
            int i12 = i11 + 1;
            int i13 = this.eszJ2B0a;
            if (i12 > i13) {
                if (i11 > i13) {
                    break;
                }
                rfq3aa9 = this.aXYSYCVY[i11];
                Intrinsics.checkNotNull(rfq3aa9);
            } else {
                rfq3aa9 = this.aXYSYCVY[i11];
                Intrinsics.checkNotNull(rfq3aa9);
                RFQ3AA8 rfq3aa10 = this.aXYSYCVY[i12];
                Intrinsics.checkNotNull(rfq3aa10);
                if (Intrinsics.compare(0L, rfq3aa10.rjljd6i() - rfq3aa9.rjljd6i()) >= 0) {
                    rfq3aa9 = rfq3aa10;
                }
            }
            if (Intrinsics.compare(0L, rfq3aa9.rjljd6i() - rfq3aa8.rjljd6i()) <= 0) {
                break;
            }
            int i14 = rfq3aa9.oZ7qYn;
            rfq3aa9.oZ7qYn = i10;
            this.aXYSYCVY[i10] = rfq3aa9;
            i10 = i14;
        }
        this.aXYSYCVY[i10] = rfq3aa8;
        rfq3aa8.oZ7qYn = i10;
    }

    public final void eszJ2B0a(RFQ3AA8 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = this.eszJ2B0a + 1;
        this.eszJ2B0a = i10;
        RFQ3AA8[] rfq3aa8Arr = this.aXYSYCVY;
        if (i10 == rfq3aa8Arr.length) {
            RFQ3AA8[] rfq3aa8Arr2 = new RFQ3AA8[i10 * 2];
            ArraysKt.copyInto$default(rfq3aa8Arr, rfq3aa8Arr2, 0, 0, 0, 14, (Object) null);
            this.aXYSYCVY = rfq3aa8Arr2;
        }
        zDWsfFRp(i10, node);
    }

    public final void ivfTYNl(RFQ3AA8 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int i10 = node.oZ7qYn;
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i11 = this.eszJ2B0a;
        RFQ3AA8 rfq3aa8 = this.aXYSYCVY[i11];
        Intrinsics.checkNotNull(rfq3aa8);
        node.oZ7qYn = -1;
        this.aXYSYCVY[i11] = null;
        this.eszJ2B0a = i11 - 1;
        if (node == rfq3aa8) {
            return;
        }
        int iCompare = Intrinsics.compare(0L, rfq3aa8.rjljd6i() - node.rjljd6i());
        if (iCompare == 0) {
            this.aXYSYCVY[i10] = rfq3aa8;
            rfq3aa8.oZ7qYn = i10;
        } else if (iCompare < 0) {
            eLbhX59K(i10, rfq3aa8);
        } else {
            zDWsfFRp(i10, rfq3aa8);
        }
    }

    public final void zDWsfFRp(int i10, RFQ3AA8 rfq3aa8) {
        while (true) {
            int i11 = i10 >> 1;
            if (i11 == 0) {
                break;
            }
            RFQ3AA8 rfq3aa9 = this.aXYSYCVY[i11];
            Intrinsics.checkNotNull(rfq3aa9);
            if (Intrinsics.compare(0L, rfq3aa8.rjljd6i() - rfq3aa9.rjljd6i()) <= 0) {
                break;
            }
            rfq3aa9.oZ7qYn = i10;
            this.aXYSYCVY[i10] = rfq3aa9;
            i10 = i11;
        }
        this.aXYSYCVY[i10] = rfq3aa8;
        rfq3aa8.oZ7qYn = i10;
    }
}
