package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jgaqro {
    public final String aXYSYCVY;
    public final MF0hzK eszJ2B0a;

    public Jgaqro(MF0hzK mF0hzK, String str) {
        C5n1dZn.eszJ2B0a(mF0hzK, "parser");
        this.eszJ2B0a = mF0hzK;
        C5n1dZn.eszJ2B0a(str, "message");
        this.aXYSYCVY = str;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Jgaqro) {
            Jgaqro jgaqro = (Jgaqro) obj;
            if (this.eszJ2B0a.equals(jgaqro.eszJ2B0a) && this.aXYSYCVY.equals(jgaqro.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public final MF0hzK eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        String str = this.aXYSYCVY;
        return str.hashCode() ^ this.eszJ2B0a.hashCode();
    }
}
