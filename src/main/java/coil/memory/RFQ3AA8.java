package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import azd8af.SFMiYa;
import azd8af.U080F;
import coil.util.HicDZW;
import coil.util.Lx1jI;
import coil.util.O5Z56VT6;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final SFMiYa aXYSYCVY;
    public final coil.N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(coil.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = sFMiYa;
    }

    public final String aXYSYCVY(MemoryCache.AAnYcst aAnYcst) {
        Object obj = aAnYcst.aXYSYCVY().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final U080F dUI84(coil.intercept.AAnYcst.MY3jR mY3jR, azd8af.W7Cnq5 w7Cnq5, MemoryCache.Key key, MemoryCache.AAnYcst aAnYcst) {
        return new U080F(new BitmapDrawable(w7Cnq5.q1ORKN().getResources(), aAnYcst.eszJ2B0a()), w7Cnq5, coil.decode.XbU7b.MEMORY_CACHE, key, aXYSYCVY(aAnYcst), zDWsfFRp(aAnYcst), Lx1jI.rtsRj(mY3jR));
    }

    public final boolean eLbhX59K(azd8af.W7Cnq5 w7Cnq5, MemoryCache.Key key, MemoryCache.AAnYcst aAnYcst, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq6) {
        if (this.aXYSYCVY.eLbhX59K(w7Cnq5, coil.util.MY3jR.eLbhX59K(aAnYcst.eszJ2B0a()))) {
            return ivfTYNl(w7Cnq5, key, aAnYcst, gU39Hcg, w7Cnq6);
        }
        return false;
    }

    public final MemoryCache.AAnYcst eszJ2B0a(azd8af.W7Cnq5 w7Cnq5, MemoryCache.Key key, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq6) {
        if (!w7Cnq5.wtGiK9b().getReadEnabled()) {
            return null;
        }
        MemoryCache memoryCacheELbhX59K = this.eszJ2B0a.eLbhX59K();
        MemoryCache.AAnYcst aAnYcstAXYSYCVY = memoryCacheELbhX59K != null ? memoryCacheELbhX59K.aXYSYCVY(key) : null;
        if (aAnYcstAXYSYCVY == null || !eLbhX59K(w7Cnq5, key, aAnYcstAXYSYCVY, gU39Hcg, w7Cnq6)) {
            return null;
        }
        return aAnYcstAXYSYCVY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ivfTYNl(azd8af.W7Cnq5 w7Cnq5, MemoryCache.Key key, MemoryCache.AAnYcst aAnYcst, l2hxr7s.GU39Hcg gU39Hcg, l2hxr7s.W7Cnq5 w7Cnq6) {
        boolean z10;
        double d10;
        int i10;
        boolean zZDWsfFRp = zDWsfFRp(aAnYcst);
        if (l2hxr7s.AAnYcst.eszJ2B0a(gU39Hcg)) {
            return !zZDWsfFRp;
        }
        String str = (String) key.getExtras().get("coil#transformation_size");
        if (str != null) {
            return Intrinsics.areEqual(str, gU39Hcg.toString());
        }
        int width = aAnYcst.eszJ2B0a().getWidth();
        int height = aAnYcst.eszJ2B0a().getHeight();
        l2hxr7s.RFQ3AA8 rfq3aa8ZDWsfFRp = gU39Hcg.zDWsfFRp();
        boolean z11 = rfq3aa8ZDWsfFRp instanceof l2hxr7s.RFQ3AA8.MY3jR;
        int i11 = IntCompanionObject.MAX_VALUE;
        int i12 = z11 ? ((l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8ZDWsfFRp).eszJ2B0a : Integer.MAX_VALUE;
        l2hxr7s.RFQ3AA8 rfq3aa8ELbhX59K = gU39Hcg.eLbhX59K();
        if (rfq3aa8ELbhX59K instanceof l2hxr7s.RFQ3AA8.MY3jR) {
            i11 = ((l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8ELbhX59K).eszJ2B0a;
        }
        double dELbhX59K = coil.decode.GU39Hcg.eLbhX59K(width, height, i12, i11, w7Cnq6);
        boolean zEszJ2B0a = HicDZW.eszJ2B0a(w7Cnq5);
        if (zEszJ2B0a) {
            double dCoerceAtMost = RangesKt.coerceAtMost(dELbhX59K, 1.0d);
            d10 = 1.0d;
            z10 = false;
            if (Math.abs(((double) i12) - (((double) width) * dCoerceAtMost)) <= 1.0d || Math.abs(((double) i11) - (dCoerceAtMost * ((double) height))) <= 1.0d) {
                return true;
            }
        } else {
            z10 = false;
            d10 = 1.0d;
            if (Lx1jI.jAM6dcNA(i12)) {
                i10 = 1;
            } else {
                i10 = 1;
                if (Math.abs(i12 - width) <= 1) {
                }
            }
            if (Lx1jI.jAM6dcNA(i11) || Math.abs(i11 - height) <= i10) {
                return i10;
            }
        }
        if (dELbhX59K != d10 && !zEszJ2B0a) {
            return z10;
        }
        if (dELbhX59K <= d10 || !zZDWsfFRp) {
            return true;
        }
        return z10;
    }

    public final boolean oZ7qYn(MemoryCache.Key key, azd8af.W7Cnq5 w7Cnq5, coil.intercept.MY3jR.AAnYcst aAnYcst) {
        MemoryCache memoryCacheELbhX59K;
        Bitmap bitmap;
        if (w7Cnq5.wtGiK9b().getWriteEnabled() && (memoryCacheELbhX59K = this.eszJ2B0a.eLbhX59K()) != null && key != null) {
            Drawable drawableIvfTYNl = aAnYcst.ivfTYNl();
            BitmapDrawable bitmapDrawable = drawableIvfTYNl instanceof BitmapDrawable ? (BitmapDrawable) drawableIvfTYNl : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aAnYcst.osx7Pl0E()));
                String strZDWsfFRp = aAnYcst.zDWsfFRp();
                if (strZDWsfFRp != null) {
                    linkedHashMap.put("coil#disk_cache_key", strZDWsfFRp);
                }
                memoryCacheELbhX59K.eLbhX59K(key, new MemoryCache.AAnYcst(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }

    public final MemoryCache.Key osx7Pl0E(azd8af.W7Cnq5 w7Cnq5, Object obj, azd8af.Lx1jI lx1jI, coil.RFQ3AA8 rfq3aa8) {
        MemoryCache.Key keyNyeBEo = w7Cnq5.nyeBEo();
        if (keyNyeBEo != null) {
            return keyNyeBEo;
        }
        rfq3aa8.jAM6dcNA(w7Cnq5, obj);
        String strOsx7Pl0E = this.eszJ2B0a.getComponents().osx7Pl0E(obj, lx1jI);
        rfq3aa8.zPJpxWz(w7Cnq5, strOsx7Pl0E);
        if (strOsx7Pl0E == null) {
            return null;
        }
        List listANB31q = w7Cnq5.aNB31q();
        Map mapIvfTYNl = w7Cnq5.gA0EO().ivfTYNl();
        if (listANB31q.isEmpty() && mapIvfTYNl.isEmpty()) {
            return new MemoryCache.Key(strOsx7Pl0E, null, 2, null);
        }
        Map mutableMap = MapsKt.toMutableMap(mapIvfTYNl);
        if (!listANB31q.isEmpty()) {
            List listANB31q2 = w7Cnq5.aNB31q();
            if (listANB31q2.size() > 0) {
                android.support.v4.media.MY3jR.eszJ2B0a(listANB31q2.get(0));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("coil#transformation_");
                sb2.append(0);
                throw null;
            }
            mutableMap.put("coil#transformation_size", lx1jI.yxejkub().toString());
        }
        return new MemoryCache.Key(strOsx7Pl0E, mutableMap);
    }

    public final boolean zDWsfFRp(MemoryCache.AAnYcst aAnYcst) {
        Object obj = aAnYcst.aXYSYCVY().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
