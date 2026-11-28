package mhwsu0;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final List aXYSYCVY = CollectionsKt.listOf((Object[]) new Class[]{Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class});

    public static final JSONObject aXYSYCVY(View view, View clickedView) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(clickedView, "clickedView");
            JSONObject jSONObject = new JSONObject();
            if (view == clickedView) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            ivfTYNl(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = yowbxd6.XbU7b.aXYSYCVY(view).iterator();
            while (it2.hasNext()) {
                jSONArray.put(aXYSYCVY((View) it2.next(), clickedView));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public static final List eszJ2B0a(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = aXYSYCVY.iterator();
            while (it2.hasNext()) {
                if (((Class) it2.next()).isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it3 = yowbxd6.XbU7b.aXYSYCVY(view).iterator();
            while (it3.hasNext()) {
                arrayList.addAll(eszJ2B0a((View) it3.next()));
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public static final void ivfTYNl(View view, JSONObject json) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strQLLw0g = yowbxd6.XbU7b.qLLw0g(view);
                String strRjljd6i = yowbxd6.XbU7b.rjljd6i(view);
                json.put("classname", view.getClass().getSimpleName());
                json.put("classtypebitmask", yowbxd6.XbU7b.eLbhX59K(view));
                if (strQLLw0g.length() > 0) {
                    json.put("text", strQLLw0g);
                }
                if (strRjljd6i.length() > 0) {
                    json.put("hint", strRjljd6i);
                }
                if (view instanceof EditText) {
                    json.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final String zDWsfFRp(View hostView) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            String strQLLw0g = yowbxd6.XbU7b.qLLw0g(hostView);
            if (strQLLw0g.length() > 0) {
                return strQLLw0g;
            }
            String strJoin = TextUtils.join(" ", eszJ2B0a.eLbhX59K(hostView));
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return null;
        }
    }

    public final List eLbhX59K(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : yowbxd6.XbU7b.aXYSYCVY(view)) {
                String strQLLw0g = yowbxd6.XbU7b.qLLw0g(view2);
                if (strQLLw0g.length() > 0) {
                    arrayList.add(strQLLw0g);
                }
                arrayList.addAll(eLbhX59K(view2));
            }
            return arrayList;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }
}
