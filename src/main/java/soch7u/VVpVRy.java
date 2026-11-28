package soch7u;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import d14g6x.Jg4Z0Io9;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements wtq3v5k.Lx1jI {
    public static final wtq3v5k.GU39Hcg aXYSYCVY = wtq3v5k.GU39Hcg.ivfTYNl("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    public final Context eszJ2B0a;

    public VVpVRy(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    public final int dUI84(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return osx7Pl0E(context, uri);
        }
        if (pathSegments.size() == 1) {
            return ivfTYNl(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 aXYSYCVY(Uri uri, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextZDWsfFRp = zDWsfFRp(uri, authority);
            int iDUI84 = dUI84(contextZDWsfFRp, uri);
            Resources.Theme theme = ((String) wjvz9nzo.Lx1jI.zDWsfFRp(authority)).equals(this.eszJ2B0a.getPackageName()) ? (Resources.Theme) hicDZW.eLbhX59K(aXYSYCVY) : null;
            return Bv3FS.ivfTYNl(theme == null ? HicDZW.aXYSYCVY(this.eszJ2B0a, contextZDWsfFRp, iDUI84) : HicDZW.eszJ2B0a(this.eszJ2B0a, iDUI84, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    public final int ivfTYNl(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(Uri uri, wtq3v5k.HicDZW hicDZW) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    public final int osx7Pl0E(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    public final Context zDWsfFRp(Uri uri, String str) {
        if (str.equals(this.eszJ2B0a.getPackageName())) {
            return this.eszJ2B0a;
        }
        try {
            return this.eszJ2B0a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.eszJ2B0a.getPackageName())) {
                return this.eszJ2B0a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }
}
