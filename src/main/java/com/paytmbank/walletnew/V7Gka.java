package com.paytmbank.walletnew;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class V7Gka extends RVhqXS {
    public boolean gmzPK;
    public final x0 njNibPNp;
    public final UHllT vo5p9AUA;
    public final Map zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final V0 njNibPNp;
        public final /* synthetic */ V7Gka vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(V7Gka v7Gka, V0 binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = v7Gka;
            this.njNibPNp = binding;
        }
    }

    public V7Gka(x0 x0Var, UHllT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = x0Var;
        this.vo5p9AUA = listener;
        this.gmzPK = true;
        this.zYD7SXW6 = new LinkedHashMap();
    }

    public static final void eImdmIyv(V7Gka v7Gka, int i10, RecyclerView.GMtmhHQ gMtmhHQ) {
        if (v7Gka.zYD7SXW6.containsKey(Integer.valueOf(i10))) {
            v7Gka.nyeBEo(i10);
        }
        View viewInflate = LayoutInflater.from(gMtmhHQ.itemView.getContext()).inflate(UpCEL.am_overlay_view, (ViewGroup) null);
        View view = gMtmhHQ.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView(viewInflate, new ViewGroup.LayoutParams(gMtmhHQ.itemView.getWidth(), gMtmhHQ.itemView.getHeight()));
        v7Gka.zYD7SXW6.put(Integer.valueOf(i10), viewInflate);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof Xuk0Xw) {
            Xuk0Xw xuk0Xw = (Xuk0Xw) holder;
            Object item = getItem(xuk0Xw.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            xuk0Xw.egsKh(item);
            return;
        }
        if (holder instanceof S42ndFj) {
            S42ndFj s42ndFj = (S42ndFj) holder;
            Object item2 = getItem(s42ndFj.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(item2, "getItem(...)");
            s42ndFj.ceTXybVl(item2, this.gmzPK);
            return;
        }
        if (holder instanceof TcuEr) {
            TcuEr tcuEr = (TcuEr) holder;
            Object item3 = getItem(tcuEr.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(item3, "getItem(...)");
            tcuEr.c1pvtY(item3, this.gmzPK);
            return;
        }
        if (holder instanceof ZEUDfF) {
            ZEUDfF zEUDfF = (ZEUDfF) holder;
            Object item4 = getItem(zEUDfF.getAdapterPosition());
            Intrinsics.checkNotNullExpressionValue(item4, "getItem(...)");
            zEUDfF.bsO5Vo(item4, this.gmzPK);
        }
    }

    public final void c1pvtY(final RecyclerView.GMtmhHQ gMtmhHQ, final int i10) {
        gMtmhHQ.itemView.post(new Runnable() { // from class: com.paytmbank.walletnew.H2dms
            @Override // java.lang.Runnable
            public final void run() {
                V7Gka.eImdmIyv(this.njNibPNp, i10, gMtmhHQ);
            }
        });
    }

    public final boolean eTQUrp() {
        return this.gmzPK;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof AmPaytmBalance) {
            return Ygrx959s.PAYTM_BALANCE.getViewType();
        }
        if (model instanceof WalletInteropItem) {
            return Ygrx959s.WALLET_INTEROP.getViewType();
        }
        if (model instanceof AddMoneyItem) {
            return Ygrx959s.ADD_MONEY.getViewType();
        }
        if (model instanceof WalletTransitCardItem) {
            return Ygrx959s.TRANSIT_CARD.getViewType();
        }
        return -2501;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        String name;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == Ygrx959s.PAYTM_BALANCE.getViewType()) {
            T0 t0A = T0.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(t0A, "inflate(...)");
            t0A.a(this.njNibPNp);
            return new Xuk0Xw(t0A, this.njNibPNp, this.vo5p9AUA);
        }
        if (i10 == Ygrx959s.WALLET_INTEROP.getViewType()) {
            o oVarA = o.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(oVarA, "inflate(...)");
            oVarA.a(this.njNibPNp);
            return new ZEUDfF(oVarA, this.njNibPNp, this.vo5p9AUA);
        }
        if (i10 == Ygrx959s.ADD_MONEY.getViewType()) {
            J0 j0A = J0.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(j0A, "inflate(...)");
            j0A.a(this.njNibPNp);
            return new S42ndFj(j0A, this.njNibPNp, this.vo5p9AUA);
        }
        if (i10 == Ygrx959s.TRANSIT_CARD.getViewType()) {
            L0 l0A = L0.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(l0A, "inflate(...)");
            return new TcuEr(l0A, this.njNibPNp, this.vo5p9AUA);
        }
        String tag = SFRVHybridAdapter.INSTANCE.getTAG();
        new AAnYcst();
        Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(tag, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "getViewHolderFromVertical else block, showing Empty SFWalletLandingDefaultViewHolder", "");
        V0 v0A = V0.a(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(v0A, "inflate(...)");
        return new MY3jR(this, v0A);
    }

    public final void mK94T(boolean z10) {
        this.gmzPK = z10;
        notifyDataSetChanged();
    }

    public final void nyeBEo(int i10) {
        View view = (View) this.zYD7SXW6.remove(Integer.valueOf(i10));
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i10);
        if ((holder instanceof Xuk0Xw) || (holder instanceof S42ndFj) || (holder instanceof TcuEr)) {
            return;
        }
        x0 x0Var = this.njNibPNp;
        int iKHUok5hr = x0Var != null ? x0Var.kHUok5hr() : -1;
        if (this.gmzPK || i10 < iKHUok5hr) {
            nyeBEo(i10);
        } else {
            c1pvtY(holder, i10);
        }
    }

    public final void sMxPLer(int i10) {
        notifyModelRemoved(i10);
    }
}
