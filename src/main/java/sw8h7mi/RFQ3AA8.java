package sw8h7mi;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final boolean aXYSYCVY(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.containsKey(key);
    }

    public static final boolean bsO5Vo(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final int c1pvtY(Bundle bundle) {
        return bundle.size();
    }

    public static final Boolean dUI84(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return Boolean.valueOf(z10);
        }
        return null;
    }

    public static final Map eImdmIyv(Bundle bundle) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.checkNotNull(str);
            mapCreateMapBuilder.put(str, bundle.get(str));
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public static final boolean eLbhX59K(Bundle bundle, Bundle other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return XbU7b.eLbhX59K(bundle, other);
    }

    public static Bundle eszJ2B0a(Bundle source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source;
    }

    public static final boolean ivfTYNl(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return z10;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final String jAM6dcNA(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final List mTWLV(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return uYRSwDm(bundle, key, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    public static final List n84TFkA9(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.getStringArrayList(key);
    }

    public static final float oZ7qYn(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        float f10 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f10 != Float.MIN_VALUE || bundle.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f10;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final boolean[] osx7Pl0E(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final List oyaOvpOs(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(key);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final long q1ORKN(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 != Long.MIN_VALUE || bundle.getLong(key, LongCompanionObject.MAX_VALUE) != LongCompanionObject.MAX_VALUE) {
            return j10;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final int[] qLLw0g(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final Bundle rJCQt16(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.getBundle(key);
    }

    public static final float[] rjljd6i(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final String[] rtsRj(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final boolean sMxPLer(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return aXYSYCVY(bundle, key) && bundle.get(key) == null;
    }

    public static final long[] uTIfLNK0(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final List uYRSwDm(Bundle bundle, String key, KClass parcelableClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parcelableClass, "parcelableClass");
        ArrayList arrayListAXYSYCVY = p4g65ppv.RFQ3AA8.aXYSYCVY(bundle, key, JvmClassMappingKt.getJavaClass(parcelableClass));
        if (arrayListAXYSYCVY != null) {
            return arrayListAXYSYCVY;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final Bundle yxejkub(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }

    public static final int zDWsfFRp(Bundle bundle) {
        return XbU7b.zDWsfFRp(bundle);
    }

    public static final int zPJpxWz(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 != Integer.MIN_VALUE || bundle.getInt(key, IntCompanionObject.MAX_VALUE) != Integer.MAX_VALUE) {
            return i10;
        }
        LNd998w.eszJ2B0a(key);
        throw new KotlinNothingValueException();
    }
}
