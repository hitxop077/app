package p753yq;

import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;
import p782zq.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends AAnYcst {
    public String dUI84;
    public String ivfTYNl;
    public String oZ7qYn;
    public String osx7Pl0E;
    public Map rjljd6i;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        str3 = (i10 & 4) != 0 ? null : str3;
        str4 = (i10 & 8) != 0 ? null : str4;
        if ((i10 & 16) != 0) {
            map = Collections.EMPTY_MAP;
            Intrinsics.checkNotNullExpressionValue(map, "emptyMap()");
        }
        this(str, str2, str3, str4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i);
    }

    public int hashCode() {
        String str = this.ivfTYNl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.oZ7qYn;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.rjljd6i.hashCode();
    }

    public final void jAM6dcNA(String str) {
        this.osx7Pl0E = str;
    }

    public final void mTWLV(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.rjljd6i = map;
    }

    public final String q1ORKN() {
        return this.ivfTYNl;
    }

    public final Map qLLw0g() {
        return this.rjljd6i;
    }

    public final void rJCQt16(String str) {
        this.ivfTYNl = str;
    }

    public final String rjljd6i() {
        return this.oZ7qYn;
    }

    public String toString() {
        return super.toString() + SFMiYa.COLON + dUI84();
    }

    public final String uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public final void uYRSwDm(String str) {
        this.oZ7qYn = str;
    }

    public final void yxejkub(String str) {
        this.dUI84 = str;
    }

    public final String zPJpxWz() {
        return this.dUI84;
    }

    public MY3jR(String str, String str2, String str3, String str4, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
        this.oZ7qYn = str4;
        this.rjljd6i = extra;
    }
}
