package R8;

import android.graphics.Paint;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class LksRT6 {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[Paint.Cap.values().length];
        eszJ2B0a = iArr;
        try {
            iArr[Paint.Cap.SQUARE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            eszJ2B0a[Paint.Cap.ROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            eszJ2B0a[Paint.Cap.BUTT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
