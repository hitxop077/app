package net.one97.paytm.nativesdk.orflow.promo.view;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.PromoOfferDetailSheetBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoOfferDetailSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "promoText", "", "getPromoText", "()Ljava/lang/String;", "setPromoText", "(Ljava/lang/String;)V", "offerText", "getOfferText", "setOfferText", "binding", "Lnet/one97/paytm/nativesdk/databinding/PromoOfferDetailSheetBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "", "getLayoutId", "", "initView", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoOfferDetailSheet extends BaseBottomSheetDialogFragment {
    private PromoOfferDetailSheetBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String promoText = "";
    private String offerText = "";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoOfferDetailSheet$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoOfferDetailSheet;", "promoText", "", "offerText", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PromoOfferDetailSheet getInstance(String promoText, String offerText) {
            Intrinsics.checkNotNullParameter(promoText, "promoText");
            Intrinsics.checkNotNullParameter(offerText, "offerText");
            PromoOfferDetailSheet promoOfferDetailSheet = new PromoOfferDetailSheet();
            Bundle bundle = new Bundle();
            bundle.putString("promoText", promoText);
            bundle.putString("offerText", offerText);
            promoOfferDetailSheet.setArguments(bundle);
            return promoOfferDetailSheet;
        }

        private Companion() {
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.promo_offer_detail_sheet;
    }

    public final String getOfferText() {
        return this.offerText;
    }

    public final String getPromoText() {
        return this.promoText;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        String str = this.promoText;
        PromoOfferDetailSheetBinding promoOfferDetailSheetBinding = null;
        if (str != null) {
            PromoOfferDetailSheetBinding promoOfferDetailSheetBinding2 = this.binding;
            if (promoOfferDetailSheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoOfferDetailSheetBinding2 = null;
            }
            promoOfferDetailSheetBinding2.tvPromoText.setText(Html.fromHtml(str));
        }
        String str2 = this.offerText;
        if (str2 != null) {
            PromoOfferDetailSheetBinding promoOfferDetailSheetBinding3 = this.binding;
            if (promoOfferDetailSheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                promoOfferDetailSheetBinding3 = null;
            }
            promoOfferDetailSheetBinding3.tvOfferDetailText.setText(Html.fromHtml(str2));
        }
        PromoOfferDetailSheetBinding promoOfferDetailSheetBinding4 = this.binding;
        if (promoOfferDetailSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            promoOfferDetailSheetBinding = promoOfferDetailSheetBinding4;
        }
        promoOfferDetailSheetBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        this.promoText = savedInstanceState != null ? savedInstanceState.getString("promoText") : null;
        this.offerText = savedInstanceState != null ? savedInstanceState.getString("offerText") : null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PromoOfferDetailSheetBinding promoOfferDetailSheetBindingInflate = PromoOfferDetailSheetBinding.inflate(inflater);
        this.binding = promoOfferDetailSheetBindingInflate;
        if (promoOfferDetailSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            promoOfferDetailSheetBindingInflate = null;
        }
        setMView(promoOfferDetailSheetBindingInflate.getRoot());
        return getMView();
    }

    public final void setOfferText(String str) {
        this.offerText = str;
    }

    public final void setPromoText(String str) {
        this.promoText = str;
    }
}
