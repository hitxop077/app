package Zk;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;
    private Drawable downloadedResource;
    private final Drawable fallbackDrawable;
    private final String imageUrl;
    private final boolean isBackgroundImage;
    private final View view;

    public RFQ3AA8(View view, String str, Drawable drawable, boolean z10, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.imageUrl = str;
        this.fallbackDrawable = drawable;
        this.isBackgroundImage = z10;
        this.downloadedResource = drawable2;
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, View view, String str, Drawable drawable, boolean z10, Drawable drawable2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            view = rfq3aa8.view;
        }
        if ((i10 & 2) != 0) {
            str = rfq3aa8.imageUrl;
        }
        if ((i10 & 4) != 0) {
            drawable = rfq3aa8.fallbackDrawable;
        }
        if ((i10 & 8) != 0) {
            z10 = rfq3aa8.isBackgroundImage;
        }
        if ((i10 & 16) != 0) {
            drawable2 = rfq3aa8.downloadedResource;
        }
        Drawable drawable3 = drawable2;
        Drawable drawable4 = drawable;
        return rfq3aa8.copy(view, str, drawable4, z10, drawable3);
    }

    public final View component1() {
        return this.view;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final Drawable component3() {
        return this.fallbackDrawable;
    }

    public final boolean component4() {
        return this.isBackgroundImage;
    }

    public final Drawable component5() {
        return this.downloadedResource;
    }

    public final RFQ3AA8 copy(View view, String str, Drawable drawable, boolean z10, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new RFQ3AA8(view, str, drawable, z10, drawable2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.view, rfq3aa8.view) && Intrinsics.areEqual(this.imageUrl, rfq3aa8.imageUrl) && Intrinsics.areEqual(this.fallbackDrawable, rfq3aa8.fallbackDrawable) && this.isBackgroundImage == rfq3aa8.isBackgroundImage && Intrinsics.areEqual(this.downloadedResource, rfq3aa8.downloadedResource);
    }

    public final Drawable getDownloadedResource() {
        return this.downloadedResource;
    }

    public final Drawable getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        int iHashCode = this.view.hashCode() * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.fallbackDrawable;
        int iHashCode3 = (((iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31) + Boolean.hashCode(this.isBackgroundImage)) * 31;
        Drawable drawable2 = this.downloadedResource;
        return iHashCode3 + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public final boolean isBackgroundImage() {
        return this.isBackgroundImage;
    }

    public final void setDownloadedResource(Drawable drawable) {
        this.downloadedResource = drawable;
    }

    public String toString() {
        return "CashbackStripImageModel(view=" + this.view + ", imageUrl=" + this.imageUrl + ", fallbackDrawable=" + this.fallbackDrawable + ", isBackgroundImage=" + this.isBackgroundImage + ", downloadedResource=" + this.downloadedResource + ")";
    }

    public /* synthetic */ RFQ3AA8(View view, String str, Drawable drawable, boolean z10, Drawable drawable2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, str, drawable, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : drawable2);
    }
}
