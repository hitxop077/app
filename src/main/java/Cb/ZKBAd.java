package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd extends KpPYc30 {
    public final boolean uTIfLNK0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZKBAd(String name, GMtmhHQ generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.uTIfLNK0 = true;
    }

    @Override // Cb.KpPYc30
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        Ab.XbU7b xbU7b = (Ab.XbU7b) obj;
        if (!Intrinsics.areEqual(oZ7qYn(), xbU7b.oZ7qYn())) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        if (!zKBAd.isInline() || !Arrays.equals(rtsRj(), zKBAd.rtsRj()) || ivfTYNl() != xbU7b.ivfTYNl()) {
            return false;
        }
        int iIvfTYNl = ivfTYNl();
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            if (!Intrinsics.areEqual(zDWsfFRp(i10).oZ7qYn(), xbU7b.zDWsfFRp(i10).oZ7qYn()) || !Intrinsics.areEqual(zDWsfFRp(i10).getKind(), xbU7b.zDWsfFRp(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // Cb.KpPYc30
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // Ab.XbU7b
    public boolean isInline() {
        return this.uTIfLNK0;
    }
}
