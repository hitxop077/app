package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 a*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u00032\u0010\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u00042\u00020\u00072\u00020\b:\u0001bB\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\nJ\u001f\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010\u001bJ7\u00103\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.2\u000e\u00100\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u000e\u0010\u000f\u001a\n\u0018\u000101j\u0004\u0018\u0001`2H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000b¢\u0006\u0004\b5\u0010\nR\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR*\u0010O\u001a\u0016\u0012\u0004\u0012\u00020K\u0018\u00010Jj\n\u0012\u0004\u0012\u00020K\u0018\u0001`L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010`\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/paytmbank/walletnew/M2QI6;", "Bundle", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Lcom/paytmbank/walletnew/HQRREN;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "Lcom/paytmbank/walletnew/SKLHgO6;", "Landroidx/recyclerview/widget/RecyclerView$O5Z56VT6;", "<init>", "()V", "", "k1LND7E1", "", "errorType", AddMoneyConstants.THIRD_PARTY_ERROR, "dxmdhl6", "(Ljava/lang/String;Ljava/lang/String;)V", "ekiPo", "fNlKEW8", "errorCode", "oXxpXY", "(Ljava/lang/String;)V", "onResume", "", "menuVisible", "setMenuVisibility", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDestroyView", "response", "wPmIc", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "", "statusCode", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "catQJwg", "Landroid/widget/RelativeLayout;", "njNibPNp", "Landroid/widget/RelativeLayout;", "mErrorLayout", "Landroidx/core/view/O5Z56VT6;", "vo5p9AUA", "Landroidx/core/view/O5Z56VT6;", "gestureDetector", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "emptyListMsg", "Landroid/widget/ImageView;", "zYD7SXW6", "Landroid/widget/ImageView;", "emptyListImage", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "xINpNt2d", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "mSRLpulltoRefresh", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "fdmP9GD", "Ljava/util/ArrayList;", "merchantWiseDetailList", "vskcqLTQ", "Z", "mIsFirstTime", "pz7TsV", "isMenuVisible", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "dNE3s", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Landroidx/fragment/app/Fragment;", "i2VlO", "Landroidx/fragment/app/Fragment;", "getMPassbookWalletFragment", "()Landroidx/fragment/app/Fragment;", "setMPassbookWalletFragment", "(Landroidx/fragment/app/Fragment;)V", "mPassbookWalletFragment", "zigsCJW", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M2QI6<Bundle> extends W8ZYB implements HQRREN, SKLHgO6, RecyclerView.O5Z56VT6 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public BottomSheetDialog bottomSheetDialog;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList merchantWiseDetailList;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView emptyListMsg;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Fragment mPassbookWalletFragment;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RelativeLayout mErrorLayout;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isMenuVisible;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public androidx.core.view.O5Z56VT6 gestureDetector;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean mIsFirstTime;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public SwipeRefreshLayout mSRLpulltoRefresh;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView emptyListImage;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetBehavior njNibPNp;
        public final /* synthetic */ M2QI6 vo5p9AUA;

        public AAnYcst(BottomSheetBehavior bottomSheetBehavior, M2QI6 m2qi6) {
            this.njNibPNp = bottomSheetBehavior;
            this.vo5p9AUA = m2qi6;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.njNibPNp.setState(4);
            this.vo5p9AUA.bottomSheetDialog = null;
        }
    }

    private final void k1LND7E1() {
        Fragment fragment;
        if (this.isMenuVisible && (fragment = this.mPassbookWalletFragment) != null) {
            Intrinsics.checkNotNull(fragment);
            if (fragment.isDetached()) {
                return;
            }
            Fragment fragment2 = this.mPassbookWalletFragment;
            Intrinsics.checkNotNull(fragment2);
            if (fragment2.requireActivity().isFinishing()) {
                return;
            }
            androidx.lifecycle.RkdvoZ rkdvoZ = this.mPassbookWalletFragment;
            Intrinsics.checkNotNull(rkdvoZ, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.utility.PassbookHelperMethods");
            ((BZKpDF) rkdvoZ).c(XrElQq.rtsRj.x2wCHV("yyyy-MM-dd hh:mm:SS", CJRConstants.TIME_FORMAT_PASSBOOK_ROW, " "));
        }
    }

    public static final void mEx3H(M2QI6 m2qi6, View view) {
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        aZpXlk8.oZ7qYn(applicationContext, "isPreAuthMessageVisible", 1, false);
        BottomSheetDialog bottomSheetDialog = m2qi6.bottomSheetDialog;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        m2qi6.bottomSheetDialog = null;
    }

    public final void catQJwg() {
        try {
            TextView textView = this.emptyListMsg;
            if (textView == null || this.emptyListImage == null) {
                return;
            }
            textView.setVisibility(0);
            ImageView imageView = this.emptyListImage;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
            RelativeLayout relativeLayout = this.mErrorLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            TextView textView2 = this.emptyListMsg;
            if (textView2 != null) {
                textView2.setText(getResources().getString(KOcix7AQ.wallet_passbook_no_transaction_result_preauth));
            }
            ImageView imageView2 = this.emptyListImage;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setImageResource(VxC6IxVA.wallet_pass_no_entry_passbook);
            RelativeLayout relativeLayout2 = this.mErrorLayout;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            this.isMenuVisible = true;
            k1LND7E1();
        } catch (Exception unused) {
        } catch (OutOfMemoryError unused2) {
            System.gc();
        }
    }

    public final void dxmdhl6(String errorType, String error) {
        int iHashCode = errorType.hashCode();
        if (iHashCode != -2077031716) {
            if (iHashCode != -617237321) {
                if (iHashCode == 2109803368 && errorType.equals("no_data")) {
                    catQJwg();
                    return;
                }
            } else if (errorType.equals("network_error")) {
                return;
            }
        } else if (errorType.equals("time_out")) {
            return;
        }
        oXxpXY(error);
    }

    public final void ekiPo() {
        if (getContext() == null) {
            return;
        }
        AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
        Context applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        int iAXYSYCVY = aZpXlk8.aXYSYCVY(applicationContext, "isPreAuthMessageVisible", 0, false);
        if (getActivity() == null || iAXYSYCVY >= 1) {
            return;
        }
        fNlKEW8();
    }

    public final void fNlKEW8() {
        LayoutInflater layoutInflater;
        if (getActivity() != null && this.bottomSheetDialog == null) {
            String string = getString(KOcix7AQ.wallet_passbook_msg_preauth_1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentActivity activity = getActivity();
            View viewInflate = (activity == null || (layoutInflater = activity.getLayoutInflater()) == null) ? null : layoutInflater.inflate(UpCEL.wallet_pass_layout_passbook_preauth_overlay, (ViewGroup) null);
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireActivity());
            this.bottomSheetDialog = bottomSheetDialog;
            Intrinsics.checkNotNull(viewInflate);
            bottomSheetDialog.setContentView(viewInflate);
            Object parent = viewInflate != null ? viewInflate.getParent() : null;
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            BottomSheetDialog bottomSheetDialog2 = this.bottomSheetDialog;
            if (bottomSheetDialog2 != null) {
                bottomSheetDialog2.setOnDismissListener(new AAnYcst(bottomSheetBehaviorFrom, this));
            }
            bottomSheetBehaviorFrom.setState(3);
            BottomSheetDialog bottomSheetDialog3 = this.bottomSheetDialog;
            if (bottomSheetDialog3 != null) {
                bottomSheetDialog3.show();
            }
            View viewFindViewById = viewInflate.findViewById(IN53Wicu.added_msg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((TextView) viewFindViewById).setText(string);
            viewInflate.findViewById(IN53Wicu.passbooksendtobank_okgotit_tv).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.KBwrWZO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    M2QI6.mEx3H(this.njNibPNp, view);
                }
            });
        }
    }

    public final void oXxpXY(String errorCode) {
        try {
            if (isDetached()) {
                return;
            }
            if (StringsKt.equals(errorCode, "404", true)) {
                getResources().getString(KOcix7AQ.wallet_passbook_not_available);
                getResources().getString(KOcix7AQ.wallet_passbook_come_back_in_a_while);
            } else if (!StringsKt.equals(errorCode, "400", true)) {
                getResources().getString(KOcix7AQ.wallet_passbook_we_are_fixing_something);
                getResources().getString(KOcix7AQ.wallet_passbook_be_right_back);
            } else {
                String string = getResources().getString(KOcix7AQ.wallet_passbook_message_400);
                p497q7.Lx1jI.vX83xAS8(getActivity(), getResources().getString(KOcix7AQ.wallet_passbook_title_400), string);
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.paytmbank.walletnew.SKLHgO6
    public void onErrorResponse(int statusCode, PBNetworkDataModel model, PBNetworkCustomError error) {
        if (getActivity() == null || isDetached()) {
            return;
        }
        if (getActivity() == null || !requireActivity().isFinishing()) {
            SwipeRefreshLayout swipeRefreshLayout = this.mSRLpulltoRefresh;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            LiQxZ8.eszJ2B0a.eLbhX59K(getActivity(), error, PassbookSubwalletActivity.class.getName());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e10) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e10, "e");
        androidx.core.view.O5Z56VT6 o5z56vt6 = this.gestureDetector;
        if (o5z56vt6 == null) {
            return false;
        }
        o5z56vt6.eszJ2B0a(e10);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isMenuVisible) {
            ekiPo();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onTouchEvent(RecyclerView rv, MotionEvent e10) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override // androidx.fragment.app.Fragment
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        this.isMenuVisible = menuVisible;
        if (menuVisible) {
            k1LND7E1();
            ekiPo();
        }
    }

    @Override // com.paytmbank.walletnew.HQRREN
    /* JADX INFO: renamed from: wPmIc, reason: merged with bridge method [inline-methods] */
    public void onResponse(PBNetworkDataModel response) {
        if (getActivity() == null || isDetached() || requireActivity().isFinishing()) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.mSRLpulltoRefresh;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        if (response == null || isDetached()) {
            return;
        }
        if (response instanceof S104V) {
            S104V s104v = (S104V) response;
            String statusCode = s104v.getStatusCode();
            if (statusCode == null) {
                return;
            }
            if (StringsKt.equals(statusCode, "SUCCESS", true)) {
                RImouE rImouEA = s104v.a();
                Intrinsics.checkNotNullExpressionValue(rImouEA, "getResponse(...)");
                if (this.mIsFirstTime) {
                    ArrayList arrayList = this.merchantWiseDetailList;
                    Intrinsics.checkNotNull(arrayList);
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.merchantWiseDetailList;
                Intrinsics.checkNotNull(arrayList2);
                arrayList2.size();
                ArrayList arrayList3 = this.merchantWiseDetailList;
                Intrinsics.checkNotNull(arrayList3);
                arrayList3.addAll(rImouEA.a());
                ArrayList arrayList4 = this.merchantWiseDetailList;
                Intrinsics.checkNotNull(arrayList4);
                if (arrayList4.size() <= 0) {
                    dxmdhl6("no_data", "");
                } else {
                    RelativeLayout relativeLayout = this.mErrorLayout;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                    }
                }
            }
        }
        if (response instanceof TuM6uJQf) {
            TuM6uJQf tuM6uJQf = (TuM6uJQf) response;
            if (TextUtils.isEmpty(tuM6uJQf.b()) || !StringsKt.equals(tuM6uJQf.b(), "SUCCESS", true) || TextUtils.isEmpty(tuM6uJQf.a().a())) {
                return;
            }
            fNlKEW8();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }
}
