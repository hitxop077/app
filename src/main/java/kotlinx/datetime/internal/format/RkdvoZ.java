package kotlinx.datetime.internal.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RkdvoZ implements Bv3FS {
    public final Integer aXYSYCVY;
    public final Integer eLbhX59K;
    public final SFMiYa eszJ2B0a;
    public final Integer ivfTYNl;
    public final Integer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, AAnYcst.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(Object obj) {
            return (Integer) ((AAnYcst) this.receiver).aXYSYCVY(obj);
        }
    }

    public RkdvoZ(SFMiYa field, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.eszJ2B0a = field;
        this.aXYSYCVY = num;
        this.eLbhX59K = num2;
        this.zDWsfFRp = num3;
        this.ivfTYNl = num4;
        if (num != null && num.intValue() < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + num + ") is negative").toString());
        }
        if (num2 == null || num == null || num2.intValue() >= num.intValue()) {
            return;
        }
        throw new IllegalArgumentException(("The maximum number of digits (" + num2 + ") is less than the minimum number of digits (" + num + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return kotlinx.datetime.internal.format.parser.VI3TfJlk.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.getName(), this.ivfTYNl);
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public final SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public p530rb.N1vNRFSd eszJ2B0a() {
        MY3jR mY3jR = new MY3jR(this.eszJ2B0a.aXYSYCVY());
        Integer num = this.aXYSYCVY;
        p530rb.W7Cnq5 w7Cnq5 = new p530rb.W7Cnq5(mY3jR, num != null ? num.intValue() : 0, this.ivfTYNl);
        Integer num2 = this.zDWsfFRp;
        return num2 != null ? new p530rb.GU39Hcg(w7Cnq5, num2.intValue()) : w7Cnq5;
    }
}
