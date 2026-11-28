package p4g65ppv;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements Lx1jI {
    public final LocaleList eszJ2B0a;

    public Bv3FS(Object obj) {
        this.eszJ2B0a = (LocaleList) obj;
    }

    @Override // p4g65ppv.Lx1jI
    public Object aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return this.eszJ2B0a.equals(((Lx1jI) obj).aXYSYCVY());
    }

    @Override // p4g65ppv.Lx1jI
    public String eszJ2B0a() {
        return this.eszJ2B0a.toLanguageTags();
    }

    @Override // p4g65ppv.Lx1jI
    public Locale get(int i10) {
        return this.eszJ2B0a.get(i10);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    @Override // p4g65ppv.Lx1jI
    public boolean isEmpty() {
        return this.eszJ2B0a.isEmpty();
    }

    @Override // p4g65ppv.Lx1jI
    public int size() {
        return this.eszJ2B0a.size();
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }
}
