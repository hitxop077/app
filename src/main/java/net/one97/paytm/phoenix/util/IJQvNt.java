package net.one97.paytm.phoenix.util;

import android.content.Context;
import android.media.AudioManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IJQvNt {
    public final AudioManager aXYSYCVY;
    public final Context eszJ2B0a;

    public IJQvNt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.aXYSYCVY = (AudioManager) systemService;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY.getStreamVolume(3);
    }

    public final void dUI84() {
        AudioManager audioManager = this.aXYSYCVY;
        audioManager.setStreamVolume(2, audioManager.getStreamMaxVolume(2), 0);
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY.getStreamVolume(2);
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY.getStreamVolume(0);
    }

    public final void ivfTYNl() {
        AudioManager audioManager = this.aXYSYCVY;
        audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
    }

    public final void oZ7qYn(int i10) {
        this.aXYSYCVY.setStreamVolume(3, i10, 0);
    }

    public final void osx7Pl0E() {
        AudioManager audioManager = this.aXYSYCVY;
        audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
    }

    public final void rjljd6i(int i10) {
        this.aXYSYCVY.setStreamVolume(2, i10, 0);
    }

    public final void zDWsfFRp(int i10) {
        this.aXYSYCVY.setStreamVolume(0, i10, 0);
    }
}
