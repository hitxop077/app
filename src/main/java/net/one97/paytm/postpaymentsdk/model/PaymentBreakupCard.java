package net.one97.paytm.postpaymentsdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupCard;", "Landroid/os/Parcelable;", "", "id", "type", "title", Item.KEY_TAG, "", "Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupRow;", "rows", "Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupNote;", "note", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupNote;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "njNibPNp", "Ljava/lang/String;", "getId", "vo5p9AUA", "getType", "gmzPK", "zDWsfFRp", "zYD7SXW6", "eLbhX59K", "xINpNt2d", "Ljava/util/List;", "aXYSYCVY", "()Ljava/util/List;", "fdmP9GD", "Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupNote;", "eszJ2B0a", "()Lnet/one97/paytm/postpaymentsdk/model/PaymentBreakupNote;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentBreakupCard implements Parcelable {
    public static final Parcelable.Creator<PaymentBreakupCard> CREATOR = new MY3jR();
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata and from toString */
    @SerializedName("note")
    private final PaymentBreakupNote note;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata and from toString */
    @SerializedName("title")
    private final String title;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata and from toString */
    @SerializedName("rows")
    private final List<PaymentBreakupRow> rows;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata and from toString */
    @SerializedName(Item.KEY_TAG)
    private final String tag;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupCard[] newArray(int i10) {
            return new PaymentBreakupCard[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final PaymentBreakupCard createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(PaymentBreakupRow.CREATOR.createFromParcel(parcel));
                }
            }
            return new PaymentBreakupCard(string, string2, string3, string4, arrayList, parcel.readInt() != 0 ? PaymentBreakupNote.CREATOR.createFromParcel(parcel) : null);
        }
    }

    public PaymentBreakupCard() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getRows() {
        return this.rows;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentBreakupCard)) {
            return false;
        }
        PaymentBreakupCard paymentBreakupCard = (PaymentBreakupCard) other;
        return Intrinsics.areEqual(this.id, paymentBreakupCard.id) && Intrinsics.areEqual(this.type, paymentBreakupCard.type) && Intrinsics.areEqual(this.title, paymentBreakupCard.title) && Intrinsics.areEqual(this.tag, paymentBreakupCard.tag) && Intrinsics.areEqual(this.rows, paymentBreakupCard.rows) && Intrinsics.areEqual(this.note, paymentBreakupCard.note);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final PaymentBreakupNote getNote() {
        return this.note;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tag;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<PaymentBreakupRow> list = this.rows;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        PaymentBreakupNote paymentBreakupNote = this.note;
        return iHashCode5 + (paymentBreakupNote != null ? paymentBreakupNote.hashCode() : 0);
    }

    public String toString() {
        return "PaymentBreakupCard(id=" + this.id + ", type=" + this.type + ", title=" + this.title + ", tag=" + this.tag + ", rows=" + this.rows + ", note=" + this.note + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeString(this.title);
        dest.writeString(this.tag);
        List<PaymentBreakupRow> list = this.rows;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PaymentBreakupRow> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        PaymentBreakupNote paymentBreakupNote = this.note;
        if (paymentBreakupNote == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            paymentBreakupNote.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public PaymentBreakupCard(String str, String str2, String str3, String str4, List list, PaymentBreakupNote paymentBreakupNote) {
        this.id = str;
        this.type = str2;
        this.title = str3;
        this.tag = str4;
        this.rows = list;
        this.note = paymentBreakupNote;
    }

    public /* synthetic */ PaymentBreakupCard(String str, String str2, String str3, String str4, List list, PaymentBreakupNote paymentBreakupNote, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : paymentBreakupNote);
    }
}
