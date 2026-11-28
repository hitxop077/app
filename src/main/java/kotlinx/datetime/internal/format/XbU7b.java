package kotlinx.datetime.internal.format;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends GU39Hcg {
    public final p530rb.N1vNRFSd aXYSYCVY;
    public final kotlinx.datetime.internal.format.parser.Gyx10a eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(List formats) {
        super(formats);
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.aXYSYCVY = super.eszJ2B0a();
        this.eLbhX59K = super.aXYSYCVY();
    }

    @Override // kotlinx.datetime.internal.format.GU39Hcg, kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // kotlinx.datetime.internal.format.GU39Hcg, kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
