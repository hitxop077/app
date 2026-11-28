package n31mu2;

import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F implements JQAVH.MY3jR {
    public final Object eszJ2B0a;

    public U080F(Object obj) {
        this.eszJ2B0a = obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof U080F) {
            return Objects.equals(this.eszJ2B0a, ((U080F) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // n31mu2.JQAVH.MY3jR
    public void eszJ2B0a(Surface surface) {
        wodoxfe.HicDZW.oZ7qYn(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!rjljd6i()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // n31mu2.JQAVH.MY3jR
    public abstract Surface getSurface();

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public abstract boolean rjljd6i();

    @Override // n31mu2.JQAVH.MY3jR
    public void dUI84(int i10) {
    }

    @Override // n31mu2.JQAVH.MY3jR
    public void zDWsfFRp(long j10) {
    }
}
