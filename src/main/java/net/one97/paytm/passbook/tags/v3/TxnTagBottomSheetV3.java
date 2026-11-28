package net.one97.paytm.passbook.tags.v3;

import Mh.Response;
import Mh.TagDetails;
import Mh.Tags;
import Mh.TransactionGetTagResponse;
import Mh.TransactionSaveTagRequest;
import Mh.TransactionSaveTagResponse;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.SFMiYa;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.VaiTyLF;
import androidx.lifecycle.YcaGN;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.paytm.network.model.NetworkCustomError;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.tags.v3.domain.AddOrEditTagViewModel;
import net.one97.paytm.passbook.tags.v3.domain.RkdvoZ;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001XB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u001d\u0010\u0014\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u001f\u0010\u001a\u001a\u00020\n2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010$\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010*\u001a\u0004\u0018\u00010)*\u00020&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010\u0004J\u0019\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J+\u0010=\u001a\u00020<2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020<2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010\u0004J\u0017\u0010E\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bE\u0010FR$\u0010I\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lnet/one97/paytm/passbook/tags/v3/TxnTagBottomSheetV3;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "LPh/MY3jR;", "<init>", "()V", "LMh/XbU7b;", "transactionTagResponse", "Lnet/one97/paytm/passbook/tags/v3/N1vNRFSd;", "createStateFromTagResponse", "(LMh/XbU7b;)Lnet/one97/paytm/passbook/tags/v3/N1vNRFSd;", "", "observeViewModel", "Lnet/one97/paytm/passbook/tags/v3/domain/RkdvoZ;", "uiEvent", "handleUiEvent", "(Lnet/one97/paytm/passbook/tags/v3/domain/RkdvoZ;)V", "dismissSafely", "showNoInternetDialog", "LOh/RFQ3AA8;", "viewState", "handleFetchState", "(LOh/RFQ3AA8;)V", "fetchTags", "Lth/AAnYcst;", "LMh/GU39Hcg;", "result", "handleSetSaveTagState", "(Lth/AAnYcst;)V", "", "action", "label4", "label5", "screenName", "", "labelsNeeded", "includeTagList", "sendPulse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "LMh/RFQ3AA8;", "Lnet/one97/paytm/passbook/tags/v3/RFQ3AA8;", "tagLabel", "Lnet/one97/paytm/passbook/tags/v3/AAnYcst;", "toTagData", "(LMh/RFQ3AA8;Lnet/one97/paytm/passbook/tags/v3/RFQ3AA8;)Lnet/one97/paytm/passbook/tags/v3/AAnYcst;", "", "getTheme", "()I", "onStart", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "backClick", "pressRetry", "response", "applyTagResponse", "(LMh/XbU7b;)V", "Lkotlin/Function1;", "LOh/MY3jR;", "callBackTagHandler", "Lkotlin/jvm/functions/Function1;", "LMh/XbU7b;", "Lnet/one97/paytm/passbook/tags/v3/domain/AddOrEditTagViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lnet/one97/paytm/passbook/tags/v3/domain/AddOrEditTagViewModel;", "viewModel", "", "heightFactor$delegate", "getHeightFactor", "()F", "heightFactor", "Companion", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@AndroidEntryPoint
public final class TxnTagBottomSheetV3 extends Hilt_TxnTagBottomSheetV3 implements Ph.MY3jR {
    public static final String CATEGORY_ID = "categoryId";
    public static final String EVENT_CATEGORY = "eventCategory";
    public static final String MERCHANT_NAME = "merchantName";
    public static final String OPEN_TAG_DEEPLINK = "tagTriggeredFromDeeplink";
    public static final String SCREEN_SOURCE = "screenSource";
    public static final String STREAM_SOURCE = "streamSource";
    public static final String TAG = "TransactionTagBottomSheetV3";
    public static final String TAG_ACTION = "tagAction";
    public static final String TAG_INPUT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String TRANSACTION_DATE = "transactionDate";
    public static final String TRANSACTION_ID = "transactionId";
    public static final String TRANSACTION_TYPE = "transactionType";
    public static final String VERTICAL = "vertical";
    private Function1<? super Oh.MY3jR, Unit> callBackTagHandler;

