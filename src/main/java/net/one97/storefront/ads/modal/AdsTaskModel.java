package net.one97.storefront.ads.modal;

import android.view.View;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/ads/modal/AdsTaskModel;", "", SFConstants.VIEW, "Landroid/view/View;", "adsEntity", "Lnet/one97/storefront/ads/modal/AdsEntity;", "<init>", "(Landroid/view/View;Lnet/one97/storefront/ads/modal/AdsEntity;)V", "getView", "()Landroid/view/View;", "getAdsEntity", "()Lnet/one97/storefront/ads/modal/AdsEntity;", "hashCode", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdsTaskModel {
    public static final int $stable = 8;
    private final AdsEntity adsEntity;
    private final View view;

    public boolean equals(Object other) {
        return (other instanceof AdsTaskModel) && this.adsEntity.equals(((AdsTaskModel) other).adsEntity);
    }

    public final AdsEntity getAdsEntity() {
        return this.adsEntity;
    }

    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        return this.adsEntity.hashCode();
    }

    public String toString() {
        if (this.adsEntity.isAdsLoaded()) {
            return this.adsEntity.getAdId() + " || true";
        }
        return this.adsEntity.getAdId() + " || false";
    }

    public AdsTaskModel(View view, AdsEntity adsEntity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adsEntity, unxpZGuGQEiNMG.hdLpyLrBj);
        this.view = view;
        this.adsEntity = adsEntity;
    }
}
