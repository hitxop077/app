package hbft3w;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import h7sblt.HicDZW;
import h7sblt.RFQ3AA8;
import j05nfv3.XbU7b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final AssetManager zDWsfFRp;
    public final HicDZW eszJ2B0a = new HicDZW();
    public final Map aXYSYCVY = new HashMap();
    public final Map eLbhX59K = new HashMap();
    public String ivfTYNl = ".ttf";

    public MY3jR(Drawable.Callback callback, com.airbnb.lottie.AAnYcst aAnYcst) {
        if (callback instanceof View) {
            this.zDWsfFRp = ((View) callback).getContext().getAssets();
        } else {
            XbU7b.eLbhX59K("LottieDrawable must be inside of a view for images to work.");
            this.zDWsfFRp = null;
        }
    }

    public Typeface aXYSYCVY(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a.aXYSYCVY(rfq3aa8.eszJ2B0a(), rfq3aa8.eLbhX59K());
        Typeface typeface = (Typeface) this.aXYSYCVY.get(this.eszJ2B0a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceIvfTYNl = ivfTYNl(eszJ2B0a(rfq3aa8), rfq3aa8.eLbhX59K());
        this.aXYSYCVY.put(this.eszJ2B0a, typefaceIvfTYNl);
        return typefaceIvfTYNl;
    }

    public void eLbhX59K(String str) {
        this.ivfTYNl = str;
    }

    public final Typeface eszJ2B0a(RFQ3AA8 rfq3aa8) {
        String strEszJ2B0a = rfq3aa8.eszJ2B0a();
        Typeface typeface = (Typeface) this.eLbhX59K.get(strEszJ2B0a);
        if (typeface != null) {
            return typeface;
        }
        rfq3aa8.eLbhX59K();
        rfq3aa8.aXYSYCVY();
        if (rfq3aa8.zDWsfFRp() != null) {
            return rfq3aa8.zDWsfFRp();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.zDWsfFRp, "fonts/" + strEszJ2B0a + this.ivfTYNl);
        this.eLbhX59K.put(strEszJ2B0a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public final Typeface ivfTYNl(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    public void zDWsfFRp(com.airbnb.lottie.AAnYcst aAnYcst) {
    }
}
