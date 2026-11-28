package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import androidx.core.content.FileProvider;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.InternationalUserConfig;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.utilitycommon.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class f {
    public static final f eszJ2B0a = new f();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/utilitycommon/f$a", "Lcom/google/gson/reflect/TypeToken;", "Lcom/paytmbank/walletnew/AX5tPR;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<InternationalUserConfig> {
    }

    public static final boolean dUI84() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static final InternationalUserConfig eLbhX59K() {
        return (InternationalUserConfig) new Gson().fromJson(P2bListenerProvider.INSTANCE.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_INTERNATIONAL_USER_CONFIG, AddMoneyConstants.AM_INTERNATIONAL_USER_CONFIG), new a().getType());
    }

    public static final void ivfTYNl(JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.dismiss();
        activity.finish();
    }

    public static final Uri oZ7qYn(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return dUI84() ? eszJ2B0a.osx7Pl0E(context, bitmap) : eszJ2B0a.aXYSYCVY(context, bitmap);
    }

    public static final void zDWsfFRp(final Activity activity, String msg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(msg, "msg");
        final JmXmcSi jmXmcSi = new JmXmcSi(activity);
        jmXmcSi.eszJ2B0a();
        jmXmcSi.zDWsfFRp(msg);
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, activity.getString(KOcix7AQ.p2b_ok_text), new View.OnClickListener() { // from class: o9.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.ivfTYNl(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    public final Uri aXYSYCVY(Context context, Bitmap bitmap) throws IOException {
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(KOcix7AQ.title) + System.currentTimeMillis() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        return FileProvider.oZ7qYn(context, P2bListenerProvider.INSTANCE.getP2bInteractionListener().getApplicationId() + ".provider", file);
    }

    public final Bitmap eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final Uri osx7Pl0E(Context context, Bitmap bitmap) throws IOException {
        String str = context.getString(KOcix7AQ.title) + System.currentTimeMillis() + ".png";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        if (outputStreamOpenOutputStream != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream);
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                    throw th3;
                }
            }
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        if (uriInsert != null) {
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        return uriInsert;
    }
}
