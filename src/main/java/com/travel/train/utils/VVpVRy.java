package com.travel.train.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static String aXYSYCVY = "ResourceUtils";

    public static final void eLbhX59K(ImageView imageView, String str, boolean z10, String str2, W7Cnq5.MY3jR mY3jR) {
        Context context;
        String string;
        if (imageView == null || (context = imageView.getContext()) == null) {
            return;
        }
        L9.LNd998w lNd998wEszJ2B0a = SFMiYa.eszJ2B0a();
        if (lNd998wEszJ2B0a == null || (string = lNd998wEszJ2B0a.getAppManagerStringValue("travelcdnAndroidBaseUrl", context.getResources().getString(F9.W7Cnq5.cdn_base_url))) == null) {
            string = context.getResources().getString(F9.W7Cnq5.cdn_base_url);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        zDWsfFRp(imageView, eszJ2B0a.eszJ2B0a(context, z10, str2, str, mY3jR, string));
    }

    public static final void ivfTYNl(ImageView imageView, String imageName, boolean z10, boolean z11, W7Cnq5.MY3jR version) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(version, "version");
        eLbhX59K(imageView, imageName, z10, "train", version);
    }

    public static final void zDWsfFRp(ImageView imageView, String str) {
        Context context;
        Resources resources;
        Context context2;
        Resources resources2;
        Context context3;
        Resources resources3;
        Context context4;
        Resources resources4;
        String strReplace = str != null ? new Regex(" ").replace(str, "%20") : null;
        if (imageView != null && (context4 = imageView.getContext()) != null && (resources4 = context4.getResources()) != null) {
            resources4.getDisplayMetrics();
        }
        if (imageView != null && (context3 = imageView.getContext()) != null && (resources3 = context3.getResources()) != null) {
            resources3.getDisplayMetrics();
        }
        if (imageView != null && (context2 = imageView.getContext()) != null && (resources2 = context2.getResources()) != null) {
            resources2.getDisplayMetrics();
        }
        if (imageView != null && (context = imageView.getContext()) != null && (resources = context.getResources()) != null) {
            resources.getDisplayMetrics();
        }
        if (imageView != null) {
            imageView.getHeight();
        }
        if (imageView != null) {
            imageView.getWidth();
        }
        if (imageView != null) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context applicationContext = imageView.getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(applicationContext), strReplace, null, 2, null).uTIfLNK0(B7.N1vNRFSd.PREFER_RGB_565).ivfTYNl(B7.AAnYcst.RESOURCE_DISK_CACHE).bJd1xA("TRAVEL_HOME", aXYSYCVY).rjljd6i().dUI84().gbFHS2(imageView, new MY3jR(str));
        }
    }

    public final String aXYSYCVY(Context context) {
        String string = context.getString(F9.W7Cnq5.travel_cdn_denstiy);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String eszJ2B0a(Context context, boolean z10, String str, String str2, W7Cnq5.MY3jR mY3jR, String str3) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str3).buildUpon();
            NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
            String lowerCase = mY3jR.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            builderBuildUpon.appendEncodedPath(lowerCase);
            if (z10) {
                builderBuildUpon.appendEncodedPath("vector");
                builderBuildUpon.appendEncodedPath(str);
                builderBuildUpon.appendEncodedPath(str2);
                return builderBuildUpon.build().toString();
            }
            builderBuildUpon.appendEncodedPath("non-vector");
            builderBuildUpon.appendEncodedPath(str);
            builderBuildUpon.appendEncodedPath(aXYSYCVY(context));
            builderBuildUpon.appendEncodedPath(str2);
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return str3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
        }
    }
}
