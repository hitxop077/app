package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import com.google.android.exoplayer2.OTtpwH;
import t3jmd7k.YcaGN;
import zy642j.IMpOqqn;
import zy642j.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static int aXYSYCVY(Throwable th2) {
            return YcaGN.fIz14cTt(YcaGN.sVizei(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        }

        public static boolean eszJ2B0a(Throwable th2) {
            return th2 instanceof MediaDrm.MediaDrmStateException;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static boolean aXYSYCVY(Throwable th2) {
            return th2 instanceof NotProvisionedException;
        }

        public static boolean eszJ2B0a(Throwable th2) {
            return th2 instanceof DeniedByServerException;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static boolean eszJ2B0a(Throwable th2) {
            return th2 instanceof MediaDrmResetException;
        }
    }

    public static int eszJ2B0a(Exception exc, int i10) {
        int i11 = YcaGN.eszJ2B0a;
        if (i11 >= 21 && AAnYcst.eszJ2B0a(exc)) {
            return AAnYcst.aXYSYCVY(exc);
        }
        if (i11 >= 23 && RFQ3AA8.eszJ2B0a(exc)) {
            return OTtpwH.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i11 >= 18 && MY3jR.aXYSYCVY(exc)) {
            return OTtpwH.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        if (i11 >= 18 && MY3jR.eszJ2B0a(exc)) {
            return OTtpwH.ERROR_CODE_DRM_DEVICE_REVOKED;
        }
        if (exc instanceof IMpOqqn) {
            return OTtpwH.ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
        }
        if (exc instanceof com.google.android.exoplayer2.drm.AAnYcst.N1vNRFSd) {
            return OTtpwH.ERROR_CODE_DRM_CONTENT_ERROR;
        }
        if (exc instanceof LksRT6) {
            return OTtpwH.ERROR_CODE_DRM_LICENSE_EXPIRED;
        }
        if (i10 == 1) {
            return OTtpwH.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i10 == 2) {
            return OTtpwH.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i10 == 3) {
            return OTtpwH.ERROR_CODE_DRM_PROVISIONING_FAILED;
        }
        throw new IllegalArgumentException();
    }
}
