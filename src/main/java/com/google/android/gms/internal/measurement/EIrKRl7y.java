package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EIrKRl7y {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static volatile com.google.common.base.U080F eszJ2B0a;

        public static com.google.common.base.U080F eszJ2B0a(Context context) {
            com.google.common.base.U080F u080f;
            com.google.common.base.U080F u080fAXYSYCVY;
            com.google.common.base.U080F u080f2 = eszJ2B0a;
            if (u080f2 != null) {
                return u080f2;
            }
            synchronized (MY3jR.class) {
                try {
                    u080f = eszJ2B0a;
                    if (u080f == null) {
                        new EIrKRl7y();
                        if (TjMcvU.eLbhX59K(Build.TYPE, Build.TAGS)) {
                            if (BdD6v.eszJ2B0a() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            u080fAXYSYCVY = EIrKRl7y.aXYSYCVY(context);
                        } else {
                            u080fAXYSYCVY = com.google.common.base.U080F.absent();
                        }
                        u080f = u080fAXYSYCVY;
                        eszJ2B0a = u080f;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return u080f;
        }
    }

    public static com.google.common.base.U080F aXYSYCVY(Context context) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            com.google.common.base.U080F u080fZDWsfFRp = zDWsfFRp(context);
            return u080fZDWsfFRp.isPresent() ? com.google.common.base.U080F.of(eszJ2B0a(context, (File) u080fZDWsfFRp.get())) : com.google.common.base.U080F.absent();
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static final String eLbhX59K(String str) {
        return new String(str);
    }

    public static GYgUjW6 eszJ2B0a(Context context, File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                androidx.collection.ZQB7k zQB7k = new androidx.collection.ZQB7k();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String.valueOf(file);
                        context.getPackageName();
                        QZbqw9bE qZbqw9bE = new QZbqw9bE(zQB7k);
                        bufferedReader.close();
                        return qZbqw9bE;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length == 3) {
                        String strELbhX59K = eLbhX59K(strArrSplit[0]);
                        String strDecode = Uri.decode(eLbhX59K(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String strELbhX59K2 = eLbhX59K(strArrSplit[2]);
                            strDecode2 = Uri.decode(strELbhX59K2);
                            if (strDecode2.length() < 1024 || strDecode2 == strELbhX59K2) {
                                map.put(strELbhX59K2, strDecode2);
                            }
                        }
                        androidx.collection.ZQB7k zQB7k2 = (androidx.collection.ZQB7k) zQB7k.get(strELbhX59K);
                        if (zQB7k2 == null) {
                            zQB7k2 = new androidx.collection.ZQB7k();
                            zQB7k.put(strELbhX59K, zQB7k2);
                        }
                        zQB7k2.put(strDecode, strDecode2);
                    }
                    throw new RuntimeException(e);
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static com.google.common.base.U080F zDWsfFRp(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? com.google.common.base.U080F.of(file) : com.google.common.base.U080F.absent();
        } catch (RuntimeException unused) {
            return com.google.common.base.U080F.absent();
        }
    }
}
