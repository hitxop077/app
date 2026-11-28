package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public static HicDZW rjljd6i;
    public View aXYSYCVY;
    public String eLbhX59K;
    public final String eszJ2B0a;
    public String ivfTYNl;
    public String zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 2210;
    public static final int oZ7qYn = 2003;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends com.paytm.utility.permission.JQAVH {
        public final Activity eszJ2B0a;

        public AAnYcst(Activity activity) {
            this.eszJ2B0a = activity;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            ComponentCallbacks2 componentCallbacks2 = this.eszJ2B0a;
            if (componentCallbacks2 instanceof DuA2vx) {
                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                ((DuA2vx) componentCallbacks2).dismiss();
            }
            super.onCancelled();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            ComponentCallbacks2 componentCallbacks2 = this.eszJ2B0a;
            if (componentCallbacks2 instanceof DuA2vx) {
                Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                ((DuA2vx) componentCallbacks2).dismiss();
            }
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            HicDZW hicDZW = HicDZW.this;
            hicDZW.mTWLV(this.eszJ2B0a, hicDZW.eLbhX59K, HicDZW.this.zDWsfFRp, HicDZW.this.ivfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(Activity activity, String str, String str2) {
            this.aXYSYCVY = activity;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            HicDZW hicDZW = HicDZW.this;
            hicDZW.yxejkub(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, hicDZW.q1ORKN(drawable));
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            HicDZW.this.yxejkub(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return HicDZW.oZ7qYn;
        }

        public final HicDZW eszJ2B0a(String screenName) {
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            if (HicDZW.rjljd6i == null) {
                HicDZW.rjljd6i = new HicDZW(screenName, null);
            }
            HicDZW hicDZW = HicDZW.rjljd6i;
            Intrinsics.checkNotNull(hicDZW, "null cannot be cast to non-null type net.one97.paytm.recharge.common.utils.CJRBaseShareActionHandler");
            return hicDZW;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends com.paytm.utility.permission.JQAVH {
        public final Activity eszJ2B0a;

        public RFQ3AA8(Activity activity) {
            this.eszJ2B0a = activity;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            Activity activity = this.eszJ2B0a;
            if (activity != null) {
                HicDZW.this.rJCQt16(activity);
                ComponentCallbacks2 componentCallbacks2 = this.eszJ2B0a;
                if (componentCallbacks2 instanceof DuA2vx) {
                    Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                    ((DuA2vx) componentCallbacks2).dismiss();
                }
            }
            super.onCancelled();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            Activity activity = this.eszJ2B0a;
            if (activity != null) {
                HicDZW.this.rJCQt16(activity);
                ComponentCallbacks2 componentCallbacks2 = this.eszJ2B0a;
                if (componentCallbacks2 instanceof DuA2vx) {
                    Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type net.one97.paytm.IJRCSTProgressBarHandler");
                    ((DuA2vx) componentCallbacks2).dismiss();
                }
            }
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            HicDZW hicDZW = HicDZW.this;
            hicDZW.uYRSwDm(this.eszJ2B0a, hicDZW.zDWsfFRp, HicDZW.this.aXYSYCVY);
        }
    }

    public /* synthetic */ HicDZW(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final void jAM6dcNA(Activity activity, DialogInterface dialogInterface, int i10) {
        p497q7.VX4rr.rjljd6i(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mTWLV(Activity activity, String str, String str2, String str3) {
        if (activity == 0 || (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3))) {
            if (activity instanceof DuA2vx) {
                ((DuA2vx) activity).dismiss();
            }
        } else {
            if (!p497q7.VX4rr.dUI84() || p497q7.VX4rr.osx7Pl0E(activity)) {
                if (TextUtils.isEmpty(str3)) {
                    yxejkub(activity, str, str2, null);
                    return;
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(activity), str3, null, 2, null).gbFHS2(null, new LNd998w(activity, str, str2));
                    return;
                }
            }
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(activity, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, p451om.XbU7b.RECHARGES.getValue(), this.eszJ2B0a, "", new AAnYcst(activity));
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = str3;
        }
    }

    public final Bitmap q1ORKN(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 1;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void rJCQt16(final Activity activity) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setMessage(activity.getString(net.one97.paytm.recharge.Gyx10a.write_to_sdcard_permission_alert_msg));
            builder.setPositiveButton(activity.getString(net.one97.paytm.recharge.Gyx10a.action_settings), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.W7Cnq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    HicDZW.jAM6dcNA(activity, dialogInterface, i10);
                }
            });
            builder.setNegativeButton(activity.getString(net.one97.paytm.recharge.Gyx10a.cancel), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.GU39Hcg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    HicDZW.rtsRj(dialogInterface, i10);
                }
            });
            builder.show();
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    public final Uri uTIfLNK0(Context context, Bitmap cacheBmp) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheBmp, "cacheBmp");
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(net.one97.paytm.recharge.Gyx10a.title) + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        cacheBmp.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        Uri uriOZ7qYn = FileProvider.oZ7qYn(context, context.getApplicationContext().getPackageName() + ".provider", file);
        Intrinsics.checkNotNullExpressionValue(uriOZ7qYn, "getUriForFile(...)");
        return uriOZ7qYn;
    }

    public final void uYRSwDm(Activity activity, String str, View view) {
        if (activity == null || view == null) {
            return;
        }
        if (p497q7.VX4rr.dUI84() && !p497q7.VX4rr.osx7Pl0E(activity)) {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(activity, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, p451om.XbU7b.RECHARGES.getValue(), this.eszJ2B0a, "", new RFQ3AA8(activity));
            this.zDWsfFRp = str;
            this.aXYSYCVY = view;
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.SUBJECT", activity.getString(net.one97.paytm.recharge.Gyx10a.post_payment_share_subject));
            intent.putExtra("android.intent.extra.TEXT", str);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            view.draw(canvas);
            intent.putExtra("android.intent.extra.STREAM", uTIfLNK0(activity, bitmapCreateBitmap));
            Intent intentCreateChooser = Intent.createChooser(intent, activity.getString(net.one97.paytm.recharge.Gyx10a.post_payment_share_title));
            if (intentCreateChooser.resolveActivity(activity.getPackageManager()) != null) {
                activity.startActivity(intentCreateChooser);
            } else {
                Toast.makeText(activity, activity.getString(net.one97.paytm.recharge.Gyx10a.no_app_found), 1).show();
            }
        } catch (Exception e10) {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            aAnYcst.dUI84("Share: " + message);
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void yxejkub(Activity activity, String str, String str2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            String string = activity.getString(net.one97.paytm.recharge.Gyx10a.post_payment_share_subject);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                string = str;
            }
            intent.putExtra("android.intent.extra.SUBJECT", string);
            intent.putExtra("android.intent.extra.TEXT", str2);
            if (bitmap != null) {
                intent.putExtra("android.intent.extra.STREAM", uTIfLNK0(activity, bitmap));
            }
            Intent intentCreateChooser = Intent.createChooser(intent, string);
            if (intentCreateChooser.resolveActivity(activity.getPackageManager()) != null) {
                activity.startActivityForResult(intentCreateChooser, oZ7qYn);
                return;
            }
            Toast.makeText(activity, activity.getString(net.one97.paytm.recharge.Gyx10a.no_app_found), 1).show();
            if (activity instanceof DuA2vx) {
                ((DuA2vx) activity).dismiss();
            }
        } catch (Exception e10) {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            String message = e10.getMessage();
            aAnYcst.dUI84("Share: " + (message != null ? message : ""));
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
            if (activity instanceof DuA2vx) {
                ((DuA2vx) activity).dismiss();
            }
        }
    }

    public HicDZW(String str) {
        this.eszJ2B0a = str;
    }

    public static final void rtsRj(DialogInterface dialogInterface, int i10) {
    }
}
