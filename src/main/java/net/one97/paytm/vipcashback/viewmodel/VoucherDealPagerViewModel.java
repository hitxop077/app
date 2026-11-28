package net.one97.paytm.vipcashback.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterResponse;
import net.one97.paytm.v2.features.cashbackoffers.repo.RFQ3AA8;
import net.one97.paytm.vipcashback.helper.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR,\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\bR'\u0010!\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\n8F¢\u0006\u0006\u001a\u0004\b \u0010\r¨\u0006\""}, d2 = {"Lnet/one97/paytm/vipcashback/viewmodel/VoucherDealPagerViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Lnet/one97/paytm/v2/features/cashbackoffers/repo/RFQ3AA8;", "merchantUserFilterRemoteDataResource", "", "pRC4y", "(Lnet/one97/paytm/v2/features/cashbackoffers/repo/RFQ3AA8;)V", "wsnPLH", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "pCNha", "()Landroidx/lifecycle/ZKBAd;", "Landroidx/lifecycle/AfGFIA;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/Facets;", "Lkotlin/collections/ArrayList;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "_filterData", "vo5p9AUA", "mdZSo", "()Landroidx/lifecycle/AfGFIA;", "setViewobservable", "(Landroidx/lifecycle/AfGFIA;)V", "viewobservable", "gmzPK", "Lnet/one97/paytm/v2/features/cashbackoffers/repo/RFQ3AA8;", "getMerchantUserFilterRemoteDataResource", "()Lnet/one97/paytm/v2/features/cashbackoffers/repo/RFQ3AA8;", "setMerchantUserFilterRemoteDataResource", "q621agW", "filterData", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoucherDealPagerViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RFQ3AA8 merchantUserFilterRemoteDataResource;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA _filterData = new AfGFIA();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA viewobservable = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof VoucherFilterResponse) {
                    VoucherDealPagerViewModel.this._filterData.setValue(((VoucherFilterResponse) objEszJ2B0a).getFacetsList());
                    return;
                }
                return;
            }
            if (it2 instanceof XbU7b.N1vNRFSd) {
                VoucherDealPagerViewModel.this.getViewobservable().setValue(it2);
            } else if (it2 instanceof XbU7b.MY3jR) {
                VoucherDealPagerViewModel.this.getViewobservable().setValue(it2);
            }
        }
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final AfGFIA getViewobservable() {
        return this.viewobservable;
    }

    public final ZKBAd pCNha() {
        return this.viewobservable;
    }

    public final void pRC4y(RFQ3AA8 merchantUserFilterRemoteDataResource) {
        this.merchantUserFilterRemoteDataResource = merchantUserFilterRemoteDataResource;
    }

    public final ZKBAd q621agW() {
        return this._filterData;
    }

    public final void wsnPLH() {
        ZKBAd zKBAdOsx7Pl0E;
        RFQ3AA8 rfq3aa8 = this.merchantUserFilterRemoteDataResource;
        if (rfq3aa8 == null || (zKBAdOsx7Pl0E = rfq3aa8.osx7Pl0E()) == null) {
            return;
        }
        zKBAdOsx7Pl0E.observeForever(new MY3jR());
    }
}
