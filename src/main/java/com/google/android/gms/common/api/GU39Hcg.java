package com.google.android.gms.common.api;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static W7Cnq5 aXYSYCVY(Status status, N1vNRFSd n1vNRFSd) {
        f5zilcb.VVpVRy.uYRSwDm(status, "Result must not be null");
        jcwfs78.AXWzg4r aXWzg4r = new jcwfs78.AXWzg4r(n1vNRFSd);
        aXWzg4r.qLLw0g(status);
        return aXWzg4r;
    }

    public static W7Cnq5 eszJ2B0a(Bv3FS bv3FS, N1vNRFSd n1vNRFSd) {
        f5zilcb.VVpVRy.uYRSwDm(bv3FS, "Result must not be null");
        f5zilcb.VVpVRy.aXYSYCVY(!bv3FS.ivfTYNl().zlPyDfl(), "Status code must not be SUCCESS");
        Gyx10a gyx10a = new Gyx10a(n1vNRFSd, bv3FS);
        gyx10a.qLLw0g(bv3FS);
        return gyx10a;
    }
}
