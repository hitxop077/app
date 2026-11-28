package com.google.android.gms.net;

import android.content.Context;
import android.content.Intent;
import android.os.Trace;
import com.google.android.gms.dynamite.DynamiteModule;
import f5zilcb.VVpVRy;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;
import uchv3v.GU39Hcg;
import uchv3v.W7Cnq5;
import uchv3v.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static boolean ivfTYNl;
    public static final XbU7b eszJ2B0a = XbU7b.oZ7qYn();
    public static final Object aXYSYCVY = new Object();
    public static DynamiteModule eLbhX59K = null;
    public static String zDWsfFRp = "0";

    public static void aXYSYCVY(Context context) {
        synchronized (aXYSYCVY) {
            try {
                if (eszJ2B0a()) {
                    return;
                }
                LNd998w lNd998w = new LNd998w(context, 37401, 1.0f);
                try {
                    try {
                        new N1vNRFSd("PlayServices CronetProviderInstaller#installIfNeeded");
                        try {
                            VVpVRy.uYRSwDm(context, "Context must not be null");
                            if (HttpEngineProviderSingleton.getInstance(context).shouldUseHttpEngine()) {
                                ivfTYNl = true;
                                lNd998w.eszJ2B0a();
                                Trace.endSection();
                                lNd998w.close();
                                return;
                            }
                            try {
                                ((ClassLoader) VVpVRy.uTIfLNK0(MY3jR.class.getClassLoader())).loadClass("org.chromium.net.CronetEngine");
                                int apiLevel = ApiVersion.getApiLevel();
                                new N1vNRFSd("PlayServices CronetProviderInstaller#installIfNeeded verifyGooglePlayServicesIsAvailable");
                                try {
                                    XbU7b xbU7b = eszJ2B0a;
                                    xbU7b.uYRSwDm(context, 11925000);
                                    Trace.endSection();
                                    try {
                                        new N1vNRFSd("CronetProviderInstaller#installIfNeeded DynamiteModule#load");
                                        try {
                                            DynamiteModule dynamiteModuleIvfTYNl = DynamiteModule.ivfTYNl(context, DynamiteModule.aXYSYCVY, "com.google.android.gms.cronet_dynamite");
                                            Trace.endSection();
                                            try {
                                                new N1vNRFSd("PlayServices CronetProviderInstaller#installIfNeeded loading class");
                                                try {
                                                    Class<?> clsLoadClass = dynamiteModuleIvfTYNl.aXYSYCVY().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                                                    if (clsLoadClass.getClassLoader() == MY3jR.class.getClassLoader()) {
                                                        throw new W7Cnq5(8);
                                                    }
                                                    Method method = clsLoadClass.getMethod("getApiLevel", null);
                                                    Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                                                    int iIntValue = ((Integer) VVpVRy.uTIfLNK0((Integer) method.invoke(null, null))).intValue();
                                                    zDWsfFRp = (String) VVpVRy.uTIfLNK0((String) method2.invoke(null, null));
                                                    Trace.endSection();
                                                    if (apiLevel <= iIntValue) {
                                                        eLbhX59K = dynamiteModuleIvfTYNl;
                                                        lNd998w.eszJ2B0a();
                                                        Trace.endSection();
                                                        lNd998w.close();
                                                        return;
                                                    }
                                                    Intent intentZDWsfFRp = xbU7b.zDWsfFRp(context, 2, "cr");
                                                    if (intentZDWsfFRp == null) {
                                                        throw new W7Cnq5(2);
                                                    }
                                                    String str = zDWsfFRp;
                                                    StringBuilder sb2 = new StringBuilder(String.valueOf(apiLevel).length() + 113 + String.valueOf(iIntValue).length() + 39 + String.valueOf(str).length());
                                                    sb2.append("Google Play Services update is required. The API Level of the client is ");
                                                    sb2.append(apiLevel);
                                                    sb2.append(". The API Level of the implementation is ");
                                                    sb2.append(iIntValue);
                                                    sb2.append(". The Cronet implementation version is ");
                                                    sb2.append(str);
                                                    throw new GU39Hcg(2, sb2.toString(), intentZDWsfFRp);
                                                } catch (Throwable th2) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th3) {
                                                        th2.addSuppressed(th3);
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Exception e10) {
                                                throw ((W7Cnq5) new W7Cnq5(8).initCause(e10));
                                            }
                                        } catch (Throwable th4) {
                                            try {
                                                Trace.endSection();
                                            } catch (Throwable th5) {
                                                th4.addSuppressed(th5);
                                            }
                                            throw th4;
                                        }
                                    } catch (DynamiteModule.MY3jR e11) {
                                        throw ((W7Cnq5) new W7Cnq5(8).initCause(e11));
                                    }
                                } catch (Throwable th6) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th7) {
                                        th6.addSuppressed(th7);
                                    }
                                    throw th6;
                                }
                            } catch (ClassNotFoundException e12) {
                                throw ((W7Cnq5) new W7Cnq5(10).initCause(e12));
                            }
                        } catch (Throwable th8) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th9) {
                                th8.addSuppressed(th9);
                            }
                            throw th8;
                        }
                    } catch (Throwable th10) {
                        lNd998w.close();
                        throw th10;
                    }
                    lNd998w.close();
                } catch (Throwable th11) {
                    th10.addSuppressed(th11);
                }
                throw th10;
            } catch (Throwable th12) {
                throw th12;
            }
        }
    }

    public static DynamiteModule eLbhX59K() {
        DynamiteModule dynamiteModule;
        synchronized (aXYSYCVY) {
            dynamiteModule = eLbhX59K;
        }
        return dynamiteModule;
    }

    public static boolean eszJ2B0a() {
        synchronized (aXYSYCVY) {
            try {
                boolean z10 = true;
                if (ivfTYNl) {
                    return true;
                }
                if (eLbhX59K() == null) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String zDWsfFRp() {
        String str;
        synchronized (aXYSYCVY) {
            str = zDWsfFRp;
        }
        return str;
    }
}
