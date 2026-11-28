package D4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 implements IJRDataModel {
    public static final int $stable = 0;
    private final String amount;
    private final String bankName;
    private final String name;
    private final String uid;

    public W7Cnq5() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ W7Cnq5 copy$default(W7Cnq5 w7Cnq5, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = w7Cnq5.name;
        }
        if ((i10 & 2) != 0) {
            str2 = w7Cnq5.amount;
        }
        if ((i10 & 4) != 0) {
            str3 = w7Cnq5.bankName;
        }
        if ((i10 & 8) != 0) {
            str4 = w7Cnq5.uid;
        }
        return w7Cnq5.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.amount;
    }

    public final String component3() {
        return this.bankName;
    }

    public final String component4() {
        return this.uid;
    }

    public final W7Cnq5 copy(String name, String amount, String bankName, String uid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new W7Cnq5(name, amount, bankName, uid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.name, w7Cnq5.name) && Intrinsics.areEqual(this.amount, w7Cnq5.amount) && Intrinsics.areEqual(this.bankName, w7Cnq5.bankName) && Intrinsics.areEqual(this.uid, w7Cnq5.uid);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.amount.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.uid.hashCode();
    }

    public String toString() {
        return "ReceiveMoneyData(name=" + this.name + ", amount=" + this.amount + ", bankName=" + this.bankName + ", uid=" + this.uid + ")";
    }

    public W7Cnq5(String name, String amount, String bankName, String uid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.name = name;
        this.amount = amount;
        this.bankName = bankName;
        this.uid = uid;
    }

    public /* synthetic */ W7Cnq5(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "-1" : str4);
    }
}
