package androidx.compose.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kb9URZ {
    public final ArrayList eszJ2B0a = new ArrayList();

    public final int aXYSYCVY() {
        return this.eszJ2B0a.size();
    }

    public final Object dUI84() {
        return this.eszJ2B0a.remove(aXYSYCVY() - 1);
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a.isEmpty();
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.clear();
    }

    public final Object ivfTYNl() {
        return this.eszJ2B0a.get(aXYSYCVY() - 1);
    }

    public final boolean oZ7qYn(Object obj) {
        return this.eszJ2B0a.add(obj);
    }

    public final Object osx7Pl0E(int i10) {
        return this.eszJ2B0a.get(i10);
    }

    public final Object[] rjljd6i() {
        int size = this.eszJ2B0a.size();
        Object[] objArr = new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = this.eszJ2B0a.get(i10);
        }
        return objArr;
    }

    public final boolean zDWsfFRp() {
        return !eLbhX59K();
    }
}
