package Gf;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements IJRDataModel {
    public static final int $stable = 8;
    private final List<MY3jR> ctas;
    private final String subTitle;
    private final String title;

    public AAnYcst(String title, String subTitle, List<MY3jR> ctas) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(ctas, "ctas");
        this.title = title;
        this.subTitle = subTitle;
        this.ctas = ctas;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aAnYcst.title;
        }
        if ((i10 & 2) != 0) {
            str2 = aAnYcst.subTitle;
        }
        if ((i10 & 4) != 0) {
            list = aAnYcst.ctas;
        }
        return aAnYcst.copy(str, str2, list);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subTitle;
    }

    public final List<MY3jR> component3() {
        return this.ctas;
    }

    public final AAnYcst copy(String title, String subTitle, List<MY3jR> ctas) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(ctas, "ctas");
        return new AAnYcst(title, subTitle, ctas);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.title, aAnYcst.title) && Intrinsics.areEqual(this.subTitle, aAnYcst.subTitle) && Intrinsics.areEqual(this.ctas, aAnYcst.ctas);
    }

    public final List<MY3jR> getCtas() {
        return this.ctas;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.ctas.hashCode();
    }

    public String toString() {
        return "ErrorConfig(title=" + this.title + ", subTitle=" + this.subTitle + ", ctas=" + this.ctas + ")";
    }
}
