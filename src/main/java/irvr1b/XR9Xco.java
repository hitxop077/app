package irvr1b;

import androidx.camera.core.impl.SiyNFU;
import java.util.ArrayList;
import nuw20tz.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static boolean aXYSYCVY(SiyNFU siyNFU, int... iArr) {
        if (siyNFU == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return siyNFU.eszJ2B0a().containsAll(arrayList);
    }

    public static UjGBKKw eszJ2B0a(SiyNFU siyNFU, UjGBKKw ujGBKKw) {
        boolean z10;
        if (siyNFU == null) {
            return ujGBKKw;
        }
        UjGBKKw.MY3jR mY3jR = new UjGBKKw.MY3jR(ujGBKKw);
        boolean z11 = true;
        if (ujGBKKw.eLbhX59K().isEmpty() || aXYSYCVY(siyNFU, 1, 2)) {
            z10 = false;
        } else {
            mY3jR.zDWsfFRp(1);
            z10 = true;
        }
        if (!ujGBKKw.aXYSYCVY().isEmpty() && !aXYSYCVY(siyNFU, 3)) {
            mY3jR.zDWsfFRp(2);
            z10 = true;
        }
        if (ujGBKKw.zDWsfFRp().isEmpty() || aXYSYCVY(siyNFU, 4)) {
            z11 = z10;
        } else {
            mY3jR.zDWsfFRp(4);
        }
        if (!z11) {
            return ujGBKKw;
        }
        UjGBKKw ujGBKKwAXYSYCVY = mY3jR.aXYSYCVY();
        if (ujGBKKwAXYSYCVY.eLbhX59K().isEmpty() && ujGBKKwAXYSYCVY.aXYSYCVY().isEmpty() && ujGBKKwAXYSYCVY.zDWsfFRp().isEmpty()) {
            return null;
        }
        return mY3jR.aXYSYCVY();
    }
}
