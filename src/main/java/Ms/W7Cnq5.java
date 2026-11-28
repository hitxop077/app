package Ms;

import Er.AliKj1I;
import Er.IMpOqqn;
import Er.ItX6BnZf;
import Er.ZKBAd;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.BgOcqi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class W7Cnq5 {
    public final int eszJ2B0a;

    public static class AAnYcst extends W7Cnq5 {
        public final ZKBAd aXYSYCVY;
        public final AliKj1I eLbhX59K;
        public final ZKBAd ivfTYNl;
        public final AliKj1I zDWsfFRp;

        public AAnYcst() {
            super(168);
            this.aXYSYCVY = new ZKBAd(128);
            this.ivfTYNl = new ZKBAd(256);
            this.zDWsfFRp = new AliKj1I(256);
            this.eLbhX59K = new AliKj1I(ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class MY3jR extends W7Cnq5 {
        public final IMpOqqn aXYSYCVY;
        public final ItX6BnZf eLbhX59K;
        public final BgOcqi zDWsfFRp;

        public MY3jR() {
            super(64);
            this.aXYSYCVY = new IMpOqqn();
            this.eLbhX59K = new ItX6BnZf();
            this.zDWsfFRp = Kr.ItX6BnZf.yxejkub(Gr.MY3jR.uYRSwDm());
        }
    }

    public W7Cnq5(int i10) {
        this.eszJ2B0a = i10;
    }
}
