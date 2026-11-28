package net.one97.paytm.upi.onboarding.upibankaddonboarding;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001:\u00017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000eR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00108\u0006¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000eR\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b*\u0010\u0014R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u000eR\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020,0\u00108\u0006¢\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b0\u0010\u0014R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020,0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u000eR\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020,0\u00108\u0006¢\u0006\f\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u0010\u0014¨\u00068"}, d2 = {"Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/UpiBankAccountAddedViewModel;", "Landroidx/lifecycle/Q5YIo;", "Luk/AAnYcst;", "upiRegistrationRepository", "<init>", "(Luk/AAnYcst;)V", "", "vY04b", "()V", "njNibPNp", "Luk/AAnYcst;", "Landroidx/lifecycle/AfGFIA;", "", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_headingText", "Landroidx/lifecycle/ZKBAd;", "gmzPK", "Landroidx/lifecycle/ZKBAd;", "hk3cm", "()Landroidx/lifecycle/ZKBAd;", "headingText", "zYD7SXW6", "_subHeadingText", "xINpNt2d", "bbHLTg0", "subHeadingText", "fdmP9GD", "_offerText", "vskcqLTQ", "p5ixf7A", "offerText", "", "Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/UpiBankAccountAddedViewModel$MY3jR;", "pz7TsV", "_optionsList", "dNE3s", "pYrsb", "optionsList", "i2VlO", "_exploreMoreOptionsText", "zigsCJW", "vZ7b2", "exploreMoreText", "", "ca3iT", "_showProgress", "bBHqyf", "t6NhO2", "showProgress", "xnFvJEz", "_dismissLiveData", "cOkM2", "i8UtiT", "dismissLiveData", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiBankAccountAddedViewModel extends Q5YIo {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final ZKBAd showProgress;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final ZKBAd dismissLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final AfGFIA _showProgress;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final ZKBAd optionsList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AfGFIA _offerText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ZKBAd headingText;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA _exploreMoreOptionsText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p630uk.AAnYcst upiRegistrationRepository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA _optionsList;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA _headingText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ZKBAd offerText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ZKBAd subHeadingText;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final AfGFIA _dismissLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AfGFIA _subHeadingText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final ZKBAd exploreMoreText;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Gj.MY3jR {
        public AAnYcst() {
        }

        @Override // Gj.MY3jR
        public void aXYSYCVY(CJRHomePageV2 cjrHomePageV2) {
            Intrinsics.checkNotNullParameter(cjrHomePageV2, "cjrHomePageV2");
            String str = cjrHomePageV2.mPage.get(0).mHomePageLayoutList.get(0).getHomePageItemList().get(0).mName;
            String str2 = cjrHomePageV2.mPage.get(1).mHomePageLayoutList.get(0).getHomePageItemList().get(0).mName;
            String str3 = cjrHomePageV2.mPage.get(2).mHomePageLayoutList.get(0).getHomePageItemList().get(0).mName;
            String str4 = cjrHomePageV2.mPage.get(4).mHomePageLayoutList.get(0).getHomePageItemList().get(0).mName;
            ArrayList<CJRHomePageItem> homePageItemList = cjrHomePageV2.mPage.get(3).mHomePageLayoutList.get(0).getHomePageItemList();
            Intrinsics.checkNotNullExpressionValue(homePageItemList, "getHomePageItemList(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(homePageItemList, 10));
            for (CJRHomePageItem cJRHomePageItem : homePageItemList) {
                String mName = cJRHomePageItem.mName;
                Intrinsics.checkNotNullExpressionValue(mName, "mName");
                String mImageUrl = cJRHomePageItem.mImageUrl;
                Intrinsics.checkNotNullExpressionValue(mImageUrl, "mImageUrl");
                String mUrl = cJRHomePageItem.mUrl;
                Intrinsics.checkNotNullExpressionValue(mUrl, "mUrl");
                arrayList.add(new MY3jR(mName, mImageUrl, mUrl));
            }
            UpiBankAccountAddedViewModel.this._headingText.setValue(str);
            UpiBankAccountAddedViewModel.this._subHeadingText.setValue(str2);
            UpiBankAccountAddedViewModel.this._offerText.setValue(str3);
            UpiBankAccountAddedViewModel.this._optionsList.setValue(arrayList);
            UpiBankAccountAddedViewModel.this._exploreMoreOptionsText.setValue(str4);
            UpiBankAccountAddedViewModel.this._showProgress.setValue(Boolean.FALSE);
        }

        @Override // Gj.MY3jR
        public void eszJ2B0a(NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            UpiBankAccountAddedViewModel.this._dismissLiveData.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String title, String imgUrl, String deepLink) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            this.eszJ2B0a = title;
            this.aXYSYCVY = imgUrl;
            this.eLbhX59K = deepLink;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "BottomSheetOptions(title=" + this.eszJ2B0a + ", imgUrl=" + this.aXYSYCVY + ", deepLink=" + this.eLbhX59K + ")";
        }
    }

    public UpiBankAccountAddedViewModel(p630uk.AAnYcst upiRegistrationRepository) {
        Intrinsics.checkNotNullParameter(upiRegistrationRepository, "upiRegistrationRepository");
        this.upiRegistrationRepository = upiRegistrationRepository;
        AfGFIA afGFIA = new AfGFIA();
        this._headingText = afGFIA;
        this.headingText = afGFIA;
        AfGFIA afGFIA2 = new AfGFIA();
        this._subHeadingText = afGFIA2;
        this.subHeadingText = afGFIA2;
        AfGFIA afGFIA3 = new AfGFIA();
        this._offerText = afGFIA3;
        this.offerText = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA();
        this._optionsList = afGFIA4;
        this.optionsList = afGFIA4;
        AfGFIA afGFIA5 = new AfGFIA();
        this._exploreMoreOptionsText = afGFIA5;
        this.exploreMoreText = afGFIA5;
        AfGFIA afGFIA6 = new AfGFIA();
        this._showProgress = afGFIA6;
        this.showProgress = afGFIA6;
        AfGFIA afGFIA7 = new AfGFIA();
        this._dismissLiveData = afGFIA7;
        this.dismissLiveData = afGFIA7;
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final ZKBAd getSubHeadingText() {
        return this.subHeadingText;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final ZKBAd getHeadingText() {
        return this.headingText;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final ZKBAd getDismissLiveData() {
        return this.dismissLiveData;
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final ZKBAd getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: pYrsb, reason: from getter */
    public final ZKBAd getOptionsList() {
        return this.optionsList;
    }

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final ZKBAd getShowProgress() {
        return this.showProgress;
    }

    public final void vY04b() {
        this._showProgress.setValue(Boolean.TRUE);
        this.upiRegistrationRepository.qLLw0g(new AAnYcst());
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final ZKBAd getExploreMoreText() {
        return this.exploreMoreText;
    }
}
