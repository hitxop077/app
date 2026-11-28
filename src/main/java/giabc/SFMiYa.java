package giabc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.Qq2TyU2J;
import coil3.decode.AXWzg4r;
import coil3.util.JmXmcSi;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final EY5bX eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH.MY3jR {
        private final boolean eLbhX59K(EY5bX eY5bX) {
            return Intrinsics.areEqual(eY5bX.eLbhX59K(), "android.resource");
        }

        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
            if (eLbhX59K(eY5bX)) {
                return new SFMiYa(eY5bX, sFMiYa);
            }
            return null;
        }
    }

    public SFMiYa(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = sFMiYa;
    }

    public final Void aXYSYCVY(EY5bX eY5bX) {
        throw new IllegalStateException("Invalid android.resource URI: " + eY5bX);
    }

    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) {
        Integer intOrNull;
        String strEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (strEszJ2B0a != null) {
            if (StringsKt.isBlank(strEszJ2B0a)) {
                strEszJ2B0a = null;
            }
            if (strEszJ2B0a != null) {
                String str = (String) CollectionsKt.lastOrNull(Qq2TyU2J.osx7Pl0E(this.eszJ2B0a));
                if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    aXYSYCVY(this.eszJ2B0a);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = intOrNull.intValue();
                Context contextELbhX59K = this.aXYSYCVY.eLbhX59K();
                Resources resources = Intrinsics.areEqual(strEszJ2B0a, contextELbhX59K.getPackageName()) ? contextELbhX59K.getResources() : contextELbhX59K.getPackageManager().getResourcesForApplication(strEszJ2B0a);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strAXYSYCVY = JmXmcSi.eszJ2B0a.aXYSYCVY(typedValue.string.toString());
                if (!Intrinsics.areEqual(strAXYSYCVY, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new U080F(AXWzg4r.eszJ2B0a(ZKBAd.eLbhX59K(ZKBAd.zPJpxWz(resources.openRawResource(iIntValue, typedValue2))), this.aXYSYCVY.dUI84(), new coil3.decode.JmXmcSi(strEszJ2B0a, iIntValue, typedValue2.density)), strAXYSYCVY, coil3.decode.XbU7b.DISK);
                }
                Drawable drawableELbhX59K = Intrinsics.areEqual(strEszJ2B0a, contextELbhX59K.getPackageName()) ? coil3.util.LNd998w.eLbhX59K(contextELbhX59K, iIntValue) : coil3.util.LNd998w.osx7Pl0E(contextELbhX59K, resources, iIntValue);
                boolean zOZ7qYn = coil3.util.ZKBAd.oZ7qYn(drawableELbhX59K);
                if (zOZ7qYn) {
                    drawableELbhX59K = new BitmapDrawable(contextELbhX59K.getResources(), coil3.util.W7Cnq5.eszJ2B0a.eszJ2B0a(drawableELbhX59K, aa9a0.GU39Hcg.dUI84(this.aXYSYCVY), this.aXYSYCVY.qLLw0g(), this.aXYSYCVY.zPJpxWz(), this.aXYSYCVY.rjljd6i() == bk1xwvoq.RFQ3AA8.INEXACT));
                }
                return new Bv3FS(coil3.JmXmcSi.eLbhX59K(drawableELbhX59K), zOZ7qYn, coil3.decode.XbU7b.DISK);
            }
        }
        aXYSYCVY(this.eszJ2B0a);
        throw new KotlinNothingValueException();
    }
}
