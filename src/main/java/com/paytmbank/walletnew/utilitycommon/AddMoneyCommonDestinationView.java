package com.paytmbank.walletnew.utilitycommon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytmbank.walletnew.IGmZk;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.V5yw5Kcl;
import com.paytmbank.walletnew.VxC6IxVA;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000eJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0012R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0018\u00103\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010*R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.¨\u0006:"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/AddMoneyCommonDestinationView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Lcom/paytmbank/walletnew/IGmZk;", "cardType", "<init>", "(Landroid/content/Context;Lcom/paytmbank/walletnew/IGmZk;)V", "", "setTitleBasedOnDestinationType", "(Lcom/paytmbank/walletnew/IGmZk;)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "", "enable", "setRadioButtonEnable", "(Z)V", "contentValue", "setRadioButtonContentDescription", "subTitle", "setSubTitle", "Landroid/graphics/drawable/Drawable;", SFMiYa.SOURCE_PARAM, "setCardIcon", "(Landroid/graphics/drawable/Drawable;)V", "setHorizontalLineVisible", "()V", "text", "setOtherText", "Landroid/view/View$OnClickListener;", "onClickListener", "setOtherTextClickListner", "(Landroid/view/View$OnClickListener;)V", "setDisabled", "Landroid/view/LayoutInflater;", "njNibPNp", "Landroid/view/LayoutInflater;", "mInflater", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "mTitle", "Landroid/widget/ImageView;", "gmzPK", "Landroid/widget/ImageView;", "mRadioButton", "zYD7SXW6", "mSubTitle", "xINpNt2d", "mOtherTextView", "Landroid/view/View;", "fdmP9GD", "Landroid/view/View;", "horizontalLineView", "vskcqLTQ", "mCardIcon", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyCommonDestinationView extends LinearLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View horizontalLineView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ImageView mRadioButton;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public LayoutInflater mInflater;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView mTitle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView mCardIcon;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView mOtherTextView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mSubTitle;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[IGmZk.values().length];
            try {
                iArr[IGmZk.TO_WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IGmZk.TO_GIFTVOUCHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMoneyCommonDestinationView(Context context, IGmZk cardType) {
        super(context);
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Object systemService = context != null ? context.getSystemService("layout_inflater") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        this.mInflater = layoutInflater;
        Intrinsics.checkNotNull(layoutInflater);
        View viewInflate = layoutInflater.inflate(UpCEL.layout_addmoney_destination_view, (ViewGroup) null);
        removeAllViews();
        addView(viewInflate);
        this.mTitle = viewInflate != null ? (TextView) viewInflate.findViewById(IN53Wicu.title) : null;
        this.mSubTitle = viewInflate != null ? (TextView) viewInflate.findViewById(IN53Wicu.subTitle) : null;
        this.mOtherTextView = viewInflate != null ? (TextView) viewInflate.findViewById(IN53Wicu.otherText) : null;
        this.mRadioButton = viewInflate != null ? (ImageView) viewInflate.findViewById(IN53Wicu.radio_button) : null;
        this.mCardIcon = viewInflate != null ? (ImageView) viewInflate.findViewById(IN53Wicu.card_type_iv) : null;
        this.horizontalLineView = viewInflate != null ? viewInflate.findViewById(IN53Wicu.horizontal_line) : null;
        setTitleBasedOnDestinationType(cardType);
    }

    private final void setTitleBasedOnDestinationType(IGmZk cardType) {
        int i10 = MY3jR.eszJ2B0a[cardType.ordinal()];
        if (i10 == 1) {
            String string = getContext().getString(KOcix7AQ.paytm_wallet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setTitle(string);
            setCardIcon(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.ic_wallet_bal_copy));
            return;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string2 = getContext().getString(KOcix7AQ.paytm_giftvoucher);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setTitle(string2);
        setCardIcon(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), VxC6IxVA.uam_ic_gift_voucher));
    }

    public final void setCardIcon(Drawable src) {
        ImageView imageView = this.mCardIcon;
        if (imageView != null) {
            imageView.setImageDrawable(src);
        }
    }

    public final void setDisabled(boolean enable) {
        ImageView imageView = this.mRadioButton;
        if (imageView != null) {
            imageView.setEnabled(enable);
        }
    }

    public final void setHorizontalLineVisible() {
        View view = this.horizontalLineView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void setOtherText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.mSubTitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mOtherTextView;
        if (textView2 != null) {
            V5yw5Kcl.rtsRj(textView2, text);
        }
    }

    public final void setOtherTextClickListner(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        TextView textView = this.mOtherTextView;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public final void setRadioButtonContentDescription(String contentValue) {
        ImageView imageView = this.mRadioButton;
        if (imageView != null) {
            imageView.setContentDescription(contentValue);
        }
    }

    public final void setRadioButtonEnable(boolean enable) {
        if (enable) {
            ImageView imageView = this.mRadioButton;
            if (imageView != null) {
                imageView.setImageResource(VxC6IxVA.ic_radio_active_addmoney_addmoney);
            }
            TextView textView = this.mTitle;
            if (textView != null) {
                V5yw5Kcl.osx7Pl0E(textView, true);
                return;
            }
            return;
        }
        ImageView imageView2 = this.mRadioButton;
        if (imageView2 != null) {
            imageView2.setImageResource(VxC6IxVA.ic_radio_inactive_addmoney);
        }
        TextView textView2 = this.mTitle;
        if (textView2 != null) {
            V5yw5Kcl.osx7Pl0E(textView2, false);
        }
    }

    public final void setSubTitle(String subTitle) {
        TextView textView = this.mSubTitle;
        if (textView != null) {
            V5yw5Kcl.rtsRj(textView, subTitle);
        }
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.mTitle;
        if (textView != null) {
            V5yw5Kcl.rtsRj(textView, title);
        }
    }
}
