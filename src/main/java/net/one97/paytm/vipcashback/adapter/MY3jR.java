package net.one97.paytm.vipcashback.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends AAnYcst {
    public final LayoutInflater bBHqyf;
    public final boolean ca3iT;
    public final Context i2VlO;
    public final int xnFvJEz;
    public final p149eq.N1vNRFSd zigsCJW;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2086MY3jR extends RecyclerView.GMtmhHQ implements p179fq.RFQ3AA8 {
        public RelativeLayout dNE3s;
        public View fdmP9GD;
        public TextView gmzPK;
        public final /* synthetic */ MY3jR i2VlO;
        public CircularImageView njNibPNp;
        public LottieAnimationView pz7TsV;
        public TextView vo5p9AUA;
        public RelativeLayout vskcqLTQ;
        public LottieAnimationView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2086MY3jR(MY3jR mY3jR, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i2VlO = mY3jR;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.offer_type_iv);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type net.one97.paytm.common.widgets.CircularImageView");
            this.njNibPNp = (CircularImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(Mp.W7Cnq5.cashback_offer_txt);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(Mp.W7Cnq5.offer_desc);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(Mp.W7Cnq5.activate_offer);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(Mp.W7Cnq5.activateLoader);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            this.xINpNt2d = (LottieAnimationView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(Mp.W7Cnq5.new_offer_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(Mp.W7Cnq5.rl_activated_offer);
            Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type android.widget.RelativeLayout");
            this.vskcqLTQ = (RelativeLayout) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(Mp.W7Cnq5.activate_loader_sparcle);
            Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
            this.pz7TsV = (LottieAnimationView) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(Mp.W7Cnq5.offer_rl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dNE3s = (RelativeLayout) viewFindViewById9;
        }

        @Override // p179fq.RFQ3AA8
        public void aXYSYCVY(NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (error.getStatusCode() == 400 || error.getStatusCode() == 404) {
                p497q7.Lx1jI.iu8f9oI(this.i2VlO.getContext(), "", error.getAlertMessage());
                return;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Context context = this.i2VlO.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            CommonMethods.Companion.e13FQ6(companion, error, (AppCompatActivity) context, null, null, 12, null);
        }

        public final RelativeLayout bsO5Vo() {
            return this.dNE3s;
        }

        @Override // p179fq.RFQ3AA8
        public void eLbhX59K(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.vo5p9AUA.setText(msg);
        }

        @Override // p179fq.RFQ3AA8
        public void jAM6dcNA(String str, boolean z10) {
            CommonMethods.eszJ2B0a.o2Yc6s8(this.i2VlO.getContext(), this.njNibPNp, z10, str);
        }

        @Override // p179fq.RFQ3AA8
        public View mTWLV() {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return itemView;
        }

        public final TextView n84TFkA9() {
            return this.vo5p9AUA;
        }

        @Override // p179fq.RFQ3AA8
        public void oZ7qYn(View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            this.zYD7SXW6.setOnClickListener(onClickListener);
        }

        @Override // p179fq.RFQ3AA8
        public void osx7Pl0E() {
            this.zYD7SXW6.setVisibility(4);
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.xINpNt2d);
        }

        @Override // p179fq.RFQ3AA8
        public void q1ORKN() {
            this.vskcqLTQ.setVisibility(0);
            CommonMethods.eszJ2B0a.fDw2PHn(this.pz7TsV);
            this.zYD7SXW6.setVisibility(4);
        }

        @Override // p179fq.RFQ3AA8
        public void qLLw0g(IJRPaytmDataModel offer) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.itemView.setTag(offer);
        }

        @Override // p179fq.RFQ3AA8
        public void rjljd6i(String offerSubMsg) {
            Intrinsics.checkNotNullParameter(offerSubMsg, "offerSubMsg");
            this.gmzPK.setText(offerSubMsg);
        }

        public final TextView sMxPLer() {
            return this.gmzPK;
        }

        @Override // p179fq.RFQ3AA8
        public void uTIfLNK0(String str, boolean z10) {
            CommonMethods.eszJ2B0a.rE2D9ww(this.i2VlO.getContext(), str, this.dNE3s, z10, Mp.N1vNRFSd.cashback_new_offer_list_item_height, this.i2VlO.wtGiK9b());
        }

        @Override // p179fq.RFQ3AA8
        public void uYRSwDm() {
            this.vskcqLTQ.setVisibility(8);
            CommonMethods.eszJ2B0a.fJF5ikJ(this.pz7TsV);
            this.pz7TsV.setVisibility(4);
            this.zYD7SXW6.setVisibility(0);
        }

        @Override // p179fq.RFQ3AA8
        public void yxejkub() {
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.xINpNt2d);
            this.zYD7SXW6.setVisibility(0);
        }

        @Override // p179fq.RFQ3AA8
        public void zDWsfFRp(View.OnClickListener onClickListener) {
            Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
            this.fdmP9GD.setOnClickListener(onClickListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Context context, p149eq.N1vNRFSd mPresenter, RecyclerView list, boolean z10) {
        super(list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(list, "list");
        this.i2VlO = context;
        this.zigsCJW = mPresenter;
        this.ca3iT = z10;
        this.bBHqyf = LayoutInflater.from(context);
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public RecyclerView.GMtmhHQ c1pvtY(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = this.bBHqyf.inflate(Mp.GU39Hcg.cashback_new_offer_card_layoutv2, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C2086MY3jR(this, viewInflate);
    }

    public final Context getContext() {
        return this.i2VlO;
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int mTWLV() {
        return this.zigsCJW.oZ7qYn();
    }

    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public int rJCQt16(int i10) {
        if (i10 <= this.zigsCJW.oZ7qYn()) {
            return this.xnFvJEz;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.vipcashback.adapter.AAnYcst
    public void sMxPLer(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2086MY3jR c2086MY3jR = (C2086MY3jR) holder;
        if (this.ca3iT) {
            c2086MY3jR.itemView.setLayoutParams(new FrameLayout.LayoutParams(this.i2VlO.getResources().getDimensionPixelSize(Kc.LNd998w.dimen_320dp), -2));
            net.one97.paytm.referral.utility.RFQ3AA8.ivfTYNl(c2086MY3jR.n84TFkA9(), 2);
            net.one97.paytm.referral.utility.RFQ3AA8.ivfTYNl(c2086MY3jR.sMxPLer(), 2);
        } else {
            c2086MY3jR.itemView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            net.one97.paytm.referral.utility.RFQ3AA8.zDWsfFRp(c2086MY3jR.n84TFkA9());
            net.one97.paytm.referral.utility.RFQ3AA8.zDWsfFRp(c2086MY3jR.sMxPLer());
        }
        c2086MY3jR.bsO5Vo().setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.i2VlO, Mp.XbU7b.cashback_default_background));
        this.zigsCJW.q1ORKN(i10, (p179fq.RFQ3AA8) holder);
    }

    public final boolean wtGiK9b() {
        return this.ca3iT;
    }
}
