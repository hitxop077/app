package com.paytmbank.bankmt;

import android.app.ActivityManager;
import android.content.Context;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UvR31Td {
    public static final UvR31Td eszJ2B0a = new UvR31Td();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ObjectInputStream] */
    public final Object aXYSYCVY(Context context, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r10 = 0;
        try {
            try {
                if (eszJ2B0a(context).lowMemory) {
                    return null;
                }
                try {
                    str = new ObjectInputStream(context.getApplicationContext().openFileInput(str));
                    try {
                        Object object = str.readObject();
                        str.close();
                        return object;
                    } catch (Exception e10) {
                        e = e10;
                        e.toString();
                        if (str != 0) {
                            str.close();
                        }
                        return null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    str = 0;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused) {
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = str;
        }
        if (r10 != 0) {
            try {
                r10.close();
            } catch (IOException unused2) {
            }
        }
        throw th;
    }

    public final void eLbhX59K(Context context, Object obj, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                    try {
                        objectOutputStream2.writeObject(obj);
                        fileOutputStreamOpenFileOutput.getFD().sync();
                        objectOutputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        objectOutputStream = objectOutputStream2;
                        e.toString();
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    } catch (OutOfMemoryError e11) {
                        e = e11;
                        objectOutputStream = objectOutputStream2;
                        e.toString();
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    e = e12;
                } catch (OutOfMemoryError e13) {
                    e = e13;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused2) {
        }
    }

    public final ActivityManager.MemoryInfo eszJ2B0a(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }
}
