package p330kn;

import android.content.Context;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.consent.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements MY3jR {
    public final Context aXYSYCVY;
    public final String eszJ2B0a;

    public LNd998w() {
        String simpleName = LNd998w.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.eszJ2B0a = simpleName;
        this.aXYSYCVY = JQAVH.eszJ2B0a.mTWLV().getContext();
    }

    public static final Unit dUI84(LNd998w lNd998w, String str, boolean z10) {
        String str2 = lNd998w.eszJ2B0a;
        JQAVH.eszJ2B0a.d3penA(MapsKt.mapOf(TuplesKt.to(str, Boolean.valueOf(z10))));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(LNd998w lNd998w, Map map) {
        String str = lNd998w.eszJ2B0a;
        JQAVH.eszJ2B0a.d3penA(map);
        return Unit.INSTANCE;
    }

    @Override // p330kn.MY3jR
    public void aXYSYCVY(boolean z10, final Map consentMap, N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(consentMap, "consentMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (ivfTYNl(this.aXYSYCVY, listener)) {
            Objects.toString(consentMap);
            JQAVH.eszJ2B0a.mTWLV().updateConsentInUps(consentMap, z10, listener, new Function0() { // from class: kn.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LNd998w.osx7Pl0E(this.njNibPNp, consentMap);
                }
            });
        }
    }

    @Override // p330kn.MY3jR
    public void eszJ2B0a(boolean z10, final String consentKey, final boolean z11, net.one97.paytm.smssdk.consent.LNd998w listener) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (ivfTYNl(this.aXYSYCVY, listener)) {
            JQAVH.eszJ2B0a.mTWLV().updateConsentInUps(consentKey, z11, z10, listener, new Function0() { // from class: kn.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LNd998w.dUI84(this.njNibPNp, consentKey, z11);
                }
            });
        }
    }

    public boolean ivfTYNl(Context context, net.one97.paytm.smssdk.consent.LNd998w lNd998w) {
        return MY3jR.C1499MY3jR.eszJ2B0a(this, context, lNd998w);
    }
}
