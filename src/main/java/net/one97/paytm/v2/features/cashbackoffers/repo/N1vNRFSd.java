package net.one97.paytm.v2.features.cashbackoffers.repo;

import androidx.lifecycle.ZKBAd;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public interface N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ ZKBAd eszJ2B0a(N1vNRFSd n1vNRFSd, String str, String str2, String str3, HashMap map, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCardOfferDataList");
            }
            if ((i10 & 8) != 0) {
                map = null;
            }
            return n1vNRFSd.eszJ2B0a(str, str2, str3, map);
        }
    }

    ZKBAd eszJ2B0a(String str, String str2, String str3, HashMap map);
}
