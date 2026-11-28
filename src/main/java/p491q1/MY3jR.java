package p491q1;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static p095d1.MY3jR eszJ2B0a(List list) {
        int size = list.size() << 1;
        int i10 = size - 1;
        if (((AAnYcst) list.get(list.size() - 1)).zDWsfFRp() == null) {
            i10 = size - 2;
        }
        p095d1.MY3jR mY3jR = new p095d1.MY3jR(i10 * 12);
        int i11 = 0;
        int iAXYSYCVY = ((AAnYcst) list.get(0)).zDWsfFRp().aXYSYCVY();
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & iAXYSYCVY) != 0) {
                mY3jR.oyaOvpOs(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            AAnYcst aAnYcst = (AAnYcst) list.get(i13);
            int iAXYSYCVY2 = aAnYcst.eLbhX59K().aXYSYCVY();
            for (int i14 = 11; i14 >= 0; i14--) {
                if (((1 << i14) & iAXYSYCVY2) != 0) {
                    mY3jR.oyaOvpOs(i11);
                }
                i11++;
            }
            if (aAnYcst.zDWsfFRp() != null) {
                int iAXYSYCVY3 = aAnYcst.zDWsfFRp().aXYSYCVY();
                for (int i15 = 11; i15 >= 0; i15--) {
                    if (((1 << i15) & iAXYSYCVY3) != 0) {
                        mY3jR.oyaOvpOs(i11);
                    }
                    i11++;
                }
            }
        }
        return mY3jR;
    }
}
