package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Db8eU7XV {
    public final String eszJ2B0a;

    public Db8eU7XV(String str) {
        this.eszJ2B0a = str;
    }

    public static Db8eU7XV eszJ2B0a(String str) {
        return new Db8eU7XV(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Db8eU7XV) {
            return this.eszJ2B0a.equals(((Db8eU7XV) obj).eszJ2B0a);
        }
        return false;
    }

    public final int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final String toString() {
        return this.eszJ2B0a;
    }
}
