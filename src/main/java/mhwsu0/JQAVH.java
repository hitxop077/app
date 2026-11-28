package mhwsu0;

import android.os.Bundle;
import android.view.View;
import besgcl9a.Qq2TyU2J;
import com.facebook.GraphRequest;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import dwu4u.RkdvoZ;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements View.OnClickListener {
    public final WeakReference gmzPK;
    public final View.OnClickListener njNibPNp;
    public final WeakReference vo5p9AUA;
    public final String zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final Set fdmP9GD = new HashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void dUI84(String queriedEvent, String buttonText) {
            Intrinsics.checkNotNullParameter(queriedEvent, "$queriedEvent");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            JQAVH.xINpNt2d.ivfTYNl(queriedEvent, buttonText, new float[0]);
        }

        public final void ivfTYNl(String str, String str2, float[] fArr) {
            if (N1vNRFSd.osx7Pl0E(str)) {
                new Qq2TyU2J(O5Z56VT6.q1ORKN()).ivfTYNl(str, str2);
            } else if (N1vNRFSd.ivfTYNl(str)) {
                oZ7qYn(str, str2, fArr);
            }
        }

        public final void oZ7qYn(String str, String str2, float[] fArr) {
            Bundle bundle = new Bundle();
            try {
                bundle.putString(SFMiYa.KEY_EVENT_NAME, str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = new StringBuilder();
                int length = fArr.length;
                int i10 = 0;
                while (i10 < length) {
                    float f10 = fArr[i10];
                    i10++;
                    sb2.append(f10);
                    sb2.append(",");
                }
                jSONObject.put("dense", sb2.toString());
                jSONObject.put("button_text", str2);
                bundle.putString("metadata", jSONObject.toString());
                GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{O5Z56VT6.uTIfLNK0()}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
                GraphRequest graphRequestETQUrp = rfq3aa8.eTQUrp(null, str3, null, null);
                graphRequestETQUrp.egsKh(bundle);
                graphRequestETQUrp.qLLw0g();
            } catch (JSONException unused) {
            }
        }

        public final boolean osx7Pl0E(String str, final String str2) {
            final String strZDWsfFRp = AAnYcst.zDWsfFRp(str);
            if (strZDWsfFRp == null) {
                return false;
            }
            if (Intrinsics.areEqual(strZDWsfFRp, StateTabSnapshotBuilder.GROUP_OTHER)) {
                return true;
            }
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            RkdvoZ.e13FQ6(new Runnable() { // from class: mhwsu0.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.MY3jR.dUI84(strZDWsfFRp, str2);
                }
            });
            return true;
        }

        public final void zDWsfFRp(View hostView, View rootView, String activityName) {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            int iHashCode = hostView.hashCode();
            if (JQAVH.aXYSYCVY().contains(Integer.valueOf(iHashCode))) {
                return;
            }
            yowbxd6.XbU7b xbU7b = yowbxd6.XbU7b.eszJ2B0a;
            yowbxd6.XbU7b.jAM6dcNA(hostView, new JQAVH(hostView, rootView, activityName, null));
            JQAVH.aXYSYCVY().add(Integer.valueOf(iHashCode));
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JQAVH(View view, View view2, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, str);
    }

    public static final /* synthetic */ Set aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(JQAVH.class)) {
            return null;
        }
        try {
            return fdmP9GD;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, JQAVH.class);
            return null;
        }
    }

    public static final void zDWsfFRp(JSONObject viewData, String buttonText, JQAVH this$0, String pathID) {
        if (btgy23u.MY3jR.zDWsfFRp(JQAVH.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(viewData, "$viewData");
            Intrinsics.checkNotNullParameter(buttonText, "$buttonText");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(pathID, "$pathID");
            try {
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                String strOyaOvpOs = RkdvoZ.oyaOvpOs(O5Z56VT6.q1ORKN());
                if (strOyaOvpOs == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strOyaOvpOs.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                float[] fArrEszJ2B0a = mhwsu0.MY3jR.eszJ2B0a(viewData, lowerCase);
                String strELbhX59K = mhwsu0.MY3jR.eLbhX59K(buttonText, this$0.zYD7SXW6, lowerCase);
                if (fArrEszJ2B0a == null) {
                    return;
                }
                spfdptq.XbU7b xbU7b = spfdptq.XbU7b.eszJ2B0a;
                String[] strArrRJCQt16 = spfdptq.XbU7b.rJCQt16(spfdptq.XbU7b.MY3jR.MTML_APP_EVENT_PREDICTION, new float[][]{fArrEszJ2B0a}, new String[]{strELbhX59K});
                if (strArrRJCQt16 == null) {
                    return;
                }
                String str = strArrRJCQt16[0];
                AAnYcst.eszJ2B0a(pathID, str);
                if (Intrinsics.areEqual(str, StateTabSnapshotBuilder.GROUP_OTHER)) {
                    return;
                }
                xINpNt2d.ivfTYNl(str, buttonText, fArrEszJ2B0a);
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, JQAVH.class);
        }
    }

    public final void eLbhX59K(final String str, final String str2, final JSONObject jSONObject) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            RkdvoZ.e13FQ6(new Runnable() { // from class: mhwsu0.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.zDWsfFRp(jSONObject, str2, this, str);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            View view = (View) this.vo5p9AUA.get();
            View view2 = (View) this.gmzPK.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strZDWsfFRp = RFQ3AA8.zDWsfFRp(view2);
                String strAXYSYCVY = AAnYcst.aXYSYCVY(view2, strZDWsfFRp);
                if (strAXYSYCVY != null && !xINpNt2d.osx7Pl0E(strAXYSYCVY, strZDWsfFRp)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(SFConstants.VIEW, RFQ3AA8.aXYSYCVY(view, view2));
                    jSONObject.put(SFMiYa.KEY_OB_SCREENNAME, this.zYD7SXW6);
                    eLbhX59K(strAXYSYCVY, strZDWsfFRp, jSONObject);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            View.OnClickListener onClickListener = this.njNibPNp;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public JQAVH(View view, View view2, String str) {
        this.njNibPNp = yowbxd6.XbU7b.dUI84(view);
        this.vo5p9AUA = new WeakReference(view2);
        this.gmzPK = new WeakReference(view);
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.zYD7SXW6 = StringsKt.replace$default(lowerCase, "activity", "", false, 4, (Object) null);
    }
}
