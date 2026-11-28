package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements Comparable {
    public static final Lx1jI dNE3s;
    public static final Lx1jI i2VlO;
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final Lazy xINpNt2d;
    public final String zYD7SXW6;
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public static final Lx1jI vskcqLTQ = new Lx1jI(0, 0, 0, "");
    public static final Lx1jI pz7TsV = new Lx1jI(0, 1, 0, "");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final BigInteger invoke() {
            return BigInteger.valueOf(Lx1jI.this.oZ7qYn()).shiftLeft(32).or(BigInteger.valueOf(Lx1jI.this.rjljd6i())).shiftLeft(32).or(BigInteger.valueOf(Lx1jI.this.zPJpxWz()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI aXYSYCVY(String str) {
            String strGroup;
            if (str != null && !StringsKt.isBlank(str)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                    int i10 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 != null) {
                        int i11 = Integer.parseInt(strGroup2);
                        String strGroup3 = matcher.group(3);
                        if (strGroup3 != null) {
                            int i12 = Integer.parseInt(strGroup3);
                            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
                            Intrinsics.checkNotNull(strGroup4);
                            return new Lx1jI(i10, i11, i12, strGroup4, null);
                        }
                    }
                }
            }
            return null;
        }

        public final Lx1jI eszJ2B0a() {
            return Lx1jI.pz7TsV;
        }

        public MY3jR() {
        }
    }

    static {
        Lx1jI lx1jI = new Lx1jI(1, 0, 0, "");
        dNE3s = lx1jI;
        i2VlO = lx1jI;
    }

    public /* synthetic */ Lx1jI(int i10, int i11, int i12, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str);
    }

    public final BigInteger dUI84() {
        Object value = this.xINpNt2d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BigInteger) value;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.njNibPNp == lx1jI.njNibPNp && this.vo5p9AUA == lx1jI.vo5p9AUA && this.gmzPK == lx1jI.gmzPK;
    }

    public int hashCode() {
        return ((((527 + this.njNibPNp) * 31) + this.vo5p9AUA) * 31) + this.gmzPK;
    }

    public final int oZ7qYn() {
        return this.njNibPNp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int compareTo(Lx1jI other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return dUI84().compareTo(other.dUI84());
    }

    public final int rjljd6i() {
        return this.vo5p9AUA;
    }

    public String toString() {
        String str;
        if (StringsKt.isBlank(this.zYD7SXW6)) {
            str = "";
        } else {
            str = '-' + this.zYD7SXW6;
        }
        return this.njNibPNp + '.' + this.vo5p9AUA + '.' + this.gmzPK + str;
    }

    public final int zPJpxWz() {
        return this.gmzPK;
    }

    public Lx1jI(int i10, int i11, int i12, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = str;
        this.xINpNt2d = LazyKt.lazy(new AAnYcst());
    }
}
