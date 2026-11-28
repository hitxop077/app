package besgcl9a;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RNKsLmd {
    public final String aXYSYCVY;
    public List eLbhX59K;
    public final dwu4u.MY3jR eszJ2B0a;
    public int ivfTYNl;
    public final List zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final String dUI84 = RNKsLmd.class.getSimpleName();
    public static final int oZ7qYn = 1000;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RNKsLmd(dwu4u.MY3jR attributionIdentifiers, String anonymousAppDeviceGUID) {
        Intrinsics.checkNotNullParameter(attributionIdentifiers, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(anonymousAppDeviceGUID, "anonymousAppDeviceGUID");
        this.eszJ2B0a = attributionIdentifiers;
        this.aXYSYCVY = anonymousAppDeviceGUID;
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new ArrayList();
    }

    public final synchronized void aXYSYCVY(boolean z10) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        if (z10) {
            try {
                this.eLbhX59K.addAll(this.zDWsfFRp);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return;
            }
        }
        this.zDWsfFRp.clear();
        this.ivfTYNl = 0;
    }

    public final synchronized int eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return 0;
        }
        try {
            return this.eLbhX59K.size();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return 0;
        }
    }

    public final synchronized void eszJ2B0a(LNd998w event) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.eLbhX59K.size() + this.zDWsfFRp.size() >= oZ7qYn) {
                this.ivfTYNl++;
            } else {
                this.eLbhX59K.add(event);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final int ivfTYNl(GraphRequest request, Context applicationContext, boolean z10, boolean z11) {
        Throwable th2;
        Throwable th3;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            try {
                synchronized (this) {
                    try {
                        int i10 = this.ivfTYNl;
                        jko0wcru.MY3jR mY3jR = jko0wcru.MY3jR.eszJ2B0a;
                        jko0wcru.MY3jR.zDWsfFRp(this.eLbhX59K);
                        this.zDWsfFRp.addAll(this.eLbhX59K);
                        this.eLbhX59K.clear();
                        JSONArray jSONArray = new JSONArray();
                        for (LNd998w lNd998w : this.zDWsfFRp) {
                            try {
                                if (!lNd998w.isChecksumValid()) {
                                    dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                                    dwu4u.RkdvoZ.akPTh9t(dUI84, Intrinsics.stringPlus("Event with invalid checksum: ", lNd998w));
                                } else if (z10 || !lNd998w.isImplicit()) {
                                    jSONArray.put(lNd998w.getJsonObject());
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                            }
                        }
                        if (jSONArray.length() != 0) {
                            Unit unit = Unit.INSTANCE;
                            osx7Pl0E(request, applicationContext, i10, jSONArray, z11);
                            return jSONArray.length();
                        }
                        try {
                            return 0;
                        } catch (Throwable th5) {
                            th2 = th5;
                            btgy23u.MY3jR.aXYSYCVY(th2, this);
                            return 0;
                        }
                    } catch (Throwable th6) {
                        th3 = th6;
                    }
                    throw th3;
                }
            } catch (Throwable th7) {
                th = th7;
                th2 = th;
                btgy23u.MY3jR.aXYSYCVY(th2, this);
                return 0;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final void osx7Pl0E(GraphRequest graphRequest, Context context, int i10, JSONArray jSONArray, boolean z10) {
        JSONObject jSONObject;
        try {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                hby71.GU39Hcg gU39Hcg = hby71.GU39Hcg.eszJ2B0a;
                jSONObject = hby71.GU39Hcg.eszJ2B0a(hby71.GU39Hcg.MY3jR.CUSTOM_APP_EVENTS, this.eszJ2B0a, this.aXYSYCVY, z10, context);
                if (this.ivfTYNl > 0) {
                    jSONObject.put("num_skipped_events", i10);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            graphRequest.fk0tr(jSONObject);
            Bundle bundleN84TFkA9 = graphRequest.n84TFkA9();
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "events.toString()");
            bundleN84TFkA9.putString("custom_events", string);
            graphRequest.ceTXybVl(string);
            graphRequest.egsKh(bundleN84TFkA9);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final synchronized List zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            List list = this.eLbhX59K;
            this.eLbhX59K = new ArrayList();
            return list;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }
}
