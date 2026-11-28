package net.one97.paytm.landingpage.utils.croptool;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.R;
import p497q7.Lx1jI;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class CropImage {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ActivityResult extends CropImageView.AAnYcst implements Parcelable {
        public static final Parcelable.Creator<ActivityResult> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public ActivityResult[] newArray(int i10) {
                return new ActivityResult[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public ActivityResult createFromParcel(Parcel parcel) {
                return new ActivityResult(parcel);
            }
        }

        public ActivityResult(Uri uri, Uri uri2, Exception exc, float[] fArr, Rect rect, int i10, Rect rect2, int i11) {
            super(null, uri, null, uri2, exc, fArr, rect, rect2, i10, i11);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(zDWsfFRp(), i10);
            parcel.writeParcelable(dUI84(), i10);
            parcel.writeSerializable(eLbhX59K());
            parcel.writeFloatArray(eszJ2B0a());
            parcel.writeParcelable(aXYSYCVY(), i10);
            parcel.writeParcelable(oZ7qYn(), i10);
            parcel.writeInt(ivfTYNl());
            parcel.writeInt(osx7Pl0E());
        }

        public ActivityResult(Parcel parcel) {
            super(null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Exception) parcel.readSerializable(), parcel.createFloatArray(), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final CropImageOptions aXYSYCVY;
        public final Uri eszJ2B0a;

        public Intent aXYSYCVY(Context context, Class cls) {
            this.aXYSYCVY.eszJ2B0a();
            Intent intent = new Intent();
            intent.setClass(context, cls);
            Bundle bundle = new Bundle();
            bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", this.eszJ2B0a);
            bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", this.aXYSYCVY);
            intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
            return intent;
        }

        public MY3jR eLbhX59K(boolean z10) {
            this.aXYSYCVY.pLwVUFgf = z10;
            return this;
        }

        public Intent eszJ2B0a(Context context) {
            return aXYSYCVY(context, CropImageActivity.class);
        }

        public void ivfTYNl(Activity activity, boolean z10, boolean z11) {
            this.aXYSYCVY.eszJ2B0a();
            Intent intentEszJ2B0a = eszJ2B0a(activity);
            intentEszJ2B0a.putExtra("is_camera_needed", z10);
            intentEszJ2B0a.putExtra("is_gallery_neeedd", z11);
            activity.startActivityForResult(intentEszJ2B0a, 203);
        }

        public MY3jR zDWsfFRp(CropImageView.LNd998w lNd998w) {
            this.aXYSYCVY.zYD7SXW6 = lNd998w;
            return this;
        }

        public MY3jR(Uri uri) {
            this.eszJ2B0a = uri;
            this.aXYSYCVY = new CropImageOptions();
        }
    }

    public static List aXYSYCVY(Context context, PackageManager packageManager) {
        ArrayList arrayList = new ArrayList();
        Uri uriELbhX59K = eLbhX59K(context);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (uriELbhX59K != null) {
                intent2.putExtra("output", uriELbhX59K);
                if (VX4rr.oZ7qYn()) {
                    intent2.setFlags(1);
                }
            }
            arrayList.add(intent2);
        }
        return arrayList;
    }

    public static Intent dUI84(Context context, CharSequence charSequence, boolean z10, boolean z11, boolean z12) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        if (!qLLw0g(context) && z11) {
            arrayList.addAll(aXYSYCVY(context, packageManager));
        }
        List listZDWsfFRp = zDWsfFRp(packageManager, "android.intent.action.GET_CONTENT", z10);
        if (listZDWsfFRp.size() == 0) {
            listZDWsfFRp = zDWsfFRp(packageManager, "android.intent.action.PICK", z10);
        }
        if (z12) {
            arrayList.addAll(listZDWsfFRp);
        }
        if (arrayList.isEmpty()) {
            intent = new Intent();
        } else {
            intent = (Intent) arrayList.get(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, charSequence);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
        return intentCreateChooser;
    }

    public static Uri eLbhX59K(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        File file = new File(externalCacheDir.getPath(), "pickImageResult.jpeg");
        return VX4rr.oZ7qYn() ? FileProvider.oZ7qYn(context.getApplicationContext(), "net.one97.paytm.provider", file) : Uri.fromFile(file);
    }

    public static MY3jR eszJ2B0a(Uri uri) {
        return new MY3jR(uri);
    }

    public static Intent ivfTYNl(Activity activity, boolean z10, boolean z11) {
        return dUI84(activity, activity.getString(R.string.select_image), false, z10, z11);
    }

    public static Intent oZ7qYn(Context context, boolean z10) {
        return ivfTYNl((Activity) Activity.class.cast(context), z10, true);
    }

    public static Intent osx7Pl0E(Context context) {
        return oZ7qYn(context, true);
    }

    public static void q1ORKN(Activity activity) {
        activity.startActivityForResult(osx7Pl0E(activity), 200);
    }

    public static boolean qLLw0g(Context context) {
        return zPJpxWz(context, "android.permission.CAMERA") && context.checkSelfPermission("android.permission.CAMERA") != 0;
    }

    public static Uri rjljd6i(Context context, Intent intent) {
        String action;
        return (intent == null || intent.getData() == null || ((action = intent.getAction()) != null && action.equals("android.media.action.IMAGE_CAPTURE")) || intent.getData() == null) ? eLbhX59K(context) : intent.getData();
    }

    public static void uTIfLNK0(Activity activity, boolean z10, boolean z11) {
        activity.startActivityForResult(ivfTYNl(activity, z10, z11), 200);
    }

    public static List zDWsfFRp(PackageManager packageManager, String str, boolean z10) {
        ArrayList<Intent> arrayList = new ArrayList();
        Intent intent = str == "android.intent.action.GET_CONTENT" ? new Intent(str) : new Intent(str, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            arrayList.add(intent2);
        }
        if (!z10) {
            for (Intent intent3 : arrayList) {
                if (intent3.getComponent().getClassName().equals("com.android.documentsui.DocumentsActivity")) {
                    arrayList.remove(intent3);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static boolean zPJpxWz(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str2.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        return false;
    }
}
