package com.paytm.notification.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Bitmap eszJ2B0a(Context context, String str) {
        Future futureXAepMXB;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || (futureXAepMXB = VVpVRy.MY3jR.C1237MY3jR.xAepMXB(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.dhljW.eszJ2B0a(context).aXYSYCVY(), "notificationSDK", null, 2, null), str, null, 2, null), 0, 0, 3, null)) == null) {
            return null;
        }
        return (Bitmap) futureXAepMXB.get();
    }
}
