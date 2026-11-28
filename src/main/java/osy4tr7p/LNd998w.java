package osy4tr7p;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends SFMiYa {
    public final List eszJ2B0a;

    public LNd998w(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.eszJ2B0a = list;
    }

    @Override // osy4tr7p.SFMiYa
    public List eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SFMiYa) {
            return this.eszJ2B0a.equals(((SFMiYa) obj).eLbhX59K());
        }
        return false;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.eszJ2B0a + "}";
    }
}
