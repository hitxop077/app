package com.paytmbank.walletnew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XnqFbJkM extends RecyclerView.GU39Hcg {
    public final MY3jR gmzPK;
    public final String njNibPNp;
    public final List vo5p9AUA;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final o4 njNibPNp;
        public final /* synthetic */ XnqFbJkM vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(XnqFbJkM xnqFbJkM, o4 binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = xnqFbJkM;
            this.njNibPNp = binding;
        }

        public static final void bsO5Vo(XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            xnqFbJkM.gmzPK.zDWsfFRp(aMWalletCard);
        }

        public static final void c1pvtY(o4 o4Var, XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            if (o4Var.f3617d.getVisibility() == 0) {
                xnqFbJkM.gmzPK.aXYSYCVY(aMWalletCard);
            }
        }

        public static final void eImdmIyv(XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            xnqFbJkM.gmzPK.eLbhX59K(aMWalletCard);
        }

        public static final void eTQUrp(XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            xnqFbJkM.gmzPK.osx7Pl0E(aMWalletCard);
        }

        public static final void nyeBEo(XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            xnqFbJkM.gmzPK.eszJ2B0a(aMWalletCard);
        }

        public static final void wtGiK9b(XnqFbJkM xnqFbJkM, AMWalletCard aMWalletCard, View view) {
            xnqFbJkM.gmzPK.ivfTYNl(aMWalletCard);
        }

        public final void mK94T(final AMWalletCard aMWalletCard) {
            final o4 o4Var = this.njNibPNp;
            final XnqFbJkM xnqFbJkM = this.vo5p9AUA;
            o4Var.f3637x.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ZvG0s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.bsO5Vo(xnqFbJkM, aMWalletCard, view);
                }
            });
            o4Var.f3615b.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.RmQ0j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.eImdmIyv(xnqFbJkM, aMWalletCard, view);
                }
            });
            o4Var.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.GavDNhbm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.c1pvtY(o4Var, xnqFbJkM, aMWalletCard, view);
                }
            });
            o4Var.f3617d.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OTXTuV
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.eTQUrp(xnqFbJkM, aMWalletCard, view);
                }
            });
            o4Var.f3616c.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.EsAVQzmB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.nyeBEo(xnqFbJkM, aMWalletCard, view);
                }
            });
            o4Var.f3618e.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Pu7a4c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XnqFbJkM.AAnYcst.wtGiK9b(xnqFbJkM, aMWalletCard, view);
                }
            });
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:23:0x0044  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
        public final AQgXmd6m n84TFkA9(String str) {
            AQgXmd6m aQgXmd6m;
            String name;
            if (str != null) {
                switch (str) {
                    case "ISSUED":
                        aQgXmd6m = AQgXmd6m.ISSUED;
                        break;
                    case "TEMP_BLOCK":
                        String strQLLw0g = this.vo5p9AUA.qLLw0g();
                        new MY3jR();
                        Method enclosingMethod = MY3jR.class.getEnclosingMethod();
                        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(strQLLw0g, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOCAL_ERROR", "WALLET_LANDING", null, 32, null), "Transit card state: TEMP_BLOCK, but showing issued state", "");
                        aQgXmd6m = AQgXmd6m.ISSUED;
                        break;
                    case "INITIATED":
                    case "IN_PROGRESS":
                        aQgXmd6m = AQgXmd6m.PENDING;
                        break;
                    case "NOT_APPLIED":
                        aQgXmd6m = AQgXmd6m.NOT_APPLIED;
                        break;
                    case "PENDING":
                        aQgXmd6m = AQgXmd6m.PENDING;
                        break;
                    case "FAILED":
                        aQgXmd6m = AQgXmd6m.FAILED;
                        break;
                    default:
                        aQgXmd6m = AQgXmd6m.API_FAILED;
                        break;
                }
            } else {
                aQgXmd6m = AQgXmd6m.API_FAILED;
            }
            this.vo5p9AUA.gmzPK.dUI84(aQgXmd6m);
            return aQgXmd6m;
        }

        public final void sMxPLer(AMWalletCard item) {
            Intrinsics.checkNotNullParameter(item, "item");
            o4 o4Var = this.njNibPNp;
            XnqFbJkM xnqFbJkM = this.vo5p9AUA;
            item.a(AQgXmd6m.LOADING);
            AMWalletCardDetails vdc = item.getVdc();
            item.a(n84TFkA9(vdc != null ? vdc.getStatus() : null));
            o4Var.a(item);
            if (xnqFbJkM.zPJpxWz().length() > 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = o4Var.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), xnqFbJkM.zPJpxWz(), null, 2, null);
                int i10 = VxC6IxVA.transitcard;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.qLLw0g(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), o4Var.f3626m, null, 2, null);
            } else {
                o4Var.f3626m.setImageResource(VxC6IxVA.transitcard);
            }
            mK94T(item);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(AMWalletCard aMWalletCard);

        void dUI84(AQgXmd6m aQgXmd6m);

        void eLbhX59K(AMWalletCard aMWalletCard);

        void eszJ2B0a(AMWalletCard aMWalletCard);

        void ivfTYNl(AMWalletCard aMWalletCard);

        void osx7Pl0E(AMWalletCard aMWalletCard);

        void zDWsfFRp(AMWalletCard aMWalletCard);
    }

    public XnqFbJkM(String cardImageURL, List list, MY3jR listener) {
        Intrinsics.checkNotNullParameter(cardImageURL, "cardImageURL");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = cardImageURL;
        this.vo5p9AUA = list;
        this.gmzPK = listener;
        this.zYD7SXW6 = XnqFbJkM.class.getSimpleName();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.sMxPLer((AMWalletCard) this.vo5p9AUA.get(i10));
        holder.setIsRecyclable(false);
    }

    public final String qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        o4 o4VarA = o4.a(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(o4VarA, "inflate(...)");
        return new AAnYcst(this, o4VarA);
    }

    public final String zPJpxWz() {
        return this.njNibPNp;
    }
}
