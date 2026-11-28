package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XVd5q implements Runnable {
    public final Future njNibPNp;
    public final AWBQ0Hz vo5p9AUA;

    public XVd5q(Future future, AWBQ0Hz aWBQ0Hz) {
        this.njNibPNp = future;
        this.vo5p9AUA = aWBQ0Hz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thEszJ2B0a = TYys0Y.eszJ2B0a((ZwLPSrZ) this.njNibPNp);
        if (thEszJ2B0a != null) {
            this.vo5p9AUA.aXYSYCVY(thEszJ2B0a);
            return;
        }
        try {
            Future future = this.njNibPNp;
            if (!future.isDone()) {
                throw new IllegalStateException(IMpOqqn.aXYSYCVY("Future was expected to be done: %s", future));
            }
            boolean z10 = false;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            this.vo5p9AUA.eszJ2B0a(obj);
        } catch (ExecutionException e10) {
            this.vo5p9AUA.aXYSYCVY(e10.getCause());
        } catch (Throwable th3) {
            this.vo5p9AUA.aXYSYCVY(th3);
        }
    }

    public final String toString() {
        JmXmcSi jmXmcSiEszJ2B0a = Jg4Z0Io9.eszJ2B0a(this);
        jmXmcSiEszJ2B0a.eszJ2B0a(this.vo5p9AUA);
        return jmXmcSiEszJ2B0a.toString();
    }
}
