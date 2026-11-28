package net.one97.paytm.passbook.uthdetails.adapter;

import Hg.AmountDto;
import Hg.CurrencyConversionDetailsDto;
import Hg.RefundOrOriginalPaymentDetailsDto;
import Mg.AXWzg4r;
import Mg.Gyx10a;
import Mg.NUIvmoc;
import Mg.O5Z56VT6;
import Mg.VI3TfJlk;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI extends RecyclerView.GU39Hcg {
    public ArrayList fdmP9GD;
    public ArrayList gmzPK;
    public final Bv3FS njNibPNp;
    public final O5Z56VT6 vo5p9AUA;
    public ArrayList xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p111di.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // p111di.RFQ3AA8
        public void eszJ2B0a(RefundOrOriginalPaymentDetailsDto refundDetail) {
            Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
            Lx1jI.this.njNibPNp.eszJ2B0a(refundDetail);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ Lx1jI njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Lx1jI lx1jI, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = lx1jI;
        }
    }

    public Lx1jI(Bv3FS listener, O5Z56VT6 bottomSheetModel) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(bottomSheetModel, "bottomSheetModel");
        this.njNibPNp = listener;
        this.vo5p9AUA = bottomSheetModel;
        this.gmzPK = new ArrayList();
        this.zYD7SXW6 = true;
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = new ArrayList();
        NUIvmoc nUIvmocEszJ2B0a = bottomSheetModel.eszJ2B0a();
        if (nUIvmocEszJ2B0a instanceof AXWzg4r) {
            NUIvmoc nUIvmocEszJ2B0a2 = bottomSheetModel.eszJ2B0a();
            Intrinsics.checkNotNull(nUIvmocEszJ2B0a2, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.UTHDetailsBottomSheetRefundItem");
            this.gmzPK = ((AXWzg4r) nUIvmocEszJ2B0a2).getRefundDetails();
            NUIvmoc nUIvmocEszJ2B0a3 = bottomSheetModel.eszJ2B0a();
            Intrinsics.checkNotNull(nUIvmocEszJ2B0a3, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.UTHDetailsBottomSheetRefundItem");
            this.zYD7SXW6 = ((AXWzg4r) nUIvmocEszJ2B0a3).isViewDetailsCtaEnabled();
            return;
        }
        if (nUIvmocEszJ2B0a instanceof Gyx10a) {
            NUIvmoc nUIvmocEszJ2B0a4 = bottomSheetModel.eszJ2B0a();
            Intrinsics.checkNotNull(nUIvmocEszJ2B0a4, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.UTHDetailsBottomSheetCurrencyConversionItem");
            this.xINpNt2d = CollectionsKt.arrayListOf(((Gyx10a) nUIvmocEszJ2B0a4).getCurrencyConversionDetails());
        } else if (nUIvmocEszJ2B0a instanceof VI3TfJlk) {
            NUIvmoc nUIvmocEszJ2B0a5 = bottomSheetModel.eszJ2B0a();
            Intrinsics.checkNotNull(nUIvmocEszJ2B0a5, "null cannot be cast to non-null type net.one97.paytm.passbook.beans.uth.UTHDetailsBottomSheetChargesDetailItem");
            this.fdmP9GD = ((VI3TfJlk) nUIvmocEszJ2B0a5).getAmountDetails();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size() + this.xINpNt2d.size() + this.fdmP9GD.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.vo5p9AUA.aXYSYCVY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof p111di.N1vNRFSd) {
            Object obj = this.gmzPK.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((p111di.N1vNRFSd) holder).bsO5Vo((RefundOrOriginalPaymentDetailsDto) obj, this.zYD7SXW6);
        } else if (holder instanceof p111di.AAnYcst) {
            ((p111di.AAnYcst) holder).n84TFkA9((CurrencyConversionDetailsDto) this.xINpNt2d.get(i10));
        } else if (holder instanceof p111di.MY3jR) {
            ((p111di.MY3jR) holder).n84TFkA9((AmountDto) this.fdmP9GD.get(i10));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i10 == 0) {
            di.N1vNRFSd.MY3jR mY3jR = p111di.N1vNRFSd.xINpNt2d;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR.eszJ2B0a(layoutInflaterFrom, parent, new AAnYcst());
        }
        if (i10 == 1) {
            di.AAnYcst.MY3jR mY3jR2 = p111di.AAnYcst.pz7TsV;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR2.eszJ2B0a(layoutInflaterFrom, parent);
        }
        if (i10 != 2) {
            View viewInflate = layoutInflaterFrom.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new MY3jR(this, viewInflate);
        }
        p111di.MY3jR.C1316MY3jR c1316MY3jR = p111di.MY3jR.zYD7SXW6;
        Intrinsics.checkNotNull(layoutInflaterFrom);
        return c1316MY3jR.eszJ2B0a(layoutInflaterFrom, parent);
    }
}
