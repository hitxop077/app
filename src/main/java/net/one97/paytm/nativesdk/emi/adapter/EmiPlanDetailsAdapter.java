package net.one97.paytm.nativesdk.emi.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.databinding.ItemEmiTenureDetailsBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001%B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u000fJ#\u0010\u001a\u001a\u00020\r2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u000fR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter$EmiPlanDetailsViewHolder;", "", "selectedPosition", "", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiPlansList", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanItemClickListener;", "emiPlanSelectionListener", "<init>", "(ILjava/util/List;Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanItemClickListener;)V", "clickedPosition", "", "onPlanSelection", "(I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter$EmiPlanDetailsViewHolder;", "getItemCount", "()I", "position", "selectPlan", "holder", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter$EmiPlanDetailsViewHolder;I)V", "I", "getSelectedPosition", "setSelectedPosition", "Ljava/util/List;", "getEmiPlansList", "()Ljava/util/List;", "setEmiPlansList", "(Ljava/util/List;)V", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanItemClickListener;", "EmiPlanDetailsViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiPlanDetailsAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final EmiPlanItemClickListener emiPlanSelectionListener;
    private List<EmiDetailsModel> emiPlansList;
    private int selectedPosition;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B:\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR/\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter$EmiPlanDetailsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/databinding/ItemEmiTenureDetailsBinding;", "viewBinding", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "selPosition", "", "onClick", "<init>", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiPlanDetailsAdapter;Landroid/content/Context;Lnet/one97/paytm/nativesdk/databinding/ItemEmiTenureDetailsBinding;Lkotlin/jvm/functions/Function1;)V", "", "numOfMonths", "interestRate", "emiPerMonth", "position", "emiType", "subventionType", "seedData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetail", "bindView", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;I)V", "Landroid/content/Context;", "Lnet/one97/paytm/nativesdk/databinding/ItemEmiTenureDetailsBinding;", "Lkotlin/jvm/functions/Function1;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class EmiPlanDetailsViewHolder extends RecyclerView.GMtmhHQ {
        private final Context context;
        private final Function1<Integer, Unit> onClick;
        final /* synthetic */ EmiPlanDetailsAdapter this$0;
        private final ItemEmiTenureDetailsBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public EmiPlanDetailsViewHolder(EmiPlanDetailsAdapter emiPlanDetailsAdapter, Context context, ItemEmiTenureDetailsBinding viewBinding, Function1<? super Integer, Unit> onClick) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.this$0 = emiPlanDetailsAdapter;
            this.context = context;
            this.viewBinding = viewBinding;
            this.onClick = onClick;
            viewBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmiPlanDetailsAdapter.EmiPlanDetailsViewHolder._init_$lambda$0(this.njNibPNp, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(EmiPlanDetailsViewHolder emiPlanDetailsViewHolder, View view) {
            emiPlanDetailsViewHolder.onClick.invoke(Integer.valueOf(emiPlanDetailsViewHolder.getAdapterPosition()));
        }

        private final void seedData(String numOfMonths, String interestRate, String emiPerMonth, int position, String emiType, String subventionType) {
            this.viewBinding.tvTenureMonth.setText(numOfMonths);
            this.viewBinding.tvInterestRate.setText(interestRate);
            this.viewBinding.tvEmiAmount.setText(emiPerMonth);
            if (!Intrinsics.areEqual(SDKConstants.SUBVENTION, emiType) || subventionType == null) {
                TextView tvEmiType = this.viewBinding.tvEmiType;
                Intrinsics.checkNotNullExpressionValue(tvEmiType, "tvEmiType");
                ExtensionsKt.gone(tvEmiType);
            } else {
                ExtensionsKt.showAndSetText(this.viewBinding.tvEmiType, CardEmiUtils.labelOnPlanAccordingToSubventionType(this.context, subventionType));
            }
            if (this.this$0.getSelectedPosition() == position) {
                this.viewBinding.emiItemRootView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.context, R.drawable.drawable_emi_tenure_item_selected));
                this.viewBinding.imgEmiSelectionTick.setVisibility(0);
            } else {
                this.viewBinding.emiItemRootView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.context, R.drawable.drawable_emi_tenure_item_unselected));
                this.viewBinding.imgEmiSelectionTick.setVisibility(8);
            }
        }

        public static /* synthetic */ void seedData$default(EmiPlanDetailsViewHolder emiPlanDetailsViewHolder, String str, String str2, String str3, int i10, String str4, String str5, int i11, Object obj) {
            if ((i11 & 16) != 0) {
                str4 = null;
            }
            if ((i11 & 32) != 0) {
                str5 = null;
            }
            emiPlanDetailsViewHolder.seedData(str, str2, str3, i10, str4, str5);
        }

        public final void bindView(EmiDetailsModel emiDetail, int position) {
            Intrinsics.checkNotNullParameter(emiDetail, "emiDetail");
            Resources resources = this.context.getResources();
            int i10 = R.string.pg_native_duration;
            String strValueOf = String.valueOf(emiDetail.getInterval());
            if (strValueOf == null) {
                strValueOf = "";
            }
            String string = resources.getString(i10, strValueOf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Resources resources2 = this.context.getResources();
            int i11 = R.string.pg_emi_interest_rate_2;
            String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(emiDetail.getInterestRate());
            if (strPriceWithDecimal == null) {
                strPriceWithDecimal = "";
            }
            String string2 = resources2.getString(i11, strPriceWithDecimal);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Resources resources3 = this.context.getResources();
            int i12 = R.string.pg_native_emi_per_month;
            String strValueOf2 = String.valueOf(emiDetail.getEmiPerMonth());
            String string3 = resources3.getString(i12, strValueOf2 != null ? strValueOf2 : "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            seedData(string, string2, string3, position, emiDetail.emiType(), emiDetail.getSubventionType());
        }
    }

    public EmiPlanDetailsAdapter(int i10, List<EmiDetailsModel> emiPlansList, EmiPlanItemClickListener emiPlanSelectionListener) {
        Intrinsics.checkNotNullParameter(emiPlansList, "emiPlansList");
        Intrinsics.checkNotNullParameter(emiPlanSelectionListener, "emiPlanSelectionListener");
        this.selectedPosition = i10;
        this.emiPlansList = emiPlansList;
        this.emiPlanSelectionListener = emiPlanSelectionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateViewHolder$lambda$0(EmiPlanDetailsAdapter emiPlanDetailsAdapter, int i10) {
        emiPlanDetailsAdapter.onPlanSelection(i10);
        return Unit.INSTANCE;
    }

    private final void onPlanSelection(int clickedPosition) {
        if (this.emiPlansList.isEmpty() || clickedPosition < 0 || clickedPosition >= this.emiPlansList.size()) {
            return;
        }
        this.emiPlanSelectionListener.onPlanSelected(this.emiPlansList.get(clickedPosition), clickedPosition);
    }

    public final List<EmiDetailsModel> getEmiPlansList() {
        return this.emiPlansList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.emiPlansList.size();
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void selectPlan(int position) {
        if (position == -1 || position >= this.emiPlansList.size()) {
            return;
        }
        onPlanSelection(position);
    }

    public final void setEmiPlansList(List<EmiDetailsModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emiPlansList = list;
    }

    public final void setSelectedPosition(int i10) {
        this.selectedPosition = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(EmiPlanDetailsViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(this.emiPlansList.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public EmiPlanDetailsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemEmiTenureDetailsBinding itemEmiTenureDetailsBindingInflate = ItemEmiTenureDetailsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemEmiTenureDetailsBindingInflate, "inflate(...)");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new EmiPlanDetailsViewHolder(this, context, itemEmiTenureDetailsBindingInflate, new Function1() { // from class: net.one97.paytm.nativesdk.emi.adapter.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmiPlanDetailsAdapter.onCreateViewHolder$lambda$0(this.njNibPNp, ((Integer) obj).intValue());
            }
        });
    }
}
