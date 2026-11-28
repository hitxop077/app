package arrjw;

import Ab.XbU7b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p739yb.VI3TfJlk;
import u7rjw8k1.ROakya;
import u7rjw8k1.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends Bb.AAnYcst {
    public final Map aXYSYCVY;
    public final Eb.AAnYcst eLbhX59K;
    public final p739yb.AAnYcst eszJ2B0a;
    public int ivfTYNl;
    public final Map zDWsfFRp;

    public AAnYcst(p739yb.AAnYcst serializer, Map typeMap) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(typeMap, "typeMap");
        this.eszJ2B0a = serializer;
        this.aXYSYCVY = typeMap;
        this.eLbhX59K = Eb.RFQ3AA8.eszJ2B0a();
        this.zDWsfFRp = new LinkedHashMap();
        this.ivfTYNl = -1;
    }

    @Override // Bb.AAnYcst
    public boolean ceTXybVl(XbU7b descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.ivfTYNl = i10;
        return true;
    }

    @Override // Bb.AAnYcst
    public void d3penA(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        myMyVU(value);
    }

    @Override // Bb.XbU7b
    public Eb.AAnYcst eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final Map f4bPf(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super.q1ORKN(this.eszJ2B0a, value);
        return MapsKt.toMap(this.zDWsfFRp);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public void mK94T() {
        myMyVU(null);
    }

    public final void myMyVU(Object obj) {
        String strOsx7Pl0E = this.eszJ2B0a.getDescriptor().osx7Pl0E(this.ivfTYNl);
        ROakya rOakya = (ROakya) this.aXYSYCVY.get(strOsx7Pl0E);
        if (rOakya != null) {
            this.zDWsfFRp.put(strOsx7Pl0E, rOakya instanceof W7Cnq5 ? ((W7Cnq5) rOakya).q1ORKN(obj) : CollectionsKt.listOf(rOakya.rjljd6i(obj)));
            return;
        }
        throw new IllegalStateException(("Cannot find NavType for argument " + strOsx7Pl0E + ". Please provide NavType through typeMap.").toString());
    }

    @Override // Bb.XbU7b
    public void q1ORKN(VI3TfJlk serializer, Object obj) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        myMyVU(obj);
    }

    @Override // Bb.AAnYcst, Bb.XbU7b
    public Bb.XbU7b sMxPLer(XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (LNd998w.osx7Pl0E(descriptor)) {
            this.ivfTYNl = 0;
        }
        return super.sMxPLer(descriptor);
    }
}
