package dkax3h0;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd extends Property {
    public static final Property aXYSYCVY = new N1vNRFSd();
    public final WeakHashMap eszJ2B0a;

    public N1vNRFSd() {
        super(Integer.class, "drawableAlphaCompat");
        this.eszJ2B0a = new WeakHashMap();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void set(Drawable drawable, Integer num) {
        drawable.setAlpha(num.intValue());
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Integer get(Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }
}
