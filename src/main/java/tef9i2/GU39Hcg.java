package tef9i2;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg implements W7Cnq5 {
    public XbU7b aXYSYCVY;
    public final HicDZW.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements HicDZW.MY3jR {
        public final int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // tef9i2.HicDZW.MY3jR
        public Animation eszJ2B0a(Context context) {
            return AnimationUtils.loadAnimation(context, this.eszJ2B0a);
        }
    }

    public GU39Hcg(int i10) {
        this(new MY3jR(i10));
    }

    @Override // tef9i2.W7Cnq5
    public XbU7b eszJ2B0a(wtq3v5k.MY3jR mY3jR, boolean z10) {
        if (mY3jR == wtq3v5k.MY3jR.MEMORY_CACHE || !z10) {
            return N1vNRFSd.aXYSYCVY();
        }
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new HicDZW(this.eszJ2B0a);
        }
        return this.aXYSYCVY;
    }

    public GU39Hcg(HicDZW.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
