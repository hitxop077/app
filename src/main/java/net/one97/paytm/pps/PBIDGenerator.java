package net.one97.paytm.pps;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.media.MediaDrm;
import android.os.Build;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/pps/PBIDGenerator;", "", "<init>", "()V", "", "pbidUuid", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "q1ORKN", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/Qq2TyU2J;", "uTIfLNK0", "(Landroid/content/Context;)Ljava/lang/String;", "zPJpxWz", "oZ7qYn", "dUI84", "uYRSwDm", "(Ljava/lang/String;)Ljava/lang/String;", "eszJ2B0a", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBIDGenerator {
    public static volatile PBIDGenerator eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String aXYSYCVY = "NA";

    /* JADX INFO: renamed from: net.one97.paytm.pps.PBIDGenerator$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return PBIDGenerator.aXYSYCVY;
        }

        public final PBIDGenerator eszJ2B0a() {
            PBIDGenerator pBIDGenerator;
            PBIDGenerator pBIDGenerator2 = PBIDGenerator.eLbhX59K;
            if (pBIDGenerator2 != null) {
                return pBIDGenerator2;
            }
            synchronized (PBIDGenerator.class) {
                pBIDGenerator = PBIDGenerator.eLbhX59K;
                if (pBIDGenerator == null) {
                    pBIDGenerator = new PBIDGenerator(null);
                    PBIDGenerator.eLbhX59K = pBIDGenerator;
                }
            }
            return pBIDGenerator;
        }

        public Companion() {
        }
    }

    public /* synthetic */ PBIDGenerator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final CharSequence qLLw0g(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final CharSequence rjljd6i(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final CharSequence yxejkub(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String dUI84(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0 ? "" : "release";
    }

    public final String oZ7qYn(Context context) {
        Signature[] apkContentsSigners;
        Signature signature;
        byte[] byteArray;
        byte[] bArrDigest;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                apkContentsSigners = packageManager.getPackageInfo(packageName, 64).signatures;
            }
            if (apkContentsSigners != null && (signature = (Signature) ArraysKt.firstOrNull(apkContentsSigners)) != null && (byteArray = signature.toByteArray()) != null && (bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray)) != null) {
                return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.pps.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PBIDGenerator.rjljd6i(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final native String pbidUuid();

    public final Qq2TyU2J q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strUTIfLNK0 = uTIfLNK0(context);
        String packageName = context.getPackageName();
        String strOZ7qYn = oZ7qYn(context);
        String strDUI84 = dUI84(context);
        if (strUTIfLNK0 == null || strUTIfLNK0.length() <= 0) {
            strUTIfLNK0 = null;
        }
        Intrinsics.checkNotNull(packageName);
        if (packageName.length() <= 0) {
            packageName = null;
        }
        if (strOZ7qYn == null || strOZ7qYn.length() <= 0) {
            strOZ7qYn = null;
        }
        aXYSYCVY = uYRSwDm(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{strUTIfLNK0, packageName, strOZ7qYn, strDUI84}), "", null, null, 0, null, null, 62, null)) + "#N";
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        aliKj1IAXYSYCVY.eLbhX59K(aXYSYCVY);
        return aliKj1IAXYSYCVY;
    }

    public final String uTIfLNK0(Context context) {
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
        String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo("pbid_drm_id", "", false);
        if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
            return strBsO5Vo;
        }
        String strZPJpxWz = zPJpxWz();
        if (strZPJpxWz != null && strZPJpxWz.length() != 0) {
            aAnYcstEszJ2B0a.wtGiK9b("pbid_drm_id", strZPJpxWz, false);
        }
        return strZPJpxWz;
    }

    public final String uYRSwDm(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.pps.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBIDGenerator.yxejkub(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final String zPJpxWz() {
        try {
            UUID uuidFromString = UUID.fromString(pbidUuid() + TimeUtils_androidKt.currentTimeMillis());
            Objects.toString(uuidFromString);
            MediaDrm mediaDrm = new MediaDrm(uuidFromString);
            byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
            Intrinsics.checkNotNullExpressionValue(propertyByteArray, "getPropertyByteArray(...)");
            String strJoinToString$default = ArraysKt.joinToString$default(propertyByteArray, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.pps.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PBIDGenerator.qLLw0g(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
            mediaDrm.release();
            return strJoinToString$default;
        } catch (MediaDrm.MediaDrmStateException | Exception unused) {
            return null;
        }
    }

    public PBIDGenerator() {
    }
}
