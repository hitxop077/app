package net.one97.paytm.v2.features.cashbackoffers.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010#\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001aJ\u0019\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b,\u0010-J-\u00102\u001a\u0004\u0018\u00010\u000e2\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u0010\u0005J\u0019\u00109\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b9\u0010\u0012J\u0017\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J^\u0010E\u001a\u00020\u00102\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010@\u001a\u0004\u0018\u00010\u001f2\b\u0010A\u001a\u0004\u0018\u00010\u001f2\u001a\u0010B\u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001`\b2\b\u0010C\u001a\u0004\u0018\u00010\u001f2\b\u0010D\u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\bE\u0010FR\"\u0010L\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u001a\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010s\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u001b\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010\u0083\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R(\u0010\u0087\u0001\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0084\u0001\u0010~\u001a\u0006\b\u0085\u0001\u0010\u0080\u0001\"\u0006\b\u0086\u0001\u0010\u0082\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0092\u0001"}, d2 = {"Lnet/one97/paytm/v2/features/cashbackoffers/ui/GU39Hcg;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "Lkotlin/collections/ArrayList;", "list", "yhZm6", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "xdu68", "()Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "Landroid/view/View;", "root", "", "ncaY0ovd", "(Landroid/view/View;)V", "", "attr", "fallbackColorRes", "l67YuttP", "(II)I", "", "bPMWP", "()Z", "offerType", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/MY3jR;", "eKMa02P", "(I)Lnet/one97/paytm/v2/features/cashbacklanding/ui/MY3jR;", "", "errorMessage", "errorRetryMessage", "drawable", "iQdQxA", "(Ljava/lang/String;Ljava/lang/String;I)V", "y2LsG", "ujRx4Hw0", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "v", "onClick", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "labels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "vo5p9AUA", "Z", "rVUZ0kT", "aDAs2Wj", "(Z)V", "isLoading", "Landroidx/appcompat/widget/AppCompatTextView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatTextView;", "cHqesYC", "()Landroidx/appcompat/widget/AppCompatTextView;", "wfoNLtWI", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "tvActiveOfferTitle", "Landroidx/recyclerview/widget/RecyclerView;", "zYD7SXW6", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "xINpNt2d", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kizXFy", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "dtqdTx", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "activeOfferError", "Lcom/airbnb/lottie/LottieAnimationView;", "fdmP9GD", "Lcom/airbnb/lottie/LottieAnimationView;", "loadMoreLoader", "Lwp/MY3jR;", "vskcqLTQ", "Lwp/MY3jR;", "offerFactory", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "pz7TsV", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "scrollListener", "dNE3s", "Ljava/lang/Boolean;", "isReferralAtLast", "()Ljava/lang/Boolean;", "setReferralAtLast", "(Ljava/lang/Boolean;)V", "i2VlO", "I", "getOfferType", "()I", "setOfferType", "(I)V", "zigsCJW", "Ljava/lang/String;", "getOfferTag", "()Ljava/lang/String;", "setOfferTag", "(Ljava/lang/String;)V", "offerTag", "ca3iT", "getWidgetOfferType", "setWidgetOfferType", "widgetOfferType", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "bBHqyf", "Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "eYV4OT", "()Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;", "zHXKq7", "(Lnet/one97/paytm/v2/features/cashbacklanding/ui/AAnYcst;)V", "offerAdapter", "xnFvJEz", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends p562sd.W7Cnq5 implements View.OnClickListener, net.one97.paytm.referral.utility.AAnYcst {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst offerAdapter;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Boolean isReferralAtLast;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LottieAnimationView loadMoreLoader;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatTextView tvActiveOfferTitle;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public RecyclerView.AXWzg4r scrollListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isLoading;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public p694wp.MY3jR offerFactory;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ConstraintLayout activeOfferError;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int offerType = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.dUI84();

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String offerTag = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String widgetOfferType = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.AXWzg4r {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public final /* synthetic */ LinearLayoutManager eszJ2B0a;

        public AAnYcst(LinearLayoutManager linearLayoutManager, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = linearLayoutManager;
            this.aXYSYCVY = gU39Hcg;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            p781zp.MY3jR mY3jREszJ2B0a;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            int itemCount = this.eszJ2B0a.getItemCount();
            int iFindLastVisibleItemPosition = this.eszJ2B0a.findLastVisibleItemPosition();
            boolean z10 = iFindLastVisibleItemPosition == itemCount + (-1);
            if ((i10 > 0 || i11 > 0 || z10) && !this.aXYSYCVY.getIsLoading() && itemCount <= iFindLastVisibleItemPosition + 5) {
                this.aXYSYCVY.aDAs2Wj(true);
                p694wp.MY3jR mY3jR = this.aXYSYCVY.offerFactory;
                if (mY3jR == null || (mY3jREszJ2B0a = mY3jR.eszJ2B0a()) == null) {
                    return;
                }
                mY3jREszJ2B0a.kuaYnerb();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbackoffers.ui.GU39Hcg$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a(int i10, String offerTag, String widgetOfferType, boolean z10) {
            Intrinsics.checkNotNullParameter(offerTag, "offerTag");
            Intrinsics.checkNotNullParameter(widgetOfferType, "widgetOfferType");
            GU39Hcg gU39Hcg = new GU39Hcg();
            Bundle bundle = new Bundle();
            bundle.putInt("offer_type", i10);
            bundle.putString("offer_tag", offerTag);
            bundle.putString("widget_offer_type", widgetOfferType);
            bundle.putBoolean("is_referral_at_last", z10);
            gU39Hcg.setArguments(bundle);
            return gU39Hcg;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final Unit awwDYus(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    private final boolean bPMWP() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void ii763sXT(GU39Hcg gU39Hcg, View view) {
        p781zp.MY3jR mY3jREszJ2B0a;
        gU39Hcg.y2LsG();
        p694wp.MY3jR mY3jR = gU39Hcg.offerFactory;
        if (mY3jR == null || (mY3jREszJ2B0a = mY3jR.eszJ2B0a()) == null) {
            return;
        }
        p781zp.MY3jR.C2406MY3jR.eszJ2B0a(mY3jREszJ2B0a, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k5jtefQd(GU39Hcg gU39Hcg, View view, net.one97.paytm.vipcashback.helper.XbU7b xbU7b) {
        gU39Hcg.isLoading = false;
        if (gU39Hcg.isResumed()) {
            if (!(xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst)) {
                if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader));
                    net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcstEYV4OT = gU39Hcg.eYV4OT();
                    Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) xbU7b).eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.CashbackOffer>");
                    aAnYcstEYV4OT.rjljd6i(gU39Hcg.yhZm6((ArrayList) objEszJ2B0a));
                } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                    ArrayList arrayList = new ArrayList();
                    gU39Hcg.yhZm6(arrayList);
                    if (arrayList.isEmpty()) {
                        String string = gU39Hcg.getString(Mp.HicDZW.active_offer_error);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = gU39Hcg.getString(Mp.HicDZW.active_offer_retry_message);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        gU39Hcg.iQdQxA(string, string2, Mp.XbU7b.v3_carousal_error);
                    } else {
                        gU39Hcg.eYV4OT().rjljd6i(arrayList);
                    }
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader));
                } else if (xbU7b instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                    ArrayList arrayList2 = new ArrayList();
                    gU39Hcg.yhZm6(arrayList2);
                    if (arrayList2.isEmpty()) {
                        String string3 = gU39Hcg.getString(Mp.HicDZW.active_offer_no_internet_message);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = gU39Hcg.getString(Mp.HicDZW.active_offer_no_internet_retry_message);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        gU39Hcg.iQdQxA(string3, string4, Mp.XbU7b.v3_carousal_error);
                    } else {
                        gU39Hcg.eYV4OT().rjljd6i(arrayList2);
                    }
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader));
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    gU39Hcg.yhZm6(arrayList3);
                    if (!arrayList3.isEmpty()) {
                        gU39Hcg.eYV4OT().rjljd6i(arrayList3);
                    }
                    net.one97.paytm.common.widgets.MY3jR.aXYSYCVY((LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader));
                }
            }
            if (xbU7b == 0) {
                xbU7b = 0;
            }
            xbU7b.toString();
        }
    }

    public static final Unit nZA6mbkU(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    public static final void oTNo2(GU39Hcg gU39Hcg, Boolean bool) {
        if (gU39Hcg.isResumed()) {
            LottieAnimationView lottieAnimationView = null;
            if (bool.booleanValue()) {
                LottieAnimationView lottieAnimationView2 = gU39Hcg.loadMoreLoader;
                if (lottieAnimationView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadMoreLoader");
                } else {
                    lottieAnimationView = lottieAnimationView2;
                }
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
                return;
            }
            LottieAnimationView lottieAnimationView3 = gU39Hcg.loadMoreLoader;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadMoreLoader");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
        }
    }

    public static final Unit sxFvHXY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Unit.INSTANCE;
    }

    public static final Unit verQq(GU39Hcg gU39Hcg, Boolean bool) {
        p781zp.MY3jR mY3jREszJ2B0a;
        androidx.lifecycle.ZKBAd zKBAdU4hrVG5i;
        if (bool.booleanValue()) {
            RecyclerView.VI3TfJlk layoutManager = gU39Hcg.getRecyclerView().getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            AAnYcst aAnYcst = new AAnYcst((LinearLayoutManager) layoutManager, gU39Hcg);
            gU39Hcg.scrollListener = aAnYcst;
            gU39Hcg.getRecyclerView().addOnScrollListener(aAnYcst);
        } else {
            RecyclerView.AXWzg4r aXWzg4r = gU39Hcg.scrollListener;
            if (aXWzg4r != null) {
                gU39Hcg.getRecyclerView().removeOnScrollListener(aXWzg4r);
                gU39Hcg.scrollListener = null;
                gU39Hcg.isLoading = true;
                p694wp.MY3jR mY3jR = gU39Hcg.offerFactory;
                if (mY3jR != null && (mY3jREszJ2B0a = mY3jR.eszJ2B0a()) != null && (zKBAdU4hrVG5i = mY3jREszJ2B0a.u4hrVG5i()) != null) {
                    zKBAdU4hrVG5i.removeObservers(gU39Hcg);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void y2LsG() {
        View view = getView();
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(view != null ? (LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader) : null);
        kizXFy().setVisibility(4);
        cHqesYC().setVisibility(0);
        getRecyclerView().setVisibility(0);
    }

    public final void aDAs2Wj(boolean z10) {
        this.isLoading = z10;
    }

    public final AppCompatTextView cHqesYC() {
        AppCompatTextView appCompatTextView = this.tvActiveOfferTitle;
        if (appCompatTextView != null) {
            return appCompatTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvActiveOfferTitle");
        return null;
    }

    public final void dtqdTx(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.activeOfferError = constraintLayout;
    }

    public final net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR eKMa02P(int offerType) {
        Zp.RFQ3AA8.AAnYcst.MY3jR mY3jR = Zp.RFQ3AA8.AAnYcst.eszJ2B0a;
        if (offerType == mY3jR.dUI84()) {
            return new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.nZA6mbkU((View) obj);
                }
            });
        }
        return (mY3jR.aXYSYCVY() == offerType || mY3jR.ivfTYNl() == offerType) ? new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.awwDYus((View) obj);
            }
        }) : new net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.sxFvHXY((View) obj);
            }
        });
    }

    public final net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst eYV4OT() {
        net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcst = this.offerAdapter;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("offerAdapter");
        return null;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final void iQdQxA(String errorMessage, String errorRetryMessage, int drawable) {
        kizXFy().setVisibility(0);
        ((AppCompatTextView) kizXFy().findViewById(Mp.W7Cnq5.activeOfferErrorTitle)).setText(errorMessage);
        ((AppCompatTextView) kizXFy().findViewById(Mp.W7Cnq5.activeOfferErrorDescription)).setText(errorRetryMessage);
        cHqesYC().setVisibility(8);
        getRecyclerView().setVisibility(4);
        ((CardView) kizXFy().findViewById(Mp.W7Cnq5.activeOfferErrorButton)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.ii763sXT(this.njNibPNp, view);
            }
        });
    }

    public final ConstraintLayout kizXFy() {
        ConstraintLayout constraintLayout = this.activeOfferError;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activeOfferError");
        return null;
    }

    public final int l67YuttP(int attr, int fallbackColorRes) {
        try {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(requireContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
            TypedValue typedValue = new TypedValue();
            if (!contextThemeWrapper.getTheme().resolveAttribute(attr, typedValue, true)) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), fallbackColorRes);
            }
            int i10 = typedValue.resourceId;
            return i10 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i10) : typedValue.data;
        } catch (Exception unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), fallbackColorRes);
        }
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.njNibPNp.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    public final void ncaY0ovd(View root) {
        if (bPMWP()) {
            AppCompatTextView appCompatTextViewCHqesYC = cHqesYC();
            int i10 = Mp.RFQ3AA8.textNeutralStrong;
            int i11 = Mp.LNd998w.white;
            appCompatTextViewCHqesYC.setTextColor(l67YuttP(i10, i11));
            AppCompatImageView appCompatImageView = (AppCompatImageView) root.findViewById(Mp.W7Cnq5.dismissActiveOfferSheet);
            if (appCompatImageView != null) {
                appCompatImageView.setColorFilter(l67YuttP(Mp.RFQ3AA8.iconNeutralStrong, i11));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = Mp.W7Cnq5.dismissActiveOfferSheet;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        String string2;
        super.onCreate(savedInstanceState);
        setStyle(0, Mp.JQAVH.referral_bottom_sheet_theme);
        Bundle arguments = getArguments();
        this.offerType = arguments != null ? arguments.getInt("offer_type", 0) : 0;
        Bundle arguments2 = getArguments();
        String str = "";
        if (arguments2 == null || (string = arguments2.getString("offer_tag", "")) == null) {
            string = "";
        }
        this.offerTag = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("widget_offer_type", "")) != null) {
            str = string2;
        }
        this.widgetOfferType = str;
        Bundle arguments4 = getArguments();
        this.isReferralAtLast = arguments4 != null ? Boolean.valueOf(arguments4.getBoolean("is_referral_at_last", false)) : Boolean.FALSE;
        net.one97.paytm.referral.utility.AAnYcst.MY3jR.eszJ2B0a(this, getContext(), "cashback_offers", "active_offer_popup_viewed", null, "/active-offers-popup", "cashback", 8, null);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        lNd998w.eLbhX59K(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(Mp.GU39Hcg.active_offer_bottom_sheet_fragment, container, false);
        viewInflate.setBackground(CommonUtility.eszJ2B0a.hOK23P5(bPMWP() ? l67YuttP(Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010) : fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), Mp.LNd998w.white), getResources().getDisplayMetrics().density * 16.0f));
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        requireActivity().finish();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(0);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setPeekHeight((int) (400 * getResources().getDisplayMetrics().density));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        p781zp.MY3jR mY3jREszJ2B0a;
        p781zp.MY3jR mY3jREszJ2B0a2;
        androidx.lifecycle.ZKBAd zKBAdU4hrVG5i;
        p781zp.MY3jR mY3jREszJ2B0a3;
        androidx.lifecycle.ZKBAd zKBAdIvfTYNl;
        p781zp.MY3jR mY3jREszJ2B0a4;
        androidx.lifecycle.ZKBAd zKBAdPCNha;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setRecyclerView((RecyclerView) view.findViewById(Mp.W7Cnq5.rvActiveOffers));
        wfoNLtWI((AppCompatTextView) view.findViewById(Mp.W7Cnq5.tvActiveOfferTitle));
        dtqdTx((ConstraintLayout) view.findViewById(Mp.W7Cnq5.activeOfferError));
        this.loadMoreLoader = (LottieAnimationView) view.findViewById(Mp.W7Cnq5.loadMoreLoader);
        ((AppCompatImageView) view.findViewById(Mp.W7Cnq5.dismissActiveOfferSheet)).setOnClickListener(this);
        ncaY0ovd(view);
        net.one97.paytm.v2.features.cashbacklanding.ui.MY3jR mY3jREKMa02P = eKMa02P(this.offerType);
        xp.AAnYcst.MY3jR mY3jRDUI84 = p723xp.AAnYcst.eszJ2B0a().dUI84(new p752yp.Bv3FS(this));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        xp.AAnYcst.MY3jR mY3jRAXYSYCVY = mY3jRDUI84.osx7Pl0E(new p752yp.JQAVH(contextRequireContext)).oZ7qYn(new p752yp.VI3TfJlk()).zDWsfFRp(new p752yp.XbU7b(this.offerType)).ivfTYNl(new p752yp.RkdvoZ(this.offerType)).aXYSYCVY(new p752yp.RFQ3AA8(mY3jREKMa02P, this.offerType));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        p723xp.MY3jR mY3jRELbhX59K = mY3jRAXYSYCVY.eszJ2B0a(new p752yp.MY3jR((AppCompatActivity) fragmentActivityRequireActivity)).eLbhX59K();
        zHXKq7(mY3jRELbhX59K.ivfTYNl());
        getRecyclerView().setLayoutManager(new LinearLayoutManager(requireContext()));
        getRecyclerView().setAdapter(eYV4OT());
        p694wp.MY3jR mY3jRDUI85 = mY3jRELbhX59K.dUI84();
        this.offerFactory = mY3jRDUI85;
        p781zp.MY3jR mY3jREszJ2B0a5 = mY3jRDUI85 != null ? mY3jRDUI85.eszJ2B0a() : null;
        Intrinsics.checkNotNull(mY3jREszJ2B0a5, "null cannot be cast to non-null type net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel");
        mY3jRELbhX59K.zDWsfFRp((CashbackOfferViewModel) mY3jREszJ2B0a5);
        p694wp.MY3jR mY3jR = this.offerFactory;
        if (mY3jR != null && (mY3jREszJ2B0a4 = mY3jR.eszJ2B0a()) != null && (zKBAdPCNha = mY3jREszJ2B0a4.pCNha()) != null) {
            zKBAdPCNha.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    GU39Hcg.k5jtefQd(this.njNibPNp, view, (net.one97.paytm.vipcashback.helper.XbU7b) obj);
                }
            });
        }
        p694wp.MY3jR mY3jR2 = this.offerFactory;
        if (mY3jR2 != null && (mY3jREszJ2B0a3 = mY3jR2.eszJ2B0a()) != null && (zKBAdIvfTYNl = mY3jREszJ2B0a3.ivfTYNl()) != null) {
            zKBAdIvfTYNl.observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    GU39Hcg.oTNo2(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        p694wp.MY3jR mY3jR3 = this.offerFactory;
        if (mY3jR3 != null && (mY3jREszJ2B0a2 = mY3jR3.eszJ2B0a()) != null && (zKBAdU4hrVG5i = mY3jREszJ2B0a2.u4hrVG5i()) != null) {
            zKBAdU4hrVG5i.observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.v2.features.cashbackoffers.ui.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GU39Hcg.verQq(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        this.isLoading = true;
        if (Intrinsics.areEqual(this.widgetOfferType, "referral")) {
            eYV4OT().rjljd6i(yhZm6(new ArrayList()));
            return;
        }
        p694wp.MY3jR mY3jR4 = this.offerFactory;
        if (mY3jR4 != null && (mY3jREszJ2B0a = mY3jR4.eszJ2B0a()) != null) {
            p781zp.MY3jR.C2406MY3jR.eszJ2B0a(mY3jREszJ2B0a, null, 1, null);
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a((LottieAnimationView) view.findViewById(Mp.W7Cnq5.v2ActiveOfferLoader));
    }

    /* JADX INFO: renamed from: rVUZ0kT, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.recyclerView = recyclerView;
    }

    public final boolean ujRx4Hw0() {
        return Intrinsics.areEqual(p497q7.SFMiYa.KYC_BOTH, this.widgetOfferType) || Intrinsics.areEqual("referral", this.widgetOfferType);
    }

    public final void wfoNLtWI(AppCompatTextView appCompatTextView) {
        Intrinsics.checkNotNullParameter(appCompatTextView, "<set-?>");
        this.tvActiveOfferTitle = appCompatTextView;
    }

    public final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 xdu68() {
        Item item;
        p411nc.Jg4Z0Io9 activeOfferData;
        p411nc.NUIvmoc info;
        p411nc.MY3jR campaign;
        ArrayList arrayListM7KrVcu = CommonUtility.eszJ2B0a.m7KrVcu();
        if (arrayListM7KrVcu == null || (item = (Item) arrayListM7KrVcu.get(0)) == null) {
            item = new Item();
        }
        net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, 0, false, 63, null);
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jR = new net.one97.paytm.v2.features.cashbacklanding.model.MY3jR();
        p411nc.Jg4Z0Io9 jg4Z0Io9 = new p411nc.Jg4Z0Io9();
        jg4Z0Io9.setInfo(new p411nc.NUIvmoc());
        jg4Z0Io9.getInfo().setCampaign(new p411nc.MY3jR());
        jg4Z0Io9.getInfo().setTransactions(new ArrayList<>());
        mY3jR.setActiveOfferData(jg4Z0Io9);
        rfq3aa8.nyeBEo(mY3jR);
        int i10 = item.getmMaxQuantity();
        int i11 = 1;
        if (1 <= i10) {
            while (true) {
                p411nc.RFQ3AA8 rfq3aa9 = new p411nc.RFQ3AA8();
                if (i11 <= item.getmMinQuantity()) {
                    rfq3aa9.setStatus(Zp.RFQ3AA8.Bv3FS.eszJ2B0a.aXYSYCVY());
                }
                net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K = rfq3aa8.eLbhX59K();
                Intrinsics.checkNotNull(mY3jRELbhX59K);
                p411nc.Jg4Z0Io9 activeOfferData2 = mY3jRELbhX59K.getActiveOfferData();
                Intrinsics.checkNotNull(activeOfferData2);
                activeOfferData2.getInfo().getTransactions().add(rfq3aa9);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String str = item.getmImageUrl();
        if (str == null) {
            str = "";
        }
        rfq3aa8.ydGaB1bU(str);
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K2 = rfq3aa8.eLbhX59K();
        if (mY3jRELbhX59K2 != null && (activeOfferData = mY3jRELbhX59K2.getActiveOfferData()) != null && (info = activeOfferData.getInfo()) != null && (campaign = info.getCampaign()) != null) {
            String str2 = item.getmName();
            if (str2 == null) {
                str2 = "";
            }
            campaign.setOfferTextOverride(str2);
        }
        net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jRELbhX59K3 = rfq3aa8.eLbhX59K();
        if (mY3jRELbhX59K3 != null) {
            mY3jRELbhX59K3.setMessage(item.getItemSubtitle());
        }
        String url = item.getUrl();
        rfq3aa8.akPTh9t(url != null ? url : "");
        return rfq3aa8;
    }

    public final ArrayList yhZm6(ArrayList list) {
        ArrayList arrayListM7KrVcu;
        if (ujRx4Hw0() && (arrayListM7KrVcu = CommonUtility.eszJ2B0a.m7KrVcu()) != null && !arrayListM7KrVcu.isEmpty()) {
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8Xdu68 = xdu68();
            if (Intrinsics.areEqual(this.isReferralAtLast, Boolean.TRUE)) {
                list.add(list.size(), rfq3aa8Xdu68);
                return list;
            }
            list.add(0, rfq3aa8Xdu68);
        }
        return list;
    }

    public final void zHXKq7(net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.offerAdapter = aAnYcst;
    }
}
