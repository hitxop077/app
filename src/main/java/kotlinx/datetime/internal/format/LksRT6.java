package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 implements O5Z56VT6 {
    public final boolean aXYSYCVY;
    public final Set eLbhX59K;
    public final U080F eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(obj, ((Boolean) obj2).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Object obj, boolean z10) {
            for (VVpVRy vVpVRy : LksRT6.this.eLbhX59K) {
                vVpVRy.eszJ2B0a().eLbhX59K(obj, Boolean.valueOf(z10 != Intrinsics.areEqual(vVpVRy.eszJ2B0a().eszJ2B0a(obj), Boolean.TRUE)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR() {
            super(1, Intrinsics.Kotlin.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(LksRT6.ivfTYNl(LksRT6.this, obj));
        }
    }

    public LksRT6(U080F format, boolean z10) {
        Intrinsics.checkNotNullParameter(format, "format");
        this.eszJ2B0a = format;
        this.aXYSYCVY = z10;
        List listAXYSYCVY = VI3TfJlk.aXYSYCVY(format);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listAXYSYCVY.iterator();
        while (it2.hasNext()) {
            VVpVRy vVpVRyELbhX59K = ((Bv3FS) it2.next()).eLbhX59K().eLbhX59K();
            if (vVpVRyELbhX59K != null) {
                arrayList.add(vVpVRyELbhX59K);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        this.eLbhX59K = set;
        if (set.isEmpty()) {
            throw new IllegalArgumentException("Signed format must contain at least one field with a sign");
        }
    }

    public static final boolean ivfTYNl(LksRT6 lksRT6, Object obj) {
        boolean z10 = false;
        for (VVpVRy vVpVRy : lksRT6.eLbhX59K) {
            if (Intrinsics.areEqual(vVpVRy.eszJ2B0a().eszJ2B0a(obj), Boolean.TRUE)) {
                z10 = true;
            } else if (!vVpVRy.aXYSYCVY(obj)) {
                return false;
            }
        }
        return z10;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return kotlinx.datetime.internal.format.parser.SFMiYa.aXYSYCVY(CollectionsKt.listOf((Object[]) new kotlinx.datetime.internal.format.parser.Gyx10a[]{new kotlinx.datetime.internal.format.parser.Gyx10a(CollectionsKt.listOf(new kotlinx.datetime.internal.format.parser.O5Z56VT6(new AAnYcst(), this.aXYSYCVY, "sign for " + this.eLbhX59K)), CollectionsKt.emptyList()), this.eszJ2B0a.aXYSYCVY()}));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lksRT6.eszJ2B0a) && this.aXYSYCVY == lksRT6.aXYSYCVY;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        return new p530rb.XbU7b(this.eszJ2B0a.eszJ2B0a(), new MY3jR(), this.aXYSYCVY);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public final U080F osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "SignedFormatStructure(" + this.eszJ2B0a + ')';
    }
}
