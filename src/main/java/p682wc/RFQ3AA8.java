package p682wc;

import Mp.HicDZW;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackPreferenceUtility;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final float aXYSYCVY(Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return TypedValue.applyDimension(1, f10, resources.getDisplayMetrics());
    }

    public final void dUI84(boolean z10) {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.getPref(applicationContext).eImdmIyv("points_active", z10, false);
    }

    public final long eLbhX59K(String dateFormat, String dateString) {
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        try {
            Date date = new SimpleDateFormat(dateFormat, Locale.getDefault()).parse(dateString);
            if (date != null) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public final String eszJ2B0a(String txnDate, String currentFormat, String expectedFormat) {
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        Intrinsics.checkNotNullParameter(currentFormat, "currentFormat");
        Intrinsics.checkNotNullParameter(expectedFormat, "expectedFormat");
        try {
            String str = new SimpleDateFormat(expectedFormat).format(new SimpleDateFormat(currentFormat).parse(txnDate));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return txnDate;
        }
    }

    public final boolean ivfTYNl() {
        CashbackPreferenceUtility.Companion companion = CashbackPreferenceUtility.INSTANCE;
        Context applicationContext = N1vNRFSd.eLbhX59K().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getPref(applicationContext).qLLw0g("points_active", false, false);
    }

    public final void oZ7qYn(String subject, String body, Uri bmpUri, String title, Context context) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(bmpUri, "bmpUri");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/png");
        intent.putExtra("android.intent.extra.SUBJECT", subject);
        intent.putExtra("android.intent.extra.TEXT", body);
        intent.putExtra("android.intent.extra.STREAM", bmpUri);
        Intent intentCreateChooser = Intent.createChooser(intent, title);
        if (intentCreateChooser.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateChooser);
        } else {
            Toast.makeText(context, context.getString(HicDZW.no_app_found), 1).show();
        }
    }

    public final Uri osx7Pl0E(Context context, Bitmap cacheBmp) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheBmp, "cacheBmp");
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(HicDZW.title) + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        cacheBmp.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        Uri uriOZ7qYn = FileProvider.oZ7qYn(context, N1vNRFSd.eLbhX59K().getApplicationId() + ".provider", file);
        Intrinsics.checkNotNullExpressionValue(uriOZ7qYn, "getUriForFile(...)");
        return uriOZ7qYn;
    }

    public final Bitmap rjljd6i(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final String zDWsfFRp(String date) throws ParseException {
        Intrinsics.checkNotNullParameter(date, "date");
        Date date2 = new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).parse(date);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date2);
        calendar.set(1, Calendar.getInstance().get(1));
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = Calendar.getInstance();
        calendar3.add(5, -1);
        if (Intrinsics.areEqual(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar2.getTime()), new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar.getTime()))) {
            return "Today, " + eszJ2B0a(date, "dd MMM, hh:mm a", "hh:mm a");
        }
        if (!Intrinsics.areEqual(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar3.getTime()), new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar.getTime()))) {
            return eszJ2B0a(date, "dd MMM yyyy", "EEEE, dd MMM yyyy");
        }
        return "Yesterday, " + eszJ2B0a(date, "dd MMM, hh:mm a", "hh:mm a");
    }
}
