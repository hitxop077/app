package net.one97.paytm.referral.utility;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str, Context context, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = context;
            this.eLbhX59K = i10;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            Uri uriZPJpxWz;
            if (bitmap != null) {
                uriZPJpxWz = Lx1jI.eszJ2B0a.zPJpxWz(bitmap, this.aXYSYCVY);
            } else {
                uriZPJpxWz = null;
            }
            Lx1jI.eszJ2B0a.q1ORKN(uriZPJpxWz, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Lx1jI.eszJ2B0a.q1ORKN(null, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ Context zDWsfFRp;

        public MY3jR(String str, String str2, String str3, Context context, String str4, String str5) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = str3;
            this.zDWsfFRp = context;
            this.ivfTYNl = str4;
            this.osx7Pl0E = str5;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            try {
                if (bitmap == null) {
                    Lx1jI.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
                    return;
                }
                Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                Uri uriZPJpxWz = lx1jI.zPJpxWz(bitmap, this.zDWsfFRp);
                if (uriZPJpxWz == null) {
                    lx1jI.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
                    return;
                }
                String strReplace = StringsKt.replace(this.ivfTYNl, ku.XbU7b.ANY_NON_NULL_MARKER, "", true);
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.putExtra("android.intent.extra.STREAM", uriZPJpxWz);
                intent.putExtra("jid", strReplace + "@s.whatsapp.net");
                intent.putExtra("android.intent.extra.TEXT", this.osx7Pl0E);
                intent.setAction("android.intent.action.SEND");
                intent.setPackage("com.whatsapp");
                intent.setType("image/png");
                intent.addFlags(268435456);
                this.zDWsfFRp.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Lx1jI.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            } catch (NullPointerException unused2) {
                Lx1jI.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Lx1jI.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    public final void bsO5Vo(String str, String str2, String str3, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strQLLw0g = qLLw0g(str);
            if (str3 == null) {
                str3 = "";
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str3));
            intent.putExtra("sms_body", strQLLw0g);
            intent.putExtra("android.intent.extra.TEXT", strQLLw0g);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void c1pvtY(String str, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (osx7Pl0E("com.whatsapp", context)) {
            jAM6dcNA(qLLw0g(str), uri, context, 3);
        }
    }

    public final void dUI84(String str, String imageUrl, String str2, Context context) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        String strQLLw0g = qLLw0g(str);
        String str3 = str2 == null ? "" : str2;
        if (!osx7Pl0E("com.whatsapp", context)) {
            bsO5Vo(str, imageUrl, str2, context);
        } else if (StringsKt.isBlank(imageUrl)) {
            zDWsfFRp(str, imageUrl, str2, context);
        } else {
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null).aXYSYCVY().gbFHS2(null, new MY3jR(str, imageUrl, str2, context, str3, strQLLw0g));
        }
    }

    public final void ivfTYNl(String str, Uri uri, String str2, Context context) {
        String strQLLw0g = qLLw0g(str);
        String str3 = str2 == null ? "" : str2;
        if (!StringsKt.startsWith$default(str3, "+91", false, 2, (Object) null)) {
            c1pvtY(str, context, uri);
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            String str4 = "https://api.whatsapp.com/send?phone=" + str3 + "&text=" + URLEncoder.encode(strQLLw0g, "UTF-8");
            intent.setPackage("com.whatsapp");
            intent.setData(Uri.parse(str4));
            intent.setFlags(268435456);
            if (intent.resolveActivity(packageManager) != null) {
                context.startActivity(intent);
            }
        } catch (Exception unused) {
            bsO5Vo(str, null, str2, context);
        }
    }

    public final void jAM6dcNA(String str, Uri uri, Context context, int i10) {
        if (uri == null) {
            q1ORKN(null, str, context, i10);
        } else {
            q1ORKN(uri, str, context, i10);
        }
    }

    public final void mTWLV(String str, Context context, String imageUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        try {
            rJCQt16(qLLw0g(str), imageUrl, context, 0);
        } catch (Exception e10) {
            p497q7.Lx1jI.cSLNcU("referral_more_share_image_url", e10.getMessage());
        }
    }

    public final void n84TFkA9(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strQLLw0g = qLLw0g(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.setData(Uri.parse("sms:"));
            intent.putExtra("sms_body", strQLLw0g);
            context.startActivity(intent);
        } catch (Exception e10) {
            p497q7.Lx1jI.cSLNcU("referral_sms", e10.getMessage());
        }
    }

    public final void oZ7qYn(String str, Uri uri, String str2, Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strQLLw0g = qLLw0g(str);
        String str3 = str2 == null ? "" : str2;
        if (!osx7Pl0E("com.whatsapp", context)) {
            bsO5Vo(str, null, str2, context);
            return;
        }
        try {
            if (uri == null || z10) {
                ivfTYNl(str, uri, str2, context);
                return;
            }
            String strReplace = StringsKt.replace(str3, ku.XbU7b.ANY_NON_NULL_MARKER, "", true);
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("jid", strReplace + "@s.whatsapp.net");
            intent.putExtra("android.intent.extra.TEXT", strQLLw0g);
            intent.setAction("android.intent.action.SEND");
            intent.setPackage("com.whatsapp");
            intent.setType("image/png");
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
            ivfTYNl(str, uri, str2, context);
        }
    }

    public final boolean osx7Pl0E(String uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            packageManager.getPackageInfo(uri, 0);
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public final void oyaOvpOs(Context context, String message, String phone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(phone, "phone");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW");
            String str = "https://api.whatsapp.com/send?phone=" + phone + "&text=" + URLEncoder.encode(message, "UTF-8");
            intent.setPackage("com.whatsapp");
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            if (intent.resolveActivity(packageManager) != null) {
                context.startActivity(intent);
            }
        } catch (Exception unused) {
            rtsRj(context, message, phone);
        }
    }

    public final void q1ORKN(Uri uri, String str, Context context, int i10) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(268435456);
            intent.setType(uri != null ? "image/*" : "text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            if (uri != null) {
                intent.putExtra("android.intent.extra.STREAM", uri);
            }
            if (i10 == 1) {
                intent.setPackage("com.twitter.android");
            } else if (i10 == 3) {
                intent.setPackage("com.whatsapp");
            }
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final String qLLw0g(String str) {
        return str == null ? "" : str;
    }

    public final void rJCQt16(String str, String str2, Context context, int i10) {
        if (StringsKt.isBlank(str2)) {
            q1ORKN(null, str, context, i10);
        } else {
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), str2, null, 2, null).aXYSYCVY().gbFHS2(null, new AAnYcst(str, context, i10));
        }
    }

    public final Uri rjljd6i(Bitmap bmp, Context context) {
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        Intrinsics.checkNotNullParameter(context, "context");
        return zPJpxWz(bmp, context);
    }

    public final void rtsRj(Context context, String shareMessage, String number) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareMessage, "shareMessage");
        Intrinsics.checkNotNullParameter(number, "number");
        try {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + number));
            intent.putExtra("sms_body", shareMessage);
            intent.putExtra("android.intent.extra.TEXT", shareMessage);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public final void sMxPLer(String str, Context context, String imageUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        if (osx7Pl0E("com.whatsapp", context)) {
            rJCQt16(qLLw0g(str), imageUrl, context, 3);
        }
    }

    public final void uTIfLNK0(Context context, String sanitizedNumber, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sanitizedNumber, "sanitizedNumber");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            if (osx7Pl0E("com.whatsapp", context)) {
                oyaOvpOs(context, message, sanitizedNumber);
            } else {
                rtsRj(context, message, sanitizedNumber);
            }
        } catch (Exception unused) {
        }
    }

    public final void uYRSwDm(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strQLLw0g = qLLw0g(str);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", strQLLw0g);
            intent.setType("text/plain");
            Intent intentCreateChooser = Intent.createChooser(intent, "Share via");
            intentCreateChooser.setFlags(268435456);
            context.startActivity(intentCreateChooser);
        } catch (Exception e10) {
            p497q7.Lx1jI.cSLNcU("referral_more_share", e10.getMessage());
        }
    }

    public final void yxejkub(String str, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            q1ORKN(uri, qLLw0g(str), context, 0);
        } catch (Exception e10) {
            p497q7.Lx1jI.cSLNcU("referral_more_share_image", e10.getMessage());
        }
    }

    public final void zDWsfFRp(String str, String str2, String str3, Context context) {
        String strQLLw0g = qLLw0g(str);
        String str4 = str3 == null ? "" : str3;
        if (!StringsKt.startsWith$default(str4, "+91", false, 2, (Object) null)) {
            sMxPLer(str, context, str2);
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            String str5 = "https://api.whatsapp.com/send?phone=" + str4 + "&text=" + URLEncoder.encode(strQLLw0g, "UTF-8");
            intent.setPackage("com.whatsapp");
            intent.setData(Uri.parse(str5));
            intent.setFlags(268435456);
            if (intent.resolveActivity(packageManager) != null) {
                context.startActivity(intent);
            }
        } catch (Exception unused) {
            bsO5Vo(str, str2, str3, context);
        }
    }

    public final Uri zPJpxWz(Bitmap bitmap, Context context) {
        try {
            File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_image_" + ZQB7k.eszJ2B0a.ivfTYNl() + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
            fileOutputStream.close();
            return FileProvider.oZ7qYn(context, context.getPackageName() + ".provider", file);
        } catch (IOException unused) {
            return null;
        }
    }
}
