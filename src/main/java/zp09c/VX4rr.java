package zp09c;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr implements AL02fFI {
    public final MediaCodecInfo.CodecCapabilities aXYSYCVY;
    public final MediaCodecInfo eszJ2B0a;

    public VX4rr(MediaCodecInfo mediaCodecInfo, String str) throws Db8eU7XV {
        this.eszJ2B0a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.aXYSYCVY = capabilitiesForType;
        } catch (RuntimeException e10) {
            throw new Db8eU7XV("Unable to get CodecCapabilities for mime: " + str, e10);
        }
    }
}
