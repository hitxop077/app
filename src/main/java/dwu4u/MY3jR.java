package dwu4u;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static MY3jR oZ7qYn;
    public long aXYSYCVY;
    public String eLbhX59K;
    public String eszJ2B0a;
    public boolean ivfTYNl;
    public String zDWsfFRp;
    public static final C1330MY3jR osx7Pl0E = new C1330MY3jR(null);
    public static final String dUI84 = MY3jR.class.getCanonicalName();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements IInterface {
        public static final C1329MY3jR vo5p9AUA = new C1329MY3jR(null);
        public final IBinder njNibPNp;

        /* JADX INFO: renamed from: dwu4u.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1329MY3jR {
            public /* synthetic */ C1329MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C1329MY3jR() {
            }
        }

        public AAnYcst(IBinder binder) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            this.njNibPNp = binder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.njNibPNp;
        }

        public final String m8rcW6() {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.njNibPNp.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean ouycaSm() {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.njNibPNp.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: dwu4u.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C1330MY3jR {
        public /* synthetic */ C1330MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY(Context context) {
            MY3jR mY3jRELbhX59K = eLbhX59K(context);
            if (mY3jRELbhX59K != null) {
                return mY3jRELbhX59K;
            }
            MY3jR mY3jRZDWsfFRp = zDWsfFRp(context);
            return mY3jRZDWsfFRp == null ? new MY3jR() : mY3jRZDWsfFRp;
        }

        public final boolean dUI84(Context context) {
            Method methodD3penA = RkdvoZ.d3penA("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodD3penA == null) {
                return false;
            }
            Object objM7KrVcu = RkdvoZ.m7KrVcu(null, methodD3penA, context);
            return (objM7KrVcu instanceof Integer) && Intrinsics.areEqual(objM7KrVcu, (Object) 0);
        }

        public final MY3jR eLbhX59K(Context context) {
            Method methodD3penA;
            Object objM7KrVcu;
            try {
                if (!dUI84(context) || (methodD3penA = RkdvoZ.d3penA("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objM7KrVcu = RkdvoZ.m7KrVcu(null, methodD3penA, context)) == null) {
                    return null;
                }
                boolean zBooleanValue = false;
                Method methodCeTXybVl = RkdvoZ.ceTXybVl(objM7KrVcu.getClass(), "getId", new Class[0]);
                Method methodCeTXybVl2 = RkdvoZ.ceTXybVl(objM7KrVcu.getClass(), YXAkFhvmrjl.PrlpnxfSrLUUJY, new Class[0]);
                if (methodCeTXybVl != null && methodCeTXybVl2 != null) {
                    MY3jR mY3jR = new MY3jR();
                    mY3jR.eszJ2B0a = (String) RkdvoZ.m7KrVcu(objM7KrVcu, methodCeTXybVl, new Object[0]);
                    Boolean bool = (Boolean) RkdvoZ.m7KrVcu(objM7KrVcu, methodCeTXybVl2, new Object[0]);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    mY3jR.ivfTYNl = zBooleanValue;
                    return mY3jR;
                }
                return null;
            } catch (Exception e10) {
                RkdvoZ.wZvYQ("android_id", e10);
                return null;
            }
        }

        public final MY3jR eszJ2B0a(MY3jR mY3jR) {
            mY3jR.aXYSYCVY = System.currentTimeMillis();
            MY3jR.oZ7qYn = mY3jR;
            return mY3jR;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x0070 A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #4 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0066, B:25:0x0087, B:27:0x008d, B:29:0x0092, B:31:0x0097, B:21:0x0070, B:23:0x007f, B:54:0x00f6, B:55:0x00fd), top: B:70:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x007f A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #4 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0066, B:25:0x0087, B:27:0x008d, B:29:0x0092, B:31:0x0097, B:21:0x0070, B:23:0x007f, B:54:0x00f6, B:55:0x00fd), top: B:70:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x011a  */
        /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
        public final MY3jR ivfTYNl(Context context) throws Throwable {
            Exception exc;
            Cursor cursor;
            Throwable th2;
            Uri uri;
            String str;
            Uri uri2;
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jRAXYSYCVY = aXYSYCVY(context);
            Cursor cursor2 = null;
            try {
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new ui8rywy.HicDZW("getAttributionIdentifiers cannot be called on the main thread.");
                }
                MY3jR mY3jR = MY3jR.oZ7qYn;
                if (mY3jR != null && System.currentTimeMillis() - mY3jR.aXYSYCVY < BonusExtensionDefaults.MILLIS_PER_HOUR) {
                    return mY3jR;
                }
                String[] strArr = {"aid", "androidid", "limit_tracking"};
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    dwu4u.RFQ3AA8 rfq3aa8 = dwu4u.RFQ3AA8.eszJ2B0a;
                    String str2 = providerInfoResolveContentProvider.packageName;
                    Intrinsics.checkNotNullExpressionValue(str2, "contentProviderInfo.packageName");
                    if (dwu4u.RFQ3AA8.eszJ2B0a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            dwu4u.RFQ3AA8 rfq3aa9 = dwu4u.RFQ3AA8.eszJ2B0a;
                            str = providerInfoResolveContentProvider2.packageName;
                            Intrinsics.checkNotNullExpressionValue(str, "wakizashiProviderInfo.packageName");
                            if (dwu4u.RFQ3AA8.eszJ2B0a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            }
                        }
                        uri = null;
                    }
                    uri = uri2;
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        dwu4u.RFQ3AA8 rfq3aa10 = dwu4u.RFQ3AA8.eszJ2B0a;
                        str = providerInfoResolveContentProvider2.packageName;
                        Intrinsics.checkNotNullExpressionValue(str, "wakizashiProviderInfo.packageName");
                        if (dwu4u.RFQ3AA8.eszJ2B0a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        }
                    }
                    uri = null;
                }
                String strOsx7Pl0E = osx7Pl0E(context);
                if (strOsx7Pl0E != null) {
                    mY3jRAXYSYCVY.zDWsfFRp = strOsx7Pl0E;
                }
                if (uri == null) {
                    return eszJ2B0a(mY3jRAXYSYCVY);
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("aid");
                            int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                            int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                            mY3jRAXYSYCVY.eLbhX59K = cursorQuery.getString(columnIndex);
                            if (columnIndex2 > 0 && columnIndex3 > 0 && mY3jRAXYSYCVY.oZ7qYn() == null) {
                                mY3jRAXYSYCVY.eszJ2B0a = cursorQuery.getString(columnIndex2);
                                mY3jRAXYSYCVY.ivfTYNl = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                            }
                            cursorQuery.close();
                            return eszJ2B0a(mY3jRAXYSYCVY);
                        }
                    } catch (Exception e10) {
                        cursor = cursorQuery;
                        exc = e10;
                        try {
                            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                            RkdvoZ.akPTh9t(MY3jR.dUI84, Intrinsics.stringPlus("Caught unexpected exception in getAttributionId(): ", exc));
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            cursor2 = cursor;
                            if (cursor2 == null) {
                                throw th2;
                            }
                            cursor2.close();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor2 = cursorQuery;
                        th2 = th;
                        if (cursor2 == null) {
                            throw th2;
                        }
                        cursor2.close();
                        throw th2;
                    }
                }
                MY3jR mY3jREszJ2B0a = eszJ2B0a(mY3jRAXYSYCVY);
                if (cursorQuery == null) {
                    return mY3jREszJ2B0a;
                }
                cursorQuery.close();
                return mY3jREszJ2B0a;
            } catch (Exception e11) {
                exc = e11;
                cursor = null;
            } catch (Throwable th5) {
                th = th5;
            }
        }

        public final boolean oZ7qYn(Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jRIvfTYNl = ivfTYNl(context);
            return mY3jRIvfTYNl != null && mY3jRIvfTYNl.q1ORKN();
        }

        public final String osx7Pl0E(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return packageManager.getInstallerPackageName(context.getPackageName());
        }

        public final MY3jR zDWsfFRp(Context context) {
            if (!dUI84(context)) {
                return null;
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, rfq3aa8, 1)) {
                        AAnYcst aAnYcst = new AAnYcst(rfq3aa8.eszJ2B0a());
                        MY3jR mY3jR = new MY3jR();
                        mY3jR.eszJ2B0a = aAnYcst.m8rcW6();
                        mY3jR.ivfTYNl = aAnYcst.ouycaSm();
                        return mY3jR;
                    }
                } catch (Exception e10) {
                    RkdvoZ.wZvYQ("android_id", e10);
                } finally {
                    context.unbindService(rfq3aa8);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        public C1330MY3jR() {
        }
    }

    public static final MY3jR qLLw0g(Context context) {
        return osx7Pl0E.ivfTYNl(context);
    }

    public final String oZ7qYn() {
        if (ui8rywy.O5Z56VT6.wtGiK9b() && ui8rywy.O5Z56VT6.qLLw0g()) {
            return this.eszJ2B0a;
        }
        return null;
    }

    public final boolean q1ORKN() {
        return this.ivfTYNl;
    }

    public final String rjljd6i() {
        return this.zDWsfFRp;
    }

    public final String zPJpxWz() {
        return this.eLbhX59K;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements ServiceConnection {
        public final AtomicBoolean njNibPNp = new AtomicBoolean(false);
        public final BlockingQueue vo5p9AUA = new LinkedBlockingDeque();

        public final IBinder eszJ2B0a() throws InterruptedException {
            if (this.njNibPNp.compareAndSet(true, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            Object objTake = this.vo5p9AUA.take();
            Intrinsics.checkNotNullExpressionValue(objTake, "queue.take()");
            return (IBinder) objTake;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.vo5p9AUA.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
