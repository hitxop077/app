package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 extends N1vNRFSd {
    public final Integer eLbhX59K;
    public final MY3jR ivfTYNl;
    public final boolean osx7Pl0E;
    public final Integer zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(Integer num, Integer num2, MY3jR setter, String name, boolean z10) {
        super(Intrinsics.areEqual(num, num2) ? num : null, name, null);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eLbhX59K = num;
        this.zDWsfFRp = num2;
        this.ivfTYNl = setter;
        this.osx7Pl0E = z10;
        if (aXYSYCVY() == null || new IntRange(1, 9).contains(aXYSYCVY().intValue())) {
            return;
        }
        throw new IllegalArgumentException(("Invalid length for field " + eLbhX59K() + ": " + aXYSYCVY()).toString());
    }

    @Override // kotlinx.datetime.internal.format.parser.N1vNRFSd
    public W7Cnq5 eszJ2B0a(Object obj, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.zDWsfFRp != null && input.length() > this.zDWsfFRp.intValue()) {
            return new W7Cnq5.LNd998w(this.zDWsfFRp.intValue());
        }
        if (this.eLbhX59K != null && input.length() < this.eLbhX59K.intValue()) {
            return new W7Cnq5.RFQ3AA8(this.eLbhX59K.intValue());
        }
        Integer intOrNull = StringsKt.toIntOrNull(input);
        if (intOrNull == null) {
            return W7Cnq5.AAnYcst.eszJ2B0a;
        }
        MY3jR mY3jR = this.ivfTYNl;
        boolean z10 = this.osx7Pl0E;
        int iIntValue = intOrNull.intValue();
        if (z10) {
            iIntValue = -iIntValue;
        }
        return XbU7b.aXYSYCVY(mY3jR, obj, Integer.valueOf(iIntValue));
    }
}
