package net.one97.paytm.nativesdk.instruments.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.GridPaymentOptionItem;
import net.one97.paytm.nativesdk.common.view.adapter.GridPaymentOptionAdapter;
import net.one97.paytm.nativesdk.databinding.GridPaymentOptionViewBinding;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0016J\u001c\u0010\u001d\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001f\u001a\u00020\u001bJ\u0010\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/GridPaymentOptionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/one97/paytm/nativesdk/instruments/common/GridCommunication;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mGridPaymentOptionItemList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "binding", "Lnet/one97/paytm/nativesdk/databinding/GridPaymentOptionViewBinding;", "mGridPaymentOptionAdapter", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter;", "getMGridPaymentOptionAdapter", "()Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter;", "mGridPaymentOptionAdapter$delegate", "Lkotlin/Lazy;", "openDebitCreditCardView", "setItemListener", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;", "showHideHeader", "show", "", "resetView", "setPaymentOptionList", "list", "isBorderCorner", "showErrorMsg", "errorMessage", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridPaymentOptionView extends ConstraintLayout implements GridCommunication {
    public static final int $stable = 8;
    private GridPaymentOptionViewBinding binding;

    /* JADX INFO: renamed from: mGridPaymentOptionAdapter$delegate, reason: from kotlin metadata */
    private final Lazy mGridPaymentOptionAdapter;
    private ArrayList<GridPaymentOptionItem> mGridPaymentOptionItemList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridPaymentOptionView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mGridPaymentOptionItemList = new ArrayList<>();
        this.mGridPaymentOptionAdapter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.instruments.common.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GridPaymentOptionView.mGridPaymentOptionAdapter_delegate$lambda$0(this.njNibPNp);
            }
        });
        GridPaymentOptionViewBinding gridPaymentOptionViewBindingInflate = GridPaymentOptionViewBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = gridPaymentOptionViewBindingInflate;
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding = null;
        if (gridPaymentOptionViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBindingInflate = null;
        }
        gridPaymentOptionViewBindingInflate.rvGridViewPaymentOptions.setAdapter(getMGridPaymentOptionAdapter());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(1);
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding2 = this.binding;
        if (gridPaymentOptionViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBinding2 = null;
        }
        gridPaymentOptionViewBinding2.rvGridViewPaymentOptions.setLayoutManager(linearLayoutManager);
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding3 = this.binding;
        if (gridPaymentOptionViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBinding3 = null;
        }
        Context context2 = gridPaymentOptionViewBinding3.rvGridViewPaymentOptions.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        MorePaymentsItemDecoration morePaymentsItemDecoration = new MorePaymentsItemDecoration(context2, R.drawable.grid_options_separator);
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding4 = this.binding;
        if (gridPaymentOptionViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gridPaymentOptionViewBinding = gridPaymentOptionViewBinding4;
        }
        gridPaymentOptionViewBinding.rvGridViewPaymentOptions.addItemDecoration(morePaymentsItemDecoration);
    }

    private final GridPaymentOptionAdapter getMGridPaymentOptionAdapter() {
        return (GridPaymentOptionAdapter) this.mGridPaymentOptionAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GridPaymentOptionAdapter mGridPaymentOptionAdapter_delegate$lambda$0(GridPaymentOptionView gridPaymentOptionView) {
        return new GridPaymentOptionAdapter(gridPaymentOptionView.mGridPaymentOptionItemList, null, gridPaymentOptionView);
    }

    public final GridPaymentOptionItem openDebitCreditCardView() {
        ArrayList<GridPaymentOptionItem> arrayList = this.mGridPaymentOptionItemList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            GridPaymentOptionItem gridPaymentOptionItem = (GridPaymentOptionItem) obj;
            String primaryInfo = gridPaymentOptionItem.getPrimaryInfo();
            String string = getResources().getString(R.string.pg_credit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!StringsKt.contains((CharSequence) primaryInfo, (CharSequence) string, false)) {
                String primaryInfo2 = gridPaymentOptionItem.getPrimaryInfo();
                String string2 = getResources().getString(R.string.pg_prepaid_and_Debit);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (StringsKt.contains((CharSequence) primaryInfo2, (CharSequence) string2, false)) {
                }
            }
            arrayList2.add(obj);
        }
        if (arrayList2.size() > 0) {
            return (GridPaymentOptionItem) arrayList2.get(0);
        }
        return null;
    }

    public final void resetView() {
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding = this.binding;
        if (gridPaymentOptionViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBinding = null;
        }
        TextView textView = gridPaymentOptionViewBinding.errorMsg;
        if (textView != null) {
            ExtensionsKt.gone(textView);
        }
    }

    public final void setItemListener(GridPaymentOptionAdapter.GridPaymentOptionClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMGridPaymentOptionAdapter().setListener(listener);
    }

    public final void setPaymentOptionList(ArrayList<GridPaymentOptionItem> list, boolean isBorderCorner) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mGridPaymentOptionItemList.clear();
        this.mGridPaymentOptionItemList.addAll(list);
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding = null;
        if (isBorderCorner) {
            GridPaymentOptionViewBinding gridPaymentOptionViewBinding2 = this.binding;
            if (gridPaymentOptionViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridPaymentOptionViewBinding2 = null;
            }
            gridPaymentOptionViewBinding2.newPaymentOptionView.setBackground(GU39Hcg.ivfTYNl(getResources(), R.drawable.bg_payment_option_card, null));
            GridPaymentOptionViewBinding gridPaymentOptionViewBinding3 = this.binding;
            if (gridPaymentOptionViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gridPaymentOptionViewBinding = gridPaymentOptionViewBinding3;
            }
            ViewGroup.LayoutParams layoutParams = gridPaymentOptionViewBinding.newPaymentOptionView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        } else {
            GridPaymentOptionViewBinding gridPaymentOptionViewBinding4 = this.binding;
            if (gridPaymentOptionViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridPaymentOptionViewBinding4 = null;
            }
            gridPaymentOptionViewBinding4.newPaymentOptionView.setBackground(null);
            GridPaymentOptionViewBinding gridPaymentOptionViewBinding5 = this.binding;
            if (gridPaymentOptionViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gridPaymentOptionViewBinding = gridPaymentOptionViewBinding5;
            }
            ViewGroup.LayoutParams layoutParams2 = gridPaymentOptionViewBinding.newPaymentOptionView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, 0, 0);
        }
        getMGridPaymentOptionAdapter().notifyDataSetChanged();
    }

    @Override // net.one97.paytm.nativesdk.instruments.common.GridCommunication
    public void showErrorMsg(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding = this.binding;
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding2 = null;
        if (gridPaymentOptionViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBinding = null;
        }
        TextView textView = gridPaymentOptionViewBinding.errorMsg;
        if (textView != null) {
            textView.setText(errorMessage);
        }
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding3 = this.binding;
        if (gridPaymentOptionViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gridPaymentOptionViewBinding2 = gridPaymentOptionViewBinding3;
        }
        TextView textView2 = gridPaymentOptionViewBinding2.errorMsg;
        if (textView2 != null) {
            ExtensionsKt.visible(textView2);
        }
    }

    public final void showHideHeader(boolean show) {
        GridPaymentOptionViewBinding gridPaymentOptionViewBinding = this.binding;
        if (gridPaymentOptionViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridPaymentOptionViewBinding = null;
        }
        TextView tvChoosePaymentSource = gridPaymentOptionViewBinding.tvChoosePaymentSource;
        Intrinsics.checkNotNullExpressionValue(tvChoosePaymentSource, "tvChoosePaymentSource");
        ExtensionsKt.setVisibility(tvChoosePaymentSource, show);
    }
}
