package p114dl;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final C1320MY3jR ivfTYNl = new C1320MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Drawable zDWsfFRp;

    /* JADX INFO: renamed from: dl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1320MY3jR {
        public /* synthetic */ C1320MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY() {
            return new MY3jR("Whats App", "com.whatsapp", "", null);
        }

        public final MY3jR eszJ2B0a(Context context, ResolveInfo resolveInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
            String string = resolveInfo.loadLabel(context.getPackageManager()).toString();
            String packageName = resolveInfo.activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return new MY3jR(string, packageName, activityInfo.name, activityInfo.loadIcon(context.getPackageManager()));
        }

        public C1320MY3jR() {
        }
    }

    public MY3jR(String name, String packageName, String str, Drawable drawable) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.eszJ2B0a = name;
        this.aXYSYCVY = packageName;
        this.eLbhX59K = str;
        this.zDWsfFRp = drawable;
    }

    public final Drawable aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Drawable drawable = this.zDWsfFRp;
        return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ShareAppsItemModel(name=" + this.eszJ2B0a + ", packageName=" + this.aXYSYCVY + dmEsJK.WynVCLQXcKaxtL + this.eLbhX59K + ", icon=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, Drawable drawable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? "" : str3, drawable);
    }
}
