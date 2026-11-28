package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class QChIE25g extends EY5bX {
    public final WeakReference aXYSYCVY;

    public QChIE25g(Context context, Resources resources) {
        super(resources);
        this.aXYSYCVY = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableEszJ2B0a = eszJ2B0a(i10);
        Context context = (Context) this.aXYSYCVY.get();
        if (drawableEszJ2B0a != null && context != null) {
            ZKBAd.dUI84().sMxPLer(context, i10, drawableEszJ2B0a);
        }
        return drawableEszJ2B0a;
    }
}
