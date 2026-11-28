package net.one97.paytm.passbook.uthlisting.data.repo;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(GU39Hcg gU39Hcg, String str, String str2, boolean z10, String str3, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDeltaTransactionData");
            }
            if ((i10 & 2) != 0) {
                str2 = "-1";
            }
            String str4 = str2;
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            return gU39Hcg.eszJ2B0a(str, str4, z11, str3, continuation);
        }
    }

    Object eszJ2B0a(String str, String str2, boolean z10, String str3, Continuation continuation);
}
