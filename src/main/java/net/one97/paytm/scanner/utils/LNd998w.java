package net.one97.paytm.scanner.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final XbU7b eszJ2B0a;

    public LNd998w(XbU7b errorType, String str, N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.eszJ2B0a = errorType;
        this.aXYSYCVY = str;
        this.eLbhX59K = n1vNRFSd;
    }

    public final String eszJ2B0a() {
        String value = this.eszJ2B0a.getValue();
        N1vNRFSd n1vNRFSd = this.eLbhX59K;
        if (n1vNRFSd != null) {
            value = ((Object) value) + " | " + n1vNRFSd.getValue();
        }
        String str = this.aXYSYCVY;
        if (str == null || str.length() == 0) {
            return value;
        }
        return ((Object) value) + " | " + str;
    }

    public /* synthetic */ LNd998w(XbU7b xbU7b, String str, N1vNRFSd n1vNRFSd, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b, str, (i10 & 4) != 0 ? null : n1vNRFSd);
    }
}
