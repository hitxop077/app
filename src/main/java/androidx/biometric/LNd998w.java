package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import h2jhy0.W7Cnq5;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final BiometricManager aXYSYCVY;
    public final l5dlw2mg.MY3jR eLbhX59K;
    public final InterfaceC0290LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static int eszJ2B0a(BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC0290LNd998w {
        boolean aXYSYCVY();

        boolean eLbhX59K();

        boolean eszJ2B0a();

        BiometricManager ivfTYNl();

        boolean osx7Pl0E();

        l5dlw2mg.MY3jR zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static BiometricManager aXYSYCVY(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        public static Method eLbhX59K() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }

        public static int eszJ2B0a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements InterfaceC0290LNd998w {
        public final Context eszJ2B0a;

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context.getApplicationContext();
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public boolean aXYSYCVY() {
            return h2jhy0.XbU7b.aXYSYCVY(this.eszJ2B0a);
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public boolean eLbhX59K() {
            return h2jhy0.RFQ3AA8.eszJ2B0a(this.eszJ2B0a, Build.MODEL);
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public boolean eszJ2B0a() {
            return h2jhy0.XbU7b.eszJ2B0a(this.eszJ2B0a) != null;
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public BiometricManager ivfTYNl() {
            return MY3jR.aXYSYCVY(this.eszJ2B0a);
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public boolean osx7Pl0E() {
            return W7Cnq5.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // androidx.biometric.LNd998w.InterfaceC0290LNd998w
        public l5dlw2mg.MY3jR zDWsfFRp() {
            return l5dlw2mg.MY3jR.eLbhX59K(this.eszJ2B0a);
        }
    }

    public LNd998w(InterfaceC0290LNd998w interfaceC0290LNd998w) {
        this.eszJ2B0a = interfaceC0290LNd998w;
        int i10 = Build.VERSION.SDK_INT;
        this.aXYSYCVY = i10 >= 29 ? interfaceC0290LNd998w.ivfTYNl() : null;
        this.eLbhX59K = i10 <= 29 ? interfaceC0290LNd998w.zDWsfFRp() : null;
    }

    public static LNd998w oZ7qYn(Context context) {
        return new LNd998w(new RFQ3AA8(context));
    }

    public int aXYSYCVY(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return eLbhX59K(i10);
        }
        BiometricManager biometricManager = this.aXYSYCVY;
        if (biometricManager == null) {
            return 1;
        }
        return AAnYcst.eszJ2B0a(biometricManager, i10);
    }

    public final int dUI84() {
        BiometricManager biometricManager = this.aXYSYCVY;
        if (biometricManager == null) {
            return 1;
        }
        return MY3jR.eszJ2B0a(biometricManager);
    }

    public final int eLbhX59K(int i10) {
        if (!androidx.biometric.AAnYcst.ivfTYNl(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.eszJ2B0a.eszJ2B0a()) {
            return 12;
        }
        if (androidx.biometric.AAnYcst.eLbhX59K(i10)) {
            return this.eszJ2B0a.aXYSYCVY() ? 0 : 11;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 29) {
            return androidx.biometric.AAnYcst.osx7Pl0E(i10) ? dUI84() : osx7Pl0E();
        }
        if (i11 != 28) {
            return zDWsfFRp();
        }
        if (this.eszJ2B0a.osx7Pl0E()) {
            return ivfTYNl();
        }
        return 12;
    }

    public int eszJ2B0a() {
        return aXYSYCVY(255);
    }

    public final int ivfTYNl() {
        if (this.eszJ2B0a.aXYSYCVY()) {
            return zDWsfFRp() == 0 ? 0 : -1;
        }
        return zDWsfFRp();
    }

    public final int osx7Pl0E() {
        BiometricPrompt.CryptoObject cryptoObjectZDWsfFRp;
        Method methodELbhX59K = MY3jR.eLbhX59K();
        if (methodELbhX59K != null && (cryptoObjectZDWsfFRp = XbU7b.zDWsfFRp(XbU7b.eszJ2B0a())) != null) {
            try {
                Object objInvoke = methodELbhX59K.invoke(this.aXYSYCVY, cryptoObjectZDWsfFRp);
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
        int iDUI84 = dUI84();
        return (this.eszJ2B0a.eLbhX59K() || iDUI84 != 0) ? iDUI84 : ivfTYNl();
    }

    public final int zDWsfFRp() {
        l5dlw2mg.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR == null) {
            return 1;
        }
        if (mY3jR.osx7Pl0E()) {
            return !this.eLbhX59K.ivfTYNl() ? 11 : 0;
        }
        return 12;
    }
}
