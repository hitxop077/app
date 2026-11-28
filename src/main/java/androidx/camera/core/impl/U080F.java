package androidx.camera.core.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends LV4CzgpJ.MY3jR {
    public final Throwable eszJ2B0a;

    public U080F(Throwable th2) {
        if (th2 == null) {
            throw new NullPointerException("Null error");
        }
        this.eszJ2B0a = th2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LV4CzgpJ.MY3jR) {
            return this.eszJ2B0a.equals(((LV4CzgpJ.MY3jR) obj).eszJ2B0a());
        }
        return false;
    }

    @Override // androidx.camera.core.impl.LV4CzgpJ.MY3jR
    public Throwable eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.eszJ2B0a + "}";
    }
}
