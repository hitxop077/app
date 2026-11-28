package p739yb;

import Bb.XbU7b;
import Cb.AAnYcst;
import Cb.RFQ3AA8;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {
    public static final VI3TfJlk aXYSYCVY(AAnYcst aAnYcst, XbU7b encoder, Object value) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        VI3TfJlk vI3TfJlkIvfTYNl = aAnYcst.ivfTYNl(encoder, value);
        if (vI3TfJlkIvfTYNl != null) {
            return vI3TfJlkIvfTYNl;
        }
        RFQ3AA8.aXYSYCVY(Reflection.getOrCreateKotlinClass(value.getClass()), aAnYcst.osx7Pl0E());
        throw new KotlinNothingValueException();
    }

    public static final MY3jR eszJ2B0a(AAnYcst aAnYcst, Bb.RFQ3AA8 decoder, String str) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        MY3jR mY3jRZDWsfFRp = aAnYcst.zDWsfFRp(decoder, str);
        if (mY3jRZDWsfFRp != null) {
            return mY3jRZDWsfFRp;
        }
        RFQ3AA8.eszJ2B0a(str, aAnYcst.osx7Pl0E());
        throw new KotlinNothingValueException();
    }
}
