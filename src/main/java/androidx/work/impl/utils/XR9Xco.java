package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();

    public static final NetworkRequest eszJ2B0a(int[] capabilities, int[] transports) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : capabilities) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException e10) {
                androidx.work.H8UuVVi.ivfTYNl().q1ORKN(IMpOqqn.aXYSYCVY.eszJ2B0a(), "Ignoring adding capability '" + i10 + '\'', e10);
            }
        }
        for (int i11 : PGzD6265.eszJ2B0a) {
            if (!ArraysKt.contains(capabilities, i11)) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException e11) {
                    androidx.work.H8UuVVi.ivfTYNl().q1ORKN(IMpOqqn.aXYSYCVY.eszJ2B0a(), "Ignoring removing default capability '" + i11 + '\'', e11);
                }
            }
        }
        for (int i12 : transports) {
            builder.addTransportType(i12);
        }
        NetworkRequest networkRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(networkRequestBuild, "networkRequest.build()");
        return networkRequestBuild;
    }

    public final IMpOqqn aXYSYCVY(int[] capabilities, int[] transports) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(transports, "transports");
        return new IMpOqqn(eszJ2B0a(capabilities, transports));
    }

    public final boolean eLbhX59K(NetworkRequest request, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.hasCapability(i10);
    }

    public final boolean zDWsfFRp(NetworkRequest request, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.hasTransport(i10);
    }
}
