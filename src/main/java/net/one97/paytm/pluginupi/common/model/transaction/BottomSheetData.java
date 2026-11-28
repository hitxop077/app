package net.one97.paytm.pluginupi.common.model.transaction;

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
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0085\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010$J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u008e\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b4\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b5\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b6\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b7\u0010\u001eR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010$R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b:\u0010$R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b;\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b=\u0010(¨\u0006>"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "Landroid/os/Parcelable;", "", "stripText", "stripType", ViewHolderFactory.TYPE_TEXT_HEADER, "msg", "type", "", "Lnet/one97/paytm/pluginupi/common/model/transaction/CombinationBottomSheetButton;", "btnCtas", "Lnet/one97/paytm/pluginupi/common/model/transaction/EligibleCondition;", "eligibleCondition", "skipCondition", "Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "component9", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;)Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStripText", "getStripType", "getHeading", "getMsg", "getType", "Ljava/util/List;", "getBtnCtas", "getEligibleCondition", "getSkipCondition", "Lnet/one97/paytm/pluginupi/common/model/transaction/Meta;", "getMeta", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BottomSheetData extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable, Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<BottomSheetData> CREATOR = new MY3jR();

    @SerializedName("btnCtas")
    private final List<CombinationBottomSheetButton> btnCtas;

    @SerializedName("eligibleCondition")
    private final List<EligibleCondition> eligibleCondition;

    @SerializedName(alternate = {"title"}, value = ViewHolderFactory.TYPE_TEXT_HEADER)
    private final String heading;

    @SerializedName("meta")
    private final Meta meta;

    @SerializedName(alternate = {"subtitle"}, value = "msg")
    private final String msg;

    @SerializedName("skipCondition")
    private final List<String> skipCondition;

    @SerializedName("stripText")
    private final String stripText;

    @SerializedName("stripType")
    private final String stripType;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final BottomSheetData[] newArray(int i10) {
            return new BottomSheetData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final BottomSheetData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(CombinationBottomSheetButton.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i12 = parcel.readInt();
                arrayList2 = new ArrayList(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList2.add(EligibleCondition.CREATOR.createFromParcel(parcel));
                }
            }
            return new BottomSheetData(string, string2, string3, string4, string5, arrayList, arrayList2, parcel.createStringArrayList(), parcel.readInt() != 0 ? Meta.CREATOR.createFromParcel(parcel) : null);
        }
    }

    public BottomSheetData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BottomSheetData copy$default(BottomSheetData bottomSheetData, String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, Meta meta, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bottomSheetData.stripText;
        }
        if ((i10 & 2) != 0) {
            str2 = bottomSheetData.stripType;
        }
        if ((i10 & 4) != 0) {
            str3 = bottomSheetData.heading;
        }
        if ((i10 & 8) != 0) {
            str4 = bottomSheetData.msg;
        }
        if ((i10 & 16) != 0) {
            str5 = bottomSheetData.type;
        }
        if ((i10 & 32) != 0) {
            list = bottomSheetData.btnCtas;
        }
        if ((i10 & 64) != 0) {
            list2 = bottomSheetData.eligibleCondition;
        }
        if ((i10 & 128) != 0) {
            list3 = bottomSheetData.skipCondition;
        }
        if ((i10 & 256) != 0) {
            meta = bottomSheetData.meta;
        }
        List list4 = list3;
        Meta meta2 = meta;
        List list5 = list;
        List list6 = list2;
        String str6 = str5;
        String str7 = str3;
        return bottomSheetData.copy(str, str2, str7, str4, str6, list5, list6, list4, meta2);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStripText() {
        return this.stripText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStripType() {
        return this.stripType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<CombinationBottomSheetButton> component6() {
        return this.btnCtas;
    }

    public final List<EligibleCondition> component7() {
        return this.eligibleCondition;
    }

    public final List<String> component8() {
        return this.skipCondition;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    public final BottomSheetData copy(String stripText, String stripType, String heading, String msg, String type, List<CombinationBottomSheetButton> btnCtas, List<EligibleCondition> eligibleCondition, List<String> skipCondition, Meta meta) {
        return new BottomSheetData(stripText, stripType, heading, msg, type, btnCtas, eligibleCondition, skipCondition, meta);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheetData)) {
            return false;
        }
        BottomSheetData bottomSheetData = (BottomSheetData) other;
        return Intrinsics.areEqual(this.stripText, bottomSheetData.stripText) && Intrinsics.areEqual(this.stripType, bottomSheetData.stripType) && Intrinsics.areEqual(this.heading, bottomSheetData.heading) && Intrinsics.areEqual(this.msg, bottomSheetData.msg) && Intrinsics.areEqual(this.type, bottomSheetData.type) && Intrinsics.areEqual(this.btnCtas, bottomSheetData.btnCtas) && Intrinsics.areEqual(this.eligibleCondition, bottomSheetData.eligibleCondition) && Intrinsics.areEqual(this.skipCondition, bottomSheetData.skipCondition) && Intrinsics.areEqual(this.meta, bottomSheetData.meta);
    }

    public final List<CombinationBottomSheetButton> getBtnCtas() {
        return this.btnCtas;
    }

    public final List<EligibleCondition> getEligibleCondition() {
        return this.eligibleCondition;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final List<String> getSkipCondition() {
        return this.skipCondition;
    }

    public final String getStripText() {
        return this.stripText;
    }

    public final String getStripType() {
        return this.stripType;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.stripText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stripType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.heading;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.msg;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<CombinationBottomSheetButton> list = this.btnCtas;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<EligibleCondition> list2 = this.eligibleCondition;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.skipCondition;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Meta meta = this.meta;
        return iHashCode8 + (meta != null ? meta.hashCode() : 0);
    }

    public String toString() {
        return "BottomSheetData(stripText=" + this.stripText + ", stripType=" + this.stripType + ", heading=" + this.heading + ", msg=" + this.msg + ", type=" + this.type + ", btnCtas=" + this.btnCtas + ", eligibleCondition=" + this.eligibleCondition + ", skipCondition=" + this.skipCondition + ", meta=" + this.meta + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stripText);
        dest.writeString(this.stripType);
        dest.writeString(this.heading);
        dest.writeString(this.msg);
        dest.writeString(this.type);
        List<CombinationBottomSheetButton> list = this.btnCtas;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CombinationBottomSheetButton> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<EligibleCondition> list2 = this.eligibleCondition;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<EligibleCondition> it3 = list2.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeStringList(this.skipCondition);
        Meta meta = this.meta;
        if (meta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            meta.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ BottomSheetData(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, Meta meta, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : list2, (i10 & 128) != 0 ? null : list3, (i10 & 256) != 0 ? null : meta);
    }

    public BottomSheetData(String str, String str2, String str3, String str4, String str5, List<CombinationBottomSheetButton> list, List<EligibleCondition> list2, List<String> list3, Meta meta) {
        this.stripText = str;
        this.stripType = str2;
        this.heading = str3;
        this.msg = str4;
        this.type = str5;
        this.btnCtas = list;
        this.eligibleCondition = list2;
        this.skipCondition = list3;
        this.meta = meta;
    }
}
