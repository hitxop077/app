package net.one97.paytm.nativesdk.emiSubvention.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.databinding.ItemEmiItemWiseListBinding;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB'\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter$EmiItemWiseListViewHolder;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", "mEmiItemWiseList", "", "fromEmi", "<init>", "(Ljava/util/ArrayList;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter$EmiItemWiseListViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter$EmiItemWiseListViewHolder;I)V", "Ljava/util/ArrayList;", "Z", "EmiItemWiseListViewHolder", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiItemWiseListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final boolean fromEmi;
    private final ArrayList<EmiItemWiseDetailsModel> mEmiItemWiseList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter$EmiItemWiseListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/ItemEmiItemWiseListBinding;", "thisItem", "Landroid/content/Context;", "context", "<init>", "(Lnet/one97/paytm/nativesdk/emiSubvention/adapters/EmiItemWiseListAdapter;Lnet/one97/paytm/nativesdk/databinding/ItemEmiItemWiseListBinding;Landroid/content/Context;)V", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "data", "", "onBind", "(Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;)V", "Lnet/one97/paytm/nativesdk/databinding/ItemEmiItemWiseListBinding;", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class EmiItemWiseListViewHolder extends RecyclerView.GMtmhHQ {
        private final Context context;
        final /* synthetic */ EmiItemWiseListAdapter this$0;
        private final ItemEmiItemWiseListBinding thisItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiItemWiseListViewHolder(EmiItemWiseListAdapter emiItemWiseListAdapter, ItemEmiItemWiseListBinding thisItem, Context context) {
            super(thisItem.getRoot());
            Intrinsics.checkNotNullParameter(thisItem, "thisItem");
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = emiItemWiseListAdapter;
            this.thisItem = thisItem;
            this.context = context;
        }

        public final void onBind(EmiItemWiseDetailsModel data) {
            String string;
            Intrinsics.checkNotNullParameter(data, "data");
            this.thisItem.tvItemName.setText(data.getItemName());
            TextView textView = this.thisItem.tvPrice;
            Context context = this.context;
            int i10 = R.string.pg_emi_amount_val;
            textView.setText(context.getString(i10, data.getPrice()));
            if (ExtensionsKt.safeDouble(data.getBankOfferDiscount()) > 0.0d) {
                TextView tvAdditionalDiscount = this.thisItem.tvAdditionalDiscount;
                Intrinsics.checkNotNullExpressionValue(tvAdditionalDiscount, "tvAdditionalDiscount");
                ExtensionsKt.visible(tvAdditionalDiscount);
                TextView tvLabelAdditionalDiscount = this.thisItem.tvLabelAdditionalDiscount;
                Intrinsics.checkNotNullExpressionValue(tvLabelAdditionalDiscount, "tvLabelAdditionalDiscount");
                ExtensionsKt.visible(tvLabelAdditionalDiscount);
                this.thisItem.tvAdditionalDiscount.setText(this.context.getString(i10, ExtensionsKt.priceWithDecimal(data.getBankOfferDiscount())));
            } else {
                TextView tvAdditionalDiscount2 = this.thisItem.tvAdditionalDiscount;
                Intrinsics.checkNotNullExpressionValue(tvAdditionalDiscount2, "tvAdditionalDiscount");
                ExtensionsKt.gone(tvAdditionalDiscount2);
                TextView tvLabelAdditionalDiscount2 = this.thisItem.tvLabelAdditionalDiscount;
                Intrinsics.checkNotNullExpressionValue(tvLabelAdditionalDiscount2, "tvLabelAdditionalDiscount");
                ExtensionsKt.gone(tvLabelAdditionalDiscount2);
            }
            if (ExtensionsKt.safeDouble(data.getBankOfferCashback()) > 0.0d) {
                TextView tvAdditionalCashback = this.thisItem.tvAdditionalCashback;
                Intrinsics.checkNotNullExpressionValue(tvAdditionalCashback, "tvAdditionalCashback");
                ExtensionsKt.visible(tvAdditionalCashback);
                TextView tvLabelAdditionalCashback = this.thisItem.tvLabelAdditionalCashback;
                Intrinsics.checkNotNullExpressionValue(tvLabelAdditionalCashback, "tvLabelAdditionalCashback");
                ExtensionsKt.visible(tvLabelAdditionalCashback);
                this.thisItem.tvAdditionalCashback.setText(this.context.getString(i10, ExtensionsKt.priceWithDecimal(data.getBankOfferCashback())));
            } else {
                TextView tvAdditionalCashback2 = this.thisItem.tvAdditionalCashback;
                Intrinsics.checkNotNullExpressionValue(tvAdditionalCashback2, "tvAdditionalCashback");
                ExtensionsKt.gone(tvAdditionalCashback2);
                TextView tvLabelAdditionalCashback2 = this.thisItem.tvLabelAdditionalCashback;
                Intrinsics.checkNotNullExpressionValue(tvLabelAdditionalCashback2, "tvLabelAdditionalCashback");
                ExtensionsKt.gone(tvLabelAdditionalCashback2);
            }
            if (ExtensionsKt.safeDouble(data.getSubventionOfferDiscount()) > 0.0d) {
                TextView tvEmiDiscount = this.thisItem.tvEmiDiscount;
                Intrinsics.checkNotNullExpressionValue(tvEmiDiscount, "tvEmiDiscount");
                ExtensionsKt.visible(tvEmiDiscount);
                TextView tvLabelEmiDiscount = this.thisItem.tvLabelEmiDiscount;
                Intrinsics.checkNotNullExpressionValue(tvLabelEmiDiscount, "tvLabelEmiDiscount");
                ExtensionsKt.visible(tvLabelEmiDiscount);
                this.thisItem.tvEmiDiscount.setText(this.context.getString(i10, ExtensionsKt.priceWithDecimal(data.getSubventionOfferDiscount())));
            } else {
                TextView tvEmiDiscount2 = this.thisItem.tvEmiDiscount;
                Intrinsics.checkNotNullExpressionValue(tvEmiDiscount2, "tvEmiDiscount");
                ExtensionsKt.gone(tvEmiDiscount2);
                TextView tvLabelEmiDiscount2 = this.thisItem.tvLabelEmiDiscount;
                Intrinsics.checkNotNullExpressionValue(tvLabelEmiDiscount2, "tvLabelEmiDiscount");
                ExtensionsKt.gone(tvLabelEmiDiscount2);
            }
            if (ExtensionsKt.safeDouble(data.getSubventionOfferCashback()) > 0.0d) {
                TextView tvEmiCashback = this.thisItem.tvEmiCashback;
                Intrinsics.checkNotNullExpressionValue(tvEmiCashback, "tvEmiCashback");
                ExtensionsKt.visible(tvEmiCashback);
                TextView tvLabelEmiCashback = this.thisItem.tvLabelEmiCashback;
                Intrinsics.checkNotNullExpressionValue(tvLabelEmiCashback, "tvLabelEmiCashback");
                ExtensionsKt.visible(tvLabelEmiCashback);
                this.thisItem.tvEmiCashback.setText(this.context.getString(i10, ExtensionsKt.priceWithDecimal(data.getSubventionOfferCashback())));
            } else {
                TextView tvEmiCashback2 = this.thisItem.tvEmiCashback;
                Intrinsics.checkNotNullExpressionValue(tvEmiCashback2, "tvEmiCashback");
                ExtensionsKt.gone(tvEmiCashback2);
                TextView tvLabelEmiCashback2 = this.thisItem.tvLabelEmiCashback;
                Intrinsics.checkNotNullExpressionValue(tvLabelEmiCashback2, "tvLabelEmiCashback");
                ExtensionsKt.gone(tvLabelEmiCashback2);
            }
            if (ExtensionsKt.isNotNullNotBlank(data.getPayableAmount())) {
                TextView tvPayableAmountNew = this.thisItem.tvPayableAmountNew;
                Intrinsics.checkNotNullExpressionValue(tvPayableAmountNew, "tvPayableAmountNew");
                ExtensionsKt.visible(tvPayableAmountNew);
                TextView tvLabelEffectivePriceNew = this.thisItem.tvLabelEffectivePriceNew;
                Intrinsics.checkNotNullExpressionValue(tvLabelEffectivePriceNew, "tvLabelEffectivePriceNew");
                ExtensionsKt.visible(tvLabelEffectivePriceNew);
                this.thisItem.tvPayableAmountNew.setText(this.context.getString(i10, AmountFormatUtils.priceWithDecimal(data.getPayableAmount())));
            } else {
                TextView tvPayableAmountNew2 = this.thisItem.tvPayableAmountNew;
                Intrinsics.checkNotNullExpressionValue(tvPayableAmountNew2, "tvPayableAmountNew");
                ExtensionsKt.gone(tvPayableAmountNew2);
                TextView tvLabelEffectivePriceNew2 = this.thisItem.tvLabelEffectivePriceNew;
                Intrinsics.checkNotNullExpressionValue(tvLabelEffectivePriceNew2, "tvLabelEffectivePriceNew");
                ExtensionsKt.gone(tvLabelEffectivePriceNew2);
            }
            AppCompatTextView tvStandardEmiLabel = this.thisItem.tvStandardEmiLabel;
            Intrinsics.checkNotNullExpressionValue(tvStandardEmiLabel, "tvStandardEmiLabel");
            ExtensionsKt.gone(tvStandardEmiLabel);
            AppCompatTextView tvSubventionEmiLabel = this.thisItem.tvSubventionEmiLabel;
            Intrinsics.checkNotNullExpressionValue(tvSubventionEmiLabel, "tvSubventionEmiLabel");
            ExtensionsKt.gone(tvSubventionEmiLabel);
            if (!this.this$0.fromEmi) {
                AppCompatTextView tvSubventionEmiLabel2 = this.thisItem.tvSubventionEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvSubventionEmiLabel2, "tvSubventionEmiLabel");
                ExtensionsKt.gone(tvSubventionEmiLabel2);
                AppCompatTextView tvStandardEmiLabel2 = this.thisItem.tvStandardEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvStandardEmiLabel2, "tvStandardEmiLabel");
                ExtensionsKt.gone(tvStandardEmiLabel2);
                return;
            }
            if (data.getEmiType() == SDKConstants.EmiType.STANDARD) {
                AppCompatTextView tvStandardEmiLabel3 = this.thisItem.tvStandardEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvStandardEmiLabel3, "tvStandardEmiLabel");
                ExtensionsKt.visible(tvStandardEmiLabel3);
                return;
            }
            if (data.getEmiType() != SDKConstants.EmiType.SUBVENTION) {
                AppCompatTextView tvSubventionEmiLabel3 = this.thisItem.tvSubventionEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvSubventionEmiLabel3, "tvSubventionEmiLabel");
                ExtensionsKt.gone(tvSubventionEmiLabel3);
                AppCompatTextView tvStandardEmiLabel4 = this.thisItem.tvStandardEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvStandardEmiLabel4, "tvStandardEmiLabel");
                ExtensionsKt.visible(tvStandardEmiLabel4);
                return;
            }
            AppCompatTextView tvStandardEmiLabel5 = this.thisItem.tvStandardEmiLabel;
            Intrinsics.checkNotNullExpressionValue(tvStandardEmiLabel5, "tvStandardEmiLabel");
            ExtensionsKt.gone(tvStandardEmiLabel5);
            if (SDKConstants.EmiSubventionType.ZERO_COST == data.getSubventionType()) {
                string = this.context.getString(R.string.pg_no_cost_emi);
            } else {
                string = SDKConstants.EmiSubventionType.LOW_COST == data.getSubventionType() ? this.context.getString(R.string.pg_low_cost_emi) : "";
            }
            Intrinsics.checkNotNull(string);
            if (string.length() <= 0) {
                AppCompatTextView tvSubventionEmiLabel4 = this.thisItem.tvSubventionEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvSubventionEmiLabel4, "tvSubventionEmiLabel");
                ExtensionsKt.gone(tvSubventionEmiLabel4);
            } else {
                AppCompatTextView tvSubventionEmiLabel5 = this.thisItem.tvSubventionEmiLabel;
                Intrinsics.checkNotNullExpressionValue(tvSubventionEmiLabel5, "tvSubventionEmiLabel");
                ExtensionsKt.visible(tvSubventionEmiLabel5);
                this.thisItem.tvSubventionEmiLabel.setText(string);
            }
        }
    }

    public EmiItemWiseListAdapter(ArrayList<EmiItemWiseDetailsModel> mEmiItemWiseList, boolean z10) {
        Intrinsics.checkNotNullParameter(mEmiItemWiseList, "mEmiItemWiseList");
        this.mEmiItemWiseList = mEmiItemWiseList;
        this.fromEmi = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mEmiItemWiseList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(EmiItemWiseListViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        EmiItemWiseDetailsModel emiItemWiseDetailsModel = this.mEmiItemWiseList.get(position);
        Intrinsics.checkNotNullExpressionValue(emiItemWiseDetailsModel, "get(...)");
        holder.onBind(emiItemWiseDetailsModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public EmiItemWiseListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemEmiItemWiseListBinding itemEmiItemWiseListBindingInflate = ItemEmiItemWiseListBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemEmiItemWiseListBindingInflate, "inflate(...)");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new EmiItemWiseListViewHolder(this, itemEmiItemWiseListBindingInflate, context);
    }
}
