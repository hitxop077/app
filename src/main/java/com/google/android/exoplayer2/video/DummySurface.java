package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import t3jmd7k.JQAVH;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DummySurface extends Surface {
    public static boolean xINpNt2d;
    public static int zYD7SXW6;
    public boolean gmzPK;
    public final boolean njNibPNp;
    public final AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends HandlerThread implements Handler.Callback {
        public Error gmzPK;
        public JQAVH njNibPNp;
        public Handler vo5p9AUA;
        public DummySurface xINpNt2d;
        public RuntimeException zYD7SXW6;

        public AAnYcst() {
            super("ExoPlayer:DummySurface");
        }

        public final void aXYSYCVY(int i10) {
            t3jmd7k.MY3jR.ivfTYNl(this.njNibPNp);
            this.njNibPNp.oZ7qYn(i10);
            this.xINpNt2d = new DummySurface(this, this.njNibPNp.dUI84(), i10 != 0);
        }

        public void eLbhX59K() {
            t3jmd7k.MY3jR.ivfTYNl(this.vo5p9AUA);
            this.vo5p9AUA.sendEmptyMessage(2);
        }

        public DummySurface eszJ2B0a(int i10) {
            boolean z10;
            start();
            this.vo5p9AUA = new Handler(getLooper(), this);
            this.njNibPNp = new JQAVH(this.vo5p9AUA);
            synchronized (this) {
                z10 = false;
                this.vo5p9AUA.obtainMessage(1, i10, 0).sendToTarget();
                while (this.xINpNt2d == null && this.zYD7SXW6 == null && this.gmzPK == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.zYD7SXW6;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.gmzPK;
            if (error == null) {
                return (DummySurface) t3jmd7k.MY3jR.ivfTYNl(this.xINpNt2d);
            }
            throw error;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        zDWsfFRp();
                    } catch (Throwable th2) {
                        try {
                            O5Z56VT6.zDWsfFRp("DummySurface", "Failed to release dummy surface", th2);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    aXYSYCVY(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    O5Z56VT6.zDWsfFRp("DummySurface", "Failed to initialize dummy surface", e10);
                    this.gmzPK = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    O5Z56VT6.zDWsfFRp("DummySurface", "Failed to initialize dummy surface", e11);
                    this.zYD7SXW6 = e11;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th3) {
                synchronized (this) {
                    notify();
                    throw th3;
                }
            }
        }

        public final void zDWsfFRp() {
            t3jmd7k.MY3jR.ivfTYNl(this.njNibPNp);
            this.njNibPNp.rjljd6i();
        }
    }

    public static synchronized boolean aXYSYCVY(Context context) {
        try {
            if (!xINpNt2d) {
                zYD7SXW6 = eszJ2B0a(context);
                xINpNt2d = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zYD7SXW6 != 0;
    }

    public static DummySurface eLbhX59K(Context context, boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E(!z10 || aXYSYCVY(context));
        return new AAnYcst().eszJ2B0a(z10 ? zYD7SXW6 : 0);
    }

    public static int eszJ2B0a(Context context) {
        if (SFMiYa.uTIfLNK0(context)) {
            return SFMiYa.uYRSwDm() ? 1 : 2;
        }
        return 0;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.vo5p9AUA) {
            try {
                if (!this.gmzPK) {
                    this.vo5p9AUA.eLbhX59K();
                    this.gmzPK = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public DummySurface(AAnYcst aAnYcst, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.vo5p9AUA = aAnYcst;
        this.njNibPNp = z10;
    }
}
