package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0840AAnYcst {
        void yxejkub();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends BroadcastReceiver implements Runnable {
        public final InterfaceC0840AAnYcst njNibPNp;
        public final Handler vo5p9AUA;

        public MY3jR(Handler handler, InterfaceC0840AAnYcst interfaceC0840AAnYcst) {
            this.vo5p9AUA = handler;
            this.njNibPNp = interfaceC0840AAnYcst;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.vo5p9AUA.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AAnYcst.this.eLbhX59K) {
                this.njNibPNp.yxejkub();
            }
        }
    }

    public AAnYcst(Context context, Handler handler, InterfaceC0840AAnYcst interfaceC0840AAnYcst) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = new MY3jR(handler, interfaceC0840AAnYcst);
    }

    public void aXYSYCVY(boolean z10) {
        if (z10 && !this.eLbhX59K) {
            this.eszJ2B0a.registerReceiver(this.aXYSYCVY, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.eLbhX59K = true;
        } else {
            if (z10 || !this.eLbhX59K) {
                return;
            }
            this.eszJ2B0a.unregisterReceiver(this.aXYSYCVY);
            this.eLbhX59K = false;
        }
    }
}
