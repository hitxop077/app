package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ItX6BnZf {
    public int gmzPK;
    public final H8UuVVi njNibPNp;
    public final Iterator vo5p9AUA;
    public Map.Entry xINpNt2d;
    public Map.Entry zYD7SXW6;

    public ItX6BnZf(H8UuVVi h8UuVVi, Iterator it2) {
        this.njNibPNp = h8UuVVi;
        this.vo5p9AUA = it2;
        this.gmzPK = h8UuVVi.dUI84();
        ivfTYNl();
    }

    public final H8UuVVi dUI84() {
        return this.njNibPNp;
    }

    public final boolean hasNext() {
        return this.xINpNt2d != null;
    }

    public final void ivfTYNl() {
        this.zYD7SXW6 = this.xINpNt2d;
        this.xINpNt2d = this.vo5p9AUA.hasNext() ? (Map.Entry) this.vo5p9AUA.next() : null;
    }

    public final Map.Entry oZ7qYn() {
        return this.xINpNt2d;
    }

    public final Map.Entry osx7Pl0E() {
        return this.zYD7SXW6;
    }

    public final void remove() {
        if (dUI84().dUI84() != this.gmzPK) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.zYD7SXW6;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.njNibPNp.remove(entry.getKey());
        this.zYD7SXW6 = null;
        Unit unit = Unit.INSTANCE;
        this.gmzPK = dUI84().dUI84();
    }
}
