package coil.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final void aXYSYCVY(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw) throws IOException {
        try {
            IOException iOException = null;
            for (UjGBKKw ujGBKKw2 : bv3FS.uYRSwDm(ujGBKKw)) {
                try {
                    if (bv3FS.yxejkub(ujGBKKw2).osx7Pl0E()) {
                        aXYSYCVY(bv3FS, ujGBKKw2);
                    }
                    bv3FS.qLLw0g(ujGBKKw2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void eszJ2B0a(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw) {
        if (bv3FS.uTIfLNK0(ujGBKKw)) {
            return;
        }
        Lx1jI.zDWsfFRp(bv3FS.rtsRj(ujGBKKw));
    }
}
