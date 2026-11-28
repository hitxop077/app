package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc implements Bv3FS {
    public final List aXYSYCVY;
    public final String eLbhX59K;
    public final PGzD6265 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public AAnYcst(Object obj) {
            super(1, obj, NUIvmoc.class, "getStringValue", "getStringValue(Ljava/lang/Object;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(Object obj) {
            return ((NUIvmoc) this.receiver).oZ7qYn(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements kotlinx.datetime.internal.format.parser.MY3jR {
        public MY3jR() {
        }

        @Override // kotlinx.datetime.internal.format.parser.MY3jR
        public String getName() {
            return NUIvmoc.this.eLbhX59K;
        }

        @Override // kotlinx.datetime.internal.format.parser.MY3jR
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public String eLbhX59K(Object obj, String newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            Integer num = (Integer) NUIvmoc.this.dUI84().aXYSYCVY().eLbhX59K(obj, Integer.valueOf(NUIvmoc.this.aXYSYCVY.indexOf(newValue) + NUIvmoc.this.dUI84().dUI84()));
            if (num == null) {
                return null;
            }
            NUIvmoc nUIvmoc = NUIvmoc.this;
            return (String) nUIvmoc.aXYSYCVY.get(num.intValue() - nUIvmoc.dUI84().dUI84());
        }
    }

    public NUIvmoc(PGzD6265 field, List values, String name) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = field;
        this.aXYSYCVY = values;
        this.eLbhX59K = name;
        if (values.size() == (field.osx7Pl0E() - field.dUI84()) + 1) {
            return;
        }
        throw new IllegalArgumentException(("The number of values (" + values.size() + ") in " + values + " does not match the range of the field (" + ((field.osx7Pl0E() - field.dUI84()) + 1) + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return new kotlinx.datetime.internal.format.parser.Gyx10a(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.AXWzg4r(this.aXYSYCVY, new MY3jR(), "one of " + this.aXYSYCVY + " for " + this.eLbhX59K)), CollectionsKt.emptyList());
    }

    public final PGzD6265 dUI84() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public /* bridge */ /* synthetic */ SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public p530rb.N1vNRFSd eszJ2B0a() {
        return new p530rb.HicDZW(new AAnYcst(this));
    }

    public final String oZ7qYn(Object obj) {
        int iIntValue = ((Number) this.eszJ2B0a.aXYSYCVY().aXYSYCVY(obj)).intValue();
        String str = (String) CollectionsKt.getOrNull(this.aXYSYCVY, iIntValue - this.eszJ2B0a.dUI84());
        if (str != null) {
            return str;
        }
        return "The value " + iIntValue + " of " + this.eszJ2B0a.getName() + " does not have a corresponding string representation";
    }
}
