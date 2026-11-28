package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010-R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/paytmbank/walletnew/LV4CzgpJ;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "dialog", "", "style", "", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/View;", SFConstants.VIEW, p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Lcom/paytmbank/walletnew/GSI43m;", "walletDetailInfo", "", "lF33E", "(Landroid/content/Context;Lcom/paytmbank/walletnew/GSI43m;)Ljava/lang/CharSequence;", "Landroid/widget/LinearLayout;", "layout", "arrInt", "dxmdhl6", "(Landroid/widget/LinearLayout;I)V", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "njNibPNp", "Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "mSubWalletData", "Lcom/paytmbank/walletnew/passbook/utility/PassbookType;", "vo5p9AUA", "Lcom/paytmbank/walletnew/passbook/utility/PassbookType;", "passbookType", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "gmzPK", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "titleTv", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "descTv", "xINpNt2d", "Landroid/widget/LinearLayout;", "oneLinearLayout", "fdmP9GD", "noteTv", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "closeImv", "pz7TsV", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LV4CzgpJ extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView noteTv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public WalletRoboTextView titleTv;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJRSubWallet mSubWalletData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PassbookType passbookType;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView closeImv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public LinearLayout oneLinearLayout;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView descTv;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.LV4CzgpJ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GSI43m aXYSYCVY(CJRSubWallet cJRSubWallet) {
            return GSI43m.osx7Pl0E.eszJ2B0a(cJRSubWallet);
        }

        public final void eLbhX59K(CJRSubWallet mSubWalletData, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(mSubWalletData, "mSubWalletData");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            PassbookType passbookTypeByWalletType = PassbookType.getPassbookTypeByWalletType(mSubWalletData);
            if (zDWsfFRp(mSubWalletData)) {
                Bundle bundle = new Bundle();
                Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
                bundle.putSerializable(applicationContext != null ? applicationContext.getString(KOcix7AQ.wallet_passbook_type) : null, passbookTypeByWalletType);
                Context applicationContext2 = PassbookHelper.getImplListener().getApplicationContext();
                bundle.putSerializable(applicationContext2 != null ? applicationContext2.getString(KOcix7AQ.wallet_passbook_subwallet) : null, mSubWalletData);
                LV4CzgpJ lV4CzgpJ = new LV4CzgpJ();
                lV4CzgpJ.setArguments(bundle);
                lV4CzgpJ.show(fragmentManager, LV4CzgpJ.class.getSimpleName());
            }
        }

        public final boolean zDWsfFRp(CJRSubWallet mSubWalletData) {
            Intrinsics.checkNotNullParameter(mSubWalletData, "mSubWalletData");
            return aXYSYCVY(mSubWalletData) != null;
        }

        public Companion() {
        }
    }

    public static final void oXxpXY(LV4CzgpJ lV4CzgpJ, View view) {
        lV4CzgpJ.dismiss();
    }

    public static final void wPmIc(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    public final void a(View view) {
        this.titleTv = (WalletRoboTextView) view.findViewById(IN53Wicu.titleTv);
        this.descTv = (TextView) view.findViewById(IN53Wicu.descTv);
        this.oneLinearLayout = (LinearLayout) view.findViewById(IN53Wicu.oneLinearLayout);
        this.noteTv = (TextView) view.findViewById(IN53Wicu.noteTv);
        this.closeImv = (ImageView) view.findViewById(IN53Wicu.closeImv);
        CJRSubWallet cJRSubWallet = this.mSubWalletData;
        if (cJRSubWallet == null) {
            return;
        }
        GSI43m gSI43mAXYSYCVY = INSTANCE.aXYSYCVY(cJRSubWallet);
        ImageView imageView = null;
        if (gSI43mAXYSYCVY != null) {
            WalletRoboTextView walletRoboTextView = this.titleTv;
            if (walletRoboTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                walletRoboTextView = null;
            }
            walletRoboTextView.setText(gSI43mAXYSYCVY.eLbhX59K());
            TextView textView = this.descTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                textView = null;
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(lF33E(context, gSI43mAXYSYCVY));
            int iEszJ2B0a = gSI43mAXYSYCVY.eszJ2B0a();
            LinearLayout linearLayout = this.oneLinearLayout;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oneLinearLayout");
                linearLayout = null;
            }
            dxmdhl6(linearLayout, iEszJ2B0a);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(KOcix7AQ.wallet_passbook_msg_note_your_wallet_is_non_transferable, getString(gSI43mAXYSYCVY.zDWsfFRp())));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffad00")), 0, 5, 34);
            TextView textView2 = this.noteTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noteTv");
                textView2 = null;
            }
            textView2.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
        Euf8CtfI euf8CtfI = Euf8CtfI.eszJ2B0a;
        ImageView imageView2 = this.closeImv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImv");
            imageView2 = null;
        }
        euf8CtfI.eszJ2B0a(imageView2);
        ImageView imageView3 = this.closeImv;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeImv");
        } else {
            imageView = imageView3;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.I8loLBkM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LV4CzgpJ.oXxpXY(this.njNibPNp, view2);
            }
        });
    }

    public final void dxmdhl6(LinearLayout layout, int arrInt) {
        String[] stringArray = getResources().getStringArray(arrInt);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        for (String str : stringArray) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(UpCEL.wallet_pass_layout_sub_wallet_detail_one_liner, (ViewGroup) layout, false);
            ((TextView) viewInflate.findViewById(IN53Wicu.titleTv)).setText(str);
            layout.addView(viewInflate);
        }
    }

    public final CharSequence lF33E(Context context, GSI43m walletDetailInfo) {
        PassbookType passbookType = this.passbookType;
        if (passbookType == null) {
            return null;
        }
        if (passbookType == PassbookType.LOYALTY_WALLET) {
            return "It is a prepaid loyalty wallet awarded by merchants as a bonus or loyalty benefit. You may use the balance at the issuing merchant";
        }
        if (passbookType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookType");
            passbookType = null;
        }
        if (passbookType == PassbookType.LOYALTY_WALLET_TYPE_7) {
            return "It is a prepaid loyalty wallet awarded by merchants as a bonus or loyalty benefit. You may use the balance at the issuing merchant";
        }
        PassbookType passbookType2 = this.passbookType;
        if (passbookType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passbookType");
            passbookType2 = null;
        }
        if (passbookType2 != PassbookType.ALLOWALANCE_WALLET) {
            return walletDetailInfo.aXYSYCVY(context, null);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(KOcix7AQ.wallet_passbook_allowance_generic_wallet_details);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.SiyNFU
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LV4CzgpJ.wPmIc(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_type)) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.utility.PassbookType");
        this.passbookType = (PassbookType) serializable;
        Serializable serializable2 = arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_subwallet)) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.CJRSubWallet");
        this.mSubWalletData = (CJRSubWallet) serializable2;
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_pass_how_it_works_bottom_sheet_dialog, null);
        dialog.setContentView(viewInflate);
        try {
            Object parent = viewInflate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception unused) {
        }
        Intrinsics.checkNotNull(viewInflate);
        a(viewInflate);
    }
}
