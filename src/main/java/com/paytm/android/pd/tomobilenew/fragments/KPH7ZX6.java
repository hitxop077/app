package com.paytm.android.pd.tomobilenew.fragments;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.pd.tobank.states.ComposeList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 _2\u00020\u0001:\u0002`aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010K\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bD\u0010E\u0012\u0004\bJ\u0010\u0003\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/fragments/KPH7ZX6;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "actionText", "source", "", "zQo6G", "(Ljava/lang/String;Ljava/lang/String;)V", "yhZm6", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "Lr4/PGzD6265$MY3jR;", "itemsList", "kizXFy", "(Ljava/util/List;Ljava/lang/String;)V", "suggestionsList", "", "nZA6mbkU", "(Ljava/util/List;)Z", "", "suggestionsCount", "ncaY0ovd", "(ILjava/lang/String;)V", "LO3/RFQ3AA8;", "njNibPNp", "LO3/RFQ3AA8;", "getCommunicator", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "LH3/MY3jR;", "vo5p9AUA", "LH3/MY3jR;", "getConfigStore", "()LH3/MY3jR;", "setConfigStore", "(LH3/MY3jR;)V", "configStore", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "gmzPK", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "getUtility", "()Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "setUtility", "(Lcom/paytm/android/pd/common/manager/utility/MY3jR;)V", "utility", "Lkotlinx/coroutines/UjGBKKw;", "zYD7SXW6", "Lkotlinx/coroutines/UjGBKKw;", "getDefaultDispatcher", "()Lkotlinx/coroutines/UjGBKKw;", "setDefaultDispatcher", "(Lkotlinx/coroutines/UjGBKKw;)V", "getDefaultDispatcher$annotations", "defaultDispatcher", "Lz3/LNd998w;", "xINpNt2d", "Lz3/LNd998w;", "getPdRouter", "()Lz3/LNd998w;", "setPdRouter", "(Lz3/LNd998w;)V", "pdRouter", "LG3/MY3jR;", "fdmP9GD", "LG3/MY3jR;", "tGEOvI2", "()LG3/MY3jR;", "setAnalyticsManager", "(LG3/MY3jR;)V", "analyticsManager", "vskcqLTQ", "Z", "actionPerformed", "pz7TsV", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KPH7ZX6 extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public G3.MY3jR analyticsManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O3.RFQ3AA8 communicator;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public H3.MY3jR configStore;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean actionPerformed;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p760z3.LNd998w pdRouter;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void zqwV0(List list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $source;
        final /* synthetic */ ArrayList<r4.PGzD6265.MY3jR> $suggestedFavouritesList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ArrayList<r4.PGzD6265.MY3jR> arrayList, String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$suggestedFavouritesList = arrayList;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KPH7ZX6.this.new LNd998w(this.$suggestedFavouritesList, this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KPH7ZX6.this.ncaY0ovd(this.$suggestedFavouritesList.size(), this.$source);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.fragments.KPH7ZX6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KPH7ZX6 eszJ2B0a(ArrayList list, String source) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(source, "source");
            KPH7ZX6 kph7zx6 = new KPH7ZX6();
            Bundle bundle = new Bundle();
            bundle.putString("source", source);
            bundle.putSerializable("suggested_favourites", list);
            kph7zx6.setArguments(bundle);
            return kph7zx6;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ ArrayList njNibPNp;
        public final /* synthetic */ KPH7ZX6 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ ArrayList njNibPNp;
            public final /* synthetic */ KPH7ZX6 vo5p9AUA;

            public MY3jR(ArrayList arrayList, KPH7ZX6 kph7zx6, String str) {
                this.njNibPNp = arrayList;
                this.vo5p9AUA = kph7zx6;
                this.gmzPK = str;
            }

            public static final Unit ivfTYNl(KPH7ZX6 kph7zx6) {
                kph7zx6.dismiss();
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(KPH7ZX6 kph7zx6, ArrayList arrayList, String str) {
                kph7zx6.actionPerformed = true;
                kph7zx6.kizXFy(arrayList, str);
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(808672812, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDSuggestedFavouritesSheet.onCreateView.<anonymous>.<anonymous>.<anonymous> (FPDSuggestedFavouritesSheet.kt:104)");
                }
                ComposeList composeListEszJ2B0a = ComposeList.INSTANCE.eszJ2B0a(this.njNibPNp);
                sFMiYa.rJCQt16(1780103247);
                boolean zANB31q = sFMiYa.aNB31q(this.vo5p9AUA) | sFMiYa.aNB31q(this.njNibPNp) | sFMiYa.mTWLV(this.gmzPK);
                final KPH7ZX6 kph7zx6 = this.vo5p9AUA;
                final ArrayList arrayList = this.njNibPNp;
                final String str = this.gmzPK;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.S9Hj6Bxi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KPH7ZX6.N1vNRFSd.MY3jR.zDWsfFRp(kph7zx6, arrayList, str);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(1780113399);
                boolean zANB31q2 = sFMiYa.aNB31q(this.vo5p9AUA);
                final KPH7ZX6 kph7zx7 = this.vo5p9AUA;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.fragments.KeEzd6Yp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KPH7ZX6.N1vNRFSd.MY3jR.ivfTYNl(kph7zx7);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.pd.tomobilenew.compose.ui.FtzTzIH2.dUI84(composeListEszJ2B0a, function0, (Function0) objSgXstV2, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd(ArrayList arrayList, KPH7ZX6 kph7zx6, String str) {
            this.njNibPNp = arrayList;
            this.vo5p9AUA = kph7zx6;
            this.gmzPK = str;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1699492647, i10, -1, "com.paytm.android.pd.tomobilenew.fragments.FPDSuggestedFavouritesSheet.onCreateView.<anonymous>.<anonymous> (FPDSuggestedFavouritesSheet.kt:103)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            com.paytm.android.pd.common.compose.ZKBAd.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(808672812, true, new MY3jR(this.njNibPNp, this.vo5p9AUA, this.gmzPK), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<r4.PGzD6265.MY3jR> $itemsList;
        final /* synthetic */ String $source;
        int label;
        final /* synthetic */ KPH7ZX6 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(List<r4.PGzD6265.MY3jR> list, KPH7ZX6 kph7zx6, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$itemsList = list;
            this.this$0 = kph7zx6;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$itemsList, this.this$0, this.$source, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Objects.toString(this.$itemsList);
            KPH7ZX6 kph7zx6 = this.this$0;
            String string = kph7zx6.getString(p760z3.VI3TfJlk.pd_new_suggested_favourites_cta_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            kph7zx6.zQo6G(string, this.$source);
            this.this$0.nZA6mbkU(this.$itemsList);
            this.this$0.dismiss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eKMa02P(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
    }

    private final void yhZm6(String source) {
        tGEOvI2().ivfTYNl(new G3.XbU7b(source, G3.LNd998w.TO_MOBILE_REVAMP_SUGGESTED_FAVOURITE_SHEET_DISMISS.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, null, null, null, null, null, null, null, null, 4088, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zQo6G(String actionText, String source) {
        tGEOvI2().ivfTYNl(new G3.XbU7b(source, G3.LNd998w.TO_MOBILE_REVAMP_SUGGESTED_FAVOURITE_SHEET_CONFIRM_CLICK.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), actionText, null, null, null, null, null, null, null, null, 4080, null));
    }

    public final void kizXFy(List itemsList, String source) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(itemsList, this, source, null), 3, null);
    }

    public final boolean nZA6mbkU(List suggestionsList) {
        if (!(getParentFragment() instanceof AAnYcst)) {
            return false;
        }
        androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.paytm.android.pd.tomobilenew.fragments.FPDSuggestedFavouritesSheet.ISuggestedFavouritesSheetListener");
        ((AAnYcst) parentFragment).zqwV0(suggestionsList);
        return true;
    }

    public final void ncaY0ovd(int suggestionsCount, String source) {
        tGEOvI2().ivfTYNl(new G3.XbU7b(source, G3.LNd998w.TO_MOBILE_REVAMP_SUGGESTED_FAVOURITE_SHEET_SHOWN.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(suggestionsCount), null, null, null, null, null, null, null, null, 4080, null));
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().zDWsfFRp(this);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytm.android.pd.tomobilenew.fragments.PxxW8Q1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                KPH7ZX6.eKMa02P(dialogInterface);
            }
        });
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            Context context = bottomSheetDialog.getContext();
            Intrinsics.checkNotNull(context);
            window.setNavigationBarColor(context.getColor(com.paytm.android.pd.tomobile.W7Cnq5.eTQUrp(context, Kc.AAnYcst.surface3)));
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("suggested_favourites") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList == null) {
            dismiss();
            return null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("source")) == null) {
            string = "";
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(arrayList, string, null), 3, null);
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1699492647, true, new N1vNRFSd(arrayList, this, string)));
        return composeView;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.actionPerformed) {
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("source")) == null) {
                string = "";
            }
            yhZm6(string);
        }
        super.onDismiss(dialog);
    }

    public final G3.MY3jR tGEOvI2() {
        G3.MY3jR mY3jR = this.analyticsManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }
}
