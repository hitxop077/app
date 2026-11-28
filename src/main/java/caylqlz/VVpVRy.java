package caylqlz;

import android.media.MediaCodec;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy extends btej7.XbU7b {
    public final SFMiYa codecInfo;
    public final String diagnosticInfo;

    /* JADX WARN: Illegal instructions before constructor call */
    public VVpVRy(Throwable th2, SFMiYa sFMiYa) {
        String strValueOf = String.valueOf(sFMiYa == null ? null : sFMiYa.eszJ2B0a);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), th2);
        this.codecInfo = sFMiYa;
        this.diagnosticInfo = YcaGN.eszJ2B0a >= 21 ? getDiagnosticInfoV21(th2) : null;
    }

    private static String getDiagnosticInfoV21(Throwable th2) {
        if (th2 instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th2).getDiagnosticInfo();
        }
        return null;
    }
}
