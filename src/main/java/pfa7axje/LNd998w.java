package pfa7axje;

import androidx.camera.core.impl.Xad7syi;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.ExcludeStretchedVideoQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.compat.quirk.MediaFormatMustNotUseFrameRateToFindEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.MediaStoreVideoCannotWrite;
import androidx.camera.video.internal.compat.quirk.NegativeLatLongSavesIncorrectlyQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewBlackScreenQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewFreezeAfterHighSpeedRecordingQuirk;
import androidx.camera.video.internal.compat.quirk.ReportedVideoQualityNotSupportedQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderCrashQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static List eszJ2B0a(Xad7syi xad7syi) {
        ArrayList arrayList = new ArrayList();
        if (xad7syi.eszJ2B0a(MediaFormatMustNotUseFrameRateToFindEncoderQuirk.class, MediaFormatMustNotUseFrameRateToFindEncoderQuirk.dUI84())) {
            arrayList.add(new MediaFormatMustNotUseFrameRateToFindEncoderQuirk());
        }
        if (xad7syi.eszJ2B0a(MediaCodecInfoReportIncorrectInfoQuirk.class, MediaCodecInfoReportIncorrectInfoQuirk.mTWLV())) {
            arrayList.add(new MediaCodecInfoReportIncorrectInfoQuirk());
        }
        if (xad7syi.eszJ2B0a(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class, DeactivateEncoderSurfaceBeforeStopEncoderQuirk.dUI84())) {
            arrayList.add(new DeactivateEncoderSurfaceBeforeStopEncoderQuirk());
        }
        if (xad7syi.eszJ2B0a(CameraUseInconsistentTimebaseQuirk.class, CameraUseInconsistentTimebaseQuirk.rjljd6i())) {
            arrayList.add(new CameraUseInconsistentTimebaseQuirk());
        }
        if (xad7syi.eszJ2B0a(ReportedVideoQualityNotSupportedQuirk.class, ReportedVideoQualityNotSupportedQuirk.q1ORKN())) {
            arrayList.add(new ReportedVideoQualityNotSupportedQuirk());
        }
        if (xad7syi.eszJ2B0a(EncoderNotUsePersistentInputSurfaceQuirk.class, EncoderNotUsePersistentInputSurfaceQuirk.dUI84())) {
            arrayList.add(new EncoderNotUsePersistentInputSurfaceQuirk());
        }
        if (xad7syi.eszJ2B0a(VideoEncoderCrashQuirk.class, VideoEncoderCrashQuirk.oZ7qYn())) {
            arrayList.add(new VideoEncoderCrashQuirk());
        }
        if (xad7syi.eszJ2B0a(ExcludeStretchedVideoQualityQuirk.class, ExcludeStretchedVideoQualityQuirk.uYRSwDm())) {
            arrayList.add(new ExcludeStretchedVideoQualityQuirk());
        }
        if (xad7syi.eszJ2B0a(MediaStoreVideoCannotWrite.class, MediaStoreVideoCannotWrite.rjljd6i())) {
            arrayList.add(new MediaStoreVideoCannotWrite());
        }
        if (xad7syi.eszJ2B0a(AudioEncoderIgnoresInputTimestampQuirk.class, AudioEncoderIgnoresInputTimestampQuirk.oZ7qYn())) {
            arrayList.add(new AudioEncoderIgnoresInputTimestampQuirk());
        }
        if (xad7syi.eszJ2B0a(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class, VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.dUI84())) {
            arrayList.add(new VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk());
        }
        if (xad7syi.eszJ2B0a(NegativeLatLongSavesIncorrectlyQuirk.class, NegativeLatLongSavesIncorrectlyQuirk.dUI84())) {
            arrayList.add(new NegativeLatLongSavesIncorrectlyQuirk());
        }
        if (xad7syi.eszJ2B0a(AudioTimestampFramePositionIncorrectQuirk.class, AudioTimestampFramePositionIncorrectQuirk.uYRSwDm())) {
            arrayList.add(new AudioTimestampFramePositionIncorrectQuirk());
        }
        if (xad7syi.eszJ2B0a(ExtraSupportedResolutionQuirk.class, ExtraSupportedResolutionQuirk.oZ7qYn())) {
            arrayList.add(new ExtraSupportedResolutionQuirk());
        }
        if (xad7syi.eszJ2B0a(StretchedVideoResolutionQuirk.class, StretchedVideoResolutionQuirk.rjljd6i())) {
            arrayList.add(new StretchedVideoResolutionQuirk());
        }
        if (xad7syi.eszJ2B0a(CodecStuckOnFlushQuirk.class, CodecStuckOnFlushQuirk.rjljd6i())) {
            arrayList.add(new CodecStuckOnFlushQuirk());
        }
        if (xad7syi.eszJ2B0a(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class, StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.oZ7qYn())) {
            arrayList.add(new StopCodecAfterSurfaceRemovalCrashMediaServerQuirk());
        }
        if (xad7syi.eszJ2B0a(ExtraSupportedQualityQuirk.class, ExtraSupportedQualityQuirk.qLLw0g())) {
            arrayList.add(new ExtraSupportedQualityQuirk());
        }
        if (xad7syi.eszJ2B0a(SignalEosOutputBufferNotComeQuirk.class, SignalEosOutputBufferNotComeQuirk.oZ7qYn())) {
            arrayList.add(new SignalEosOutputBufferNotComeQuirk());
        }
        if (xad7syi.eszJ2B0a(SizeCannotEncodeVideoQuirk.class, SizeCannotEncodeVideoQuirk.qLLw0g())) {
            arrayList.add(new SizeCannotEncodeVideoQuirk());
        }
        if (xad7syi.eszJ2B0a(PreviewBlackScreenQuirk.class, PreviewBlackScreenQuirk.rjljd6i())) {
            arrayList.add(new PreviewBlackScreenQuirk());
        }
        if (xad7syi.eszJ2B0a(PrematureEndOfStreamVideoQuirk.class, PrematureEndOfStreamVideoQuirk.dUI84())) {
            arrayList.add(PrematureEndOfStreamVideoQuirk.eszJ2B0a);
        }
        if (xad7syi.eszJ2B0a(MediaCodecDefaultDataSpaceQuirk.class, MediaCodecDefaultDataSpaceQuirk.oZ7qYn())) {
            arrayList.add(new MediaCodecDefaultDataSpaceQuirk());
        }
        if (xad7syi.eszJ2B0a(HdrRepeatingRequestFailureQuirk.class, HdrRepeatingRequestFailureQuirk.oZ7qYn())) {
            arrayList.add(new HdrRepeatingRequestFailureQuirk());
        }
        if (xad7syi.eszJ2B0a(PreviewFreezeAfterHighSpeedRecordingQuirk.class, PreviewFreezeAfterHighSpeedRecordingQuirk.dUI84())) {
            arrayList.add(PreviewFreezeAfterHighSpeedRecordingQuirk.eszJ2B0a);
        }
        return arrayList;
    }
}
