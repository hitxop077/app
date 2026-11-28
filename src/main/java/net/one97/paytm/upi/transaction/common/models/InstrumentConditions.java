package net.one97.paytm.upi.transaction.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditions;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "field", "", "value", "op", "meta", "Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditionsMeta;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditionsMeta;)V", "getField", "()Ljava/lang/String;", "getValue", "getOp", "getMeta", "()Lnet/one97/paytm/upi/transaction/common/models/InstrumentConditionsMeta;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstrumentConditions implements Parcelable, IJRDataModel {
    public static final Parcelable.Creator<InstrumentConditions> CREATOR = new MY3jR();
    private final String field;
    private final InstrumentConditionsMeta meta;
    private final String op;
    private final String value;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final InstrumentConditions[] newArray(int i10) {
            return new InstrumentConditions[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final InstrumentConditions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstrumentConditions(parcel.readString(), parcel.readString(), parcel.readString(), InstrumentConditionsMeta.CREATOR.createFromParcel(parcel));
        }
    }

    public InstrumentConditions(String str, String value, String op2, InstrumentConditionsMeta meta) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(op2, "op");
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.field = str;
        this.value = value;
        this.op = op2;
        this.meta = meta;
    }

    public static /* synthetic */ InstrumentConditions copy$default(InstrumentConditions instrumentConditions, String str, String str2, String str3, InstrumentConditionsMeta instrumentConditionsMeta, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = instrumentConditions.field;
        }
        if ((i10 & 2) != 0) {
            str2 = instrumentConditions.value;
        }
        if ((i10 & 4) != 0) {
            str3 = instrumentConditions.op;
        }
        if ((i10 & 8) != 0) {
            instrumentConditionsMeta = instrumentConditions.meta;
        }
        return instrumentConditions.copy(str, str2, str3, instrumentConditionsMeta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOp() {
        return this.op;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final InstrumentConditionsMeta getMeta() {
        return this.meta;
    }

    public final InstrumentConditions copy(String field, String value, String op2, InstrumentConditionsMeta meta) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(op2, "op");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new InstrumentConditions(field, value, op2, meta);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstrumentConditions)) {
            return false;
        }
        InstrumentConditions instrumentConditions = (InstrumentConditions) other;
        return Intrinsics.areEqual(this.field, instrumentConditions.field) && Intrinsics.areEqual(this.value, instrumentConditions.value) && Intrinsics.areEqual(this.op, instrumentConditions.op) && Intrinsics.areEqual(this.meta, instrumentConditions.meta);
    }

    public final String getField() {
        return this.field;
    }

    public final InstrumentConditionsMeta getMeta() {
        return this.meta;
    }

    public final String getOp() {
        return this.op;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.field;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode()) * 31) + this.op.hashCode()) * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "InstrumentConditions(field=" + this.field + ", value=" + this.value + ", op=" + this.op + ", meta=" + this.meta + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.field);
        dest.writeString(this.value);
        dest.writeString(this.op);
        this.meta.writeToParcel(dest, flags);
    }
}
