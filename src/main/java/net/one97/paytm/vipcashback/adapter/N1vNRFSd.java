package net.one97.paytm.vipcashback.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.RoboTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.MerchantGameItem;
import net.one97.paytm.common.entity.vipcashback.MerchantStage;
import net.one97.paytm.common.entity.vipcashback.MerchantTasksItem;
import net.one97.paytm.common.entity.vipcashback.MyOfferBusinessUIObj;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.vipcashback.activity.MerchantCashbackOfferDetailActivity;
import net.one97.paytm.vipcashback.widget.MerchantProgressTimelineView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd extends RecyclerView.GU39Hcg {
    public int gmzPK;
    public final Context njNibPNp;
    public final MerchantGameItem vo5p9AUA;
    public final int xINpNt2d;
    public ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public View fdmP9GD;
        public ImageView gmzPK;
        public RoboTextView njNibPNp;
        public LinearLayout vo5p9AUA;
        public final /* synthetic */ N1vNRFSd vskcqLTQ;
        public ImageView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(N1vNRFSd n1vNRFSd, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vskcqLTQ = n1vNRFSd;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.tv_stage_title);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.paytm.utility.RoboTextView");
            this.njNibPNp = (RoboTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.lyt_gratification);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.vo5p9AUA = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.iv_status_icon);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
            this.gmzPK = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.tv_title);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.iv_arrow);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
            this.xINpNt2d = (ImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(Mp.W7Cnq5.status_line);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.view.View");
            this.fdmP9GD = viewFindViewById6;
        }

        public final ImageView bsO5Vo() {
            return this.gmzPK;
        }

        public final TextView c1pvtY() {
            return this.zYD7SXW6;
        }

        public final RoboTextView eImdmIyv() {
            return this.njNibPNp;
        }

        public final View mK94T() {
            return this.fdmP9GD;
        }

        public final ImageView n84TFkA9() {
            return this.xINpNt2d;
        }

        public final LinearLayout sMxPLer() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public TextView fdmP9GD;
        public RoboTextView gmzPK;
        public ImageView njNibPNp;
        public final /* synthetic */ N1vNRFSd pz7TsV;
        public RoboTextView vo5p9AUA;
        public ImageView vskcqLTQ;
        public LinearLayout xINpNt2d;
        public MerchantProgressTimelineView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(N1vNRFSd n1vNRFSd, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.pz7TsV = n1vNRFSd;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.iv_status_icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.njNibPNp = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.tv_stage_title);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type com.paytm.utility.RoboTextView");
            this.vo5p9AUA = (RoboTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_transaction_count);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type com.paytm.utility.RoboTextView");
            this.gmzPK = (RoboTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.progress_timeline);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type net.one97.paytm.vipcashback.widget.MerchantProgressTimelineView");
            this.zYD7SXW6 = (MerchantProgressTimelineView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.lyt_gratification);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.xINpNt2d = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(Mp.W7Cnq5.tv_title);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
            this.fdmP9GD = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(Mp.W7Cnq5.iv_arrow);
            Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.ImageView");
            this.vskcqLTQ = (ImageView) viewFindViewById7;
        }

        public final ImageView bsO5Vo() {
            return this.njNibPNp;
        }

        public final MerchantProgressTimelineView c1pvtY() {
            return this.zYD7SXW6;
        }

        public final TextView eImdmIyv() {
            return this.fdmP9GD;
        }

        public final RoboTextView eTQUrp() {
            return this.gmzPK;
        }

        public final RoboTextView mK94T() {
            return this.vo5p9AUA;
        }

        public final ImageView n84TFkA9() {
            return this.vskcqLTQ;
        }

        public final LinearLayout sMxPLer() {
            return this.xINpNt2d;
        }
    }

    public N1vNRFSd(Context context, MerchantGameItem merchantGameItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(merchantGameItem, "merchantGameItem");
        this.njNibPNp = context;
        this.vo5p9AUA = merchantGameItem;
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = 1;
        this.gmzPK = (int) (((double) p497q7.Lx1jI.qTUhfZ((Activity) context)) * 0.8d);
        qLLw0g(this.zYD7SXW6, merchantGameItem);
    }

    public static final void rJCQt16(N1vNRFSd n1vNRFSd, MyOfferBusinessUIObj myOfferBusinessUIObj, View view) {
        MerchantStage stage;
        if (!(n1vNRFSd.njNibPNp instanceof MerchantCashbackOfferDetailActivity) || (stage = myOfferBusinessUIObj.getStage()) == null) {
            return;
        }
        ((MerchantCashbackOfferDetailActivity) n1vNRFSd.njNibPNp).wF4dOnYr(stage);
    }

    public static final void uTIfLNK0(N1vNRFSd n1vNRFSd, MerchantStage merchantStage, View view) {
        Context context = n1vNRFSd.njNibPNp;
        if (context instanceof MerchantCashbackOfferDetailActivity) {
            Intrinsics.checkNotNull(merchantStage);
            ((MerchantCashbackOfferDetailActivity) context).wF4dOnYr(merchantStage);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.getTotalTxnCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.xINpNt2d;
    }

    public final void mTWLV(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        Intrinsics.checkNotNull(gMtmhHQ, "null cannot be cast to non-null type net.one97.paytm.vipcashback.adapter.MerchantCashbackMyOffersDetailProgressAdapter.ViewHolderTransctionBased");
        AAnYcst aAnYcst = (AAnYcst) gMtmhHQ;
        MerchantGameItem merchantGameItem = this.vo5p9AUA;
        if (merchantGameItem != null) {
            Object obj = this.zYD7SXW6.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final MyOfferBusinessUIObj myOfferBusinessUIObj = (MyOfferBusinessUIObj) obj;
            if (i10 == merchantGameItem.getSuccessTxnCount() - 1) {
                aAnYcst.mK94T().setBackgroundResource(Kc.RFQ3AA8.color_e2ebee);
                aAnYcst.mK94T().setVisibility(0);
                aAnYcst.bsO5Vo().setImageResource(Mp.XbU7b.success_themed);
            } else if (i10 < merchantGameItem.getSuccessTxnCount() - 1) {
                aAnYcst.mK94T().setBackgroundResource(Kc.RFQ3AA8.color_21c17a);
                aAnYcst.mK94T().setVisibility(0);
                aAnYcst.bsO5Vo().setImageResource(Mp.XbU7b.success_themed);
            } else {
                aAnYcst.bsO5Vo().setPadding(0, (int) this.njNibPNp.getResources().getDimension(Mp.N1vNRFSd.dimen_2dp), 0, 0);
                aAnYcst.mK94T().setBackgroundResource(Kc.RFQ3AA8.color_e2ebee);
                aAnYcst.mK94T().setVisibility(0);
                aAnYcst.bsO5Vo().setImageResource(Mp.XbU7b.avatar_top_icon_background);
                aAnYcst.bsO5Vo().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(aAnYcst.bsO5Vo().getContext(), Mp.LNd998w.timeline_white));
            }
            if (i10 == getItemCount() - 1) {
                aAnYcst.mK94T().setVisibility(8);
            }
            aAnYcst.eImdmIyv().setText(myOfferBusinessUIObj.getTitle());
            aAnYcst.n84TFkA9().setVisibility(8);
            if (!myOfferBusinessUIObj.getIsGratificationMessageVisible() || TextUtils.isEmpty(myOfferBusinessUIObj.getGratificationMessage())) {
                aAnYcst.sMxPLer().setVisibility(8);
                return;
            }
            aAnYcst.sMxPLer().setVisibility(0);
            aAnYcst.c1pvtY().setText(myOfferBusinessUIObj.getGratificationMessage());
            if (StringsKt.equals(Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.aXYSYCVY(), myOfferBusinessUIObj.getStageStatus(), true)) {
                aAnYcst.sMxPLer().setBackgroundResource(Mp.XbU7b.bg_rectangle_e2ebee);
                aAnYcst.n84TFkA9().setVisibility(0);
                if (myOfferBusinessUIObj.getIsGratificationProcessed()) {
                    TextView textViewC1pvtY = aAnYcst.c1pvtY();
                    Context context = this.njNibPNp;
                    int i11 = Mp.LNd998w.color_00c673;
                    textViewC1pvtY.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
                    aAnYcst.n84TFkA9().setImageResource(Mp.XbU7b.arrow_right);
                    aAnYcst.n84TFkA9().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(aAnYcst.n84TFkA9().getContext(), i11));
                } else {
                    aAnYcst.c1pvtY().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, Kc.RFQ3AA8.color_f5a109));
                    aAnYcst.n84TFkA9().setImageResource(Mp.XbU7b.arrow_right);
                    aAnYcst.n84TFkA9().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(aAnYcst.n84TFkA9().getContext(), Mp.LNd998w.mustard_yellow));
                }
            } else {
                aAnYcst.sMxPLer().setBackgroundResource(Mp.XbU7b.bg_rectangle_666666);
                aAnYcst.c1pvtY().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, Kc.RFQ3AA8.color_999999));
                aAnYcst.n84TFkA9().setVisibility(8);
            }
            if (TextUtils.isEmpty(myOfferBusinessUIObj.getRedemptionText())) {
                return;
            }
            aAnYcst.sMxPLer().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.rJCQt16(this.njNibPNp, myOfferBusinessUIObj, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i10) == this.xINpNt2d) {
            mTWLV(holder, i10);
            return;
        }
        MY3jR mY3jR = (MY3jR) holder;
        final MerchantStage merchantStage = this.vo5p9AUA.getMerchantStages().get(i10);
        mY3jR.mK94T().setText(merchantStage.getStageScreenConstruct1());
        Zp.RFQ3AA8.GU39Hcg.MY3jR mY3jR2 = Zp.RFQ3AA8.GU39Hcg.eszJ2B0a;
        if (mY3jR2.dUI84().equals(merchantStage.getStageStatus())) {
            mY3jR.eTQUrp().setVisibility(0);
            mY3jR.c1pvtY().setVisibility(0);
            mY3jR.eTQUrp().setText(merchantStage.getStageSuccessTxnCount() + "/" + merchantStage.getStageTotalTxnCount());
            mY3jR.c1pvtY().eszJ2B0a(this.gmzPK, merchantStage.getStageSuccessTxnCount(), merchantStage.getStageTotalTxnCount());
            mY3jR.mK94T().setFontType(3);
        } else {
            mY3jR.eTQUrp().setVisibility(8);
            mY3jR.c1pvtY().setVisibility(8);
            mY3jR.mK94T().setFontType(2);
        }
        mY3jR.n84TFkA9().setVisibility(8);
        if (TextUtils.isEmpty(merchantStage.getStageGratificationText())) {
            mY3jR.sMxPLer().setVisibility(8);
            return;
        }
        mY3jR.sMxPLer().setVisibility(0);
        mY3jR.eImdmIyv().setText(merchantStage.getStageGratificationText());
        if (!mY3jR2.aXYSYCVY().equals(merchantStage.getStageStatus())) {
            mY3jR.bsO5Vo().setImageResource(Mp.XbU7b.avatar_top_icon_background);
            mY3jR.bsO5Vo().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(mY3jR.bsO5Vo().getContext(), Mp.LNd998w.timeline_white));
            mY3jR.sMxPLer().setBackgroundResource(Mp.XbU7b.bg_rectangle_10_666666);
            mY3jR.eImdmIyv().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, Kc.RFQ3AA8.color_999999));
            mY3jR.sMxPLer().setOnClickListener(null);
            return;
        }
        mY3jR.bsO5Vo().setImageResource(Mp.XbU7b.success_themed);
        mY3jR.sMxPLer().setBackgroundResource(Mp.XbU7b.bg_rectangle_e2ebee);
        ArrayList<MerchantTasksItem> tasks = merchantStage.getTasks();
        MerchantTasksItem merchantTasksItem = tasks != null ? tasks.get(0) : null;
        if (TextUtils.isEmpty(merchantTasksItem != null ? merchantTasksItem.getRedemptionText() : null)) {
            return;
        }
        mY3jR.n84TFkA9().setVisibility(0);
        if (merchantTasksItem != null ? merchantTasksItem.isGratificationProcessed() : false) {
            TextView textViewEImdmIyv = mY3jR.eImdmIyv();
            Context context = this.njNibPNp;
            int i11 = Mp.LNd998w.color_00c673;
            textViewEImdmIyv.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i11));
            mY3jR.n84TFkA9().setImageResource(Mp.XbU7b.arrow_right);
            mY3jR.n84TFkA9().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(mY3jR.n84TFkA9().getContext(), i11));
        } else {
            mY3jR.eImdmIyv().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, Kc.RFQ3AA8.color_f5a109));
            mY3jR.n84TFkA9().setImageResource(Mp.XbU7b.arrow_right);
            mY3jR.n84TFkA9().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(mY3jR.n84TFkA9().getContext(), Mp.LNd998w.mustard_yellow));
        }
        mY3jR.sMxPLer().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.uTIfLNK0(this.njNibPNp, merchantStage, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == this.xINpNt2d) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.merchant_cashback_my_offers_detail_transaction_based, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new AAnYcst(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.merchant_cashback_my_offers_detail_progress_item, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new MY3jR(this, viewInflate2);
    }

    public final String q1ORKN(int i10) {
        int i11 = i10 + 1;
        int i12 = i11 % 10;
        int i13 = i11 % 100;
        if (i12 == 1 && i13 != 11) {
            return i11 + "st";
        }
        if (i12 == 2 && i13 != 12) {
            return i11 + "nd";
        }
        if (i12 != 3 || i13 == 13) {
            return i11 + "th";
        }
        return i11 + "rd";
    }

    public final void qLLw0g(ArrayList arrayList, MerchantGameItem merchantGameItem) {
        MerchantTasksItem merchantTasksItem;
        MerchantTasksItem merchantTasksItem2;
        MerchantTasksItem merchantTasksItem3;
        MerchantStage merchantStage = merchantGameItem.getMerchantStages().get(0);
        int stageTotalTxnCount = merchantStage.getStageTotalTxnCount();
        String offerKeyword = merchantGameItem.getCampaign().getOfferKeyword();
        Intrinsics.checkNotNullExpressionValue(offerKeyword, "getOfferKeyword(...)");
        String strReplace$default = StringsKt.replace$default(offerKeyword, SDKConstants.Amount_KEY, "", false, 4, (Object) null);
        int totalTxnCount = merchantGameItem.getTotalTxnCount();
        int i10 = 0;
        for (int i11 = 0; i11 < totalTxnCount; i11++) {
            MyOfferBusinessUIObj myOfferBusinessUIObj = new MyOfferBusinessUIObj();
            myOfferBusinessUIObj.setTitle(q1ORKN(i11) + " " + strReplace$default);
            if (i11 == stageTotalTxnCount - 1) {
                myOfferBusinessUIObj.setGratificationMessageVisible(true);
                ArrayList<MerchantTasksItem> tasks = merchantStage.getTasks();
                myOfferBusinessUIObj.setGratificationProcessed((tasks == null || (merchantTasksItem3 = tasks.get(0)) == null) ? false : merchantTasksItem3.isGratificationProcessed());
                ArrayList<MerchantTasksItem> tasks2 = merchantStage.getTasks();
                String rrnNo = null;
                myOfferBusinessUIObj.setRedemptionText((tasks2 == null || (merchantTasksItem2 = tasks2.get(0)) == null) ? null : merchantTasksItem2.getRedemptionText());
                myOfferBusinessUIObj.setStageStatus(merchantStage.getStageStatus());
                myOfferBusinessUIObj.setStage(merchantStage);
                if (!TextUtils.isEmpty(merchantStage.getStageGratificationText())) {
                    myOfferBusinessUIObj.setGratificationMessage(merchantStage.getStageGratificationText());
                    ArrayList<MerchantTasksItem> tasks3 = merchantStage.getTasks();
                    if (tasks3 != null && (merchantTasksItem = tasks3.get(0)) != null) {
                        rrnNo = merchantTasksItem.getRrnNo();
                    }
                    myOfferBusinessUIObj.setRrnNo(rrnNo);
                }
                if (i10 < merchantGameItem.getMerchantStages().size() - 1) {
                    i10++;
                    merchantStage = merchantGameItem.getMerchantStages().get(i10);
                    stageTotalTxnCount += merchantStage.getStageTotalTxnCount();
                }
            } else {
                myOfferBusinessUIObj.setGratificationMessageVisible(false);
            }
            arrayList.add(myOfferBusinessUIObj);
        }
    }
}
