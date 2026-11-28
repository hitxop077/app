package net.one97.paytm.postpaymentsdk.model.p002enum;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u000f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "UPI_MANDATE", "CC_EMI", "UNKNOWN", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PPSTransactionType implements Parcelable {
    UPI_MANDATE,
    CC_EMI,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PPSTransactionType> CREATOR = new Parcelable.Creator<PPSTransactionType>() { // from class: net.one97.paytm.postpaymentsdk.model.enum.PPSTransactionType.Creator
        @Override // android.os.Parcelable.Creator
        public final PPSTransactionType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return PPSTransactionType.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PPSTransactionType[] newArray(int i10) {
            return new PPSTransactionType[i10];
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType$Companion;", "", "<init>", "()V", "resolve", "Lnet/one97/paytm/postpaymentsdk/model/enum/PPSTransactionType;", "raw", "", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PPSTransactionType resolve(String raw) {
            PPSTransactionType next;
            if (raw == null || StringsKt.isBlank(raw)) {
                return PPSTransactionType.UNKNOWN;
            }
            Iterator<PPSTransactionType> it2 = PPSTransactionType.getEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.equals(next.name(), StringsKt.trim((CharSequence) raw).toString(), true));
            PPSTransactionType pPSTransactionType = next;
            return pPSTransactionType == null ? PPSTransactionType.UNKNOWN : pPSTransactionType;
        }

        private Companion() {
        }
    }

    public static EnumEntries<PPSTransactionType> getEntries() {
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
