package net.one97.paytm.homepage.utils;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd {
    public static final String aXYSYCVY;
    public static final Object eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final int zDWsfFRp;

    static {
        String simpleName = N1vNRFSd.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aXYSYCVY = simpleName;
        eLbhX59K = new Object();
        zDWsfFRp = 8;
    }

    public static /* synthetic */ File zDWsfFRp(N1vNRFSd n1vNRFSd, Context context, File file, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            file = n1vNRFSd.aXYSYCVY(context);
        }
        return n1vNRFSd.eLbhX59K(context, file, str);
    }

    public final File aXYSYCVY(Context context) {
        return new File(context.getFilesDir(), "sfCache");
    }

    public final File eLbhX59K(Context applicationContext, File directory, String fileName) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(directory, fileName);
    }

    public final void eszJ2B0a(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            File fileZDWsfFRp = zDWsfFRp(this, applicationContext, null, fileName, 2, null);
            if (fileZDWsfFRp.exists()) {
                fileZDWsfFRp.delete();
                File file = new File(context.getApplicationContext().getFilesDir(), fileName);
                file.exists();
                file.exists();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final HomeResponse ivfTYNl(Context applicationContext, String fileName) {
        Throwable th2;
        FileInputStream fileInputStream;
        Exception exc;
        ObjectInputStream objectInputStream;
        Error error;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        LogUtils.d("HomeFileUtils", "Reading file named " + fileName);
        ?? r10 = 0;
        r10 = 0;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(zDWsfFRp(this, applicationContext, null, fileName, 2, null));
                    try {
                        objectInputStream = new ObjectInputStream(fileInputStream);
                        try {
                            Object unshared = objectInputStream.readUnshared();
                            Intrinsics.checkNotNull(unshared, "null cannot be cast to non-null type kotlin.String");
                            HomeResponse homeResponse = (HomeResponse) SFGsonUtils.INSTANCE.getMGson().fromJson((String) unshared, HomeResponse.class);
                            try {
                                objectInputStream.close();
                                fileInputStream.close();
                            } catch (Exception e10) {
                                e10.getMessage();
                            }
                            return homeResponse;
                        } catch (Error e11) {
                            error = e11;
                            if (error.getMessage() == null) {
                                error.toString();
                            }
                            if (objectInputStream != null) {
                                objectInputStream.close();
                            }
                            if (fileInputStream == null) {
                                return null;
                            }
                            fileInputStream.close();
                            return null;
                        } catch (Exception e12) {
                            exc = e12;
                            if (exc.getMessage() == null) {
                                exc.toString();
                            }
                            if (objectInputStream != null) {
                                objectInputStream.close();
                            }
                            if (fileInputStream == null) {
                                return null;
                            }
                            fileInputStream.close();
                            return null;
                        }
                    } catch (Error e13) {
                        error = e13;
                        objectInputStream = null;
                    } catch (Exception e14) {
                        exc = e14;
                        objectInputStream = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (Exception e15) {
                                e15.getMessage();
                                throw th2;
                            }
                        }
                        if (fileInputStream == null) {
                            throw th2;
                        }
                        fileInputStream.close();
                        throw th2;
                    }
                } catch (Error e16) {
                    error = e16;
                    objectInputStream = null;
                    fileInputStream = null;
                } catch (Exception e17) {
                    exc = e17;
                    objectInputStream = null;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileInputStream = null;
                }
            } catch (Throwable th5) {
                th2 = th5;
                r10 = applicationContext;
            }
        } catch (Exception e18) {
            e18.getMessage();
            return null;
        }
    }

    public final boolean osx7Pl0E(Context applicationContext, HomeResponse response, String fileName, String caller) {
        boolean zExists;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(caller, "caller");
        synchronized (eLbhX59K) {
            try {
                try {
                    Thread.currentThread().getName();
                    N1vNRFSd n1vNRFSd = eszJ2B0a;
                    File fileAXYSYCVY = n1vNRFSd.aXYSYCVY(applicationContext);
                    if (!fileAXYSYCVY.exists()) {
                        LogUtils.d("HomeFileUtils", "Local Directory " + fileAXYSYCVY + " was not created before,going to create it");
                        fileAXYSYCVY.mkdir();
                        LogUtils.d("HomeFileUtils", "Local folder created " + fileAXYSYCVY);
                    }
                    File fileZDWsfFRp = zDWsfFRp(n1vNRFSd, applicationContext, null, fileName, 2, null);
                    if (!fileZDWsfFRp.exists()) {
                        LogUtils.d("HomeFileUtils", "Local file was not created before,creating new one");
                        fileZDWsfFRp.createNewFile();
                        LogUtils.d("HomeFileUtils", "Local file created filename -> " + fileZDWsfFRp + " ");
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(fileZDWsfFRp);
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                    objectOutputStream.writeObject(SFGsonUtils.INSTANCE.getMGson().toJson(response));
                    objectOutputStream.close();
                    fileOutputStream.close();
                    LogUtils.d("HomeFileUtils", "last api response data saved in local file filename= " + fileZDWsfFRp);
                    zExists = fileZDWsfFRp.exists();
                } catch (Exception e10) {
                    e10.getMessage();
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zExists;
    }
}
