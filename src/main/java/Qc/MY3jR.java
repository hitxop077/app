package Qc;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final C0169MY3jR eszJ2B0a = new C0169MY3jR(null);

    /* JADX INFO: renamed from: Qc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0169MY3jR {
        public /* synthetic */ C0169MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Context contextParam, JSONObject jsonObject, Sc.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(contextParam, "contextParam");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                Rc.AAnYcst.eszJ2B0a(jsonObject);
                return new AAnYcst.MY3jR("someThingWentWrong");
            } catch (Exception unused) {
                return new AAnYcst.MY3jR("someThingWentWrong");
            }
        }

        public C0169MY3jR() {
        }
    }
}
