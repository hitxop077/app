package net.one97.paytm.nativesdk.orflow.promo.view.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.orflow.promo.PromoUpiOnboardingHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoUpiCCOnboardingViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/BaseViewHolder;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "context", "Landroid/content/Context;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "bindView", "", TooltipItemAddressModel.TYPE_ITEM, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoUpiCCOnboardingViewHolder extends BaseViewHolder<PromoPayOptionAdapterParam> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoUpiCCOnboardingViewHolder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/nativesdk/orflow/promo/view/viewholders/PromoUpiCCOnboardingViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoUpiCCOnboardingViewHolder create(Context context, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context contextWrapWithTheme = SdkThemeUtils.wrapWithTheme(context);
            ComposeView composeView = new ComposeView(contextWrapWithTheme, null, 0, 6, null);
            composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new PromoUpiCCOnboardingViewHolder(contextWrapWithTheme, composeView);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoUpiCCOnboardingViewHolder$bindView$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements Function2<SFMiYa, Integer, Unit> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PromoUpiCCOnboardingViewHolder promoUpiCCOnboardingViewHolder) {
            PromoUpiOnboardingHelper.INSTANCE.proceedWithUPIOnboardingORFlow(promoUpiCCOnboardingViewHolder.getMContext(), SDKConstants.UPI_CREDIT_CARD);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa, Integer num) {
            invoke(sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1153043341, i10, -1, "net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoUpiCCOnboardingViewHolder.bindView.<anonymous> (PromoUpiCCOnboardingViewHolder.kt:65)");
            }
            sFMiYa.rJCQt16(1831291191);
            boolean zMTWLV = sFMiYa.mTWLV(PromoUpiCCOnboardingViewHolder.this);
            final PromoUpiCCOnboardingViewHolder promoUpiCCOnboardingViewHolder = PromoUpiCCOnboardingViewHolder.this;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.viewholders.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PromoUpiCCOnboardingViewHolder.AnonymousClass1.invoke$lambda$1$lambda$0(promoUpiCCOnboardingViewHolder);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            PromoUpiCCOnboardingViewHolderKt.PromoUpiCCOnboardingComposable((Function0) objSgXstV, sFMiYa, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoUpiCCOnboardingViewHolder(Context context, View itemView) {
        super(context, itemView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder
    public void bindView(PromoPayOptionAdapterParam item) {
        View view = this.itemView;
        ComposeView composeView = view instanceof ComposeView ? (ComposeView) view : null;
        if (composeView != null) {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1153043341, true, new AnonymousClass1()));
        }
    }
}
