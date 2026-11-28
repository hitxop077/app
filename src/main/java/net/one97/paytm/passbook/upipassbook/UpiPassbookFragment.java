package net.one97.paytm.passbook.upipassbook;

import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EY5bX;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import easypay.manager.Constants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookSharedViewModel;
import net.one97.paytm.passbook.upipassbook.viewmodel.UpiPassbookViewModel;
import net.one97.paytm.passbook.uthdetails.TransactionDetailsV2Activity;
import net.one97.paytm.passbook.uthlisting.domain.viewmodel.UTHViewModel;
import net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003JE\u0010\u0011\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u000f2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000ej\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J%\u0010%\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010-J\u000f\u00102\u001a\u00020)H\u0016¢\u0006\u0004\b2\u0010+J\u001d\u00105\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u00010\u000603H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000204H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000204H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u000204H\u0016¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u000204H\u0016¢\u0006\u0004\b>\u0010;J\u000f\u0010?\u001a\u000204H\u0016¢\u0006\u0004\b?\u0010;J\u000f\u0010@\u001a\u000204H\u0016¢\u0006\u0004\b@\u0010;J\u000f\u0010A\u001a\u000204H\u0016¢\u0006\u0004\bA\u0010;J\u000f\u0010B\u001a\u000204H\u0016¢\u0006\u0004\bB\u0010;J\u000f\u0010C\u001a\u000204H\u0016¢\u0006\u0004\bC\u0010;J\u000f\u0010D\u001a\u000204H\u0016¢\u0006\u0004\bD\u0010;J\u000f\u0010E\u001a\u000204H\u0016¢\u0006\u0004\bE\u0010;J\u000f\u0010F\u001a\u000204H\u0016¢\u0006\u0004\bF\u0010;J\u000f\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\u0003J\u0017\u0010H\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bH\u0010\u001eJ\u000f\u0010I\u001a\u00020\u0004H\u0016¢\u0006\u0004\bI\u0010\u0003J)\u0010M\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0K03\u0018\u00010JH\u0016¢\u0006\u0004\bM\u0010NJ7\u0010P\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00062 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000ej\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u000f¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u000204H\u0016¢\u0006\u0004\bX\u0010;J\r\u0010Y\u001a\u00020\u0004¢\u0006\u0004\bY\u0010\u0003J\u0011\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010>\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010dR\u001b\u0010j\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001b\u0010o\u001a\u00020k8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010g\u001a\u0004\bm\u0010n¨\u0006r"}, d2 = {"Lnet/one97/paytm/passbook/upipassbook/UpiPassbookFragment;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/UTHBaseFragment;", "<init>", "()V", "", "getUpiInstrument", "", "deeplink", "startFireDeeplink", "(Ljava/lang/String;)V", "handleRequestMoneyAlert", p524r4.HicDZW.KEY_ACC_REF_ID, "setUserDefaultBank", "startFireRequestMoneyDeeplink", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "fetchPulseLabels", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "LMg/JmXmcSi;", TooltipItemAddressModel.TYPE_ITEM, "navigateToUTHDetails", "(LMg/JmXmcSi;)V", "getUpiBanner", "initialiseObservers", "checkUPIBalance", "setupMpin", "Landroid/view/View;", SFConstants.VIEW, "observeData", "(Landroid/view/View;)V", "", "Landroidx/compose/ui/graphics/ANa7XE;", "colorList", "upiColorSetup", "(Ljava/util/List;)V", "setStatusColorForTxn", "toolbarSetup", "(Landroid/view/View;Ljava/util/List;)V", "handleHelpCTAClick", "handleSettingsCTAClick", "", "getToolbarResourceId", "()I", "getTitleUpperSection", "()Ljava/lang/String;", "Landroid/widget/TextView;", "getTitleOfToolbarForStickyHeader", "()Landroid/widget/TextView;", "getToolbarTitleDefault", "getStickyToolbarOffset", "Lkotlin/Pair;", "", "getTitleDataUTHSection", "()Lkotlin/Pair;", "Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "getPassbookSourceScreen", "()Lnet/one97/paytm/passbook/uthlisting/ui/view/MY3jR;", "showTxnTagInListing", "()Z", "isSwipeEnabledInListing", "getGenericUTHState", "isCCupi", "getUTHSearchBarFilterEnabledState", "getUTHSearchBarEnabledState", "getUTHFilterLogoEnabledState", "getUTHSearchLogoEnabledState", "getToNotShowFirstMonthLabelState", "getBackToTopState", "getUTHCacheEnabledState", "getIsUpiCCPassbook", "initialiseInstrumentPassbook", "initialiseViews", "onStart", "Landroidx/lifecycle/ZKBAd;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "LMg/U080F;", "getListForUpperWidget", "()Landroidx/lifecycle/ZKBAd;", "action", "firePulseEvents", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "getListenerFirstWidget", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/MY3jR$MY3jR;", "Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getListenerItemViewHolder", "()Lnet/one97/paytm/passbook/uthlisting/ui/viewholder/NUIvmoc;", "getUthFooterEnabledState", "initCheckBalance", "Lcom/google/gson/JsonObject;", "getParamsUTH", "()Lcom/google/gson/JsonObject;", "tvToolbar", "Landroid/widget/TextView;", "toolbarMenuSettings", "statusColor", "I", Constants.EVENTS_BANK_NAME, "Ljava/lang/String;", "Z", "Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookViewModel;", "viewModel", "Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookSharedViewModel;", "upiViewModel$delegate", "getUpiViewModel", "()Lnet/one97/paytm/passbook/upipassbook/viewmodel/UpiPassbookSharedViewModel;", "upiViewModel", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPassbookFragment extends UTHBaseFragment {
    public static final String EXTRA_BALANCEMAP = "balanceMap";
    public static final String EXTRA_BANK = "bank";
    private String bankName;
    private boolean isCCupi;
    private TextView toolbarMenuSettings;
    private TextView tvToolbar;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private int statusColor = -1;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UpiPassbookViewModel.class), new GU39Hcg(this), new HicDZW(null, this), new JQAVH(this));

    /* JADX INFO: renamed from: upiViewModel$delegate, reason: from kotlin metadata */
    private final Lazy upiViewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(UpiPassbookSharedViewModel.class), new Lx1jI(this), new Bv3FS(null, this), new VVpVRy(this));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void aXYSYCVY(String str, String str2, String accountType, String str3) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            UpiPassbookFragment.this.getUpiViewModel().znIff(new Lg.MY3jR(false, str2, null, null, str, null, 40, null));
            UpiPassbookFragment.this.getUpiViewModel().kHUok5hr(CollectionsKt.arrayListOf("Success"));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void eszJ2B0a(String str, String str2, Integer num) {
            UpiPassbookFragment.this.getUpiViewModel().znIff(new Lg.MY3jR(false, null, str, str2, null, null, 48, null));
            UpiPassbookFragment.this.getUpiViewModel().kHUok5hr(CollectionsKt.arrayListOf("Failure", str2));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestEnd() {
            UpiPassbookFragment.this.getUpiViewModel().znIff(new Lg.MY3jR(false, null, null, null, null, null, 56, null));
        }

        @Override // net.one97.paytm.passbook.passbookupiinteractor.RFQ3AA8
        public void onRequestStart() {
            UpiPassbookFragment.this.getUpiViewModel().znIff(new Lg.MY3jR(true, null, null, null, null, null, 56, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ItX6BnZf.AAnYcst {
        public LNd998w() {
        }

        @Override // net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            UpiPassbookFragment.this.firePulseEvents(action, arrayList);
        }

        @Override // net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst
        public void eLbhX59K() {
            UpiPassbookFragment.this.handleRequestMoneyAlert();
        }

        @Override // net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst
        public void eszJ2B0a(String str) {
            UpiPassbookFragment.this.startFireDeeplink(str);
        }

        @Override // net.one97.paytm.passbook.upipassbook.ItX6BnZf.AAnYcst
        public void oZ7qYn() {
            UpiPassbookFragment.this.initCheckBalance();
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR
        public FragmentActivity rjljd6i() {
            return UpiPassbookFragment.this.getActivity();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.upipassbook.UpiPassbookFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UpiPassbookFragment eszJ2B0a(UpiSinglePspBankAccount bank, HashMap map, boolean z10) {
            Intrinsics.checkNotNullParameter(bank, "bank");
            UpiPassbookFragment upiPassbookFragment = new UpiPassbookFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("bank", bank);
            bundle.putSerializable("balanceMap", map);
            bundle.putSerializable(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, Boolean.valueOf(z10));
            upiPassbookFragment.setArguments(bundle);
            return upiPassbookFragment;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            UpiPassbookFragment.this.firePulseEvents(action, arrayList);
        }

        @Override // net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR
        public void dUI84() {
            UpiPassbookFragment.this.initCheckBalance();
        }

        @Override // net.one97.paytm.passbook.upipassbook.GU39Hcg.MY3jR
        public void osx7Pl0E() {
            String strMdZSo = UpiPassbookFragment.this.getViewModel().mdZSo();
            if (strMdZSo != null) {
                UpiPassbookFragment.this.startFireDeeplink(strMdZSo);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR
        public FragmentActivity rjljd6i() {
            return UpiPassbookFragment.this.getActivity();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public W7Cnq5(Function1 function) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements net.one97.paytm.passbook.upipassbook.N1vNRFSd.AAnYcst {
        public final /* synthetic */ UpiPassbookFragment aXYSYCVY;
        public final /* synthetic */ Lg.RFQ3AA8 eLbhX59K;
        public final /* synthetic */ net.one97.paytm.passbook.upipassbook.N1vNRFSd eszJ2B0a;

        public XbU7b(net.one97.paytm.passbook.upipassbook.N1vNRFSd n1vNRFSd, UpiPassbookFragment upiPassbookFragment, Lg.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = upiPassbookFragment;
            this.eLbhX59K = rfq3aa8;
        }

        @Override // net.one97.paytm.passbook.upipassbook.N1vNRFSd.AAnYcst
        public void aXYSYCVY() {
            this.eszJ2B0a.dismissAllowingStateLoss();
            UpiPassbookViewModel viewModel = this.aXYSYCVY.getViewModel();
            if (viewModel != null) {
                viewModel.znIff(true);
            }
            String derivedAccRefId = this.eLbhX59K.getBank().getDerivedAccRefId();
            if (derivedAccRefId != null) {
                this.aXYSYCVY.setUserDefaultBank(derivedAccRefId);
            }
            UpiPassbookFragment.firePulseEvents$default(this.aXYSYCVY, "default_changed_requestmoney_flow", null, 2, null);
        }

        @Override // net.one97.paytm.passbook.upipassbook.N1vNRFSd.AAnYcst
        public void eszJ2B0a() {
            this.eszJ2B0a.dismissAllowingStateLoss();
            this.aXYSYCVY.startFireRequestMoneyDeeplink();
            UpiPassbookFragment.firePulseEvents$default(this.aXYSYCVY, "proceed_nonprimary_requestmoney", null, 2, null);
        }
    }

    private final void checkUPIBalance(String accRefId) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().ivfTYNl(accRefId, activity, "/upi_passbook", new AAnYcst());
        }
    }

    private final ArrayList<String> fetchPulseLabels(ArrayList<String> labels) {
        String bank;
        ZKBAd zKBAdVZ7b2;
        Pair pair;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Mg.U080F u080f;
        ZKBAd zKBAdPRC4y;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        UpiPassbookViewModel viewModel = getViewModel();
        if (viewModel == null || (zKBAdPRC4y = viewModel.pRC4y()) == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) == null || (bank = upiSinglePspBankAccount.getBank()) == null) {
            bank = "";
        }
        UpiPassbookViewModel viewModel2 = getViewModel();
        Mg.JmXmcSi jmXmcSiELbhX59K = (viewModel2 == null || (zKBAdVZ7b2 = viewModel2.vZ7b2()) == null || (pair = (Pair) zKBAdVZ7b2.getValue()) == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) pair.getSecond()) == null || (u080f = (Mg.U080F) copyOnWriteArrayList.get(0)) == null) ? null : u080f.eLbhX59K();
        Lg.RFQ3AA8 rfq3aa8 = jmXmcSiELbhX59K instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) jmXmcSiELbhX59K : null;
        ArrayList<String> arrayListArrayListOf = CollectionsKt.arrayListOf(bank, rfq3aa8 != null ? Intrinsics.areEqual(rfq3aa8.isPrimary(), Boolean.TRUE) : false ? "primary" : "non-primary");
        if (labels != null) {
            arrayListArrayListOf.addAll(labels);
        }
        return arrayListArrayListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrayList fetchPulseLabels$default(UpiPassbookFragment upiPassbookFragment, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            arrayList = null;
        }
        return upiPassbookFragment.fetchPulseLabels(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void firePulseEvents$default(UpiPassbookFragment upiPassbookFragment, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        upiPassbookFragment.firePulseEvents(str, arrayList);
    }

    private final void getUpiBanner() {
        ZKBAd upiPassbookCTAsBanner;
        FragmentActivity activity = getActivity();
        if (activity == null || (upiPassbookCTAsBanner = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getUpiPassbookCTAsBanner(activity)) == null) {
            return;
        }
        upiPassbookCTAsBanner.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPassbookFragment.getUpiBanner$lambda$22$lambda$21(this.njNibPNp, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiBanner$lambda$22$lambda$21(UpiPassbookFragment upiPassbookFragment, List list) {
        UpiPassbookViewModel viewModel = upiPassbookFragment.getViewModel();
        if (viewModel != null) {
            Intrinsics.checkNotNull(list);
            viewModel.zY0gbzI(list);
        }
        return Unit.INSTANCE;
    }

    private final void getUpiInstrument() {
        String derivedAccRefId;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) getUpiViewModel().pRC4y().getValue();
            if (upiSinglePspBankAccount != null && (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) != null) {
                net.one97.paytm.passbook.AAnYcst.eLbhX59K().zDWsfFRp(activity, derivedAccRefId, "/upi_passbook", new Function1() { // from class: net.one97.paytm.passbook.upipassbook.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UpiPassbookFragment.getUpiInstrument$lambda$6$lambda$4$lambda$3(this.njNibPNp, (GMtmhHQ) obj);
                    }
                });
            }
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().eszJ2B0a(activity, "/upi_passbook", new Function1() { // from class: net.one97.paytm.passbook.upipassbook.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.getUpiInstrument$lambda$6$lambda$5(this.njNibPNp, (GMtmhHQ) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiInstrument$lambda$6$lambda$4$lambda$3(UpiPassbookFragment upiPassbookFragment, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        upiPassbookFragment.getUpiViewModel().i8UtiT(it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUpiInstrument$lambda$6$lambda$5(UpiPassbookFragment upiPassbookFragment, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        upiPassbookFragment.getUpiViewModel().wsnPLH(it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UpiPassbookViewModel getViewModel() {
        return (UpiPassbookViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHelpCTAClick() {
        fireDeeplink(GTMLoader.eszJ2B0a.vZ7b2());
        firePulseEvents$default(this, "help_clicked", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    public final void handleRequestMoneyAlert() {
        ZKBAd zKBAdN40GqHTQ;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        Object obj;
        ZKBAd zKBAdVZ7b2;
        Pair pair;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Mg.U080F u080f;
        UpiPassbookSharedViewModel upiViewModel = getUpiViewModel();
        if (upiViewModel != null && (zKBAdN40GqHTQ = upiViewModel.n40GqHTQ()) != null && (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdN40GqHTQ.getValue()) != null) {
            UpiPassbookViewModel viewModel = getViewModel();
            Mg.JmXmcSi jmXmcSiELbhX59K = (viewModel == null || (zKBAdVZ7b2 = viewModel.vZ7b2()) == null || (pair = (Pair) zKBAdVZ7b2.getValue()) == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) pair.getSecond()) == null || (u080f = (Mg.U080F) copyOnWriteArrayList.get(0)) == null) ? null : u080f.eLbhX59K();
            Lg.RFQ3AA8 rfq3aa8 = jmXmcSiELbhX59K instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) jmXmcSiELbhX59K : null;
            if (rfq3aa8 == null) {
                startFireRequestMoneyDeeplink();
                obj = Unit.INSTANCE;
            } else {
                if (Intrinsics.areEqual(rfq3aa8.isPrimary(), Boolean.FALSE)) {
                    net.one97.paytm.passbook.upipassbook.N1vNRFSd n1vNRFSdEszJ2B0a = net.one97.paytm.passbook.upipassbook.N1vNRFSd.INSTANCE.eszJ2B0a(upiSinglePspBankAccount, rfq3aa8.getBank());
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    n1vNRFSdEszJ2B0a.show(childFragmentManager, UpiPassbookFragment.class.getName());
                    n1vNRFSdEszJ2B0a.zQo6G(new XbU7b(n1vNRFSdEszJ2B0a, this, rfq3aa8));
                    obj = n1vNRFSdEszJ2B0a;
                } else {
                    startFireRequestMoneyDeeplink();
                    obj = Unit.INSTANCE;
                }
                if (obj == null) {
                    startFireRequestMoneyDeeplink();
                    obj = Unit.INSTANCE;
                }
            }
            if (obj != null) {
                return;
            }
        }
        startFireRequestMoneyDeeplink();
        Unit unit = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSettingsCTAClick() {
        fireDeeplink(GTMLoader.eszJ2B0a.bbHLTg0());
        firePulseEvents$default(this, GAConstants.SETTING_CLICKED, null, 2, null);
    }

    private final void initialiseObservers() {
        ZKBAd zKBAdVY04b;
        ZKBAd zKBAdMdZSo;
        ZKBAd zKBAdP5ixf7A;
        ZKBAd zKBAdUeK9oLv;
        ZKBAd zKBAdVZ7b2;
        ZKBAd zKBAdHk3cm;
        ZKBAd zKBAdVY04b2;
        UpiPassbookViewModel viewModel = getViewModel();
        if (viewModel != null && (zKBAdVY04b2 = viewModel.vY04b()) != null) {
            zKBAdVY04b2.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$23(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel = getUpiViewModel();
        if (upiViewModel != null && (zKBAdHk3cm = upiViewModel.hk3cm()) != null) {
            zKBAdHk3cm.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.VI3TfJlk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$24(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel2 = getUpiViewModel();
        if (upiViewModel2 != null && (zKBAdVZ7b2 = upiViewModel2.vZ7b2()) != null) {
            zKBAdVZ7b2.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.Gyx10a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$25(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel3 = getUpiViewModel();
        if (upiViewModel3 != null && (zKBAdUeK9oLv = upiViewModel3.ueK9oLv()) != null) {
            zKBAdUeK9oLv.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.NUIvmoc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$27(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel4 = getUpiViewModel();
        if (upiViewModel4 != null && (zKBAdP5ixf7A = upiViewModel4.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.O5Z56VT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$29(this.njNibPNp, (Boolean) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel5 = getUpiViewModel();
        if (upiViewModel5 != null && (zKBAdMdZSo = upiViewModel5.mdZSo()) != null) {
            zKBAdMdZSo.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.initialiseObservers$lambda$31(this.njNibPNp, (HashMap) obj);
                }
            }));
        }
        UpiPassbookSharedViewModel upiViewModel6 = getUpiViewModel();
        if (upiViewModel6 == null || (zKBAdVY04b = upiViewModel6.vY04b()) == null) {
            return;
        }
        zKBAdVY04b.observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPassbookFragment.initialiseObservers$lambda$32(this.njNibPNp, (ArrayList) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$23(UpiPassbookFragment upiPassbookFragment, Boolean bool) {
        if (bool.booleanValue()) {
            upiPassbookFragment.setupMpin();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$24(UpiPassbookFragment upiPassbookFragment, Boolean bool) {
        if (bool.booleanValue()) {
            upiPassbookFragment.showLoaderView();
        } else {
            upiPassbookFragment.hideLoaderView();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$25(UpiPassbookFragment upiPassbookFragment, Boolean bool) {
        UpiPassbookViewModel viewModel = upiPassbookFragment.getViewModel();
        if (viewModel != null) {
            viewModel.hk3cm(bool);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$27(final UpiPassbookFragment upiPassbookFragment, Boolean bool) {
        ZKBAd zKBAdI8UtiT;
        if (bool != null) {
            UpiPassbookViewModel viewModel = upiPassbookFragment.getViewModel();
            if ((viewModel == null || (zKBAdI8UtiT = viewModel.i8UtiT()) == null) ? false : Intrinsics.areEqual(zKBAdI8UtiT.getValue(), Boolean.TRUE)) {
                UpiPassbookViewModel viewModel2 = upiPassbookFragment.getViewModel();
                if (viewModel2 != null) {
                    viewModel2.znIff(false);
                }
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.upipassbook.Jg4Z0Io9
                    @Override // java.lang.Runnable
                    public final void run() {
                        UpiPassbookFragment.initialiseObservers$lambda$27$lambda$26(this.njNibPNp);
                    }
                }, 500L);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialiseObservers$lambda$27$lambda$26(UpiPassbookFragment upiPassbookFragment) {
        if (upiPassbookFragment.isAdded()) {
            upiPassbookFragment.startFireRequestMoneyDeeplink();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$29(UpiPassbookFragment upiPassbookFragment, Boolean bool) {
        FragmentActivity activity = upiPassbookFragment.getActivity();
        if (activity != null && bool.booleanValue()) {
            activity.setResult(-1);
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$31(UpiPassbookFragment upiPassbookFragment, HashMap map) {
        UpiPassbookViewModel viewModel;
        ZKBAd zKBAdPRC4y;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        if (map != null) {
            UpiPassbookViewModel viewModel2 = upiPassbookFragment.getViewModel();
            Lg.MY3jR mY3jR = (Lg.MY3jR) map.get((viewModel2 == null || (zKBAdPRC4y = viewModel2.pRC4y()) == null || (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) == null) ? null : upiSinglePspBankAccount.getDerivedAccRefId());
            if (mY3jR != null && (viewModel = upiPassbookFragment.getViewModel()) != null) {
                viewModel.kHUok5hr(mY3jR);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialiseObservers$lambda$32(UpiPassbookFragment upiPassbookFragment, ArrayList arrayList) {
        upiPassbookFragment.firePulseEvents(SDKConstants.GA_CHECK_BALANCE_ACTION, arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToUTHDetails(Mg.JmXmcSi item) {
        ZKBAd zKBAdXINpNt2d;
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel;
        FragmentActivity activity = getActivity();
        if (activity == null || !net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(activity2);
                return;
            }
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) TransactionDetailsV2Activity.class);
        intent.addFlags(67108864);
        PaymentHistoryTransactionItems paymentHistoryTransactionItems = item instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) item : null;
        UTHViewModel uthViewModel = getUthViewModel();
        if (uthViewModel != null && (zKBAdXINpNt2d = uthViewModel.xINpNt2d()) != null && (uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) zKBAdXINpNt2d.getValue()) != null) {
            new Gson().toJson(uthSearchFilterMetaDataModel);
        }
        if (paymentHistoryTransactionItems != null) {
            intent.putExtra("txnId", paymentHistoryTransactionItems.getTxnId());
            Long txnDate = paymentHistoryTransactionItems.getTxnDate();
            if (txnDate != null) {
                intent.putExtra("txnDate", txnDate.longValue());
            }
            intent.putExtra(CJRConstants.EXTRA_STREAM_SOURCE, paymentHistoryTransactionItems.getStreamSource());
            intent.putExtra("passbookType", p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK);
            intent.putExtra("openSource", p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK);
            intent.putExtra(CJRConstants.PASS_DATE_TIME_LABEL_KEY, paymentHistoryTransactionItems.getTxnDate());
            intent.putExtra(CJRConstants.PASS_IS_CACHE_CHECK_DETAIL_KEY, getUTHCacheEnabledState());
        }
        startActivity(intent);
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, "upi_detail_screen_opened", fetchPulseLabels(new ArrayList<>()), null, "/upi_passbook/upi_details", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    private final void observeData(final View view) {
        getViewModel().n40GqHTQ().observe(this, new W7Cnq5(new Function1() { // from class: net.one97.paytm.passbook.upipassbook.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiPassbookFragment.observeData$lambda$39(this.njNibPNp, view, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$39(UpiPassbookFragment upiPassbookFragment, View view, List list) {
        if (list != null) {
            upiPassbookFragment.upiColorSetup(list);
            upiPassbookFragment.setStatusColorForTxn();
            upiPassbookFragment.toolbarSetup(view, list);
        }
        return Unit.INSTANCE;
    }

    private final void setStatusColorForTxn() {
        setCustomStatusBarColor(this.statusColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUserDefaultBank(String accRefId) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getUpiViewModel().bbHLTg0(true);
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().dUI84(activity, accRefId, "/upi_passbook", new Function1() { // from class: net.one97.paytm.passbook.upipassbook.XR9Xco
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpiPassbookFragment.setUserDefaultBank$lambda$14$lambda$13(this.njNibPNp, (GMtmhHQ) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUserDefaultBank$lambda$14$lambda$13(UpiPassbookFragment upiPassbookFragment, GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        upiPassbookFragment.getUpiViewModel().bbHLTg0(false);
        if (it2 instanceof GMtmhHQ.AAnYcst) {
            upiPassbookFragment.getUpiViewModel().q621agW(true);
            upiPassbookFragment.getUpiViewModel().mO2eijT(true);
        } else {
            upiPassbookFragment.getUpiViewModel().mO2eijT(false);
        }
        return Unit.INSTANCE;
    }

    private final void setupMpin() {
        String derivedAccRefId;
        FragmentActivity activity;
        UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) getViewModel().pRC4y().getValue();
        if (upiSinglePspBankAccount != null && (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) != null && (activity = getActivity()) != null) {
            net.one97.paytm.passbook.AAnYcst.eLbhX59K().osx7Pl0E(derivedAccRefId, activity, "/upi_passbook");
        }
        UpiPassbookViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.wsnPLH(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startFireDeeplink(String deeplink) {
        if (deeplink != null) {
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(deeplink, getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startFireRequestMoneyDeeplink() {
        startFireDeeplink(GTMLoader.eszJ2B0a.zY0gbzI());
    }

    private final void toolbarSetup(View view, List<ANa7XE> colorList) {
        TextView textView;
        ImageView imageView;
        View viewFindViewById = view.findViewById(net.one97.paytm.passbook.U080F.pb_toolbar);
        if (GTMLoader.eszJ2B0a.mVyDwN()) {
            TextView textView2 = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.menu_settings) : null;
            this.toolbarMenuSettings = textView2;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        if (viewFindViewById != null && (imageView = (ImageView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.back_btn)) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpiPassbookFragment.toolbarSetup$lambda$40(this.njNibPNp, view2);
                }
            });
        }
        if (viewFindViewById != null && (textView = (TextView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.menu_help)) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.handleHelpCTAClick();
                }
            });
        }
        TextView textView3 = this.toolbarMenuSettings;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.upipassbook.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.handleSettingsCTAClick();
                }
            });
        }
        if (colorList.size() > 1) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{IvVqPzQ.qLLw0g(colorList.get(1).sMxPLer()), IvVqPzQ.qLLw0g(colorList.get(1).sMxPLer())});
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(gradientDrawable);
            }
        }
        this.tvToolbar = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(net.one97.paytm.passbook.U080F.toolbar_title) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toolbarSetup$lambda$40(UpiPassbookFragment upiPassbookFragment, View view) {
        EY5bX onBackPressedDispatcher;
        FragmentActivity activity = upiPassbookFragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.q1ORKN();
    }

    private final void upiColorSetup(List<ANa7XE> colorList) {
        if (colorList.size() > 1) {
            int iQLLw0g = IvVqPzQ.qLLw0g(colorList.get(1).sMxPLer());
            this.statusColor = iQLLw0g;
            if (iQLLw0g == -1) {
                FragmentActivity activity = getActivity();
                this.statusColor = activity != null ? UvR31Td.dUI84(activity, net.one97.paytm.passbook.Bv3FS.surface1) : -1;
            }
        }
    }

    public final void firePulseEvents(String action, ArrayList<String> labels) {
        Intrinsics.checkNotNullParameter(action, "action");
        CuakH3s9.eszJ2B0a.eszJ2B0a(getActivity(), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, action, fetchPulseLabels(labels), null, "/upi_passbook", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getBackToTopState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getGenericUTHState() {
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getIsUpiCCPassbook() {
        return getViewModel().getIsCCPassbook();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public ZKBAd getListForUpperWidget() {
        UpiPassbookViewModel viewModel = getViewModel();
        if (viewModel != null) {
            return viewModel.vZ7b2();
        }
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR getListenerFirstWidget() {
        return getViewModel().getIsCCPassbook() ? new RFQ3AA8() : new LNd998w();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc getListenerItemViewHolder() {
        return new N1vNRFSd();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public JsonObject getParamsUTH() {
        ZKBAd zKBAdPRC4y;
        UpiSinglePspBankAccount upiSinglePspBankAccount;
        boolean z10;
        UpiPassbookViewModel viewModel = getViewModel();
        if (viewModel != null && (zKBAdPRC4y = viewModel.pRC4y()) != null && (upiSinglePspBankAccount = (UpiSinglePspBankAccount) zKBAdPRC4y.getValue()) != null) {
            try {
                p477pi.GU39Hcg gU39Hcg = p477pi.GU39Hcg.eszJ2B0a;
                UpiPassbookViewModel viewModel2 = getViewModel();
                if (viewModel2 != null) {
                    z10 = true;
                    if (!viewModel2.getIsCCPassbook()) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return p477pi.GU39Hcg.aXYSYCVY(gU39Hcg, CollectionsKt.listOf(gU39Hcg.rjljd6i(upiSinglePspBankAccount, z10)), false, 2, null);
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public net.one97.paytm.passbook.uthlisting.ui.view.MY3jR getPassbookSourceScreen() {
        return net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.UPI_PASSBOOK;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public int getStickyToolbarOffset() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return p497q7.Lx1jI.mTWLV(36.0f, activity);
        }
        return 0;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public Pair<Boolean, String> getTitleDataUTHSection() {
        return new Pair<>(Boolean.FALSE, null);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: getTitleOfToolbarForStickyHeader, reason: from getter */
    public TextView getTvToolbar() {
        return this.tvToolbar;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: getTitleUpperSection, reason: from getter */
    public String getBankName() {
        return this.bankName;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getToNotShowFirstMonthLabelState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public int getToolbarResourceId() {
        return net.one97.paytm.passbook.VI3TfJlk.layout_toolbar_upi_passbook;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public String getToolbarTitleDefault() {
        return null;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHCacheEnabledState() {
        return GTMLoader.eszJ2B0a.p9kPGd();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHFilterLogoEnabledState() {
        return false;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchBarEnabledState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchBarFilterEnabledState() {
        return true;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUTHSearchLogoEnabledState() {
        return false;
    }

    public final UpiPassbookSharedViewModel getUpiViewModel() {
        return (UpiPassbookSharedViewModel) this.upiViewModel.getValue();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean getUthFooterEnabledState() {
        return getViewModel().pYrsb();
    }

    public final void initCheckBalance() {
        UpiSinglePspBankAccount bank;
        ZKBAd zKBAdVZ7b2;
        Pair pair;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Mg.U080F u080f;
        UpiPassbookViewModel viewModel = getViewModel();
        Mg.JmXmcSi jmXmcSiELbhX59K = (viewModel == null || (zKBAdVZ7b2 = viewModel.vZ7b2()) == null || (pair = (Pair) zKBAdVZ7b2.getValue()) == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) pair.getSecond()) == null || (u080f = (Mg.U080F) copyOnWriteArrayList.get(0)) == null) ? null : u080f.eLbhX59K();
        Lg.RFQ3AA8 rfq3aa8 = jmXmcSiELbhX59K instanceof Lg.RFQ3AA8 ? (Lg.RFQ3AA8) jmXmcSiELbhX59K : null;
        if (rfq3aa8 == null || (bank = rfq3aa8.getBank()) == null) {
            return;
        }
        UpiBankPspDetail pspLinkedAccount = bank.getPspLinkedAccount();
        if (pspLinkedAccount != null && (!pspLinkedAccount.isMpinSet())) {
            setupMpin();
            return;
        }
        String derivedAccRefId = bank.getDerivedAccRefId();
        if (derivedAccRefId != null) {
            checkUPIBalance(derivedAccRefId);
        }
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void initialiseInstrumentPassbook() {
        String ifsc;
        String maskedAccountNumber;
        Bundle arguments = getArguments();
        String strTakeLast = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("bank") : null;
        UpiSinglePspBankAccount upiSinglePspBankAccount = serializable instanceof UpiSinglePspBankAccount ? (UpiSinglePspBankAccount) serializable : null;
        Bundle arguments2 = getArguments();
        this.isCCupi = arguments2 != null ? arguments2.getBoolean(UpiPassbookActivity.EXTRA_IS_CC_UPI_PASSBOOK, false) : false;
        getViewModel().bbHLTg0(this.isCCupi);
        UpiPassbookViewModel viewModel = getViewModel();
        if (upiSinglePspBankAccount == null || (ifsc = upiSinglePspBankAccount.getIfsc()) == null) {
            ifsc = "";
        }
        viewModel.ueK9oLv(ifsc);
        getViewModel().t6NhO2(upiSinglePspBankAccount);
        this.bankName = upiSinglePspBankAccount != null ? upiSinglePspBankAccount.getBank() : null;
        getUpiViewModel().pYrsb(upiSinglePspBankAccount);
        UpiPassbookSharedViewModel upiViewModel = getUpiViewModel();
        if (upiSinglePspBankAccount != null) {
            if (getViewModel().getIsCCPassbook()) {
                maskedAccountNumber = upiSinglePspBankAccount.getMaskedAccountNumber();
            } else {
                String maskedAccountNumber2 = upiSinglePspBankAccount.getMaskedAccountNumber();
                strTakeLast = maskedAccountNumber2 != null ? StringsKt.takeLast(maskedAccountNumber2, 4) : null;
                maskedAccountNumber = strTakeLast + "_" + upiSinglePspBankAccount.getIfsc();
            }
            strTakeLast = maskedAccountNumber;
        }
        upiViewModel.t6NhO2(strTakeLast);
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public void initialiseViews(View view) {
        UpiPassbookSharedViewModel upiViewModel;
        UpiPassbookViewModel viewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(net.one97.paytm.passbook.U080F.app_bar_layout);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) view.findViewById(net.one97.paytm.passbook.U080F.collapsing_toolbar);
        collapsingToolbarLayout.setTitleEnabled(false);
        collapsingToolbarLayout.setTitle("");
        ViewGroup.LayoutParams layoutParams = collapsingToolbarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        layoutParams2.dUI84(0);
        collapsingToolbarLayout.setLayoutParams(layoutParams2);
        appBarLayout.setExpanded(false, false);
        ViewGroup.LayoutParams layoutParams3 = appBarLayout.getLayoutParams();
        layoutParams3.height = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.abc_action_bar_default_height_material);
        appBarLayout.setLayoutParams(layoutParams3);
        observeData(view);
        if (getUTHCacheEnabledState()) {
            getUthViewModel().xDFeab8G();
        }
        initialiseObservers();
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (gTMLoader.um2Aw() && (viewModel = getViewModel()) != null) {
            viewModel.mO2eijT(gTMLoader.t6NhO2());
        }
        try {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("balanceMap") : null;
            HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
            if (map != null && (upiViewModel = getUpiViewModel()) != null) {
                upiViewModel.hdY4U1I(map);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        getUpiBanner();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    /* JADX INFO: renamed from: isCCupi, reason: from getter */
    public boolean getIsCCupi() {
        return this.isCCupi;
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean isSwipeEnabledInListing() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getUpiInstrument();
    }

    @Override // net.one97.paytm.passbook.uthlisting.ui.view.UTHBaseFragment
    public boolean showTxnTagInListing() {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void aXYSYCVY(String action, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(action, "action");
            UTHBaseFragment.sendPulseEvent$default(UpiPassbookFragment.this, action, arrayList, null, 4, null);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void dUI84(String tag, int i10, long j10) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(tag, "tag");
            FragmentActivity activity = UpiPassbookFragment.this.getActivity();
            if (activity != null) {
                UpiPassbookFragment upiPassbookFragment = UpiPassbookFragment.this;
                net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
                if (!rNKsLmd.rtsRj(activity) || tag.length() <= 0) {
                    return;
                }
                upiPassbookFragment.sendPulseEvent("tag_clicked", CollectionsKt.arrayListOf(tag, String.valueOf(upiPassbookFragment.getIsOldTransScroll())), p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK);
                rNKsLmd.pjLCAo(tag, j10, p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, activity);
            }
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eLbhX59K(String str, String str2) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.osx7Pl0E(this, str, str2);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void eszJ2B0a(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.eszJ2B0a(this, i10, paymentHistoryTransactionItems, arrayList);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public FragmentActivity getContainerActivity() {
            return UpiPassbookFragment.this.getActivity();
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void ivfTYNl(PaymentHistoryTransactionItems item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            UpiPassbookFragment.this.navigateToUTHDetails(item);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void oZ7qYn(Mg.U080F item, int i10, Function0 dragToHide) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dragToHide, "dragToHide");
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public List rjljd6i() {
            return net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.zDWsfFRp(this);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public String zDWsfFRp() {
            return net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc.MY3jR.eLbhX59K(this);
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc
        public void osx7Pl0E(Mg.U080F u080f) {
        }
    }
}