    /* JADX INFO: renamed from: heightFactor$delegate, reason: from kotlin metadata */
    private final Lazy heightFactor;
    private TransactionGetTagResponse transactionTagResponse;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p597th.XbU7b.values().length];
            try {
                iArr[p597th.XbU7b.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p597th.XbU7b.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
                return mY3jR;
            }
            VaiTyLF vaiTyLFELbhX59K = BgOcqi.eLbhX59K(this.$owner$delegate);
            SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof SFMiYa ? (SFMiYa) vaiTyLFELbhX59K : null;
            return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Fragment fragment, Lazy lazy) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final KpPYc30.RFQ3AA8 invoke() {
            KpPYc30.RFQ3AA8 defaultViewModelProviderFactory;
            VaiTyLF vaiTyLFELbhX59K = BgOcqi.eLbhX59K(this.$owner$delegate);
            SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof SFMiYa ? (SFMiYa) vaiTyLFELbhX59K : null;
            return (sFMiYa == null || (defaultViewModelProviderFactory = sFMiYa.getDefaultViewModelProviderFactory()) == null) ? this.$this_viewModels.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ TxnTagBottomSheetV3 njNibPNp;

            public MY3jR(TxnTagBottomSheetV3 txnTagBottomSheetV3) {
                this.njNibPNp = txnTagBottomSheetV3;
            }

            public static final Unit eLbhX59K(TxnTagBottomSheetV3 txnTagBottomSheetV3, RkdvoZ uiEvent) {
                Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
                txnTagBottomSheetV3.handleUiEvent(uiEvent);
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-503472388, i10, -1, "net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3.onViewCreated.<anonymous>.<anonymous> (TxnTagBottomSheetV3.kt:224)");
                }
                float heightFactor = this.njNibPNp.getHeightFactor();
                AddOrEditTagViewModel viewModel = this.njNibPNp.getViewModel();
                sFMiYa.rJCQt16(-2063054026);
                boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
                final TxnTagBottomSheetV3 txnTagBottomSheetV3 = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TxnTagBottomSheetV3.LNd998w.MY3jR.eLbhX59K(txnTagBottomSheetV3, (RkdvoZ) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.tags.v3.composables.N1vNRFSd.ivfTYNl(heightFactor, viewModel, null, (Function1) objSgXstV, sFMiYa, 0, 4);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public LNd998w() {
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-327200896, i10, -1, "net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3.onViewCreated.<anonymous> (TxnTagBottomSheetV3.kt:223)");
            }
            net.one97.paytm.passbook.base.N1vNRFSd.aXYSYCVY(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-503472388, true, new MY3jR(TxnTagBottomSheetV3.this), sFMiYa, 54), sFMiYa, 6);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager, String transactionId, String streamSource, Long l10, String categoryId, String tagAction, String screenSource, String vertical, String eventCategory, String txnType, boolean z10, String str, Function1 callback) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(transactionId, "transactionId");
            Intrinsics.checkNotNullParameter(streamSource, "streamSource");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(tagAction, "tagAction");
            Intrinsics.checkNotNullParameter(screenSource, "screenSource");
            Intrinsics.checkNotNullParameter(vertical, "vertical");
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(txnType, "txnType");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Bundle bundle = new Bundle();
            bundle.putString(TxnTagBottomSheetV3.SCREEN_SOURCE, screenSource);
            bundle.putString("vertical", vertical);
            bundle.putString(TxnTagBottomSheetV3.EVENT_CATEGORY, eventCategory);
            bundle.putString("transactionId", transactionId);
            bundle.putString("categoryId", categoryId);
            bundle.putString(TxnTagBottomSheetV3.STREAM_SOURCE, streamSource);
            bundle.putString(TxnTagBottomSheetV3.TRANSACTION_DATE, net.one97.paytm.passbook.utility.JQAVH.rtsRj.cD2sVQK(l10 != null ? l10.longValue() : 0L, "yyyy-MM-dd HH:mm:ss"));
            bundle.putString(TxnTagBottomSheetV3.TRANSACTION_TYPE, txnType);
            bundle.putBoolean(TxnTagBottomSheetV3.OPEN_TAG_DEEPLINK, z10);
            bundle.putString(TxnTagBottomSheetV3.TAG_ACTION, tagAction);
            bundle.putString("merchantName", str);
            TxnTagBottomSheetV3 txnTagBottomSheetV3 = new TxnTagBottomSheetV3();
            txnTagBottomSheetV3.setArguments(bundle);
            txnTagBottomSheetV3.callBackTagHandler = callback;
            txnTagBottomSheetV3.show(fragmentManager, TxnTagBottomSheetV3.TAG);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ TxnTagBottomSheetV3 this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1767MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ TxnTagBottomSheetV3 njNibPNp;

                public C1767MY3jR(TxnTagBottomSheetV3 txnTagBottomSheetV3) {
                    this.njNibPNp = txnTagBottomSheetV3;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(RkdvoZ rkdvoZ, Continuation continuation) {
                    if (rkdvoZ != null) {
                        this.njNibPNp.handleUiEvent(rkdvoZ);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(TxnTagBottomSheetV3 txnTagBottomSheetV3, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = txnTagBottomSheetV3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J qq2TyU2JCS1hSU = this.this$0.getViewModel().getTagUiEvent();
                    C1767MY3jR c1767MY3jR = new C1767MY3jR(this.this$0);
                    this.label = 1;
                    if (qq2TyU2JCS1hSU.collect(c1767MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TxnTagBottomSheetV3.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                TxnTagBottomSheetV3 txnTagBottomSheetV3 = TxnTagBottomSheetV3.this;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(txnTagBottomSheetV3, null);
                this.label = 1;
                if (YcaGN.aXYSYCVY(txnTagBottomSheetV3, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VaiTyLF invoke() {
            return (VaiTyLF) this.$ownerProducer.invoke();
        }
    }

    public TxnTagBottomSheetV3() {
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new XbU7b(new N1vNRFSd(this)));
        this.viewModel = BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(AddOrEditTagViewModel.class), new W7Cnq5(lazy), new GU39Hcg(null, lazy), new HicDZW(this, lazy));
        this.heightFactor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.tags.v3.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(TxnTagBottomSheetV3.heightFactor_delegate$lambda$0());
            }
        });
    }

    private final net.one97.paytm.passbook.tags.v3.N1vNRFSd createStateFromTagResponse(TransactionGetTagResponse transactionTagResponse) {
        Response response;
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst;
        if (transactionTagResponse == null || (response = transactionTagResponse.getResponse()) == null) {
            return new net.one97.paytm.passbook.tags.v3.N1vNRFSd(null, null, false, null, null, null, false, null, null, false, false, null, false, false, false, null, false, null, null, null, false, false, false, false, false, null, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -1, 63, null);
        }
        Integer minTagLength = response.getMinTagLength();
        int iIntValue = minTagLength != null ? minTagLength.intValue() : 3;
        Integer maxTagLength = response.getMaxTagLength();
        int iIntValue2 = maxTagLength != null ? maxTagLength.intValue() : 30;
        Tags tags = response.getTags();
        List<TagDetails> txnTags = tags != null ? tags.getTxnTags() : null;
        if (txnTags == null) {
            txnTags = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (TagDetails tagDetails : txnTags) {
            String tag = tagDetails.getTag();
            if (tag == null || tag.length() == 0) {
                aAnYcst = null;
            } else {
                String tag2 = tagDetails.getTag();
                String count = tagDetails.getCount();
                String str = count == null ? "" : count;
                String tagType = tagDetails.getTagType();
                aAnYcst = new net.one97.paytm.passbook.tags.v3.AAnYcst(tag2, true, str, tagType == null ? "" : tagType, net.one97.paytm.passbook.tags.v3.RFQ3AA8.SUGGESTED);
            }
            if (aAnYcst != null) {
                arrayList.add(aAnYcst);
            }
        }
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst2 = (net.one97.paytm.passbook.tags.v3.AAnYcst) CollectionsKt.firstOrNull((List) arrayList);
        Tags tags2 = response.getTags();
        List<TagDetails> suggestedTags = tags2 != null ? tags2.getSuggestedTags() : null;
        if (suggestedTags == null) {
            suggestedTags = CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = suggestedTags.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.passbook.tags.v3.AAnYcst tagData = toTagData((TagDetails) it2.next(), net.one97.paytm.passbook.tags.v3.RFQ3AA8.SUGGESTED);
            if (tagData != null) {
                arrayList2.add(tagData);
            }
        }
        Tags tags3 = response.getTags();
        List<TagDetails> searchSupportedTags = tags3 != null ? tags3.getSearchSupportedTags() : null;
        if (searchSupportedTags == null) {
            searchSupportedTags = CollectionsKt.emptyList();
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = searchSupportedTags.iterator();
        while (it3.hasNext()) {
            net.one97.paytm.passbook.tags.v3.AAnYcst tagData2 = toTagData((TagDetails) it3.next(), net.one97.paytm.passbook.tags.v3.RFQ3AA8.SEARCHED);
            if (tagData2 != null) {
                arrayList3.add(tagData2);
            }
        }
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2), (Iterable) arrayList3);
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listPlus) {
            String lowerCase = ((net.one97.paytm.passbook.tags.v3.AAnYcst) obj).zDWsfFRp().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (hashSet.add(lowerCase)) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (createStateFromTagResponse$lambda$9$isSystemTagType((net.one97.paytm.passbook.tags.v3.AAnYcst) obj2)) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (!createStateFromTagResponse$lambda$9$isSystemTagType((net.one97.paytm.passbook.tags.v3.AAnYcst) obj3)) {
                arrayList6.add(obj3);
            }
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("merchantName") : null;
        net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a2 = mY3jR.eszJ2B0a(arrayList5);
        net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a3 = mY3jR.eszJ2B0a(arrayList6);
        List listEszJ2B0a = Sh.MY3jR.eszJ2B0a(GTMLoader.eszJ2B0a.nyeBEo());
        net.one97.paytm.passbook.tags.v3.LNd998w lNd998w = new net.one97.paytm.passbook.tags.v3.LNd998w(1, iIntValue, iIntValue2);
        Integer autoTaggingEnabled = response.getAutoTaggingEnabled();
        return new net.one97.paytm.passbook.tags.v3.N1vNRFSd(aAnYcst2, string, false, aAnYcstEszJ2B0a, aAnYcstEszJ2B0a2, aAnYcstEszJ2B0a3, false, null, null, false, false, lNd998w, false, autoTaggingEnabled != null && autoTaggingEnabled.intValue() == 1, false, null, false, null, null, null, false, false, false, false, false, listEszJ2B0a, false, 0, 0, null, null, 0, 0, false, false, false, false, false, -33564732, 63, null);
    }

    private static final boolean createStateFromTagResponse$lambda$9$isSystemTagType(net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
        return StringsKt.equals(StringsKt.trim((CharSequence) aAnYcst.osx7Pl0E()).toString(), "SYSTEM_TAG", true);
    }

    private final void dismissSafely() {
        if (isAdded()) {
            if (getParentFragmentManager().ixFdeR() || getLifecycle().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
                dismissAllowingStateLoss();
            } else {
                dismiss();
            }
        }
    }

    private final void fetchTags() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("transactionId");
            String string2 = arguments.getString("categoryId");
            if (string2 == null) {
                string2 = "";
            }
            String str = string2;
            String string3 = arguments.getString(STREAM_SOURCE);
            String string4 = arguments.getString(TRANSACTION_DATE);
            FragmentActivity activity = getActivity();
            String strQ1ORKN = activity != null ? NUIvmoc.q1ORKN(activity) : null;
            if (strQ1ORKN == null || strQ1ORKN.length() == 0 || string == null || string.length() == 0 || string3 == null || string3.length() == 0 || string4 == null || string4.length() == 0) {
                dismissAllowingStateLoss();
            } else {
                getViewModel().dQccS3(strQ1ORKN, str, string3, string4, string);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getHeightFactor() {
        return ((Number) this.heightFactor.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AddOrEditTagViewModel getViewModel() {
        return (AddOrEditTagViewModel) this.viewModel.getValue();
    }

    private final void handleFetchState(Oh.RFQ3AA8 viewState) {
        if (viewState instanceof Oh.RFQ3AA8.C0145RFQ3AA8) {
            applyTagResponse((TransactionGetTagResponse) ((Oh.RFQ3AA8.C0145RFQ3AA8) viewState).eszJ2B0a());
            return;
        }
        if (!(viewState instanceof Oh.RFQ3AA8.MY3jR)) {
            if (!(viewState instanceof Oh.RFQ3AA8.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            getViewModel().mpAwBV();
        } else {
            Function1<? super Oh.MY3jR, Unit> function1 = this.callBackTagHandler;
            if (function1 != null) {
                function1.invoke(new Oh.MY3jR.C0144MY3jR((Oh.RFQ3AA8.MY3jR) viewState));
            }
            dismissAllowingStateLoss();
        }
    }

    private final void handleSetSaveTagState(p597th.AAnYcst result) {
        String strValueOf;
        TransactionSaveTagResponse transactionSaveTagResponse;
        p597th.MY3jR mY3jRAXYSYCVY;
        NetworkCustomError networkCustomErrorAXYSYCVY;
        TransactionSaveTagResponse transactionSaveTagResponse2;
        TransactionSaveTagResponse transactionSaveTagResponse3;
        TransactionSaveTagResponse transactionSaveTagResponse4;
        Boolean boolValueOf = null;
        p597th.XbU7b xbU7bELbhX59K = result != null ? result.eLbhX59K() : null;
        boolean z10 = true;
        if ((xbU7bELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[xbU7bELbhX59K.ordinal()]) != 1) {
            return;
        }
        CuakH3s9 cuakH3s9 = CuakH3s9.eszJ2B0a;
        Context context = getContext();
        p597th.MY3jR mY3jRAXYSYCVY2 = result.aXYSYCVY();
        if (mY3jRAXYSYCVY2 == null || (transactionSaveTagResponse4 = (TransactionSaveTagResponse) mY3jRAXYSYCVY2.eszJ2B0a()) == null || (strValueOf = transactionSaveTagResponse4.getResponseCode()) == null) {
            p597th.MY3jR mY3jRAXYSYCVY3 = result.aXYSYCVY();
            strValueOf = String.valueOf(mY3jRAXYSYCVY3 != null ? Integer.valueOf(mY3jRAXYSYCVY3.eLbhX59K()) : null);
        }
        p597th.MY3jR mY3jRAXYSYCVY4 = result.aXYSYCVY();
        cuakH3s9.eszJ2B0a(context, "uth_passbook", "add_tag_error", CollectionsKt.arrayListOf(strValueOf, mY3jRAXYSYCVY4 != null && (transactionSaveTagResponse3 = (TransactionSaveTagResponse) mY3jRAXYSYCVY4.eszJ2B0a()) != null && transactionSaveTagResponse3.isRetryable() ? SDKConstants.GA_YES : SDKConstants.GA_NO), null, "/uth_passbook_tags", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        p597th.MY3jR mY3jRAXYSYCVY5 = result.aXYSYCVY();
        String message = (mY3jRAXYSYCVY5 == null || (transactionSaveTagResponse2 = (TransactionSaveTagResponse) mY3jRAXYSYCVY5.eszJ2B0a()) == null) ? null : transactionSaveTagResponse2.getMessage();
        if (message != null && message.length() != 0) {
            z10 = false;
        }
        if (z10 && ((mY3jRAXYSYCVY = result.aXYSYCVY()) == null || (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY()) == null || (message = networkCustomErrorAXYSYCVY.getAlertMessage()) == null)) {
            message = getString(net.one97.paytm.passbook.Gyx10a.passbook_some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
        }
        if (isAdded()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            p597th.MY3jR mY3jRAXYSYCVY6 = result.aXYSYCVY();
            if (mY3jRAXYSYCVY6 != null && (transactionSaveTagResponse = (TransactionSaveTagResponse) mY3jRAXYSYCVY6.eszJ2B0a()) != null) {
                boolValueOf = Boolean.valueOf(transactionSaveTagResponse.isRetryable());
            }
            new Lh.N1vNRFSd(fragmentActivityRequireActivity, new Lh.MY3jR(message, boolValueOf), this);
            dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUiEvent(RkdvoZ uiEvent) {
        Function1<? super Oh.MY3jR, Unit> function1;
        if (Intrinsics.areEqual(uiEvent, RkdvoZ.RFQ3AA8.eszJ2B0a)) {
            dismissSafely();
            return;
        }
        if (Intrinsics.areEqual(uiEvent, RkdvoZ.N1vNRFSd.eszJ2B0a)) {
            showNoInternetDialog();
            return;
        }
        if (uiEvent instanceof RkdvoZ.AAnYcst) {
            handleSetSaveTagState(((RkdvoZ.AAnYcst) uiEvent).eszJ2B0a());
            return;
        }
        if (uiEvent instanceof RkdvoZ.LNd998w) {
            RkdvoZ.LNd998w lNd998w = (RkdvoZ.LNd998w) uiEvent;
            sendPulse$default(this, lNd998w.eszJ2B0a(), lNd998w.aXYSYCVY(), lNd998w.eLbhX59K(), null, lNd998w.zDWsfFRp(), !SetsKt.setOf((Object[]) new String[]{"add_tag_opened", "add_tag_closed", "add_tag_saved", "add_tag_create_own_clicked", "add_tag_create_own_added", "edit_tag_search_box_clicked", "edit_tag_search_initiated", "edit_tag_search_keyboard_enter", "edit_tag_success_pop_over"}).contains(lNd998w.eszJ2B0a()), 8, null);
        } else {
            if (uiEvent instanceof RkdvoZ.MY3jR) {
                handleFetchState(((RkdvoZ.MY3jR) uiEvent).eszJ2B0a());
                return;
            }
            if (!(uiEvent instanceof RkdvoZ.XbU7b)) {
                throw new NoWhenBranchMatchedException();
            }
            net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstEszJ2B0a = ((RkdvoZ.XbU7b) uiEvent).eszJ2B0a();
            if (aAnYcstEszJ2B0a == null || (function1 = this.callBackTagHandler) == null) {
                return;
            }
            function1.invoke(new Oh.MY3jR.AAnYcst(CollectionsKt.listOf(new TagDetails(aAnYcstEszJ2B0a.zDWsfFRp(), aAnYcstEszJ2B0a.eLbhX59K(), aAnYcstEszJ2B0a.osx7Pl0E()))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float heightFactor_delegate$lambda$0() {
        return GTMLoader.eszJ2B0a.nCkWf() / 100.0f;
    }

    private final void observeViewModel() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x011d  */
    private final void sendPulse(String action, String label4, String label5, String screenName, boolean labelsNeeded, boolean includeTagList) {
        String strJoinToString$default;
        Collection collectionEmptyList;
        ArrayList arrayList;
        net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd = (net.one97.paytm.passbook.tags.v3.N1vNRFSd) getViewModel().getState().getValue();
        String strSendPulse$normalizedForPulse = sendPulse$normalizedForPulse(n1vNRFSd.n84TFkA9());
        ArrayList arrayListArrayListOf = null;
        if (includeTagList && labelsNeeded) {
            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) n1vNRFSd.osx7Pl0E(), (Iterable) n1vNRFSd.eLbhX59K()), (Iterable) n1vNRFSd.oyaOvpOs());
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listPlus) {
                if (hashSet.add(sendPulse$normalizedForPulse(((net.one97.paytm.passbook.tags.v3.AAnYcst) obj).zDWsfFRp()))) {
                    arrayList2.add(obj);
                }
            }
            if (strSendPulse$normalizedForPulse.length() > 0) {
                collectionEmptyList = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (StringsKt.startsWith$default(sendPulse$normalizedForPulse(((net.one97.paytm.passbook.tags.v3.AAnYcst) obj2).zDWsfFRp()), strSendPulse$normalizedForPulse, false, 2, (Object) null)) {
                        collectionEmptyList.add(obj2);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            if (collectionEmptyList.isEmpty()) {
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((net.one97.paytm.passbook.tags.v3.AAnYcst) it2.next()).zDWsfFRp());
                }
            } else {
                Collection collection = collectionEmptyList;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((net.one97.paytm.passbook.tags.v3.AAnYcst) it3.next()).zDWsfFRp());
                }
            }
            strJoinToString$default = SequencesKt.joinToString$default(SequencesKt.take(SequencesKt.distinctBy(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(arrayList), new Function1() { // from class: net.one97.paytm.passbook.tags.v3.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return TxnTagBottomSheetV3.sendPulse$lambda$21$lambda$17((String) obj3);
                }
            }), new Function1() { // from class: net.one97.paytm.passbook.tags.v3.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(TxnTagBottomSheetV3.sendPulse$lambda$21$lambda$18((String) obj3));
                }
            }), new Function1() { // from class: net.one97.paytm.passbook.tags.v3.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return TxnTagBottomSheetV3.sendPulse$lambda$21$lambda$19((String) obj3);
                }
            }), 20), ",", null, null, 0, null, null, 62, null);
            if (StringsKt.isBlank(strJoinToString$default)) {
                strJoinToString$default = null;
            }
        } else {
            strJoinToString$default = null;
        }
        if (labelsNeeded) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(TAG_ACTION) : null;
            Bundle arguments2 = getArguments();
            arrayListArrayListOf = CollectionsKt.arrayListOf(string, arguments2 != null ? arguments2.getString(TRANSACTION_TYPE) : null, strJoinToString$default, label4, label5);
        }
        CuakH3s9.eszJ2B0a.eszJ2B0a(getContext(), "uth_passbook", action, arrayListArrayListOf, null, screenName == null ? "/uth_passbook_tags" : screenName, (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public static /* synthetic */ void sendPulse$default(TxnTagBottomSheetV3 txnTagBottomSheetV3, String str, String str2, String str3, String str4, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        if ((i10 & 32) != 0) {
            z11 = true;
        }
        txnTagBottomSheetV3.sendPulse(str, str2, str3, str4, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sendPulse$lambda$21$lambda$17(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.trim((CharSequence) it2).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sendPulse$lambda$21$lambda$18(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sendPulse$lambda$21$lambda$19(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return sendPulse$normalizedForPulse(it2);
    }

    private static final String sendPulse$normalizedForPulse(String str) {
        String lowerCase = new Regex("\\s+").replace(StringsKt.trim((CharSequence) str).toString(), " ").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final void showNoInternetDialog() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(activity);
        }
    }

    private final net.one97.paytm.passbook.tags.v3.AAnYcst toTagData(TagDetails tagDetails, net.one97.paytm.passbook.tags.v3.RFQ3AA8 rfq3aa8) {
        String tag = tagDetails.getTag();
        if (tag == null || tag.length() == 0) {
            return null;
        }
        String tag2 = tagDetails.getTag();
        String count = tagDetails.getCount();
        String str = count == null ? "" : count;
        String tagType = tagDetails.getTagType();
        return new net.one97.paytm.passbook.tags.v3.AAnYcst(tag2, false, str, tagType == null ? "" : tagType, rfq3aa8, 2, null);
    }

    public final void applyTagResponse(TransactionGetTagResponse response) {
        Response response2;
        this.transactionTagResponse = response;
        getViewModel().mtvoSHYx(createStateFromTagResponse(response));
        Bundle arguments = getArguments();
        if (arguments != null) {
            getViewModel().ywA25jds(new TransactionSaveTagRequest(arguments.getString(STREAM_SOURCE), null, arguments.getString(TRANSACTION_DATE), arguments.getString("transactionId"), arguments.getString("categoryId"), (response == null || (response2 = response.getResponse()) == null) ? null : response2.getAutoTaggingEnabled(), null));
        }
    }

    @Override // Ph.MY3jR
    public void backClick() {
        dismissAllowingStateLoss();
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme2;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fetchTags();
        Bundle arguments = getArguments();
        sendPulse$default(this, "add_tag_opened", null, null, arguments != null ? arguments.getString(SCREEN_SOURCE) : null, false, false, 22, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.layout_compose_bs, container, false);
        observeViewModel();
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String str = getViewModel().get_selectedTag() != null ? "tag selected" : "tag not selected";
        net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcstRGuJugJ = getViewModel().get_selectedTag();
        sendPulse$default(this, "add_tag_closed", str, aAnYcstRGuJugJ != null ? aAnYcstRGuJugJ.zDWsfFRp() : null, null, false, false, 24, null);
        super.onDismiss(dialog);
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        Dialog dialog2 = getDialog();
        View viewFindViewById = dialog2 != null ? dialog2.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setDraggable(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComposeView composeView = (ComposeView) view.findViewById(U080F.compose_view);
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-327200896, true, new LNd998w()));
        }
    }

    @Override // Ph.MY3jR
    public void pressRetry() {
        getViewModel().hOufK(net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.SFMiYa.eszJ2B0a);
    }
}
