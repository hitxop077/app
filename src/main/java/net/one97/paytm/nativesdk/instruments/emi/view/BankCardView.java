package net.one97.paytm.nativesdk.instruments.emi.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.databinding.BankCardViewBinding;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u0001H\u0016J\u001c\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0002R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/view/BankCardView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "style", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", SFConstants.VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "newCardText", "Landroid/widget/TextView;", "getNewCardText", "()Landroid/widget/TextView;", "setNewCardText", "(Landroid/widget/TextView;)V", "rbNewCard", "Landroid/widget/RadioButton;", "getRbNewCard", "()Landroid/widget/RadioButton;", "setRbNewCard", "(Landroid/widget/RadioButton;)V", "getNewCardView", "inflateBottomSheet", "", "instrumentName", "", "debitCreditHeader", "scanForActivity", "Landroid/app/Activity;", "cont", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankCardView extends LinearLayout {
    public static final int $stable = 8;
    private TextView newCardText;
    private RadioButton rbNewCard;
    private final View view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BankCardView bankCardView, View view) {
        String simpleName = DebitCreditCreditCardsView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        bankCardView.inflateBottomSheet(simpleName, "paymentOptionItem.primaryInfo");
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.CARD_BOTTOM_SHEET, ""));
        }
    }

    private final void inflateBottomSheet(String instrumentName, String debitCreditHeader) {
        GridSelectedBottomSheet gridSelectedBottomSheetNewInstance$default = GridSelectedBottomSheet.Companion.newInstance$default(GridSelectedBottomSheet.INSTANCE, instrumentName, debitCreditHeader, null, 4, null);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.rtsRj().eLbhX59K(R.id.fl_grid_bottomsheet, gridSelectedBottomSheetNewInstance$default, GridSelectedBottomSheet.class.getSimpleName()).qLLw0g();
    }

    public static /* synthetic */ void inflateBottomSheet$default(BankCardView bankCardView, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        bankCardView.inflateBottomSheet(str, str2);
    }

    private final Activity scanForActivity(Context cont) {
        if (cont == null) {
            return null;
        }
        if (cont instanceof Activity) {
            return (Activity) cont;
        }
        if (cont instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) cont).getBaseContext());
        }
        return null;
    }

    public final TextView getNewCardText() {
        return this.newCardText;
    }

    public final RadioButton getRbNewCard() {
        return this.rbNewCard;
    }

    public final View getView() {
        return this.view;
    }

    public final void setNewCardText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.newCardText = textView;
    }

    public final void setRbNewCard(RadioButton radioButton) {
        Intrinsics.checkNotNullParameter(radioButton, "<set-?>");
        this.rbNewCard = radioButton;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        BankCardViewBinding bankCardViewBindingInflate = BankCardViewBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(bankCardViewBindingInflate, "inflate(...)");
        View root = bankCardViewBindingInflate.getRoot();
        this.view = root;
        this.newCardText = (TextView) root.findViewById(R.id.tv_add_card);
        this.rbNewCard = (RadioButton) root.findViewById(R.id.rb_new_card);
        bankCardViewBindingInflate.tvAddCard.setText(context.getString(R.string.pg_add_emi_card, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getBankCode(), MerchantBL.getMerchantInstance().getCardType()));
        root.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankCardView._init_$lambda$0(this.njNibPNp, view);
            }
        });
        scanForActivity(context);
    }

    public LinearLayout getNewCardView() {
        return this;
    }
}
