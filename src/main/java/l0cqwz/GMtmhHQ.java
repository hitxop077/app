package l0cqwz;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GMtmhHQ implements nhyo99.LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public static MY3jR eLbhX59K(nhyo99.RkdvoZ rkdvoZ, nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
            return new N1vNRFSd(rkdvoZ, gU39Hcg);
        }

        public abstract nhyo99.RkdvoZ aXYSYCVY();

        public abstract nuw20tz.B7egvu.GU39Hcg eszJ2B0a();
    }

    public static void aXYSYCVY(File file, byte[] bArr) throws nuw20tz.TPlO3 {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new fshvj5bu.RFQ3AA8().aXYSYCVY(bArr));
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            throw new nuw20tz.TPlO3(1, "Failed to write to temp file", e10);
        }
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nuw20tz.B7egvu.HicDZW apply(MY3jR mY3jR) throws nuw20tz.TPlO3 {
        nhyo99.RkdvoZ rkdvoZAXYSYCVY = mY3jR.aXYSYCVY();
        nuw20tz.B7egvu.GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a();
        File fileIvfTYNl = LksRT6.ivfTYNl(gU39HcgEszJ2B0a);
        aXYSYCVY(fileIvfTYNl, (byte[]) rkdvoZAXYSYCVY.eLbhX59K());
        irvr1b.XbU7b xbU7bZDWsfFRp = rkdvoZAXYSYCVY.zDWsfFRp();
        Objects.requireNonNull(xbU7bZDWsfFRp);
        LksRT6.q1ORKN(fileIvfTYNl, xbU7bZDWsfFRp, gU39HcgEszJ2B0a, rkdvoZAXYSYCVY.osx7Pl0E());
        return new nuw20tz.B7egvu.HicDZW(LksRT6.zPJpxWz(fileIvfTYNl, gU39HcgEszJ2B0a), 256);
    }
}
