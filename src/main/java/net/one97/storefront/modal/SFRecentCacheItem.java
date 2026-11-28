package net.one97.storefront.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.sql.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.room.ISfEventPriority;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010B9\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\u0006\u0010%\u001a\u00020\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u00065"}, d2 = {"Lnet/one97/storefront/modal/SFRecentCacheItem;", "", "uniqueId", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.PAGE_ID, "eventPriority", "", "dueDate", "Ljava/sql/Date;", SFMiYa.AUTOMATIC_EXPIRY_DATE, "value1", "value2", "value3", "<init>", "(Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;ILjava/sql/Date;Ljava/sql/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "sfCacheItem", "Lnet/one97/storefront/modal/SFCacheItem;", "(Lnet/one97/storefront/modal/SFCacheItem;)V", "getUniqueId", "()Ljava/lang/String;", "setUniqueId", "(Ljava/lang/String;)V", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getPageId", "getEventPriority", "()I", "getDueDate", "()Ljava/sql/Date;", "getExpiryDate", "getValue1", "setValue1", "getValue2", "getValue3", "toSFCacheItem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SFRecentCacheItem {
    public static final int $stable = 8;
    private final Date dueDate;
    private final int eventPriority;
    private final Date expiryDate;
    private final Item item;
    private final String pageId;
    private String uniqueId;
    private String value1;
    private final String value2;
    private final String value3;

    public SFRecentCacheItem(String uniqueId, Item item, String str, int i10, Date date, Date expiryDate, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        this.uniqueId = uniqueId;
        this.item = item;
        this.pageId = str;
        this.eventPriority = i10;
        this.dueDate = date;
        this.expiryDate = expiryDate;
        this.value1 = str2;
        this.value2 = str3;
        this.value3 = str4;
    }

    public static /* synthetic */ SFRecentCacheItem copy$default(SFRecentCacheItem sFRecentCacheItem, String str, Item item, String str2, int i10, Date date, Date date2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sFRecentCacheItem.uniqueId;
        }
        if ((i11 & 2) != 0) {
            item = sFRecentCacheItem.item;
        }
        if ((i11 & 4) != 0) {
            str2 = sFRecentCacheItem.pageId;
        }
        if ((i11 & 8) != 0) {
            i10 = sFRecentCacheItem.eventPriority;
        }
        if ((i11 & 16) != 0) {
            date = sFRecentCacheItem.dueDate;
        }
        if ((i11 & 32) != 0) {
            date2 = sFRecentCacheItem.expiryDate;
        }
        if ((i11 & 64) != 0) {
            str3 = sFRecentCacheItem.value1;
        }
        if ((i11 & 128) != 0) {
            str4 = sFRecentCacheItem.value2;
        }
        if ((i11 & 256) != 0) {
            str5 = sFRecentCacheItem.value3;
        }
        String str6 = str4;
        String str7 = str5;
        Date date3 = date2;
        String str8 = str3;
        Date date4 = date;
        String str9 = str2;
        return sFRecentCacheItem.copy(str, item, str9, i10, date4, date3, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Item getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEventPriority() {
        return this.eventPriority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getDueDate() {
        return this.dueDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValue1() {
        return this.value1;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getValue2() {
        return this.value2;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValue3() {
        return this.value3;
    }

    public final SFRecentCacheItem copy(String uniqueId, Item item, String pageId, int eventPriority, Date dueDate, Date expiryDate, String value1, String value2, String value3) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        return new SFRecentCacheItem(uniqueId, item, pageId, eventPriority, dueDate, expiryDate, value1, value2, value3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SFRecentCacheItem)) {
            return false;
        }
        SFRecentCacheItem sFRecentCacheItem = (SFRecentCacheItem) other;
        return Intrinsics.areEqual(this.uniqueId, sFRecentCacheItem.uniqueId) && Intrinsics.areEqual(this.item, sFRecentCacheItem.item) && Intrinsics.areEqual(this.pageId, sFRecentCacheItem.pageId) && this.eventPriority == sFRecentCacheItem.eventPriority && Intrinsics.areEqual(this.dueDate, sFRecentCacheItem.dueDate) && Intrinsics.areEqual(this.expiryDate, sFRecentCacheItem.expiryDate) && Intrinsics.areEqual(this.value1, sFRecentCacheItem.value1) && Intrinsics.areEqual(this.value2, sFRecentCacheItem.value2) && Intrinsics.areEqual(this.value3, sFRecentCacheItem.value3);
    }

    public final Date getDueDate() {
        return this.dueDate;
    }

    public final int getEventPriority() {
        return this.eventPriority;
    }

    public final Date getExpiryDate() {
        return this.expiryDate;
    }

    public final Item getItem() {
        return this.item;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getValue1() {
        return this.value1;
    }

    public final String getValue2() {
        return this.value2;
    }

    public final String getValue3() {
        return this.value3;
    }

    public int hashCode() {
        int iHashCode = ((this.uniqueId.hashCode() * 31) + this.item.hashCode()) * 31;
        String str = this.pageId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.eventPriority)) * 31;
        Date date = this.dueDate;
        int iHashCode3 = (((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.expiryDate.hashCode()) * 31;
        String str2 = this.value1;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value2;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value3;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setUniqueId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueId = str;
    }

    public final void setValue1(String str) {
        this.value1 = str;
    }

    public final SFCacheItem toSFCacheItem() {
        return new SFCacheItem(this.item, this.pageId, this.eventPriority, this.uniqueId, this.dueDate, this.expiryDate, this.value1, this.value2, this.value3);
    }

    public String toString() {
        return "SFRecentCacheItem(uniqueId=" + this.uniqueId + ", item=" + this.item + ", pageId=" + this.pageId + ", eventPriority=" + this.eventPriority + ", dueDate=" + this.dueDate + ", expiryDate=" + this.expiryDate + ", value1=" + this.value1 + ", value2=" + this.value2 + ", value3=" + this.value3 + ")";
    }

    public /* synthetic */ SFRecentCacheItem(Item item, String str, int i10, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(item, str, i10, str2, (i11 & 16) != 0 ? null : str3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SFRecentCacheItem(Item item, String uniqueId, @ISfEventPriority.SFEventPriority int i10, String str, String str2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        String str3 = item.getmExpiryDate();
        if (str3 != null && !StringsKt.isBlank(str3)) {
            jLongValue = TimeUtils.getMilliSecondFromDate(item.getmExpiryDate());
        } else {
            jLongValue = TimeUtils.getPaytmTrueTime().longValue() + 604800000;
        }
        this(uniqueId, item, str, i10, null, new Date(jLongValue), str2, null, null);
        String str4 = item.getmCreationDate();
        if (str4 == null || str4.length() == 0) {
            item.setmCreationDate(Lx1jI.rtsRj(TimeUtils.itemDateFormat, TimeUtils.getPaytmTrueTime().toString()));
        }
        String str5 = item.getmId();
        if (str5 == null || str5.length() == 0) {
            item.setmId(TimeUtils.getPaytmTrueTime().toString());
        }
        item.setUniqueId(uniqueId);
        this.value1 = SFConstants.SF_RECENT_CACHE_TAG;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFRecentCacheItem(SFCacheItem sfCacheItem) {
        this(sfCacheItem.getUniqueId(), sfCacheItem.getItem(), sfCacheItem.getPageId(), sfCacheItem.getEventPriority(), sfCacheItem.getDueDate(), sfCacheItem.getExpiryDate(), SFConstants.SF_RECENT_CACHE_TAG, sfCacheItem.getValue2(), sfCacheItem.getValue3());
        Intrinsics.checkNotNullParameter(sfCacheItem, "sfCacheItem");
    }
}
