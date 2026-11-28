package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.decode.Gyx10a;
import coil.decode.NUIvmoc;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements HicDZW {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final azd8af.Lx1jI aXYSYCVY;
    public final Uri eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW.MY3jR {
        private final boolean eLbhX59K(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "android.resource");
        }

        @Override // coil.fetch.HicDZW.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public HicDZW eszJ2B0a(Uri uri, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            if (eLbhX59K(uri)) {
                return new Bv3FS(uri, lx1jI);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Bv3FS(Uri uri, azd8af.Lx1jI lx1jI) {
        this.eszJ2B0a = uri;
        this.aXYSYCVY = lx1jI;
    }

    public final Void aXYSYCVY(Uri uri) {
        throw new IllegalStateException("Invalid android.resource URI: " + uri);
    }

    @Override // coil.fetch.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        Integer intOrNull;
        String authority = this.eszJ2B0a.getAuthority();
        if (authority != null) {
            if (StringsKt.isBlank(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) CollectionsKt.lastOrNull((List) this.eszJ2B0a.getPathSegments());
                if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    aXYSYCVY(this.eszJ2B0a);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = intOrNull.intValue();
                Context contextDUI84 = this.aXYSYCVY.dUI84();
                Resources resources = Intrinsics.areEqual(authority, contextDUI84.getPackageName()) ? contextDUI84.getResources() : contextDUI84.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strZPJpxWz = coil.util.Lx1jI.zPJpxWz(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.lastIndexOf$default(charSequence, '/', 0, false, 6, (Object) null), charSequence.length()).toString());
                if (!Intrinsics.areEqual(strZPJpxWz, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new VVpVRy(Gyx10a.aXYSYCVY(ZKBAd.eLbhX59K(ZKBAd.zPJpxWz(resources.openRawResource(iIntValue, typedValue2))), contextDUI84, new NUIvmoc(authority, iIntValue, typedValue2.density)), strZPJpxWz, coil.decode.XbU7b.DISK);
                }
                Drawable drawableEszJ2B0a = Intrinsics.areEqual(authority, contextDUI84.getPackageName()) ? coil.util.LNd998w.eszJ2B0a(contextDUI84, iIntValue) : coil.util.LNd998w.zDWsfFRp(contextDUI84, resources, iIntValue);
                boolean zOyaOvpOs = coil.util.Lx1jI.oyaOvpOs(drawableEszJ2B0a);
                if (zOyaOvpOs) {
                    drawableEszJ2B0a = new BitmapDrawable(contextDUI84.getResources(), coil.util.VVpVRy.eszJ2B0a.eszJ2B0a(drawableEszJ2B0a, this.aXYSYCVY.osx7Pl0E(), this.aXYSYCVY.yxejkub(), this.aXYSYCVY.uYRSwDm(), this.aXYSYCVY.eLbhX59K()));
                }
                return new W7Cnq5(drawableEszJ2B0a, zOyaOvpOs, coil.decode.XbU7b.DISK);
            }
        }
        aXYSYCVY(this.eszJ2B0a);
        throw new KotlinNothingValueException();
    }
}
