package net.one97.paytm.nativesdk.orflow.promo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u001b\u0012\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u000fHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R(\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0007¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoList;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/os/Parcelable;", "codes", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoListItem;", "<init>", "(Ljava/util/List;)V", "source", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getCodes", "()Ljava/util/List;", "setCodes", "describeContents", "", "writeToParcel", "", "dest", "flags", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PromoList extends IJRPaytmDataModel implements Parcelable {

    @SerializedName("codes")
    private List<PromoListItem> codes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final Parcelable.Creator<PromoList> CREATOR = new Parcelable.Creator<PromoList>() { // from class: net.one97.paytm.nativesdk.orflow.promo.model.PromoList$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public PromoList createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new PromoList(source);
        }

        @Override // android.os.Parcelable.Creator
        public PromoList[] newArray(int size) {
            return new PromoList[size];
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\nJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoList$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoList;", "jsonObject", "Lorg/json/JSONObject;", "createPromoList", "responseJson", "", "updateFreebies", "", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Freebie;", "response", "createFreebie", "CREATOR", "Landroid/os/Parcelable$Creator;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List<Freebie> createFreebie(JSONObject jsonObject) {
            return Freebie.createFreebieArray(jsonObject.getJSONArray("grid_layout"));
        }

        public final PromoList create(JSONObject jsonObject) {
            List list = null;
            byte b10 = 0;
            if (jsonObject == null || jsonObject.length() == 0) {
                return null;
            }
            PromoList promoList = new PromoList(list, 1, b10 == true ? 1 : 0);
            promoList.setCodes(PromoListItem.INSTANCE.createPromoArray(jsonObject.getJSONArray("codes")));
            return promoList;
        }

        public final PromoList createPromoList(String responseJson) {
            if (TextUtils.isEmpty(responseJson)) {
                return null;
            }
            try {
                return create(new JSONObject(responseJson));
            } catch (JSONException unused) {
                return null;
            }
        }

        public final List<Freebie> updateFreebies(String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                return createFreebie(new JSONObject(response));
            } catch (JSONException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public PromoList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PromoList copy$default(PromoList promoList, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = promoList.codes;
        }
        return promoList.copy(list);
    }

    public final List<PromoListItem> component1() {
        return this.codes;
    }

    public final PromoList copy(List<PromoListItem> codes) {
        return new PromoList(codes);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PromoList) && Intrinsics.areEqual(this.codes, ((PromoList) other).codes);
    }

    public final List<PromoListItem> getCodes() {
        return this.codes;
    }

    public int hashCode() {
        List<PromoListItem> list = this.codes;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setCodes(List<PromoListItem> list) {
        this.codes = list;
    }

    public String toString() {
        return "PromoList(codes=" + this.codes + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeTypedList(this.codes);
    }

    public PromoList(List<PromoListItem> list) {
        this.codes = list;
    }

    public /* synthetic */ PromoList(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<PromoListItem>) ((i10 & 1) != 0 ? null : list));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromoList(Parcel source) {
        this(source.createTypedArrayList(PromoListItem.CREATOR));
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
