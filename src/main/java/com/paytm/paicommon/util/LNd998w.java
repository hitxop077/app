package com.paytm.paicommon.util;

import com.paytm.paicommon.HicDZW;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final void aXYSYCVY(String message, p6.LNd998w.MY3jR sdkType, String str) {
        p496q6.AAnYcst aAnYcstGOqrBax;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        HicDZW hicDZWOsx7Pl0E = Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
        if (hicDZWOsx7Pl0E == null || (aAnYcstGOqrBax = hicDZWOsx7Pl0E.gOqrBax()) == null) {
            return;
        }
        aAnYcstGOqrBax.onSuccess(-100, sdkType.toString(), str, Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), message, "PUSH-SIGNAL");
    }

    public final void eLbhX59K(p6.LNd998w.MY3jR sdkType, Integer num, int i10, String campaignIds) {
        p496q6.AAnYcst aAnYcstGOqrBax;
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(campaignIds, "campaignIds");
        HicDZW hicDZWOsx7Pl0E = Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
        Objects.toString(sdkType);
        if (hicDZWOsx7Pl0E == null || (aAnYcstGOqrBax = hicDZWOsx7Pl0E.gOqrBax()) == null) {
            return;
        }
        aAnYcstGOqrBax.onSuccess(num != null ? num.intValue() : -10, sdkType.toString(), campaignIds, Double.valueOf(i10), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), "PushSuccess", "PUSH-SIGNAL");
    }

    public final void eszJ2B0a(p6.LNd998w.MY3jR sdkType, String id2, String serverResponseMessage) {
        p496q6.AAnYcst aAnYcstGOqrBax;
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(serverResponseMessage, "serverResponseMessage");
        Objects.toString(sdkType);
        HicDZW hicDZWOsx7Pl0E = Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
        if (hicDZWOsx7Pl0E == null || (aAnYcstGOqrBax = hicDZWOsx7Pl0E.gOqrBax()) == null) {
            return;
        }
        aAnYcstGOqrBax.doAdditionalHawkeyeLogging(id2, serverResponseMessage);
    }
}
