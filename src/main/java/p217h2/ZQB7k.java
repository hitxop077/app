package p217h2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZQB7k implements IJRDataModel {
    public static final int $stable = 0;
    private final Double splitAmount;
    private final String splitName;

    public ZQB7k() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Double getSplitAmount() {
        return this.splitAmount;
    }

    public final String getSplitName() {
        return this.splitName;
    }

    public ZQB7k(Double d10, String str) {
        this.splitAmount = d10;
        this.splitName = str;
    }

    public /* synthetic */ ZQB7k(Double d10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : str);
    }
}
