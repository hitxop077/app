package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u000f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", SDKConstants.UPI_SUBHEADER_TYPE_WARNING, "UNKNOWN", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PaymentBreakupTone implements Parcelable {
    SUCCESS,
    WARNING,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PaymentBreakupTone> CREATOR = new Parcelable.Creator<PaymentBreakupTone>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PaymentBreakupTone.Creator
        @Override // android.os.Parcelable.Creator
        public final PaymentBreakupTone createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PaymentBreakupTone.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentBreakupTone[] newArray(int i10) {
            return new PaymentBreakupTone[i10];
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone$Companion;", "", "<init>", "()V", "from", "Lnet/one97/paytm/postpaymentsdk/model/enum/PaymentBreakupTone;", "raw", "", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PaymentBreakupTone from(String raw) {
            PaymentBreakupTone paymentBreakupTone = null;
            if (raw != null && !StringsKt.isBlank(raw)) {
                for (PaymentBreakupTone paymentBreakupTone2 : PaymentBreakupTone.getEntries()) {
                    if (StringsKt.equals(paymentBreakupTone2.name(), StringsKt.trim((CharSequence) raw).toString(), true)) {
                        paymentBreakupTone = paymentBreakupTone2;
                        break;
                    }
                }
                paymentBreakupTone = paymentBreakupTone;
                if (paymentBreakupTone == null) {
                    return PaymentBreakupTone.UNKNOWN;
                }
            }
            return paymentBreakupTone;
        }

        private Companion() {
        }
    }

    public static EnumEntries<PaymentBreakupTone> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}
