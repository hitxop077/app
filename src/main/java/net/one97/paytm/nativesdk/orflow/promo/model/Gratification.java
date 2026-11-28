package net.one97.paytm.nativesdk.orflow.promo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00017Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003Jo\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020'HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00068"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/Gratification;", "Landroid/os/Parcelable;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "", "title", "text", "saving", WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID, "listUrl", "freebieList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Freebie;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getText", "setText", "getSaving", "setSaving", "getListId", "setListId", "getListUrl", "setListUrl", "getFreebieList", "()Ljava/util/ArrayList;", "setFreebieList", "(Ljava/util/ArrayList;)V", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "CREATOR", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Gratification implements Parcelable {
    private ArrayList<Freebie> freebieList;
    private String icon;
    private String listId;
    private String listUrl;
    private String saving;
    private String text;
    private String title;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.model.Gratification$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J(\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\tj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u0001`\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001d\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/Gratification$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Gratification;", "<init>", "()V", "create", "jsonObject", "Lorg/json/JSONObject;", "createGratificationArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "jsonArray", "Lorg/json/JSONArray;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lnet/one97/paytm/nativesdk/orflow/promo/model/Gratification;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Gratification> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gratification create(JSONObject jsonObject) {
            if (jsonObject == null) {
                return null;
            }
            Gratification gratification = new Gratification(null, null, null, null, null, null, null, 127, null);
            gratification.setIcon(jsonObject.optString(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON));
            gratification.setTitle(jsonObject.optString("title"));
            gratification.setText(jsonObject.optString("text"));
            gratification.setSaving(jsonObject.optString("saving"));
            gratification.setListId(jsonObject.optString(WXOAuthModule.OPEN_URL_PARAM_KEY_LIST_ID));
            gratification.setListUrl(jsonObject.optString("listUrl"));
            return gratification;
        }

        public final ArrayList<Gratification> createGratificationArray(JSONArray jsonArray) {
            if (jsonArray == null) {
                return null;
            }
            ArrayList<Gratification> arrayList = new ArrayList<>();
            int length = jsonArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(create(jsonArray.getJSONObject(i10)));
            }
            return arrayList;
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        public Gratification createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Gratification(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Gratification[] newArray(int size) {
            return new Gratification[size];
        }
    }

    public Gratification() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Gratification copy$default(Gratification gratification, String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gratification.icon;
        }
        if ((i10 & 2) != 0) {
            str2 = gratification.title;
        }
        if ((i10 & 4) != 0) {
            str3 = gratification.text;
        }
        if ((i10 & 8) != 0) {
            str4 = gratification.saving;
        }
        if ((i10 & 16) != 0) {
            str5 = gratification.listId;
        }
        if ((i10 & 32) != 0) {
            str6 = gratification.listUrl;
        }
        if ((i10 & 64) != 0) {
            arrayList = gratification.freebieList;
        }
        String str7 = str6;
        ArrayList arrayList2 = arrayList;
        String str8 = str5;
        String str9 = str3;
        return gratification.copy(str, str2, str9, str4, str8, str7, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSaving() {
        return this.saving;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getListId() {
        return this.listId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getListUrl() {
        return this.listUrl;
    }

    public final ArrayList<Freebie> component7() {
        return this.freebieList;
    }

    public final Gratification copy(String icon, String title, String text, String saving, String listId, String listUrl, ArrayList<Freebie> freebieList) {
        return new Gratification(icon, title, text, saving, listId, listUrl, freebieList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gratification)) {
            return false;
        }
        Gratification gratification = (Gratification) other;
        return Intrinsics.areEqual(this.icon, gratification.icon) && Intrinsics.areEqual(this.title, gratification.title) && Intrinsics.areEqual(this.text, gratification.text) && Intrinsics.areEqual(this.saving, gratification.saving) && Intrinsics.areEqual(this.listId, gratification.listId) && Intrinsics.areEqual(this.listUrl, gratification.listUrl) && Intrinsics.areEqual(this.freebieList, gratification.freebieList);
    }

    public final ArrayList<Freebie> getFreebieList() {
        return this.freebieList;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getListId() {
        return this.listId;
    }

    public final String getListUrl() {
        return this.listUrl;
    }

    public final String getSaving() {
        return this.saving;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.saving;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.listId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.listUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ArrayList<Freebie> arrayList = this.freebieList;
        return iHashCode6 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setFreebieList(ArrayList<Freebie> arrayList) {
        this.freebieList = arrayList;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setListId(String str) {
        this.listId = str;
    }

    public final void setListUrl(String str) {
        this.listUrl = str;
    }

    public final void setSaving(String str) {
        this.saving = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "Gratification(icon=" + this.icon + ", title=" + this.title + ", text=" + this.text + ", saving=" + this.saving + ", listId=" + this.listId + ", listUrl=" + this.listUrl + ", freebieList=" + this.freebieList + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
        parcel.writeString(this.text);
        parcel.writeString(this.saving);
        parcel.writeString(this.listId);
        parcel.writeString(this.listUrl);
        ArrayList<Freebie> arrayList = this.freebieList;
        Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.nativesdk.orflow.promo.model.Freebie>");
        parcel.writeList(arrayList);
    }

    public Gratification(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<Freebie> arrayList) {
        this.icon = str;
        this.title = str2;
        this.text = str3;
        this.saving = str4;
        this.listId = str5;
        this.listUrl = str6;
        this.freebieList = arrayList;
    }

    public /* synthetic */ Gratification(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : arrayList);
    }

    public Gratification(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, Freebie.class.getClassLoader());
        Unit unit = Unit.INSTANCE;
        this(string, string2, string3, string4, string5, string6, arrayList);
    }
}
