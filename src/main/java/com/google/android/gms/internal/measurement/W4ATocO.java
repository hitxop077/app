package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W4ATocO implements OSWQdga {
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean();
    public HashMap aXYSYCVY = null;
    public final HashMap eLbhX59K = new HashMap(16, 1.0f);
    public final HashMap zDWsfFRp = new HashMap(16, 1.0f);
    public final HashMap ivfTYNl = new HashMap(16, 1.0f);
    public final HashMap osx7Pl0E = new HashMap(16, 1.0f);
    public Object dUI84 = null;
    public boolean oZ7qYn = false;
    public String[] rjljd6i = new String[0];
    public final IN53Wicu zPJpxWz = new BlLMP4ep();

    @Override // com.google.android.gms.internal.measurement.OSWQdga
    public final String eszJ2B0a(ContentResolver contentResolver, String str, String str2) {
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.eszJ2B0a.set(false);
                    this.aXYSYCVY = new HashMap(16, 1.0f);
                    this.dUI84 = new Object();
                    contentResolver.registerContentObserver(VvllXs.eszJ2B0a, true, new QtOdFx9(this, null));
                } else if (this.eszJ2B0a.getAndSet(false)) {
                    this.aXYSYCVY.clear();
                    this.eLbhX59K.clear();
                    this.zDWsfFRp.clear();
                    this.ivfTYNl.clear();
                    this.osx7Pl0E.clear();
                    this.dUI84 = new Object();
                    this.oZ7qYn = false;
                }
                Object obj = this.dUI84;
                if (this.aXYSYCVY.containsKey(str)) {
                    String str3 = (String) this.aXYSYCVY.get(str);
                    return str3 != null ? str3 : null;
                }
                for (String str4 : this.rjljd6i) {
                    if (str.startsWith(str4)) {
                        if (!this.oZ7qYn) {
                            try {
                                HashMap map = (HashMap) this.zPJpxWz.aXYSYCVY(contentResolver, this.rjljd6i, new GOEop() { // from class: com.google.android.gms.internal.measurement.H6jfjr
                                    @Override // com.google.android.gms.internal.measurement.GOEop
                                    public final Map osx7Pl0E(int i10) {
                                        return new HashMap(i10, 1.0f);
                                    }
                                });
                                if (!map.isEmpty()) {
                                    Set setKeySet = map.keySet();
                                    setKeySet.removeAll(this.eLbhX59K.keySet());
                                    setKeySet.removeAll(this.zDWsfFRp.keySet());
                                    setKeySet.removeAll(this.ivfTYNl.keySet());
                                    setKeySet.removeAll(this.osx7Pl0E.keySet());
                                }
                                if (!map.isEmpty()) {
                                    if (this.aXYSYCVY.isEmpty()) {
                                        this.aXYSYCVY = map;
                                    } else {
                                        this.aXYSYCVY.putAll(map);
                                    }
                                }
                                this.oZ7qYn = true;
                            } catch (VxC6IxVA unused) {
                            }
                            if (this.aXYSYCVY.containsKey(str)) {
                                String str5 = (String) this.aXYSYCVY.get(str);
                                return str5 != null ? str5 : null;
                            }
                        }
                        return null;
                    }
                }
                try {
                    String strEszJ2B0a = this.zPJpxWz.eszJ2B0a(contentResolver, str);
                    if (strEszJ2B0a != null && strEszJ2B0a.equals(null)) {
                        strEszJ2B0a = null;
                    }
                    synchronized (this) {
                        try {
                            if (obj == this.dUI84) {
                                this.aXYSYCVY.put(str, strEszJ2B0a);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (strEszJ2B0a != null) {
                        return strEszJ2B0a;
                    }
                    return null;
                } catch (VxC6IxVA unused2) {
                    return null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
