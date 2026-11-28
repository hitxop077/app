package kotlinx.datetime.internal.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I implements Bv3FS {
    public final int aXYSYCVY;
    public final Integer eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final int zDWsfFRp;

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

    public AliKj1I(PGzD6265 field, int i10, Integer num) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.eszJ2B0a = field;
        this.aXYSYCVY = i10;
        this.eLbhX59K = num;
        int iIvfTYNl = field.ivfTYNl();
        this.zDWsfFRp = iIvfTYNl;
        if (i10 < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i10 + ") is negative").toString());
        }
        if (iIvfTYNl < i10) {
            throw new IllegalArgumentException(("The maximum number of digits (" + iIvfTYNl + ") is less than the minimum number of digits (" + i10 + ')').toString());
        }
        if (num == null || num.intValue() > i10) {
            return;
        }
        throw new IllegalArgumentException(("The space padding (" + num + ") should be more than the minimum number of digits (" + i10 + ')').toString());
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return kotlinx.datetime.internal.format.parser.VI3TfJlk.ivfTYNl(Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.zDWsfFRp), this.eLbhX59K, this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.getName(), false, 32, null);
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public /* bridge */ /* synthetic */ SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public p530rb.N1vNRFSd eszJ2B0a() {
        p530rb.JQAVH jqavh = new p530rb.JQAVH(new MY3jR(this.eszJ2B0a.aXYSYCVY()), this.aXYSYCVY);
        Integer num = this.eLbhX59K;
        return num != null ? new p530rb.GU39Hcg(jqavh, num.intValue()) : jqavh;
    }
}
