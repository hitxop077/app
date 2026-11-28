package uted8rvi;

import android.graphics.Bitmap;
import com.google.android.gms.cast.framework.media.MediaNotificationService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements tawlm.MY3jR {
    public final /* synthetic */ MediaNotificationService aXYSYCVY;
    public final /* synthetic */ JmXmcSi eszJ2B0a;

    public O5Z56VT6(MediaNotificationService mediaNotificationService, JmXmcSi jmXmcSi) {
        this.aXYSYCVY = mediaNotificationService;
        this.eszJ2B0a = jmXmcSi;
    }

    @Override // tawlm.MY3jR
    public final void eszJ2B0a(Bitmap bitmap) {
        JmXmcSi jmXmcSi = this.eszJ2B0a;
        jmXmcSi.aXYSYCVY = bitmap;
        this.aXYSYCVY.zigsCJW = jmXmcSi;
        this.aXYSYCVY.rjljd6i();
    }
}
