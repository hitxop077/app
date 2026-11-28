package net.one97.paytm.nativesdk.paymethods.widgets;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.compose.runtime.FjjWA4N;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"net/one97/paytm/nativesdk/paymethods/widgets/CustomInstrumentToolbarComposeKt$MerchantLogo$3$1$1$1$1", "LB7/RFQ3AA8;", "Landroid/graphics/drawable/Drawable;", "resource", "LB7/LNd998w;", "dataSource", "", "onSuccess", "(Landroid/graphics/drawable/Drawable;LB7/LNd998w;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "onError", "(Ljava/lang/Exception;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomInstrumentToolbarComposeKt$MerchantLogo$3$1$1$1$1 implements B7.RFQ3AA8 {
    final /* synthetic */ FjjWA4N $logoFailed$delegate;
    final /* synthetic */ FjjWA4N $logoLoaded$delegate;
    final /* synthetic */ ImageView $this_apply;

    public CustomInstrumentToolbarComposeKt$MerchantLogo$3$1$1$1$1(ImageView imageView, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2) {
        this.$this_apply = imageView;
        this.$logoLoaded$delegate = fjjWA4N;
        this.$logoFailed$delegate = fjjWA4N2;
    }

    @Override // B7.RFQ3AA8
    public void onError(Exception exception) {
        ImageView imageView = this.$this_apply;
        final FjjWA4N fjjWA4N = this.$logoFailed$delegate;
        imageView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                CustomInstrumentToolbarComposeKt.access$MerchantLogo$lambda$72(fjjWA4N, true);
            }
        });
    }

    @Override // B7.RFQ3AA8
    public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
        ImageView imageView = this.$this_apply;
        final FjjWA4N fjjWA4N = this.$logoLoaded$delegate;
        imageView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.widgets.ItX6BnZf
            @Override // java.lang.Runnable
            public final void run() {
                CustomInstrumentToolbarComposeKt.access$MerchantLogo$lambda$69(fjjWA4N, true);
            }
        });
    }
}
