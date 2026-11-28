package j05nfv3;

import com.airbnb.lottie.CWlPQz9u;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements CWlPQz9u {
    public static final Set eszJ2B0a = new HashSet();

    @Override // com.airbnb.lottie.CWlPQz9u
    public void aXYSYCVY(String str, Throwable th2) {
        Set set = eszJ2B0a;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    @Override // com.airbnb.lottie.CWlPQz9u
    public void debug(String str) {
        eLbhX59K(str, null);
    }

    public void eLbhX59K(String str, Throwable th2) {
        boolean z10 = com.airbnb.lottie.N1vNRFSd.eszJ2B0a;
    }

    @Override // com.airbnb.lottie.CWlPQz9u
    public void error(String str, Throwable th2) {
        boolean z10 = com.airbnb.lottie.N1vNRFSd.eszJ2B0a;
    }

    @Override // com.airbnb.lottie.CWlPQz9u
    public void eszJ2B0a(String str) {
        aXYSYCVY(str, null);
    }
}
