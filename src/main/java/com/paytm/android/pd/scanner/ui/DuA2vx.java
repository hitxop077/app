package com.paytm.android.pd.scanner.ui;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class DuA2vx implements MY3jR {
    public volatile boolean aXYSYCVY;
    public final int eLbhX59K;
    public final SoundPool eszJ2B0a;

    public DuA2vx(Context context, AudioAttributes attributes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(attributes).build();
        this.eszJ2B0a = soundPoolBuild;
        soundPoolBuild.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.paytm.android.pd.scanner.ui.MHwrO
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i10, int i11) {
                DuA2vx.ivfTYNl(this.eszJ2B0a, soundPool, i10, i11);
            }
        });
        this.eLbhX59K = soundPoolBuild.load(context, p760z3.U080F.diwali_burst_sound, 1);
    }

    public static final void ivfTYNl(DuA2vx duA2vx, SoundPool soundPool, int i10, int i11) {
        if (i11 == 0) {
            duA2vx.aXYSYCVY = true;
        }
    }

    @Override // com.paytm.android.pd.scanner.ui.MY3jR
    public boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // com.paytm.android.pd.scanner.ui.MY3jR
    public void eszJ2B0a(int i10) {
        this.eszJ2B0a.stop(i10);
    }

    @Override // com.paytm.android.pd.scanner.ui.MY3jR
    public void release() {
        this.aXYSYCVY = false;
        this.eszJ2B0a.release();
    }

    @Override // com.paytm.android.pd.scanner.ui.MY3jR
    public int zDWsfFRp() {
        if (this.aXYSYCVY) {
            return this.eszJ2B0a.play(this.eLbhX59K, 1.0f, 1.0f, 1, 0, 1.0f);
        }
        return 0;
    }
}
