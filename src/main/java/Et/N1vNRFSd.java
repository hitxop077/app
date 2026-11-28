package Et;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static String aXYSYCVY;
    public static final Object eLbhX59K = new Object();
    public static XbU7b eszJ2B0a;

    public static XbU7b aXYSYCVY(Context context, String str, boolean z10, boolean z11) {
        synchronized (eLbhX59K) {
            try {
                String str2 = aXYSYCVY;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                XbU7b xbU7b = eszJ2B0a;
                if (xbU7b != null) {
                    return xbU7b;
                }
                aXYSYCVY = str;
                Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    RFQ3AA8 rfq3aa8ZDWsfFRp = !Ft.N1vNRFSd.zDWsfFRp(context) ? null : zDWsfFRp(context);
                    if (rfq3aa8ZDWsfFRp == null) {
                        rfq3aa8ZDWsfFRp = (RFQ3AA8) RFQ3AA8.oqgjooY().jAM6dcNA();
                    }
                    XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(rfq3aa8ZDWsfFRp, context.getPackageName(), str, z11);
                    eszJ2B0a = xbU7bZDWsfFRp;
                    XbU7b.AAnYcst aAnYcst = (XbU7b.AAnYcst) xbU7bZDWsfFRp.aXYSYCVY().get("Cronet_log_me");
                    if (aAnYcst != null) {
                        String.format("HTTP flags log line (%s): %s", z10 ? "API" : "Impl", aAnYcst.ivfTYNl());
                    }
                    XbU7b xbU7b2 = eszJ2B0a;
                    if (mY3jREszJ2B0a != null) {
                        mY3jREszJ2B0a.close();
                    }
                    return xbU7b2;
                } catch (Throwable th2) {
                    if (mY3jREszJ2B0a != null) {
                        try {
                            mY3jREszJ2B0a.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static ApplicationInfo eLbhX59K(Context context) {
        Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);
            if (resolveInfoResolveService == null) {
                if (mY3jREszJ2B0a != null) {
                    mY3jREszJ2B0a.close();
                }
                return null;
            }
            ApplicationInfo applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.close();
            }
            return applicationInfo;
        } catch (Throwable th2) {
            if (mY3jREszJ2B0a != null) {
                try {
                    mY3jREszJ2B0a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static File eszJ2B0a(ApplicationInfo applicationInfo) {
        return new File(new File(new File(applicationInfo.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");
    }

    public static RFQ3AA8 ivfTYNl(File file) {
        Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    RFQ3AA8 rfq3aa8HtsFy = RFQ3AA8.htsFy(fileInputStream);
                    fileInputStream.close();
                    if (mY3jREszJ2B0a != null) {
                        mY3jREszJ2B0a.close();
                    }
                    return rfq3aa8HtsFy;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                String.format("HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath());
                if (mY3jREszJ2B0a == null) {
                    return null;
                }
                mY3jREszJ2B0a.close();
                return null;
            } catch (IOException e10) {
                throw new RuntimeException("Unable to read HTTP flags file", e10);
            }
        } catch (Throwable th4) {
            if (mY3jREszJ2B0a != null) {
                try {
                    mY3jREszJ2B0a.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    public static RFQ3AA8 zDWsfFRp(Context context) {
        try {
            ApplicationInfo applicationInfoELbhX59K = eLbhX59K(context);
            if (applicationInfoELbhX59K == null) {
                return null;
            }
            String.format("Found application exporting HTTP flags: %s", applicationInfoELbhX59K.packageName);
            File fileEszJ2B0a = eszJ2B0a(applicationInfoELbhX59K);
            String.format("HTTP flags file path: %s", fileEszJ2B0a.getAbsolutePath());
            RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl(fileEszJ2B0a);
            if (rfq3aa8IvfTYNl == null) {
                return null;
            }
            String.format("Successfully loaded HTTP flags: %s", rfq3aa8IvfTYNl);
            return rfq3aa8IvfTYNl;
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
