package hkpzcs0s;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JmXmcSi {
    public static vl88n6.RFQ3AA8.MY3jR eszJ2B0a = vl88n6.RFQ3AA8.MY3jR.eszJ2B0a("k");

    public static void aXYSYCVY(List list) {
        int i10;
        Object obj;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            j87p84j.MY3jR mY3jR = (j87p84j.MY3jR) list.get(i11);
            i11++;
            j87p84j.MY3jR mY3jR2 = (j87p84j.MY3jR) list.get(i11);
            mY3jR.oZ7qYn = Float.valueOf(mY3jR2.dUI84);
            if (mY3jR.eLbhX59K == null && (obj = mY3jR2.aXYSYCVY) != null) {
                mY3jR.eLbhX59K = obj;
                if (mY3jR instanceof bdf11f7.HicDZW) {
                    ((bdf11f7.HicDZW) mY3jR).zPJpxWz();
                }
            }
        }
        j87p84j.MY3jR mY3jR3 = (j87p84j.MY3jR) list.get(i10);
        if ((mY3jR3.aXYSYCVY == null || mY3jR3.eLbhX59K == null) && list.size() > 1) {
            list.remove(mY3jR3);
        }
    }

    public static List eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, com.airbnb.lottie.HicDZW hicDZW, float f10, UvR31Td uvR31Td, boolean z10) {
        vl88n6.RFQ3AA8 rfq3aa9;
        com.airbnb.lottie.HicDZW hicDZW2;
        float f11;
        UvR31Td uvR31Td2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.STRING) {
            hicDZW.eszJ2B0a("Lottie doesn't support expressions.");
            return arrayList;
        }
        rfq3aa8.osx7Pl0E();
        while (rfq3aa8.rjljd6i()) {
            if (rfq3aa8.rtsRj(eszJ2B0a) != 0) {
                rfq3aa8.n84TFkA9();
            } else if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY) {
                rfq3aa8.ivfTYNl();
                if (rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.NUMBER) {
                    vl88n6.RFQ3AA8 rfq3aa10 = rfq3aa8;
                    com.airbnb.lottie.HicDZW hicDZW3 = hicDZW;
                    float f12 = f10;
                    UvR31Td uvR31Td3 = uvR31Td;
                    boolean z12 = z10;
                    j87p84j.MY3jR mY3jRELbhX59K = AXWzg4r.eLbhX59K(rfq3aa10, hicDZW3, f12, uvR31Td3, false, z12);
                    rfq3aa9 = rfq3aa10;
                    hicDZW2 = hicDZW3;
                    f11 = f12;
                    uvR31Td2 = uvR31Td3;
                    z11 = z12;
                    arrayList.add(mY3jRELbhX59K);
                } else {
                    rfq3aa9 = rfq3aa8;
                    hicDZW2 = hicDZW;
                    f11 = f10;
                    uvR31Td2 = uvR31Td;
                    z11 = z10;
                    while (rfq3aa9.rjljd6i()) {
                        arrayList.add(AXWzg4r.eLbhX59K(rfq3aa9, hicDZW2, f11, uvR31Td2, true, z11));
                    }
                }
                rfq3aa9.dUI84();
                rfq3aa8 = rfq3aa9;
                hicDZW = hicDZW2;
                f10 = f11;
                uvR31Td = uvR31Td2;
                z10 = z11;
            } else {
                vl88n6.RFQ3AA8 rfq3aa11 = rfq3aa8;
                arrayList.add(AXWzg4r.eLbhX59K(rfq3aa11, hicDZW, f10, uvR31Td, false, z10));
                rfq3aa8 = rfq3aa11;
            }
        }
        rfq3aa8.oZ7qYn();
        aXYSYCVY(arrayList);
        return arrayList;
    }
}
