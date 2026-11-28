package androidx.room.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements Comparable {
    public final String gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final String zYD7SXW6;

    public XbU7b(int i10, int i11, String from, String to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = from;
        this.zYD7SXW6 = to2;
    }

    public final int dUI84() {
        return this.njNibPNp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(XbU7b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = this.njNibPNp - other.njNibPNp;
        return i10 == 0 ? this.vo5p9AUA - other.vo5p9AUA : i10;
    }

    public final String oZ7qYn() {
        return this.zYD7SXW6;
    }

    public final String osx7Pl0E() {
        return this.gmzPK;
    }
}
