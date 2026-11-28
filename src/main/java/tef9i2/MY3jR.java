package tef9i2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements W7Cnq5 {
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: renamed from: tef9i2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2262MY3jR implements XbU7b {
        public final XbU7b eszJ2B0a;

        public C2262MY3jR(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // tef9i2.XbU7b
        public boolean eszJ2B0a(Object obj, XbU7b.MY3jR mY3jR) {
            return this.eszJ2B0a.eszJ2B0a(new BitmapDrawable(mY3jR.getView().getResources(), MY3jR.this.aXYSYCVY(obj)), mY3jR);
        }
    }

    public MY3jR(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public abstract Bitmap aXYSYCVY(Object obj);

    @Override // tef9i2.W7Cnq5
    public XbU7b eszJ2B0a(wtq3v5k.MY3jR mY3jR, boolean z10) {
        return new C2262MY3jR(this.eszJ2B0a.eszJ2B0a(mY3jR, z10));
    }
}
