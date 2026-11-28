package p149eq;

import Zp.RFQ3AA8;
import android.os.Handler;
import android.view.View;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashBackBaseNewOffersListModal;
import net.one97.paytm.common.entity.vipcashback.CashBackNewOfferModal;
import net.one97.paytm.common.entity.vipcashback.CashBackNewOffersListModal;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import org.json.JSONException;
import p411nc.AAnYcst;
import p411nc.SFMiYa;
import p497q7.IJQvNt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements PaytmCommonApiListener {
    public int fdmP9GD;
    public final String gmzPK;
    public final RFQ3AA8 njNibPNp;
    public final String pz7TsV;
    public p179fq.MY3jR vo5p9AUA;
    public int vskcqLTQ;
    public ArrayList xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ CashBackNewOfferModal gmzPK;
        public final /* synthetic */ p179fq.RFQ3AA8 njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;

        public MY3jR(p179fq.RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, CashBackNewOfferModal cashBackNewOfferModal) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = n1vNRFSd;
            this.gmzPK = cashBackNewOfferModal;
        }

        public static final void aXYSYCVY(N1vNRFSd n1vNRFSd, CashBackNewOfferModal cashBackNewOfferModal, IJRPaytmDataModel iJRPaytmDataModel, p179fq.RFQ3AA8 rfq3aa8) {
            int iIndexOf = n1vNRFSd.rjljd6i().indexOf(cashBackNewOfferModal);
            if (iIndexOf != -1) {
                n1vNRFSd.rjljd6i().remove(iIndexOf);
                p179fq.MY3jR mY3jR = n1vNRFSd.vo5p9AUA;
                if (mY3jR != null) {
                    mY3jR.q1ORKN(iIndexOf);
                }
                p179fq.MY3jR mY3jR2 = n1vNRFSd.vo5p9AUA;
                if (mY3jR2 != null) {
                    mY3jR2.osx7Pl0E((AAnYcst) iJRPaytmDataModel, rfq3aa8.mTWLV());
                }
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.njNibPNp.yxejkub();
            this.njNibPNp.aXYSYCVY(error);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(final IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.yxejkub();
            if (iJRPaytmDataModel instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) iJRPaytmDataModel;
                if (aAnYcst.getStatus() == 1) {
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendOpenScreenWithDeviceInfo("/cashback-offers/activated-new-offer", CommonUtility.eszJ2B0a.bzHsCEa(), this.vo5p9AUA.dUI84().eLbhX59K());
                    this.njNibPNp.q1ORKN();
                    RFQ3AA8.yxejkub.eszJ2B0a(true);
                    Handler handler = new Handler();
                    final N1vNRFSd n1vNRFSd = this.vo5p9AUA;
                    final CashBackNewOfferModal cashBackNewOfferModal = this.gmzPK;
                    final p179fq.RFQ3AA8 rfq3aa8 = this.njNibPNp;
                    handler.postDelayed(new Runnable() { // from class: eq.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            N1vNRFSd.MY3jR.aXYSYCVY(n1vNRFSd, cashBackNewOfferModal, iJRPaytmDataModel, rfq3aa8);
                        }
                    }, 1450L);
                    return;
                }
                if (aAnYcst.getErrors() == null || aAnYcst.getErrors().size() <= 0) {
                    return;
                }
                p179fq.RFQ3AA8 rfq3aa9 = this.njNibPNp;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                SFMiYa sFMiYa = aAnYcst.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                rfq3aa9.aXYSYCVY(companion.cn2fu(sFMiYa));
            }
        }
    }

    public N1vNRFSd(RFQ3AA8 mModel, p179fq.MY3jR mY3jR, String screenName, boolean z10) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.njNibPNp = mModel;
        this.vo5p9AUA = mY3jR;
        this.gmzPK = screenName;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = new ArrayList();
        this.vskcqLTQ = 1;
        String name = N1vNRFSd.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.pz7TsV = name;
    }

    public static final void uTIfLNK0(N1vNRFSd n1vNRFSd, CashBackNewOfferModal cashBackNewOfferModal, p179fq.RFQ3AA8 rfq3aa8, View view) {
        p179fq.MY3jR mY3jR = n1vNRFSd.vo5p9AUA;
        if (mY3jR != null) {
            mY3jR.qLLw0g(cashBackNewOfferModal, rfq3aa8.mTWLV(), true);
        }
    }

    public static final void uYRSwDm(N1vNRFSd n1vNRFSd, CashBackNewOfferModal cashBackNewOfferModal, p179fq.RFQ3AA8 rfq3aa8, View view) throws JSONException {
        n1vNRFSd.yxejkub("ACCEPT_OFFER", String.valueOf(cashBackNewOfferModal.getOfferTypeId()), String.valueOf(cashBackNewOfferModal.getId()));
        n1vNRFSd.zDWsfFRp(cashBackNewOfferModal, "ACCEPT_OFFER", rfq3aa8);
    }

    public final RFQ3AA8 dUI84() {
        return this.njNibPNp;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        p179fq.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            mY3jR.zPJpxWz();
        }
        if (networkCustomError != null) {
            networkCustomError.getMessage();
            p179fq.MY3jR mY3jR2 = this.vo5p9AUA;
            if (mY3jR2 != null) {
                mY3jR2.aXYSYCVY(networkCustomError);
            }
        }
    }

    public final void ivfTYNl(ArrayList arrayList) {
        if (this.vo5p9AUA == null) {
            return;
        }
        int size = this.xINpNt2d.size();
        if (this.njNibPNp.zPJpxWz() == 1) {
            this.xINpNt2d.clear();
            ArrayList arrayList2 = this.xINpNt2d;
            if (arrayList2 != null) {
                arrayList2.addAll(arrayList);
            }
        } else {
            ArrayList arrayList3 = this.xINpNt2d;
            if (arrayList3 != null) {
                arrayList3.addAll(arrayList);
            }
        }
        ArrayList arrayList4 = this.xINpNt2d;
        this.fdmP9GD = ((CashBackNewOfferModal) arrayList4.get(arrayList4.size() - 1)).getId();
        if (this.zYD7SXW6) {
            p179fq.MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR != null) {
                mY3jR.eLbhX59K(size, arrayList.size());
                return;
            }
            return;
        }
        p179fq.MY3jR mY3jR2 = this.vo5p9AUA;
        if (mY3jR2 != null) {
            mY3jR2.zDWsfFRp();
        }
    }

    public final void jAM6dcNA(int i10) {
        this.vskcqLTQ = i10;
    }

    public final void mTWLV(int i10) {
        this.fdmP9GD = i10;
    }

    public final int oZ7qYn() {
        return this.xINpNt2d.size();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        p179fq.MY3jR mY3jR;
        p179fq.MY3jR mY3jR2 = this.vo5p9AUA;
        if (mY3jR2 == null) {
            return;
        }
        if (mY3jR2 != null) {
            mY3jR2.zPJpxWz();
        }
        if (!(iJRPaytmDataModel instanceof CashBackBaseNewOffersListModal)) {
            p179fq.MY3jR mY3jR3 = this.vo5p9AUA;
            if (mY3jR3 != null) {
                mY3jR3.rjljd6i();
                return;
            }
            return;
        }
        CashBackBaseNewOffersListModal cashBackBaseNewOffersListModal = (CashBackBaseNewOffersListModal) iJRPaytmDataModel;
        if (cashBackBaseNewOffersListModal.getStatus() != 1 || cashBackBaseNewOffersListModal.getData() == null) {
            if (cashBackBaseNewOffersListModal.getErrors() == null || cashBackBaseNewOffersListModal.getErrors().size() <= 0) {
                p179fq.MY3jR mY3jR4 = this.vo5p9AUA;
                if (mY3jR4 != null) {
                    mY3jR4.rjljd6i();
                    return;
                }
                return;
            }
            p179fq.MY3jR mY3jR5 = this.vo5p9AUA;
            if (mY3jR5 != null) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                SFMiYa sFMiYa = cashBackBaseNewOffersListModal.getErrors().get(0);
                Intrinsics.checkNotNullExpressionValue(sFMiYa, "get(...)");
                mY3jR5.aXYSYCVY(companion.cn2fu(sFMiYa));
                return;
            }
            return;
        }
        CashBackNewOffersListModal data = cashBackBaseNewOffersListModal.getData();
        if (data.getOffersList() != null && data.getOffersList().size() > 0) {
            p179fq.MY3jR mY3jR6 = this.vo5p9AUA;
            if (mY3jR6 != null) {
                mY3jR6.oZ7qYn();
            }
            this.vskcqLTQ = data.getPageOffset();
            ArrayList<CashBackNewOfferModal> offersList = data.getOffersList();
            Intrinsics.checkNotNullExpressionValue(offersList, "getOffersList(...)");
            ivfTYNl(offersList);
            RFQ3AA8 rfq3aa8 = this.njNibPNp;
            rfq3aa8.uYRSwDm(rfq3aa8.zPJpxWz() + 1);
        }
        if (this.xINpNt2d.size() == 0 && (mY3jR = this.vo5p9AUA) != null) {
            mY3jR.rjljd6i();
        }
        if (data.isNext()) {
            p179fq.MY3jR mY3jR7 = this.vo5p9AUA;
            if (mY3jR7 != null) {
                mY3jR7.uTIfLNK0();
                return;
            }
            return;
        }
        p179fq.MY3jR mY3jR8 = this.vo5p9AUA;
        if (mY3jR8 != null) {
            mY3jR8.ivfTYNl();
        }
    }

    public final void osx7Pl0E() {
        this.vo5p9AUA = null;
    }

    public final void q1ORKN(int i10, final p179fq.RFQ3AA8 rowView) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Object obj = this.xINpNt2d.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final CashBackNewOfferModal cashBackNewOfferModal = (CashBackNewOfferModal) obj;
        rowView.uYRSwDm();
        rtsRj(cashBackNewOfferModal, rowView);
        rJCQt16(cashBackNewOfferModal, rowView);
        String shortDescription = cashBackNewOfferModal.getShortDescription();
        if (shortDescription == null) {
            shortDescription = "";
        }
        rowView.rjljd6i(shortDescription);
        String backgroundImageUrl = cashBackNewOfferModal.getBackgroundImageUrl();
        Boolean backgroundOverlay = cashBackNewOfferModal.getBackgroundOverlay();
        Intrinsics.checkNotNullExpressionValue(backgroundOverlay, "getBackgroundOverlay(...)");
        rowView.uTIfLNK0(backgroundImageUrl, backgroundOverlay.booleanValue());
        rowView.zDWsfFRp(new View.OnClickListener() { // from class: eq.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.uTIfLNK0(this.njNibPNp, cashBackNewOfferModal, rowView, view);
            }
        });
        rowView.oZ7qYn(new View.OnClickListener() { // from class: eq.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                N1vNRFSd.uYRSwDm(this.njNibPNp, cashBackNewOfferModal, rowView, view);
            }
        });
        rowView.qLLw0g(cashBackNewOfferModal);
    }

    public final void qLLw0g() {
        if (this.xINpNt2d.size() == 0) {
            p179fq.MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR != null) {
                mY3jR.rjljd6i();
                return;
            }
            return;
        }
        p179fq.MY3jR mY3jR2 = this.vo5p9AUA;
        if (mY3jR2 != null) {
            mY3jR2.oZ7qYn();
        }
    }

    public final void rJCQt16(CashBackNewOfferModal cashBackNewOfferModal, p179fq.RFQ3AA8 rfq3aa8) {
        String newOffersImageUrl = cashBackNewOfferModal.getNewOffersImageUrl();
        Boolean backgroundOverlay = cashBackNewOfferModal.getBackgroundOverlay();
        Intrinsics.checkNotNullExpressionValue(backgroundOverlay, "getBackgroundOverlay(...)");
        rfq3aa8.jAM6dcNA(newOffersImageUrl, backgroundOverlay.booleanValue());
    }

    public final ArrayList rjljd6i() {
        return this.xINpNt2d;
    }

    public final void rtsRj(CashBackNewOfferModal cashBackNewOfferModal, p179fq.RFQ3AA8 rfq3aa8) {
        String offerTextOverride = cashBackNewOfferModal.getOfferTextOverride();
        if (offerTextOverride == null) {
            offerTextOverride = "";
        }
        rfq3aa8.eLbhX59K(IJQvNt.aXYSYCVY(offerTextOverride) ? cashBackNewOfferModal.getOfferTypeText() : cashBackNewOfferModal.getOfferTextOverride());
    }

    public final void yxejkub(String str, String str2, String str3) {
        if (this.zYD7SXW6) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str3);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.njNibPNp.eLbhX59K(), "cashback_offers_merchant", "activate_offers_clicked", arrayList, null, "/cashback-offers/merchant", CommonUtility.eszJ2B0a.bzHsCEa());
        } else if (StringsKt.equals(str, "ACCEPT_OFFER", true)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str3);
            arrayList2.add(str2);
            arrayList2.add("new offers");
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.njNibPNp.eLbhX59K(), "cashback_offers", "activate_offers_clicked", arrayList2, null, "/cashback-offers/newoffers", "cashback");
        }
    }

    public final void zDWsfFRp(CashBackNewOfferModal offer, String action, p179fq.RFQ3AA8 view) throws JSONException {
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(view, "view");
        CJRCommonNetworkCall cJRCommonNetworkCallYdGaB1bU = CommonMethods.eszJ2B0a.ydGaB1bU(this.njNibPNp.eLbhX59K(), new MY3jR(view, this, offer), offer.getId(), action, this.gmzPK, this.zYD7SXW6);
        if (Lx1jI.eGN7m5(this.njNibPNp.eLbhX59K())) {
            view.osx7Pl0E();
            cJRCommonNetworkCallYdGaB1bU.performNetworkRequest();
        } else {
            p179fq.MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR != null) {
                mY3jR.dUI84(cJRCommonNetworkCallYdGaB1bU, true);
            }
        }
    }

    public final void zPJpxWz(String str, boolean z10) {
        p179fq.MY3jR mY3jR;
        CJRCommonNetworkCall cJRCommonNetworkCallDUI84 = this.njNibPNp.dUI84(this, str, this.fdmP9GD, this.vskcqLTQ, this.gmzPK);
        if (Lx1jI.eGN7m5(this.njNibPNp.eLbhX59K())) {
            if (z10 && (mY3jR = this.vo5p9AUA) != null) {
                mY3jR.showProgress();
            }
            cJRCommonNetworkCallDUI84.performNetworkRequest();
            return;
        }
        p179fq.MY3jR mY3jR2 = this.vo5p9AUA;
        if (mY3jR2 != null) {
            mY3jR2.dUI84(cJRCommonNetworkCallDUI84, this.xINpNt2d.size() > 0);
        }
        p179fq.MY3jR mY3jR3 = this.vo5p9AUA;
        if (mY3jR3 != null) {
            mY3jR3.zPJpxWz();
        }
    }
}
