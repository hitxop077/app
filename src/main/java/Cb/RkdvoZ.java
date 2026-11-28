package Cb;

import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RkdvoZ implements p739yb.AAnYcst {
    public Ab.XbU7b aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Enum[] eszJ2B0a;

    public RkdvoZ(final String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.eszJ2B0a = values;
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: Cb.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RkdvoZ.zDWsfFRp(this.njNibPNp, serialName);
            }
        });
    }

    public static final Ab.XbU7b zDWsfFRp(RkdvoZ rkdvoZ, String str) {
        Ab.XbU7b xbU7b = rkdvoZ.aXYSYCVY;
        return xbU7b == null ? rkdvoZ.eLbhX59K(str) : xbU7b;
    }

    public final Ab.XbU7b eLbhX59K(String str) {
        H8UuVVi h8UuVVi = new H8UuVVi(str, this.eszJ2B0a.length);
        for (Enum r10 : this.eszJ2B0a) {
            KpPYc30.yxejkub(h8UuVVi, r10.name(), false, 2, null);
        }
        return h8UuVVi;
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return (Ab.XbU7b) this.eLbhX59K.getValue();
    }

    @Override // p739yb.MY3jR
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public Enum deserialize(Bb.N1vNRFSd decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iZ3luKc = decoder.z3luKc(getDescriptor());
        if (iZ3luKc >= 0) {
            Enum[] enumArr = this.eszJ2B0a;
            if (iZ3luKc < enumArr.length) {
                return enumArr[iZ3luKc];
            }
        }
        throw new p739yb.U080F(iZ3luKc + " is not among valid " + getDescriptor().oZ7qYn() + " enum values, values size is " + this.eszJ2B0a.length);
    }

    @Override // p739yb.VI3TfJlk
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public void serialize(Bb.XbU7b encoder, Enum value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        int iIndexOf = ArraysKt.indexOf(this.eszJ2B0a, value);
        if (iIndexOf != -1) {
            encoder.ivfTYNl(getDescriptor(), iIndexOf);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().oZ7qYn());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        throw new p739yb.U080F(sb2.toString());
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().oZ7qYn() + Typography.greater;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RkdvoZ(String serialName, Enum[] values, Ab.XbU7b descriptor) {
        this(serialName, values);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.aXYSYCVY = descriptor;
    }
}
