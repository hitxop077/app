package com.paytmbank.walletnew;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import com.paytmbank.walletnew.passbook.customview.ToggleStatusButton;
import com.paytmbank.walletnew.passbook.subWallet.widget.FlowLayout;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001_B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J'\u0010\u0019\u001a\u00020\u00052\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0016j\b\u0012\u0004\u0012\u00020\u000f`\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b'\u0010\fJ\u0015\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R&\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0016j\b\u0012\u0004\u0012\u00020\u000f`\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R&\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00104R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010^\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/paytmbank/walletnew/TmoYce;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "", p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE, "h", "p", "Landroid/view/View;", SFConstants.VIEW, "b", "(Landroid/view/View;)V", "n", "o", "", Item.KEY_TAG, "(Ljava/lang/String;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "cHqesYC", "()Lcom/airbnb/lottie/LottieAnimationView;", "d", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "toggleBtnTxt", "nZA6mbkU", "(Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Lcom/paytmbank/walletnew/Ebkqb;", "addEditTagUpdateListener", "eKMa02P", "(Lcom/paytmbank/walletnew/Ebkqb;)V", "njNibPNp", "Lcom/paytmbank/walletnew/Ebkqb;", "mAddEditTagUpdateListener", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "vo5p9AUA", "Lcom/paytmbank/walletnew/passbook/beans/PBCJRTransaction;", "transaction", "gmzPK", "Ljava/util/ArrayList;", "mToggleBtnTxt", "zYD7SXW6", "Landroid/view/View;", "contentView", "xINpNt2d", "toggleBtns", "Lcom/paytmbank/walletnew/u;", "fdmP9GD", "Lcom/paytmbank/walletnew/u;", "tagsViewModel", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "iv_close", "Landroidx/appcompat/widget/AppCompatImageView;", "pz7TsV", "Landroidx/appcompat/widget/AppCompatImageView;", "clearTextImv", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "dNE3s", "Lcom/paytmbank/walletnew/walletwrapper/WalletRoboTextView;", "title_tv", "Lcom/paytmbank/walletnew/passbook/subWallet/widget/FlowLayout;", "i2VlO", "Lcom/paytmbank/walletnew/passbook/subWallet/widget/FlowLayout;", "tagsFlowLayout", "Landroid/widget/TextView;", "zigsCJW", "Landroid/widget/TextView;", "saveTv", "Landroidx/appcompat/widget/AppCompatEditText;", "ca3iT", "Landroidx/appcompat/widget/AppCompatEditText;", "enterTagEdt", "bBHqyf", "Lcom/airbnb/lottie/LottieAnimationView;", "tags_loader", "xnFvJEz", "dialogLoader", "cOkM2", "Ljava/lang/String;", "title", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TmoYce extends OkJT6HP {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView tags_loader;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String title = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public AppCompatEditText enterTagEdt;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public WalletRoboTextView title_tv;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public u tagsViewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ArrayList mToggleBtnTxt;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public FlowLayout tagsFlowLayout;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Ebkqb mAddEditTagUpdateListener;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public AppCompatImageView clearTextImv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PBCJRTransaction transaction;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView iv_close;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ArrayList toggleBtns;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public LottieAnimationView dialogLoader;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public View contentView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView saveTv;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextView.OnEditorActionListener {
        public LNd998w() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return false;
            }
            TmoYce tmoYce = TmoYce.this;
            AppCompatEditText appCompatEditText = tmoYce.enterTagEdt;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                appCompatEditText = null;
            }
            tmoYce.a(appCompatEditText);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(int i10, ToggleStatusButton toggleStatusButton);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.TmoYce.MY3jR
        public void eszJ2B0a(int i10, ToggleStatusButton btn) {
            Intrinsics.checkNotNullParameter(btn, "btn");
            TmoYce tmoYce = TmoYce.this;
            AppCompatEditText appCompatEditText = tmoYce.enterTagEdt;
            AppCompatEditText appCompatEditText2 = null;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                appCompatEditText = null;
            }
            tmoYce.a(appCompatEditText);
            AppCompatEditText appCompatEditText3 = TmoYce.this.enterTagEdt;
            if (appCompatEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                appCompatEditText3 = null;
            }
            appCompatEditText3.setText(btn.getToggleBtn().getText());
            AppCompatEditText appCompatEditText4 = TmoYce.this.enterTagEdt;
            if (appCompatEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
            } else {
                appCompatEditText2 = appCompatEditText4;
            }
            appCompatEditText2.clearFocus();
        }
    }

    public static final void dxmdhl6(TmoYce tmoYce, View view) {
        tmoYce.dismiss();
    }

    public static final void eYV4OT(TmoYce tmoYce, PBNetworkCustomError pBNetworkCustomError) {
        TextView textView = tmoYce.saveTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            textView = null;
        }
        textView.setEnabled(true);
        LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
        FragmentActivity activity = tmoYce.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        Intrinsics.checkNotNull(pBNetworkCustomError);
        if (!liQxZ8.zDWsfFRp(activity, pBNetworkCustomError)) {
            liQxZ8.eLbhX59K(tmoYce.getActivity(), pBNetworkCustomError, TmoYce.class.getSimpleName());
        }
        tmoYce.dismiss();
    }

    private final void h() {
        IXjeG.eszJ2B0a.ivfTYNl(cHqesYC());
    }

    public static final void kizXFy(TmoYce tmoYce, String str, UpdateTagsResponse updateTagsResponse) {
        TextView textView = null;
        if (!StringsKt.equals("SUCCESS", updateTagsResponse != null ? updateTagsResponse.getStatusCode() : null, true)) {
            String statusMessage = updateTagsResponse != null ? updateTagsResponse.getStatusMessage() : null;
            if (TextUtils.isEmpty(statusMessage)) {
                statusMessage = tmoYce.getString(KOcix7AQ.wallet_passbook_some_went_wrong);
            }
            p497q7.Lx1jI.iu8f9oI(tmoYce.getContext(), tmoYce.getString(KOcix7AQ.wallet_passbook_error), statusMessage);
            TextView textView2 = tmoYce.saveTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveTv");
                textView2 = null;
            }
            textView2.setText(tmoYce.getString(KOcix7AQ.wallet_passbook_save));
            TextView textView3 = tmoYce.saveTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            } else {
                textView = textView3;
            }
            textView.setEnabled(true);
            return;
        }
        if (updateTagsResponse == null || updateTagsResponse.getResponse() == null) {
            return;
        }
        PBCJRTransaction pBCJRTransaction = tmoYce.transaction;
        if (pBCJRTransaction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            pBCJRTransaction = null;
        }
        PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction.getTagInfo();
        if (tagInfo != null) {
            tagInfo.a(str);
        }
        PBCJRTransaction pBCJRTransaction2 = tmoYce.transaction;
        if (pBCJRTransaction2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            pBCJRTransaction2 = null;
        }
        PBCJRTransaction.MY3jR tagInfo2 = pBCJRTransaction2.getTagInfo();
        if (tagInfo2 != null) {
            PBCJRTransaction pBCJRTransaction3 = tmoYce.transaction;
            if (pBCJRTransaction3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transaction");
                pBCJRTransaction3 = null;
            }
            PBCJRTransaction.MY3jR tagInfo3 = pBCJRTransaction3.getTagInfo();
            Integer numValueOf = tagInfo3 != null ? Integer.valueOf(tagInfo3.getCount()) : null;
            Intrinsics.checkNotNull(numValueOf);
            tagInfo2.a(numValueOf.intValue() + 1);
        }
        Ebkqb ebkqb = tmoYce.mAddEditTagUpdateListener;
        if (ebkqb != null) {
            ebkqb.a(str);
        }
        tmoYce.dismiss();
    }

    private final void m() {
        Euf8CtfI euf8CtfI = Euf8CtfI.eszJ2B0a;
        ImageView imageView = this.iv_close;
        AppCompatImageView appCompatImageView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_close");
            imageView = null;
        }
        euf8CtfI.eLbhX59K(imageView);
        AppCompatImageView appCompatImageView2 = this.clearTextImv;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTextImv");
        } else {
            appCompatImageView = appCompatImageView2;
        }
        euf8CtfI.eLbhX59K(appCompatImageView);
    }

    public static final void oBgel(TmoYce tmoYce, PBNetworkCustomError pBNetworkCustomError) {
        if (tmoYce.getActivity() == null) {
            return;
        }
        LiQxZ8 liQxZ8 = LiQxZ8.eszJ2B0a;
        FragmentActivity activity = tmoYce.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        Intrinsics.checkNotNull(pBNetworkCustomError);
        if (!liQxZ8.zDWsfFRp(activity, pBNetworkCustomError)) {
            liQxZ8.eLbhX59K(tmoYce.getActivity(), pBNetworkCustomError, TmoYce.class.getSimpleName());
        }
        tmoYce.dismiss();
    }

    public static final void oXxpXY(TmoYce tmoYce, View view, boolean z10) {
        if (z10) {
            FlowLayout flowLayout = tmoYce.tagsFlowLayout;
            if (flowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
                flowLayout = null;
            }
            flowLayout.eLbhX59K();
        }
    }

    private final void p() {
        IXjeG.eszJ2B0a.eLbhX59K(cHqesYC());
    }

    public static final void sxFvHXY(TmoYce tmoYce, View view) {
        AppCompatEditText appCompatEditText = tmoYce.enterTagEdt;
        FlowLayout flowLayout = null;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
            appCompatEditText = null;
        }
        appCompatEditText.setText("");
        FlowLayout flowLayout2 = tmoYce.tagsFlowLayout;
        if (flowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
        } else {
            flowLayout = flowLayout2;
        }
        flowLayout.eLbhX59K();
    }

    public static final void tGEOvI2(final TmoYce tmoYce, final GMtmhHQ gMtmhHQ) {
        TextView textView = tmoYce.saveTv;
        FlowLayout flowLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            textView = null;
        }
        textView.setEnabled(true);
        FlowLayout flowLayout2 = tmoYce.tagsFlowLayout;
        if (flowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
        } else {
            flowLayout = flowLayout2;
        }
        if (flowLayout.getChildCount() != 0) {
            XrElQq.rtsRj.i79wcYC(tmoYce.getActivity(), new DialogInterface.OnClickListener() { // from class: com.paytmbank.walletnew.BOo41d1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    TmoYce.zQo6G(this.njNibPNp, gMtmhHQ, dialogInterface, i10);
                }
            });
        } else {
            XrElQq.rtsRj.adXMZ(tmoYce.getActivity());
            tmoYce.dismiss();
        }
    }

    public static final void wPmIc(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final void xdu68(TmoYce tmoYce, View view) throws JSONException {
        tmoYce.n();
    }

    public static final void yhZm6(TmoYce tmoYce, Boolean bool) {
        if (bool.booleanValue()) {
            tmoYce.p();
        } else {
            tmoYce.h();
        }
    }

    public static final void zECWbFJ(TmoYce tmoYce, AllTagsResponse allTagsResponse) {
        ArrayList tagList;
        if (!StringsKt.equals("SUCCESS", allTagsResponse != null ? allTagsResponse.getStatusCode() : null, true)) {
            Toast.makeText(tmoYce.getContext(), tmoYce.getString(KOcix7AQ.wallet_passbook_some_went_wrong), 0).show();
            tmoYce.dismiss();
        } else {
            if (allTagsResponse == null || (tagList = allTagsResponse.getTagList()) == null) {
                return;
            }
            tmoYce.nZA6mbkU(tagList);
        }
    }

    public static final void zQo6G(TmoYce tmoYce, GMtmhHQ gMtmhHQ, DialogInterface dialogInterface, int i10) {
        u uVar = tmoYce.tagsViewModel;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsViewModel");
            uVar = null;
        }
        uVar.wsnPLH(gMtmhHQ);
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public final void b(View view) {
        this.iv_close = (ImageView) view.findViewById(IN53Wicu.iv_close);
        this.clearTextImv = (AppCompatImageView) view.findViewById(IN53Wicu.clearTextImv);
        this.title_tv = (WalletRoboTextView) view.findViewById(IN53Wicu.title_tv);
        this.tagsFlowLayout = (FlowLayout) view.findViewById(IN53Wicu.tagsFlowLayout);
        this.saveTv = (TextView) view.findViewById(IN53Wicu.saveTv);
        this.enterTagEdt = (AppCompatEditText) view.findViewById(IN53Wicu.enterTagEdt);
        this.tags_loader = (LottieAnimationView) view.findViewById(IN53Wicu.tags_loader);
        this.dialogLoader = (LottieAnimationView) view.findViewById(IN53Wicu.dialogLoader);
        ImageView imageView = this.iv_close;
        AppCompatEditText appCompatEditText = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_close");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.LOjGH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TmoYce.dxmdhl6(this.njNibPNp, view2);
            }
        });
        WalletRoboTextView walletRoboTextView = this.title_tv;
        if (walletRoboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("title_tv");
            walletRoboTextView = null;
        }
        walletRoboTextView.setText(this.title);
        FlowLayout flowLayout = this.tagsFlowLayout;
        if (flowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
            flowLayout = null;
        }
        flowLayout.oZ7qYn(false);
        u uVar = this.tagsViewModel;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsViewModel");
            uVar = null;
        }
        uVar.n40GqHTQ().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.U6TVi
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.yhZm6(this.njNibPNp, (Boolean) obj);
            }
        });
        d();
        u uVar2 = this.tagsViewModel;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsViewModel");
            uVar2 = null;
        }
        uVar2.vY04b().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.ESHH4Xs
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.tGEOvI2(this.njNibPNp, (GMtmhHQ) obj);
            }
        });
        AppCompatEditText appCompatEditText2 = this.enterTagEdt;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
            appCompatEditText2 = null;
        }
        appCompatEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytmbank.walletnew.RWEKYGsV
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z10) {
                TmoYce.oXxpXY(this.njNibPNp, view2, z10);
            }
        });
        AppCompatEditText appCompatEditText3 = this.enterTagEdt;
        if (appCompatEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
            appCompatEditText3 = null;
        }
        appCompatEditText3.addTextChangedListener(new AAnYcst());
        AppCompatImageView appCompatImageView = this.clearTextImv;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTextImv");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Qpif5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TmoYce.sxFvHXY(this.njNibPNp, view2);
            }
        });
        FlowLayout flowLayout2 = this.tagsFlowLayout;
        if (flowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
            flowLayout2 = null;
        }
        flowLayout2.setOnSelectListener(new RFQ3AA8());
        TextView textView = this.saveTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.OEj2hat
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                TmoYce.xdu68(this.njNibPNp, view2);
            }
        });
        AppCompatEditText appCompatEditText4 = this.enterTagEdt;
        if (appCompatEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
        } else {
            appCompatEditText = appCompatEditText4;
        }
        appCompatEditText.setOnEditorActionListener(new LNd998w());
    }

    public final LottieAnimationView cHqesYC() {
        FlowLayout flowLayout = this.tagsFlowLayout;
        if (flowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
            flowLayout = null;
        }
        if (flowLayout.getChildCount() == 0) {
            LottieAnimationView lottieAnimationView = this.tags_loader;
            if (lottieAnimationView != null) {
                return lottieAnimationView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("tags_loader");
            return null;
        }
        LottieAnimationView lottieAnimationView2 = this.dialogLoader;
        if (lottieAnimationView2 != null) {
            return lottieAnimationView2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogLoader");
        return null;
    }

    public final void d() {
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        u uVar = null;
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        u uVar2 = this.tagsViewModel;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsViewModel");
        } else {
            uVar = uVar2;
        }
        Pair pairHdY4U1I = uVar.hdY4U1I();
        ((androidx.lifecycle.AfGFIA) pairHdY4U1I.getFirst()).observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.CsdnLrv
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.zECWbFJ(this.njNibPNp, (AllTagsResponse) obj);
            }
        });
        ((androidx.lifecycle.AfGFIA) pairHdY4U1I.getSecond()).observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.ZHPsdEi
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.oBgel(this.njNibPNp, (PBNetworkCustomError) obj);
            }
        });
    }

    public final void eKMa02P(Ebkqb addEditTagUpdateListener) {
        Intrinsics.checkNotNullParameter(addEditTagUpdateListener, "addEditTagUpdateListener");
        this.mAddEditTagUpdateListener = addEditTagUpdateListener;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    public final void n() throws JSONException {
        FlowLayout flowLayout;
        String strValueOf;
        ArrayList arrayList;
        FlowLayout flowLayout2;
        AppCompatEditText appCompatEditText = this.enterTagEdt;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
            appCompatEditText = null;
        }
        if (appCompatEditText.hasFocus()) {
            AppCompatEditText appCompatEditText2 = this.enterTagEdt;
            if (appCompatEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                appCompatEditText2 = null;
            }
            if (TextUtils.isEmpty(appCompatEditText2.getText())) {
                flowLayout = this.tagsFlowLayout;
                if (flowLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
                    flowLayout = null;
                }
                if (flowLayout.getSelectedViewIndex() != -1) {
                    arrayList = this.mToggleBtnTxt;
                    if (arrayList == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mToggleBtnTxt");
                        arrayList = null;
                    }
                    flowLayout2 = this.tagsFlowLayout;
                    if (flowLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
                        flowLayout2 = null;
                    }
                    strValueOf = (String) arrayList.get(flowLayout2.getSelectedViewIndex());
                } else {
                    strValueOf = null;
                }
            } else {
                AppCompatEditText appCompatEditText3 = this.enterTagEdt;
                if (appCompatEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                    appCompatEditText3 = null;
                }
                strValueOf = String.valueOf(appCompatEditText3.getText());
            }
        } else {
            flowLayout = this.tagsFlowLayout;
            if (flowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
                flowLayout = null;
            }
            if (flowLayout.getSelectedViewIndex() != -1) {
                arrayList = this.mToggleBtnTxt;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToggleBtnTxt");
                    arrayList = null;
                }
                flowLayout2 = this.tagsFlowLayout;
                if (flowLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
                    flowLayout2 = null;
                }
                strValueOf = (String) arrayList.get(flowLayout2.getSelectedViewIndex());
            } else {
                strValueOf = null;
            }
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            b(strValueOf);
            return;
        }
        PBCJRTransaction pBCJRTransaction = this.transaction;
        if (pBCJRTransaction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            pBCJRTransaction = null;
        }
        if (pBCJRTransaction.getTagInfo() != null) {
            PBCJRTransaction pBCJRTransaction2 = this.transaction;
            if (pBCJRTransaction2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transaction");
                pBCJRTransaction2 = null;
            }
            PBCJRTransaction.MY3jR tagInfo = pBCJRTransaction2.getTagInfo();
            if (!TextUtils.isEmpty(tagInfo != null ? tagInfo.getTag() : null)) {
                o();
                return;
            }
        }
        Toast.makeText(getContext(), getString(KOcix7AQ.wallet_passbook_please_enter_or_select_tag_first), 0).show();
    }

    public final void nZA6mbkU(ArrayList toggleBtnTxt) {
        ArrayList arrayList;
        this.mToggleBtnTxt = toggleBtnTxt;
        this.toggleBtns = new ArrayList();
        Iterator it2 = toggleBtnTxt.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            arrayList = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            ArrayList arrayList2 = this.toggleBtns;
            if (arrayList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toggleBtns");
            } else {
                arrayList = arrayList2;
            }
            arrayList.add(new ToggleStatusButton(getContext(), str));
        }
        FlowLayout flowLayout = this.tagsFlowLayout;
        if (flowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsFlowLayout");
            flowLayout = null;
        }
        ArrayList arrayList3 = this.toggleBtns;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toggleBtns");
        } else {
            arrayList = arrayList3;
        }
        flowLayout.dUI84(arrayList);
    }

    public final void o() {
        p497q7.AXWzg4r.mTWLV(getContext(), getString(KOcix7AQ.wallet_passbook_remove_tag), getString(KOcix7AQ.wallet_passbook_confirm_deletion_of_tag), new N1vNRFSd());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.tagsViewModel = (u) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(u.class);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.L2qKF
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TmoYce.wPmIc(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        Bundle arguments = getArguments();
        View view = null;
        this.title = String.valueOf(arguments != null ? arguments.getString(getString(KOcix7AQ.wallet_passbook_pass_title)) : null);
        Serializable serializable = arguments != null ? arguments.getSerializable(getString(KOcix7AQ.wallet_passbook_transaction)) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.PBCJRTransaction");
        this.transaction = (PBCJRTransaction) serializable;
        View viewInflate = View.inflate(getContext(), UpCEL.wallet_pass_add_edit_tag_dialog, null);
        this.contentView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewInflate = null;
        }
        dialog.setContentView(viewInflate);
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        b(view2);
        m();
        try {
            View view3 = this.contentView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                view = view3;
            }
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundColor(getResources().getColor(R.color.transparent));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements q7.AXWzg4r.SFMiYa {
        public N1vNRFSd() {
        }

        @Override // q7.AXWzg4r.SFMiYa
        public void onDialogPositiveClick() throws JSONException {
            TmoYce.this.b((String) null);
        }

        @Override // q7.AXWzg4r.SFMiYa
        public void onDialogNegativeClick() {
        }
    }

    public final void b(final String tag) throws JSONException {
        TextView textView = this.saveTv;
        u uVar = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            textView = null;
        }
        textView.setEnabled(false);
        TextView textView2 = this.saveTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveTv");
            textView2 = null;
        }
        textView2.setText("");
        PBCJRTransaction pBCJRTransaction = this.transaction;
        if (pBCJRTransaction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transaction");
            pBCJRTransaction = null;
        }
        String mWalletOrderId = pBCJRTransaction.getMWalletOrderId();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null) {
            return;
        }
        u uVar2 = this.tagsViewModel;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagsViewModel");
        } else {
            uVar = uVar2;
        }
        Pair pairQ621agW = uVar.q621agW(tag, mWalletOrderId != null ? mWalletOrderId : "");
        ((androidx.lifecycle.AfGFIA) pairQ621agW.getFirst()).observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.R3sD7tri
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.kizXFy(this.njNibPNp, tag, (UpdateTagsResponse) obj);
            }
        });
        ((androidx.lifecycle.AfGFIA) pairQ621agW.getSecond()).observe(this, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.walletnew.Jw8PUjQp
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                TmoYce.eYV4OT(this.njNibPNp, (PBNetworkCustomError) obj);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AppCompatEditText appCompatEditText = TmoYce.this.enterTagEdt;
            AppCompatImageView appCompatImageView = null;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterTagEdt");
                appCompatEditText = null;
            }
            Editable text = appCompatEditText.getText();
            if ((text != null ? text.length() : 0) > 0) {
                AppCompatImageView appCompatImageView2 = TmoYce.this.clearTextImv;
                if (appCompatImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearTextImv");
                } else {
                    appCompatImageView = appCompatImageView2;
                }
                appCompatImageView.setVisibility(0);
                return;
            }
            AppCompatImageView appCompatImageView3 = TmoYce.this.clearTextImv;
            if (appCompatImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearTextImv");
            } else {
                appCompatImageView = appCompatImageView3;
            }
            appCompatImageView.setVisibility(8);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
