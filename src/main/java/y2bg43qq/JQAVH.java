package y2bg43qq;

import android.content.pm.PackageManager;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final Bv3FS eszJ2B0a;

    public JQAVH(Bv3FS bv3FS) {
        this.eszJ2B0a = bv3FS;
    }

    public static JQAVH aXYSYCVY(byte[] bArr) {
        return new JQAVH(Bv3FS.ivfTYNl(bArr));
    }

    public static JQAVH eszJ2B0a(String str, PackageManager packageManager) {
        List listAXYSYCVY = HicDZW.aXYSYCVY(str, packageManager);
        if (listAXYSYCVY == null) {
            return null;
        }
        try {
            return new JQAVH(Bv3FS.eLbhX59K(str, listAXYSYCVY));
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean eLbhX59K(String str, PackageManager packageManager) {
        return HicDZW.zDWsfFRp(str, packageManager, this.eszJ2B0a);
    }

    public byte[] zDWsfFRp() {
        return this.eszJ2B0a.rjljd6i();
    }
}
