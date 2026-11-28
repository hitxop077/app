package kotlinx.serialization.json.internal;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final IMpOqqn aXYSYCVY(Number value, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(output, "output");
        return new IMpOqqn("Unexpected special floating-point value " + value + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) zPJpxWz(output, 0, 1, null)));
    }

    public static final Void dUI84(MY3jR mY3jR, String entity) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        mY3jR.eImdmIyv("Trailing comma before the end of JSON " + entity, mY3jR.eszJ2B0a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw new KotlinNothingValueException();
    }

    public static final IMpOqqn eLbhX59K(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return new IMpOqqn(q1ORKN(value, key, output));
    }

    public static final LksRT6 eszJ2B0a(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return ivfTYNl(-1, q1ORKN(value, key, output));
    }

    public static final LksRT6 ivfTYNl(int i10, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new LksRT6(message);
    }

    public static /* synthetic */ Void oZ7qYn(MY3jR mY3jR, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = p497q7.SFMiYa.PARAM_TYPE_OBJECT;
        }
        return dUI84(mY3jR, str);
    }

    public static final LksRT6 osx7Pl0E(int i10, String message, CharSequence input) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(input, "input");
        return ivfTYNl(i10, message + "\nJSON input: " + ((Object) rjljd6i(input, i10)));
    }

    public static final Void qLLw0g(MY3jR mY3jR, Number result) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        MY3jR.mK94T(mY3jR, "Unexpected special floating-point value " + result + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }

    public static final CharSequence rjljd6i(CharSequence charSequence, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                return (i11 <= 0 ? "" : ".....") + charSequence.subSequence(RangesKt.coerceAtLeast(i11, 0), RangesKt.coerceAtMost(i12, charSequence.length())).toString() + (i12 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final IMpOqqn zDWsfFRp(Ab.XbU7b keyDescriptor) {
        Intrinsics.checkNotNullParameter(keyDescriptor, "keyDescriptor");
        return new IMpOqqn("Value of type '" + keyDescriptor.oZ7qYn() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static /* synthetic */ CharSequence zPJpxWz(CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        return rjljd6i(charSequence, i10);
    }

    public static final String q1ORKN(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + fhlIYZ.dKmGoorG + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) zPJpxWz(str2, 0, 1, null));
    }
}
