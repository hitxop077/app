package p402n2;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;
    private final List<AAnYcst> metaData;

    public MY3jR() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final List<AAnYcst> getMetaData() {
        return this.metaData;
    }

    public MY3jR(List<AAnYcst> list) {
        this.metaData = list;
    }

    public /* synthetic */ MY3jR(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list);
    }
}
