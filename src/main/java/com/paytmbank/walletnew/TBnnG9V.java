package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/paytmbank/walletnew/TBnnG9V;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "d", "Landroid/widget/ImageView;", "njNibPNp", "Landroid/widget/ImageView;", "ivClose", "Landroid/widget/Button;", "vo5p9AUA", "Landroid/widget/Button;", "btnActivate", "Landroid/widget/CheckBox;", "gmzPK", "Landroid/widget/CheckBox;", "tncCb", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvTnc", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TBnnG9V extends OkJT6HP {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CheckBox tncCb;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ImageView ivClose;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Button btnActivate;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvTnc;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(String str) {
            this.vo5p9AUA = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            FragmentActivity activity = TBnnG9V.this.getActivity();
            if (activity != null) {
                String str = this.vo5p9AUA;
                TBnnG9V tBnnG9V = TBnnG9V.this;
                Intent intentForAJRWebViewActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntentForAJRWebViewActivity(activity);
                intentForAJRWebViewActivity.putExtra("url", str);
                intentForAJRWebViewActivity.putExtra("title", tBnnG9V.getString(KOcix7AQ.am_walletcard_tnc));
                activity.startActivity(intentForAJRWebViewActivity);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    public static final void dxmdhl6(TBnnG9V tBnnG9V, View view) {
        tBnnG9V.dismiss();
    }

    public static final void oBgel(TBnnG9V tBnnG9V, View view) {
        CheckBox checkBox = tBnnG9V.tncCb;
        if (checkBox == null || !checkBox.isChecked()) {
            return;
        }
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addMoneyListener.checkDeepLinking(context, companion.getAddMoneyListener().getStringfromGTM("amWalletCardActivationDeeplink", "paytmmp://payment_bank?featuretype=prepaid_card&userType=new"));
        MkXy0K3.oZ7qYn(view.getContext(), "paytm_wallet_card", "activate_click", "paytm_wallet_card_intro", "activate", null);
    }

    public static final void oXxpXY(TBnnG9V tBnnG9V, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        Button button = tBnnG9V.btnActivate;
        if (button != null) {
            button.setEnabled(z10);
        }
        if (z10) {
            Button button2 = tBnnG9V.btnActivate;
            if (button2 != null) {
                button2.setAlpha(1.0f);
                return;
            }
            return;
        }
        Button button3 = tBnnG9V.btnActivate;
        if (button3 != null) {
            button3.setAlpha(0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wPmIc(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior.from((FrameLayout) viewFindViewById).setState(3);
    }

    public final void d() {
        MY3jR mY3jR = new MY3jR(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("amWalletCardTncUrl", AddMoneyConstants.ADD_MONEY_GV_KNOW_MORE_URL));
        String string = getString(KOcix7AQ.am_walletcard_tnc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = getString(KOcix7AQ.am_walletcard_tnc_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(mY3jR, iIndexOf$default, string.length() + iIndexOf$default, 17);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(GOEop.paytm_blue)), iIndexOf$default, string.length() + iIndexOf$default, 17);
        TextView textView = this.tvTnc;
        if (textView != null) {
            textView.setText(spannableString);
        }
        TextView textView2 = this.tvTnc;
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView3 = this.tvTnc;
        if (textView3 != null) {
            textView3.setHighlightColor(0);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, G3aFYR0.p2bAppBottomSheetDialogTheme);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.AEY8zQq
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TBnnG9V.wPmIc(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.am_wallet_card_intro_bottom_sheet, container, false);
        this.ivClose = (ImageView) viewInflate.findViewById(IN53Wicu.iv_close);
        this.btnActivate = (Button) viewInflate.findViewById(IN53Wicu.btn_activate);
        this.tncCb = (CheckBox) viewInflate.findViewById(IN53Wicu.tnc_cb);
        this.tvTnc = (TextView) viewInflate.findViewById(IN53Wicu.tv_tnc);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        ImageView imageView = this.ivClose;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.S8B65
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TBnnG9V.dxmdhl6(this.njNibPNp, view2);
                }
            });
        }
        Button button = this.btnActivate;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.O19iBnVu
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TBnnG9V.oBgel(this.njNibPNp, view2);
                }
            });
        }
        CheckBox checkBox = this.tncCb;
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.paytmbank.walletnew.OF8EsBO
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    TBnnG9V.oXxpXY(this.njNibPNp, compoundButton, z10);
                }
            });
        }
    }
}
