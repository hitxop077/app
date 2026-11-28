package an89d;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a {
    public static int aXYSYCVY;
    public static Boolean eLbhX59K;
    public static String eszJ2B0a;

    public static boolean aXYSYCVY() {
        Boolean boolValueOf = eLbhX59K;
        if (boolValueOf == null) {
            if (U080F.qLLw0g()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objEszJ2B0a = com.google.android.gms.internal.common.NUIvmoc.eszJ2B0a(Process.class, "isIsolated", new com.google.android.gms.internal.common.Gyx10a[0]);
                    Object[] objArr = new Object[0];
                    if (objEszJ2B0a == null) {
                        throw new com.google.android.gms.internal.common.JmXmcSi(com.google.android.gms.internal.common.AXWzg4r.eszJ2B0a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objEszJ2B0a;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            eLbhX59K = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    public static String eszJ2B0a() throws Throwable {
        BufferedReader bufferedReader;
        if (eszJ2B0a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                eszJ2B0a = Application.getProcessName();
            } else {
                int iMyPid = aXYSYCVY;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    aXYSYCVY = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(iMyPid);
                        sb2.append("/cmdline");
                        String string = sb2.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            try {
                                String line = bufferedReader.readLine();
                                f5zilcb.VVpVRy.uTIfLNK0(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                Bv3FS.eszJ2B0a(bufferedReader2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    Bv3FS.eszJ2B0a(bufferedReader);
                }
                eszJ2B0a = strTrim;
            }
        }
        return eszJ2B0a;
    }
}
