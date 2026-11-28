package Ls;

import Er.ZKBAd;
import Kr.ItX6BnZf;
import org.bouncycastle.crypto.BgOcqi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public static class AAnYcst extends XbU7b {
        public final ZKBAd eLbhX59K;
        public final ZKBAd zDWsfFRp;

        public AAnYcst() {
            super(168, 136);
            this.eLbhX59K = new ZKBAd(128);
            this.zDWsfFRp = new ZKBAd(256);
        }
    }

    public static class MY3jR extends XbU7b {
        public final BgOcqi eLbhX59K;

        public MY3jR() {
            super(64, 64);
            this.eLbhX59K = ItX6BnZf.yxejkub(Gr.MY3jR.uYRSwDm());
        }
    }

    public XbU7b(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }
}
