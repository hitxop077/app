package net.one97.storefront.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.view.viewholder.MediaListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0014\u0010\t\u001a\b\u0018\u00010\nR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/utils/VolumeChangeHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "mVolumeBroadCastReceiver", "Lnet/one97/storefront/utils/VolumeChangeHelper$VolumeBroadCastReceiver;", "mVolumeChangeListener", "Lnet/one97/storefront/view/viewholder/MediaListener;", "audioManager", "Landroid/media/AudioManager;", "registerVolumeChangeListener", "", "volumeChangeListener", "unregisterReceiver", "Companion", "VolumeBroadCastReceiver", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolumeChangeHelper {
    public static final String EXTRA_VOLUME_STREAM_TYPE = "android.media.EXTRA_VOLUME_STREAM_TYPE";
    public static final String VOLUME_CHANGE_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private AudioManager audioManager;
    private Context context;
    private VolumeBroadCastReceiver mVolumeBroadCastReceiver;
    private MediaListener mVolumeChangeListener;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/storefront/utils/VolumeChangeHelper$VolumeBroadCastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lnet/one97/storefront/utils/VolumeChangeHelper;)V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class VolumeBroadCastReceiver extends BroadcastReceiver {
        public VolumeBroadCastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, VolumeChangeHelper.VOLUME_CHANGE_ACTION) || intent == null) {
                return;
            }
            if (intent.getIntExtra(VolumeChangeHelper.EXTRA_VOLUME_STREAM_TYPE, -1) == 3) {
                AudioManager audioManager = VolumeChangeHelper.this.audioManager;
                if ((audioManager != null ? audioManager.getStreamVolume(3) : -1) == 0) {
                    MediaListener mediaListener = VolumeChangeHelper.this.mVolumeChangeListener;
                    if (mediaListener != null) {
                        mediaListener.isVolumeMuted(true);
                        return;
                    }
                    return;
                }
                MediaListener mediaListener2 = VolumeChangeHelper.this.mVolumeChangeListener;
                if (mediaListener2 != null) {
                    mediaListener2.isVolumeMuted(false);
                }
            }
        }
    }

    public VolumeChangeHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = context.getSystemService("audio");
        this.audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void registerVolumeChangeListener(MediaListener volumeChangeListener) {
        Intrinsics.checkNotNullParameter(volumeChangeListener, "volumeChangeListener");
        this.mVolumeChangeListener = volumeChangeListener;
        this.mVolumeBroadCastReceiver = new VolumeBroadCastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(VOLUME_CHANGE_ACTION);
        VolumeBroadCastReceiver volumeBroadCastReceiver = this.mVolumeBroadCastReceiver;
        if (volumeBroadCastReceiver != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                fc6oya3h.RFQ3AA8.yxejkub(this.context, volumeBroadCastReceiver, intentFilter, SFConstants.PERMISSION_STRING_AUDIO_SERVICE, null, 4);
            } else {
                this.context.registerReceiver(volumeBroadCastReceiver, intentFilter, SFConstants.PERMISSION_STRING_AUDIO_SERVICE, null);
            }
        }
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void unregisterReceiver() {
        VolumeBroadCastReceiver volumeBroadCastReceiver = this.mVolumeBroadCastReceiver;
        if (volumeBroadCastReceiver != null) {
            Context context = this.context;
            Intrinsics.checkNotNull(volumeBroadCastReceiver);
            context.unregisterReceiver(volumeBroadCastReceiver);
            this.mVolumeBroadCastReceiver = null;
        }
    }
}
