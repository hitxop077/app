package net.one97.paytm.sprintSdk;

import android.content.Context;
import com.paytm.sprint.sdk.asset.SprintAssetResolver;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements SprintAssetResolver {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final Map zDWsfFRp = MapsKt.mapOf(TuplesKt.to("picasso_default_placeholder", lqJkkIVotwJU.UFjbVuKj), TuplesKt.to("oauth_login_paytm_logo", "oauth_login_paytm_logo_dark"), TuplesKt.to("oauth_login_country_dropdown", "oauth_login_country_dropdown_dark"));
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // com.paytm.sprint.sdk.asset.SprintAssetResolver
    public Object resolveAsset(String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = (String) zDWsfFRp.get(name);
        if (str != null) {
            if (!z10) {
                str = null;
            }
            if (str != null) {
                try {
                    Integer numValueOf = Integer.valueOf(this.eszJ2B0a.getResources().getIdentifier(str, "drawable", this.eszJ2B0a.getPackageName()));
                    if (numValueOf.intValue() != 0) {
                        return numValueOf;
                    }
                    return null;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        return null;
    }
}
