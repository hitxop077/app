package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class TYys0Y extends net.one97.paytm.phoenix.core.AAnYcst {
    public TYys0Y() {
        super("getCurrentLang");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAppUtilityProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAppUtilityProvider == null) {
                sendError(event, Fi.AAnYcst.FORBIDDEN, "No implementation found for 'LanguageSelectedProvider'");
                return false;
            }
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity != null) {
                return yxejkub(event, phoenixAppUtilityProvider, containerActivity);
            }
        }
        return false;
    }

    public final String mTWLV(String str) {
        HashMap map = new HashMap();
        map.put("en", "English");
        map.put("hi", "Hindi");
        map.put("bn", "Bangla");
        map.put("or", "Oriya");
        map.put("mr", "Marathi");
        map.put("ml", "Malyalam");
        map.put("kn", "Kannada");
        map.put("ta", "Tamil");
        map.put("te", "Telugu");
        map.put("gu", "Gujarati");
        map.put("pa", "Punjabi");
        map.put("hi_Latn", "Hinglish");
        return map.containsKey(str) ? String.valueOf(map.get(str)) : "";
    }

    public final boolean yxejkub(H5Event h5Event, PhoenixAppUtilityProvider phoenixAppUtilityProvider, Activity activity) throws JSONException {
        String[] languageSelected = phoenixAppUtilityProvider.getLanguageSelected(activity);
        if (languageSelected.length != 2) {
            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "No locale found");
            return false;
        }
        String strMTWLV = mTWLV(languageSelected[0]);
        if (StringsKt.isBlank(strMTWLV)) {
            sendError(h5Event, Fi.AAnYcst.NOT_FOUND, "No locale found");
            return false;
        }
        addDataInResult("name", strMTWLV);
        addDataInResult("languageCode", languageSelected[0]);
        addDataInResult("countryCode", "IN");
        addDataInResult("languageID", languageSelected[1]);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }
}
