package com.paytmbank.walletnew.utilitycommon;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.Jt3JZsEk;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.XyHtCm;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Activity activity, PBNetworkCustomError pBNetworkCustomError, String str, Bundle bundle, Boolean bool, boolean z10, boolean z11) {
            int i10;
            if (activity != null) {
                try {
                    if (activity.isFinishing() || pBNetworkCustomError == null) {
                        return;
                    }
                    if (pBNetworkCustomError.getMessage() == null || (!Intrinsics.areEqual(pBNetworkCustomError.getMessage(), "401") && !Intrinsics.areEqual(pBNetworkCustomError.getMessage(), "410") && !Intrinsics.areEqual(pBNetworkCustomError.getMessage(), "403"))) {
                        if (pBNetworkCustomError.getStatusCode() != 410 && pBNetworkCustomError.getStatusCode() != 401 && pBNetworkCustomError.getStatusCode() != 403) {
                            PBNetworkResponse pBNetworkResponse = pBNetworkCustomError.networkResponse;
                            if (pBNetworkResponse == null || !((i10 = pBNetworkResponse.statusCode) == 401 || i10 == 403 || i10 == 410)) {
                                if (pBNetworkResponse == null || pBNetworkResponse.statusCode != 408) {
                                    if (pBNetworkCustomError.getMessage() == null) {
                                        if (pBNetworkCustomError.getAlertMessage() != null) {
                                            Lx1jI.gQqCm(activity, pBNetworkCustomError.getAlertMessage(), true, false);
                                            return;
                                        }
                                        return;
                                    } else if (pBNetworkCustomError.getMessage() == null || !Intrinsics.areEqual(pBNetworkCustomError.getMessage(), "parsing_error")) {
                                        String string = activity.getResources().getString(KOcix7AQ.network_error_message);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), string);
                                        return;
                                    } else {
                                        String url = pBNetworkCustomError.getUrl();
                                        int i11 = pBNetworkCustomError.networkResponse.statusCode;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(i11);
                                        Lx1jI.dalcauvV(activity, url, sb2.toString());
                                        return;
                                    }
                                }
                                try {
                                    if (pBNetworkCustomError.getUrl() != null) {
                                        String url2 = pBNetworkCustomError.getUrl();
                                        Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                                        if (StringsKt.endsWith(StringsKt.trim((CharSequence) url2).toString(), AddMoneyGTMConstants.P2B_COMMISION_API_ERROR, true)) {
                                            byte[] bArr = pBNetworkCustomError.networkResponse.data;
                                            if (bArr == null) {
                                                bArr = new byte[0];
                                            }
                                            Charset UTF_8 = StandardCharsets.UTF_8;
                                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                            XyHtCm.eszJ2B0a(new Gson().fromJson(new String(bArr, UTF_8), Jt3JZsEk.class));
                                            return;
                                        }
                                    }
                                    String string2 = activity.getResources().getString(KOcix7AQ.network_error_message);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), string2);
                                    return;
                                } catch (Exception e10) {
                                    e10.getMessage();
                                    return;
                                }
                            }
                            return;
                        }
                        P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(activity, str, bundle, pBNetworkCustomError, false, true);
                        return;
                    }
                    P2bListenerProvider.INSTANCE.getP2bInteractionListener().showSessionTimeoutAlert(activity, str, bundle, pBNetworkCustomError, false, true);
                } catch (Exception unused) {
                }
            }
        }

        public final String eszJ2B0a(Context context, List feeDetailsBreakupLists) {
            Intrinsics.checkNotNullParameter(feeDetailsBreakupLists, "feeDetailsBreakupLists");
            if (context == null) {
                return "";
            }
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = 0.0d;
            double dDoubleValue3 = 0.0d;
            for (int i10 = 0; i10 < 2; i10++) {
                try {
                    FeeDetailsBreakupList feeDetailsBreakupList = (FeeDetailsBreakupList) feeDetailsBreakupLists.get(i10);
                    if (i10 == 0) {
                        Intrinsics.checkNotNull(feeDetailsBreakupList);
                        dDoubleValue = feeDetailsBreakupList.getSlabEndIndex().doubleValue();
                        dDoubleValue2 = feeDetailsBreakupList.getSlabFeePercentage().doubleValue();
                    } else {
                        Intrinsics.checkNotNull(feeDetailsBreakupList);
                        dDoubleValue3 = feeDetailsBreakupList.getSlabFeePercentage().doubleValue();
                    }
                } catch (NumberFormatException | Exception unused) {
                    return "";
                }
            }
            return context.getString(KOcix7AQ.p2b_slab_charge_text, String.valueOf(dDoubleValue2), String.valueOf(dDoubleValue), String.valueOf(dDoubleValue3), String.valueOf(dDoubleValue));
        }

        public MY3jR() {
        }
    }
}
