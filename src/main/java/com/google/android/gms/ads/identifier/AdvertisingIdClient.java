package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import e6fh2.AAnYcst;
import f5zilcb.VVpVRy;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import qf5rr.N1vNRFSd;
import qf5rr.XbU7b;
import uchv3v.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AdvertisingIdClient {
    public XbU7b aXYSYCVY;
    public final long dUI84;
    public boolean eLbhX59K;
    public uchv3v.MY3jR eszJ2B0a;
    public y3uvzdrw.MY3jR ivfTYNl;
    public final Context osx7Pl0E;
    public final Object zDWsfFRp = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final boolean aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String str, boolean z10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
        }

        public boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            String str = this.eszJ2B0a;
            boolean z10 = this.aXYSYCVY;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z10);
            return sb2.toString();
        }
    }

    public AdvertisingIdClient(Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        VVpVRy.uTIfLNK0(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.osx7Pl0E = context;
        this.eLbhX59K = false;
        this.dUI84 = j10;
    }

    public static MY3jR eszJ2B0a(Context context) {
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.zDWsfFRp(false);
            MY3jR mY3jROsx7Pl0E = advertisingIdClient.osx7Pl0E(-1);
            advertisingIdClient.ivfTYNl(mY3jROsx7Pl0E, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            advertisingIdClient.eLbhX59K();
            return mY3jROsx7Pl0E;
        } catch (Throwable th2) {
            try {
                advertisingIdClient.ivfTYNl(null, true, 0.0f, -1L, "", th2);
                throw th2;
            } catch (Throwable th3) {
                advertisingIdClient.eLbhX59K();
                throw th3;
            }
        }
    }

    public final void dUI84() {
        synchronized (this.zDWsfFRp) {
            y3uvzdrw.MY3jR mY3jR = this.ivfTYNl;
            if (mY3jR != null) {
                mY3jR.gmzPK.countDown();
                try {
                    this.ivfTYNl.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.dUI84;
            if (j10 > 0) {
                this.ivfTYNl = new y3uvzdrw.MY3jR(this, j10);
            }
        }
    }

    public final void eLbhX59K() {
        VVpVRy.q1ORKN("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.osx7Pl0E == null || this.eszJ2B0a == null) {
                    return;
                }
                try {
                    if (this.eLbhX59K) {
                        AAnYcst.aXYSYCVY().eLbhX59K(this.osx7Pl0E, this.eszJ2B0a);
                    }
                } catch (Throwable unused) {
                }
                this.eLbhX59K = false;
                this.aXYSYCVY = null;
                this.eszJ2B0a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        eLbhX59K();
        super.finalize();
    }

    public final boolean ivfTYNl(MY3jR mY3jR, boolean z10, float f10, long j10, String str, Throwable th2) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (mY3jR != null) {
            map.put("limit_ad_tracking", true != mY3jR.aXYSYCVY() ? "0" : "1");
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            if (strEszJ2B0a != null) {
                map.put("ad_id_size", Integer.toString(strEszJ2B0a.length()));
            }
        }
        if (th2 != null) {
            map.put(AddMoneyConstants.THIRD_PARTY_ERROR, th2.getClass().getName());
        }
        map.put(Item.KEY_TAG, "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j10));
        new com.google.android.gms.ads.identifier.MY3jR(this, map).start();
        return true;
    }

    public final MY3jR osx7Pl0E(int i10) {
        MY3jR mY3jR;
        VVpVRy.q1ORKN("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.eLbhX59K) {
                    synchronized (this.zDWsfFRp) {
                        y3uvzdrw.MY3jR mY3jR2 = this.ivfTYNl;
                        if (mY3jR2 == null || !mY3jR2.zYD7SXW6) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        zDWsfFRp(false);
                        if (!this.eLbhX59K) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                VVpVRy.uTIfLNK0(this.eszJ2B0a);
                VVpVRy.uTIfLNK0(this.aXYSYCVY);
                try {
                    mY3jR = new MY3jR(this.aXYSYCVY.eszJ2B0a(), this.aXYSYCVY.qLLw0g(true));
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        dUI84();
        return mY3jR;
    }

    public final void zDWsfFRp(boolean z10) {
        VVpVRy.q1ORKN("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.eLbhX59K) {
                    eLbhX59K();
                }
                Context context = this.osx7Pl0E;
                try {
                    context.getPackageManager().getPackageInfo(SFConstants.COM_ANDROID_VENDING, 0);
                    int iZPJpxWz = uchv3v.XbU7b.oZ7qYn().zPJpxWz(context, 12451000);
                    if (iZPJpxWz != 0 && iZPJpxWz != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    uchv3v.MY3jR mY3jR = new uchv3v.MY3jR();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!AAnYcst.aXYSYCVY().eszJ2B0a(context, intent, mY3jR, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.eszJ2B0a = mY3jR;
                        try {
                            this.aXYSYCVY = N1vNRFSd.m8rcW6(mY3jR.eszJ2B0a(10000L, TimeUnit.MILLISECONDS));
                            this.eLbhX59K = true;
                            if (z10) {
                                dUI84();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new W7Cnq5(9);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static void aXYSYCVY(boolean z10) {
    }
}
