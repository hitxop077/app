package nuw20tz;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.MHwrO;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.QuirkSettingsLoader;
import androidx.camera.core.impl.Xad7syi;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public final Object aXYSYCVY;
    public androidx.camera.core.impl.I1KGSb0S dUI84;
    public final ZKBAd eLbhX59K;
    public final androidx.camera.core.impl.AL02fFI eszJ2B0a;
    public final Handler ivfTYNl;
    public final int jAM6dcNA;
    public kh5243.N1vNRFSd mTWLV;
    public androidx.camera.core.impl.RNKsLmd oZ7qYn;
    public final HandlerThread osx7Pl0E;
    public final CpUzy q1ORKN;
    public H8UuVVi qLLw0g;
    public final Integer rJCQt16;
    public CkUmZ9 rjljd6i;
    public final kh5243.N1vNRFSd uTIfLNK0;
    public final androidx.camera.core.impl.FsJiNjAN uYRSwDm;
    public MY3jR yxejkub;
    public final Executor zDWsfFRp;
    public o6e1e5.VVpVRy zPJpxWz;
    public static final Object rtsRj = new Object();
    public static final SparseArray oyaOvpOs = new SparseArray();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public GMtmhHQ(Context context, ZKBAd.AAnYcst aAnYcst) {
        this(context, aAnYcst, new QuirkSettingsLoader());
    }

    public static /* synthetic */ void aXYSYCVY(GMtmhHQ gMtmhHQ, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        gMtmhHQ.dUI84.shutdown();
        if (gMtmhHQ.osx7Pl0E != null) {
            Executor executor = gMtmhHQ.zDWsfFRp;
            if (executor instanceof Gyx10a) {
                ((Gyx10a) executor).eLbhX59K();
            }
            gMtmhHQ.osx7Pl0E.quit();
        }
        mY3jR.eLbhX59K(null);
    }

    public static /* synthetic */ Object eLbhX59K(GMtmhHQ gMtmhHQ, Context context, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        gMtmhHQ.uYRSwDm(gMtmhHQ.zDWsfFRp, SystemClock.elapsedRealtime(), 1, context, mY3jR);
        return "CameraX initInternal";
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0136  */
    /* JADX WARN: Code duplicated, block: B:39:0x016f A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x017d A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0184 A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0188 A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x01b4 A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b8 A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01bc A[Catch: all -> 0x01cb, TRY_LEAVE, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0188, please report this as an issue */
    public static /* synthetic */ void eszJ2B0a(final GMtmhHQ gMtmhHQ, Context context, final Executor executor, final int i10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, final long j10) {
        CpUzy.RFQ3AA8 rfq3aa8ZDWsfFRp;
        gMtmhHQ.getClass();
        zsspz4.MY3jR.eLbhX59K("CX:initAndRetryRecursively");
        final Context contextEszJ2B0a = irvr1b.N1vNRFSd.eszJ2B0a(context);
        try {
            try {
                androidx.camera.core.impl.I1KGSb0S.MY3jR mY3jRBaBvqf = gMtmhHQ.eLbhX59K.baBvqf(null);
                if (mY3jRBaBvqf == null) {
                    throw new ROakya(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                androidx.camera.core.impl.B7egvu b7egvuEszJ2B0a = androidx.camera.core.impl.B7egvu.eszJ2B0a(gMtmhHQ.zDWsfFRp, gMtmhHQ.ivfTYNl);
                JmXmcSi jmXmcSiDhljW = gMtmhHQ.eLbhX59K.dhljW(null);
                long jZlPyDfl = gMtmhHQ.eLbhX59K.zlPyDfl();
                CkUmZ9.RFQ3AA8 rfq3aa8E13FQ6 = gMtmhHQ.eLbhX59K.e13FQ6(null);
                if (rfq3aa8E13FQ6 == null) {
                    throw new ROakya(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                gMtmhHQ.rjljd6i = rfq3aa8E13FQ6.eszJ2B0a(contextEszJ2B0a);
                o6e1e5.SFMiYa sFMiYa = new o6e1e5.SFMiYa(gMtmhHQ.rjljd6i, null);
                gMtmhHQ.zPJpxWz = sFMiYa;
                gMtmhHQ.dUI84 = mY3jRBaBvqf.eszJ2B0a(contextEszJ2B0a, b7egvuEszJ2B0a, jmXmcSiDhljW, jZlPyDfl, gMtmhHQ.eLbhX59K, sFMiYa);
                androidx.camera.core.impl.RNKsLmd.MY3jR mY3jRSupclA = gMtmhHQ.eLbhX59K.supclA(null);
                if (mY3jRSupclA == null) {
                    throw new ROakya(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                androidx.camera.core.impl.RNKsLmd rNKsLmdEszJ2B0a = mY3jRSupclA.eszJ2B0a(contextEszJ2B0a, gMtmhHQ.dUI84.eszJ2B0a(), gMtmhHQ.dUI84.zDWsfFRp());
                gMtmhHQ.oZ7qYn = rNKsLmdEszJ2B0a;
                gMtmhHQ.zPJpxWz.aXYSYCVY(rNKsLmdEszJ2B0a);
                if (executor instanceof Gyx10a) {
                    ((Gyx10a) executor).zDWsfFRp(gMtmhHQ.dUI84);
                }
                gMtmhHQ.eszJ2B0a.uYRSwDm(gMtmhHQ.dUI84);
                ctc37xy.MY3jR mY3jRIvfTYNl = gMtmhHQ.dUI84.ivfTYNl();
                mY3jRIvfTYNl.aXYSYCVY(gMtmhHQ.eszJ2B0a);
                gMtmhHQ.qLLw0g = new LksRT6(gMtmhHQ.eszJ2B0a, mY3jRIvfTYNl, gMtmhHQ.rjljd6i, gMtmhHQ.zPJpxWz);
                Iterator it2 = gMtmhHQ.eszJ2B0a.uTIfLNK0().iterator();
                while (it2.hasNext()) {
                    ((androidx.camera.core.impl.QChIE25g) it2.next()).osx7Pl0E().dUI84(gMtmhHQ.qLLw0g);
                }
                gMtmhHQ.uYRSwDm.sMxPLer(gMtmhHQ.dUI84, gMtmhHQ.eszJ2B0a);
                gMtmhHQ.uYRSwDm.rjljd6i(gMtmhHQ.oZ7qYn);
                gMtmhHQ.uYRSwDm.rjljd6i(gMtmhHQ.dUI84.ivfTYNl());
                androidx.camera.core.impl.TPlO3.eszJ2B0a(contextEszJ2B0a, gMtmhHQ.eszJ2B0a, jmXmcSiDhljW);
                if (i10 > 1) {
                    gMtmhHQ.rtsRj(null);
                }
                gMtmhHQ.mTWLV();
                mY3jR.eLbhX59K(null);
                zsspz4.MY3jR.osx7Pl0E();
            } catch (androidx.camera.core.impl.TPlO3.AAnYcst e10) {
                e = e10;
                androidx.camera.core.impl.Kuh1mAB7 kuh1mAB7 = new androidx.camera.core.impl.Kuh1mAB7(j10, i10, e);
                rfq3aa8ZDWsfFRp = gMtmhHQ.q1ORKN.zDWsfFRp(kuh1mAB7);
                gMtmhHQ.rtsRj(kuh1mAB7);
                gMtmhHQ.uYRSwDm.bsO5Vo();
                if (rfq3aa8ZDWsfFRp.zDWsfFRp() || i10 >= Integer.MAX_VALUE) {
                    synchronized (gMtmhHQ.aXYSYCVY) {
                        gMtmhHQ.yxejkub = MY3jR.INITIALIZING_ERROR;
                    }
                    if (rfq3aa8ZDWsfFRp.eLbhX59K()) {
                        gMtmhHQ.mTWLV();
                        mY3jR.eLbhX59K(null);
                    } else if (e instanceof androidx.camera.core.impl.TPlO3.AAnYcst) {
                        String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((androidx.camera.core.impl.TPlO3.AAnYcst) e).getAvailableCameraCount();
                        BcXKTU.zDWsfFRp("CameraX", str, e);
                        mY3jR.osx7Pl0E(new ROakya(new XR9Xco(3, str)));
                    } else if (e instanceof ROakya) {
                        mY3jR.osx7Pl0E(e);
                    } else {
                        mY3jR.osx7Pl0E(new ROakya(e));
                    }
                } else {
                    BcXKTU.uTIfLNK0("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
                    p4g65ppv.HicDZW.aXYSYCVY(gMtmhHQ.ivfTYNl, new Runnable() { // from class: nuw20tz.ItX6BnZf
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.uYRSwDm(executor, j10, i10 + 1, contextEszJ2B0a, mY3jR);
                        }
                    }, "retry_token", rfq3aa8ZDWsfFRp.aXYSYCVY());
                }
                zsspz4.MY3jR.osx7Pl0E();
            } catch (RuntimeException e11) {
                e = e11;
                androidx.camera.core.impl.Kuh1mAB7 kuh1mAB8 = new androidx.camera.core.impl.Kuh1mAB7(j10, i10, e);
                rfq3aa8ZDWsfFRp = gMtmhHQ.q1ORKN.zDWsfFRp(kuh1mAB8);
                gMtmhHQ.rtsRj(kuh1mAB8);
                gMtmhHQ.uYRSwDm.bsO5Vo();
                if (rfq3aa8ZDWsfFRp.zDWsfFRp()) {
                    synchronized (gMtmhHQ.aXYSYCVY) {
                        gMtmhHQ.yxejkub = MY3jR.INITIALIZING_ERROR;
                        if (rfq3aa8ZDWsfFRp.eLbhX59K()) {
                            gMtmhHQ.mTWLV();
                            mY3jR.eLbhX59K(null);
                        } else if (e instanceof androidx.camera.core.impl.TPlO3.AAnYcst) {
                            String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((androidx.camera.core.impl.TPlO3.AAnYcst) e).getAvailableCameraCount();
                            BcXKTU.zDWsfFRp("CameraX", str2, e);
                            mY3jR.osx7Pl0E(new ROakya(new XR9Xco(3, str2)));
                        } else if (e instanceof ROakya) {
                            mY3jR.osx7Pl0E(e);
                        } else {
                            mY3jR.osx7Pl0E(new ROakya(e));
                        }
                    }
                } else {
                    synchronized (gMtmhHQ.aXYSYCVY) {
                        gMtmhHQ.yxejkub = MY3jR.INITIALIZING_ERROR;
                        if (rfq3aa8ZDWsfFRp.eLbhX59K()) {
                            gMtmhHQ.mTWLV();
                            mY3jR.eLbhX59K(null);
                        } else if (e instanceof androidx.camera.core.impl.TPlO3.AAnYcst) {
                            String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((androidx.camera.core.impl.TPlO3.AAnYcst) e).getAvailableCameraCount();
                            BcXKTU.zDWsfFRp("CameraX", str3, e);
                            mY3jR.osx7Pl0E(new ROakya(new XR9Xco(3, str3)));
                        } else if (e instanceof ROakya) {
                            mY3jR.osx7Pl0E(e);
                        } else {
                            mY3jR.osx7Pl0E(new ROakya(e));
                        }
                    }
                }
                zsspz4.MY3jR.osx7Pl0E();
            } catch (ROakya e12) {
                e = e12;
                androidx.camera.core.impl.Kuh1mAB7 kuh1mAB9 = new androidx.camera.core.impl.Kuh1mAB7(j10, i10, e);
                rfq3aa8ZDWsfFRp = gMtmhHQ.q1ORKN.zDWsfFRp(kuh1mAB9);
                gMtmhHQ.rtsRj(kuh1mAB9);
                gMtmhHQ.uYRSwDm.bsO5Vo();
                if (rfq3aa8ZDWsfFRp.zDWsfFRp()) {
                    synchronized (gMtmhHQ.aXYSYCVY) {
                        gMtmhHQ.yxejkub = MY3jR.INITIALIZING_ERROR;
                        if (rfq3aa8ZDWsfFRp.eLbhX59K()) {
                            gMtmhHQ.mTWLV();
                            mY3jR.eLbhX59K(null);
                        } else if (e instanceof androidx.camera.core.impl.TPlO3.AAnYcst) {
                            String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((androidx.camera.core.impl.TPlO3.AAnYcst) e).getAvailableCameraCount();
                            BcXKTU.zDWsfFRp("CameraX", str4, e);
                            mY3jR.osx7Pl0E(new ROakya(new XR9Xco(3, str4)));
                        } else if (e instanceof ROakya) {
                            mY3jR.osx7Pl0E(e);
                        } else {
                            mY3jR.osx7Pl0E(new ROakya(e));
                        }
                    }
                } else {
                    synchronized (gMtmhHQ.aXYSYCVY) {
                        gMtmhHQ.yxejkub = MY3jR.INITIALIZING_ERROR;
                        if (rfq3aa8ZDWsfFRp.eLbhX59K()) {
                            gMtmhHQ.mTWLV();
                            mY3jR.eLbhX59K(null);
                        } else if (e instanceof androidx.camera.core.impl.TPlO3.AAnYcst) {
                            String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((androidx.camera.core.impl.TPlO3.AAnYcst) e).getAvailableCameraCount();
                            BcXKTU.zDWsfFRp("CameraX", str5, e);
                            mY3jR.osx7Pl0E(new ROakya(new XR9Xco(3, str5)));
                        } else if (e instanceof ROakya) {
                            mY3jR.osx7Pl0E(e);
                        } else {
                            mY3jR.osx7Pl0E(new ROakya(e));
                        }
                    }
                }
                zsspz4.MY3jR.osx7Pl0E();
            }
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public static void n84TFkA9(Context context, Xad7syi xad7syi, cep38wc.MY3jR mY3jR) {
        if (xad7syi != null) {
            BcXKTU.eszJ2B0a("CameraX", "QuirkSettings from CameraXConfig: " + xad7syi);
        } else {
            xad7syi = (Xad7syi) mY3jR.apply(context);
            BcXKTU.eszJ2B0a("CameraX", "QuirkSettings from app metadata: " + xad7syi);
        }
        if (xad7syi == null) {
            xad7syi = MHwrO.aXYSYCVY;
            BcXKTU.eszJ2B0a("CameraX", "QuirkSettings by default: " + xad7syi);
        }
        MHwrO.aXYSYCVY().zDWsfFRp(xad7syi);
    }

    public static void osx7Pl0E(Integer num) {
        synchronized (rtsRj) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = oyaOvpOs;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                oyaOvpOs();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void oyaOvpOs() {
        SparseArray sparseArray = oyaOvpOs;
        if (sparseArray.size() == 0) {
            BcXKTU.rjljd6i();
            return;
        }
        if (sparseArray.get(3) != null) {
            BcXKTU.zPJpxWz(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            BcXKTU.zPJpxWz(4);
        } else if (sparseArray.get(5) != null) {
            BcXKTU.zPJpxWz(5);
        } else if (sparseArray.get(6) != null) {
            BcXKTU.zPJpxWz(6);
        }
    }

    public static ZKBAd.AAnYcst qLLw0g(Context context) {
        ComponentCallbacks2 componentCallbacks2AXYSYCVY = irvr1b.N1vNRFSd.aXYSYCVY(context);
        if (componentCallbacks2AXYSYCVY instanceof ZKBAd.AAnYcst) {
            return (ZKBAd.AAnYcst) componentCallbacks2AXYSYCVY;
        }
        try {
            Context contextEszJ2B0a = irvr1b.N1vNRFSd.eszJ2B0a(context);
            Bundle bundle = contextEszJ2B0a.getPackageManager().getServiceInfo(new ComponentName(contextEszJ2B0a, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (ZKBAd.AAnYcst) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            BcXKTU.eLbhX59K("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e11) {
            e = e11;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            BcXKTU.zDWsfFRp("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    public static void uTIfLNK0(Integer num) {
        synchronized (rtsRj) {
            try {
                if (num == null) {
                    return;
                }
                wodoxfe.HicDZW.eLbhX59K(num.intValue(), 3, 6, "minLogLevel");
                SparseArray sparseArray = oyaOvpOs;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + ((Integer) sparseArray.get(num.intValue())).intValue() : 1));
                oyaOvpOs();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object zDWsfFRp(final GMtmhHQ gMtmhHQ, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        gMtmhHQ.uYRSwDm.bsO5Vo();
        gMtmhHQ.eszJ2B0a.qLLw0g().yxejkub(new Runnable() { // from class: nuw20tz.AliKj1I
            @Override // java.lang.Runnable
            public final void run() {
                GMtmhHQ.aXYSYCVY(this.njNibPNp, mY3jR);
            }
        }, gMtmhHQ.zDWsfFRp);
        return "CameraX shutdownInternal";
    }

    public androidx.camera.core.impl.I1KGSb0S dUI84() {
        androidx.camera.core.impl.I1KGSb0S i1KGSb0S = this.dUI84;
        if (i1KGSb0S != null) {
            return i1KGSb0S;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public final kh5243.N1vNRFSd jAM6dcNA() {
        synchronized (this.aXYSYCVY) {
            try {
                this.ivfTYNl.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.yxejkub.ordinal();
                if (iOrdinal == 0) {
                    this.yxejkub = MY3jR.SHUTDOWN;
                    return z4yzqcs.SFMiYa.mTWLV(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.yxejkub = MY3jR.SHUTDOWN;
                    osx7Pl0E(this.rJCQt16);
                    this.mTWLV = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.PGzD6265
                        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                        public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                            return GMtmhHQ.zDWsfFRp(this.eszJ2B0a, mY3jR);
                        }
                    });
                }
                return this.mTWLV;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void mTWLV() {
        synchronized (this.aXYSYCVY) {
            this.yxejkub = MY3jR.INITIALIZED;
        }
    }

    public androidx.camera.core.impl.AL02fFI oZ7qYn() {
        return this.eszJ2B0a;
    }

    public kh5243.N1vNRFSd q1ORKN() {
        return this.uTIfLNK0;
    }

    public kh5243.N1vNRFSd rJCQt16() {
        return jAM6dcNA();
    }

    public H8UuVVi rjljd6i() {
        H8UuVVi h8UuVVi = this.qLLw0g;
        if (h8UuVVi != null) {
            return h8UuVVi;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public final void rtsRj(CpUzy.AAnYcst aAnYcst) {
        if (zsspz4.MY3jR.oZ7qYn()) {
            zsspz4.MY3jR.zPJpxWz("CX:CameraProvider-RetryStatus", aAnYcst != null ? aAnYcst.ivfTYNl() : -1);
        }
    }

    public final void uYRSwDm(final Executor executor, final long j10, final int i10, final Context context, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        executor.execute(new Runnable() { // from class: nuw20tz.IMpOqqn
            @Override // java.lang.Runnable
            public final void run() {
                GMtmhHQ.eszJ2B0a(this.njNibPNp, context, executor, i10, mY3jR, j10);
            }
        });
    }

    public final kh5243.N1vNRFSd yxejkub(final Context context) {
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a;
        synchronized (this.aXYSYCVY) {
            wodoxfe.HicDZW.zPJpxWz(this.yxejkub == MY3jR.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.yxejkub = MY3jR.INITIALIZING;
            n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nuw20tz.RkdvoZ
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return GMtmhHQ.eLbhX59K(this.eszJ2B0a, context, mY3jR);
                }
            });
        }
        return n1vNRFSdEszJ2B0a;
    }

    public int zPJpxWz() {
        return this.jAM6dcNA;
    }

    public GMtmhHQ(Context context, ZKBAd.AAnYcst aAnYcst, cep38wc.MY3jR mY3jR) {
        this.eszJ2B0a = new androidx.camera.core.impl.AL02fFI();
        this.aXYSYCVY = new Object();
        this.yxejkub = MY3jR.UNINITIALIZED;
        this.mTWLV = z4yzqcs.SFMiYa.mTWLV(null);
        if (aAnYcst != null) {
            this.eLbhX59K = aAnYcst.getCameraXConfig();
        } else {
            ZKBAd.AAnYcst aAnYcstQLLw0g = qLLw0g(context);
            if (aAnYcstQLLw0g == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.eLbhX59K = aAnYcstQLLw0g.getCameraXConfig();
        }
        n84TFkA9(context, this.eLbhX59K.cn2fu(), mY3jR);
        this.jAM6dcNA = this.eLbhX59K.gbFHS2();
        Executor executorPXVfQS = this.eLbhX59K.pXVfQS(null);
        Handler handlerQCP0O = this.eLbhX59K.qCP0O(null);
        executorPXVfQS = executorPXVfQS == null ? new Gyx10a() : executorPXVfQS;
        this.zDWsfFRp = executorPXVfQS;
        if (handlerQCP0O == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.osx7Pl0E = handlerThread;
            handlerThread.start();
            this.ivfTYNl = p4g65ppv.HicDZW.eszJ2B0a(handlerThread.getLooper());
        } else {
            this.osx7Pl0E = null;
            this.ivfTYNl = handlerQCP0O;
        }
        Integer num = (Integer) this.eLbhX59K.zDWsfFRp(ZKBAd.gOqrBax, null);
        this.rJCQt16 = num;
        uTIfLNK0(num);
        this.q1ORKN = new CpUzy.MY3jR(this.eLbhX59K.oFBLnx7()).eszJ2B0a();
        this.uYRSwDm = new androidx.camera.core.impl.FsJiNjAN(executorPXVfQS);
        this.uTIfLNK0 = yxejkub(context);
    }
}
