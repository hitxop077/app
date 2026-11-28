package Ea;

import java.net.IDN;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 implements H8UuVVi {
    public final short gmzPK;
    public final String njNibPNp;
    public final IMpOqqn vo5p9AUA;
    public int xINpNt2d;
    public final long zYD7SXW6;

    public RFQ3AA8(String str, IMpOqqn iMpOqqn, int i10, long j10) {
        p269io.netty.util.internal.VVpVRy.rjljd6i(j10, "timeToLive");
        this.njNibPNp = osx7Pl0E(ivfTYNl(str));
        this.vo5p9AUA = (IMpOqqn) p269io.netty.util.internal.VVpVRy.eLbhX59K(iMpOqqn, "type");
        this.gmzPK = (short) i10;
        this.zYD7SXW6 = j10;
    }

    public static String ivfTYNl(String str) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "name");
        return (p269io.netty.util.internal.U080F.yiLiUsMh() && ".".equals(str)) ? str : IDN.toASCII(str);
    }

    public static String osx7Pl0E(String str) {
        if (str.length() <= 0 || str.charAt(str.length() - 1) == '.') {
            return str;
        }
        return str + '.';
    }

    @Override // Ea.H8UuVVi
    public long aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        int i10 = this.xINpNt2d;
        return (i10 == 0 || i10 == h8UuVVi.hashCode()) && eszJ2B0a().osx7Pl0E() == h8UuVVi.eszJ2B0a().osx7Pl0E() && zDWsfFRp() == h8UuVVi.zDWsfFRp() && name().equalsIgnoreCase(h8UuVVi.name());
    }

    @Override // Ea.H8UuVVi
    public IMpOqqn eszJ2B0a() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        int i10 = this.xINpNt2d;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (this.njNibPNp.toLowerCase().hashCode() * 31) + (eszJ2B0a().osx7Pl0E() * 31) + zDWsfFRp();
        this.xINpNt2d = iHashCode;
        return iHashCode;
    }

    @Override // Ea.H8UuVVi
    public String name() {
        return this.njNibPNp;
    }

    @Override // Ea.H8UuVVi
    public int zDWsfFRp() {
        return this.gmzPK & UShort.MAX_VALUE;
    }
}
