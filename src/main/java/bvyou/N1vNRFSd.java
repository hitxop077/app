package bvyou;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.provider.MediaStore;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends bvyou.MY3jR {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return W7Cnq5.eszJ2B0a.zDWsfFRp() ? MediaStore.getPickImagesMaxLimit() : IntCompanionObject.MAX_VALUE;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? aXYSYCVY.eszJ2B0a() : i10);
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
    public final List eLbhX59K(int i10, Intent intent) {
        List listEszJ2B0a;
        if (i10 != -1) {
            intent = null;
        }
        return (intent == null || (listEszJ2B0a = RFQ3AA8.eszJ2B0a.eszJ2B0a(intent)) == null) ? CollectionsKt.emptyList() : listEszJ2B0a;
    }

    @Override // bvyou.MY3jR
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Intent eszJ2B0a(Context context, by9d0b1.XbU7b input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (mY3jR.zDWsfFRp()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(mY3jR.aXYSYCVY(input.zDWsfFRp()));
            int iMin = Math.min(this.eszJ2B0a, input.eLbhX59K());
            if (iMin <= 1 || iMin > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.aXYSYCVY().eszJ2B0a());
            intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", input.osx7Pl0E());
            if (input.ivfTYNl()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", input.eszJ2B0a());
            }
            return intent;
        }
        if (!mY3jR.eLbhX59K(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(mY3jR.aXYSYCVY(input.zDWsfFRp()));
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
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
        int iMin2 = Math.min(this.eszJ2B0a, input.eLbhX59K());
        if (iMin2 <= 1) {
            throw new IllegalArgumentException("Max items must be greater than 1");
        }
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", iMin2);
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.aXYSYCVY().eszJ2B0a());
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", input.osx7Pl0E());
        if (input.ivfTYNl()) {
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", input.eszJ2B0a());
        }
        return intent3;
    }

    public N1vNRFSd(int i10) {
        this.eszJ2B0a = i10;
        if (i10 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }
}
