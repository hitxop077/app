package as0iydu;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 {
    public Lx1jI eszJ2B0a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new AAnYcst(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new N1vNRFSd(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
