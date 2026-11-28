package f5zilcb;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static ApiException eszJ2B0a(Status status) {
        return status.fIz14cTt() ? new com.google.android.gms.common.api.JQAVH(status) : new ApiException(status);
    }
}
