package dwu4u;

import java.util.Arrays;
import java.util.EnumSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum XR9Xco {
    None(0),
    Enabled(1),
    RequireConfirm(2);

    private static final EnumSet<XR9Xco> ALL;
    public static final MY3jR Companion = new MY3jR(null);
    private final long value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumSet eszJ2B0a(long j10) {
            EnumSet result = EnumSet.noneOf(XR9Xco.class);
            for (XR9Xco xR9Xco : XR9Xco.ALL) {
                if ((xR9Xco.getValue() & j10) != 0) {
                    result.add(xR9Xco);
                }
            }
            Intrinsics.checkNotNullExpressionValue(result, "result");
            return result;
        }

        public MY3jR() {
        }
    }

    static {
        EnumSet<XR9Xco> enumSetAllOf = EnumSet.allOf(XR9Xco.class);
        Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(SmartLoginOption::class.java)");
        ALL = enumSetAllOf;
    }

    XR9Xco(long j10) {
        this.value = j10;
    }

    @JvmStatic
    public static final EnumSet<XR9Xco> parseOptions(long j10) {
        return Companion.eszJ2B0a(j10);
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static XR9Xco[] valuesCustom() {
        XR9Xco[] xR9XcoArrValuesCustom = values();
        return (XR9Xco[]) Arrays.copyOf(xR9XcoArrValuesCustom, xR9XcoArrValuesCustom.length);
    }

    public final long getValue() {
        return this.value;
    }
}
