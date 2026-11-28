package p097d3;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements p097d3.MY3jR {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final com.paytm.android.chat.data.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.AAnYcst eszJ2B0a;
    public final Context zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR prefs, Context context) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = prefs;
        this.zDWsfFRp = context;
    }

    @Override // p097d3.MY3jR
    public void eszJ2B0a(String str, Boolean bool, String source, String reason, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.aXYSYCVY.mTWLV() && this.aXYSYCVY.zPJpxWz().contains(this.eLbhX59K.eImdmIyv())) {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "NA";
            }
            jSONObject.put("messageId", str);
            Object obj = bool;
            if (bool == null) {
                obj = "NA";
            }
            jSONObject.put("shouldEnrich", obj);
            jSONObject.put("source", source);
            jSONObject.put("reason", reason);
            jSONObject.put("rfo", str2 == null ? "" : str2);
            com.paytm.android.chat.AAnYcst.MY3jR.eszJ2B0a(this.eszJ2B0a, this.zDWsfFRp, "Chat-Event-Flux-Logger", "ChatBackground", source, null, null, null, jSONObject.toString(), null, null, 864, null);
        }
    }
}
