package p313k6;

import android.content.Context;
import com.paytm.paicommon.data.ConfigPreferenceStoreImpl;
import kotlin.jvm.internal.Intrinsics;
import p282j6.RFQ3AA8;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public LNd998w.MY3jR eszJ2B0a;

    public MY3jR(LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = sdkType;
    }

    public final RFQ3AA8 eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ConfigPreferenceStoreImpl(context, this.eszJ2B0a, false);
    }
}
