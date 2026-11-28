package zp09c;

import android.media.MediaCodecInfo;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends VX4rr implements AL02fFI {
    public final MediaCodecInfo.AudioCapabilities eLbhX59K;

    public AAnYcst(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.aXYSYCVY.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        this.eLbhX59K = audioCapabilities;
    }
}
