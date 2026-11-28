package bvyou;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 extends bvyou.MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public static final MY3jR eszJ2B0a = new MY3jR();
            public static final int aXYSYCVY = 1;

            public MY3jR() {
                super(null);
            }

            @Override // bvyou.W7Cnq5.AAnYcst
            public int eszJ2B0a() {
                return aXYSYCVY;
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract int eszJ2B0a();

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class LNd998w implements XbU7b {
        public static final LNd998w eszJ2B0a = new LNd998w();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(XbU7b input) {
            Intrinsics.checkNotNullParameter(input, "input");
            if (input instanceof LNd998w) {
                return "image/*";
            }
            if (input instanceof N1vNRFSd) {
                return "video/*";
            }
            if (input instanceof RFQ3AA8) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final boolean eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return eszJ2B0a(context) != null;
        }

        public final ResolveInfo eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        }

        public final boolean zDWsfFRp() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                return true;
            }
            return i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class N1vNRFSd implements XbU7b {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RFQ3AA8 implements XbU7b {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public interface XbU7b {
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public final bvyou.MY3jR.C0774MY3jR aXYSYCVY(Context context, by9d0b1.XbU7b input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public final Uri eLbhX59K(int i10, Intent intent) {
        if (i10 != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        return data == null ? (Uri) CollectionsKt.firstOrNull(bvyou.RFQ3AA8.eszJ2B0a.eszJ2B0a(intent)) : data;
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Intent eszJ2B0a(Context context, by9d0b1.XbU7b input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        MY3jR mY3jR = eszJ2B0a;
        if (mY3jR.zDWsfFRp()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(mY3jR.aXYSYCVY(input.zDWsfFRp()));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.aXYSYCVY().eszJ2B0a());
            if (input.ivfTYNl()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", input.eszJ2B0a());
            }
            return intent;
        }
        if (!mY3jR.eLbhX59K(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(mY3jR.aXYSYCVY(input.zDWsfFRp()));
            if (intent2.getType() == null) {
                intent2.setType(SFMiYa.ACCEPT_VALUE);
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoEszJ2B0a = mY3jR.eszJ2B0a(context);
        if (resolveInfoEszJ2B0a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = resolveInfoEszJ2B0a.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(mY3jR.aXYSYCVY(input.zDWsfFRp()));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.aXYSYCVY().eszJ2B0a());
        if (input.ivfTYNl()) {
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", input.eszJ2B0a());
        }
        return intent3;
    }
}
