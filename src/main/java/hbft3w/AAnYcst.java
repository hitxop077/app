package hbft3w;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.QLaNltKD;
import com.airbnb.lottie.RFQ3AA8;
import easypay.manager.Constants;
import j05nfv3.Bv3FS;
import j05nfv3.XbU7b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public static final Object ivfTYNl = new Object();
    public final String aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public final Map zDWsfFRp;

    public AAnYcst(Drawable.Callback callback, String str, RFQ3AA8 rfq3aa8, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.aXYSYCVY = str;
        } else {
            this.aXYSYCVY = str + '/';
        }
        this.zDWsfFRp = map;
        zDWsfFRp(rfq3aa8);
        if (callback instanceof View) {
            this.eszJ2B0a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.eszJ2B0a = null;
        }
    }

    public boolean aXYSYCVY(Context context) {
        if (context == null) {
            return this.eszJ2B0a == null;
        }
        if (this.eszJ2B0a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.eszJ2B0a;
    }

    public final Bitmap eLbhX59K(String str, Bitmap bitmap) {
        synchronized (ivfTYNl) {
            ((QLaNltKD) this.zDWsfFRp.get(str)).dUI84(bitmap);
        }
        return bitmap;
    }

    public Bitmap eszJ2B0a(String str) {
        QLaNltKD qLaNltKD = (QLaNltKD) this.zDWsfFRp.get(str);
        if (qLaNltKD == null) {
            return null;
        }
        Bitmap bitmapAXYSYCVY = qLaNltKD.aXYSYCVY();
        if (bitmapAXYSYCVY != null) {
            return bitmapAXYSYCVY;
        }
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            Bitmap bitmapEszJ2B0a = rfq3aa8.eszJ2B0a(qLaNltKD);
            if (bitmapEszJ2B0a != null) {
                eLbhX59K(str, bitmapEszJ2B0a);
            }
            return bitmapEszJ2B0a;
        }
        Context context = this.eszJ2B0a;
        if (context == null) {
            return null;
        }
        String strELbhX59K = qLaNltKD.eLbhX59K();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
        if (strELbhX59K.startsWith("data:") && strELbhX59K.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strELbhX59K.substring(strELbhX59K.indexOf(44) + 1), 0);
                return eLbhX59K(str, Bv3FS.uTIfLNK0(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), qLaNltKD.osx7Pl0E(), qLaNltKD.zDWsfFRp()));
            } catch (IllegalArgumentException e10) {
                XbU7b.zDWsfFRp("data URL did not have correct base64 format.", e10);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.aXYSYCVY)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.aXYSYCVY + strELbhX59K), null, options);
                if (bitmapDecodeStream != null) {
                    return eLbhX59K(str, Bv3FS.uTIfLNK0(bitmapDecodeStream, qLaNltKD.osx7Pl0E(), qLaNltKD.zDWsfFRp()));
                }
                XbU7b.eLbhX59K("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e11) {
                XbU7b.zDWsfFRp("Unable to decode image `" + str + "`.", e11);
                return null;
            }
        } catch (IOException e12) {
            XbU7b.zDWsfFRp("Unable to open asset.", e12);
            return null;
        }
    }

    public Bitmap ivfTYNl(String str, Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapAXYSYCVY = ((QLaNltKD) this.zDWsfFRp.get(str)).aXYSYCVY();
            eLbhX59K(str, bitmap);
            return bitmapAXYSYCVY;
        }
        QLaNltKD qLaNltKD = (QLaNltKD) this.zDWsfFRp.get(str);
        Bitmap bitmapAXYSYCVY2 = qLaNltKD.aXYSYCVY();
        qLaNltKD.dUI84(null);
        return bitmapAXYSYCVY2;
    }

    public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = rfq3aa8;
    }
}
