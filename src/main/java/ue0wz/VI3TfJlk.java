package ue0wz;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk implements U080F {
    public final List eszJ2B0a;

    public VI3TfJlk(List list) {
        this.eszJ2B0a = list;
    }

    @Override // ue0wz.U080F
    public List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // ue0wz.U080F
    public boolean eLbhX59K() {
        return this.eszJ2B0a.isEmpty() || (this.eszJ2B0a.size() == 1 && ((j87p84j.MY3jR) this.eszJ2B0a.get(0)).rjljd6i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.eszJ2B0a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.eszJ2B0a.toArray()));
        }
        return sb2.toString();
    }
}
