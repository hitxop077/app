package as0iydu;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b extends Lx1jI implements tef9i2.XbU7b.MY3jR {
    public Animatable pz7TsV;

    public XbU7b(ImageView imageView) {
        super(imageView);
    }

    @Override // tef9i2.XbU7b.MY3jR
    public void aXYSYCVY(Drawable drawable) {
        ((ImageView) this.njNibPNp).setImageDrawable(drawable);
    }

    public final void dUI84(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.pz7TsV = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.pz7TsV = animatable;
        animatable.start();
    }

    @Override // tef9i2.XbU7b.MY3jR
    public Drawable eszJ2B0a() {
        return ((ImageView) this.njNibPNp).getDrawable();
    }

    public abstract void oZ7qYn(Object obj);

    @Override // as0iydu.Lx1jI, as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.pz7TsV;
        if (animatable != null) {
            animatable.stop();
        }
        rjljd6i(null);
        aXYSYCVY(drawable);
    }

    @Override // as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        rjljd6i(null);
        aXYSYCVY(drawable);
    }

    @Override // as0iydu.Lx1jI, as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        rjljd6i(null);
        aXYSYCVY(drawable);
    }

    @Override // as0iydu.JQAVH
    public void onResourceReady(Object obj, tef9i2.XbU7b xbU7b) {
        if (xbU7b == null || !xbU7b.eszJ2B0a(obj, this)) {
            rjljd6i(obj);
        } else {
            dUI84(obj);
        }
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
        Animatable animatable = this.pz7TsV;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
        Animatable animatable = this.pz7TsV;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final void rjljd6i(Object obj) {
        oZ7qYn(obj);
        dUI84(obj);
    }
}
