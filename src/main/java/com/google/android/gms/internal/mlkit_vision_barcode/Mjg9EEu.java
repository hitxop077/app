package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Mjg9EEu {
    public static Mjg9EEu dUI84(Iterable iterable, int i10, int i11, float f10) {
        Iterator it2 = iterable.iterator();
        int iMax = 0;
        int iMin = i10;
        int iMin2 = i11;
        int iMax2 = 0;
        while (it2.hasNext()) {
            Point point = (Point) it2.next();
            iMin = Math.min(iMin, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.x);
            iMax2 = Math.max(iMax2, point.y);
        }
        float f11 = i10;
        float f12 = i11;
        return new XFqk1((iMin + 0.0f) / f11, (iMin2 + 0.0f) / f12, (iMax + 0.0f) / f11, (iMax2 + 0.0f) / f12, 0.0f);
    }

    public abstract float aXYSYCVY();

    public abstract float eLbhX59K();

    public abstract float eszJ2B0a();

    public abstract float ivfTYNl();

    public final boolean oZ7qYn() {
        return eLbhX59K() >= 0.0f && eLbhX59K() < aXYSYCVY() && aXYSYCVY() <= 1.0f && ivfTYNl() >= 0.0f && ivfTYNl() < zDWsfFRp() && zDWsfFRp() <= 1.0f;
    }

    public final float osx7Pl0E() {
        if (oZ7qYn()) {
            return (aXYSYCVY() - eLbhX59K()) * (zDWsfFRp() - ivfTYNl());
        }
        return 0.0f;
    }

    public abstract float zDWsfFRp();
}
