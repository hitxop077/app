package dklu2j7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.framework.media.ImageHints;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends gqjl703.MY3jR {
    public final ImageView aXYSYCVY;
    public final ImageHints eLbhX59K;
    public final View ivfTYNl;
    public final tawlm.AAnYcst osx7Pl0E;
    public final Bitmap zDWsfFRp;

    public XbU7b(ImageView imageView, Context context, ImageHints imageHints, int i10, View view) {
        this.aXYSYCVY = imageView;
        this.eLbhX59K = imageHints;
        this.zDWsfFRp = i10 != 0 ? BitmapFactory.decodeResource(context.getResources(), i10) : null;
        this.ivfTYNl = view;
        n6gcj6.MY3jR.zDWsfFRp(context);
        this.osx7Pl0E = new tawlm.AAnYcst(context.getApplicationContext());
    }

    private final void dUI84() {
        View view = this.ivfTYNl;
        if (view != null) {
            view.setVisibility(0);
            this.aXYSYCVY.setVisibility(4);
        }
        Bitmap bitmap = this.zDWsfFRp;
        if (bitmap != null) {
            this.aXYSYCVY.setImageBitmap(bitmap);
        }
    }

    private final void oZ7qYn() {
        eszJ2B0a();
        dUI84();
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        oZ7qYn();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        this.osx7Pl0E.eLbhX59K(new N1vNRFSd(this));
        dUI84();
        oZ7qYn();
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        this.osx7Pl0E.eszJ2B0a();
        dUI84();
        super.zDWsfFRp();
    }
}
