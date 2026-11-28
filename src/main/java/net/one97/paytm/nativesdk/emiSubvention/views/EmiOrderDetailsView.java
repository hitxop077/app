package net.one97.paytm.nativesdk.emiSubvention.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.W7Cnq5;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ku.XbU7b;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.EmiOrderDetailRowBinding;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.Gratifications;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0014\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\u0018\u0010\u001f\u001a\u00020\r2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/views/EmiOrderDetailsView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/EmiOrderDetailRowBinding;", "decimalFormat", "", "bindView", "", "planDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;", "itemValue", "getTotalPrice", "getTotalInterest", SDKConstants.KEY_TOTAL_INTEREST, "", "getEffectivePrice", EMIConstants.EFFECTIVE_PRICE, "getCashbackType", "gratifications", "", "Lnet/one97/paytm/nativesdk/emiSubvention/models/Gratifications;", "isCashbackType", "", "getTotalCashBack", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiOrderDetailsView extends FrameLayout {
    public static final int $stable = 8;
    private final String decimalFormat;
    private EmiOrderDetailRowBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmiOrderDetailsView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    private final String getCashbackType(List<? extends Gratifications> gratifications) {
        StringBuilder sb2 = new StringBuilder();
        if (gratifications != null) {
            int i10 = 0;
            for (Object obj : gratifications) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Gratifications gratifications2 = (Gratifications) obj;
                sb2.append(getContext().getString(R.string.pg_native_emi));
                sb2.append(" ");
                sb2.append(gratifications2 != null ? gratifications2.getLabel() : null);
                if (i10 != gratifications.size() - 1 && !TextUtils.isEmpty(sb2)) {
                    sb2.append(XbU7b.ANY_NON_NULL_MARKER);
                }
                i10 = i11;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String getEffectivePrice(double effectivePrice) {
        return getContext().getString(R.string.pg_rupee_symbol) + new DecimalFormat(this.decimalFormat, new DecimalFormatSymbols(Locale.US)).format(effectivePrice);
    }

    private final String getTotalCashBack(List<? extends Gratifications> gratifications) {
        Double value;
        if (gratifications == null) {
            return "";
        }
        double dDoubleValue = 0.0d;
        for (Gratifications gratifications2 : gratifications) {
            dDoubleValue += (gratifications2 == null || (value = gratifications2.getValue()) == null) ? 0.0d : value.doubleValue();
        }
        return "- " + getContext().getString(R.string.pg_rupee_symbol) + new DecimalFormat(this.decimalFormat, new DecimalFormatSymbols(Locale.US)).format(dDoubleValue);
    }

    private final String getTotalInterest(double totalInterest) {
        return "+ " + getContext().getString(R.string.pg_rupee_symbol) + new DecimalFormat(this.decimalFormat, new DecimalFormatSymbols(Locale.US)).format(totalInterest);
    }

    private final String getTotalPrice(String itemValue) {
        if (!ExtensionsKt.isNotNullNotBlank(itemValue)) {
            return " ";
        }
        return getContext().getString(R.string.pg_rupee_symbol) + itemValue;
    }

    private final boolean isCashbackType(List<? extends Gratifications> gratifications) {
        if (gratifications == null) {
            return false;
        }
        Iterator<? extends Gratifications> it2 = gratifications.iterator();
        while (it2.hasNext()) {
            if (it2.next().getType().equals("CASHBACK")) {
                return true;
            }
        }
        return false;
    }

    public final void bindView(PlanDetail planDetail, String itemValue) {
        TextView textView;
        Group group;
        Group group2;
        LinearLayout linearLayout;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        if (planDetail != null) {
            if (ExtensionsKt.isNotNullNotBlank(itemValue)) {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding = this.viewBinding;
                if (emiOrderDetailRowBinding != null && (textView8 = emiOrderDetailRowBinding.pgProductPriceValue) != null) {
                    textView8.setText(getTotalPrice(itemValue));
                }
            } else {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding2 = this.viewBinding;
                if (emiOrderDetailRowBinding2 != null && (textView = emiOrderDetailRowBinding2.pgProductPriceValue) != null) {
                    ExtensionsKt.gone(textView);
                }
            }
            Double interest = planDetail.getInterest();
            Intrinsics.checkNotNullExpressionValue(interest, "getInterest(...)");
            String totalInterest = getTotalInterest(interest.doubleValue());
            if (ExtensionsKt.isNotNullNotBlank(totalInterest)) {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding3 = this.viewBinding;
                if (emiOrderDetailRowBinding3 != null && (textView7 = emiOrderDetailRowBinding3.pgTotalInterestxt) != null) {
                    textView7.setText(totalInterest);
                }
            } else {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding4 = this.viewBinding;
                if (emiOrderDetailRowBinding4 != null && (group = emiOrderDetailRowBinding4.grpTotalInterest) != null) {
                    ExtensionsKt.gone(group);
                }
            }
            Double effectivePrice = planDetail.getEffectivePrice();
            Intrinsics.checkNotNullExpressionValue(effectivePrice, "getEffectivePrice(...)");
            String effectivePrice2 = getEffectivePrice(effectivePrice.doubleValue());
            if (ExtensionsKt.isNotNullNotBlank(effectivePrice2)) {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding5 = this.viewBinding;
                if (emiOrderDetailRowBinding5 != null && (textView6 = emiOrderDetailRowBinding5.pgEffectivePricetxt) != null) {
                    textView6.setText(effectivePrice2);
                }
            } else {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding6 = this.viewBinding;
                if (emiOrderDetailRowBinding6 != null && (group2 = emiOrderDetailRowBinding6.grpTotalInterest) != null) {
                    ExtensionsKt.gone(group2);
                }
            }
            String cashbackType = getCashbackType(planDetail.getGratifications());
            if (ExtensionsKt.isNotNullNotBlank(cashbackType)) {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding7 = this.viewBinding;
                if (emiOrderDetailRowBinding7 != null && (textView5 = emiOrderDetailRowBinding7.pgEmiCashbackType) != null) {
                    textView5.setText(cashbackType);
                }
                if (isCashbackType(planDetail.getGratifications())) {
                    EmiOrderDetailRowBinding emiOrderDetailRowBinding8 = this.viewBinding;
                    if (emiOrderDetailRowBinding8 != null && (textView4 = emiOrderDetailRowBinding8.pgCashbackString) != null) {
                        ExtensionsKt.visible(textView4);
                    }
                } else {
                    EmiOrderDetailRowBinding emiOrderDetailRowBinding9 = this.viewBinding;
                    if (emiOrderDetailRowBinding9 != null && (textView3 = emiOrderDetailRowBinding9.pgCashbackString) != null) {
                        ExtensionsKt.gone(textView3);
                    }
                }
            }
            String totalCashBack = getTotalCashBack(planDetail.getGratifications());
            if (ExtensionsKt.isNotNullNotBlank(totalCashBack)) {
                EmiOrderDetailRowBinding emiOrderDetailRowBinding10 = this.viewBinding;
                if (emiOrderDetailRowBinding10 == null || (textView2 = emiOrderDetailRowBinding10.pgTotalCashbackTxt) == null) {
                    return;
                }
                textView2.setText(totalCashBack);
                return;
            }
            EmiOrderDetailRowBinding emiOrderDetailRowBinding11 = this.viewBinding;
            if (emiOrderDetailRowBinding11 == null || (linearLayout = emiOrderDetailRowBinding11.pgEmiCashbackRoot) == null) {
                return;
            }
            ExtensionsKt.gone(linearLayout);
        }
    }

    public /* synthetic */ EmiOrderDetailsView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmiOrderDetailsView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.decimalFormat = "##,##,##0";
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.viewBinding = (EmiOrderDetailRowBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.emi_order_detail_row, this, true);
    }
}
