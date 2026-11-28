package com.paytmbank.imageupload.croptool;

import S8.H8UuVVi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class d {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final e aXYSYCVY = new e();
        public String eLbhX59K;
        public final Uri eszJ2B0a;

        public MY3jR(Uri uri) {
            this.eszJ2B0a = uri;
        }

        public Intent aXYSYCVY(Context context, Class cls) {
            this.aXYSYCVY.eszJ2B0a();
            Intent intent = new Intent();
            intent.setClass(context, cls);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(this.eLbhX59K)) {
                intent.putExtra("CROP_IMAGE_FILE_PATH", this.eLbhX59K);
            }
            bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", this.eszJ2B0a);
            bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", this.aXYSYCVY);
            intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
            return intent;
        }

        public MY3jR eLbhX59K(PBCropImageView.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY.zYD7SXW6 = rfq3aa8;
            return this;
        }

        public Intent eszJ2B0a(Context context) {
            return aXYSYCVY(context, CropImageActivity.class);
        }

        public void ivfTYNl(Activity activity, int i10) {
            this.aXYSYCVY.eszJ2B0a();
            activity.startActivityForResult(eszJ2B0a(activity), i10);
        }

        public MY3jR zDWsfFRp(String str) {
            this.eLbhX59K = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class b extends PBCropImageView.MY3jR implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }
        }

        public b(Uri uri, Uri uri2, Exception exc, float[] fArr, Rect rect, int i10, Rect rect2, int i11) {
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

        public b(Parcel parcel) {
            super(null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), null, (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Exception) parcel.readSerializable(), parcel.createFloatArray(), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        }
    }

    public static Uri aXYSYCVY(Context context, Intent intent) {
        String action;
        return (intent == null || intent.getData() == null || ((action = intent.getAction()) != null && action.equals("android.media.action.IMAGE_CAPTURE")) || intent.getData() == null) ? eszJ2B0a(context) : intent.getData();
    }

    public static MY3jR eLbhX59K(Uri uri) {
        return new MY3jR(uri);
    }

    public static Uri eszJ2B0a(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        File file = new File(externalCacheDir.getPath(), "pickImageResult.jpeg");
        if (!H8UuVVi.eszJ2B0a.eszJ2B0a()) {
            return Uri.fromFile(file);
        }
        return FileProvider.oZ7qYn(context.getApplicationContext(), com.paytmbank.upgradeKyc.AAnYcst.eszJ2B0a.aXYSYCVY() + ".provider", file);
    }

    public static boolean ivfTYNl(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str2.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean osx7Pl0E(Context context) {
        return ivfTYNl(context, "android.permission.CAMERA") && context.checkSelfPermission("android.permission.CAMERA") != 0;
    }

    public static b zDWsfFRp(Intent intent) {
        if (intent != null) {
            return (b) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT");
        }
        return null;
    }
}
