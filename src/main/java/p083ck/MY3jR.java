package p083ck;

import net.one97.paytm.pluginupi.common.network.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface MY3jR {
    static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, N1vNRFSd n1vNRFSd, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        mY3jR.eszJ2B0a(n1vNRFSd, z10);
    }

    void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10);

    void onSuccess(String str);
}
