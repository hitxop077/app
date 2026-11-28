package p325ki;

import com.paytm.network.ApiRequestPriority;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(AAnYcst aAnYcst, boolean z10, boolean z11, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchUthMetadataAPI");
            }
            if ((i10 & 16) != 0) {
                str3 = null;
            }
            String str4 = str3;
            if ((i10 & 32) != 0) {
                apiRequestPriority = ApiRequestPriority.NORMAL;
            }
            return aAnYcst.eszJ2B0a(z10, z11, str, str2, str4, apiRequestPriority, continuation);
        }
    }

    Object eszJ2B0a(boolean z10, boolean z11, String str, String str2, String str3, ApiRequestPriority apiRequestPriority, Continuation continuation);
}
