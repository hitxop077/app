package w1kfa9;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class O4Wup9pT {
    public static volatile O4Wup9pT rjljd6i;
    public final DisplayManager eszJ2B0a;
    public static final Size ivfTYNl = new Size(1920, 1080);
    public static final Size osx7Pl0E = new Size(320, 240);
    public static final Size dUI84 = new Size(640, 480);
    public static final Object oZ7qYn = new Object();
    public volatile Size aXYSYCVY = null;
    public final pahtxf.Bv3FS eLbhX59K = new pahtxf.Bv3FS();
    public final pahtxf.LNd998w zDWsfFRp = new pahtxf.LNd998w();

    public O4Wup9pT(Context context) {
        this.eszJ2B0a = (DisplayManager) context.getSystemService("display");
    }

    public static O4Wup9pT eLbhX59K(Context context) {
        if (rjljd6i == null) {
            synchronized (oZ7qYn) {
                try {
                    if (rjljd6i == null) {
                        rjljd6i = new O4Wup9pT(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return rjljd6i;
    }

    public final Size aXYSYCVY() {
        Point point = new Point();
        zDWsfFRp(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (jo3h9.LNd998w.zDWsfFRp(size, osx7Pl0E) && (size = this.zDWsfFRp.eszJ2B0a()) == null) {
            size = dUI84;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public void dUI84() {
        this.aXYSYCVY = eszJ2B0a();
    }

    public final Size eszJ2B0a() {
        Size sizeAXYSYCVY = aXYSYCVY();
        int width = sizeAXYSYCVY.getWidth() * sizeAXYSYCVY.getHeight();
        Size size = ivfTYNl;
        if (width > size.getWidth() * size.getHeight()) {
            sizeAXYSYCVY = size;
        }
        return this.eLbhX59K.eszJ2B0a(sizeAXYSYCVY);
    }

    public final Display ivfTYNl(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Size osx7Pl0E() {
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        this.aXYSYCVY = eszJ2B0a();
        return this.aXYSYCVY;
    }

    public Display zDWsfFRp(boolean z10) {
        Display[] displays = this.eszJ2B0a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayIvfTYNl = ivfTYNl(displays, z10);
        if (displayIvfTYNl == null && z10) {
            displayIvfTYNl = ivfTYNl(displays, false);
        }
        if (displayIvfTYNl != null) {
            return displayIvfTYNl;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }
}
