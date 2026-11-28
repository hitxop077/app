package tawlm;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.google.android.gms.cast.framework.media.ImageHints;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final ImageHints aXYSYCVY;
    public boolean dUI84;
    public Uri eLbhX59K;
    public final Context eszJ2B0a;
    public RFQ3AA8 ivfTYNl;
    public MY3jR oZ7qYn;
    public Bitmap osx7Pl0E;
    public XbU7b zDWsfFRp;

    public AAnYcst(Context context) {
        this(context, new ImageHints(-1, 0, 0));
    }

    public final void aXYSYCVY(Bitmap bitmap) {
        this.osx7Pl0E = bitmap;
        this.dUI84 = true;
        MY3jR mY3jR = this.oZ7qYn;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(bitmap);
        }
        this.zDWsfFRp = null;
    }

    public final void eLbhX59K(MY3jR mY3jR) {
        this.oZ7qYn = mY3jR;
    }

    public final void eszJ2B0a() {
        ivfTYNl();
        this.oZ7qYn = null;
    }

    public final void ivfTYNl() {
        XbU7b xbU7b = this.zDWsfFRp;
        if (xbU7b != null) {
            xbU7b.cancel(true);
            this.zDWsfFRp = null;
        }
        this.eLbhX59K = null;
        this.osx7Pl0E = null;
        this.dUI84 = false;
    }

    public final boolean zDWsfFRp(Uri uri) {
        if (uri == null) {
            ivfTYNl();
            return true;
        }
        if (uri.equals(this.eLbhX59K)) {
            return this.dUI84;
        }
        ivfTYNl();
        this.eLbhX59K = uri;
        if (this.aXYSYCVY.yxejkub() == 0 || this.aXYSYCVY.qLLw0g() == 0) {
            this.zDWsfFRp = new XbU7b(this.eszJ2B0a, 0, 0, false, 2097152L, 5, 333, ModuleDescriptor.MODULE_VERSION, this, null);
        } else {
            this.zDWsfFRp = new XbU7b(this.eszJ2B0a, this.aXYSYCVY.yxejkub(), this.aXYSYCVY.qLLw0g(), false, 2097152L, 5, 333, ModuleDescriptor.MODULE_VERSION, this, null);
        }
        ((XbU7b) VVpVRy.uTIfLNK0(this.zDWsfFRp)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Uri) VVpVRy.uTIfLNK0(this.eLbhX59K));
        return false;
    }

    public AAnYcst(Context context, ImageHints imageHints) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = imageHints;
        this.ivfTYNl = new RFQ3AA8();
        ivfTYNl();
    }
}
