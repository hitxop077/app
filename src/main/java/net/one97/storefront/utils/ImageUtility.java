package net.one97.storefront.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@ExcludeFromJacocoGeneratedReport
public class ImageUtility {
    private static final String TAG = "ImageUtility";
    private static ImageUtility mInstance;

    /* JADX INFO: renamed from: net.one97.storefront.utils.ImageUtility$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AnonymousClass1 implements B7.RFQ3AA8 {
        final /* synthetic */ ImageView val$imageView;

        public AnonymousClass1(ImageView imageView) {
            this.val$imageView = imageView;
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
            final ImageView imageView = this.val$imageView;
            imageView.post(new Runnable() { // from class: net.one97.storefront.utils.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView2 = imageView;
                    imageView2.setBackground(new BitmapDrawable(imageView2.getContext().getResources(), bitmap));
                }
            });
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.ImageUtility$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AnonymousClass2 implements B7.RFQ3AA8 {
        final /* synthetic */ ImageView val$imageView;

        public AnonymousClass2(ImageView imageView) {
            this.val$imageView = imageView;
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(final Bitmap bitmap, B7.LNd998w lNd998w) {
            final ImageView imageView = this.val$imageView;
            imageView.post(new Runnable() { // from class: net.one97.storefront.utils.ItX6BnZf
                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView2 = imageView;
                    imageView2.setBackground(new BitmapDrawable(imageView2.getContext().getResources(), bitmap));
                }
            });
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.ImageUtility$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AnonymousClass3 implements B7.RFQ3AA8 {
        final /* synthetic */ View val$view;

        public AnonymousClass3(View view) {
            this.val$view = view;
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(final Drawable drawable, B7.LNd998w lNd998w) {
            final View view = this.val$view;
            view.post(new Runnable() { // from class: net.one97.storefront.utils.GMtmhHQ
                @Override // java.lang.Runnable
                public final void run() {
                    view.setBackground(drawable);
                }
            });
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.ImageUtility$4, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AnonymousClass4 implements B7.RFQ3AA8 {
        final /* synthetic */ View val$view;

        public AnonymousClass4(View view) {
            this.val$view = view;
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(final Drawable drawable, B7.LNd998w lNd998w) {
            final View view = this.val$view;
            view.post(new Runnable() { // from class: net.one97.storefront.utils.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    view.setBackground(drawable);
                }
            });
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.utils.ImageUtility$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public class AnonymousClass5 implements B7.RFQ3AA8 {
        final /* synthetic */ View val$view;

        public AnonymousClass5(View view) {
            this.val$view = view;
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(final Drawable drawable, B7.LNd998w lNd998w) {
            final View view = this.val$view;
            view.post(new Runnable() { // from class: net.one97.storefront.utils.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    view.setBackground(drawable);
                }
            });
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    private ImageUtility() {
    }

    public static /* synthetic */ void aXYSYCVY(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, ImageView imageView, B7.RFQ3AA8 rfq3aa8) {
        c1237MY3jR.e13FQ6(true);
        c1237MY3jR.gbFHS2(imageView, rfq3aa8);
    }

    public static /* synthetic */ void eszJ2B0a(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, B7.RFQ3AA8 rfq3aa8) {
        c1237MY3jR.e13FQ6(true);
        c1237MY3jR.gbFHS2(null, rfq3aa8);
    }

    @ExcludeFromJacocoGeneratedReport
    public static Bitmap getBitmapClippedCircle(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Path path = new Path();
        int i10 = height / 2;
        path.addCircle(width / 2, i10, Math.min(width, i10), Path.Direction.CCW);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    @ExcludeFromJacocoGeneratedReport
    public static Drawable getCustomDrawable(Context context, String str, int i10) {
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(SFSColorUtils.getParsedColor(str, context));
        if (i10 != -1) {
            colorDrawable.setAlpha(i10);
        }
        return colorDrawable;
    }

    public static ImageUtility getInstance() {
        if (mInstance == null) {
            mInstance = new ImageUtility();
        }
        return mInstance;
    }

    @ExcludeFromJacocoGeneratedReport
    public static Drawable getPlaceholderDrawable(Context context, CustomAction customAction) {
        return SFUtils.isDarkUIType(customAction) ? getCustomDrawable(context, String.format("#%06x", Integer.valueOf(SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_IMAGE_PLACEHOLDER_DARK, R.color.sf_white, null, customAction)) & 16777215)), 255, true) : fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.picasso_default_placeholder);
    }

    public static boolean isActivitydestroyed(View view) {
        Activity activity = view.getContext() instanceof Activity ? (Activity) view.getContext() : null;
        if (activity != null) {
            return activity.isFinishing() || activity.isDestroyed();
        }
        return false;
    }

    public static void loadBackgroundDrawableAsync(View view, Context context, String str, String str2, MetaDetails metaDetails) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).bJd1xA(str2, str2);
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadBackgroundDrawableAsync() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        } else {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadBackgroundDrawableAsync() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, null, new AnonymousClass4(view));
    }

    public static void loadBackgroundImageAsync(View view, Context context, String str, String str2, MetaDetails metaDetails) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).osx7Pl0E().aB0u11(Integer.valueOf((metaDetails == null || !metaDetails.getDarkModeEnabled()) ? R.color.sf_light_grey_border : R.color.color_101010)).bJd1xA(str2, str2);
        if (metaDetails != null && metaDetails.getCornerRadii() != null) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.oG3PNj(metaDetails.getCornerRadii().intValue());
        }
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadBackgroundImageAsync() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        } else {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadBackgroundImageAsync() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, null, new AnonymousClass3(view));
    }

