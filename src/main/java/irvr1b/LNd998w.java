package irvr1b;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements Comparator {
    public boolean njNibPNp;

    public LNd998w() {
        this(false);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compare(Size size, Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.njNibPNp ? iSignum * (-1) : iSignum;
    }

    public LNd998w(boolean z10) {
        this.njNibPNp = z10;
    }
}
