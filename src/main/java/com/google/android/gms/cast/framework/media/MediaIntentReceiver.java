package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import f5zilcb.VVpVRy;
import n6gcj6.AAnYcst;
import n6gcj6.MY3jR;
import n6gcj6.SFMiYa;
import uted8rvi.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaIntentReceiver extends BroadcastReceiver {
    public static final String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";

    private static RFQ3AA8 getRemoteMediaClient(AAnYcst aAnYcst) {
        return null;
    }

    private void seek(AAnYcst aAnYcst, long j10) {
        if (j10 == 0) {
            return;
        }
        getRemoteMediaClient(aAnYcst);
    }

    private void togglePlayback(AAnYcst aAnYcst) {
        getRemoteMediaClient(aAnYcst);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        MY3jR.eLbhX59K(context).aXYSYCVY().zDWsfFRp();
    }

    public void onReceiveActionForward(SFMiYa sFMiYa, long j10) {
        if (sFMiYa instanceof AAnYcst) {
            seek((AAnYcst) sFMiYa, j10);
        }
    }

    public void onReceiveActionMediaButton(SFMiYa sFMiYa, Intent intent) {
        KeyEvent keyEvent;
        if ((sFMiYa instanceof AAnYcst) && intent.hasExtra("android.intent.extra.KEY_EVENT") && (keyEvent = (KeyEvent) ((Bundle) VVpVRy.uTIfLNK0(intent.getExtras())).get("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
            togglePlayback((AAnYcst) sFMiYa);
        }
    }

    public void onReceiveActionRewind(SFMiYa sFMiYa, long j10) {
        if (sFMiYa instanceof AAnYcst) {
            seek((AAnYcst) sFMiYa, -j10);
        }
    }

    public void onReceiveActionSkipNext(SFMiYa sFMiYa) {
        if (sFMiYa instanceof AAnYcst) {
            getRemoteMediaClient((AAnYcst) sFMiYa);
        }
    }

    public void onReceiveActionSkipPrev(SFMiYa sFMiYa) {
        if (sFMiYa instanceof AAnYcst) {
            getRemoteMediaClient((AAnYcst) sFMiYa);
        }
    }

    public void onReceiveActionTogglePlayback(SFMiYa sFMiYa) {
        if (sFMiYa instanceof AAnYcst) {
            togglePlayback((AAnYcst) sFMiYa);
        }
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }
}
