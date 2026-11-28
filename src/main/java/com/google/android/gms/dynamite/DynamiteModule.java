package com.google.android.gms.dynamite;

import an89d.U080F;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    public static ow3kc.GU39Hcg jAM6dcNA = null;
    public static Boolean oZ7qYn = null;
    public static Boolean q1ORKN = null;
    public static int qLLw0g = -1;
    public static String rjljd6i;
    public static ow3kc.HicDZW rtsRj;
    public static boolean zPJpxWz;
    public final Context eszJ2B0a;
    public static final ThreadLocal uTIfLNK0 = new ThreadLocal();
    public static final ThreadLocal uYRSwDm = new ow3kc.XbU7b();
    public static final AAnYcst.MY3jR yxejkub = new com.google.android.gms.dynamite.AAnYcst();
    public static final AAnYcst aXYSYCVY = new RFQ3AA8();
    public static final AAnYcst eLbhX59K = new LNd998w();
    public static final AAnYcst zDWsfFRp = new N1vNRFSd();
    public static final AAnYcst ivfTYNl = new XbU7b();
    public static final AAnYcst osx7Pl0E = new W7Cnq5();
    public static final AAnYcst dUI84 = new GU39Hcg();
    public static final AAnYcst mTWLV = new HicDZW();
    public static final AAnYcst rJCQt16 = new com.google.android.gms.dynamite.MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0849AAnYcst {
            public int eszJ2B0a = 0;
            public int aXYSYCVY = 0;
            public int eLbhX59K = 0;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            int aXYSYCVY(Context context, String str, boolean z10);

            int eszJ2B0a(Context context, String str);
        }

        C0849AAnYcst eszJ2B0a(Context context, String str, MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Exception {
        public /* synthetic */ MY3jR(String str, Throwable th2, byte[] bArr) {
            super(str, th2);
        }

        public /* synthetic */ MY3jR(String str, byte[] bArr) {
            super(str);
        }
    }

    public DynamiteModule(Context context) {
        VVpVRy.uTIfLNK0(context);
        this.eszJ2B0a = context;
    }

    public static boolean dUI84(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(q1ORKN)) {
            return true;
        }
        boolean z10 = false;
        if (q1ORKN == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != U080F.q1ORKN() ? 0 : 268435456);
            if (uchv3v.XbU7b.oZ7qYn().zPJpxWz(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            q1ORKN = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                zPJpxWz = true;
            }
        }
        return z10;
    }

    public static int eLbhX59K(Context context, String str) {
        return osx7Pl0E(context, str, false);
    }

    public static int eszJ2B0a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Lx1jI.eszJ2B0a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            new StringBuilder(String.valueOf(declaredField.get(null)).length() + 50 + String.valueOf(str).length() + 1);
            return 0;
        } catch (ClassNotFoundException unused) {
            new StringBuilder(String.valueOf(str).length() + 45);
            return 0;
        } catch (Exception e10) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage()));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d0 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01d9 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01ed A[Catch: all -> 0x01eb, TRY_ENTER, TryCatch #6 {, blocks: (B:38:0x00c3, B:40:0x00c9, B:41:0x00cb, B:108:0x01ed, B:109:0x01f5), top: B:158:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x023d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0243  */
    /* JADX WARN: Code duplicated, block: B:130:0x024c  */
    /* JADX WARN: Code duplicated, block: B:135:0x025e A[Catch: all -> 0x0094, TryCatch #4 {all -> 0x0094, blocks: (B:7:0x004a, B:11:0x008d, B:18:0x0099, B:22:0x00a0, B:35:0x00be, B:112:0x01f8, B:113:0x0203, B:116:0x0206, B:117:0x0207, B:118:0x020f, B:119:0x0210, B:121:0x0227, B:123:0x0235, B:133:0x0255, B:134:0x025d, B:135:0x025e, B:136:0x027d, B:137:0x027e, B:138:0x02ca), top: B:155:0x004a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a0 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #4 {all -> 0x0094, blocks: (B:7:0x004a, B:11:0x008d, B:18:0x0099, B:22:0x00a0, B:35:0x00be, B:112:0x01f8, B:113:0x0203, B:116:0x0206, B:117:0x0207, B:118:0x020f, B:119:0x0210, B:121:0x0227, B:123:0x0235, B:133:0x0255, B:134:0x025d, B:135:0x025e, B:136:0x027d, B:137:0x027e, B:138:0x02ca), top: B:155:0x004a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[Catch: all -> 0x01eb, TryCatch #6 {, blocks: (B:38:0x00c3, B:40:0x00c9, B:41:0x00cb, B:108:0x01ed, B:109:0x01f5), top: B:158:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TRY_ENTER, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TRY_ENTER, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x015e A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x016a A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0188 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x018f A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0197 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a6 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ba A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8 A[Catch: all -> 0x0124, MY3jR -> 0x0127, RemoteException -> 0x012a, TryCatch #8 {RemoteException -> 0x012a, MY3jR -> 0x0127, all -> 0x0124, blocks: (B:37:0x00c2, B:43:0x00ce, B:45:0x00d5, B:46:0x00ef, B:50:0x00f5, B:52:0x00fd, B:54:0x0101, B:55:0x010c, B:62:0x0117, B:70:0x0139, B:72:0x0141, B:73:0x0148, B:74:0x0151, B:69:0x012d, B:77:0x0154, B:78:0x0155, B:79:0x015d, B:80:0x015e, B:81:0x0166, B:84:0x0169, B:85:0x016a, B:87:0x0188, B:89:0x018f, B:91:0x0197, B:97:0x01c2, B:99:0x01c8, B:100:0x01d0, B:101:0x01d8, B:92:0x01a6, B:93:0x01ae, B:95:0x01b1, B:96:0x01ba, B:102:0x01d9, B:103:0x01e1, B:104:0x01e2, B:105:0x01ea, B:111:0x01f7), top: B:161:0x00c2 }] */
    public static DynamiteModule ivfTYNl(Context context, AAnYcst aAnYcst, String str) throws Throwable {
        long j10;
        DynamiteModule dynamiteModuleZPJpxWz;
        Cursor cursor;
        int i10;
        Boolean bool;
        ow3kc.GU39Hcg gU39HcgQ1ORKN;
        int iAJzbOa5L;
        i19vi2zz.AAnYcst aAnYcstJcL6PiUV;
        Object objJcL6PiUV;
        ow3kc.W7Cnq5 w7Cnq5;
        ow3kc.HicDZW hicDZW;
        ow3kc.W7Cnq5 w7Cnq6;
        boolean z10;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        byte[] bArr = null;
        if (applicationContext == null) {
            throw new MY3jR("null application Context", null);
        }
        ThreadLocal threadLocal = uTIfLNK0;
        ow3kc.W7Cnq5 w7Cnq7 = (ow3kc.W7Cnq5) threadLocal.get();
        ow3kc.W7Cnq5 w7Cnq8 = new ow3kc.W7Cnq5(null);
        threadLocal.set(w7Cnq8);
        ThreadLocal threadLocal2 = uYRSwDm;
        Long l10 = (Long) threadLocal2.get();
        long jLongValue = l10.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            AAnYcst.C0849AAnYcst c0849AAnYcstEszJ2B0a = aAnYcst.eszJ2B0a(context, str, yxejkub);
            j10 = jLongValue;
            try {
                new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(c0849AAnYcstEszJ2B0a.eszJ2B0a).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(c0849AAnYcstEszJ2B0a.aXYSYCVY).length());
                int i11 = c0849AAnYcstEszJ2B0a.eLbhX59K;
                if (i11 != 0) {
                    if (i11 != -1) {
                        if (i11 == 1 || c0849AAnYcstEszJ2B0a.aXYSYCVY != 0) {
                            if (i11 == -1) {
                                DynamiteModule dynamiteModuleZPJpxWz2 = zPJpxWz(applicationContext, str);
                                if (j10 == 0) {
                                    threadLocal2.remove();
                                } else {
                                    threadLocal2.set(l10);
                                }
                                cursor2 = w7Cnq8.eszJ2B0a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                threadLocal.set(w7Cnq7);
                                return dynamiteModuleZPJpxWz2;
                            }
                            if (i11 == 1) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 36);
                                sb2.append("VersionPolicy returned invalid code:");
                                sb2.append(i11);
                                throw new MY3jR(sb2.toString(), null);
                            }
                            try {
                                i10 = c0849AAnYcstEszJ2B0a.aXYSYCVY;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (dUI84(context)) {
                                            throw new MY3jR("Remote loading disabled", null);
                                        }
                                        bool = oZ7qYn;
                                    }
                                    if (bool != null) {
                                        throw new MY3jR("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                        synchronized (DynamiteModule.class) {
                                            hicDZW = rtsRj;
                                        }
                                        if (hicDZW != null) {
                                            throw new MY3jR("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        w7Cnq6 = (ow3kc.W7Cnq5) threadLocal.get();
                                        if (w7Cnq6 != null || w7Cnq6.eszJ2B0a == null) {
                                            throw new MY3jR("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = w7Cnq6.eszJ2B0a;
                                        i19vi2zz.RFQ3AA8.ahxwvx7(null);
                                        synchronized (DynamiteModule.class) {
                                            z10 = qLLw0g >= 2;
                                        }
                                        Context context2 = (Context) i19vi2zz.RFQ3AA8.jcL6PiUV(z10 ? hicDZW.ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(applicationContext2), str, i10, i19vi2zz.RFQ3AA8.ahxwvx7(cursor3)) : hicDZW.jcL6PiUV(i19vi2zz.RFQ3AA8.ahxwvx7(applicationContext2), str, i10, i19vi2zz.RFQ3AA8.ahxwvx7(cursor3)));
                                        if (context2 == null) {
                                            throw new MY3jR("Failed to get module context", bArr);
                                        }
                                        dynamiteModuleZPJpxWz = new DynamiteModule(context2);
                                    } else {
                                        new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                        gU39HcgQ1ORKN = q1ORKN(context);
                                        if (gU39HcgQ1ORKN != null) {
                                            throw new MY3jR("Failed to create IDynamiteLoader.", null);
                                        }
                                        iAJzbOa5L = gU39HcgQ1ORKN.aJzbOa5L();
                                        if (iAJzbOa5L >= 3) {
                                            w7Cnq5 = (ow3kc.W7Cnq5) threadLocal.get();
                                            if (w7Cnq5 != null) {
                                                throw new MY3jR("No cached result cursor holder", null);
                                            }
                                            aAnYcstJcL6PiUV = gU39HcgQ1ORKN.mpAwBV(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10, i19vi2zz.RFQ3AA8.ahxwvx7(w7Cnq5.eszJ2B0a));
                                        } else if (iAJzbOa5L == 2) {
                                            aAnYcstJcL6PiUV = gU39HcgQ1ORKN.mnnFu(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10);
                                        } else {
                                            aAnYcstJcL6PiUV = gU39HcgQ1ORKN.jcL6PiUV(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10);
                                        }
                                        objJcL6PiUV = i19vi2zz.RFQ3AA8.jcL6PiUV(aAnYcstJcL6PiUV);
                                        if (objJcL6PiUV != null) {
                                            throw new MY3jR("Failed to load remote module.", null);
                                        }
                                        dynamiteModuleZPJpxWz = new DynamiteModule((Context) objJcL6PiUV);
                                    }
                                    if (j10 == 0) {
                                        uYRSwDm.remove();
                                    } else {
                                        uYRSwDm.set(l10);
                                    }
                                    cursor = w7Cnq8.eszJ2B0a;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    uTIfLNK0.set(w7Cnq7);
                                    return dynamiteModuleZPJpxWz;
                                } catch (RemoteException e10) {
                                    throw new MY3jR("Failed to load remote module.", e10, null);
                                } catch (MY3jR e11) {
                                    throw e11;
                                } catch (Throwable th2) {
                                    an89d.GU39Hcg.eszJ2B0a(context, th2);
                                    throw new MY3jR("Failed to load remote module.", th2, null);
                                }
                            } catch (MY3jR e12) {
                                new StringBuilder(String.valueOf(e12.getMessage()).length() + 30);
                                int i12 = c0849AAnYcstEszJ2B0a.eszJ2B0a;
                                if (i12 == 0 || aAnYcst.eszJ2B0a(context, str, new JQAVH(i12, 0)).eLbhX59K != -1) {
                                    throw new MY3jR("Remote load failed. No local fallback found.", e12, null);
                                }
                                dynamiteModuleZPJpxWz = zPJpxWz(applicationContext, str);
                            }
                        }
                    } else if (c0849AAnYcstEszJ2B0a.eszJ2B0a != 0) {
                        i11 = -1;
                        if (i11 == 1) {
                        }
                        if (i11 == -1) {
                            DynamiteModule dynamiteModuleZPJpxWz3 = zPJpxWz(applicationContext, str);
                            if (j10 == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l10);
                            }
                            cursor2 = w7Cnq8.eszJ2B0a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(w7Cnq7);
                            return dynamiteModuleZPJpxWz3;
                        }
                        if (i11 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i11);
                            throw new MY3jR(sb3.toString(), null);
                        }
                        i10 = c0849AAnYcstEszJ2B0a.aXYSYCVY;
                        synchronized (DynamiteModule.class) {
                            if (dUI84(context)) {
                                throw new MY3jR("Remote loading disabled", null);
                            }
                            bool = oZ7qYn;
                            if (bool != null) {
                                throw new MY3jR("Failed to determine which loading route to use.", null);
                            }
                            if (bool.booleanValue()) {
                                new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                synchronized (DynamiteModule.class) {
                                    hicDZW = rtsRj;
                                    if (hicDZW != null) {
                                        throw new MY3jR("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    w7Cnq6 = (ow3kc.W7Cnq5) threadLocal.get();
                                    if (w7Cnq6 != null) {
                                    }
                                    throw new MY3jR("No result cursor", null);
                                }
                            }
                            new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                            gU39HcgQ1ORKN = q1ORKN(context);
                            if (gU39HcgQ1ORKN != null) {
                                throw new MY3jR("Failed to create IDynamiteLoader.", null);
                            }
                            iAJzbOa5L = gU39HcgQ1ORKN.aJzbOa5L();
                            if (iAJzbOa5L >= 3) {
                                w7Cnq5 = (ow3kc.W7Cnq5) threadLocal.get();
                                if (w7Cnq5 != null) {
                                    throw new MY3jR("No cached result cursor holder", null);
                                }
                                aAnYcstJcL6PiUV = gU39HcgQ1ORKN.mpAwBV(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10, i19vi2zz.RFQ3AA8.ahxwvx7(w7Cnq5.eszJ2B0a));
                            } else if (iAJzbOa5L == 2) {
                                aAnYcstJcL6PiUV = gU39HcgQ1ORKN.mnnFu(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10);
                            } else {
                                aAnYcstJcL6PiUV = gU39HcgQ1ORKN.jcL6PiUV(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, i10);
                            }
                            objJcL6PiUV = i19vi2zz.RFQ3AA8.jcL6PiUV(aAnYcstJcL6PiUV);
                            if (objJcL6PiUV != null) {
                                throw new MY3jR("Failed to load remote module.", null);
                            }
                            dynamiteModuleZPJpxWz = new DynamiteModule((Context) objJcL6PiUV);
                            if (j10 == 0) {
                                uYRSwDm.remove();
                            } else {
                                uYRSwDm.set(l10);
                            }
                            cursor = w7Cnq8.eszJ2B0a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            uTIfLNK0.set(w7Cnq7);
                            return dynamiteModuleZPJpxWz;
                        }
                    }
                }
                int i13 = c0849AAnYcstEszJ2B0a.eszJ2B0a;
                int i14 = c0849AAnYcstEszJ2B0a.aXYSYCVY;
                StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i13).length() + 23 + String.valueOf(i14).length() + 1);
                sb4.append("No acceptable module ");
                sb4.append(str);
                sb4.append(" found. Local version is ");
                sb4.append(i13);
                sb4.append(" and remote version is ");
                sb4.append(i14);
                sb4.append(".");
                throw new MY3jR(sb4.toString(), null);
            } catch (Throwable th3) {
                th = th3;
                if (j10 == 0) {
                    uYRSwDm.remove();
                } else {
                    uYRSwDm.set(l10);
                }
                Cursor cursor4 = w7Cnq8.eszJ2B0a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                uTIfLNK0.set(w7Cnq7);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j10 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015c A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:78:0x012a, B:82:0x0133, B:86:0x0139, B:87:0x0140, B:96:0x014f, B:97:0x0156, B:99:0x0158, B:101:0x015c, B:102:0x017e, B:103:0x017f), top: B:108:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x017f A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:78:0x012a, B:82:0x0133, B:86:0x0139, B:87:0x0140, B:96:0x014f, B:97:0x0156, B:99:0x0158, B:101:0x015c, B:102:0x017e, B:103:0x017f), top: B:108:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0182  */
    /* JADX WARN: Code duplicated, block: B:126:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:328), block:B:92:0x0147 */
    public static int oZ7qYn(Context context, String str, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        Exception exc;
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        try {
            try {
                boolean z12 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) uYRSwDm.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z13 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i10 = 0; i10 < count; i10++) {
                                    if (!cursorQuery.moveToPosition(i10)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i11 = 0; i11 < columnCount; i11++) {
                                        int type = cursorQuery.getType(i11);
                                        if (type == 0) {
                                            objArr[i11] = null;
                                        } else if (type == 1) {
                                            objArr[i11] = Long.valueOf(cursorQuery.getLong(i11));
                                        } else if (type == 2) {
                                            objArr[i11] = Double.valueOf(cursorQuery.getDouble(i11));
                                        } else if (type == 3) {
                                            objArr[i11] = cursorQuery.getString(i11);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i11] = cursorQuery.getBlob(i11);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th3) {
                                try {
                                    cursorQuery.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th5) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th5;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i12 = matrixCursor.getInt(0);
                            if (i12 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        rjljd6i = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            qLLw0g = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z12 = false;
                                            }
                                            zPJpxWz = z12;
                                            z13 = z12;
                                        }
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                                if (rjljd6i(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z11 && z13) {
                                throw new MY3jR("forcing fallback to container DynamiteLoader impl", b11 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i12;
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        if (!(exc instanceof MY3jR)) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new MY3jR(sb2.toString(), exc, b10 == true ? 1 : 0);
                    }
                }
                throw new MY3jR("Failed to connect to dynamite module ContentResolver.", b12 == true ? 1 : 0);
            } catch (Exception e11) {
                exc = e11;
                if (!(exc instanceof MY3jR)) {
                    throw exc;
                }
                String message2 = exc.getMessage();
                StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 25);
                sb3.append("V2 version check failed: ");
                sb3.append(message2);
                throw new MY3jR(sb3.toString(), exc, b10 == true ? 1 : 0);
            } catch (Throwable th7) {
                th2 = th7;
                if (cursor2 != null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (Throwable th8) {
            th2 = th8;
            cursor2 = cursor;
            if (cursor2 != null) {
                throw th2;
            }
            cursor2.close();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0168 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x0002, B:64:0x00d6, B:66:0x00dc, B:74:0x00fb, B:102:0x015d, B:107:0x0168, B:123:0x01a4, B:124:0x01a7, B:118:0x019b, B:72:0x00e7, B:126:0x01a9, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00d3, B:21:0x0049, B:45:0x00a1, B:48:0x00a4, B:55:0x00bc, B:63:0x00d5, B:61:0x00c2), top: B:130:0x0002, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[Catch: all -> 0x0036, TryCatch #9 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b9, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:31:0x005d, B:33:0x0065, B:36:0x006c, B:43:0x0098, B:44:0x00a0, B:39:0x0073, B:41:0x0079, B:42:0x008a, B:47:0x00a3, B:50:0x00a6, B:51:0x00b0, B:17:0x003e), top: B:139:0x0026, inners: #6 }] */
    public static int osx7Pl0E(Context context, String str, boolean z10) {
        Throwable th2;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = oZ7qYn;
                Cursor cursor2 = null;
                int iMbqfW = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        qLLw0g(classLoader);
                                    } catch (MY3jR unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!dUI84(context)) {
                                        return 0;
                                    }
                                    if (zPJpxWz) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iOZ7qYn = oZ7qYn(context, str, z10, true);
                                                String str2 = rjljd6i;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderEszJ2B0a = ow3kc.LNd998w.eszJ2B0a();
                                                    if (classLoaderEszJ2B0a == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            ow3kc.AAnYcst.eszJ2B0a();
                                                            String str3 = rjljd6i;
                                                            VVpVRy.uTIfLNK0(str3);
                                                            classLoaderEszJ2B0a = ow3kc.MY3jR.eszJ2B0a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = rjljd6i;
                                                            VVpVRy.uTIfLNK0(str4);
                                                            classLoaderEszJ2B0a = new ow3kc.N1vNRFSd(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    qLLw0g(classLoaderEszJ2B0a);
                                                    declaredField.set(null, classLoaderEszJ2B0a);
                                                    oZ7qYn = bool2;
                                                    return iOZ7qYn;
                                                }
                                                return iOZ7qYn;
                                            } catch (MY3jR unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                oZ7qYn = bool;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                        new StringBuilder(e10.toString().length() + 30);
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return oZ7qYn(context, str, z10, false);
                    } catch (MY3jR e11) {
                        new StringBuilder(String.valueOf(e11.getMessage()).length() + 42);
                        return 0;
                    }
                }
                ow3kc.GU39Hcg gU39HcgQ1ORKN = q1ORKN(context);
                if (gU39HcgQ1ORKN != null) {
                    try {
                        try {
                            int iAJzbOa5L = gU39HcgQ1ORKN.aJzbOa5L();
                            if (iAJzbOa5L >= 3) {
                                ow3kc.W7Cnq5 w7Cnq5 = (ow3kc.W7Cnq5) uTIfLNK0.get();
                                if (w7Cnq5 == null || (cursor = w7Cnq5.eszJ2B0a) == null) {
                                    Cursor cursor3 = (Cursor) i19vi2zz.RFQ3AA8.jcL6PiUV(gU39HcgQ1ORKN.ygu2r(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, z10, ((Long) uYRSwDm.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i10 = cursor3.getInt(0);
                                                cursor2 = (i10 <= 0 || !rjljd6i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iMbqfW = i10;
                                            } else if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                        } catch (RemoteException e12) {
                                            remoteException = e12;
                                            cursor2 = cursor3;
                                            new StringBuilder(String.valueOf(remoteException.getMessage()).length() + 42);
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th2;
                                            }
                                            cursor2.close();
                                            throw th2;
                                        }
                                    } else if (cursor3 != null) {
                                        cursor3.close();
                                    }
                                } else {
                                    iMbqfW = cursor.getInt(0);
                                }
                            } else {
                                iMbqfW = iAJzbOa5L == 2 ? gU39HcgQ1ORKN.mbqfW(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, z10) : gU39HcgQ1ORKN.ahxwvx7(i19vi2zz.RFQ3AA8.ahxwvx7(context), str, z10);
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                        }
                    } catch (RemoteException e13) {
                        remoteException = e13;
                    }
                }
                return iMbqfW;
            }
        } catch (Throwable th6) {
            an89d.GU39Hcg.eszJ2B0a(context, th6);
            throw th6;
        }
    }

    public static ow3kc.GU39Hcg q1ORKN(Context context) {
        ow3kc.GU39Hcg gU39Hcg;
        synchronized (DynamiteModule.class) {
            ow3kc.GU39Hcg gU39Hcg2 = jAM6dcNA;
            if (gU39Hcg2 != null) {
                return gU39Hcg2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    gU39Hcg = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    gU39Hcg = iInterfaceQueryLocalInterface instanceof ow3kc.GU39Hcg ? (ow3kc.GU39Hcg) iInterfaceQueryLocalInterface : new ow3kc.GU39Hcg(iBinder);
                }
                if (gU39Hcg != null) {
                    jAM6dcNA = gU39Hcg;
                    return gU39Hcg;
                }
            } catch (Exception e10) {
                new StringBuilder(String.valueOf(e10.getMessage()).length() + 45);
            }
            return null;
        }
    }

    public static void qLLw0g(ClassLoader classLoader) throws MY3jR {
        ow3kc.HicDZW hicDZW;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                hicDZW = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                hicDZW = iInterfaceQueryLocalInterface instanceof ow3kc.HicDZW ? (ow3kc.HicDZW) iInterfaceQueryLocalInterface : new ow3kc.HicDZW(iBinder);
            }
            rtsRj = hicDZW;
        } catch (ClassNotFoundException e10) {
            e = e10;
            throw new MY3jR("Failed to instantiate dynamite loader", e, bArr);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new MY3jR("Failed to instantiate dynamite loader", e, bArr);
        } catch (InstantiationException e12) {
            e = e12;
            throw new MY3jR("Failed to instantiate dynamite loader", e, bArr);
        } catch (NoSuchMethodException e13) {
            e = e13;
            throw new MY3jR("Failed to instantiate dynamite loader", e, bArr);
        } catch (InvocationTargetException e14) {
            e = e14;
            throw new MY3jR("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    public static boolean rjljd6i(Cursor cursor) {
        ow3kc.W7Cnq5 w7Cnq5 = (ow3kc.W7Cnq5) uTIfLNK0.get();
        if (w7Cnq5 == null || w7Cnq5.eszJ2B0a != null) {
            return false;
        }
        w7Cnq5.eszJ2B0a = cursor;
        return true;
    }

    public static DynamiteModule zPJpxWz(Context context, String str) {
        "Selected local version of ".concat(String.valueOf(str));
        return new DynamiteModule(context);
    }

    public Context aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public IBinder zDWsfFRp(String str) throws MY3jR {
        try {
            return (IBinder) this.eszJ2B0a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new MY3jR("Failed to instantiate module class: ".concat(String.valueOf(str)), e10, null);
        }
    }
}
