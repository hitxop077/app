package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import x5f8mmu.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final InterfaceC0678RFQ3AA8 eszJ2B0a = new MY3jR();
    public static final InterfaceC0678RFQ3AA8 aXYSYCVY = new AAnYcst();

    /* JADX INFO: renamed from: androidx.profileinstaller.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC0678RFQ3AA8 {
        void aXYSYCVY(int i10, Object obj);

        void eszJ2B0a(int i10, Object obj);
    }

    public static boolean aXYSYCVY(File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    public static boolean dUI84(AssetManager assetManager, String str, PackageInfo packageInfo, File file, String str2, Executor executor, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        androidx.profileinstaller.AAnYcst aAnYcst = new androidx.profileinstaller.AAnYcst(assetManager, executor, interfaceC0678RFQ3AA8, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!aAnYcst.ivfTYNl()) {
            return false;
        }
        boolean zUTIfLNK0 = aAnYcst.oZ7qYn().q1ORKN().uTIfLNK0();
        if (zUTIfLNK0) {
            ivfTYNl(packageInfo, file);
        }
        return zUTIfLNK0;
    }

    public static void eLbhX59K(Context context, Executor executor, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        aXYSYCVY(context.getFilesDir());
        osx7Pl0E(executor, interfaceC0678RFQ3AA8, 11, null);
    }

    public static void ivfTYNl(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    public static void oZ7qYn(Context context) {
        rjljd6i(context, new VVpVRy(), eszJ2B0a);
    }

    public static void osx7Pl0E(Executor executor, final InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8, final int i10, final Object obj) {
        executor.execute(new Runnable() { // from class: xdukyd3.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC0678RFQ3AA8.eszJ2B0a(i10, obj);
            }
        });
    }

    public static void qLLw0g(Context context, Executor executor, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        try {
            ivfTYNl(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            osx7Pl0E(executor, interfaceC0678RFQ3AA8, 10, null);
        } catch (PackageManager.NameNotFoundException e10) {
            osx7Pl0E(executor, interfaceC0678RFQ3AA8, 7, e10);
        }
    }

    public static void rjljd6i(Context context, Executor executor, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        zPJpxWz(context, executor, interfaceC0678RFQ3AA8, false);
    }

    public static boolean zDWsfFRp(PackageInfo packageInfo, File file, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j10 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z10 = j10 == packageInfo.lastUpdateTime;
                if (z10) {
                    interfaceC0678RFQ3AA8.eszJ2B0a(2, null);
                }
                return z10;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public static void zPJpxWz(Context context, Executor executor, InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8, boolean z10) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z11 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10 && zDWsfFRp(packageInfo, filesDir, interfaceC0678RFQ3AA8)) {
                context.getPackageName();
                LNd998w.zDWsfFRp(context, false);
                return;
            }
            context.getPackageName();
            if (dUI84(assets, packageName, packageInfo, filesDir, name, executor, interfaceC0678RFQ3AA8) && z10) {
                z11 = true;
            }
            LNd998w.zDWsfFRp(context, z11);
        } catch (PackageManager.NameNotFoundException e10) {
            interfaceC0678RFQ3AA8.eszJ2B0a(7, e10);
            LNd998w.zDWsfFRp(context, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements InterfaceC0678RFQ3AA8 {
        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void eszJ2B0a(int i10, Object obj) {
            if (i10 == 6 || i10 == 7 || i10 == 8) {
            }
        }

        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void aXYSYCVY(int i10, Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements InterfaceC0678RFQ3AA8 {
        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void aXYSYCVY(int i10, Object obj) {
        }

        @Override // androidx.profileinstaller.RFQ3AA8.InterfaceC0678RFQ3AA8
        public void eszJ2B0a(int i10, Object obj) {
        }
    }
}
