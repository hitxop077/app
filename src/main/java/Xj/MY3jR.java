package Xj;

import Pj.HawkeyeEventMetaData;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import p688wj.UPIHawkEyeDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR implements AAnYcst {
    @Override // Xj.AAnYcst
    public p053bk.MY3jR d3penA() {
        return null;
    }

    @Override // Xj.AAnYcst
    public boolean eszJ2B0a() {
        return false;
    }

    @Override // Xj.AAnYcst
    public void f4bPf(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // Xj.AAnYcst
    public boolean jAM6dcNA(Activity activity) {
        return true;
    }

    @Override // Xj.AAnYcst
    public void mTWLV(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // Xj.AAnYcst
    public void n84TFkA9(Activity activity, String str, N1vNRFSd n1vNRFSd) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(AddMoneyConstants.THIRD_PARTY_ERROR, "goForUpiLitePayment - Default paytm operation handler");
        if (n1vNRFSd != null) {
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            n1vNRFSd.responseData(string);
        }
    }

    @Override // Xj.AAnYcst
    public void nyeBEo(Context context, UpiPluginUPILiteDataModel liteDataModel, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liteDataModel, "liteDataModel");
    }

    @Override // Xj.AAnYcst
    public void oZ7qYn(Context context, HawkeyeEventMetaData metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }

    @Override // Xj.AAnYcst
    public long oyaOvpOs() {
        return 0L;
    }

    @Override // Xj.AAnYcst
    public void rjljd6i(Activity activity, String str, N1vNRFSd n1vNRFSd) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(AddMoneyConstants.THIRD_PARTY_ERROR, "getARQCStatus - Default paytm operation handler");
        if (n1vNRFSd != null) {
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            n1vNRFSd.responseData(string);
        }
    }

    @Override // Xj.AAnYcst
    public void uTIfLNK0(Context context, UPIHawkEyeDataModel uPIHawkEyeDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // Xj.AAnYcst
    public void uYRSwDm(FragmentActivity activity, String errorCode, String str, String str2, byte[] bArr, boolean z10, LNd998w callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.eszJ2B0a(false, false, null, null);
    }

    @Override // Xj.AAnYcst
    public List wtGiK9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt.emptyList();
    }

    @Override // Xj.AAnYcst
    public void yxejkub(String id2, ArrayList data) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // Xj.AAnYcst
    public String zDWsfFRp(Context context, MTPaymentTransactionMode mTPaymentTransactionMode, HashMap map, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return "";
    }

    @Override // Xj.AAnYcst
    public void rtsRj(Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, YiyAhAFssd.nqRQkrmXdc);
    }

    @Override // Xj.AAnYcst
    public void gA0EO() {
    }

    @Override // Xj.AAnYcst
    public void osx7Pl0E(ChatEventModel chatEventModel) {
    }

    @Override // Xj.AAnYcst
    public void z3luKc(Activity activity) {
    }

    @Override // Xj.AAnYcst
    public void aXYSYCVY(Context context, Intent intent) {
    }

    @Override // Xj.AAnYcst
    public void checkDeepLinking(Context context, String str) {
    }

    @Override // Xj.AAnYcst
    public void dUI84(Activity activity, int i10) {
    }

    @Override // Xj.AAnYcst
    public void egsKh(Activity activity, String str) {
    }

    @Override // Xj.AAnYcst
    public void ceTXybVl(Context context, ComponentName componentName, Integer num, Integer num2) {
    }

    @Override // Xj.AAnYcst
    public void sMxPLer(Context context, String str, String str2, String str3) {
    }
}
