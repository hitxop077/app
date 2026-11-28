package Gk;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p394mp.AfGFIA;
import p394mp.EY5bX;
import p394mp.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 extends RecyclerView.GU39Hcg {
    public static final AAnYcst gmzPK = new AAnYcst(null);
    public static final int zYD7SXW6 = 8;
    public final List njNibPNp;
    public final Function1 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends MY3jR {
        public final EY5bX gmzPK;
        public final /* synthetic */ W7Cnq5 zYD7SXW6;

        /* JADX WARN: Illegal instructions before constructor call */
        public LNd998w(W7Cnq5 w7Cnq5, EY5bX binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = w7Cnq5;
            RelativeLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(w7Cnq5, root);
            this.gmzPK = binding;
        }

        public final void bind(int i10) {
            Lx1jI lx1jI = (Lx1jI) this.zYD7SXW6.njNibPNp.get(i10);
            if (!lx1jI.eLbhX59K()) {
                n84TFkA9();
                return;
            }
            bsO5Vo();
            if (lx1jI.eszJ2B0a() instanceof Gk.RFQ3AA8) {
                EY5bX eY5bX = this.gmzPK;
                if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                    RelativeLayout relativeLayout = eY5bX.vo5p9AUA;
                    Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                    Context context = eY5bX.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    relativeLayout.setBackgroundColor(xbU7b.eszJ2B0a(context, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(eY5bX.getRoot().getContext(), p363lp.AAnYcst.white)));
                }
                eY5bX.gmzPK.setText(((Gk.RFQ3AA8) lx1jI.eszJ2B0a()).eszJ2B0a());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public final View njNibPNp;
        public final /* synthetic */ W7Cnq5 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.vo5p9AUA = w7Cnq5;
            this.njNibPNp = view;
            bsO5Vo();
        }

        public final void bsO5Vo() {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ZKBAd.osx7Pl0E(itemView);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }

        public final void n84TFkA9() {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ZKBAd.eszJ2B0a(itemView);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends MY3jR {
        public final p394mp.ZKBAd gmzPK;
        public final /* synthetic */ W7Cnq5 zYD7SXW6;

        /* JADX WARN: Illegal instructions before constructor call */
        public N1vNRFSd(W7Cnq5 w7Cnq5, p394mp.ZKBAd binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = w7Cnq5;
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(w7Cnq5, root);
            this.gmzPK = binding;
        }

        public static final void c1pvtY(Lx1jI lx1jI, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, View view) {
            ((Gk.AAnYcst) lx1jI.eszJ2B0a()).aXYSYCVY().invoke(c1889MY3jR);
        }

        public final void bind(int i10) {
            final Lx1jI lx1jI = (Lx1jI) this.zYD7SXW6.njNibPNp.get(i10);
            if (!lx1jI.eLbhX59K()) {
                n84TFkA9();
                return;
            }
            if (lx1jI.eszJ2B0a() instanceof Gk.AAnYcst) {
                final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jREszJ2B0a = ((Gk.AAnYcst) lx1jI.eszJ2B0a()).eszJ2B0a();
                p394mp.ZKBAd zKBAd = this.gmzPK;
                if (((Gk.AAnYcst) lx1jI.eszJ2B0a()).eLbhX59K()) {
                    View rvItemDivider = zKBAd.xINpNt2d;
                    Intrinsics.checkNotNullExpressionValue(rvItemDivider, "rvItemDivider");
                    ZKBAd.osx7Pl0E(rvItemDivider);
                } else {
                    View rvItemDivider2 = zKBAd.xINpNt2d;
                    Intrinsics.checkNotNullExpressionValue(rvItemDivider2, "rvItemDivider");
                    ZKBAd.eszJ2B0a(rvItemDivider2);
                }
                zKBAd.fdmP9GD.setText(c1889MY3jREszJ2B0a.accountProvider);
                if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                    LinearLayout linearLayout = zKBAd.zYD7SXW6;
                    Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                    Context context = zKBAd.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    linearLayout.setBackgroundColor(xbU7b.eszJ2B0a(context, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(zKBAd.getRoot().getContext(), p363lp.AAnYcst.white)));
                }
                String str = c1889MY3jREszJ2B0a.bankLogoUrl;
                if (str == null || str.length() == 0) {
                    zKBAd.vo5p9AUA.setImageResource(p363lp.LNd998w.ic_mt_default_bank);
                } else {
                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                    Context context2 = zKBAd.vo5p9AUA.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA("TPAP_UPI", "/add_new_bank_account_list"), c1889MY3jREszJ2B0a.bankLogoUrl, null, 2, null);
                    int i11 = p363lp.LNd998w.ic_mt_default_bank;
                    VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), zKBAd.vo5p9AUA, null, 2, null);
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Gk.HicDZW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        W7Cnq5.N1vNRFSd.c1pvtY(lx1jI, c1889MY3jREszJ2B0a, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends MY3jR {
        public final AfGFIA gmzPK;
        public final /* synthetic */ W7Cnq5 zYD7SXW6;

        /* JADX WARN: Illegal instructions before constructor call */
        public RFQ3AA8(W7Cnq5 w7Cnq5, AfGFIA binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = w7Cnq5;
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(w7Cnq5, root);
            this.gmzPK = binding;
        }

        public static final void c1pvtY(Lx1jI lx1jI, View view) {
            ((Gk.MY3jR) lx1jI.eszJ2B0a()).aXYSYCVY().invoke();
        }

        public final void bind(int i10) {
            final Lx1jI lx1jI = (Lx1jI) this.zYD7SXW6.njNibPNp.get(i10);
            if (lx1jI.eLbhX59K()) {
                bsO5Vo();
                if (lx1jI.eszJ2B0a() instanceof Gk.MY3jR) {
                    AfGFIA afGFIA = this.gmzPK;
                    if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                        LinearLayout linearLayout = afGFIA.vo5p9AUA;
                        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                        Context context = afGFIA.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        linearLayout.setBackgroundColor(xbU7b.eszJ2B0a(context, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(afGFIA.getRoot().getContext(), p363lp.AAnYcst.white)));
                    } else {
                        LinearLayout linearLayout2 = afGFIA.vo5p9AUA;
                        Yc.XbU7b xbU7b2 = Yc.XbU7b.eszJ2B0a;
                        Context context2 = afGFIA.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        linearLayout2.setBackgroundColor(xbU7b2.eszJ2B0a(context2, p363lp.MY3jR.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(afGFIA.getRoot().getContext(), p363lp.AAnYcst.white)));
                    }
                    TextView tvIfscCode = afGFIA.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(tvIfscCode, "tvIfscCode");
                    ZKBAd.osx7Pl0E(tvIfscCode);
                    afGFIA.gmzPK.setText(((Gk.MY3jR) lx1jI.eszJ2B0a()).eLbhX59K());
                    this.itemView.setOnClickListener(new View.OnClickListener() { // from class: Gk.GU39Hcg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            W7Cnq5.RFQ3AA8.c1pvtY(lx1jI, view);
                        }
                    });
                    return;
                }
                return;
            }
            if (!(lx1jI.eszJ2B0a() instanceof Gk.MY3jR)) {
                n84TFkA9();
                return;
            }
            if (!((Gk.MY3jR) lx1jI.eszJ2B0a()).eszJ2B0a()) {
                n84TFkA9();
                return;
            }
            bsO5Vo();
            AfGFIA afGFIA2 = this.gmzPK;
            if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                LinearLayout linearLayout3 = afGFIA2.vo5p9AUA;
                Yc.XbU7b xbU7b3 = Yc.XbU7b.eszJ2B0a;
                Context context3 = afGFIA2.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                linearLayout3.setBackgroundColor(xbU7b3.eszJ2B0a(context3, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(afGFIA2.getRoot().getContext(), p363lp.AAnYcst.white)));
            } else {
                LinearLayout linearLayout4 = afGFIA2.vo5p9AUA;
                Yc.XbU7b xbU7b4 = Yc.XbU7b.eszJ2B0a;
                Context context4 = afGFIA2.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                linearLayout4.setBackgroundColor(xbU7b4.eszJ2B0a(context4, p363lp.MY3jR.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(afGFIA2.getRoot().getContext(), p363lp.AAnYcst.white)));
            }
            TextView tvIfscCode2 = afGFIA2.gmzPK;
            Intrinsics.checkNotNullExpressionValue(tvIfscCode2, "tvIfscCode");
            ZKBAd.eszJ2B0a(tvIfscCode2);
            View viewBlankDivider = afGFIA2.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(viewBlankDivider, "viewBlankDivider");
            ZKBAd.osx7Pl0E(viewBlankDivider);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends MY3jR {
        public final Qq2TyU2J gmzPK;
        public final /* synthetic */ W7Cnq5 zYD7SXW6;

        /* JADX WARN: Illegal instructions before constructor call */
        public XbU7b(W7Cnq5 w7Cnq5, Qq2TyU2J binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zYD7SXW6 = w7Cnq5;
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(w7Cnq5, root);
            this.gmzPK = binding;
        }

        public static final Unit c1pvtY(Lx1jI lx1jI, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank) {
            Intrinsics.checkNotNullParameter(bank, "bank");
            ((Gk.LNd998w) lx1jI.eszJ2B0a()).eLbhX59K().invoke(bank);
            return Unit.INSTANCE;
        }

        public final void bind(int i10) {
            final Lx1jI lx1jI = (Lx1jI) this.zYD7SXW6.njNibPNp.get(i10);
            if (!lx1jI.eLbhX59K()) {
                n84TFkA9();
                return;
            }
            bsO5Vo();
            if (lx1jI.eszJ2B0a() instanceof Gk.LNd998w) {
                Qq2TyU2J qq2TyU2J = this.gmzPK;
                W7Cnq5 w7Cnq5 = this.zYD7SXW6;
                if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                    LinearLayout linearLayout = qq2TyU2J.vo5p9AUA;
                    Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                    Context context = qq2TyU2J.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    linearLayout.setBackgroundColor(xbU7b.eszJ2B0a(context, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(qq2TyU2J.getRoot().getContext(), p363lp.AAnYcst.white)));
                }
                if (((Gk.LNd998w) lx1jI.eszJ2B0a()).zDWsfFRp().aXYSYCVY()) {
                    TextView tvPopularBank = qq2TyU2J.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(tvPopularBank, "tvPopularBank");
                    ZKBAd.osx7Pl0E(tvPopularBank);
                    qq2TyU2J.zYD7SXW6.setText(((Gk.LNd998w) lx1jI.eszJ2B0a()).zDWsfFRp().eszJ2B0a());
                } else {
                    TextView tvPopularBank2 = qq2TyU2J.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(tvPopularBank2, "tvPopularBank");
                    ZKBAd.eszJ2B0a(tvPopularBank2);
                }
                int iAXYSYCVY = ((Gk.LNd998w) lx1jI.eszJ2B0a()).aXYSYCVY();
                if (iAXYSYCVY > 0) {
                    List<List> listChunked = CollectionsKt.chunked(((Gk.LNd998w) lx1jI.eszJ2B0a()).eszJ2B0a(), iAXYSYCVY);
                    int size = listChunked.isEmpty() ? 0 : ((List) listChunked.get(0)).size();
                    qq2TyU2J.gmzPK.removeAllViews();
                    for (List list : listChunked) {
                        Context context2 = qq2TyU2J.getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        qq2TyU2J.gmzPK.addView(w7Cnq5.q1ORKN(context2, size, list, new Function1() { // from class: Gk.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return W7Cnq5.XbU7b.c1pvtY(lx1jI, (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) obj);
                            }
                        }));
                    }
                }
            }
        }
    }

    public /* synthetic */ W7Cnq5(List list, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : list, function1);
    }

    public static final void uTIfLNK0(Function1 function1, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, View view) {
        function1.invoke(c1889MY3jR);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return ((Lx1jI) this.njNibPNp.get(i10)).aXYSYCVY();
    }

    public final void mTWLV(List bankList) {
        Intrinsics.checkNotNullParameter(bankList, "bankList");
        this.njNibPNp.clear();
        this.njNibPNp.addAll(bankList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 1) {
            ((XbU7b) holder).bind(i10);
            return;
        }
        if (itemViewType == 2) {
            ((RFQ3AA8) holder).bind(i10);
        } else if (itemViewType == 3) {
            ((LNd998w) holder).bind(i10);
        } else {
            if (itemViewType != 4) {
                return;
            }
            ((N1vNRFSd) holder).bind(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i10 == 1) {
            Qq2TyU2J qq2TyU2JELbhX59K = Qq2TyU2J.eLbhX59K(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(qq2TyU2JELbhX59K, "inflate(...)");
            return new XbU7b(this, qq2TyU2JELbhX59K);
        }
        if (i10 == 2) {
            AfGFIA afGFIAELbhX59K = AfGFIA.eLbhX59K(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(afGFIAELbhX59K, "inflate(...)");
            return new RFQ3AA8(this, afGFIAELbhX59K);
        }
        if (i10 == 3) {
            EY5bX eY5bXELbhX59K = EY5bX.eLbhX59K(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(eY5bXELbhX59K, "inflate(...)");
            return new LNd998w(this, eY5bXELbhX59K);
        }
        if (i10 != 4) {
            p394mp.ZKBAd zKBAdELbhX59K = p394mp.ZKBAd.eLbhX59K(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(zKBAdELbhX59K, "inflate(...)");
            return new N1vNRFSd(this, zKBAdELbhX59K);
        }
        p394mp.ZKBAd zKBAdELbhX59K2 = p394mp.ZKBAd.eLbhX59K(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(zKBAdELbhX59K2, "inflate(...)");
        return new N1vNRFSd(this, zKBAdELbhX59K2);
    }

    public final LinearLayout q1ORKN(Context context, int i10, List list, final Function1 function1) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        Resources resources = context.getResources();
        int i11 = p363lp.RFQ3AA8.dimen_8dp;
        linearLayout.setPadding(resources.getDimensionPixelSize(i11), 0, context.getResources().getDimensionPixelSize(i11), 0);
        linearLayout.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it2.next();
            View viewInflate = LayoutInflater.from(context).inflate(p363lp.XbU7b.item_upi_plugin_popular_bank_lap, (ViewGroup) null, false);
            if (Dk.MY3jR.eszJ2B0a.uYRSwDm()) {
                LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(p363lp.N1vNRFSd.popular_bank_lap_root);
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                Context context2 = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                linearLayout2.setBackgroundColor(xbU7b.eszJ2B0a(context2, p363lp.MY3jR.surface2, fc6oya3h.RFQ3AA8.eLbhX59K(viewInflate.getContext(), p363lp.AAnYcst.white)));
            }
            viewInflate.setClickable(true);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: Gk.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    W7Cnq5.uTIfLNK0(function1, c1889MY3jR, view);
                }
            });
            TextView textView = (TextView) viewInflate.findViewById(p363lp.N1vNRFSd.bankName);
            ImageView imageView = (ImageView) viewInflate.findViewById(p363lp.N1vNRFSd.bankImage);
            textView.setText(c1889MY3jR.accountProvider);
            String str = c1889MY3jR.bankLogoUrl;
            if (str == null || str.length() == 0) {
                imageView.setImageResource(p363lp.LNd998w.ic_mt_default_bank);
            } else {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context).bJd1xA("TPAP_UPI", "/add_new_bank_account_list"), c1889MY3jR.bankLogoUrl, null, 2, null);
                int i12 = p363lp.LNd998w.ic_mt_default_bank;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i12)).zPJpxWz(Integer.valueOf(i12)), imageView, null, 2, null);
            }
            linearLayout.addView(viewInflate, layoutParams);
        }
        int size = i10 - list.size();
        for (int i13 = 0; i13 < size; i13++) {
            View viewInflate2 = LayoutInflater.from(context).inflate(p363lp.XbU7b.item_upi_plugin_popular_bank_lap, (ViewGroup) null, false);
            viewInflate2.setVisibility(4);
            linearLayout.addView(viewInflate2, layoutParams);
        }
        return linearLayout;
    }

    public W7Cnq5(List viewList, Function1 onBankSelected) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(onBankSelected, "onBankSelected");
        this.njNibPNp = viewList;
        this.vo5p9AUA = onBankSelected;
    }
}
