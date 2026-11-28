package dyzrs;

import android.view.Surface;
import java.util.Objects;
import java.util.concurrent.Executor;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;
import zp09c.D4KLUvX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DrXCNOo9 {
    public final Executor aXYSYCVY;
    public final zp09c.Bv3FS eLbhX59K;
    public final Executor eszJ2B0a;
    public zp09c.HicDZW zDWsfFRp = null;
    public Surface ivfTYNl = null;
    public Wl27nX2 osx7Pl0E = null;
    public Executor dUI84 = null;
    public zp09c.HicDZW.AAnYcst.MY3jR oZ7qYn = null;
    public AAnYcst rjljd6i = AAnYcst.NOT_INITIALIZED;
    public kh5243.N1vNRFSd zPJpxWz = z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Cannot close the encoder before configuring."));
    public androidx.concurrent.futures.RFQ3AA8.MY3jR qLLw0g = null;
    public kh5243.N1vNRFSd q1ORKN = z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Cannot close the encoder before configuring."));
    public androidx.concurrent.futures.RFQ3AA8.MY3jR uTIfLNK0 = null;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NOT_INITIALIZED,
        INITIALIZING,
        PENDING_RELEASE,
        READY,
        RELEASED
    }

    public DrXCNOo9(zp09c.Bv3FS bv3FS, Executor executor, Executor executor2) {
        this.eszJ2B0a = executor2;
        this.aXYSYCVY = executor;
        this.eLbhX59K = bv3FS;
    }

    public static /* synthetic */ void dUI84(final DrXCNOo9 drXCNOo9, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Wl27nX2 wl27nX2, final Surface surface) {
        Executor executor;
        int iOrdinal = drXCNOo9.rjljd6i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (wl27nX2.bsO5Vo()) {
                    BcXKTU.eszJ2B0a("VideoEncoderSession", "Not provide surface, " + Objects.toString(wl27nX2, "EMPTY") + " is already serviced.");
                    mY3jR.eLbhX59K(null);
                    drXCNOo9.oZ7qYn();
                    return;
                }
                drXCNOo9.ivfTYNl = surface;
                BcXKTU.eszJ2B0a("VideoEncoderSession", "provide surface: " + surface);
                wl27nX2.sMxPLer(surface, drXCNOo9.aXYSYCVY, new wodoxfe.MY3jR() { // from class: dyzrs.ECK8f
                    @Override // wodoxfe.MY3jR
                    public final void accept(Object obj) {
                        this.eszJ2B0a.yxejkub((Wl27nX2.W7Cnq5) obj);
                    }
                });
                drXCNOo9.rjljd6i = AAnYcst.READY;
                mY3jR.eLbhX59K(drXCNOo9.zDWsfFRp);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    if (drXCNOo9.oZ7qYn != null && (executor = drXCNOo9.dUI84) != null) {
                        executor.execute(new Runnable() { // from class: dyzrs.ZTkvew3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.njNibPNp.oZ7qYn.eszJ2B0a(surface);
                            }
                        });
                    }
                    BcXKTU.q1ORKN("VideoEncoderSession", "Surface is updated in READY state: " + surface);
                    return;
                }
                if (iOrdinal != 4) {
                    throw new IllegalStateException("State " + drXCNOo9.rjljd6i + " is not handled");
                }
            }
        }
        BcXKTU.eszJ2B0a("VideoEncoderSession", "Not provide surface in " + drXCNOo9.rjljd6i);
        mY3jR.eLbhX59K(null);
    }

    public static /* synthetic */ Object eLbhX59K(DrXCNOo9 drXCNOo9, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        drXCNOo9.qLLw0g = mY3jR;
        return "ReleasedFuture " + drXCNOo9;
    }

    public static /* synthetic */ Object ivfTYNl(DrXCNOo9 drXCNOo9, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        drXCNOo9.uTIfLNK0 = mY3jR;
        return "ReadyToReleaseFuture " + drXCNOo9;
    }

    public static /* synthetic */ Object osx7Pl0E(DrXCNOo9 drXCNOo9, Wl27nX2 wl27nX2, D4KLUvX d4KLUvX, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        drXCNOo9.zPJpxWz(wl27nX2, d4KLUvX, mY3jR);
        return "ConfigureVideoEncoderFuture " + drXCNOo9;
    }

    public void jAM6dcNA() {
        int iOrdinal = this.rjljd6i.ordinal();
        if (iOrdinal == 0) {
            this.rjljd6i = AAnYcst.RELEASED;
            return;
        }
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new IllegalStateException("State " + this.rjljd6i + " is not handled");
            }
            BcXKTU.eszJ2B0a("VideoEncoderSession", "terminateNow in " + this.rjljd6i + ", No-op");
            return;
        }
        this.rjljd6i = AAnYcst.RELEASED;
        this.uTIfLNK0.eLbhX59K(this.zDWsfFRp);
        this.osx7Pl0E = null;
        if (this.zDWsfFRp == null) {
            BcXKTU.q1ORKN("VideoEncoderSession", "There's no VideoEncoder to release! Finish release completer.");
            this.qLLw0g.eLbhX59K(null);
            return;
        }
        BcXKTU.eszJ2B0a("VideoEncoderSession", "VideoEncoder is releasing: " + this.zDWsfFRp);
        this.zDWsfFRp.release();
        this.zDWsfFRp.ivfTYNl().yxejkub(new Runnable() { // from class: dyzrs.ZQB7k
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.qLLw0g.eLbhX59K(null);
            }
        }, this.aXYSYCVY);
        this.zDWsfFRp = null;
    }

    public void mTWLV(Executor executor, zp09c.HicDZW.AAnYcst.MY3jR mY3jR) {
        this.dUI84 = executor;
        this.oZ7qYn = mY3jR;
    }

    public final void oZ7qYn() {
        int iOrdinal = this.rjljd6i.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            jAM6dcNA();
            return;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            BcXKTU.eszJ2B0a("VideoEncoderSession", "closeInternal in " + this.rjljd6i + " state");
            this.rjljd6i = AAnYcst.PENDING_RELEASE;
            return;
        }
        if (iOrdinal == 4) {
            BcXKTU.eszJ2B0a("VideoEncoderSession", "closeInternal in RELEASED state, No-op");
            return;
        }
        throw new IllegalStateException("State " + this.rjljd6i + " is not handled");
    }

    public kh5243.N1vNRFSd q1ORKN() {
        return z4yzqcs.SFMiYa.rtsRj(this.q1ORKN);
    }

    public Surface qLLw0g() {
        if (this.rjljd6i != AAnYcst.READY) {
            return null;
        }
        return this.ivfTYNl;
    }

    public kh5243.N1vNRFSd rJCQt16() {
        oZ7qYn();
        return z4yzqcs.SFMiYa.rtsRj(this.zPJpxWz);
    }

    public kh5243.N1vNRFSd rjljd6i(final Wl27nX2 wl27nX2, final D4KLUvX d4KLUvX) {
        if (this.rjljd6i.ordinal() != 0) {
            return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("configure() shouldn't be called in " + this.rjljd6i));
        }
        this.rjljd6i = AAnYcst.INITIALIZING;
        this.osx7Pl0E = wl27nX2;
        BcXKTU.eszJ2B0a("VideoEncoderSession", "Create VideoEncoderSession: " + this);
        this.zPJpxWz = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: dyzrs.AL02fFI
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return DrXCNOo9.eLbhX59K(this.eszJ2B0a, mY3jR);
            }
        });
        this.q1ORKN = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: dyzrs.VX4rr
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return DrXCNOo9.ivfTYNl(this.eszJ2B0a, mY3jR);
            }
        });
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: dyzrs.ZnYtB8l
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return DrXCNOo9.osx7Pl0E(this.eszJ2B0a, wl27nX2, d4KLUvX, mY3jR);
            }
        });
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdEszJ2B0a, new MY3jR(), this.aXYSYCVY);
        return z4yzqcs.SFMiYa.rtsRj(n1vNRFSdEszJ2B0a);
    }

    public String toString() {
        return "VideoEncoderSession@" + hashCode() + " for " + Objects.toString(this.osx7Pl0E, "SURFACE_REQUEST_NOT_CONFIGURED");
    }

    public zp09c.HicDZW uTIfLNK0() {
        return this.zDWsfFRp;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[RETURN] */
    public boolean uYRSwDm(Wl27nX2 wl27nX2) {
        int iOrdinal = this.rjljd6i.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (this.osx7Pl0E == wl27nX2) {
                    return true;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new IllegalStateException("State " + this.rjljd6i + " is not handled");
                    }
                } else if (this.osx7Pl0E == wl27nX2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void yxejkub(Wl27nX2.W7Cnq5 w7Cnq5) {
        BcXKTU.eszJ2B0a("VideoEncoderSession", "Surface can be closed: " + w7Cnq5.aXYSYCVY().hashCode());
        Surface surfaceAXYSYCVY = w7Cnq5.aXYSYCVY();
        if (surfaceAXYSYCVY != this.ivfTYNl) {
            surfaceAXYSYCVY.release();
            return;
        }
        this.ivfTYNl = null;
        this.uTIfLNK0.eLbhX59K(this.zDWsfFRp);
        oZ7qYn();
    }

    public final void zPJpxWz(final Wl27nX2 wl27nX2, D4KLUvX d4KLUvX, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        try {
            zp09c.HicDZW hicDZWEszJ2B0a = this.eLbhX59K.eszJ2B0a(this.eszJ2B0a, d4KLUvX, wl27nX2.jAM6dcNA());
            this.zDWsfFRp = hicDZWEszJ2B0a;
            zp09c.HicDZW.MY3jR mY3jRZDWsfFRp = hicDZWEszJ2B0a.zDWsfFRp();
            if (mY3jRZDWsfFRp instanceof zp09c.HicDZW.AAnYcst) {
                ((zp09c.HicDZW.AAnYcst) mY3jRZDWsfFRp).eszJ2B0a(this.aXYSYCVY, new zp09c.HicDZW.AAnYcst.MY3jR() { // from class: dyzrs.Kuh1mAB7
                    @Override // zp09c.HicDZW.AAnYcst.MY3jR
                    public final void eszJ2B0a(Surface surface) {
                        DrXCNOo9.dUI84(this.eszJ2B0a, mY3jR, wl27nX2, surface);
                    }
                });
            } else {
                mY3jR.osx7Pl0E(new AssertionError("The EncoderInput of video isn't a SurfaceInput."));
            }
        } catch (zp09c.Db8eU7XV e10) {
            BcXKTU.zDWsfFRp("VideoEncoderSession", "Unable to initialize video encoder.", e10);
            mY3jR.osx7Pl0E(e10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            BcXKTU.uTIfLNK0("VideoEncoderSession", "VideoEncoder configuration failed.", th2);
            DrXCNOo9.this.jAM6dcNA();
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(zp09c.HicDZW hicDZW) {
        }
    }
}
