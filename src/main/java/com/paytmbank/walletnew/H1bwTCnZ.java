package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.PassbookType;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H1bwTCnZ extends RecyclerView.GU39Hcg {
    public final MY3jR gmzPK;
    public final boolean njNibPNp;
    public final List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ implements View.OnClickListener {
        public final /* synthetic */ H1bwTCnZ fdmP9GD;
        public ImageView gmzPK;
        public final View njNibPNp;
        public ImageView vo5p9AUA;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(H1bwTCnZ h1bwTCnZ, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.fdmP9GD = h1bwTCnZ;
            this.njNibPNp = view;
            this.vo5p9AUA = (ImageView) view.findViewById(IN53Wicu.icon_subwallet);
            this.zYD7SXW6 = (TextView) view.findViewById(IN53Wicu.tv_subwallet);
            this.xINpNt2d = (TextView) view.findViewById(IN53Wicu.tv_subwallet_balance);
            this.gmzPK = (ImageView) view.findViewById(IN53Wicu.iv_right);
            view.setOnClickListener(this);
        }

        public final void a(int i10) {
            ImageView imageView;
            int i11;
            AMSubWallet aMSubWallet = (AMSubWallet) this.fdmP9GD.zPJpxWz().get(i10);
            this.zYD7SXW6.setText(aMSubWallet.getDisplayName());
            this.xINpNt2d.setText(this.itemView.getContext().getString(KOcix7AQ.am_balance, p497q7.Lx1jI.asrpyB(String.valueOf(aMSubWallet.getBalance()))));
            this.vo5p9AUA.setImageResource(this.fdmP9GD.rjljd6i(aMSubWallet.getSubWalletType()));
            if (this.fdmP9GD.q1ORKN()) {
                imageView = this.gmzPK;
                i11 = 8;
            } else {
                imageView = this.gmzPK;
                i11 = 0;
            }
            imageView.setVisibility(i11);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.fdmP9GD.qLLw0g().a(getAdapterPosition());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(int i10);
    }

    public H1bwTCnZ(boolean z10, List list, MY3jR listener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = z10;
        this.vo5p9AUA = list;
        this.gmzPK = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(UpCEL.item_wallet_balances, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AAnYcst(this, viewInflate);
    }

    public final boolean q1ORKN() {
        return this.njNibPNp;
    }

    public final MY3jR qLLw0g() {
        return this.gmzPK;
    }

    public final int rjljd6i(int i10) {
        if (i10 == PassbookType.PAYTM_WALLET.getValue()) {
            return VxC6IxVA.ic_wallet_bal_copy;
        }
        if (i10 == PassbookType.FOOD_WALLET.getValue()) {
            return VxC6IxVA.am_ic_food_wallet;
        }
        if (i10 == PassbookType.GIFT_CARDS.getValue()) {
            return VxC6IxVA.am_ic_gift_wallet;
        }
        if (i10 == PassbookType.TOLL.getValue()) {
            return VxC6IxVA.am_ic_toll_wallet;
        }
        if (i10 == PassbookType.GIFT_VOUCHER.getValue()) {
            return VxC6IxVA.uam_ic_gift_voucher;
        }
        if (i10 == PassbookType.ALLOWALANCE_WALLET.getValue()) {
            return VxC6IxVA.am_allowance_wallet;
        }
        if (i10 == PassbookType.REMITTANCE.getValue()) {
            return VxC6IxVA.am_remittence_wallet;
        }
        if (i10 == PassbookType.FUEL_WALLET.getValue()) {
            return VxC6IxVA.am_fuel_subwallet;
        }
        return i10 == PassbookType.COMMUNICATION_WALLET.getValue() ? VxC6IxVA.am_communication_wallet : VxC6IxVA.am_default_wallet;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a(i10);
    }

    public final List zPJpxWz() {
        return this.vo5p9AUA;
    }
}
