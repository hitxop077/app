package net.one97.paytm.coins.adapter;

import Mp.GU39Hcg;
import Mp.HicDZW;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends RecyclerView.GU39Hcg implements p682wc.MY3jR {
    public LayoutInflater fdmP9GD;
    public final int gmzPK;
    public InterfaceC1604MY3jR njNibPNp;
    public final int vo5p9AUA;
    public ArrayList xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final LottieAnimationView njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.njNibPNp = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.pendingPointLottie);
        }

        public final LottieAnimationView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.coins.adapter.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1604MY3jR {
        void n84TFkA9(int i10, p653vc.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR fdmP9GD;
        public final TextView gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final ConstraintLayout xINpNt2d;
        public final View zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(MY3jR mY3jR, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.fdmP9GD = mY3jR;
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.iv_pending_icon);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.njNibPNp = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.tv_amount_label);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.tv_receive_type_label);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.iv_bottom_separator);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.view.View");
            this.zYD7SXW6 = viewFindViewById4;
            View viewFindViewById5 = view.findViewById(Mp.W7Cnq5.pendingItemRootLayout);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            this.xINpNt2d = (ConstraintLayout) viewFindViewById5;
        }

        public static final void sMxPLer(MY3jR mY3jR, int i10, p653vc.N1vNRFSd n1vNRFSd, View view) {
            mY3jR.zPJpxWz().n84TFkA9(i10, n1vNRFSd);
        }

        public final void bsO5Vo(final p653vc.N1vNRFSd loyaltyModel, final int i10) {
            String displayName;
            String offerIconImage;
            Intrinsics.checkNotNullParameter(loyaltyModel, "loyaltyModel");
            p653vc.LNd998w extendInfo = loyaltyModel.getExtendInfo();
            String strDhljW = "";
            if (extendInfo != null && (offerIconImage = extendInfo.getOfferIconImage()) != null && URLUtil.isValidUrl(offerIconImage)) {
                strDhljW = StringsKt.trim((CharSequence) offerIconImage).toString();
            }
            if (strDhljW == null || strDhljW.length() == 0) {
                strDhljW = Tp.N1vNRFSd.eszJ2B0a.dhljW();
            }
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.njNibPNp.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), strDhljW, null, 2, null).oZ7qYn(), this.njNibPNp, null, 2, null);
            String accountingAmount = loyaltyModel.getAccountingAmount();
            if (accountingAmount == null || StringsKt.isBlank(accountingAmount)) {
                this.vo5p9AUA.setVisibility(4);
            } else {
                TextView textView = this.vo5p9AUA;
                Context context2 = this.itemView.getContext();
                int i11 = HicDZW.coins_closing_balance_pts;
                String accountingAmount2 = loyaltyModel.getAccountingAmount();
                Intrinsics.checkNotNull(accountingAmount2);
                textView.setText("+ " + context2.getString(i11, p682wc.LNd998w.eszJ2B0a(Double.parseDouble(accountingAmount2))));
                this.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.black));
            }
            p653vc.LNd998w extendInfo2 = loyaltyModel.getExtendInfo();
            if (extendInfo2 != null && (displayName = extendInfo2.getDisplayName()) != null) {
                this.gmzPK.setText(displayName);
            }
            ConstraintLayout constraintLayout = this.xINpNt2d;
            final MY3jR mY3jR2 = this.fdmP9GD;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.adapter.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.RFQ3AA8.sMxPLer(mY3jR2, i10, loyaltyModel, view);
                }
            });
        }
    }

    public MY3jR(InterfaceC1604MY3jR itemOperationsListener) {
        Intrinsics.checkNotNullParameter(itemOperationsListener, "itemOperationsListener");
        this.njNibPNp = itemOperationsListener;
        this.vo5p9AUA = 1;
        this.gmzPK = 2;
        this.xINpNt2d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.zYD7SXW6 ? this.xINpNt2d.size() + 1 : this.xINpNt2d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return (!this.zYD7SXW6 || i10 < this.xINpNt2d.size()) ? this.vo5p9AUA : this.gmzPK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof RFQ3AA8) {
            Object obj = this.xINpNt2d.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((RFQ3AA8) holder).bsO5Vo((p653vc.N1vNRFSd) obj, i10);
            return;
        }
        if (holder instanceof AAnYcst) {
            LottieAnimationView lottieAnimationViewN84TFkA9 = ((AAnYcst) holder).n84TFkA9();
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewN84TFkA9, "<get-pendingPointLottie>(...)");
            qLLw0g(lottieAnimationViewN84TFkA9, Boolean.TRUE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.fdmP9GD = LayoutInflater.from(parent.getContext());
        LayoutInflater layoutInflater = null;
        if (i10 == this.gmzPK) {
            LayoutInflater layoutInflater2 = this.fdmP9GD;
            if (layoutInflater2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInflater");
            } else {
                layoutInflater = layoutInflater2;
            }
            View viewInflate = layoutInflater.inflate(GU39Hcg.points_progress_bar, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AAnYcst(viewInflate);
        }
        LayoutInflater layoutInflater3 = this.fdmP9GD;
        if (layoutInflater3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInflater");
        } else {
            layoutInflater = layoutInflater3;
        }
        View viewInflate2 = layoutInflater.inflate(GU39Hcg.coins_pending_item_layout, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new RFQ3AA8(this, viewInflate2);
    }

    public void qLLw0g(LottieAnimationView lottieAnimationView, Boolean bool) {
        p682wc.MY3jR.C2315MY3jR.eszJ2B0a(this, lottieAnimationView, bool);
    }

    public final void rjljd6i(boolean z10) {
        this.zYD7SXW6 = z10;
    }

    public final void updateData(ArrayList pendingList) {
        Intrinsics.checkNotNullParameter(pendingList, "pendingList");
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new ArrayList();
        }
        this.xINpNt2d.addAll(pendingList);
        notifyDataSetChanged();
    }

    public final InterfaceC1604MY3jR zPJpxWz() {
        return this.njNibPNp;
    }
}
