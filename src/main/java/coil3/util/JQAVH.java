package coil3.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.text.StringsKt;
import p090cr.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static /* synthetic */ void aXYSYCVY(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        eszJ2B0a(bv3FS, ujGBKKw, z10);
    }

    public static final void eLbhX59K(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw) throws IOException {
        try {
            IOException iOException = null;
            for (UjGBKKw ujGBKKw2 : bv3FS.uYRSwDm(ujGBKKw)) {
                try {
                    if (bv3FS.yxejkub(ujGBKKw2).osx7Pl0E()) {
                        eLbhX59K(bv3FS, ujGBKKw2);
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

    public static final void eszJ2B0a(p090cr.Bv3FS bv3FS, UjGBKKw ujGBKKw, boolean z10) {
        if (z10) {
            GMtmhHQ.oZ7qYn(bv3FS.oyaOvpOs(ujGBKKw, true));
        } else {
            if (bv3FS.uTIfLNK0(ujGBKKw)) {
                return;
            }
            GMtmhHQ.oZ7qYn(bv3FS.rtsRj(ujGBKKw));
        }
    }

    public static final String zDWsfFRp(UjGBKKw ujGBKKw) {
        return StringsKt.substringAfterLast(ujGBKKw.zPJpxWz(), '.', "");
    }
}
