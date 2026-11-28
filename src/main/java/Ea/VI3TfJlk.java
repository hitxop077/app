package Ea;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class VI3TfJlk implements Comparable {
    public String gmzPK;
    public final byte njNibPNp;
    public final String vo5p9AUA;
    public static final VI3TfJlk zYD7SXW6 = new VI3TfJlk(0, "QUERY");
    public static final VI3TfJlk xINpNt2d = new VI3TfJlk(1, "IQUERY");
    public static final VI3TfJlk fdmP9GD = new VI3TfJlk(2, "STATUS");
    public static final VI3TfJlk vskcqLTQ = new VI3TfJlk(4, "NOTIFY");
    public static final VI3TfJlk pz7TsV = new VI3TfJlk(5, "UPDATE");

    public VI3TfJlk(int i10) {
        this(i10, "UNKNOWN");
    }

    public static VI3TfJlk dUI84(int i10) {
        if (i10 == 0) {
            return zYD7SXW6;
        }
        if (i10 == 1) {
            return xINpNt2d;
        }
        if (i10 == 2) {
            return fdmP9GD;
        }
        if (i10 != 4) {
            return i10 != 5 ? new VI3TfJlk(i10) : pz7TsV;
        }
        return vskcqLTQ;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VI3TfJlk) && this.njNibPNp == ((VI3TfJlk) obj).njNibPNp;
    }

    public byte eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return this.njNibPNp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int compareTo(VI3TfJlk vI3TfJlk) {
        return this.njNibPNp - vI3TfJlk.njNibPNp;
    }

    public String toString() {
        String str = this.gmzPK;
        if (str != null) {
            return str;
        }
        String str2 = this.vo5p9AUA + '(' + (this.njNibPNp & UByte.MAX_VALUE) + ')';
        this.gmzPK = str2;
        return str2;
    }

    public VI3TfJlk(int i10, String str) {
        this.njNibPNp = (byte) i10;
        this.vo5p9AUA = (String) p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "name");
    }
}
