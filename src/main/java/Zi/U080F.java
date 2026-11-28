package Zi;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F extends MY3jR {
    public Bundle aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U080F(Bundle phoenixSDKParamsBundle) {
        super(phoenixSDKParamsBundle);
        Intrinsics.checkNotNullParameter(phoenixSDKParamsBundle, "phoenixSDKParamsBundle");
        this.aXYSYCVY = phoenixSDKParamsBundle;
    }

    @Override // Zi.MY3jR
    public void zPJpxWz(Bundle newBundle) {
        Intrinsics.checkNotNullParameter(newBundle, "newBundle");
        super.zPJpxWz(newBundle);
        this.aXYSYCVY = super.ivfTYNl();
    }
}
