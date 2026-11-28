package net.one97.storefront.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.sql.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.room.ISfEventPriority;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0011J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jm\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0007HÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R \u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R \u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019¨\u0006;"}, d2 = {"Lnet/one97/storefront/modal/SFCacheItem;", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.PAGE_ID, "", "eventPriority", "", "uniqueId", "dueDate", "Ljava/sql/Date;", SFMiYa.AUTOMATIC_EXPIRY_DATE, "value1", "value2", "value3", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;ILjava/lang/String;Ljava/sql/Date;Ljava/sql/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;I)V", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "setItem", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "getEventPriority", "()I", "setEventPriority", "(I)V", "getUniqueId", "setUniqueId", "getDueDate", "()Ljava/sql/Date;", "setDueDate", "(Ljava/sql/Date;)V", "getExpiryDate", "setExpiryDate", "getValue1", "setValue1", "getValue2", "setValue2", "getValue3", "setValue3", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SFCacheItem {
    public static final int $stable = 8;
    private Date dueDate;
    private int eventPriority;
    private Date expiryDate;
    private Item item;
    private String pageId;
    private String uniqueId;
    private String value1;
    private String value2;
    private String value3;

    public SFCacheItem(Item item, String str, int i10, String uniqueId, Date date, Date expiryDate, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        this.item = item;
        this.pageId = str;
        this.eventPriority = i10;
        this.uniqueId = uniqueId;
        this.dueDate = date;
        this.expiryDate = expiryDate;
        this.value1 = str2;
        this.value2 = str3;
        this.value3 = str4;
    }

    public static /* synthetic */ SFCacheItem copy$default(SFCacheItem sFCacheItem, Item item, String str, int i10, String str2, Date date, Date date2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            item = sFCacheItem.item;
        }
        if ((i11 & 2) != 0) {
            str = sFCacheItem.pageId;
        }
        if ((i11 & 4) != 0) {
            i10 = sFCacheItem.eventPriority;
        }
        if ((i11 & 8) != 0) {
            str2 = sFCacheItem.uniqueId;
        }
        if ((i11 & 16) != 0) {
            date = sFCacheItem.dueDate;
        }
        if ((i11 & 32) != 0) {
            date2 = sFCacheItem.expiryDate;
        }
        if ((i11 & 64) != 0) {
            str3 = sFCacheItem.value1;
        }
        if ((i11 & 128) != 0) {
            str4 = sFCacheItem.value2;
        }
        if ((i11 & 256) != 0) {
            str5 = sFCacheItem.value3;
        }
        String str6 = str4;
        String str7 = str5;
        Date date3 = date2;
        String str8 = str3;
        Date date4 = date;
        int i12 = i10;
        return sFCacheItem.copy(item, str, i12, str2, date4, date3, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Item getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEventPriority() {
        return this.eventPriority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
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

    public final SFCacheItem copy(Item item, String pageId, int eventPriority, String uniqueId, Date dueDate, Date expiryDate, String value1, String value2, String value3) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        return new SFCacheItem(item, pageId, eventPriority, uniqueId, dueDate, expiryDate, value1, value2, value3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SFCacheItem)) {
            return false;
        }
        SFCacheItem sFCacheItem = (SFCacheItem) other;
        return Intrinsics.areEqual(this.item, sFCacheItem.item) && Intrinsics.areEqual(this.pageId, sFCacheItem.pageId) && this.eventPriority == sFCacheItem.eventPriority && Intrinsics.areEqual(this.uniqueId, sFCacheItem.uniqueId) && Intrinsics.areEqual(this.dueDate, sFCacheItem.dueDate) && Intrinsics.areEqual(this.expiryDate, sFCacheItem.expiryDate) && Intrinsics.areEqual(this.value1, sFCacheItem.value1) && Intrinsics.areEqual(this.value2, sFCacheItem.value2) && Intrinsics.areEqual(this.value3, sFCacheItem.value3);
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
        int iHashCode = this.item.hashCode() * 31;
        String str = this.pageId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.eventPriority)) * 31) + this.uniqueId.hashCode()) * 31;
        Date date = this.dueDate;
        int iHashCode3 = (((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.expiryDate.hashCode()) * 31;
        String str2 = this.value1;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value2;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value3;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setDueDate(Date date) {
        this.dueDate = date;
    }

    public final void setEventPriority(int i10) {
        this.eventPriority = i10;
    }

    public final void setExpiryDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.expiryDate = date;
    }

    public final void setItem(Item item) {
        Intrinsics.checkNotNullParameter(item, "<set-?>");
        this.item = item;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setUniqueId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueId = str;
    }

    public final void setValue1(String str) {
        this.value1 = str;
    }

    public final void setValue2(String str) {
        this.value2 = str;
    }

    public final void setValue3(String str) {
        this.value3 = str;
    }

    public String toString() {
        return "SFCacheItem(item=" + this.item + ", pageId=" + this.pageId + ", eventPriority=" + this.eventPriority + ", uniqueId=" + this.uniqueId + ", dueDate=" + this.dueDate + ", expiryDate=" + this.expiryDate + ", value1=" + this.value1 + ", value2=" + this.value2 + ", value3=" + this.value3 + ")";
    }

    public /* synthetic */ SFCacheItem(Item item, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(item, (i11 & 2) != 0 ? null : str, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SFCacheItem(Item item, String str, @ISfEventPriority.SFEventPriority int i10) {
        long milliSecondFromDate;
        Intrinsics.checkNotNullParameter(item, "item");
        item.setmReason(SFConstants.CACHE_REMINDER_REASON);
        item.setParentType(ViewHolderFactory.TYPE_CAROUSEL_ICON_4X);
        item.setStorefrontId(str);
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.ORIGINAL_PAGE_ID, str);
        if (i10 == 1) {
            String str2 = item.getmCreationDate();
            if (str2 == null || str2.length() == 0) {
                item.setmCreationDate(Lx1jI.rtsRj(TimeUtils.itemDateFormat, String.valueOf(System.currentTimeMillis())));
            }
        } else {
            item.setmCreationDate(null);
        }
        String uniqueId = item.getUniqueId();
        this(item, str, i10, uniqueId == null ? "" : uniqueId, null, new Date(TimeUtils.getMilliSecondFromDate(item.getmExpiryDate())), "", "", "");
        String str3 = item.getmDueDate();
        if (str3 != null && str3.length() != 0) {
            milliSecondFromDate = TimeUtils.getMilliSecondFromDate(item.getmDueDate());
        } else {
            item.setmDueDate(item.getmExpiryDate());
            milliSecondFromDate = TimeUtils.getMilliSecondFromDate(item.getmExpiryDate());
        }
        if (milliSecondFromDate != 0) {
            this.dueDate = new Date(milliSecondFromDate);
        }
    }
}
