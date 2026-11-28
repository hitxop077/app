package Wn;

import Pj.HawkeyeEventMetaData;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.upi.GMtmhHQ;
import p688wj.UPIHawkEyeDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa implements Xj.AAnYcst {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    @Override // Xj.AAnYcst
    public void aXYSYCVY(Context context, Intent intent) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.aXYSYCVY(context, intent);
        }
    }

    @Override // Xj.AAnYcst
    public void ceTXybVl(Context context, ComponentName componentName, Integer num, Integer num2) {
        if (context == null || componentName == null || num == null || num2 == null) {
            return;
        }
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        packageManager.setComponentEnabledSetting(componentName, num.intValue(), num2.intValue());
    }

    @Override // Xj.AAnYcst
    public void checkDeepLinking(Context context, String str) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.checkDeepLinking(context, str);
        }
    }

    @Override // Xj.AAnYcst
    public p053bk.MY3jR d3penA() {
        return Tn.MY3jR.eszJ2B0a;
    }

    @Override // Xj.AAnYcst
    public void dUI84(Activity activity, int i10) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.dUI84(activity, i10);
        }
    }

    public final GMtmhHQ eLbhX59K() {
        return N1vNRFSd.eszJ2B0a();
    }

    @Override // Xj.AAnYcst
    public void egsKh(Activity activity, String str) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.egsKh(activity, str);
        }
    }

    @Override // Xj.AAnYcst
    public boolean eszJ2B0a() {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            return gMtmhHQELbhX59K.eszJ2B0a();
        }
        return false;
    }

    @Override // Xj.AAnYcst
    public void f4bPf(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(context, "context");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.f4bPf(context, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // Xj.AAnYcst
    public boolean fk0tr() {
        return N1vNRFSd.aXYSYCVY();
    }

    @Override // Xj.AAnYcst
    public void gA0EO() {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.gA0EO();
        }
    }

    @Override // Xj.AAnYcst
    public boolean jAM6dcNA(Activity activity) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            return gMtmhHQELbhX59K.jAM6dcNA(activity);
        }
        return false;
    }

    @Override // Xj.AAnYcst
    public void mTWLV(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.mTWLV(context, uPIHawkEyeDataModel);
        }
    }

    @Override // Xj.AAnYcst
    public void n84TFkA9(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.n84TFkA9(activity, str, n1vNRFSd);
        }
    }

    @Override // Xj.AAnYcst
    public void nyeBEo(Context context, UpiPluginUPILiteDataModel liteDataModel, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liteDataModel, "liteDataModel");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.nyeBEo(context, liteDataModel, str);
        }
    }

    @Override // Xj.AAnYcst
    public void oZ7qYn(Context context, HawkeyeEventMetaData metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.oZ7qYn(context, metadata);
        }
    }

    @Override // Xj.AAnYcst
    public void osx7Pl0E(ChatEventModel chatEventModel) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.osx7Pl0E(chatEventModel);
        }
    }

    @Override // Xj.AAnYcst
    public long oyaOvpOs() {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            return gMtmhHQELbhX59K.oyaOvpOs();
        }
        return 0L;
    }

    @Override // Xj.AAnYcst
    public void rjljd6i(Activity activity, String str, Xj.N1vNRFSd n1vNRFSd) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.rjljd6i(activity, str, n1vNRFSd);
        }
    }

    @Override // Xj.AAnYcst
    public void rtsRj(Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.rtsRj(context, str, str2, str3, str4);
        }
    }

    @Override // Xj.AAnYcst
    public void sMxPLer(Context context, String str, String str2, String str3) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.sMxPLer(context, str, str2, str3);
        }
    }

    @Override // Xj.AAnYcst
    public void uTIfLNK0(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.uTIfLNK0(context, uPIHawkEyeDataModel);
        }
    }

    @Override // Xj.AAnYcst
    public void uYRSwDm(FragmentActivity activity, String errorCode, String str, String str2, byte[] bArr, boolean z10, Xj.LNd998w callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.uYRSwDm(activity, errorCode, str, str2, bArr, z10, callback);
        }
    }

    @Override // Xj.AAnYcst
    public List wtGiK9b(Context context) {
        List listWtGiK9b;
        Intrinsics.checkNotNullParameter(context, "context");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        return (gMtmhHQELbhX59K == null || (listWtGiK9b = gMtmhHQELbhX59K.wtGiK9b(context)) == null) ? CollectionsKt.emptyList() : listWtGiK9b;
    }

    @Override // Xj.AAnYcst
    public void yxejkub(String id2, ArrayList data) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.yxejkub(id2, data);
        }
    }

    @Override // Xj.AAnYcst
    public void z3luKc(Activity activity) {
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        if (gMtmhHQELbhX59K != null) {
            gMtmhHQELbhX59K.z3luKc(activity);
        }
    }

    @Override // Xj.AAnYcst
    public String zDWsfFRp(Context context, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        GMtmhHQ gMtmhHQELbhX59K = eLbhX59K();
        String strZDWsfFRp = gMtmhHQELbhX59K != null ? gMtmhHQELbhX59K.zDWsfFRp(context, mTPaymentTransactionMode, map, scope) : null;
        return strZDWsfFRp == null ? "" : strZDWsfFRp;
    }
}
