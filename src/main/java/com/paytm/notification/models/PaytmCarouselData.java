package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/paytm/notification/models/PaytmCarouselData;", "", "scrollType", "", RatingViewModel.KEY_IMAGES, "", "Lcom/paytm/notification/models/PaytmCarouselImage;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getScrollType", "()Ljava/lang/String;", "getImages", "()Ljava/util/List;", "isValid", "", "isAutoScroll", "getValidImages", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "Companion", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmCarouselData {
    public static final int MAX_IMAGES = 5;

    @SerializedName(RatingViewModel.KEY_IMAGES)
    private final List<PaytmCarouselImage> images;

    @SerializedName("scroll_type")
    private final String scrollType;

    public PaytmCarouselData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaytmCarouselData copy$default(PaytmCarouselData paytmCarouselData, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = paytmCarouselData.scrollType;
        }
        if ((i10 & 2) != 0) {
            list = paytmCarouselData.images;
        }
        return paytmCarouselData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScrollType() {
        return this.scrollType;
    }

    public final List<PaytmCarouselImage> component2() {
        return this.images;
    }

    public final PaytmCarouselData copy(String scrollType, List<PaytmCarouselImage> images) {
        return new PaytmCarouselData(scrollType, images);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaytmCarouselData)) {
            return false;
        }
        PaytmCarouselData paytmCarouselData = (PaytmCarouselData) other;
        return Intrinsics.areEqual(this.scrollType, paytmCarouselData.scrollType) && Intrinsics.areEqual(this.images, paytmCarouselData.images);
    }

    public final List<PaytmCarouselImage> getImages() {
        return this.images;
    }

    public final String getScrollType() {
        return this.scrollType;
    }

    public final List<PaytmCarouselImage> getValidImages() {
        List<PaytmCarouselImage> list = this.images;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String imageUrl = ((PaytmCarouselImage) obj).getImageUrl();
                if (!(imageUrl == null || imageUrl.length() == 0)) {
                    arrayList.add(obj);
                }
            }
            List<PaytmCarouselImage> listTake = CollectionsKt.take(arrayList, 5);
            if (listTake != null) {
                return listTake;
            }
        }
        return CollectionsKt.emptyList();
    }

    public int hashCode() {
        String str = this.scrollType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PaytmCarouselImage> list = this.images;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final boolean isValid() {
        List<PaytmCarouselImage> list = this.images;
        if (list != null && !list.isEmpty()) {
            List<PaytmCarouselImage> list2 = this.images;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    String imageUrl = ((PaytmCarouselImage) it2.next()).getImageUrl();
                    if (!(imageUrl == null || imageUrl.length() == 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        return "PaytmCarouselData(scrollType=" + this.scrollType + ", images=" + this.images + ")";
    }

    public PaytmCarouselData(String str, List<PaytmCarouselImage> list) {
        this.scrollType = str;
        this.images = list;
    }

    public final boolean isAutoScroll() {
        String lowerCase;
        String str = this.scrollType;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.areEqual(lowerCase, pdEt.psaoGSq);
    }

    public /* synthetic */ PaytmCarouselData(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : list);
    }
}
