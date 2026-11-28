package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.landingpage.utils.croptool.CropImage;
import net.one97.paytm.landingpage.utils.croptool.CropImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixCropperProviderImpl;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "getCropImageIntent", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "Lnet/one97/paytm/landingpage/utils/croptool/CropImage$ActivityResult;", "result", "", "setData", "(Lnet/one97/paytm/landingpage/utils/croptool/CropImage$ActivityResult;)V", "Lnet/one97/paytm/phoenix/manager/N1vNRFSd;", "handler", "Lnet/one97/paytm/phoenix/manager/N1vNRFSd;", "getHandler", "()Lnet/one97/paytm/phoenix/manager/N1vNRFSd;", "setHandler", "(Lnet/one97/paytm/phoenix/manager/N1vNRFSd;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixCropperProviderImpl {
    private static net.one97.paytm.phoenix.manager.N1vNRFSd handler;
    public static final PhoenixCropperProviderImpl INSTANCE = new PhoenixCropperProviderImpl();
    public static final int $stable = 8;

    private PhoenixCropperProviderImpl() {
    }

    public final Intent getCropImageIntent(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        CropImage.MY3jR mY3jRZDWsfFRp = CropImage.eszJ2B0a(Uri.parse(uri.toString())).eLbhX59K(true).zDWsfFRp(CropImageView.LNd998w.ON);
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "setGuidelines(...)");
        Intent intentEszJ2B0a = mY3jRZDWsfFRp.eszJ2B0a(context);
        Intrinsics.checkNotNullExpressionValue(intentEszJ2B0a, "getIntent(...)");
        return intentEszJ2B0a;
    }

    public final net.one97.paytm.phoenix.manager.N1vNRFSd getHandler() {
        return handler;
    }

    public final void setData(CropImage.ActivityResult result) {
        if (result == null || result.dUI84() == null) {
            net.one97.paytm.phoenix.manager.N1vNRFSd n1vNRFSd = handler;
            if (n1vNRFSd != null) {
                n1vNRFSd.uTIfLNK0(null);
                return;
            }
            return;
        }
        net.one97.paytm.phoenix.manager.N1vNRFSd n1vNRFSd2 = handler;
        if (n1vNRFSd2 != null) {
            n1vNRFSd2.yxejkub(new Uri[]{result.dUI84()});
        }
    }

    public final void setHandler(net.one97.paytm.phoenix.manager.N1vNRFSd n1vNRFSd) {
        handler = n1vNRFSd;
    }
}
