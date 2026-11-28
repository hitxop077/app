package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kuh1mAB7 {
    public final Throwable aXYSYCVY;
    public final Object eszJ2B0a;

    public Kuh1mAB7(Object obj) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = null;
    }

    public Object aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kuh1mAB7)) {
            return false;
        }
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
        if (aXYSYCVY() != null && aXYSYCVY().equals(kuh1mAB7.aXYSYCVY())) {
            return true;
        }
        if (eszJ2B0a() == null || kuh1mAB7.eszJ2B0a() == null) {
            return false;
        }
        return eszJ2B0a().toString().equals(eszJ2B0a().toString());
    }

    public Throwable eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{aXYSYCVY(), eszJ2B0a()});
    }

    public Kuh1mAB7(Throwable th2) {
        this.aXYSYCVY = th2;
        this.eszJ2B0a = null;
    }
}
