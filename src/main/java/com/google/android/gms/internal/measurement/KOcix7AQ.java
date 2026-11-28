package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KOcix7AQ implements MsY3Fb1M {
    public static final Map oZ7qYn = new androidx.collection.MY3jR();
    public static final String[] rjljd6i = {"key", "value"};
    public final Uri aXYSYCVY;
    public final List dUI84;
    public final Runnable eLbhX59K;
    public final ContentResolver eszJ2B0a;
    public final Object ivfTYNl;
    public volatile Map osx7Pl0E;
    public final ContentObserver zDWsfFRp;

    public KOcix7AQ(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        G3aFYR0 g3aFYR0 = new G3aFYR0(this, null);
        this.zDWsfFRp = g3aFYR0;
        this.ivfTYNl = new Object();
        this.dUI84 = new ArrayList();
        com.google.common.base.O5Z56VT6.uYRSwDm(contentResolver);
        com.google.common.base.O5Z56VT6.uYRSwDm(uri);
        this.eszJ2B0a = contentResolver;
        this.aXYSYCVY = uri;
        this.eLbhX59K = runnable;
        contentResolver.registerContentObserver(uri, false, g3aFYR0);
    }

    public static KOcix7AQ eszJ2B0a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        KOcix7AQ kOcix7AQ;
        synchronized (KOcix7AQ.class) {
            Map map = oZ7qYn;
            kOcix7AQ = (KOcix7AQ) map.get(uri);
            if (kOcix7AQ == null) {
                try {
                    KOcix7AQ kOcix7AQ2 = new KOcix7AQ(contentResolver, uri, runnable);
                    try {
                        map.put(uri, kOcix7AQ2);
                    } catch (SecurityException unused) {
                    }
                    kOcix7AQ = kOcix7AQ2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return kOcix7AQ;
    }

    public static synchronized void zDWsfFRp() {
        try {
            for (KOcix7AQ kOcix7AQ : oZ7qYn.values()) {
                kOcix7AQ.eszJ2B0a.unregisterContentObserver(kOcix7AQ.zDWsfFRp);
            }
            oZ7qYn.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Map aXYSYCVY() {
        Map mapOsx7Pl0E = this.osx7Pl0E;
        if (mapOsx7Pl0E == null) {
            synchronized (this.ivfTYNl) {
                try {
                    mapOsx7Pl0E = this.osx7Pl0E;
                    if (mapOsx7Pl0E == null) {
                        mapOsx7Pl0E = osx7Pl0E();
                        this.osx7Pl0E = mapOsx7Pl0E;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mapOsx7Pl0E != null ? mapOsx7Pl0E : Collections.EMPTY_MAP;
    }

    @Override // com.google.android.gms.internal.measurement.MsY3Fb1M
    public final /* synthetic */ Object dUI84(String str) {
        return (String) aXYSYCVY().get(str);
    }

    public final /* synthetic */ Map eLbhX59K() {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.eszJ2B0a.acquireUnstableContentProviderClient(this.aXYSYCVY);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(this.aXYSYCVY, rjljd6i, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Map map = Collections.EMPTY_MAP;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map mY3jR = count <= 256 ? new androidx.collection.MY3jR(count) : new HashMap(count, 1.0f);
                    while (cursorQuery.moveToNext()) {
                        mY3jR.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (cursorQuery.isAfterLast()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return mY3jR;
                    }
                    Map map3 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return map3;
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (RemoteException unused) {
                Map map4 = Collections.EMPTY_MAP;
                contentProviderClientAcquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th4) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th4;
        }
    }

    public final void ivfTYNl() {
        synchronized (this.ivfTYNl) {
            this.osx7Pl0E = null;
            this.eLbhX59K.run();
        }
        synchronized (this) {
            try {
                Iterator it2 = this.dUI84.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Map osx7Pl0E() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return (Map) MoZI6DVe.eszJ2B0a(new U8IuGi0() { // from class: com.google.android.gms.internal.measurement.IoNC2g6m
                @Override // com.google.android.gms.internal.measurement.U8IuGi0
                public final Object zza() {
                    return this.eszJ2B0a.eLbhX59K();
                }
            });
        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
            return Collections.EMPTY_MAP;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
