package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface MHwrO {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements NUIvmoc {
        public final t3jmd7k.VVpVRy njNibPNp;
        public static final AAnYcst vo5p9AUA = new MY3jR().ivfTYNl();
        public static final NUIvmoc.MY3jR gmzPK = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.DuA2vx
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return MHwrO.AAnYcst.zDWsfFRp(bundle);
            }
        };

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public static final int[] aXYSYCVY = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};
            public final t3jmd7k.VVpVRy.AAnYcst eszJ2B0a = new t3jmd7k.VVpVRy.AAnYcst();

            public MY3jR aXYSYCVY(AAnYcst aAnYcst) {
                this.eszJ2B0a.aXYSYCVY(aAnYcst.njNibPNp);
                return this;
            }

            public MY3jR eLbhX59K(int... iArr) {
                this.eszJ2B0a.eLbhX59K(iArr);
                return this;
            }

            public MY3jR eszJ2B0a(int i10) {
                this.eszJ2B0a.eszJ2B0a(i10);
                return this;
            }

            public AAnYcst ivfTYNl() {
                return new AAnYcst(this.eszJ2B0a.ivfTYNl());
            }

            public MY3jR zDWsfFRp(int i10, boolean z10) {
                this.eszJ2B0a.zDWsfFRp(i10, z10);
                return this;
            }
        }

        private static String ivfTYNl(int i10) {
            return Integer.toString(i10, 36);
        }

        public static AAnYcst zDWsfFRp(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(ivfTYNl(0));
            if (integerArrayList == null) {
                return vo5p9AUA;
            }
            MY3jR mY3jR = new MY3jR();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                mY3jR.eszJ2B0a(integerArrayList.get(i10).intValue());
            }
            return mY3jR.ivfTYNl();
        }

        public boolean eLbhX59K(int i10) {
            return this.njNibPNp.eszJ2B0a(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AAnYcst) {
                return this.njNibPNp.equals(((AAnYcst) obj).njNibPNp);
            }
            return false;
        }

        public int hashCode() {
            return this.njNibPNp.hashCode();
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.njNibPNp.zDWsfFRp(); i10++) {
                arrayList.add(Integer.valueOf(this.njNibPNp.eLbhX59K(i10)));
            }
            bundle.putIntegerArrayList(ivfTYNl(0), arrayList);
            return bundle;
        }

        public AAnYcst(t3jmd7k.VVpVRy vVpVRy) {
            this.njNibPNp = vVpVRy;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        default void onPositionDiscontinuity(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onSeekProcessed() {
        }

        default void onAudioAttributesChanged(q57uv07c.N1vNRFSd n1vNRFSd) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(AAnYcst aAnYcst) {
        }

        default void onCues(List list) {
        }

        default void onDeviceInfoChanged(LksRT6 lksRT6) {
        }

        default void onIsLoadingChanged(boolean z10) {
        }

        default void onIsPlayingChanged(boolean z10) {
        }

        default void onLoadingChanged(boolean z10) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        default void onMediaMetadataChanged(FOuNY fOuNY) {
        }

        default void onMetadata(Metadata metadata) {
        }

        default void onPlaybackParametersChanged(Xad7syi xad7syi) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(OTtpwH oTtpwH) {
        }

        default void onPlayerErrorChanged(OTtpwH oTtpwH) {
        }

        default void onPlaylistMetadataChanged(FOuNY fOuNY) {
        }

        default void onPositionDiscontinuity(int i10) {
        }

        default void onRepeatModeChanged(int i10) {
        }

        default void onSeekBackIncrementChanged(long j10) {
        }

        default void onSeekForwardIncrementChanged(long j10) {
        }

        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onTrackSelectionParametersChanged(nr8mxeqi.RkdvoZ rkdvoZ) {
        }

        default void onTracksInfoChanged(Kb9URZ kb9URZ) {
        }

        default void onVideoSizeChanged(tbabm.RkdvoZ rkdvoZ) {
        }

        default void onVolumeChanged(float f10) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(MHwrO mHwrO, RFQ3AA8 rfq3aa8) {
        }

        default void onMediaItemTransition(HUx1xD hUx1xD, int i10) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(FgkUs1 fgkUs1, int i10) {
        }

        default void onTracksChanged(muq3905x.Db8eU7XV db8eU7XV, nr8mxeqi.JmXmcSi jmXmcSi) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements NUIvmoc {
        public static final NUIvmoc.MY3jR zigsCJW = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.ArqY6z
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return MHwrO.N1vNRFSd.aXYSYCVY(bundle);
            }
        };
        public final int dNE3s;
        public final int fdmP9GD;
        public final int gmzPK;
        public final int i2VlO;
        public final Object njNibPNp;
        public final long pz7TsV;
        public final int vo5p9AUA;
        public final long vskcqLTQ;
        public final Object xINpNt2d;
        public final HUx1xD zYD7SXW6;

        public N1vNRFSd(Object obj, int i10, HUx1xD hUx1xD, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.njNibPNp = obj;
            this.vo5p9AUA = i10;
            this.gmzPK = i10;
            this.zYD7SXW6 = hUx1xD;
            this.xINpNt2d = obj2;
            this.fdmP9GD = i11;
            this.vskcqLTQ = j10;
            this.pz7TsV = j11;
            this.dNE3s = i12;
            this.i2VlO = i13;
        }

        public static N1vNRFSd aXYSYCVY(Bundle bundle) {
            return new N1vNRFSd(null, bundle.getInt(eLbhX59K(0), -1), (HUx1xD) t3jmd7k.RFQ3AA8.ivfTYNl(HUx1xD.dNE3s, bundle.getBundle(eLbhX59K(1))), null, bundle.getInt(eLbhX59K(2), -1), bundle.getLong(eLbhX59K(3), -9223372036854775807L), bundle.getLong(eLbhX59K(4), -9223372036854775807L), bundle.getInt(eLbhX59K(5), -1), bundle.getInt(eLbhX59K(6), -1));
        }

        private static String eLbhX59K(int i10) {
            return Integer.toString(i10, 36);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && N1vNRFSd.class == obj.getClass()) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
                if (this.gmzPK == n1vNRFSd.gmzPK && this.fdmP9GD == n1vNRFSd.fdmP9GD && this.vskcqLTQ == n1vNRFSd.vskcqLTQ && this.pz7TsV == n1vNRFSd.pz7TsV && this.dNE3s == n1vNRFSd.dNE3s && this.i2VlO == n1vNRFSd.i2VlO && com.google.common.base.VVpVRy.eszJ2B0a(this.njNibPNp, n1vNRFSd.njNibPNp) && com.google.common.base.VVpVRy.eszJ2B0a(this.xINpNt2d, n1vNRFSd.xINpNt2d) && com.google.common.base.VVpVRy.eszJ2B0a(this.zYD7SXW6, n1vNRFSd.zYD7SXW6)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.VVpVRy.aXYSYCVY(this.njNibPNp, Integer.valueOf(this.gmzPK), this.zYD7SXW6, this.xINpNt2d, Integer.valueOf(this.fdmP9GD), Long.valueOf(this.vskcqLTQ), Long.valueOf(this.pz7TsV), Integer.valueOf(this.dNE3s), Integer.valueOf(this.i2VlO));
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(eLbhX59K(0), this.gmzPK);
            bundle.putBundle(eLbhX59K(1), t3jmd7k.RFQ3AA8.rjljd6i(this.zYD7SXW6));
            bundle.putInt(eLbhX59K(2), this.fdmP9GD);
            bundle.putLong(eLbhX59K(3), this.vskcqLTQ);
            bundle.putLong(eLbhX59K(4), this.pz7TsV);
            bundle.putInt(eLbhX59K(5), this.dNE3s);
            bundle.putInt(eLbhX59K(6), this.i2VlO);
            return bundle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final t3jmd7k.VVpVRy eszJ2B0a;

        public RFQ3AA8(t3jmd7k.VVpVRy vVpVRy) {
            this.eszJ2B0a = vVpVRy;
        }

        public boolean aXYSYCVY(int... iArr) {
            return this.eszJ2B0a.aXYSYCVY(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RFQ3AA8) {
                return this.eszJ2B0a.equals(((RFQ3AA8) obj).eszJ2B0a);
            }
            return false;
        }

        public boolean eszJ2B0a(int i10) {
            return this.eszJ2B0a.eszJ2B0a(i10);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    List aNB31q();

    long aXYSYCVY();

    float akPTh9t();

    int baBvqf();

    nr8mxeqi.RkdvoZ bsO5Vo();

    void bzHsCEa(int i10, long j10);

    void c1pvtY(boolean z10);

    long ceTXybVl();

    void cn2fu();

    boolean d3penA();

    void dUI84();

    void dhljW(LNd998w lNd998w);

    long e13FQ6();

    long eImdmIyv();

    void eTQUrp(TextureView textureView);

    void egsKh();

    void eszJ2B0a();

    void f4bPf(int i10);

    boolean fIz14cTt();

    int fk0tr();

    boolean gA0EO();

    void gOqrBax(TextureView textureView);

    Looper hOK23P5();

    long htsFy();

    void ivfTYNl(Xad7syi xad7syi);

    boolean jAM6dcNA();

    AAnYcst jNLC3lHE();

    boolean jdF33N();

    void kOOHmYh(HUx1xD hUx1xD);

    Kb9URZ m7KrVcu();

    int mK94T();

    void mTWLV(int i10, int i11);

    int myMyVU();

    void n84TFkA9(nr8mxeqi.RkdvoZ rkdvoZ);

    int nyeBEo();

    void oFBLnx7(SurfaceView surfaceView);

    int oZ7qYn();

    boolean oqgjooY();

    Xad7syi osx7Pl0E();

    boolean oyaOvpOs(int i10);

    long q1ORKN();

    FOuNY qCP0O();

    boolean qLLw0g();

    OTtpwH rJCQt16();

    void release();

    void rjljd6i(long j10);

    FgkUs1 rrOpSI();

    int rtsRj();

    boolean sMxPLer();

    int sVizei();

    void sgXstV();

    boolean supclA();

    void uTIfLNK0(LNd998w lNd998w);

    void uYRSwDm(List list, boolean z10);

    tbabm.RkdvoZ wZvYQ();

    long wtGiK9b();

    void ydGaB1bU(boolean z10);

    void yiLiUsMh();

    void yxejkub(SurfaceView surfaceView);

    long z3luKc();

    void zDWsfFRp();

    void zPJpxWz(float f10);

    void zlPyDfl(int i10);
}
