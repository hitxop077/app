package Hg;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class HicDZW extends IJRPaytmDataModel {
    public static final int $stable = 8;
    private String name;
    private String vpa;

    public HicDZW() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ HicDZW copy$default(HicDZW hicDZW, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hicDZW.name;
        }
        if ((i10 & 2) != 0) {
            str2 = hicDZW.vpa;
        }
        return hicDZW.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.vpa;
    }

    public final HicDZW copy(String str, String str2) {
        return new HicDZW(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.name, hicDZW.name) && Intrinsics.areEqual(this.vpa, hicDZW.vpa);
    }

    public final String getName() {
        return this.name;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vpa;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public String toString() {
        return "FirstPartyInfo(name=" + this.name + ", vpa=" + this.vpa + ")";
    }

    public HicDZW(String str, String str2) {
        this.name = str;
        this.vpa = str2;
    }

    public /* synthetic */ HicDZW(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
