package net.one97.paytm.nativesdk.common.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferListener;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel;
import net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferUiState;
import net.one97.paytm.nativesdk.orflow.promo.view.OfferDetailBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0007J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¨\u0006\u0019²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailComposeView;", "", "<init>", "()V", "create", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "chargesAndOfferBottomListener", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", "onViewModelReady", "Lkotlin/Function1;", "Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferDetailViewModel;", "", "openTncBottomSheet", "tncUrl", "", "openItemWiseDiscountSheet", "uiState", "Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;", "createComposeView", "Landroidx/compose/ui/platform/ComposeView;", "viewModel", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChargesAndOfferDetailComposeView {
    public static final int $stable = 0;
    public static final ChargesAndOfferDetailComposeView INSTANCE = new ChargesAndOfferDetailComposeView();

    private ChargesAndOfferDetailComposeView() {
    }

    @JvmStatic
    public static final View create(Context context, ChargesAndOfferDetailView.ChargesAndOfferDataListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return create$default(context, listener, null, null, 12, null);
    }

    public static /* synthetic */ View create$default(Context context, ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener, ChargesAndOfferBottomListener chargesAndOfferBottomListener, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            chargesAndOfferBottomListener = null;
        }
        if ((i10 & 8) != 0) {
            function1 = null;
        }
        return create(context, chargesAndOfferDataListener, chargesAndOfferBottomListener, function1);
    }

    private final ComposeView createComposeView(Context context, ChargesAndOfferDetailViewModel viewModel) {
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(76775591, true, new ChargesAndOfferDetailComposeView$createComposeView$1$1(viewModel, context)));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openItemWiseDiscountSheet(Context context, ChargesAndOfferUiState uiState) {
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null || uiState.getItemWiseDetails().isEmpty()) {
            return;
        }
        ItemWiseDiscountBottomSheet.INSTANCE.newInstance(new ArrayList<>(uiState.getItemWiseDetails()), uiState.getItemWiseEffectivePrice()).show(appCompatActivity.getSupportFragmentManager(), ItemWiseDiscountBottomSheet.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openTncBottomSheet(Context context, String tncUrl) {
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        OfferDetailBottomSheet offerDetailBottomSheet = new OfferDetailBottomSheet();
        Bundle bundle = new Bundle();
        bundle.putString("tncUrl", tncUrl);
        offerDetailBottomSheet.setArguments(bundle);
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        offerDetailBottomSheet.show(supportFragmentManager, OfferDetailBottomSheet.class.getSimpleName());
    }

    @JvmStatic
    public static final View create(Context context, ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, ChargesAndOfferBottomListener chargesAndOfferBottomListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return create$default(context, listener, chargesAndOfferBottomListener, null, 8, null);
    }

    @JvmStatic
    public static final View create(Context context, final ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, ChargesAndOfferBottomListener chargesAndOfferBottomListener, Function1<? super ChargesAndOfferDetailViewModel, Unit> onViewModelReady) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ChargesAndOfferDetailViewModel chargesAndOfferDetailViewModel = new ChargesAndOfferDetailViewModel(new ChargesAndOfferListener() { // from class: net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailComposeView$create$viewModel$1
            @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferListener
            public void startLoaderAnimation() {
                listener.enableDisableProceedButton(false);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferListener
            public void stopLoaderAnimation() {
                listener.enableDisableProceedButton(true);
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferListener
            public void changeOfferTextBgColor(boolean isError) {
            }
        }, listener, chargesAndOfferBottomListener);
        if (onViewModelReady != null) {
            onViewModelReady.invoke(chargesAndOfferDetailViewModel);
        }
        return INSTANCE.createComposeView(context, chargesAndOfferDetailViewModel);
    }
}
