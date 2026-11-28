package Yl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.tabs.TabLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.metro.widget.CustomHeightWrappingViewPager;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0005J-\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0019H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u0018\u0010]\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0016\u0010`\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010?R\u0018\u0010j\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010?R\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010_R\u0016\u0010u\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010?¨\u0006v"}, d2 = {"LYl/Lx1jI;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "LXl/RFQ3AA8$RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "rootView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "(Landroid/view/View;)V", SFConstants.VIEW, "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "ticket", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketQRItemModel;", "qrCode", "", "balanceAmount", "i8UtiT", "(Landroid/view/View;Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketQRItemModel;Ljava/lang/String;)V", "onStop", "onResume", "onDestroy", "screen_name", "category", "event_action", "label", "ncaY0ovd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentManager;", "manager", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "metroTicket", "eKMa02P", "(Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;)V", "", "qrCodesCount", "oBgel", "(Landroid/view/View;I)V", "", "fullBright", "kizXFy", "(Z)V", "Landroid/content/Context;", "njNibPNp", "Landroid/content/Context;", "mContext", "vo5p9AUA", "Ljava/lang/String;", "mProductName", "Lnet/one97/paytm/recharge/metro/widget/CustomHeightWrappingViewPager;", "gmzPK", "Lnet/one97/paytm/recharge/metro/widget/CustomHeightWrappingViewPager;", "mViewPager", "Lcom/google/android/material/tabs/TabLayout;", "zYD7SXW6", "Lcom/google/android/material/tabs/TabLayout;", "mTabLayout", "xINpNt2d", "Landroid/os/Bundle;", "mCancelDialogArgs", "fdmP9GD", "Landroid/view/View;", "LXl/RFQ3AA8;", "vskcqLTQ", "LXl/RFQ3AA8;", "adapter", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "txtJourneyType", "Landroid/widget/LinearLayout;", "dNE3s", "Landroid/widget/LinearLayout;", "multiJourneyTypeLayout", "i2VlO", "qrForwardJourney", "zigsCJW", "qrReturnJourney", "ca3iT", "Z", "isSingleJourneyOnly", "bBHqyf", "isPenaltyTicketExist", "Landroid/os/Handler;", "xnFvJEz", "Landroid/os/Handler;", "mHandler", "cOkM2", "mUtilityVariant", "sRtu3PUY", "requestType", "Llm/GU39Hcg;", "ytgMq", "Llm/GU39Hcg;", "gtmEventHelper", "lw3QOa", "I", "typeOfTicket", "qLTwSRg", "mIsCancellable", "kEFka3", "mCategoryVerticalName", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Lx1jI extends p562sd.W7Cnq5 implements View.OnClickListener, Xl.RFQ3AA8.InterfaceC0236RFQ3AA8 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isPenaltyTicketExist;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String mUtilityVariant;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isSingleJourneyOnly;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public LinearLayout multiJourneyTypeLayout;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CustomHeightWrappingViewPager mViewPager;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView qrForwardJourney;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView txtJourneyType;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean mIsCancellable;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String requestType;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mProductName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Xl.RFQ3AA8 adapter;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Bundle mCancelDialogArgs;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Handler mHandler;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public p360lm.GU39Hcg gtmEventHelper;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TabLayout mTabLayout;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView qrReturnJourney;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public int typeOfTicket = CJRMetroUtils.eszJ2B0a.uYRSwDm();

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public String mCategoryVerticalName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TabLayout.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Lx1jI.this.ncaY0ovd("/mumbai-metro-qr-ticket", "mumbai_metro_qr_ticket", "passenger_changed", String.valueOf(tab.dUI84() + 1));
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(TabLayout.W7Cnq5 tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }
    }

    public static final void tGEOvI2(Lx1jI lx1jI, View view, Ref.IntRef intRef) {
        Intrinsics.checkNotNull(view);
        lx1jI.oBgel(view, intRef.element);
    }

    public static final void yhZm6(Lx1jI lx1jI, View view, Ref.IntRef intRef) {
        Intrinsics.checkNotNull(view);
        lx1jI.oBgel(view, intRef.element);
    }

    public static final void zECWbFJ(final Lx1jI lx1jI, final Ref.IntRef intRef, List list, final View view, View view2) {
        TextView textView = lx1jI.qrReturnJourney;
        if (textView != null) {
            textView.setSelected(false);
        }
        TextView textView2 = lx1jI.qrForwardJourney;
        if (textView2 != null) {
            textView2.setSelected(true);
        }
        intRef.element = 0;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            intRef.element += ((CJRActiveMetroTicketModel) it2.next()).getQrCodes().size();
        }
        Xl.RFQ3AA8 rfq3aa8 = lx1jI.adapter;
        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.adapter.CJRMetroQrCodeTicketAdapter");
        ((Xl.LNd998w) rfq3aa8).rJCQt16(list);
        Handler handler = lx1jI.mHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        handler.postDelayed(new Runnable() { // from class: Yl.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.tGEOvI2(this.njNibPNp, view, intRef);
            }
        }, 100L);
    }

    public static final void zQo6G(final Lx1jI lx1jI, final Ref.IntRef intRef, List list, final View view, View view2) {
        TextView textView = lx1jI.qrForwardJourney;
        if (textView != null) {
            textView.setSelected(false);
        }
        TextView textView2 = lx1jI.qrReturnJourney;
        if (textView2 != null) {
            textView2.setSelected(true);
        }
        intRef.element = 0;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            intRef.element += ((CJRActiveMetroTicketModel) it2.next()).getQrCodes().size();
        }
        Xl.RFQ3AA8 rfq3aa8 = lx1jI.adapter;
        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.adapter.CJRMetroQrCodeTicketAdapter");
        ((Xl.LNd998w) rfq3aa8).rJCQt16(list);
        Handler handler = lx1jI.mHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHandler");
            handler = null;
        }
        handler.postDelayed(new Runnable() { // from class: Yl.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.yhZm6(this.njNibPNp, view, intRef);
            }
        }, 100L);
    }

    public final void eKMa02P(CJRActiveMetroTicketModel metroTicket) {
        CJRMetroUtils.RFQ3AA8 rfq3aa8 = CJRMetroUtils.RFQ3AA8.STORE_VALUE;
        if (!StringsKt.equals(rfq3aa8.getValue(), metroTicket.getProductType(), true)) {
            CJRMetroUtils.RFQ3AA8 rfq3aa9 = CJRMetroUtils.RFQ3AA8.SVP;
            if (!StringsKt.equals(rfq3aa9.getValue(), metroTicket.getProductType(), true) && !StringsKt.equals(rfq3aa8.getValue(), metroTicket.getSubType(), true) && !StringsKt.equals(rfq3aa9.getValue(), metroTicket.getSubType(), true)) {
                CJRMetroUtils.RFQ3AA8 rfq3aa10 = CJRMetroUtils.RFQ3AA8.TRIP_PASS;
                if (!StringsKt.equals(rfq3aa10.getValue(), metroTicket.getProductType(), true)) {
                    CJRMetroUtils.RFQ3AA8 rfq3aa11 = CJRMetroUtils.RFQ3AA8.TP;
                    if (!StringsKt.equals(rfq3aa11.getValue(), metroTicket.getProductType(), true) && !StringsKt.equals(rfq3aa10.getValue(), metroTicket.getSubType(), true) && !StringsKt.equals(rfq3aa11.getValue(), metroTicket.getSubType(), true)) {
                        CJRMetroUtils.MY3jR mY3jR = CJRMetroUtils.MY3jR.TRIPPASS;
                        if (!StringsKt.equals(mY3jR.getValue(), metroTicket.getSubType(), true)) {
                            CJRMetroUtils.MY3jR mY3jR2 = CJRMetroUtils.MY3jR.TRIPPASS_10;
                            if (!StringsKt.equals(mY3jR2.getValue(), metroTicket.getSubType(), true)) {
                                CJRMetroUtils.MY3jR mY3jR3 = CJRMetroUtils.MY3jR.TRIPPASS_30;
                                if (!StringsKt.equals(mY3jR3.getValue(), metroTicket.getSubType(), true)) {
                                    CJRMetroUtils.MY3jR mY3jR4 = CJRMetroUtils.MY3jR.TRIPPASS_45;
                                    if (!StringsKt.equals(mY3jR4.getValue(), metroTicket.getSubType(), true) && !StringsKt.equals(mY3jR.getValue(), metroTicket.getProductType(), true) && !StringsKt.equals(mY3jR2.getValue(), metroTicket.getProductType(), true) && !StringsKt.equals(mY3jR3.getValue(), metroTicket.getProductType(), true) && !StringsKt.equals(mY3jR4.getValue(), metroTicket.getProductType(), true)) {
                                        LinearLayout linearLayout = this.multiJourneyTypeLayout;
                                        if (linearLayout != null) {
                                            linearLayout.setVisibility(8);
                                        }
                                        TextView textView = this.txtJourneyType;
                                        if (textView != null) {
                                            textView.setVisibility(0);
                                        }
                                        CJRMetroUtils.RFQ3AA8 rfq3aa12 = CJRMetroUtils.RFQ3AA8.OUTWARD;
                                        if (!rfq3aa12.getValue().equals(metroTicket.getProductType())) {
                                            CJRMetroUtils.RFQ3AA8 rfq3aa13 = CJRMetroUtils.RFQ3AA8.SJT;
                                            if (!rfq3aa13.getValue().equals(metroTicket.getProductType()) && !rfq3aa12.getValue().equals(metroTicket.getSubType()) && !rfq3aa13.getValue().equals(metroTicket.getSubType())) {
                                                TextView textView2 = this.txtJourneyType;
                                                if (textView2 != null) {
                                                    textView2.setText(getString(Gyx10a.mm_qr_return_ticket));
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        if (this.isSingleJourneyOnly) {
                                            TextView textView3 = this.txtJourneyType;
                                            if (textView3 != null) {
                                                textView3.setText(getString(Gyx10a.fwd_journey_ticket));
                                                return;
                                            }
                                            return;
                                        }
                                        TextView textView4 = this.txtJourneyType;
                                        if (textView4 != null) {
                                            textView4.setText(getString(Gyx10a.mm_qr_forward_ticket));
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        TextView textView5 = this.txtJourneyType;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
    }

    @Override // Xl.RFQ3AA8.InterfaceC0236RFQ3AA8
    public void i8UtiT(View view, CJRActiveMetroTicketModel ticket, CJRActiveMetroTicketQRItemModel qrCode, String balanceAmount) {
        String productType;
        String subType;
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(balanceAmount, "balanceAmount");
        p360lm.GU39Hcg gU39Hcg = this.gtmEventHelper;
        if (gU39Hcg != null) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            String strZPJpxWz = companion.zPJpxWz(this.requestType);
            String strIvfTYNl = companion.ivfTYNl(this.typeOfTicket);
            String UTILITY = Qq2TyU2J.eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(UTILITY, "UTILITY");
            p360lm.GU39Hcg.fk0tr(gU39Hcg, strZPJpxWz, "view_ticket_popup_View Ticket Details_clicked", null, strIvfTYNl, UTILITY, null, null, 100, null);
        }
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        CJRMetroUtils.Companion companion2 = CJRMetroUtils.eszJ2B0a;
        Intrinsics.checkNotNull(context);
        if (ticket == null || (productType = ticket.getSubType()) == null) {
            productType = ticket != null ? ticket.getProductType() : null;
        }
        HashMap mapQ1ORKN = companion2.q1ORKN(context, productType);
        String productType2 = null;
        Context context2 = this.mContext;
        Intrinsics.checkNotNull(context2);
        if (ticket != null && (subType = ticket.getSubType()) != null) {
            productType2 = subType;
        } else if (ticket != null) {
            productType2 = ticket.getProductType();
        }
        Intrinsics.checkNotNull(ticket);
        HashMap mapUTIfLNK0 = companion2.uTIfLNK0(context2, productType2, ticket, qrCode, balanceAmount);
        Bundle bundle = new Bundle();
        bundle.putString("operator", this.mProductName);
        bundle.putSerializable("EXTRA_MAP_KEY", mapQ1ORKN);
        bundle.putSerializable("EXTRA_MAP_VALUE", mapUTIfLNK0);
        Context context3 = this.mContext;
        if (context3 != null) {
            Intrinsics.checkNotNull(context3);
            Fragment fragmentInstantiate = Fragment.instantiate(context3, VVpVRy.class.getName(), bundle);
            Intrinsics.checkNotNull(fragmentInstantiate, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJRMetroQRTicketDetailBottomSheet");
            VVpVRy vVpVRy = (VVpVRy) fragmentInstantiate;
            vVpVRy.show(getChildFragmentManager(), vVpVRy.getClass().getName());
        }
    }

    public final void kizXFy(boolean fullBright) {
        try {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            if (fullBright) {
                attributes.screenBrightness = 1.0f;
            } else {
                attributes.screenBrightness = -1.0f;
            }
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            activity2.getWindow().setAttributes(attributes);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ncaY0ovd(String screen_name, String category, String event_action, String label) {
        Intrinsics.checkNotNullParameter(screen_name, "screen_name");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(label, "label");
        try {
            HashMap map = new HashMap();
            map.put("event_category", category);
            map.put("event_action", event_action);
            map.put("screenName", screen_name);
            map.put("event_label", label);
            map.put("vertical_name", Ac.RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            aAnYcst.osx7Pl0E(map, context);
        } catch (Throwable unused) {
        }
    }

    public final void oBgel(View rootView, int qrCodesCount) {
        Intrinsics.checkNotNull(rootView);
        View viewFindViewById = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.tabs);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        this.mTabLayout = (TabLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.viewPager);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.widget.CustomHeightWrappingViewPager");
        CustomHeightWrappingViewPager customHeightWrappingViewPager = (CustomHeightWrappingViewPager) viewFindViewById2;
        this.mViewPager = customHeightWrappingViewPager;
        Intrinsics.checkNotNull(customHeightWrappingViewPager);
        customHeightWrappingViewPager.setAdapter(this.adapter);
        CustomHeightWrappingViewPager customHeightWrappingViewPager2 = this.mViewPager;
        Intrinsics.checkNotNull(customHeightWrappingViewPager2);
        customHeightWrappingViewPager2.setPageTransformer(true, new Xl.N1vNRFSd());
        CustomHeightWrappingViewPager customHeightWrappingViewPager3 = this.mViewPager;
        Intrinsics.checkNotNull(customHeightWrappingViewPager3);
        customHeightWrappingViewPager3.setCurrentItem(0);
        CustomHeightWrappingViewPager customHeightWrappingViewPager4 = this.mViewPager;
        Intrinsics.checkNotNull(customHeightWrappingViewPager4);
        customHeightWrappingViewPager4.setOffscreenPageLimit(Math.min(3, qrCodesCount));
        if (qrCodesCount > 1) {
            TabLayout tabLayout = this.mTabLayout;
            Intrinsics.checkNotNull(tabLayout);
            tabLayout.setVisibility(0);
            TabLayout tabLayout2 = this.mTabLayout;
            Intrinsics.checkNotNull(tabLayout2);
            tabLayout2.setupWithViewPager(this.mViewPager);
        } else {
            TabLayout tabLayout3 = this.mTabLayout;
            Intrinsics.checkNotNull(tabLayout3);
            tabLayout3.setVisibility(8);
        }
        Bundle bundle = new Bundle();
        this.mCancelDialogArgs = bundle;
        Intrinsics.checkNotNull(bundle);
        bundle.putString("operator", this.mProductName);
        TabLayout tabLayout4 = this.mTabLayout;
        if (tabLayout4 != null) {
            tabLayout4.dUI84(new MY3jR());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() == net.one97.paytm.recharge.VVpVRy.iv_close_bottom_sheet) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.gtmEventHelper = new p360lm.GU39Hcg(context);
        }
        try {
            Ql.AAnYcst.eszJ2B0a.ivfTYNl(getActivity(), Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_QR_TICKET, "", "", "", "utility");
        } catch (Throwable unused) {
        }
        if (getArguments() == null) {
            throw new RuntimeException("Argument expected");
        }
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        if (arguments.getSerializable(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS) == null) {
            throw new RuntimeException("Ticket expected");
        }
        Bundle arguments2 = getArguments();
        Intrinsics.checkNotNull(arguments2);
        String string2 = arguments2.getString("operator");
        this.mProductName = string2;
        if (TextUtils.isEmpty(string2)) {
            throw new RuntimeException("Ticket-QR-Codes title expected");
        }
        Bundle arguments3 = getArguments();
        Intrinsics.checkNotNull(arguments3);
        arguments3.getBoolean("show_single_tickets");
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("vertical_name")) == null) {
            string = "";
        }
        this.mCategoryVerticalName = string;
        Bundle arguments5 = getArguments();
        Intrinsics.checkNotNull(arguments5);
        if (arguments5.containsKey("is_cancellable")) {
            Bundle arguments6 = getArguments();
            this.mIsCancellable = arguments6 != null ? arguments6.getBoolean("is_cancellable") : false;
        }
        Bundle arguments7 = getArguments();
        Intrinsics.checkNotNull(arguments7);
        this.mUtilityVariant = arguments7.getString(p497q7.SFMiYa.EXTRA_METRO_TICKET_VARIANT);
        Bundle arguments8 = getArguments();
        Intrinsics.checkNotNull(arguments8);
        this.requestType = arguments8.getString("metro_request_type");
        Bundle arguments9 = getArguments();
        Intrinsics.checkNotNull(arguments9);
        this.isSingleJourneyOnly = arguments9.getBoolean("show_single_tickets");
        Bundle arguments10 = getArguments();
        Intrinsics.checkNotNull(arguments10);
        this.isPenaltyTicketExist = arguments10.getBoolean("has_Penalty_tickets");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.recharge.SFMiYa.bottom_sheet_mm_qr_ticket, container, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        kizXFy(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        kizXFy(true);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        kizXFy(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View rootView, Bundle savedInstanceState) {
        List list;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_journey_type);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.txtJourneyType = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.multi_ticket_journey_layout);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.multiJourneyTypeLayout = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.qr_forward_journey);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.qrForwardJourney = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(net.one97.paytm.recharge.VVpVRy.qr_return_journey);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.qrReturnJourney = (TextView) viewFindViewById4;
        this.mHandler = new Handler();
        Bundle arguments = getArguments();
        Intrinsics.checkNotNull(arguments);
        Serializable serializable = arguments.getSerializable(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS);
        final Ref.IntRef intRef = new Ref.IntRef();
        this.mContext = getContext();
        if (serializable instanceof List) {
            List list2 = (List) serializable;
            List list3 = list2;
            final ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) obj;
                CJRMetroUtils.RFQ3AA8 rfq3aa8 = CJRMetroUtils.RFQ3AA8.OUTWARD;
                if (!rfq3aa8.getValue().equals(cJRActiveMetroTicketModel.getType())) {
                    CJRMetroUtils.RFQ3AA8 rfq3aa9 = CJRMetroUtils.RFQ3AA8.SJT;
                    if (rfq3aa9.getValue().equals(cJRActiveMetroTicketModel.getType()) || rfq3aa8.getValue().equals(cJRActiveMetroTicketModel.getSubType()) || rfq3aa9.getValue().equals(cJRActiveMetroTicketModel.getSubType())) {
                    }
                }
                arrayList.add(obj);
            }
            final ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                CJRActiveMetroTicketModel cJRActiveMetroTicketModel2 = (CJRActiveMetroTicketModel) obj2;
                CJRMetroUtils.RFQ3AA8 rfq3aa10 = CJRMetroUtils.RFQ3AA8.RETURN;
                if (!rfq3aa10.getValue().equals(cJRActiveMetroTicketModel2.getType())) {
                    CJRMetroUtils.RFQ3AA8 rfq3aa11 = CJRMetroUtils.RFQ3AA8.RJT;
                    if (rfq3aa11.getValue().equals(cJRActiveMetroTicketModel2.getType()) || rfq3aa10.getValue().equals(cJRActiveMetroTicketModel2.getSubType()) || rfq3aa11.getValue().equals(cJRActiveMetroTicketModel2.getSubType())) {
                    }
                }
                arrayList2.add(obj2);
            }
            if (!this.isPenaltyTicketExist && (!arrayList.isEmpty() || !arrayList2.isEmpty())) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list3) {
                    if (CJRMetroUtils.RFQ3AA8.PENALTY.getValue().equals(((CJRActiveMetroTicketModel) obj3).getType())) {
                        arrayList3.add(obj3);
                    }
                }
                this.isPenaltyTicketExist = arrayList3.size() > 0;
            }
            if (list2.size() <= 1 || arrayList.isEmpty() || arrayList2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    intRef.element += ((CJRActiveMetroTicketModel) it2.next()).getQrCodes().size();
                }
                list = list2;
                this.adapter = new Xl.LNd998w(getContext(), list, this.mProductName, this.isPenaltyTicketExist, this.mUtilityVariant, this.mIsCancellable, this);
                eKMa02P((CJRActiveMetroTicketModel) list.get(0));
            } else {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    intRef.element += ((CJRActiveMetroTicketModel) it3.next()).getQrCodes().size();
                }
                this.adapter = new Xl.LNd998w(getContext(), arrayList, this.mProductName, this.isPenaltyTicketExist, this.mUtilityVariant, this.mIsCancellable, this);
                TextView textView = this.txtJourneyType;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                LinearLayout linearLayout = this.multiJourneyTypeLayout;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                TextView textView2 = this.qrForwardJourney;
                if (textView2 != null) {
                    textView2.setSelected(true);
                }
                TextView textView3 = this.qrForwardJourney;
                if (textView3 != null) {
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: Yl.W7Cnq5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lx1jI.zECWbFJ(this.njNibPNp, intRef, arrayList, rootView, view);
                        }
                    });
                }
                TextView textView4 = this.qrReturnJourney;
                if (textView4 != null) {
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: Yl.GU39Hcg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lx1jI.zQo6G(this.njNibPNp, intRef, arrayList2, rootView, view);
                        }
                    });
                }
                list = list2;
            }
            this.typeOfTicket = CJRMetroUtils.eszJ2B0a.oyaOvpOs((CJRActiveMetroTicketModel) list.get(0));
        } else {
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel");
            CJRActiveMetroTicketModel cJRActiveMetroTicketModel3 = (CJRActiveMetroTicketModel) serializable;
            this.adapter = new Xl.RFQ3AA8(getContext(), cJRActiveMetroTicketModel3, this.mProductName, this.isPenaltyTicketExist, this.mUtilityVariant, this.mIsCancellable, this);
            intRef.element = cJRActiveMetroTicketModel3.getQrCodes().size();
            eKMa02P(cJRActiveMetroTicketModel3);
            this.typeOfTicket = CJRMetroUtils.eszJ2B0a.oyaOvpOs(cJRActiveMetroTicketModel3);
        }
        ((ImageView) rootView.findViewById(net.one97.paytm.recharge.VVpVRy.iv_close_bottom_sheet)).setOnClickListener(this);
        oBgel(rootView, intRef.element);
        p360lm.GU39Hcg gU39Hcg = this.gtmEventHelper;
        if (gU39Hcg != null) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            String strZPJpxWz = companion.zPJpxWz(this.requestType);
            String strIvfTYNl = companion.ivfTYNl(this.typeOfTicket);
            String UTILITY = Qq2TyU2J.eszJ2B0a;
            Intrinsics.checkNotNullExpressionValue(UTILITY, "UTILITY");
            p360lm.GU39Hcg.fk0tr(gU39Hcg, strZPJpxWz, "view_ticket_popup_loaded", null, strIvfTYNl, UTILITY, null, null, 100, null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        UvR31Td uvR31TdRtsRj = manager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.ivfTYNl(this, tag);
        uvR31TdRtsRj.qLLw0g();
    }
}
