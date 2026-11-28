package Mo;

import Io.MandateItem;
import Io.MandateTimeLineItem;
import Vo.W7Cnq5;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.databinding.AfGFIA;
import net.one97.paytm.upi.databinding.ItemMandateMainLayoutBinding;
import net.one97.paytm.upi.databinding.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {
    public static final C0124MY3jR gmzPK = new C0124MY3jR(null);
    public List njNibPNp;
    public Lo.MY3jR vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final JQAVH njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR, JQAVH binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(ArrayList list) {
            Intrinsics.checkNotNullParameter(list, "list");
            JQAVH jqavh = this.njNibPNp;
            MY3jR mY3jR = this.vo5p9AUA;
            jqavh.vo5p9AUA.setNestedScrollingEnabled(false);
            jqavh.vo5p9AUA.setAdapter(new MY3jR(list, mY3jR.vo5p9AUA));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final ItemMandateMainLayoutBinding njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(MY3jR mY3jR, ItemMandateMainLayoutBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public static final void c1pvtY(MY3jR mY3jR, MandateItem mandateItem, LNd998w lNd998w, View view) {
            ArrayList<MandateTimeLineItem> timeLineList = mandateItem.getTimeLineList();
            boolean z10 = timeLineList == null || timeLineList.isEmpty();
            LottieAnimationView loader = lNd998w.njNibPNp.loader;
            Intrinsics.checkNotNullExpressionValue(loader, "loader");
            mY3jR.q1ORKN(z10, loader);
            mY3jR.vo5p9AUA.hE6Cgm();
        }

        public static final void eImdmIyv(MY3jR mY3jR, View view) {
            mY3jR.vo5p9AUA.wZvYQ();
        }

        public final void sMxPLer(final MandateItem mandateItem) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            this.njNibPNp.setModel(mandateItem);
            this.njNibPNp.setListener(this.vo5p9AUA.vo5p9AUA);
            MY3jR mY3jR = this.vo5p9AUA;
            LottieAnimationView loader = this.njNibPNp.loader;
            Intrinsics.checkNotNullExpressionValue(loader, "loader");
            mY3jR.q1ORKN(false, loader);
            ArrayList<MandateTimeLineItem> timeLineList = mandateItem.getTimeLineList();
            if (timeLineList == null || timeLineList.isEmpty()) {
                RecyclerView recyclerViewTimeline = this.njNibPNp.recyclerViewTimeline;
                Intrinsics.checkNotNullExpressionValue(recyclerViewTimeline, "recyclerViewTimeline");
                ZKBAd.eszJ2B0a(recyclerViewTimeline);
                this.njNibPNp.viewHistoryTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, Lx1jI.ic_down_arrow, 0);
            } else {
                RecyclerView recyclerViewTimeline2 = this.njNibPNp.recyclerViewTimeline;
                Intrinsics.checkNotNullExpressionValue(recyclerViewTimeline2, "recyclerViewTimeline");
                ZKBAd.osx7Pl0E(recyclerViewTimeline2);
                ItemMandateMainLayoutBinding itemMandateMainLayoutBinding = this.njNibPNp;
                itemMandateMainLayoutBinding.recyclerViewTimeline.setLayoutManager(new LinearLayoutManager(itemMandateMainLayoutBinding.getRoot().getContext()));
                this.njNibPNp.recyclerViewTimeline.setNestedScrollingEnabled(false);
                ArrayList<MandateTimeLineItem> timeLineList2 = mandateItem.getTimeLineList();
                Intrinsics.checkNotNull(timeLineList2);
                this.njNibPNp.recyclerViewTimeline.setAdapter(new W7Cnq5(timeLineList2));
                this.njNibPNp.viewHistoryTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, Lx1jI.mt_up_arrow, 0);
            }
            if (mandateItem.isShowBalanceLoader()) {
                TextView checkBalanceTextView = this.njNibPNp.checkBalanceTextView;
                Intrinsics.checkNotNullExpressionValue(checkBalanceTextView, "checkBalanceTextView");
                ZKBAd.eszJ2B0a(checkBalanceTextView);
                MY3jR mY3jR2 = this.vo5p9AUA;
                LottieAnimationView checkBalanceLoader = this.njNibPNp.checkBalanceLoader;
                Intrinsics.checkNotNullExpressionValue(checkBalanceLoader, "checkBalanceLoader");
                mY3jR2.q1ORKN(true, checkBalanceLoader);
            } else {
                MY3jR mY3jR3 = this.vo5p9AUA;
                LottieAnimationView checkBalanceLoader2 = this.njNibPNp.checkBalanceLoader;
                Intrinsics.checkNotNullExpressionValue(checkBalanceLoader2, "checkBalanceLoader");
                mY3jR3.q1ORKN(false, checkBalanceLoader2);
                String balance = mandateItem.getBalance();
                if (balance == null || StringsKt.isBlank(balance)) {
                    TextView availableBalanceTextView = this.njNibPNp.availableBalanceTextView;
                    Intrinsics.checkNotNullExpressionValue(availableBalanceTextView, "availableBalanceTextView");
                    ZKBAd.eszJ2B0a(availableBalanceTextView);
                    TextView checkBalanceTextView2 = this.njNibPNp.checkBalanceTextView;
                    Intrinsics.checkNotNullExpressionValue(checkBalanceTextView2, "checkBalanceTextView");
                    ZKBAd.osx7Pl0E(checkBalanceTextView2);
                } else {
                    if (mandateItem.checkIsIpoTxn()) {
                        ItemMandateMainLayoutBinding itemMandateMainLayoutBinding2 = this.njNibPNp;
                        itemMandateMainLayoutBinding2.availableBalanceTextView.setText(itemMandateMainLayoutBinding2.getRoot().getContext().getString(Gyx10a.mt_ipo_available_balance, mandateItem.getBalance()));
                    } else {
                        ItemMandateMainLayoutBinding itemMandateMainLayoutBinding3 = this.njNibPNp;
                        itemMandateMainLayoutBinding3.availableBalanceTextView.setText(itemMandateMainLayoutBinding3.getRoot().getContext().getString(Gyx10a.mt_automatic_available_balance, mandateItem.getBalance()));
                    }
                    TextView availableBalanceTextView2 = this.njNibPNp.availableBalanceTextView;
                    Intrinsics.checkNotNullExpressionValue(availableBalanceTextView2, "availableBalanceTextView");
                    ZKBAd.osx7Pl0E(availableBalanceTextView2);
                    TextView checkBalanceTextView3 = this.njNibPNp.checkBalanceTextView;
                    Intrinsics.checkNotNullExpressionValue(checkBalanceTextView3, "checkBalanceTextView");
                    ZKBAd.eszJ2B0a(checkBalanceTextView3);
                }
            }
            this.njNibPNp.merchantImageView.q1ORKN(mandateItem.getPayee().getImageUrl(), mandateItem.getPayee().getUserName(), "#00baf2");
            TextView textView = this.njNibPNp.viewHistoryTextView;
            final MY3jR mY3jR4 = this.vo5p9AUA;
            textView.setOnClickListener(new View.OnClickListener() { // from class: Mo.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.LNd998w.c1pvtY(mY3jR4, mandateItem, this, view);
                }
            });
            TextView textView2 = this.njNibPNp.checkBalanceTextView;
            final MY3jR mY3jR5 = this.vo5p9AUA;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: Mo.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.LNd998w.eImdmIyv(mY3jR5, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Mo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0124MY3jR {
        public /* synthetic */ C0124MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0124MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final AfGFIA njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(MY3jR mY3jR, AfGFIA binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = binding;
        }

        public static final Unit bsO5Vo(MY3jR mY3jR, String str, View it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            mY3jR.vo5p9AUA.utI2b6(str);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void bind(final String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            switch (data.hashCode()) {
                case -1740166113:
                    if (data.equals("PAUSE_ALLOWED")) {
                        this.njNibPNp.fdmP9GD.setText(Gyx10a.mt_automatic_pause_automatic_payment);
                        this.njNibPNp.zYD7SXW6.setImageResource(Lx1jI.ic_pause);
                    }
                    break;
                case 7047186:
                    if (data.equals("UPDATE_ALLOWED")) {
                        this.njNibPNp.fdmP9GD.setText(Gyx10a.mt_automatic_update_automatic_payment);
                        this.njNibPNp.zYD7SXW6.setImageResource(Lx1jI.ic_pause);
                    }
                    break;
                case 865816783:
                    if (data.equals("REVOKE_ALLOWED")) {
                        this.njNibPNp.fdmP9GD.setText(Gyx10a.mt_automatic_cancel_automatic_payment);
                        this.njNibPNp.zYD7SXW6.setImageResource(Lx1jI.ic_cross_circle);
                    }
                    break;
                case 1068818982:
                    if (data.equals("UNPAUSE_ALLOWED")) {
                        this.njNibPNp.fdmP9GD.setText(Gyx10a.mt_automatic_resume_automatic_payment);
                        this.njNibPNp.zYD7SXW6.setImageResource(Lx1jI.ic_mandate_resume);
                    }
                    break;
            }
            if (getAdapterPosition() == this.vo5p9AUA.njNibPNp.size() - 1) {
                View lineOne = this.njNibPNp.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(lineOne, "lineOne");
                ZKBAd.eszJ2B0a(lineOne);
            } else {
                View lineOne2 = this.njNibPNp.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(lineOne2, "lineOne");
                ZKBAd.osx7Pl0E(lineOne2);
            }
            ConstraintLayout ctaView = this.njNibPNp.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(ctaView, "ctaView");
            final MY3jR mY3jR = this.vo5p9AUA;
            net.one97.paytm.upi.common.util.W7Cnq5.eLbhX59K(ctaView, 1000, new Function1() { // from class: Mo.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MY3jR.RFQ3AA8.bsO5Vo(mY3jR, data, (View) obj);
                }
            });
        }
    }

    public MY3jR(List list, Lo.MY3jR mandateAdapterListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mandateAdapterListener, "mandateAdapterListener");
        this.njNibPNp = list;
        this.vo5p9AUA = mandateAdapterListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (this.njNibPNp.get(i10) instanceof MandateItem) {
            return 1;
        }
        return this.njNibPNp.get(i10) instanceof ArrayList ? 3 : 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
            ((LNd998w) holder).sMxPLer((MandateItem) obj);
        } else if (itemViewType != 3) {
            Object obj2 = this.njNibPNp.get(i10);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            ((RFQ3AA8) holder).bind((String) obj2);
        } else {
            Object obj3 = this.njNibPNp.get(i10);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            ((AAnYcst) holder).n84TFkA9((ArrayList) obj3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1) {
            ItemMandateMainLayoutBinding itemMandateMainLayoutBindingInflate = ItemMandateMainLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemMandateMainLayoutBindingInflate, "inflate(...)");
            return new LNd998w(this, itemMandateMainLayoutBindingInflate);
        }
        if (i10 != 3) {
            AfGFIA afGFIAELbhX59K = AfGFIA.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(afGFIAELbhX59K, "inflate(...)");
            return new RFQ3AA8(this, afGFIAELbhX59K);
        }
        JQAVH jqavhELbhX59K = JQAVH.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jqavhELbhX59K, "inflate(...)");
        return new AAnYcst(this, jqavhELbhX59K);
    }

    public final void q1ORKN(boolean z10, LottieAnimationView lottieAnimationView) {
        if (z10) {
            SFMiYa.aXYSYCVY(lottieAnimationView);
        } else {
            SFMiYa.eLbhX59K(lottieAnimationView);
        }
    }

    public final void uTIfLNK0(int i10) {
        notifyItemChanged(i10);
    }

    public final void updateList(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.njNibPNp = list;
        notifyDataSetChanged();
    }
}
