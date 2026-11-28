package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final int aXYSYCVY(androidx.compose.runtime.collection.AAnYcst aAnYcst, int i10) {
        int iBsO5Vo = aAnYcst.bsO5Vo() - 1;
        int i11 = 0;
        while (i11 < iBsO5Vo) {
            int i12 = ((iBsO5Vo - i11) / 2) + i11;
            int iAXYSYCVY = ((LNd998w.MY3jR) aAnYcst.oyaOvpOs()[i12]).aXYSYCVY();
            if (iAXYSYCVY != i10) {
                if (iAXYSYCVY < i10) {
                    i11 = i12 + 1;
                    if (i10 < ((LNd998w.MY3jR) aAnYcst.oyaOvpOs()[i11]).aXYSYCVY()) {
                    }
                } else {
                    iBsO5Vo = i12 - 1;
                }
            }
            return i12;
        }
        return i11;
    }
}
