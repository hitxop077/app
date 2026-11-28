package p669w;

import C.W7Cnq5;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn {
    public final W7Cnq5 aXYSYCVY;
    public final String eszJ2B0a;

    public IMpOqqn(String str, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = w7Cnq5;
    }

    public final File aXYSYCVY() {
        return this.aXYSYCVY.dUI84(this.eszJ2B0a);
    }

    public boolean eLbhX59K() {
        return aXYSYCVY().exists();
    }

    public boolean eszJ2B0a() {
        try {
            return aXYSYCVY().createNewFile();
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Error creating marker: " + this.eszJ2B0a, e10);
            return false;
        }
    }

    public boolean zDWsfFRp() {
        return aXYSYCVY().delete();
    }
}
