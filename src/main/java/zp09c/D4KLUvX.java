package zp09c;

import android.media.MediaFormat;
import android.util.Size;
import androidx.camera.core.impl.DfHk7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class D4KLUvX implements Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(int i10);

        public abstract MY3jR dUI84(int i10);

        public abstract MY3jR eLbhX59K(int i10);

        public abstract D4KLUvX eszJ2B0a();

        public abstract MY3jR ivfTYNl(KpPYc30 kpPYc30);

        public abstract MY3jR oZ7qYn(DfHk7 dfHk7);

        public abstract MY3jR osx7Pl0E(int i10);

        public abstract MY3jR qLLw0g(Size size);

        public abstract MY3jR rjljd6i(String str);

        public abstract MY3jR zDWsfFRp(int i10);

        public abstract MY3jR zPJpxWz(int i10);
    }

    public static MY3jR zDWsfFRp() {
        return new RFQ3AA8.AAnYcst().zPJpxWz(-1).dUI84(1).zDWsfFRp(2130708361).ivfTYNl(KpPYc30.eszJ2B0a);
    }

    @Override // zp09c.Lx1jI
    public abstract DfHk7 aXYSYCVY();

    public abstract int dUI84();

    @Override // zp09c.Lx1jI
    public MediaFormat eLbhX59K() {
        Size sizeQ1ORKN = q1ORKN();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(eszJ2B0a(), sizeQ1ORKN.getWidth(), sizeQ1ORKN.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", dUI84());
        mediaFormatCreateVideoFormat.setInteger("bitrate", ivfTYNl());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", rjljd6i());
        if (rjljd6i() != osx7Pl0E()) {
            mediaFormatCreateVideoFormat.setInteger("operating-rate", osx7Pl0E());
            mediaFormatCreateVideoFormat.setInteger("priority", 0);
        }
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", zPJpxWz());
        if (qLLw0g() != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", qLLw0g());
        }
        KpPYc30 kpPYc30OZ7qYn = oZ7qYn();
        if (kpPYc30OZ7qYn.eLbhX59K() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", kpPYc30OZ7qYn.eLbhX59K());
        }
        if (kpPYc30OZ7qYn.zDWsfFRp() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", kpPYc30OZ7qYn.zDWsfFRp());
        }
        if (kpPYc30OZ7qYn.aXYSYCVY() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", kpPYc30OZ7qYn.aXYSYCVY());
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // zp09c.Lx1jI
    public abstract String eszJ2B0a();

    public abstract int ivfTYNl();

    public abstract KpPYc30 oZ7qYn();

    public abstract int osx7Pl0E();

    public abstract Size q1ORKN();

    public abstract int qLLw0g();

    public abstract int rjljd6i();

    public abstract MY3jR uTIfLNK0();

    public abstract int zPJpxWz();
}
