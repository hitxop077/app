package net.one97.paytm.v2.features.cashbacklanding.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CampaignData;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;
import net.one97.paytm.v2.repo.RFQ3AA8;
import net.one97.paytm.vipcashback.helper.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R2\u0010.\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R(\u00109\u001a\b\u0012\u0004\u0012\u00020\u0012028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R2\u0010>\u001a\u0012\u0012\u0004\u0012\u00020:0%j\b\u0012\u0004\u0012\u00020:`'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010)\u001a\u0004\b<\u0010+\"\u0004\b=\u0010-R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/TopOfferViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lzp/MY3jR;", "<init>", "()V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "pCNha", "()Landroidx/lifecycle/ZKBAd;", "", "ivfTYNl", "", "kuaYnerb", "u4hrVG5i", "", "offerTag", "g6RGH0", "(Ljava/lang/String;)V", "", "pos", "", "zDWsfFRp", "(I)Landroidx/lifecycle/ZKBAd;", "xtDvlagA", "ajI4U", "Lnet/one97/paytm/common/entity/vipcashback/CampaignData;", "topOffersModel", "pRC4y", "(Lnet/one97/paytm/common/entity/vipcashback/CampaignData;)V", "LJp/MY3jR;", "njNibPNp", "LJp/MY3jR;", "q621agW", "()LJp/MY3jR;", "setBasicObservable", "(LJp/MY3jR;)V", "basicObservable", "Ljava/util/ArrayList;", "Lnc/MY3jR;", "Lkotlin/collections/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "getData", "()Ljava/util/ArrayList;", "setData", "(Ljava/util/ArrayList;)V", "data", "gmzPK", "Z", "isRefresh", "Landroidx/lifecycle/AfGFIA;", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "getTopOfferError", "()Landroidx/lifecycle/AfGFIA;", "setTopOfferError", "(Landroidx/lifecycle/AfGFIA;)V", "topOfferError", "Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "xINpNt2d", "wsnPLH", "setPreviousList", "previousList", "Lnet/one97/paytm/v2/repo/RFQ3AA8;", "fdmP9GD", "Lnet/one97/paytm/v2/repo/RFQ3AA8;", "mdZSo", "()Lnet/one97/paytm/v2/repo/RFQ3AA8;", "setRepository", "(Lnet/one97/paytm/v2/repo/RFQ3AA8;)V", "repository", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopOfferViewModel extends Q5YIo implements p781zp.MY3jR {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RFQ3AA8 repository;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isRefresh;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Jp.MY3jR basicObservable = new Jp.MY3jR();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList data = new ArrayList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA topOfferError = new AfGFIA();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList previousList = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final Unit n40GqHTQ(TopOfferViewModel topOfferViewModel, XbU7b xbU7b) {
        if (xbU7b instanceof XbU7b.RFQ3AA8) {
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
            if (objEszJ2B0a instanceof CampaignData) {
                topOfferViewModel.pRC4y((CampaignData) objEszJ2B0a);
            } else {
                topOfferViewModel.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
            }
        } else if (xbU7b instanceof XbU7b.MY3jR) {
            topOfferViewModel.basicObservable.ivfTYNl().setValue(xbU7b);
            topOfferViewModel.topOfferError.postValue(102);
        } else if (xbU7b instanceof XbU7b.AAnYcst) {
            topOfferViewModel.basicObservable.ivfTYNl().setValue(new XbU7b.AAnYcst());
        } else if (xbU7b instanceof XbU7b.N1vNRFSd) {
            topOfferViewModel.basicObservable.ivfTYNl().setValue(xbU7b);
            topOfferViewModel.topOfferError.postValue(104);
        }
        return Unit.INSTANCE;
    }

    @Override // p781zp.MY3jR
    public void ajI4U(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        this.isRefresh = true;
        this.basicObservable.eszJ2B0a().setValue(Boolean.FALSE);
        g6RGH0(offerTag);
    }

    @Override // p781zp.MY3jR
    public void g6RGH0(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        mdZSo().ivfTYNl(offerTag, 0, 1).observeForever(new MY3jR(new Function1() { // from class: vp.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TopOfferViewModel.n40GqHTQ(this.njNibPNp, (XbU7b) obj);
            }
        }));
    }

    @Override // p781zp.MY3jR
    public ZKBAd ivfTYNl() {
        return this.basicObservable.eLbhX59K();
    }

    public final RFQ3AA8 mdZSo() {
        RFQ3AA8 rfq3aa8 = this.repository;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd pCNha() {
        return this.basicObservable.ivfTYNl();
    }

    public final void pRC4y(CampaignData topOffersModel) {
        String importantTerms;
        String campaignDetailDeeplink;
        String progressScreenCta;
        String deeplinkUrl;
        String offerKeyword;
        String offerTextOverride;
        String newOffersImageUrl;
        this.basicObservable.eLbhX59K().setValue(Boolean.FALSE);
        this.previousList.clear();
        this.data.clear();
        CampaignData.Data data = topOffersModel.getData();
        ArrayList<p411nc.MY3jR> campaignsList = data != null ? data.getCampaignsList() : null;
        if (campaignsList == null || campaignsList.isEmpty()) {
            this.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
            return;
        }
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = campaignsList != null ? Integer.valueOf(campaignsList.size()) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        for (int i10 = 0; i10 < iIntValue; i10++) {
            p411nc.MY3jR mY3jR = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            String strValueOf = String.valueOf(mY3jR != null ? Integer.valueOf(mY3jR.getId()) : null);
            p411nc.MY3jR mY3jR2 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            String str = "";
            String str2 = (mY3jR2 == null || (newOffersImageUrl = mY3jR2.getNewOffersImageUrl()) == null) ? "" : newOffersImageUrl;
            p411nc.MY3jR mY3jR3 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            String str3 = (mY3jR3 == null || (offerTextOverride = mY3jR3.getOfferTextOverride()) == null) ? "" : offerTextOverride;
            p411nc.MY3jR mY3jR4 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            String str4 = (mY3jR4 == null || (offerKeyword = mY3jR4.getOfferKeyword()) == null) ? "" : offerKeyword;
            Zp.RFQ3AA8.MY3jR.C0264MY3jR c0264MY3jR = Zp.RFQ3AA8.MY3jR.eszJ2B0a;
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(strValueOf, null, str2, str3, str4, c0264MY3jR.oZ7qYn(), false);
            p411nc.MY3jR mY3jR5 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            if (mY3jR5 == null || (importantTerms = mY3jR5.getImportantTerms()) == null) {
                importantTerms = "";
            }
            rfq3aa8.rrOpSI(importantTerms);
            rfq3aa8.wtGiK9b(c0264MY3jR.oZ7qYn());
            p411nc.MY3jR mY3jR6 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            if (mY3jR6 == null || (campaignDetailDeeplink = mY3jR6.getCampaignDetailDeeplink()) == null) {
                campaignDetailDeeplink = "";
            }
            rfq3aa8.akPTh9t(campaignDetailDeeplink);
            p411nc.MY3jR mY3jR7 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            rfq3aa8.eImdmIyv(mY3jR7 != null ? mY3jR7.isAutoActivate() : false);
            p411nc.MY3jR mY3jR8 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            if (mY3jR8 == null || (progressScreenCta = mY3jR8.getProgressScreenCta()) == null) {
                progressScreenCta = "";
            }
            rfq3aa8.fk0tr(progressScreenCta);
            p411nc.MY3jR mY3jR9 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i10);
            if (mY3jR9 != null && (deeplinkUrl = mY3jR9.getDeeplinkUrl()) != null) {
                str = deeplinkUrl;
            }
            rfq3aa8.gA0EO(str);
            arrayList.add(rfq3aa8);
        }
        if (arrayList.size() == 0 || campaignsList.size() <= 0) {
            if (this.previousList.size() == 0) {
                this.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
                return;
            }
            return;
        }
        int size = campaignsList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!CollectionsKt.contains(this.data, CollectionsKt.getOrNull(campaignsList, i11))) {
                p411nc.MY3jR mY3jR10 = (p411nc.MY3jR) CollectionsKt.getOrNull(campaignsList, i11);
                if (mY3jR10 != null) {
                    this.data.add(mY3jR10);
                }
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(arrayList, i11);
                if (rfq3aa9 != null) {
                    this.previousList.add(rfq3aa9);
                }
            }
        }
        this.basicObservable.ivfTYNl().setValue(new XbU7b.RFQ3AA8(this.previousList));
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final Jp.MY3jR getBasicObservable() {
        return this.basicObservable;
    }

    @Override // p781zp.MY3jR
    public ZKBAd u4hrVG5i() {
        return this.basicObservable.eszJ2B0a();
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final ArrayList getPreviousList() {
        return this.previousList;
    }

    @Override // p781zp.MY3jR
    public ZKBAd xtDvlagA() {
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd zDWsfFRp(int pos) {
        AfGFIA afGFIA = new AfGFIA();
        if (pos >= 0 && pos < this.data.size()) {
            afGFIA.setValue(this.data.get(pos));
        }
        return afGFIA;
    }

    @Override // p781zp.MY3jR
    public void kuaYnerb() {
    }
}
