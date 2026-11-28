package androidx.camera.video.internal.compat.quirk;

import android.graphics.Rect;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.S104V;
import irvr1b.RkdvoZ;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SizeCannotEncodeVideoQuirk implements S104V {
    public static Set oZ7qYn() {
        return rjljd6i() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.EMPTY_SET;
    }

    public static boolean qLLw0g() {
        return rjljd6i();
    }

    private static boolean rjljd6i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public Rect dUI84(Rect rect, int i10, FtRxP0tp ftRxP0tp) {
        Size sizeMTWLV = RkdvoZ.mTWLV(RkdvoZ.uTIfLNK0(rect), i10);
        if (!zPJpxWz(sizeMTWLV)) {
            return rect;
        }
        int iOZ7qYn = ftRxP0tp != null ? ftRxP0tp.oZ7qYn() / 2 : 8;
        Rect rect2 = new Rect(rect);
        if (rect.width() == sizeMTWLV.getHeight()) {
            rect2.left += iOZ7qYn;
            rect2.right -= iOZ7qYn;
            return rect2;
        }
        rect2.top += iOZ7qYn;
        rect2.bottom -= iOZ7qYn;
        return rect2;
    }

    public boolean zPJpxWz(Size size) {
        return oZ7qYn().contains(size);
    }
}
