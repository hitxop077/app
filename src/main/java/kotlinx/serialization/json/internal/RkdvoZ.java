package kotlinx.serialization.json.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RkdvoZ {
    public boolean aXYSYCVY;
    public final Cb.Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public MY3jR(Object obj) {
            super(2, obj, RkdvoZ.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean invoke(Ab.XbU7b p10, int i10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return Boolean.valueOf(((RkdvoZ) this.receiver).ivfTYNl(p10, i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((Ab.XbU7b) obj, ((Number) obj2).intValue());
        }
    }

    public RkdvoZ(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.eszJ2B0a = new Cb.Jg4Z0Io9(descriptor, new MY3jR(this));
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(int i10) {
        this.eszJ2B0a.eszJ2B0a(i10);
    }

    public final boolean ivfTYNl(Ab.XbU7b xbU7b, int i10) {
        boolean z10 = !xbU7b.rjljd6i(i10) && xbU7b.zDWsfFRp(i10).aXYSYCVY();
        this.aXYSYCVY = z10;
        return z10;
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }
}
