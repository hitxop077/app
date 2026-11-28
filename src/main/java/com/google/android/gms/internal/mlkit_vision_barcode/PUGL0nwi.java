package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PUGL0nwi {
    public final String aXYSYCVY;
    public volatile Logger eLbhX59K;
    public final AliKj1I eszJ2B0a = new AliKj1I();

    public PUGL0nwi(Class cls) {
        this.aXYSYCVY = cls.getName();
    }

    public final Logger eszJ2B0a() {
        Logger logger = this.eLbhX59K;
        if (logger != null) {
            return logger;
        }
        synchronized (this.eszJ2B0a) {
            try {
                Logger logger2 = this.eLbhX59K;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.aXYSYCVY);
                this.eLbhX59K = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
