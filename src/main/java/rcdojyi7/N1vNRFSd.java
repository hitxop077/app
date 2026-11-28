package rcdojyi7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import dwu4u.RkdvoZ;
import hby71.W7Cnq5;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static Boolean eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final String aXYSYCVY = N1vNRFSd.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements ServiceConnection {
        public final CountDownLatch njNibPNp = new CountDownLatch(1);
        public IBinder vo5p9AUA;

        public final IBinder eszJ2B0a() throws InterruptedException {
            this.njNibPNp.await(5L, TimeUnit.SECONDS);
            return this.vo5p9AUA;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.njNibPNp.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(serviceBinder, "serviceBinder");
            this.vo5p9AUA = serviceBinder;
            this.njNibPNp.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum MY3jR {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");

        private final String eventType;

        MY3jR(String str) {
            this.eventType = str;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.eventType;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum RFQ3AA8 {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static RFQ3AA8[] valuesCustom() {
            RFQ3AA8[] rfq3aa8ArrValuesCustom = values();
            return (RFQ3AA8[]) Arrays.copyOf(rfq3aa8ArrValuesCustom, rfq3aa8ArrValuesCustom.length);
        }
    }

    public static final boolean aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return false;
        }
        try {
            if (eLbhX59K == null) {
                eLbhX59K = Boolean.valueOf(eszJ2B0a.eszJ2B0a(O5Z56VT6.q1ORKN()) != null);
            }
            Boolean bool = eLbhX59K;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return false;
        }
    }

    public static final RFQ3AA8 eLbhX59K(String applicationId, List appEvents) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            return eszJ2B0a.zDWsfFRp(MY3jR.CUSTOM_APP_EVENTS, applicationId, appEvents);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return null;
        }
    }

    public static final RFQ3AA8 ivfTYNl(String applicationId) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            return eszJ2B0a.zDWsfFRp(MY3jR.MOBILE_APP_INSTALL, applicationId, CollectionsKt.emptyList());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return null;
        }
    }

    public final Intent eszJ2B0a(Context context) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && dwu4u.RFQ3AA8.eszJ2B0a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null && dwu4u.RFQ3AA8.eszJ2B0a(context, "com.facebook.wakizashi")) {
                    return intent2;
                }
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final RFQ3AA8 zDWsfFRp(MY3jR mY3jR, String str, List list) {
        RFQ3AA8 rfq3aa8;
        String str2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            RFQ3AA8 rfq3aa9 = RFQ3AA8.SERVICE_NOT_AVAILABLE;
            W7Cnq5.aXYSYCVY();
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            Intent intentEszJ2B0a = eszJ2B0a(contextQ1ORKN);
            if (intentEszJ2B0a == null) {
                return rfq3aa9;
            }
            AAnYcst aAnYcst = new AAnYcst();
            try {
                if (!contextQ1ORKN.bindService(intentEszJ2B0a, aAnYcst, 1)) {
                    return RFQ3AA8.SERVICE_ERROR;
                }
                try {
                    try {
                        IBinder iBinderEszJ2B0a = aAnYcst.eszJ2B0a();
                        if (iBinderEszJ2B0a != null) {
                            uqx8msff.MY3jR mY3jRM8rcW6 = uqx8msff.MY3jR.AbstractBinderC2287MY3jR.m8rcW6(iBinderEszJ2B0a);
                            Bundle bundleEszJ2B0a = LNd998w.eszJ2B0a(mY3jR, str, list);
                            if (bundleEszJ2B0a != null) {
                                mY3jRM8rcW6.hFmLjv(bundleEszJ2B0a);
                                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                                RkdvoZ.akPTh9t(aXYSYCVY, Intrinsics.stringPlus("Successfully sent events to the remote service: ", bundleEszJ2B0a));
                            }
                            rfq3aa9 = RFQ3AA8.OPERATION_SUCCESS;
                        }
                        contextQ1ORKN.unbindService(aAnYcst);
                        RkdvoZ rkdvoZ2 = RkdvoZ.eszJ2B0a;
                        RkdvoZ.akPTh9t(aXYSYCVY, "Unbound from the remote service");
                        return rfq3aa9;
                    } catch (InterruptedException e10) {
                        rfq3aa8 = RFQ3AA8.SERVICE_ERROR;
                        RkdvoZ rkdvoZ3 = RkdvoZ.eszJ2B0a;
                        str2 = aXYSYCVY;
                        RkdvoZ.wZvYQ(str2, e10);
                        contextQ1ORKN.unbindService(aAnYcst);
                        RkdvoZ.akPTh9t(str2, "Unbound from the remote service");
                        return rfq3aa8;
                    }
                } catch (RemoteException e11) {
                    rfq3aa8 = RFQ3AA8.SERVICE_ERROR;
                    RkdvoZ rkdvoZ4 = RkdvoZ.eszJ2B0a;
                    str2 = aXYSYCVY;
                    RkdvoZ.wZvYQ(str2, e11);
                    contextQ1ORKN.unbindService(aAnYcst);
                    RkdvoZ.akPTh9t(str2, "Unbound from the remote service");
                    return rfq3aa8;
                }
            } catch (Throwable th2) {
                contextQ1ORKN.unbindService(aAnYcst);
                RkdvoZ rkdvoZ5 = RkdvoZ.eszJ2B0a;
                RkdvoZ.akPTh9t(aXYSYCVY, "Unbound from the remote service");
                throw th2;
            }
        } catch (Throwable th3) {
            btgy23u.MY3jR.aXYSYCVY(th3, this);
            return null;
        }
    }
}
