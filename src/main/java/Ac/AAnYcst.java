package Ac;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR extends Thread {
        public final /* synthetic */ File njNibPNp;

        public MY3jR(File file) {
            this.njNibPNp = file;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (this.njNibPNp.exists()) {
                this.njNibPNp.delete();
            }
        }
    }

    public static void aXYSYCVY(Context context) {
        File file;
        if (context == null) {
            return;
        }
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                file = new File(context.getExternalCacheDir() + ".");
            } else {
                file = new File(context.getCacheDir().getAbsolutePath() + ".");
            }
            eszJ2B0a(file.getAbsolutePath(), true);
        } catch (Exception unused) {
        }
        try {
            eszJ2B0a((Environment.getExternalStorageState().equals("mounted") ? context.getExternalCacheDir() : context.getCacheDir()).getAbsolutePath(), true);
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: Exception -> 0x00b4, PHI: r3 r5
  0x009d: PHI (r3v12 ??) = (r3v28 ??), (r3v29 ??) binds: [B:39:0x009b, B:49:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r5v6 java.io.FileOutputStream) = (r5v5 java.io.FileOutputStream), (r5v8 java.io.FileOutputStream) binds: [B:39:0x009b, B:49:0x00b1] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {Exception -> 0x00b4, blocks: (B:15:0x0068, B:37:0x0095, B:38:0x0098, B:40:0x009d, B:41:0x00a0, B:47:0x00ab, B:48:0x00ae), top: B:66:0x005b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void dUI84(Context context, IJRDataModel iJRDataModel, String str) throws Throwable {
        File file;
        ?? r10;
        ?? r11;
        ?? r12;
        if (context == null) {
            return;
        }
        String strDUI84 = p497q7.Lx1jI.dUI84(str);
        if (Environment.getExternalStorageState().equals("mounted")) {
            file = new File(context.getExternalCacheDir() + "/paytm");
        } else {
            file = new File(context.getCacheDir().getAbsolutePath() + "/paytm");
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        ?? file2 = new File(file, strDUI84);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream((File) file2);
                    try {
                        file2 = new ObjectOutputStream(fileOutputStream2);
                        try {
                            file2.writeObject(iJRDataModel);
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            file2.flush();
                            file2.close();
                        } catch (IOException e10) {
                            e = e10;
                            fileOutputStream = fileOutputStream2;
                            r11 = file2;
                            e.getMessage();
                            if (fileOutputStream != null) {
                                fileOutputStream.flush();
                            }
                            fileOutputStream.close();
                            file2 = r11;
                            r12 = r11;
                            if (r11 != 0) {
                                r12.flush();
                                file2 = r12;
                            }
                            file2.close();
                        } catch (Exception e11) {
                            e = e11;
                            fileOutputStream = fileOutputStream2;
                            r10 = file2;
                            e.getMessage();
                            if (fileOutputStream != null) {
                                fileOutputStream.flush();
                            }
                            fileOutputStream.close();
                            file2 = r10;
                            r12 = r10;
                            if (r10 != 0) {
                                r12.flush();
                                file2 = r12;
                            }
                            file2.close();
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.flush();
                                } catch (Exception unused) {
                                    throw th;
                                }
                            }
                            fileOutputStream.close();
                            if (file2 != 0) {
                                file2.flush();
                            }
                            file2.close();
                            throw th;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        file2 = 0;
                    } catch (Exception e13) {
                        e = e13;
                        file2 = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        file2 = 0;
                    }
                } catch (IOException e14) {
                    e = e14;
                    r11 = 0;
                } catch (Exception e15) {
                    e = e15;
                    r10 = 0;
                } catch (Throwable th4) {
                    th = th4;
                    file2 = 0;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception unused2) {
        }
    }

    public static void eLbhX59K(Context context, String str) {
        File file;
        if (context == null) {
            return;
        }
        String strDUI84 = p497q7.Lx1jI.dUI84(str);
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                file = new File(context.getExternalCacheDir() + "/paytm");
            } else {
                file = new File(context.getCacheDir().getAbsolutePath() + "/paytm");
            }
            if (file.exists()) {
                File file2 = new File(file, strDUI84);
                if (file2.exists()) {
                    file2.delete();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean eszJ2B0a(String str, boolean z10) {
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (!z10 || !file.isDirectory()) {
            return file.delete();
        }
        for (String str2 : file.list()) {
            if (!eszJ2B0a(str + File.separator + str2, true)) {
                return false;
            }
        }
        return file.delete();
    }

    public static boolean ivfTYNl(Context context, String str) {
        File file;
        if (context == null) {
            return false;
        }
        String strDUI84 = p497q7.Lx1jI.dUI84(str);
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                file = new File(context.getExternalCacheDir() + "/paytm");
            } else {
                file = new File(context.getCacheDir().getAbsolutePath() + "/paytm");
            }
            if (!file.exists()) {
                return false;
            }
            new MY3jR(new File(file, strDUI84)).start();
        } catch (Exception e10) {
            e10.getMessage();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x0113 A[Catch: IOException -> 0x010f, TRY_LEAVE, TryCatch #8 {IOException -> 0x010f, blocks: (B:91:0x010b, B:95:0x0113), top: B:101:0x010b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static IJRDataModel osx7Pl0E(Context context, String str) throws Throwable {
        File file;
        IJRDataModel iJRDataModel = null;
        if (context == null) {
            return null;
        }
        String str2 = p497q7.Lx1jI.eszJ2B0a;
        ?? DUI84 = p497q7.Lx1jI.dUI84(str);
        if (Environment.getExternalStorageState().equals("mounted")) {
            file = new File(context.getExternalCacheDir() + "/paytm");
        } else {
            file = new File(context.getCacheDir().getAbsolutePath() + "/paytm");
        }
        if (!file.exists()) {
            return null;
        }
        ?? e10 = new File(file, (String) DUI84);
        try {
            try {
                try {
                    DUI84 = new FileInputStream((File) e10);
                    try {
                        e10 = new ObjectInputStream(DUI84);
                        try {
                            IJRDataModel iJRDataModel2 = (IJRDataModel) e10.readObject();
                            try {
                                DUI84.close();
                                e10.close();
                                e10 = e10;
                            } catch (IOException e11) {
                                e11.getMessage();
                                e10 = e11;
                            }
                            iJRDataModel = iJRDataModel2;
                        } catch (FileNotFoundException e12) {
                            e = e12;
                            e.getMessage();
                            if (DUI84 != 0) {
                                DUI84.close();
                            }
                            if (e10 != 0) {
                                e10.close();
                            }
                        } catch (StreamCorruptedException e13) {
                            e = e13;
                            e.getMessage();
                            if (DUI84 != 0) {
                                DUI84.close();
                            }
                            if (e10 != 0) {
                                e10.close();
                            }
                        } catch (IOException e14) {
                            e = e14;
                            e.getMessage();
                            if (DUI84 != 0) {
                                DUI84.close();
                            }
                            if (e10 != 0) {
                                e10.close();
                            }
                        } catch (ClassNotFoundException e15) {
                            e = e15;
                            e.getMessage();
                            if (DUI84 != 0) {
                                DUI84.close();
                            }
                            if (e10 != 0) {
                                e10.close();
                            }
                        } catch (Exception e16) {
                            e = e16;
                            e.getMessage();
                            if (DUI84 != 0) {
                                DUI84.close();
                            }
                            if (e10 != 0) {
                                e10.close();
                            }
                        }
                    } catch (FileNotFoundException e17) {
                        e = e17;
                        e10 = 0;
                    } catch (StreamCorruptedException e18) {
                        e = e18;
                        e10 = 0;
                    } catch (IOException e19) {
                        e = e19;
                        e10 = 0;
                    } catch (ClassNotFoundException e20) {
                        e = e20;
                        e10 = 0;
                    } catch (Exception e21) {
                        e = e21;
                        e10 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        e10 = 0;
                        if (DUI84 != 0) {
                            try {
                                DUI84.close();
                                if (e10 != 0) {
                                    e10.close();
                                }
                            } catch (IOException e22) {
                                e22.getMessage();
                                throw th;
                            }
                        } else if (e10 != 0) {
                            e10.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e23) {
                    e = e23;
                    e10 = 0;
                    DUI84 = 0;
                } catch (StreamCorruptedException e24) {
                    e = e24;
                    e10 = 0;
                    DUI84 = 0;
                } catch (IOException e25) {
                    e = e25;
                    e10 = 0;
                    DUI84 = 0;
                } catch (ClassNotFoundException e26) {
                    e = e26;
                    e10 = 0;
                    DUI84 = 0;
                } catch (Exception e27) {
                    e = e27;
                    e10 = 0;
                    DUI84 = 0;
                } catch (Throwable th3) {
                    DUI84 = 0;
                    th = th3;
                    e10 = 0;
                }
            } catch (IOException e28) {
                e10 = e28;
                e10.getMessage();
            }
            return iJRDataModel;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void zDWsfFRp(Context context) {
        File file;
        if (context == null) {
            return;
        }
        String strDUI84 = p497q7.Lx1jI.dUI84("ledger_list");
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                file = new File(context.getExternalCacheDir() + "/paytm");
            } else {
                file = new File(context.getCacheDir().getAbsolutePath() + "/paytm");
            }
            if (file.exists()) {
                File file2 = new File(file, strDUI84);
                if (file2.exists()) {
                    file2.delete();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
