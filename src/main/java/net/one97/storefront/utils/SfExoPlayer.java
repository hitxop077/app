package net.one97.storefront.utils;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.ANdw3bYe;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0015J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0015J\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0015J\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0015J\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fJ\u0015\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110)¢\u0006\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lnet/one97/storefront/utils/SfExoPlayer;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/google/android/exoplayer2/PGzD6265;", "createPlayer", "()Lcom/google/android/exoplayer2/PGzD6265;", "getPlayer", "", "getCurrentPosition", "()J", "", "url", "", "shouldPrepare", "", "setupMediaItem", "(Ljava/lang/String;Z)V", "removeMediaItem", "()V", "", "getMediaItemCount", "()Ljava/lang/Integer;", "onPausePlayer", "onResumePlayer", "releasePlayer", "restartVideo", "muteVideo", "unMuteVideo", "", "getPlayerVolume", "()Ljava/lang/Float;", "getTotalDuration", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "getQurtileTime", "(D)D", "disablePostDelivery", "millis", "Lkotlin/Function0;", "message", "createMessage", "(ZJLkotlin/jvm/functions/Function0;)V", "player", "Lcom/google/android/exoplayer2/PGzD6265;", "mContext", "Landroid/content/Context;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SfExoPlayer {
    public static final String TAG = "SfExoPlayer";
    private static float audioVolume;
    private Context mContext;
    private com.google.android.exoplayer2.PGzD6265 player;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/storefront/utils/SfExoPlayer$Companion;", "", "<init>", "()V", "audioVolume", "", "getAudioVolume", "()F", "setAudioVolume", "(F)V", RkpDetection.RKP_TAG, "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float getAudioVolume() {
            return SfExoPlayer.audioVolume;
        }

        public final void setAudioVolume(float f10) {
            SfExoPlayer.audioVolume = f10;
        }

        private Companion() {
        }
    }

    public SfExoPlayer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        this.player = createPlayer();
    }

    private final com.google.android.exoplayer2.PGzD6265 createPlayer() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265IvfTYNl = new com.google.android.exoplayer2.PGzD6265.AAnYcst(this.mContext).ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(pGzD6265IvfTYNl, "build(...)");
        pGzD6265IvfTYNl.ydGaB1bU(false);
        pGzD6265IvfTYNl.zlPyDfl(0);
        pGzD6265IvfTYNl.dUI84();
        return pGzD6265IvfTYNl;
    }

    public static /* synthetic */ void setupMediaItem$default(SfExoPlayer sfExoPlayer, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        sfExoPlayer.setupMediaItem(str, z10);
    }

    public final void createMessage(boolean disablePostDelivery, long millis, final Function0<Unit> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            pGzD6265.gbFHS2(new ANdw3bYe.AAnYcst() { // from class: net.one97.storefront.utils.CpUzy
                @Override // com.google.android.exoplayer2.ANdw3bYe.AAnYcst
                public final void q1ORKN(int i10, Object obj) {
                    message.invoke();
                }
            }).uYRSwDm(this.mContext.getMainLooper()).mTWLV(millis).uTIfLNK0(disablePostDelivery).q1ORKN();
        }
    }

    public final long getCurrentPosition() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            return pGzD6265.ceTXybVl();
        }
        return 0L;
    }

    public final Integer getMediaItemCount() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            return Integer.valueOf(pGzD6265.myMyVU());
        }
        return null;
    }

    public final com.google.android.exoplayer2.PGzD6265 getPlayer() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            return pGzD6265;
        }
        com.google.android.exoplayer2.PGzD6265 pGzD6265CreatePlayer = createPlayer();
        this.player = pGzD6265CreatePlayer;
        return pGzD6265CreatePlayer;
    }

    public final Float getPlayerVolume() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            return Float.valueOf(pGzD6265.akPTh9t());
        }
        return null;
    }

    public final double getQurtileTime(double time) {
        return getTotalDuration() * time;
    }

    public final long getTotalDuration() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            return pGzD6265.aXYSYCVY();
        }
        return 0L;
    }

    public final void muteVideo() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 == null || pGzD6265.akPTh9t() <= 0.0f) {
            return;
        }
        audioVolume = pGzD6265.akPTh9t();
        pGzD6265.zPJpxWz(0.0f);
    }

    public final void onPausePlayer() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265;
        com.google.android.exoplayer2.PGzD6265 pGzD6266 = this.player;
        if (pGzD6266 == null || pGzD6266 == null || !pGzD6266.gA0EO() || (pGzD6265 = this.player) == null) {
            return;
        }
        pGzD6265.eszJ2B0a();
    }

    public final void onResumePlayer() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265;
        com.google.android.exoplayer2.PGzD6265 pGzD6266 = this.player;
        if (pGzD6266 == null || pGzD6266 == null || pGzD6266.gA0EO() || (pGzD6265 = this.player) == null) {
            return;
        }
        pGzD6265.zDWsfFRp();
    }

    public final void releasePlayer() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            pGzD6265.release();
        }
        this.player = null;
    }

    public final void removeMediaItem() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            pGzD6265.f4bPf(0);
        }
    }

    public final void restartVideo() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 == null || pGzD6265 == null) {
            return;
        }
        pGzD6265.rjljd6i(0L);
    }

    public final void setupMediaItem(String url, boolean shouldPrepare) {
        Intrinsics.checkNotNullParameter(url, "url");
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            pGzD6265.oZ7qYn();
            com.google.android.exoplayer2.HUx1xD hUx1xDZDWsfFRp = com.google.android.exoplayer2.HUx1xD.zDWsfFRp(Uri.parse(url));
            Intrinsics.checkNotNullExpressionValue(hUx1xDZDWsfFRp, "fromUri(...)");
            pGzD6265.kOOHmYh(hUx1xDZDWsfFRp);
            if (shouldPrepare) {
                pGzD6265.dUI84();
            }
            pGzD6265.oZ7qYn();
        }
    }

    public final void unMuteVideo() {
        com.google.android.exoplayer2.PGzD6265 pGzD6265 = this.player;
        if (pGzD6265 != null) {
            pGzD6265.zPJpxWz(audioVolume);
        }
    }
}
