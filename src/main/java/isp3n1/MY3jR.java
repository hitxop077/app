package isp3n1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final Set eszJ2B0a = new HashSet();
    public static final boolean aXYSYCVY = uYRSwDm(System.getProperty("java.vm.version"));

    /* JADX INFO: renamed from: isp3n1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C1462MY3jR {
        public static Object[] aXYSYCVY(Object obj, ArrayList arrayList, File file, ArrayList arrayList2) {
            return (Object[]) MY3jR.oZ7qYn(obj, "makeDexElements", ArrayList.class, File.class, ArrayList.class).invoke(obj, arrayList, file, arrayList2);
        }

        public static void eszJ2B0a(ClassLoader classLoader, List list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
            IOException[] iOExceptionArr;
            Object obj = MY3jR.dUI84(classLoader, "pathList").get(classLoader);
            ArrayList<IOException> arrayList = new ArrayList();
            MY3jR.osx7Pl0E(obj, "dexElements", aXYSYCVY(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                for (IOException iOException : arrayList) {
                }
                Field fieldDUI84 = MY3jR.dUI84(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) fieldDUI84.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                fieldDUI84.set(obj, iOExceptionArr);
                IOException iOException2 = new IOException("I/O exception during makeDexElement");
                iOException2.initCause((Throwable) arrayList.get(0));
                throw iOException2;
            }
        }
    }

    public static Field dUI84(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    public static void ivfTYNl(Context context, File file, File file2, String str, String str2, boolean z10) {
        Set set = eszJ2B0a;
        synchronized (set) {
            try {
                if (set.contains(file)) {
                    return;
                }
                set.add(file);
                System.getProperty("java.vm.version");
                ClassLoader classLoaderZPJpxWz = zPJpxWz(context);
                if (classLoaderZPJpxWz == null) {
                    return;
                }
                try {
                    zDWsfFRp(context);
                } catch (Throwable unused) {
                }
                File fileQLLw0g = qLLw0g(context, file2, str);
                AAnYcst aAnYcst = new AAnYcst(file, fileQLLw0g);
                try {
                    try {
                        uTIfLNK0(classLoaderZPJpxWz, fileQLLw0g, aAnYcst.qLLw0g(context, str2, false));
                    } catch (IOException e10) {
                        if (!z10) {
                            throw e10;
                        }
                        uTIfLNK0(classLoaderZPJpxWz, fileQLLw0g, aAnYcst.qLLw0g(context, str2, true));
                    }
                    try {
                        aAnYcst.close();
                        e = null;
                    } catch (IOException e11) {
                        e = e11;
                    }
                    if (e != null) {
                        throw e;
                    }
                } catch (Throwable th2) {
                    try {
                        aAnYcst.close();
                    } catch (IOException unused2) {
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static Method oZ7qYn(Object obj, String str, Class... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    public static void osx7Pl0E(Object obj, String str, Object[] objArr) throws IllegalAccessException, NoSuchFieldException {
        Field fieldDUI84 = dUI84(obj, str);
        Object[] objArr2 = (Object[]) fieldDUI84.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldDUI84.set(obj, objArr3);
    }

    public static void q1ORKN(Context context) {
        if (aXYSYCVY) {
            return;
        }
        try {
            ApplicationInfo applicationInfoRjljd6i = rjljd6i(context);
            if (applicationInfoRjljd6i == null) {
                return;
            }
            ivfTYNl(context, new File(applicationInfoRjljd6i.sourceDir), new File(applicationInfoRjljd6i.dataDir), "secondary-dexes", "", true);
        } catch (Exception e10) {
            throw new RuntimeException("MultiDex installation failed (" + e10.getMessage() + ").");
        }
    }

    public static File qLLw0g(Context context, File file, String str) throws IOException {
        File file2 = new File(file, "code_cache");
        try {
            yxejkub(file2);
        } catch (IOException unused) {
            file2 = new File(context.getFilesDir(), "code_cache");
            yxejkub(file2);
        }
        File file3 = new File(file2, str);
        yxejkub(file3);
        return file3;
    }

    public static ApplicationInfo rjljd6i(Context context) {
        try {
            return context.getApplicationInfo();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static void uTIfLNK0(ClassLoader classLoader, File file, List list) throws IllegalAccessException, NoSuchFieldException, IOException {
        if (list.isEmpty()) {
            return;
        }
        C1462MY3jR.eszJ2B0a(classLoader, list, file);
    }

    public static boolean uYRSwDm(String str) {
        if (str == null) {
            return false;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
        String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        if (strNextToken == null || strNextToken2 == null) {
            return false;
        }
        try {
            int i10 = Integer.parseInt(strNextToken);
            return i10 > 2 || (i10 == 2 && Integer.parseInt(strNextToken2) >= 1);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void yxejkub(File file) throws IOException {
        file.mkdir();
        if (file.isDirectory()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            file.getPath();
        } else {
            file.getPath();
            parentFile.isDirectory();
            parentFile.isFile();
            parentFile.exists();
            parentFile.canRead();
            parentFile.canWrite();
        }
        throw new IOException("Failed to create directory " + file.getPath());
    }

    public static void zDWsfFRp(Context context) {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            file.getPath();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.getPath();
                return;
            }
            for (File file2 : fileArrListFiles) {
                file2.getPath();
                file2.length();
                if (file2.delete()) {
                    file2.getPath();
                } else {
                    file2.getPath();
                }
            }
            if (file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    public static ClassLoader zPJpxWz(Context context) {
        try {
            ClassLoader classLoader = context.getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                return classLoader;
            }
            return null;
        } catch (RuntimeException unused) {
        }
    }
}
