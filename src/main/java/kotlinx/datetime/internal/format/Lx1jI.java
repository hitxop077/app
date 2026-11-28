package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI implements Bv3FS {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final SFMiYa eszJ2B0a;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, AAnYcst.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final p500qb.MY3jR invoke(Object obj) {
            return (p500qb.MY3jR) ((AAnYcst) this.receiver).aXYSYCVY(obj);
        }
    }

    public Lx1jI(SFMiYa field, int i10, int i11, List zerosToAdd) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        this.eszJ2B0a = field;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = zerosToAdd;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return new kotlinx.datetime.internal.format.parser.Gyx10a(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.GU39Hcg(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.LNd998w(Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.eLbhX59K), this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.getName())))), CollectionsKt.emptyList());
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public final SFMiYa eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.Bv3FS
    public p530rb.N1vNRFSd eszJ2B0a() {
        return new p530rb.LNd998w(new MY3jR(this.eszJ2B0a.aXYSYCVY()), this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
    }
}
