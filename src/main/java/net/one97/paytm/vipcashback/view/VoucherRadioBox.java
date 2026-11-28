package net.one97.paytm.vipcashback.view;

import Mp.GU39Hcg;
import Mp.HicDZW;
import Mp.W7Cnq5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n61oxo9k.LksRT6;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.view.VoucherRadioBox;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0013\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0013\u0010\u0014R?\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0014R\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lnet/one97/paytm/vipcashback/view/VoucherRadioBox;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", TooltipItemAddressModel.TYPE_ITEM, "<init>", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;)V", "", "select", "", "zDWsfFRp", "(Z)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "listner", "eLbhX59K", "(Lkotlin/jvm/functions/Function1;)V", "njNibPNp", "Lkotlin/jvm/functions/Function1;", "getMLister", "()Lkotlin/jvm/functions/Function1;", "setMLister", "mLister", "vo5p9AUA", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "getModel", "()Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "setModel", "(Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;)V", "model", "Landroid/view/View;", "gmzPK", "Landroid/view/View;", "container", "", "zYD7SXW6", "Ljava/lang/String;", "filterLabel", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoucherRadioBox extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View container;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Function1 mLister;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public VoucherFilterItem model;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String filterLabel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.core.view.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ VoucherRadioBox eLbhX59K;
        public final /* synthetic */ ImageView eszJ2B0a;

        public MY3jR(ImageView imageView, Context context, VoucherRadioBox voucherRadioBox) {
            this.eszJ2B0a = imageView;
            this.aXYSYCVY = context;
            this.eLbhX59K = voucherRadioBox;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.k1RnCK1W(true);
            info.pIeOLUO0(this.eszJ2B0a.isSelected());
            info.k85yoboL(this.aXYSYCVY.getString(HicDZW.accessibility_role_radio_button));
            ViewParent parent = this.eLbhX59K.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                info.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(viewGroup.indexOfChild(this.eLbhX59K), 1, 0, 1, false, this.eszJ2B0a.isSelected()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherRadioBox(Context context, VoucherFilterItem item) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        this.model = item;
        this.filterLabel = "";
        View viewInflate = LayoutInflater.from(context).inflate(GU39Hcg.voucher_filter_status_item, (ViewGroup) null, false);
        this.container = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(W7Cnq5.title);
        String displayName = item.getDisplayName();
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        if (displayName.length() != 0) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            String displayName2 = item.getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName2, "getDisplayName(...)");
            String strC1pvtY = companion.c1pvtY(displayName2);
            this.filterLabel = strC1pvtY;
            textView.setText(strC1pvtY);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(W7Cnq5.radiobutton);
        imageView.setSelected(item.isSelected());
        textView.setImportantForAccessibility(2);
        imageView.setImportantForAccessibility(2);
        viewInflate.setContentDescription(this.filterLabel);
        B7egvu.iQPti(viewInflate, new MY3jR(imageView, context, this));
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: fq.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VoucherRadioBox.aXYSYCVY(this.njNibPNp, view);
            }
        });
        addView(viewInflate);
    }

    public static final void aXYSYCVY(VoucherRadioBox voucherRadioBox, View view) {
        Function1 function1 = voucherRadioBox.mLister;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(voucherRadioBox.getId()));
        }
    }

    public final void eLbhX59K(Function1 listner) {
        Intrinsics.checkNotNullParameter(listner, "listner");
        this.mLister = listner;
    }

    public final Function1<Integer, Unit> getMLister() {
        return this.mLister;
    }

    public final VoucherFilterItem getModel() {
        return this.model;
    }

    public final void setMLister(Function1<? super Integer, Unit> function1) {
        this.mLister = function1;
    }

    public final void setModel(VoucherFilterItem voucherFilterItem) {
        Intrinsics.checkNotNullParameter(voucherFilterItem, "<set-?>");
        this.model = voucherFilterItem;
    }

    public final void zDWsfFRp(boolean select) {
        ((ImageView) findViewById(W7Cnq5.radiobutton)).setSelected(select);
        this.model.setSelected(false);
        View view = this.container;
        if (view != null) {
            view.sendAccessibilityEvent(EmiUtil.EMI_PLAN_REQUEST_CODE);
        }
        invalidate();
    }
}
