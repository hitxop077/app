package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZTkvew3 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final SharedPreferences eszJ2B0a;
    public final Executor ivfTYNl;
    public final ArrayDeque zDWsfFRp = new ArrayDeque();
    public boolean osx7Pl0E = false;

    public ZTkvew3(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.eszJ2B0a = sharedPreferences;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.ivfTYNl = executor;
    }

    public static ZTkvew3 eLbhX59K(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        ZTkvew3 zTkvew3 = new ZTkvew3(sharedPreferences, str, str2, executor);
        zTkvew3.zDWsfFRp();
        return zTkvew3;
    }

    public final boolean aXYSYCVY(boolean z10) {
        if (z10 && !this.osx7Pl0E) {
            rjljd6i();
        }
        return z10;
    }

    public String dUI84() {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            sb2.append(this.eLbhX59K);
        }
        return sb2.toString();
    }

    public String ivfTYNl() {
        String str;
        synchronized (this.zDWsfFRp) {
            str = (String) this.zDWsfFRp.peek();
        }
        return str;
    }

    public final void oZ7qYn() {
        synchronized (this.zDWsfFRp) {
            this.eszJ2B0a.edit().putString(this.aXYSYCVY, dUI84()).commit();
        }
    }

    public boolean osx7Pl0E(Object obj) {
        boolean zAXYSYCVY;
        synchronized (this.zDWsfFRp) {
            zAXYSYCVY = aXYSYCVY(this.zDWsfFRp.remove(obj));
        }
        return zAXYSYCVY;
    }

    public final void rjljd6i() {
        this.ivfTYNl.execute(new Runnable() { // from class: com.google.firebase.messaging.ECK8f
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oZ7qYn();
            }
        });
    }

    public final void zDWsfFRp() {
        synchronized (this.zDWsfFRp) {
            try {
                this.zDWsfFRp.clear();
                String string = this.eszJ2B0a.getString(this.aXYSYCVY, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.eLbhX59K)) {
                    String[] strArrSplit = string.split(this.eLbhX59K, -1);
                    int length = strArrSplit.length;
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.zDWsfFRp.add(str);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