    public static void loadDrawableAsync(ImageView imageView, Context context, int i10) {
        loadImageonBG(com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(Integer.valueOf(i10)), imageView, null);
    }

    public static void loadDrawableAsyncwithPlaceholder(ImageView imageView, Context context, int i10, int i11) {
        loadImageonBG(com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i11)), imageView, null);
    }

    public static void loadDrawablePlaceholderAsync(ImageView imageView, Context context, int i10) {
        loadImageonBG(com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).aB0u11(Integer.valueOf(i10)), imageView, null);
    }

    public static void loadImageAsync(ImageView imageView, Context context, String str, String str2, MetaDetails metaDetails) {
        loadImageAsync(imageView, context, str, str2, 0, metaDetails);
    }

    public static void loadImageWithAnimationCount(Context context, String str, final ImageView imageView, final int i10, final B7.RFQ3AA8 rfq3aa8) {
        if (context == null || p497q7.IJQvNt.aXYSYCVY(str) || imageView == null) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).gbFHS2(null, new B7.RFQ3AA8() { // from class: net.one97.storefront.utils.ImageUtility.6
            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                rfq3aa8.onError(exc);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                if (drawable != null) {
                    if (drawable instanceof ufnph8.RFQ3AA8) {
                        ufnph8.RFQ3AA8 rfq3aa9 = (ufnph8.RFQ3AA8) drawable;
                        rfq3aa9.uYRSwDm(i10);
                        rfq3aa9.yxejkub();
                    } else if (drawable instanceof ffhdx.Lx1jI) {
                        ffhdx.Lx1jI lx1jI = (ffhdx.Lx1jI) drawable;
                        if (SFUtils.INSTANCE.isGif(lx1jI)) {
                            lx1jI.yxejkub(i10);
                            lx1jI.mTWLV();
                        }
                    }
                    imageView.setImageDrawable(drawable);
                    rfq3aa8.onSuccess(drawable, lNd998w);
                }
            }
        });
    }

    private static void loadImageonBG(final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, final ImageView imageView, final B7.RFQ3AA8 rfq3aa8) {
        postRunnableOnThread(new Runnable() { // from class: net.one97.storefront.utils.PGzD6265
            @Override // java.lang.Runnable
            public final void run() {
                ImageUtility.aXYSYCVY(c1237MY3jR, imageView, rfq3aa8);
            }
        });
    }

    private static void loadImageonBGWithBitmap(final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, final B7.RFQ3AA8 rfq3aa8) {
        postRunnableOnThread(new Runnable() { // from class: net.one97.storefront.utils.IMpOqqn
            @Override // java.lang.Runnable
            public final void run() {
                ImageUtility.eszJ2B0a(c1237MY3jR, rfq3aa8);
            }
        });
    }

    public static void postRunnableOnThread(Runnable runnable) {
        Utils.runOnMainThread(runnable);
    }

    public void loadImageThemeWithOutCornerRadius(ImageView imageView, String str, boolean z10, Context context, String str2, Drawable drawable, MetaDetails metaDetails) {
        loadImageWithOutCornerRadius(imageView, str, z10, context, str2, drawable, null, metaDetails);
    }

    public void loadImageWithCustomPlaceHolder(ImageView imageView, String str, boolean z10, Object obj, Context context, String str2, B7.RFQ3AA8 rfq3aa8, MetaDetails metaDetails) {
        loadImageWithCustomPlaceHolder(imageView, str, z10, obj, context, str2, rfq3aa8, metaDetails, false);
    }

    public void loadImageWithOutCornerRadius(ImageView imageView, String str, boolean z10, Context context, String str2, MetaDetails metaDetails) {
        loadImageWithOutCornerRadius(imageView, str, z10, context, str2, epklhjf.MY3jR.aXYSYCVY(imageView.getContext(), R.drawable.picasso_default_placeholder), null, metaDetails);
    }

    public void loadImageWithOutPlaceHolder(ImageView imageView, String str, boolean z10, Context context, String str2, MetaDetails metaDetails) {
        if (isActivitydestroyed(context)) {
            return;
        }
        HomeUtils.d("loadImageWithOutCornerRadious called with url " + str, false);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).bJd1xA(str2, str2);
        if (!z10) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.q1ORKN();
        }
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadImageWithOutPlaceHolder() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        } else {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageWithOutPlaceHolder() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, imageView, null);
    }

    public void loadImageWithOvalPlaceHolder(ImageView imageView, String str, int i10, boolean z10, Context context, String str2, MetaDetails metaDetails) {
        loadImageWithPlaceHolder(imageView, str, i10, z10, context, str2, SmartGroupGridUtil.setDrawableColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_E0E0E0), context), null, metaDetails);
    }

    public void loadImageWithPlaceHolder(ImageView imageView, String str, boolean z10, String str2, MetaDetails metaDetails) {
        loadImageWithOutCornerRadius(imageView, str, z10, imageView.getContext(), str2, metaDetails);
    }

    public void loadImageWithThemePlaceHolder(ImageView imageView, String str, boolean z10, String str2, Drawable drawable, MetaDetails metaDetails) {
        loadImageThemeWithOutCornerRadius(imageView, str, z10, imageView.getContext(), str2, drawable, metaDetails);
    }

    public void setBitmapDrawable(ImageView imageView, String str, String str2) {
        if (isActivitydestroyed(imageView)) {
            return;
        }
        loadImageonBGWithBitmap(com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).pIeOLUO0(str).aXYSYCVY().bJd1xA(str2, str2), new AnonymousClass1(imageView));
    }

    public static void loadImageAsync(ImageView imageView, Context context, String str, String str2, int i10, MetaDetails metaDetails) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(Integer.valueOf(i10)).oZ7qYn().bJd1xA(str2, str2);
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadImageAsync_1() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        } else {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageAsync_1() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, imageView, null);
    }

    public void loadImageWithCustomPlaceHolder(ImageView imageView, String str, boolean z10, Object obj, Context context, String str2, B7.RFQ3AA8 rfq3aa8, MetaDetails metaDetails, boolean z11) {
        HomeUtils.d("loadImageWithCustomPlaceHolder with url " + str, false);
        if (isActivitydestroyed(context)) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(obj).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).zPJpxWz(obj).bJd1xA(str2, str2);
        if (z11) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.oZ7qYn();
        } else if (!z10) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.q1ORKN();
        }
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadImageWithCustomPlaceHolder() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        } else {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageWithCustomPlaceHolder() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, imageView, rfq3aa8);
    }

    public void loadImageWithOutCornerRadius(ImageView imageView, String str, boolean z10, Context context, String str2, Drawable drawable, B7.RFQ3AA8 rfq3aa8, MetaDetails metaDetails) {
        if (isActivitydestroyed(context)) {
            return;
        }
        HomeUtils.d("loadImageWithOutCornerRadious called with url " + str, false);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRZPJpxWz = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(drawable).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).bJd1xA(str2, str2).zPJpxWz(drawable);
        if (!z10) {
            c1237MY3jRZPJpxWz = c1237MY3jRZPJpxWz.q1ORKN();
        }
        String str3 = fsCaRAQgJwKsm.yDZAsZyjNwC;
        if (metaDetails == null || p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            paytmLogs_D("loadImageWithOutCornerRadius() : setting verticalIdentifier() else - " + metaDetails + str3 + str);
        } else {
            c1237MY3jRZPJpxWz.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageWithOutCornerRadius() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + str3 + str);
        }
        loadImageonBG(c1237MY3jRZPJpxWz, imageView, rfq3aa8);
    }

    public void loadImageWithPlaceHolder(ImageView imageView, String str, int i10, boolean z10, String str2, MetaDetails metaDetails) {
        loadImageWithPlaceHolder(imageView, str, i10, z10, imageView.getContext(), str2, metaDetails);
    }

    public static boolean isActivitydestroyed(Context context) {
        if (context == null) {
            return true;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            return activity.isFinishing() || activity.isDestroyed();
        }
        return false;
    }

    public void loadImageWithPlaceHolder(ImageView imageView, String str, int i10, boolean z10, Context context, String str2, MetaDetails metaDetails) {
        loadImageWithPlaceHolder(imageView, str, i10, z10, context, str2, epklhjf.MY3jR.aXYSYCVY(imageView.getContext(), R.drawable.picasso_default_placeholder), null, metaDetails);
    }

    @ExcludeFromJacocoGeneratedReport
    public static Drawable getCustomDrawable(Context context, String str, int i10, boolean z10) {
        if (z10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(SFSColorUtils.getParsedColor(str, context));
            if (i10 != -1) {
                gradientDrawable.setAlpha(i10);
            }
            gradientDrawable.setCornerRadius(HomeRevampV3.getWIDGET_CORNER_RADIUS());
            return gradientDrawable;
        }
        return getCustomDrawable(context, str, i10);
    }

    public void loadImageWithPlaceHolder(ImageView imageView, String str, int i10, boolean z10, Context context, String str2, Drawable drawable, B7.RFQ3AA8 rfq3aa8, MetaDetails metaDetails) {
        if (isActivitydestroyed(context)) {
            return;
        }
        HomeUtils.d("loadImageWithPlaceHolder called with url " + str, false);
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(drawable).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).oG3PNj(i10).zPJpxWz(drawable).bJd1xA(str2, str2);
        if (!z10) {
            c1237MY3jRBJd1xA = c1237MY3jRBJd1xA.q1ORKN();
        }
        if (metaDetails != null && !p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageWithPlaceHolder() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        } else {
            paytmLogs_D("loadImageWithPlaceHolder() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, imageView, rfq3aa8);
    }

    public void setBitmapDrawable(ImageView imageView, String str, String str2, MetaDetails metaDetails) {
        if (isActivitydestroyed(imageView)) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).pIeOLUO0(str).bJd1xA(str2, str2);
        if (metaDetails != null && !p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("setBitmapDrawable() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        } else {
            paytmLogs_D("setBitmapDrawable() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        }
        loadImageonBGWithBitmap(c1237MY3jRBJd1xA, new AnonymousClass2(imageView));
    }

    public static void loadBackgroundDrawableAsync(View view, Context context, int i10) {
        loadImageonBG(com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(Integer.valueOf(i10)), null, new AnonymousClass5(view));
    }

    public static void loadImageAsync(ImageView imageView, Context context, String str, String str2, Drawable drawable, MetaDetails metaDetails) {
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(drawable).oZ7qYn().bJd1xA(str2, str2);
        if (metaDetails != null && !p497q7.IJQvNt.aXYSYCVY(metaDetails.getVerticalIdentifier())) {
            c1237MY3jRBJd1xA.tV9jQB5(metaDetails.getVerticalIdentifier());
            paytmLogs_D("loadImageAsync_2() : setting verticalIdentifier() - " + metaDetails.getVerticalIdentifier() + " url - " + str);
        } else {
            paytmLogs_D("loadImageAsync_2() : setting verticalIdentifier() else - " + metaDetails + " url - " + str);
        }
        loadImageonBG(c1237MY3jRBJd1xA, imageView, null);
    }

    private static void paytmLogs_D(String str) {
    }
}
