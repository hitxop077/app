package w071tq0;

import android.util.SparseArray;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.Xad7syi;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: w071tq0.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2306AAnYcst {
        public final SparseArray aXYSYCVY;
        public final t3jmd7k.VVpVRy eszJ2B0a;

        public C2306AAnYcst(t3jmd7k.VVpVRy vVpVRy, SparseArray sparseArray) {
            this.eszJ2B0a = vVpVRy;
            SparseArray sparseArray2 = new SparseArray(vVpVRy.zDWsfFRp());
            for (int i10 = 0; i10 < vVpVRy.zDWsfFRp(); i10++) {
                int iELbhX59K = vVpVRy.eLbhX59K(i10);
                sparseArray2.append(iELbhX59K, (MY3jR) t3jmd7k.MY3jR.ivfTYNl((MY3jR) sparseArray.get(iELbhX59K)));
            }
            this.aXYSYCVY = sparseArray2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final FgkUs1 aXYSYCVY;
        public final int dUI84;
        public final int eLbhX59K;
        public final long eszJ2B0a;
        public final long ivfTYNl;
        public final muq3905x.IMpOqqn.AAnYcst oZ7qYn;
        public final FgkUs1 osx7Pl0E;
        public final long rjljd6i;
        public final muq3905x.IMpOqqn.AAnYcst zDWsfFRp;
        public final long zPJpxWz;

        public MY3jR(long j10, FgkUs1 fgkUs1, int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, long j11, FgkUs1 fgkUs2, int i11, muq3905x.IMpOqqn.AAnYcst aAnYcst2, long j12, long j13) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = fgkUs1;
            this.eLbhX59K = i10;
            this.zDWsfFRp = aAnYcst;
            this.ivfTYNl = j11;
            this.osx7Pl0E = fgkUs2;
            this.dUI84 = i11;
            this.oZ7qYn = aAnYcst2;
            this.rjljd6i = j12;
            this.zPJpxWz = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && MY3jR.class == obj.getClass()) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.eszJ2B0a == mY3jR.eszJ2B0a && this.eLbhX59K == mY3jR.eLbhX59K && this.ivfTYNl == mY3jR.ivfTYNl && this.dUI84 == mY3jR.dUI84 && this.rjljd6i == mY3jR.rjljd6i && this.zPJpxWz == mY3jR.zPJpxWz && com.google.common.base.VVpVRy.eszJ2B0a(this.aXYSYCVY, mY3jR.aXYSYCVY) && com.google.common.base.VVpVRy.eszJ2B0a(this.zDWsfFRp, mY3jR.zDWsfFRp) && com.google.common.base.VVpVRy.eszJ2B0a(this.osx7Pl0E, mY3jR.osx7Pl0E) && com.google.common.base.VVpVRy.eszJ2B0a(this.oZ7qYn, mY3jR.oZ7qYn)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.VVpVRy.aXYSYCVY(Long.valueOf(this.eszJ2B0a), this.aXYSYCVY, Integer.valueOf(this.eLbhX59K), this.zDWsfFRp, Long.valueOf(this.ivfTYNl), this.osx7Pl0E, Integer.valueOf(this.dUI84), this.oZ7qYn, Long.valueOf(this.rjljd6i), Long.valueOf(this.zPJpxWz));
        }
    }

    void onRenderedFirstFrame(MY3jR mY3jR, Object obj, long j10);

    default void onAudioDecoderInitialized(MY3jR mY3jR, String str, long j10) {
    }

    default void onAudioInputFormatChanged(MY3jR mY3jR, LzHtV lzHtV, btej7.HicDZW hicDZW) {
    }

    default void onDrmSessionAcquired(MY3jR mY3jR, int i10) {
    }

    default void onPositionDiscontinuity(MY3jR mY3jR, MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
    }

    default void onVideoDecoderInitialized(MY3jR mY3jR, String str, long j10) {
    }

    default void onVideoInputFormatChanged(MY3jR mY3jR, LzHtV lzHtV, btej7.HicDZW hicDZW) {
    }

    default void onVideoSizeChanged(MY3jR mY3jR, int i10, int i11, int i12, float f10) {
    }

    default void onDrmKeysLoaded(MY3jR mY3jR) {
    }

    default void onDrmKeysRemoved(MY3jR mY3jR) {
    }

    default void onDrmKeysRestored(MY3jR mY3jR) {
    }

    default void onDrmSessionAcquired(MY3jR mY3jR) {
    }

    default void onDrmSessionReleased(MY3jR mY3jR) {
    }

    default void onPlayerReleased(MY3jR mY3jR) {
    }

    default void onSeekProcessed(MY3jR mY3jR) {
    }

    default void onSeekStarted(MY3jR mY3jR) {
    }

    default void onAudioAttributesChanged(MY3jR mY3jR, q57uv07c.N1vNRFSd n1vNRFSd) {
    }

    default void onAudioCodecError(MY3jR mY3jR, Exception exc) {
    }

    default void onAudioDecoderReleased(MY3jR mY3jR, String str) {
    }

    default void onAudioDisabled(MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onAudioEnabled(MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onAudioInputFormatChanged(MY3jR mY3jR, LzHtV lzHtV) {
    }

    default void onAudioPositionAdvancing(MY3jR mY3jR, long j10) {
    }

    default void onAudioSessionIdChanged(MY3jR mY3jR, int i10) {
    }

    default void onAudioSinkError(MY3jR mY3jR, Exception exc) {
    }

    default void onAvailableCommandsChanged(MY3jR mY3jR, MHwrO.AAnYcst aAnYcst) {
    }

    default void onCues(MY3jR mY3jR, List list) {
    }

    default void onDeviceInfoChanged(MY3jR mY3jR, com.google.android.exoplayer2.LksRT6 lksRT6) {
    }

    default void onDownstreamFormatChanged(MY3jR mY3jR, muq3905x.H8UuVVi h8UuVVi) {
    }

    default void onDrmSessionManagerError(MY3jR mY3jR, Exception exc) {
    }

    default void onEvents(MHwrO mHwrO, C2306AAnYcst c2306AAnYcst) {
    }

    default void onIsLoadingChanged(MY3jR mY3jR, boolean z10) {
    }

    default void onIsPlayingChanged(MY3jR mY3jR, boolean z10) {
    }

    default void onLoadingChanged(MY3jR mY3jR, boolean z10) {
    }

    default void onMaxSeekToPreviousPositionChanged(MY3jR mY3jR, long j10) {
    }

    default void onMediaMetadataChanged(MY3jR mY3jR, FOuNY fOuNY) {
    }

    default void onMetadata(MY3jR mY3jR, Metadata metadata) {
    }

    default void onPlaybackParametersChanged(MY3jR mY3jR, Xad7syi xad7syi) {
    }

    default void onPlaybackStateChanged(MY3jR mY3jR, int i10) {
    }

    default void onPlaybackSuppressionReasonChanged(MY3jR mY3jR, int i10) {
    }

    default void onPlayerError(MY3jR mY3jR, OTtpwH oTtpwH) {
    }

    default void onPlayerErrorChanged(MY3jR mY3jR, OTtpwH oTtpwH) {
    }

    default void onPlaylistMetadataChanged(MY3jR mY3jR, FOuNY fOuNY) {
    }

    default void onPositionDiscontinuity(MY3jR mY3jR, int i10) {
    }

    default void onRepeatModeChanged(MY3jR mY3jR, int i10) {
    }

    default void onSeekBackIncrementChanged(MY3jR mY3jR, long j10) {
    }

    default void onSeekForwardIncrementChanged(MY3jR mY3jR, long j10) {
    }

    default void onShuffleModeChanged(MY3jR mY3jR, boolean z10) {
    }

    default void onSkipSilenceEnabledChanged(MY3jR mY3jR, boolean z10) {
    }

    default void onTimelineChanged(MY3jR mY3jR, int i10) {
    }

    default void onTrackSelectionParametersChanged(MY3jR mY3jR, nr8mxeqi.RkdvoZ rkdvoZ) {
    }

    default void onTracksInfoChanged(MY3jR mY3jR, Kb9URZ kb9URZ) {
    }

    default void onUpstreamDiscarded(MY3jR mY3jR, muq3905x.H8UuVVi h8UuVVi) {
    }

    default void onVideoCodecError(MY3jR mY3jR, Exception exc) {
    }

    default void onVideoDecoderReleased(MY3jR mY3jR, String str) {
    }

    default void onVideoDisabled(MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onVideoEnabled(MY3jR mY3jR, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onVideoInputFormatChanged(MY3jR mY3jR, LzHtV lzHtV) {
    }

    default void onVideoSizeChanged(MY3jR mY3jR, tbabm.RkdvoZ rkdvoZ) {
    }

    default void onVolumeChanged(MY3jR mY3jR, float f10) {
    }

    default void onDecoderDisabled(MY3jR mY3jR, int i10, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onDecoderEnabled(MY3jR mY3jR, int i10, btej7.N1vNRFSd n1vNRFSd) {
    }

    default void onDecoderInputFormatChanged(MY3jR mY3jR, int i10, LzHtV lzHtV) {
    }

    default void onDeviceVolumeChanged(MY3jR mY3jR, int i10, boolean z10) {
    }

    default void onDroppedVideoFrames(MY3jR mY3jR, int i10, long j10) {
    }

    default void onLoadCanceled(MY3jR mY3jR, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
    }

    default void onLoadCompleted(MY3jR mY3jR, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
    }

    default void onLoadStarted(MY3jR mY3jR, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
    }

    default void onMediaItemTransition(MY3jR mY3jR, HUx1xD hUx1xD, int i10) {
    }

    default void onPlayWhenReadyChanged(MY3jR mY3jR, boolean z10, int i10) {
    }

    default void onPlayerStateChanged(MY3jR mY3jR, boolean z10, int i10) {
    }

    default void onSurfaceSizeChanged(MY3jR mY3jR, int i10, int i11) {
    }

    default void onTracksChanged(MY3jR mY3jR, muq3905x.Db8eU7XV db8eU7XV, nr8mxeqi.JmXmcSi jmXmcSi) {
    }

    default void onVideoFrameProcessingOffset(MY3jR mY3jR, long j10, int i10) {
    }

    default void onAudioDecoderInitialized(MY3jR mY3jR, String str, long j10, long j11) {
    }

    default void onAudioUnderrun(MY3jR mY3jR, int i10, long j10, long j11) {
    }

    default void onBandwidthEstimate(MY3jR mY3jR, int i10, long j10, long j11) {
    }

    default void onDecoderInitialized(MY3jR mY3jR, int i10, String str, long j10) {
    }

    default void onVideoDecoderInitialized(MY3jR mY3jR, String str, long j10, long j11) {
    }

    default void onLoadError(MY3jR mY3jR, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi, IOException iOException, boolean z10) {
    }
}
