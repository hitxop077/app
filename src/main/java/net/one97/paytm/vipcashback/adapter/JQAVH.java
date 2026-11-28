package net.one97.paytm.vipcashback.adapter;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.vipcashback.CashBackNewOfferModal;
import net.one97.paytm.common.entity.vipcashback.MerchantCashBackMyOfferModel;
import net.one97.paytm.common.entity.vipcashback.MerchantGameItem;
import net.one97.paytm.common.entity.vipcashback.MerchantStage;
import net.one97.paytm.common.entity.vipcashback.MerchantTasksItem;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.activity.MerchantCashbackOfferDetailActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.widget.NewHorizontalProgressTimelineView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH extends net.one97.paytm.vipcashback.adapter.AAnYcst {
    public boolean aunfN;
    public final boolean bBHqyf;
    public boolean c7YX1WU9;
    public final boolean cOkM2;
    public final ArrayList ca3iT;
    public boolean gzG2nSGx;
    public final Context i2VlO;
    public boolean jac3rpKK;
    public p149eq.N1vNRFSd kEFka3;
    public net.one97.paytm.vipcashback.adapter.MY3jR lw3QOa;
    public boolean lxTJQA;
    public boolean nhkrxQ;
    public Zp.RFQ3AA8 qLTwSRg;
    public p149eq.MY3jR sRtu3PUY;
    public boolean unpHX;
    public final String xnFvJEz;
    public int ytgMq;
    public RFQ3AA8 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public TextView njNibPNp;
        public final /* synthetic */ JQAVH vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = jqavh;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.tv_heading);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.njNibPNp = (TextView) viewFindViewById;
        }

        public final TextView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements p179fq.MY3jR {
        public final /* synthetic */ RecyclerView.GMtmhHQ aXYSYCVY;

        public GU39Hcg(RecyclerView.GMtmhHQ gMtmhHQ) {
            this.aXYSYCVY = gMtmhHQ;
        }

        public static final Unit uYRSwDm(JQAVH jqavh) {
            p149eq.N1vNRFSd n1vNRFSd = jqavh.kEFka3;
            if (n1vNRFSd != null) {
                n1vNRFSd.zPJpxWz(jqavh.hOK23P5(), true);
            }
            return Unit.INSTANCE;
        }

        @Override // p179fq.MY3jR
        public void aXYSYCVY(NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            RFQ3AA8 rfq3aa8M7KrVcu = JQAVH.this.m7KrVcu();
            if (rfq3aa8M7KrVcu != null) {
                rfq3aa8M7KrVcu.eLbhX59K(error);
            }
        }

        @Override // p179fq.MY3jR
        public void dUI84(CJRCommonNetworkCall networkCall, boolean z10) {
            Intrinsics.checkNotNullParameter(networkCall, "networkCall");
            CommonMethods.eszJ2B0a.pwNLHN6(JQAVH.this.getContext(), networkCall, false);
        }

        @Override // p179fq.MY3jR
        public void eLbhX59K(int i10, int i11) {
            RFQ3AA8 rfq3aa8M7KrVcu = JQAVH.this.m7KrVcu();
            if (rfq3aa8M7KrVcu != null) {
                rfq3aa8M7KrVcu.zDWsfFRp(true);
            }
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            if (mY3jR != null) {
                mY3jR.notifyItemRangeInserted(i10, i11);
            }
        }

        @Override // p179fq.MY3jR
        public void ivfTYNl() {
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            if (mY3jR != null) {
                mY3jR.mK94T(null);
            }
        }

        @Override // p179fq.MY3jR
        public void oZ7qYn() {
            JQAVH.this.aunfN = false;
            ((N1vNRFSd) this.aXYSYCVY).n84TFkA9().setVisibility(8);
            ((N1vNRFSd) this.aXYSYCVY).bsO5Vo().setVisibility(8);
            ((N1vNRFSd) this.aXYSYCVY).sMxPLer().setVisibility(0);
        }

        @Override // p179fq.MY3jR
        public void osx7Pl0E(p411nc.AAnYcst response, View transitionView) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(transitionView, "transitionView");
            if (JQAVH.this.m7KrVcu() == null || !(response instanceof MerchantCashBackMyOfferModel)) {
                return;
            }
            p149eq.N1vNRFSd n1vNRFSd = JQAVH.this.kEFka3;
            if (n1vNRFSd != null) {
                n1vNRFSd.qLLw0g();
            }
            JQAVH.this.zlPyDfl();
            JQAVH jqavh = JQAVH.this;
            MerchantGameItem data = ((MerchantCashBackMyOfferModel) response).getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            jqavh.myMyVU(0, data);
            RFQ3AA8 rfq3aa8M7KrVcu = JQAVH.this.m7KrVcu();
            if (rfq3aa8M7KrVcu != null) {
                rfq3aa8M7KrVcu.aXYSYCVY(JQAVH.this.sVizei());
            }
        }

        @Override // p179fq.MY3jR
        public void q1ORKN(int i10) {
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            if (mY3jR != null) {
                mY3jR.notifyItemRemoved(i10);
            }
        }

        @Override // p179fq.MY3jR
        public void qLLw0g(CashBackNewOfferModal offer, View transitionView, boolean z10) {
            ArrayList arrayListRjljd6i;
            Intrinsics.checkNotNullParameter(offer, "offer");
            Intrinsics.checkNotNullParameter(transitionView, "transitionView");
            if (JQAVH.this.m7KrVcu() == null) {
                return;
            }
            Gson gson = new Gson();
            MerchantGameItem merchantGameItem = new MerchantGameItem();
            p411nc.MY3jR mY3jR = (p411nc.MY3jR) gson.fromJson(gson.toJson(offer), p411nc.MY3jR.class);
            p149eq.N1vNRFSd n1vNRFSd = JQAVH.this.kEFka3;
            mY3jR.setNewOffersListPosition((n1vNRFSd == null || (arrayListRjljd6i = n1vNRFSd.rjljd6i()) == null) ? 0 : arrayListRjljd6i.indexOf(offer));
            merchantGameItem.setCampaign(mY3jR);
            RFQ3AA8 rfq3aa8M7KrVcu = JQAVH.this.m7KrVcu();
            if (rfq3aa8M7KrVcu != null) {
                String strEszJ2B0a = MerchantCashbackOfferDetailActivity.INSTANCE.eszJ2B0a();
                String string = JQAVH.this.getContext().getString(Mp.HicDZW.transition_cashback_card);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                rfq3aa8M7KrVcu.ivfTYNl(merchantGameItem, strEszJ2B0a, transitionView, string);
            }
            JQAVH jqavh = JQAVH.this;
            jqavh.cn2fu(jqavh.getContext(), "cashback_offers_merchant", "cashback_offer_card_clicked", new ArrayList(), "/cashback-offers/merchant", CommonUtility.eszJ2B0a.bzHsCEa());
        }

        @Override // p179fq.MY3jR
        public void rjljd6i() {
            JQAVH.this.aunfN = true;
            JQAVH.this.ydGaB1bU();
            JQAVH.this.notifyDataSetChanged();
        }

        @Override // p179fq.MY3jR
        public void showProgress() {
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            Intrinsics.checkNotNull(mY3jR);
            if (!mY3jR.bsO5Vo()) {
                ((N1vNRFSd) this.aXYSYCVY).n84TFkA9().setVisibility(8);
                ((N1vNRFSd) this.aXYSYCVY).sMxPLer().setVisibility(8);
            } else {
                net.one97.paytm.vipcashback.adapter.MY3jR mY3jR2 = JQAVH.this.lw3QOa;
                Intrinsics.checkNotNull(mY3jR2);
                mY3jR2.nyeBEo();
            }
        }

        @Override // p179fq.MY3jR
        public void uTIfLNK0() {
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            if (mY3jR != null) {
                final JQAVH jqavh = JQAVH.this;
                mY3jR.mK94T(new Function0() { // from class: net.one97.paytm.vipcashback.adapter.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JQAVH.GU39Hcg.uYRSwDm(jqavh);
                    }
                });
            }
        }

        @Override // p179fq.MY3jR
        public void zDWsfFRp() {
            RFQ3AA8 rfq3aa8M7KrVcu = JQAVH.this.m7KrVcu();
            if (rfq3aa8M7KrVcu != null) {
                rfq3aa8M7KrVcu.zDWsfFRp(true);
            }
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            if (mY3jR != null) {
                mY3jR.notifyDataSetChanged();
            }
        }

        @Override // p179fq.MY3jR
        public void zPJpxWz() {
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = JQAVH.this.lw3QOa;
            Intrinsics.checkNotNull(mY3jR);
            if (!mY3jR.bsO5Vo()) {
                net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(((N1vNRFSd) this.aXYSYCVY).bsO5Vo());
                return;
            }
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR2 = JQAVH.this.lw3QOa;
            Intrinsics.checkNotNull(mY3jR2);
            net.one97.paytm.vipcashback.adapter.AAnYcst.n84TFkA9(mY3jR2, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final ImageView bBHqyf;
        public final ImageView ca3iT;
        public View dNE3s;
        public NewHorizontalProgressTimelineView fdmP9GD;
        public TextView gmzPK;
        public TextView i2VlO;
        public CircularImageView njNibPNp;
        public TextView pz7TsV;
        public CircularImageView vo5p9AUA;
        public LinearLayout vskcqLTQ;
        public TextView xINpNt2d;
        public final /* synthetic */ JQAVH xnFvJEz;
        public TextView zYD7SXW6;
        public LottieAnimationView zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xnFvJEz = jqavh;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.iv_icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type net.one97.paytm.common.widgets.CircularImageView");
            this.njNibPNp = (CircularImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.iv_bg);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type net.one97.paytm.common.widgets.CircularImageView");
            this.vo5p9AUA = (CircularImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_offer_complete);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.tv_title);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.tv_sub_title);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
            this.xINpNt2d = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(Mp.W7Cnq5.ll_timeline_progress);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type net.one97.paytm.vipcashback.widget.NewHorizontalProgressTimelineView");
            this.fdmP9GD = (NewHorizontalProgressTimelineView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(Mp.W7Cnq5.ll_success_txn);
            Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.vskcqLTQ = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(Mp.W7Cnq5.tv_success_txn);
            Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type android.widget.TextView");
            this.pz7TsV = (TextView) viewFindViewById8;
            this.dNE3s = view.findViewById(Mp.W7Cnq5.rl_activate);
            View viewFindViewById9 = view.findViewById(Mp.W7Cnq5.activate_offer);
            Intrinsics.checkNotNull(viewFindViewById9, "null cannot be cast to non-null type android.widget.TextView");
            this.i2VlO = (TextView) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(Mp.W7Cnq5.activate_loader);
            Intrinsics.checkNotNull(viewFindViewById10, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            this.zigsCJW = (LottieAnimationView) viewFindViewById10;
            this.ca3iT = (ImageView) view.findViewById(Mp.W7Cnq5.iv_forward);
            this.bBHqyf = (ImageView) view.findViewById(Mp.W7Cnq5.badgeIcon);
        }

        public final ImageView bsO5Vo() {
            return this.bBHqyf;
        }

        public final CircularImageView c1pvtY() {
            return this.vo5p9AUA;
        }

        public final CircularImageView eImdmIyv() {
            return this.njNibPNp;
        }

        public final NewHorizontalProgressTimelineView eTQUrp() {
            return this.fdmP9GD;
        }

        public final TextView egsKh() {
            return this.zYD7SXW6;
        }

        public final TextView fk0tr() {
            return this.xINpNt2d;
        }

        public final TextView jdF33N() {
            return this.gmzPK;
        }

        public final LinearLayout mK94T() {
            return this.vskcqLTQ;
        }

        public final LottieAnimationView n84TFkA9() {
            return this.zigsCJW;
        }

        public final View nyeBEo() {
            return this.dNE3s;
        }

        public final ImageView sMxPLer() {
            return this.ca3iT;
        }

        public final TextView wtGiK9b() {
            return this.i2VlO;
        }

        public final TextView z3luKc() {
            return this.pz7TsV;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public CardView njNibPNp;
        public final /* synthetic */ JQAVH vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = jqavh;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.expired_btn);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.cardview.widget.CardView");
            this.njNibPNp = (CardView) viewFindViewById;
        }

        public final CardView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public TextView gmzPK;
        public RecyclerView njNibPNp;
        public LinearLayout vo5p9AUA;
        public final /* synthetic */ JQAVH xINpNt2d;
        public LottieAnimationView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.xINpNt2d = jqavh;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.OffersRv);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.njNibPNp = (RecyclerView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.ll_no_offer);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.vo5p9AUA = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_no_offer);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.loader);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            this.zYD7SXW6 = (LottieAnimationView) viewFindViewById4;
        }

        public final LottieAnimationView bsO5Vo() {
            return this.zYD7SXW6;
        }

        public final LinearLayout n84TFkA9() {
            return this.vo5p9AUA;
        }

        public final RecyclerView sMxPLer() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(int i10);

        void eLbhX59K(NetworkCustomError networkCustomError);

        void eszJ2B0a(int i10, MerchantGameItem merchantGameItem);

        void ivfTYNl(MerchantGameItem merchantGameItem, String str, View view, String str2);

        void onItemClick(View view, int i10);

        void osx7Pl0E();

        void zDWsfFRp(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public static final MY3jR eszJ2B0a = new MY3jR(null);
        public static final int aXYSYCVY = 11;
        public static final int eLbhX59K = 12;
        public static final int zDWsfFRp = 13;
        public static final int ivfTYNl = 14;
        public static final int osx7Pl0E = 15;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int aXYSYCVY() {
                return W7Cnq5.aXYSYCVY;
            }

            public final int eLbhX59K() {
                return W7Cnq5.zDWsfFRp;
            }

            public final int eszJ2B0a() {
                return W7Cnq5.osx7Pl0E;
            }

            public final int ivfTYNl() {
                return W7Cnq5.ivfTYNl;
            }

            public final int zDWsfFRp() {
                return W7Cnq5.eLbhX59K;
            }

            public MY3jR() {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ JQAVH gmzPK;
        public LinearLayout njNibPNp;
        public TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.gmzPK = jqavh;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.ll_no_offer);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.njNibPNp = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.tv_no_offer);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
        }

        public final TextView n84TFkA9() {
            return this.vo5p9AUA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(Context context, RFQ3AA8 rfq3aa8, RecyclerView recyclerView, ArrayList myOffersArrayList, boolean z10, String str, boolean z11) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(myOffersArrayList, "myOffersArrayList");
        this.i2VlO = context;
        this.zigsCJW = rfq3aa8;
        this.ca3iT = myOffersArrayList;
        this.bBHqyf = z10;
        this.xnFvJEz = str;
        this.cOkM2 = z11;
        this.ytgMq = 3;
        this.sRtu3PUY = new p149eq.MY3jR(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cn2fu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new HicDZW(context, str, str2, arrayList, str3, str4, null), 3, null);
    }

    public static final void dhljW(RecyclerView.GMtmhHQ gMtmhHQ) {
        gMtmhHQ.itemView.setEnabled(true);
    }

    public static final void oqgjooY(JQAVH jqavh, int i10, MerchantGameItem merchantGameItem, View view) {
        RFQ3AA8 rfq3aa8 = jqavh.zigsCJW;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(i10, merchantGameItem);
        }
    }

    public static final void pXVfQS(JQAVH jqavh, View view) {
        RFQ3AA8 rfq3aa8 = jqavh.zigsCJW;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
    }

    public final void aNB31q() {
        this.ca3iT.clear();
        this.gzG2nSGx = false;
        notifyDataSetChanged();
    }

    public final void akPTh9t(int i10, MerchantGameItem offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        int i11 = i10 - this.ytgMq;
        if (i11 < 0 || this.ca3iT.size() <= i11) {
            return;
        }
        this.ca3iT.set(i11, offer);
        notifyItemChanged(i10);
    }

    public final void baBvqf(boolean z10) {
        ArrayList arrayListRjljd6i;
        if (this.nhkrxQ) {
            this.aunfN = false;
            p149eq.N1vNRFSd n1vNRFSd = this.kEFka3;
            if (n1vNRFSd != null) {
                n1vNRFSd.mTWLV(0);
            }
            p149eq.N1vNRFSd n1vNRFSd2 = this.kEFka3;
            if (n1vNRFSd2 != null) {
                n1vNRFSd2.jAM6dcNA(1);
            }
            Zp.RFQ3AA8 rfq3aa8 = this.qLTwSRg;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newOfferVIPCashbackDataModel");
                rfq3aa8 = null;
            }
            rfq3aa8.uYRSwDm(1);
            p149eq.N1vNRFSd n1vNRFSd3 = this.kEFka3;
            if (n1vNRFSd3 != null && (arrayListRjljd6i = n1vNRFSd3.rjljd6i()) != null) {
                arrayListRjljd6i.clear();
            }
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = this.lw3QOa;
            if (mY3jR != null) {
                mY3jR.notifyDataSetChanged();
            }
            p149eq.N1vNRFSd n1vNRFSd4 = this.kEFka3;
            if (n1vNRFSd4 != null) {
                n1vNRFSd4.zPJpxWz(this.xnFvJEz, z10);
            }
        }
    }

    public final void bzHsCEa() {
        this.gzG2nSGx = this.ca3iT.size() == 0;
        notifyItemChanged(3);
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public RecyclerView.GMtmhHQ c1pvtY(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (i10 == mY3jR.aXYSYCVY()) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.list_item_heading, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(this, viewInflate);
        }
        if (i10 == mY3jR.zDWsfFRp()) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.view_new_offers, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new N1vNRFSd(this, viewInflate2);
        }
        if (i10 == mY3jR.ivfTYNl()) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.view_no_offer, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new XbU7b(this, viewInflate3);
        }
        if (i10 == mY3jR.eLbhX59K()) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.merchant_cashback_my_offers_list_item, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
            return new LNd998w(this, viewInflate4);
        }
        if (i10 == mY3jR.eszJ2B0a()) {
            View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.view_expired, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate5, "inflate(...)");
            return new MY3jR(this, viewInflate5);
        }
        View viewInflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.view_no_offer, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate6, "inflate(...)");
        return new XbU7b(this, viewInflate6);
    }

    public final void fIz14cTt() {
        p149eq.N1vNRFSd n1vNRFSd = this.kEFka3;
        if (n1vNRFSd != null) {
            n1vNRFSd.osx7Pl0E();
        }
        this.zigsCJW = null;
    }

    public final void gOqrBax() {
        this.unpHX = true;
        ydGaB1bU();
    }

    public final void gbFHS2(boolean z10) {
        this.c7YX1WU9 = z10;
    }

    public final Context getContext() {
        return this.i2VlO;
    }

    public final String hOK23P5() {
        return this.xnFvJEz;
    }

    public final boolean jNLC3lHE() {
        return this.lxTJQA;
    }

    public final void kOOHmYh(int i10, MerchantGameItem merchantGameItem) {
        ArrayList arrayListRjljd6i;
        Intrinsics.checkNotNullParameter(merchantGameItem, "merchantGameItem");
        p149eq.N1vNRFSd n1vNRFSd = this.kEFka3;
        if (n1vNRFSd != null && (arrayListRjljd6i = n1vNRFSd.rjljd6i()) != null) {
        }
        net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = this.lw3QOa;
        if (mY3jR != null) {
            mY3jR.notifyDataSetChanged();
        }
        p149eq.N1vNRFSd n1vNRFSd2 = this.kEFka3;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.qLLw0g();
        }
        this.ca3iT.add(i10, merchantGameItem);
        notifyDataSetChanged();
        bzHsCEa();
    }

    public final RFQ3AA8 m7KrVcu() {
        return this.zigsCJW;
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int mTWLV() {
        if (this.jac3rpKK) {
            return 0;
        }
        zlPyDfl();
        int size = (this.gzG2nSGx && this.ca3iT.isEmpty()) ? 1 : this.ca3iT.size();
        if (this.c7YX1WU9 && !this.lxTJQA) {
            size++;
        }
        return this.ytgMq + size;
    }

    public final void myMyVU(int i10, MerchantGameItem newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.ca3iT.add(i10, newData);
        notifyDataSetChanged();
        bzHsCEa();
    }

    public final void oFBLnx7(boolean z10) {
        this.jac3rpKK = z10;
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int rJCQt16(int i10) {
        if (this.c7YX1WU9 && !this.lxTJQA && i10 == getItemCount() - 1) {
            return W7Cnq5.eszJ2B0a.eszJ2B0a();
        }
        if (this.aunfN) {
            if (i10 == 0) {
                return W7Cnq5.eszJ2B0a.aXYSYCVY();
            }
            if (i10 != 1) {
                return W7Cnq5.eszJ2B0a.eLbhX59K();
            }
            return this.ca3iT.size() > 0 ? W7Cnq5.eszJ2B0a.eLbhX59K() : W7Cnq5.eszJ2B0a.ivfTYNl();
        }
        if (i10 != 0) {
            if (i10 == 1) {
                return W7Cnq5.eszJ2B0a.zDWsfFRp();
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    return W7Cnq5.eszJ2B0a.eLbhX59K();
                }
                return this.ca3iT.size() > 0 ? W7Cnq5.eszJ2B0a.eLbhX59K() : W7Cnq5.eszJ2B0a.ivfTYNl();
            }
        }
        return W7Cnq5.eszJ2B0a.aXYSYCVY();
    }

    public final MerchantGameItem rrOpSI(int i10) {
        if (i10 <= -1 || i10 >= getItemCount()) {
            return null;
        }
        return (MerchantGameItem) this.ca3iT.get(i10);
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public void sMxPLer(final RecyclerView.GMtmhHQ holder, final int i10) {
        String offerTextOverride;
        boolean zEquals;
        MerchantTasksItem merchantTasksItem;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            if (this.aunfN) {
                ((AAnYcst) holder).n84TFkA9().setText(this.i2VlO.getString(Mp.HicDZW.cashback_active_heading));
                return;
            } else if (i10 == 0) {
                ((AAnYcst) holder).n84TFkA9().setText(this.i2VlO.getString(Mp.HicDZW.cashback_new_heading));
                return;
            } else {
                if (i10 != 2) {
                    return;
                }
                ((AAnYcst) holder).n84TFkA9().setText(this.i2VlO.getString(Mp.HicDZW.cashback_active_heading));
                return;
            }
        }
        ArrayList arrayList = null;
        Zp.RFQ3AA8 rfq3aa8 = null;
        if (holder instanceof N1vNRFSd) {
            if (this.nhkrxQ) {
                return;
            }
            this.nhkrxQ = true;
            N1vNRFSd n1vNRFSd = (N1vNRFSd) holder;
            n1vNRFSd.sMxPLer().setLayoutManager(new LinearLayoutManager(this.i2VlO, 0, false));
            n1vNRFSd.sMxPLer().addItemDecoration(new p241hq.AAnYcst((int) this.i2VlO.getResources().getDimension(Kc.LNd998w.dimen_10dp)));
            n1vNRFSd.sMxPLer().setItemAnimator(new androidx.recyclerview.widget.HicDZW());
            this.qLTwSRg = new Zp.RFQ3AA8(true);
            Zp.RFQ3AA8 rfq3aa9 = this.qLTwSRg;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("newOfferVIPCashbackDataModel");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            this.kEFka3 = new p149eq.N1vNRFSd(rfq3aa8, new GU39Hcg(holder), "MerchantCashbackFragment", true);
            Context context = this.i2VlO;
            p149eq.N1vNRFSd n1vNRFSd2 = this.kEFka3;
            Intrinsics.checkNotNull(n1vNRFSd2);
            net.one97.paytm.vipcashback.adapter.MY3jR mY3jR = new net.one97.paytm.vipcashback.adapter.MY3jR(context, n1vNRFSd2, n1vNRFSd.sMxPLer(), true);
            this.lw3QOa = mY3jR;
            mY3jR.eTQUrp(1);
            n1vNRFSd.sMxPLer().setAdapter(this.lw3QOa);
            if (this.cOkM2) {
                baBvqf(true);
                return;
            }
            return;
        }
        if (!(holder instanceof LNd998w)) {
            if (holder instanceof XbU7b) {
                ((XbU7b) holder).n84TFkA9().setText(TextUtils.isEmpty(this.xnFvJEz) ? this.c7YX1WU9 ? this.i2VlO.getString(Mp.HicDZW.vip_cashback_no_my_offer_but_expired) : this.i2VlO.getString(Mp.HicDZW.vip_cashback_no_my_offer) : this.c7YX1WU9 ? this.i2VlO.getString(Mp.HicDZW.cashback_offer_tag_no_my_offer_but_expired) : this.i2VlO.getString(Mp.HicDZW.cashback_offer_tag_no_my_offer));
                return;
            }
            if (holder instanceof MY3jR) {
                ((MY3jR) holder).n84TFkA9().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        JQAVH.pXVfQS(this.njNibPNp, view);
                    }
                });
                return;
            }
            return;
        }
        LNd998w lNd998w = (LNd998w) holder;
        lNd998w.sMxPLer().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(lNd998w.sMxPLer().getContext(), Mp.LNd998w.color_222222));
        lNd998w.bsO5Vo().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(lNd998w.bsO5Vo().getContext(), Mp.LNd998w.white));
        final int i11 = i10 - this.ytgMq;
        Object obj = this.ca3iT.get(i11);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final MerchantGameItem merchantGameItem = (MerchantGameItem) obj;
        if (merchantGameItem.getCampaign() != null) {
            p149eq.MY3jR mY3jR2 = this.sRtu3PUY;
            CircularImageView circularImageViewC1pvtY = lNd998w.c1pvtY();
            CircularImageView circularImageViewEImdmIyv = lNd998w.eImdmIyv();
            p411nc.MY3jR campaign = merchantGameItem.getCampaign();
            Intrinsics.checkNotNullExpressionValue(campaign, "getCampaign(...)");
            mY3jR2.aXYSYCVY(circularImageViewC1pvtY, circularImageViewEImdmIyv, campaign);
        }
        lNd998w.nyeBEo().setVisibility(8);
        TextView textViewEgsKh = lNd998w.egsKh();
        p411nc.MY3jR campaign2 = merchantGameItem.getCampaign();
        if (campaign2 == null || (offerTextOverride = campaign2.getOfferTextOverride()) == null) {
            offerTextOverride = "";
        }
        textViewEgsKh.setText(offerTextOverride);
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR3 = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        if (mY3jR3.dUI84().equals(merchantGameItem.getGameStatus())) {
            lNd998w.fk0tr().setText(merchantGameItem.getOfferProgressConstruct());
            lNd998w.eTQUrp().setVisibility(0);
            NewHorizontalProgressTimelineView.aXYSYCVY(lNd998w.eTQUrp(), merchantGameItem.getSuccessTxnCount(), merchantGameItem.getTotalTxnCount(), 0, 4, null);
            lNd998w.mK94T().setVisibility(0);
            lNd998w.z3luKc().setText(merchantGameItem.getSuccessTxnText());
            lNd998w.jdF33N().setVisibility(8);
        } else if (mY3jR3.eszJ2B0a().equals(merchantGameItem.getGameStatus())) {
            lNd998w.fk0tr().setText(merchantGameItem.getInitializedOfferText());
            lNd998w.eTQUrp().setVisibility(8);
            lNd998w.mK94T().setVisibility(8);
            lNd998w.jdF33N().setVisibility(8);
            lNd998w.nyeBEo().setVisibility(0);
            lNd998w.wtGiK9b().setVisibility(4);
            lNd998w.n84TFkA9().setVisibility(0);
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lNd998w.n84TFkA9());
        } else if (mY3jR3.osx7Pl0E().equals(merchantGameItem.getGameStatus())) {
            lNd998w.fk0tr().setText(merchantGameItem.getInitializedOfferText());
            lNd998w.eTQUrp().setVisibility(0);
            NewHorizontalProgressTimelineView.aXYSYCVY(lNd998w.eTQUrp(), 1, merchantGameItem.getTotalTxnCount(), 0, 4, null);
            lNd998w.mK94T().setVisibility(8);
            lNd998w.jdF33N().setVisibility(8);
            lNd998w.nyeBEo().setVisibility(0);
            lNd998w.wtGiK9b().setVisibility(0);
            lNd998w.n84TFkA9().setVisibility(8);
            lNd998w.wtGiK9b().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JQAVH.oqgjooY(this.njNibPNp, i10, merchantGameItem, view);
                }
            });
        } else {
            lNd998w.eTQUrp().setVisibility(8);
            lNd998w.mK94T().setVisibility(8);
            lNd998w.jdF33N().setVisibility(0);
            if (mY3jR3.aXYSYCVY().equals(merchantGameItem.getGameStatus())) {
                lNd998w.fk0tr().setText(merchantGameItem.getGameGratificationMessage());
                ArrayList<MerchantStage> merchantStages = merchantGameItem.getMerchantStages();
                if (merchantStages != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : merchantStages) {
                        MerchantStage merchantStage = (MerchantStage) obj2;
                        ArrayList<MerchantTasksItem> tasks = merchantStage.getTasks();
                        if ((tasks != null ? tasks.size() : 0) > 0) {
                            String strEszJ2B0a = Zp.RFQ3AA8.XbU7b.eszJ2B0a.eszJ2B0a();
                            ArrayList<MerchantTasksItem> tasks2 = merchantStage.getTasks();
                            zEquals = strEszJ2B0a.equals((tasks2 == null || (merchantTasksItem = tasks2.get(0)) == null) ? null : merchantTasksItem.getRedemptionStatus());
                        } else {
                            zEquals = false;
                        }
                        if (zEquals) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList = arrayList2;
                }
                if ((arrayList != null ? arrayList.size() : 0) > 0) {
                    lNd998w.jdF33N().setText(this.i2VlO.getString(Mp.HicDZW.lbl_cashback_earned_text));
                } else {
                    lNd998w.jdF33N().setText(this.i2VlO.getString(Mp.HicDZW.lbl_cashback_pending_text));
                }
                lNd998w.jdF33N().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.i2VlO, Kc.RFQ3AA8.color_09ac63));
                lNd998w.jdF33N().setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.i2VlO, Mp.XbU7b.shape_background_green));
            } else {
                TextView textViewFk0tr = lNd998w.fk0tr();
                Context context2 = this.i2VlO;
                int i12 = Mp.HicDZW.cashback_offer_expired_on;
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                String gameExpiry = merchantGameItem.getGameExpiry();
                Intrinsics.checkNotNullExpressionValue(gameExpiry, "getGameExpiry(...)");
                textViewFk0tr.setText(context2.getString(i12, companion.egsKh(gameExpiry)));
                lNd998w.jdF33N().setText(this.i2VlO.getString(Mp.HicDZW.lbl_offer_expired));
                lNd998w.jdF33N().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.i2VlO, Kc.RFQ3AA8.color_b8c2cb));
                lNd998w.jdF33N().setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.i2VlO, Mp.XbU7b.shape_background_grey));
            }
        }
        if (Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.eszJ2B0a().equals(merchantGameItem.getGameStatus())) {
            return;
        }
        net.one97.paytm.vipcashback.utils.MY3jR mY3jR4 = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        mY3jR4.eszJ2B0a(itemView);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.htsFy(this.njNibPNp, holder, i11, view);
            }
        });
    }

    public final int sVizei() {
        return this.ytgMq;
    }

    public final void sgXstV(ArrayList newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        RFQ3AA8 rfq3aa8 = this.zigsCJW;
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp(true);
        }
        ArrayList arrayList = this.ca3iT;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : newData) {
            if (((MerchantGameItem) obj) != null) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        notifyDataSetChanged();
    }

    public final void supclA(boolean z10) {
        this.lxTJQA = z10;
    }

    public final void wZvYQ(int i10, MerchantGameItem offer) {
        Intrinsics.checkNotNullParameter(offer, "offer");
        if (i10 < 0 || this.ca3iT.size() <= i10) {
            return;
        }
        this.ca3iT.set(i10, offer);
        notifyDataSetChanged();
    }

    public final void ydGaB1bU() {
        RFQ3AA8 rfq3aa8;
        if (this.gzG2nSGx && this.aunfN && this.unpHX && (rfq3aa8 = this.zigsCJW) != null) {
            rfq3aa8.zDWsfFRp(false);
        }
    }

    public final boolean yiLiUsMh() {
        return this.c7YX1WU9;
    }

    public final void zlPyDfl() {
        if (this.aunfN) {
            this.ytgMq = 1;
        } else {
            this.ytgMq = 3;
        }
    }

    public static final void htsFy(JQAVH jqavh, final RecyclerView.GMtmhHQ gMtmhHQ, int i10, View view) {
        RFQ3AA8 rfq3aa8 = jqavh.zigsCJW;
        if (rfq3aa8 != null) {
            rfq3aa8.onItemClick(((LNd998w) gMtmhHQ).eImdmIyv(), i10);
        }
        jqavh.cn2fu(jqavh.i2VlO, "cashback_offers_merchant", "in_progress_offer_clicked", new ArrayList(), SMGb.BUK, CommonUtility.eszJ2B0a.bzHsCEa());
        gMtmhHQ.itemView.setEnabled(false);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.adapter.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.dhljW(gMtmhHQ);
            }
        }, 400L);
    }
}
