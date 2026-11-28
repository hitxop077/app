package Db;

import Cb.EY5bX;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.VX4rr;
import kotlinx.serialization.json.internal.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {
    public static final Ab.XbU7b eszJ2B0a = EY5bX.eszJ2B0a("kotlinx.serialization.json.JsonUnquotedLiteral", p768zb.MY3jR.jdF33N(StringCompanionObject.INSTANCE));

    public static final JsonPrimitive aXYSYCVY(Number number) {
        return number == null ? JsonNull.INSTANCE : new XR9Xco(number, false, null, 4, null);
    }

    public static final String dUI84(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        if (jsonPrimitive instanceof JsonNull) {
            return null;
        }
        return jsonPrimitive.dUI84();
    }

    public static final JsonPrimitive eLbhX59K(String str) {
        return str == null ? JsonNull.INSTANCE : new XR9Xco(str, true, null, 4, null);
    }

    public static final JsonPrimitive eszJ2B0a(Boolean bool) {
        return bool == null ? JsonNull.INSTANCE : new XR9Xco(bool, false, null, 4, null);
    }

    public static final boolean ivfTYNl(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        Boolean boolZDWsfFRp = VX4rr.zDWsfFRp(jsonPrimitive.dUI84());
        if (boolZDWsfFRp != null) {
            return boolZDWsfFRp.booleanValue();
        }
        throw new IllegalStateException(jsonPrimitive + " does not represent a Boolean");
    }

    public static final long jAM6dcNA(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            return oyaOvpOs(jsonPrimitive);
        } catch (kotlinx.serialization.json.internal.LksRT6 e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final JsonPrimitive mTWLV(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        zDWsfFRp(jsonElement, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final double oZ7qYn(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return Double.parseDouble(jsonPrimitive.dUI84());
    }

    public static final Boolean osx7Pl0E(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return VX4rr.zDWsfFRp(jsonPrimitive.dUI84());
    }

    public static final long oyaOvpOs(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return new ZTkvew3(jsonPrimitive.dUI84()).mTWLV();
    }

    public static final int q1ORKN(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            long jOyaOvpOs = oyaOvpOs(jsonPrimitive);
            if (-2147483648L <= jOyaOvpOs && jOyaOvpOs <= 2147483647L) {
                return (int) jOyaOvpOs;
            }
            throw new NumberFormatException(jsonPrimitive.dUI84() + " is not an Int");
        } catch (kotlinx.serialization.json.internal.LksRT6 e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final Float qLLw0g(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return StringsKt.toFloatOrNull(jsonPrimitive.dUI84());
    }

    public static final Ab.XbU7b rJCQt16() {
        return eszJ2B0a;
    }

    public static final Double rjljd6i(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return StringsKt.toDoubleOrNull(jsonPrimitive.dUI84());
    }

    public static final Long rtsRj(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            return Long.valueOf(oyaOvpOs(jsonPrimitive));
        } catch (kotlinx.serialization.json.internal.LksRT6 unused) {
            return null;
        }
    }

    public static final Integer uTIfLNK0(JsonPrimitive jsonPrimitive) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        try {
            lValueOf = Long.valueOf(oyaOvpOs(jsonPrimitive));
        } catch (kotlinx.serialization.json.internal.LksRT6 unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final JsonArray uYRSwDm(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (jsonArray != null) {
            return jsonArray;
        }
        zDWsfFRp(jsonElement, "JsonArray");
        throw new KotlinNothingValueException();
    }

    public static final JsonObject yxejkub(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject != null) {
            return jsonObject;
        }
        zDWsfFRp(jsonElement, "JsonObject");
        throw new KotlinNothingValueException();
    }

    public static final Void zDWsfFRp(JsonElement jsonElement, String str) {
        throw new IllegalArgumentException("Element " + Reflection.getOrCreateKotlinClass(jsonElement.getClass()) + " is not a " + str);
    }

    public static final float zPJpxWz(JsonPrimitive jsonPrimitive) {
        Intrinsics.checkNotNullParameter(jsonPrimitive, "<this>");
        return Float.parseFloat(jsonPrimitive.dUI84());
    }
}
