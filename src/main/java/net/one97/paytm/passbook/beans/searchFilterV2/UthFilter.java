package net.one97.paytm.passbook.beans.searchFilterV2;

import Jg.UthFilterValue;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010(J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b3\u0010$J\u0012\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b8\u00107J\u0012\u00109\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b9\u0010:J¬\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b=\u0010(J\u0010\u0010>\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b>\u0010$J\u001a\u0010A\u001a\u00020\t2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bH\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010I\u001a\u0004\b\n\u0010,\"\u0004\bJ\u0010KR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bL\u0010,R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010E\u001a\u0004\bM\u0010(R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010N\u001a\u0004\bO\u00100\"\u0004\bP\u0010QR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010R\u001a\u0004\bS\u00102\"\u0004\bT\u0010UR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010V\u001a\u0004\bW\u0010$\"\u0004\bX\u0010YR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Z\u001a\u0004\b[\u00105\"\u0004\b\\\u0010]R\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u00107\"\u0004\b`\u0010aR\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010^\u001a\u0004\bb\u00107\"\u0004\bc\u0010aR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010d\u001a\u0004\be\u0010:\"\u0004\bf\u0010g¨\u0006h"}, d2 = {"Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/os/Parcelable;", "Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;", "clientDetails", "", "displayName", "", "displayOrder", "", "isActive", "multiValueSelect", "requestParam", "", "LJg/Lx1jI;", "values", "Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;", "validation", "selectedIndex", "Lnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;", "dateRange", SDKConstants.SELECTED, "dateRangeSelected", "", "fromDateInEpochMillis", "<init>", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;ILnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;ZZLjava/lang/Long;)V", "clone", "()Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "()Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;", "component9", "component10", "()Lnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;", "component11", "()Z", "component12", "component13", "()Ljava/lang/Long;", "copy", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;ILnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;ZZLjava/lang/Long;)Lnet/one97/paytm/passbook/beans/searchFilterV2/UthFilter;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/passbook/beans/searchFilterV2/ClientDetails;", "getClientDetails", "Ljava/lang/String;", "getDisplayName", "Ljava/lang/Integer;", "getDisplayOrder", "Ljava/lang/Boolean;", "setActive", "(Ljava/lang/Boolean;)V", "getMultiValueSelect", "getRequestParam", "Ljava/util/List;", "getValues", "setValues", "(Ljava/util/List;)V", "Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;", "getValidation", "setValidation", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/FilterValidation;)V", "I", "getSelectedIndex", "setSelectedIndex", "(I)V", "Lnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;", "getDateRange", "setDateRange", "(Lnet/one97/paytm/passbook/beans/searchFilterV2/DateRange;)V", "Z", "getSelected", "setSelected", "(Z)V", "getDateRangeSelected", "setDateRangeSelected", "Ljava/lang/Long;", "getFromDateInEpochMillis", "setFromDateInEpochMillis", "(Ljava/lang/Long;)V", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UthFilter extends IJRPaytmDataModel implements Parcelable {

    @SerializedName("clientDetails")
    private final ClientDetails clientDetails;
    private DateRange dateRange;
    private boolean dateRangeSelected;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("displayOrder")
    private final Integer displayOrder;
    private Long fromDateInEpochMillis;

    @SerializedName("isActive")
    private Boolean isActive;

    @SerializedName("multiValueSelect")
    private final Boolean multiValueSelect;

    @SerializedName("requestParam")
    private final String requestParam;
    private boolean selected;
    private int selectedIndex;

    @SerializedName("validation")
    private FilterValidation validation;

    @SerializedName("values")
    private List<UthFilterValue> values;
    public static final Parcelable.Creator<UthFilter> CREATOR = new MY3jR();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final UthFilter[] newArray(int i10) {
            return new UthFilter[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final UthFilter createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ClientDetails clientDetailsCreateFromParcel = parcel.readInt() == 0 ? null : ClientDetails.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(parcel.readSerializable());
                }
                arrayList = arrayList2;
            }
            return new UthFilter(clientDetailsCreateFromParcel, string, numValueOf, boolValueOf, boolValueOf2, string2, arrayList, parcel.readInt() == 0 ? null : FilterValidation.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() == 0 ? null : DateRange.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }
    }

    public /* synthetic */ UthFilter(ClientDetails clientDetails, String str, Integer num, Boolean bool, Boolean bool2, String str2, List list, FilterValidation filterValidation, int i10, DateRange dateRange, boolean z10, boolean z11, Long l10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : clientDetails, str, num, bool, bool2, str2, list, filterValidation, (i11 & 256) != 0 ? -1 : i10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : dateRange, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z11, (i11 & 4096) != 0 ? null : l10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UthFilter copy$default(UthFilter uthFilter, ClientDetails clientDetails, String str, Integer num, Boolean bool, Boolean bool2, String str2, List list, FilterValidation filterValidation, int i10, DateRange dateRange, boolean z10, boolean z11, Long l10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            clientDetails = uthFilter.clientDetails;
        }
        return uthFilter.copy(clientDetails, (i11 & 2) != 0 ? uthFilter.displayName : str, (i11 & 4) != 0 ? uthFilter.displayOrder : num, (i11 & 8) != 0 ? uthFilter.isActive : bool, (i11 & 16) != 0 ? uthFilter.multiValueSelect : bool2, (i11 & 32) != 0 ? uthFilter.requestParam : str2, (i11 & 64) != 0 ? uthFilter.values : list, (i11 & 128) != 0 ? uthFilter.validation : filterValidation, (i11 & 256) != 0 ? uthFilter.selectedIndex : i10, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? uthFilter.dateRange : dateRange, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? uthFilter.selected : z10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? uthFilter.dateRangeSelected : z11, (i11 & 4096) != 0 ? uthFilter.fromDateInEpochMillis : l10);
    }

    public final UthFilter clone() {
        ArrayList arrayList;
        List<UthFilterValue> list = this.values;
        if (list != null) {
            List<UthFilterValue> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((UthFilterValue) it2.next()).clone());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        FilterValidation filterValidation = this.validation;
        return copy$default(this, null, null, null, null, null, null, arrayList, filterValidation != null ? filterValidation.clone() : null, 0, null, false, false, null, 7999, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClientDetails getClientDetails() {
        return this.clientDetails;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDateRangeSelected() {
        return this.dateRangeSelected;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getFromDateInEpochMillis() {
        return this.fromDateInEpochMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getMultiValueSelect() {
        return this.multiValueSelect;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestParam() {
        return this.requestParam;
    }

    public final List<UthFilterValue> component7() {
        return this.values;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FilterValidation getValidation() {
        return this.validation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final UthFilter copy(ClientDetails clientDetails, String displayName, Integer displayOrder, Boolean isActive, Boolean multiValueSelect, String requestParam, List<UthFilterValue> values, FilterValidation validation, int selectedIndex, DateRange dateRange, boolean selected, boolean dateRangeSelected, Long fromDateInEpochMillis) {
        return new UthFilter(clientDetails, displayName, displayOrder, isActive, multiValueSelect, requestParam, values, validation, selectedIndex, dateRange, selected, dateRangeSelected, fromDateInEpochMillis);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UthFilter)) {
            return false;
        }
        UthFilter uthFilter = (UthFilter) other;
        return Intrinsics.areEqual(this.clientDetails, uthFilter.clientDetails) && Intrinsics.areEqual(this.displayName, uthFilter.displayName) && Intrinsics.areEqual(this.displayOrder, uthFilter.displayOrder) && Intrinsics.areEqual(this.isActive, uthFilter.isActive) && Intrinsics.areEqual(this.multiValueSelect, uthFilter.multiValueSelect) && Intrinsics.areEqual(this.requestParam, uthFilter.requestParam) && Intrinsics.areEqual(this.values, uthFilter.values) && Intrinsics.areEqual(this.validation, uthFilter.validation) && this.selectedIndex == uthFilter.selectedIndex && Intrinsics.areEqual(this.dateRange, uthFilter.dateRange) && this.selected == uthFilter.selected && this.dateRangeSelected == uthFilter.dateRangeSelected && Intrinsics.areEqual(this.fromDateInEpochMillis, uthFilter.fromDateInEpochMillis);
    }

    public final ClientDetails getClientDetails() {
        return this.clientDetails;
    }

    public final DateRange getDateRange() {
        return this.dateRange;
    }

    public final boolean getDateRangeSelected() {
        return this.dateRangeSelected;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public final Long getFromDateInEpochMillis() {
        return this.fromDateInEpochMillis;
    }

    public final Boolean getMultiValueSelect() {
        return this.multiValueSelect;
    }

    public final String getRequestParam() {
        return this.requestParam;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final FilterValidation getValidation() {
        return this.validation;
    }

    public final List<UthFilterValue> getValues() {
        return this.values;
    }

    public int hashCode() {
        ClientDetails clientDetails = this.clientDetails;
        int iHashCode = (clientDetails == null ? 0 : clientDetails.hashCode()) * 31;
        String str = this.displayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.displayOrder;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isActive;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.multiValueSelect;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.requestParam;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<UthFilterValue> list = this.values;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        FilterValidation filterValidation = this.validation;
        int iHashCode8 = (((iHashCode7 + (filterValidation == null ? 0 : filterValidation.hashCode())) * 31) + Integer.hashCode(this.selectedIndex)) * 31;
        DateRange dateRange = this.dateRange;
        int iHashCode9 = (((((iHashCode8 + (dateRange == null ? 0 : dateRange.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.dateRangeSelected)) * 31;
        Long l10 = this.fromDateInEpochMillis;
        return iHashCode9 + (l10 != null ? l10.hashCode() : 0);
    }

    public final Boolean isActive() {
        return this.isActive;
    }

    public final void setActive(Boolean bool) {
        this.isActive = bool;
    }

    public final void setDateRange(DateRange dateRange) {
        this.dateRange = dateRange;
    }

    public final void setDateRangeSelected(boolean z10) {
        this.dateRangeSelected = z10;
    }

    public final void setFromDateInEpochMillis(Long l10) {
        this.fromDateInEpochMillis = l10;
    }

    public final void setSelected(boolean z10) {
        this.selected = z10;
    }

    public final void setSelectedIndex(int i10) {
        this.selectedIndex = i10;
    }

    public final void setValidation(FilterValidation filterValidation) {
        this.validation = filterValidation;
    }

    public final void setValues(List<UthFilterValue> list) {
        this.values = list;
    }

    public String toString() {
        return "UthFilter(clientDetails=" + this.clientDetails + ", displayName=" + this.displayName + ", displayOrder=" + this.displayOrder + ", isActive=" + this.isActive + ", multiValueSelect=" + this.multiValueSelect + ", requestParam=" + this.requestParam + ", values=" + this.values + ", validation=" + this.validation + ", selectedIndex=" + this.selectedIndex + ", dateRange=" + this.dateRange + ", selected=" + this.selected + ", dateRangeSelected=" + this.dateRangeSelected + ", fromDateInEpochMillis=" + this.fromDateInEpochMillis + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ClientDetails clientDetails = this.clientDetails;
        if (clientDetails == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clientDetails.writeToParcel(dest, flags);
        }
        dest.writeString(this.displayName);
        Integer num = this.displayOrder;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.isActive;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.multiValueSelect;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.requestParam);
        List<UthFilterValue> list = this.values;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UthFilterValue> it2 = list.iterator();
            while (it2.hasNext()) {
                dest.writeSerializable(it2.next());
            }
        }
        FilterValidation filterValidation = this.validation;
        if (filterValidation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            filterValidation.writeToParcel(dest, flags);
        }
        dest.writeInt(this.selectedIndex);
        DateRange dateRange = this.dateRange;
        if (dateRange == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dateRange.writeToParcel(dest, flags);
        }
        dest.writeInt(this.selected ? 1 : 0);
        dest.writeInt(this.dateRangeSelected ? 1 : 0);
        Long l10 = this.fromDateInEpochMillis;
        if (l10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l10.longValue());
        }
    }

    public UthFilter(ClientDetails clientDetails, String str, Integer num, Boolean bool, Boolean bool2, String str2, List<UthFilterValue> list, FilterValidation filterValidation, int i10, DateRange dateRange, boolean z10, boolean z11, Long l10) {
        this.clientDetails = clientDetails;
        this.displayName = str;
        this.displayOrder = num;
        this.isActive = bool;
        this.multiValueSelect = bool2;
        this.requestParam = str2;
        this.values = list;
        this.validation = filterValidation;
        this.selectedIndex = i10;
        this.dateRange = dateRange;
        this.selected = z10;
        this.dateRangeSelected = z11;
        this.fromDateInEpochMillis = l10;
    }
}
