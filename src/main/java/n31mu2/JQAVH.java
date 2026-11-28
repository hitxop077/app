package n31mu2;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        String aXYSYCVY();

        void dUI84(int i10);

        void eLbhX59K();

        void eszJ2B0a(Surface surface);

        Surface getSurface();

        void ivfTYNl(long j10);

        Object oZ7qYn();

        void osx7Pl0E(String str);

        void zDWsfFRp(long j10);
    }

    public JQAVH(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.eszJ2B0a = new SFMiYa(i10, surface);
            return;
        }
        if (i11 >= 28) {
            this.eszJ2B0a = new VVpVRy(i10, surface);
        } else if (i11 >= 26) {
            this.eszJ2B0a = new Bv3FS(i10, surface);
        } else {
            this.eszJ2B0a = new Lx1jI(i10, surface);
        }
    }

    public static JQAVH zPJpxWz(Object obj) {
        MY3jR mY3jRQLLw0g;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            mY3jRQLLw0g = SFMiYa.uTIfLNK0((OutputConfiguration) obj);
        } else if (i10 >= 28) {
            mY3jRQLLw0g = VVpVRy.q1ORKN((OutputConfiguration) obj);
        } else {
            mY3jRQLLw0g = i10 >= 26 ? Bv3FS.qLLw0g((OutputConfiguration) obj) : Lx1jI.zPJpxWz((OutputConfiguration) obj);
        }
        if (mY3jRQLLw0g == null) {
            return null;
        }
        return new JQAVH(mY3jRQLLw0g);
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.eLbhX59K();
    }

    public void dUI84(String str) {
        this.eszJ2B0a.osx7Pl0E(str);
    }

    public String eLbhX59K() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public boolean equals(Object obj) {
        if (obj instanceof JQAVH) {
            return this.eszJ2B0a.equals(((JQAVH) obj).eszJ2B0a);
        }
        return false;
    }

    public void eszJ2B0a(Surface surface) {
        this.eszJ2B0a.eszJ2B0a(surface);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public void ivfTYNl(long j10) {
        this.eszJ2B0a.ivfTYNl(j10);
    }

    public void oZ7qYn(long j10) {
        this.eszJ2B0a.zDWsfFRp(j10);
    }

    public void osx7Pl0E(int i10) {
        this.eszJ2B0a.dUI84(i10);
    }

    public Object rjljd6i() {
        return this.eszJ2B0a.oZ7qYn();
    }

    public Surface zDWsfFRp() {
        return this.eszJ2B0a.getSurface();
    }

    public JQAVH(OutputConfiguration outputConfiguration) {
        this.eszJ2B0a = SFMiYa.uTIfLNK0(outputConfiguration);
    }

    public JQAVH(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
