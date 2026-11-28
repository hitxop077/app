package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends N1vNRFSd {
    public final Integer eLbhX59K;
    public final MY3jR ivfTYNl;
    public final Integer zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(Integer num, Integer num2, MY3jR setter, String name) {
        super(Intrinsics.areEqual(num, num2) ? num : null, name, null);
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eLbhX59K = num;
        this.zDWsfFRp = num2;
        this.ivfTYNl = setter;
        if (num == null || new IntRange(1, 9).contains(num.intValue())) {
            return;
        }
        throw new IllegalArgumentException(("Invalid length for field " + eLbhX59K() + ": " + aXYSYCVY()).toString());
    }

    @Override // kotlinx.datetime.internal.format.parser.N1vNRFSd
    public W7Cnq5 eszJ2B0a(Object obj, String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.eLbhX59K != null && input.length() < this.eLbhX59K.intValue()) {
            return new W7Cnq5.RFQ3AA8(this.eLbhX59K.intValue());
        }
        if (this.zDWsfFRp != null && input.length() > this.zDWsfFRp.intValue()) {
            return new W7Cnq5.LNd998w(this.zDWsfFRp.intValue());
        }
        Integer intOrNull = StringsKt.toIntOrNull(input);
        return intOrNull == null ? new W7Cnq5.LNd998w(9) : XbU7b.aXYSYCVY(this.ivfTYNl, obj, new p500qb.MY3jR(intOrNull.intValue(), input.length()));
    }
}
