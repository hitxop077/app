package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Objects;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final PorterDuff.Mode qLLw0g = PorterDuff.Mode.SRC_IN;
    public Object aXYSYCVY;
    public ColorStateList dUI84;
    public byte[] eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public PorterDuff.Mode oZ7qYn;
    public int osx7Pl0E;
    public String rjljd6i;
    public Parcelable zDWsfFRp;
    public String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Icon eszJ2B0a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static Icon eszJ2B0a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int aXYSYCVY(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return RFQ3AA8.eszJ2B0a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        public static String eLbhX59K(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return RFQ3AA8.aXYSYCVY(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        public static IconCompat eszJ2B0a(Object obj) {
            HicDZW.dUI84(obj);
            int iZDWsfFRp = zDWsfFRp(obj);
            if (iZDWsfFRp == 2) {
                return IconCompat.qLLw0g(null, eLbhX59K(obj), aXYSYCVY(obj));
            }
            if (iZDWsfFRp == 4) {
                return IconCompat.oZ7qYn(ivfTYNl(obj));
            }
            if (iZDWsfFRp == 6) {
                return IconCompat.ivfTYNl(ivfTYNl(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.aXYSYCVY = obj;
            return iconCompat;
        }

        public static Uri ivfTYNl(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return RFQ3AA8.zDWsfFRp(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        public static Icon osx7Pl0E(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.eszJ2B0a) {
                case -1:
                    return (Icon) iconCompat.aXYSYCVY;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.aXYSYCVY);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.uYRSwDm(), iconCompat.ivfTYNl);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.aXYSYCVY, iconCompat.ivfTYNl, iconCompat.osx7Pl0E);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.aXYSYCVY);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.zDWsfFRp((Bitmap) iconCompat.aXYSYCVY, false)) : AAnYcst.eszJ2B0a((Bitmap) iconCompat.aXYSYCVY);
                    break;
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        iconCreateWithBitmap = LNd998w.eszJ2B0a(iconCompat.rJCQt16());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.rJCQt16());
                        }
                        InputStream inputStreamJAM6dcNA = iconCompat.jAM6dcNA(context);
                        if (inputStreamJAM6dcNA == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.rJCQt16());
                        }
                        if (i10 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.zDWsfFRp(BitmapFactory.decodeStream(inputStreamJAM6dcNA), false));
                        } else {
                            iconCreateWithBitmap = AAnYcst.eszJ2B0a(BitmapFactory.decodeStream(inputStreamJAM6dcNA));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.dUI84;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.oZ7qYn;
            if (mode != IconCompat.qLLw0g) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }

        public static int zDWsfFRp(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return RFQ3AA8.eLbhX59K(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException unused) {
                Objects.toString(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                Objects.toString(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                Objects.toString(obj);
                return -1;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static String aXYSYCVY(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        public static int eLbhX59K(Object obj) {
            return ((Icon) obj).getType();
        }

        public static int eszJ2B0a(Object obj) {
            return ((Icon) obj).getResId();
        }

        public static Uri zDWsfFRp(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    public IconCompat() {
        this.eszJ2B0a = -1;
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
        this.dUI84 = null;
        this.oZ7qYn = qLLw0g;
        this.rjljd6i = null;
    }

    public static String c1pvtY(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public static IconCompat dUI84(Bitmap bitmap) {
        wodoxfe.LNd998w.eLbhX59K(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.aXYSYCVY = bitmap;
        return iconCompat;
    }

    public static IconCompat eLbhX59K(Icon icon) {
        return MY3jR.eszJ2B0a(icon);
    }

    public static IconCompat ivfTYNl(Uri uri) {
        wodoxfe.LNd998w.eLbhX59K(uri);
        return osx7Pl0E(uri.toString());
    }

    public static IconCompat oZ7qYn(Uri uri) {
        wodoxfe.LNd998w.eLbhX59K(uri);
        return rjljd6i(uri.toString());
    }

    public static IconCompat osx7Pl0E(String str) {
        wodoxfe.LNd998w.eLbhX59K(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.aXYSYCVY = str;
        return iconCompat;
    }

    public static IconCompat qLLw0g(Resources resources, String str, int i10) {
        wodoxfe.LNd998w.eLbhX59K(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.ivfTYNl = i10;
        if (resources != null) {
            try {
                iconCompat.aXYSYCVY = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.aXYSYCVY = str;
        }
        iconCompat.zPJpxWz = str;
        return iconCompat;
    }

    public static IconCompat rjljd6i(String str) {
        wodoxfe.LNd998w.eLbhX59K(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.aXYSYCVY = str;
        return iconCompat;
    }

    public static Resources yxejkub(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String.format("Unable to find pkg=%s for icon", str);
            return null;
        }
    }

    public static Bitmap zDWsfFRp(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(SFMiYa.QR_KEY_BLACK);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat zPJpxWz(Context context, int i10) {
        wodoxfe.LNd998w.eLbhX59K(context);
        return qLLw0g(context.getResources(), context.getPackageName(), i10);
    }

    public void aXYSYCVY(Context context) {
        Object obj;
        int identifier;
        if (this.eszJ2B0a != 2 || (obj = this.aXYSYCVY) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(SFMiYa.COLON)) {
            String str2 = str.split(SFMiYa.COLON, -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(SFMiYa.COLON, -1)[0];
            if ("0_resource_name_obfuscated".equals(str4) || this.ivfTYNl == (identifier = yxejkub(context, uYRSwDm()).getIdentifier(str4, str3, str5))) {
                return;
            }
            this.ivfTYNl = identifier;
        }
    }

    public Icon bsO5Vo() {
        return sMxPLer(null);
    }

    public void eszJ2B0a(Intent intent, Drawable drawable, Context context) {
        Bitmap bitmapCopy;
        aXYSYCVY(context);
        int i10 = this.eszJ2B0a;
        if (i10 == 1) {
            bitmapCopy = (Bitmap) this.aXYSYCVY;
            if (drawable != null) {
                bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), true);
            }
        } else if (i10 == 2) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(uYRSwDm(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(contextCreatePackageContext, this.ivfTYNl));
                    return;
                }
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(contextCreatePackageContext, this.ivfTYNl);
                if (drawableOsx7Pl0E.getIntrinsicWidth() <= 0 || drawableOsx7Pl0E.getIntrinsicHeight() <= 0) {
                    int launcherLargeIconSize = ((ActivityManager) contextCreatePackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                    bitmapCopy = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCopy = Bitmap.createBitmap(drawableOsx7Pl0E.getIntrinsicWidth(), drawableOsx7Pl0E.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                }
                drawableOsx7Pl0E.setBounds(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                drawableOsx7Pl0E.draw(new Canvas(bitmapCopy));
            } catch (PackageManager.NameNotFoundException e10) {
                throw new IllegalArgumentException("Can't find package " + this.aXYSYCVY, e10);
            }
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
            bitmapCopy = zDWsfFRp((Bitmap) this.aXYSYCVY, true);
        }
        if (drawable != null) {
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmapCopy));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmapCopy);
    }

    public InputStream jAM6dcNA(Context context) {
        Uri uriRJCQt16 = rJCQt16();
        String scheme = uriRJCQt16.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriRJCQt16);
            } catch (Exception unused) {
                uriRJCQt16.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.aXYSYCVY));
        } catch (FileNotFoundException unused2) {
            uriRJCQt16.toString();
            return null;
        }
    }

    public int mTWLV() {
        int i10 = this.eszJ2B0a;
        return i10 == -1 ? MY3jR.zDWsfFRp(this.aXYSYCVY) : i10;
    }

    public Bundle n84TFkA9() {
        Bundle bundle = new Bundle();
        switch (this.eszJ2B0a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.aXYSYCVY);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.aXYSYCVY);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.aXYSYCVY);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.aXYSYCVY);
                break;
        }
        bundle.putInt("type", this.eszJ2B0a);
        bundle.putInt("int1", this.ivfTYNl);
        bundle.putInt("int2", this.osx7Pl0E);
        bundle.putString("string1", this.zPJpxWz);
        ColorStateList colorStateList = this.dUI84;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.oZ7qYn;
        if (mode != qLLw0g) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    public void oyaOvpOs(boolean z10) {
        this.rjljd6i = this.oZ7qYn.name();
        switch (this.eszJ2B0a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.zDWsfFRp = (Parcelable) this.aXYSYCVY;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.zDWsfFRp = (Parcelable) this.aXYSYCVY;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.aXYSYCVY;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.eLbhX59K = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.eLbhX59K = ((String) this.aXYSYCVY).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.eLbhX59K = (byte[]) this.aXYSYCVY;
                return;
            case 4:
            case 6:
                this.eLbhX59K = this.aXYSYCVY.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bitmap q1ORKN() {
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            Object obj = this.aXYSYCVY;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.aXYSYCVY;
        }
        if (i10 == 5) {
            return zDWsfFRp((Bitmap) this.aXYSYCVY, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public Uri rJCQt16() {
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            return MY3jR.ivfTYNl(this.aXYSYCVY);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.aXYSYCVY);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public void rtsRj() {
        this.oZ7qYn = PorterDuff.Mode.valueOf(this.rjljd6i);
        switch (this.eszJ2B0a) {
            case -1:
                Parcelable parcelable = this.zDWsfFRp;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.aXYSYCVY = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.zDWsfFRp;
                if (parcelable2 != null) {
                    this.aXYSYCVY = parcelable2;
                    return;
                }
                byte[] bArr = this.eLbhX59K;
                this.aXYSYCVY = bArr;
                this.eszJ2B0a = 3;
                this.ivfTYNl = 0;
                this.osx7Pl0E = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.eLbhX59K, Charset.forName("UTF-16"));
                this.aXYSYCVY = str;
                if (this.eszJ2B0a == 2 && this.zPJpxWz == null) {
                    this.zPJpxWz = str.split(SFMiYa.COLON, -1)[0];
                    return;
                }
                return;
            case 3:
                this.aXYSYCVY = this.eLbhX59K;
                return;
        }
    }

    public Icon sMxPLer(Context context) {
        return MY3jR.osx7Pl0E(this, context);
    }

    public String toString() {
        if (this.eszJ2B0a == -1) {
            return String.valueOf(this.aXYSYCVY);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(c1pvtY(this.eszJ2B0a));
        switch (this.eszJ2B0a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.aXYSYCVY).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.aXYSYCVY).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.zPJpxWz);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(uTIfLNK0())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.ivfTYNl);
                if (this.osx7Pl0E != 0) {
                    sb2.append(" off=");
                    sb2.append(this.osx7Pl0E);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.aXYSYCVY);
                break;
        }
        if (this.dUI84 != null) {
            sb2.append(" tint=");
            sb2.append(this.dUI84);
        }
        if (this.oZ7qYn != qLLw0g) {
            sb2.append(" mode=");
            sb2.append(this.oZ7qYn);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public int uTIfLNK0() {
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            return MY3jR.aXYSYCVY(this.aXYSYCVY);
        }
        if (i10 == 2) {
            return this.ivfTYNl;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String uYRSwDm() {
        int i10 = this.eszJ2B0a;
        if (i10 == -1) {
            return MY3jR.eLbhX59K(this.aXYSYCVY);
        }
        if (i10 == 2) {
            String str = this.zPJpxWz;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.aXYSYCVY).split(SFMiYa.COLON, -1)[0] : this.zPJpxWz;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public IconCompat(int i10) {
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
        this.dUI84 = null;
        this.oZ7qYn = qLLw0g;
        this.rjljd6i = null;
        this.eszJ2B0a = i10;
    }
}
