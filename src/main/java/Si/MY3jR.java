package Si;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Looper;
import android.util.Patterns;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.VaiTyLF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.B7egvu;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final void aXYSYCVY(Dialog dialog, Activity activity) {
        if (B7egvu.zDWsfFRp(activity) && dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public static final void bsO5Vo(Intent intent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intent);
            return;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebViewClient", "No activity found to handle telephone intent.: " + str);
    }

    public static final void c1pvtY(AppCompatTextView appCompatTextView, String text) {
        Intrinsics.checkNotNullParameter(appCompatTextView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        appCompatTextView.setText(text);
    }

    public static final HashMap dUI84(Bundle bundle) {
        Set<String> setKeySet;
        HashMap map = new HashMap();
        if (bundle != null && (setKeySet = bundle.keySet()) != null && (r1 = setKeySet.iterator()) != null) {
            for (String str : setKeySet) {
                Object obj = bundle.get(str);
                if (obj != null) {
                    map.put(str, obj);
                }
            }
        }
        return map;
    }

    public static final void eImdmIyv(Object obj, AfGFIA liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            liveData.setValue(obj);
        } else {
            liveData.postValue(obj);
        }
    }

    public static final void eLbhX59K(DialogInterface dialogInterface, Activity activity) {
        if (B7egvu.zDWsfFRp(activity) && dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void eszJ2B0a(Intent intent, int i10) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.setFlags((~i10) & intent.getFlags());
    }

    public static final void ivfTYNl(JSONArray jSONArray, Function1 action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String strOptString = jSONArray.optString(i10, null);
            if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                action.invoke(strOptString);
            }
        }
    }

    public static final void jAM6dcNA(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 == null || (itKeys = jSONObject2.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.get(next));
        }
    }

    public static final void mK94T(Context context, String message) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz()) {
            Toast.makeText(context, message, 1).show();
        }
    }

    public static final Integer mTWLV(String str) {
        try {
            return Integer.valueOf(Color.parseColor(osx7Pl0E(str)));
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("ExtensionFunction", "Exception in parsing hex color: hex: " + osx7Pl0E(str) + ", exception: " + e10.getMessage());
            return null;
        }
    }

    public static final void n84TFkA9(Activity activity, String landscape) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(landscape, "landscape");
        if (Intrinsics.areEqual(landscape, "landscape")) {
            activity.setRequestedOrientation(0);
        } else if (Intrinsics.areEqual(landscape, "auto")) {
            activity.setRequestedOrientation(10);
        }
    }

    public static final String oZ7qYn(JSONObject jSONObject, String name) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!jSONObject.has(name) || jSONObject.isNull(name)) {
            return null;
        }
        return jSONObject.optString(name);
    }

    public static final String osx7Pl0E(String str) {
        if (str != null && StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
            return str;
        }
        return "#" + str;
    }

    public static final void oyaOvpOs(JSONObject jSONObject, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            jSONObject.put(key, obj);
        }
    }

    public static final boolean q1ORKN(JSONArray jSONArray) {
        return (jSONArray == null || jSONArray.length() == 0) ? false : true;
    }

    public static final boolean qLLw0g(ContainerType containerType) {
        Intrinsics.checkNotNullParameter(containerType, "<this>");
        return SetsKt.setOf((Object[]) new ContainerType[]{ContainerType.FRAGMENT_FULL_SCREEN, ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT}).contains(containerType);
    }

    public static final void rJCQt16(JSONObject jSONObject, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public static final VaiTyLF rjljd6i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment.getParentFragment() != null) {
            Fragment fragmentRequireParentFragment = fragment.requireParentFragment();
            Intrinsics.checkNotNull(fragmentRequireParentFragment);
            return fragmentRequireParentFragment;
        }
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity);
        return fragmentActivityRequireActivity;
    }

    public static final void rtsRj(JSONObject jSONObject, String key, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!jSONObject.has(key) || jSONObject.get(key) == null) {
            jSONObject.put(key, value);
        }
    }

    public static final void sMxPLer(AppCompatImageView appCompatImageView, int i10) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<this>");
        appCompatImageView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(appCompatImageView.getContext(), i10));
    }

    public static final boolean uTIfLNK0(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? false : true;
    }

    public static final boolean uYRSwDm(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.startsWith$default(str, "http://", false, 2, (Object) null)) {
            return true;
        }
        return StringsKt.startsWith$default(str, "https://", false, 2, (Object) null) && Patterns.WEB_URL.matcher(str).matches();
    }

    public static final void yxejkub(Activity activity, String uri) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        activity.startActivity(Intent.parseUri(uri, 268435456));
    }

    public static final void zDWsfFRp(androidx.fragment.app.VVpVRy vVpVRy, Activity activity) {
        if (B7egvu.zDWsfFRp(activity) && vVpVRy != null) {
            vVpVRy.dismiss();
        }
    }

    public static final boolean zPJpxWz(ContainerType containerType) {
        Intrinsics.checkNotNullParameter(containerType, "<this>");
        return SetsKt.setOf((Object[]) new ContainerType[]{ContainerType.FRAGMENT, ContainerType.FRAGMENT_FULL_SCREEN, ContainerType.FRAGMENT_FULL_SCREEN_TRANSPARENT}).contains(containerType);
    }
}
