package p587t7;

import Ac.HicDZW;
import B7.AAnYcst;
import B7.LNd998w;
import B7.N1vNRFSd;
import B7.RFQ3AA8;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Db8eU7XV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static String aXYSYCVY = "https://webappsstatic.paytm.com/growth/assets/cb/";
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: t7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2258MY3jR implements RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public C2258MY3jR(String str, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            if (lNd998w != null) {
                lNd998w.name();
            }
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.onSuccess(drawable, lNd998w);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Objects.toString(exc);
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            if (rfq3aa8 != null) {
                rfq3aa8.onError(exc);
            }
        }
    }

    public final void aXYSYCVY(String contentName, Context context, Integer num, RFQ3AA8 imageCallback) {
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageCallback, "imageCallback");
        String str = aXYSYCVY;
        if (str == null || str.length() == 0) {
            return;
        }
        MY3jR mY3jR = eszJ2B0a;
        mY3jR.zDWsfFRp(mY3jR.eszJ2B0a(contentName, context), null, num, imageCallback, context);
    }

    public final void eLbhX59K(String contentName, ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        String str = aXYSYCVY;
        if (str == null || str.length() == 0 || imageView.getContext() == null) {
            return;
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strEszJ2B0a = eszJ2B0a(contentName, context);
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        zDWsfFRp(strEszJ2B0a, imageView, num, null, context2);
    }

    public final String eszJ2B0a(String contentName, Context context) {
        String string;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            string = context.getString(Db8eU7XV.cdn_resolution);
        } catch (Exception e10) {
            Resources resources = context.getResources();
            Integer numValueOf = (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Integer.valueOf(displayMetrics.densityDpi);
            HicDZW.zDWsfFRp(new Exception("CDN resolution not found for denisty " + numValueOf + ". Hence the exception " + e10.getMessage()));
            string = "2x";
        }
        return aXYSYCVY + string + "/" + contentName;
    }

    public final void zDWsfFRp(String str, ImageView imageView, Integer num, RFQ3AA8 rfq3aa8, Context context) {
        if (context != null) {
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null).aB0u11(num).uTIfLNK0(N1vNRFSd.PREFER_RGB_565).ivfTYNl(AAnYcst.RESOURCE_DISK_CACHE).bJd1xA("UTILITY", "AppCdnImageHandler").rjljd6i().dUI84().gbFHS2(imageView, new C2258MY3jR(str, rfq3aa8));
        }
    }
}
