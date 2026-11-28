package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class J91M57db implements Vq0zTrP6 {
    public static final int aXYSYCVY(StackTraceElement[] stackTraceElementArr, Class cls, int i10) {
        String name = cls.getName();
        boolean z10 = false;
        for (int i11 = 3; i11 < stackTraceElementArr.length; i11++) {
            if (stackTraceElementArr[i11].getClassName().equals(name)) {
                z10 = true;
            } else if (z10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.time.Vq0zTrP6
    public final StackTraceElement[] eszJ2B0a(Class cls, int i10, int i11) {
        boolean z10 = true;
        if (i10 != -1 && i10 <= 0) {
            z10 = false;
        }
        C5n1dZn.eLbhX59K(z10, "maxDepth must be > 0 or -1");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iAXYSYCVY = aXYSYCVY(stackTrace, cls, 3);
        if (iAXYSYCVY == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - iAXYSYCVY;
        if (i10 <= 0 || i10 >= length) {
            i10 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
        System.arraycopy(stackTrace, iAXYSYCVY, stackTraceElementArr, 0, i10);
        return stackTraceElementArr;
    }
}
