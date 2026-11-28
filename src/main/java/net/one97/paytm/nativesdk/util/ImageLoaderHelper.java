package net.one97.paytm.nativesdk.util;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\tJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0003R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", "", "<init>", "()V", "", "url", "load", "(Ljava/lang/String;)Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", "drawable", "(Ljava/lang/Object;)Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", AddMoneyConstants.THIRD_PARTY_ERROR, "placeHolderDrawable", "placeholder", "Landroid/widget/ImageView;", SFConstants.VIEW, "into", "(Landroid/widget/ImageView;)Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", "LB7/AAnYcst;", "cacheType", "(LB7/AAnYcst;)Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", "", "loadFallback", "Lcom/paytm/utility/imagelib/VVpVRy$MY3jR$MY3jR;", "paytmImageLoader", "Lcom/paytm/utility/imagelib/VVpVRy$MY3jR$MY3jR;", "getPaytmImageLoader", "()Lcom/paytm/utility/imagelib/VVpVRy$MY3jR$MY3jR;", "setPaytmImageLoader", "(Lcom/paytm/utility/imagelib/VVpVRy$MY3jR$MY3jR;)V", "errorURL", "Ljava/lang/String;", "", "isErrorUrlLoaded", "Z", "Ljava/lang/Object;", "imageView", "Landroid/widget/ImageView;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageLoaderHelper {
    private String errorURL;
    private ImageView imageView;
    private boolean isErrorUrlLoaded;
    public VVpVRy.MY3jR.C1237MY3jR paytmImageLoader;
    private Object placeHolderDrawable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper$Companion;", "", "<init>", "()V", "with", "Lnet/one97/paytm/nativesdk/util/ImageLoaderHelper;", "context", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ImageLoaderHelper with(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ImageLoaderHelper imageLoaderHelper = new ImageLoaderHelper();
            imageLoaderHelper.setPaytmImageLoader(VVpVRy.dhljW.eszJ2B0a(context));
            return imageLoaderHelper;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadFallback$lambda$0(ImageLoaderHelper imageLoaderHelper) {
        VVpVRy.MY3jR.C1237MY3jR paytmImageLoader = imageLoaderHelper.getPaytmImageLoader();
        String str = imageLoaderHelper.errorURL;
        Intrinsics.checkNotNull(str);
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(paytmImageLoader, str, null, 2, null).zPJpxWz(imageLoaderHelper.placeHolderDrawable), imageLoaderHelper.imageView, null, 2, null);
    }

    @JvmStatic
    public static final ImageLoaderHelper with(Context context) {
        return INSTANCE.with(context);
    }

    public final ImageLoaderHelper cacheType(B7.AAnYcst cacheType) {
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        getPaytmImageLoader().ivfTYNl(cacheType);
        return this;
    }

    public final ImageLoaderHelper error(String url) {
        this.errorURL = url;
        return this;
    }

    public final VVpVRy.MY3jR.C1237MY3jR getPaytmImageLoader() {
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jR = this.paytmImageLoader;
        if (c1237MY3jR != null) {
            return c1237MY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paytmImageLoader");
        return null;
    }

    public final ImageLoaderHelper into(ImageView view) {
        if (this.errorURL == null || this.isErrorUrlLoaded) {
            VVpVRy.MY3jR.C1237MY3jR.supclA(getPaytmImageLoader(), view, null, 2, null);
            return this;
        }
        this.imageView = view;
        getPaytmImageLoader().gbFHS2(view, new RFQ3AA8() { // from class: net.one97.paytm.nativesdk.util.ImageLoaderHelper.into.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                ImageLoaderHelper.this.loadFallback();
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, LNd998w dataSource) {
            }
        });
        return this;
    }

    public final ImageLoaderHelper load(String url) {
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(getPaytmImageLoader(), url, null, 2, null);
        return this;
    }

    public final void loadFallback() {
        if (this.isErrorUrlLoaded || this.errorURL == null) {
            return;
        }
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.util.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    ImageLoaderHelper.loadFallback$lambda$0(this.njNibPNp);
                }
            });
        }
        this.isErrorUrlLoaded = true;
    }

    public final ImageLoaderHelper placeholder(Object placeHolderDrawable) {
        this.placeHolderDrawable = placeHolderDrawable;
        getPaytmImageLoader().aB0u11(placeHolderDrawable);
        return this;
    }

    public final void setPaytmImageLoader(VVpVRy.MY3jR.C1237MY3jR c1237MY3jR) {
        Intrinsics.checkNotNullParameter(c1237MY3jR, "<set-?>");
        this.paytmImageLoader = c1237MY3jR;
    }

    public final ImageLoaderHelper load(Object drawable) {
        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(getPaytmImageLoader(), drawable, null, 2, null);
        return this;
    }
}
