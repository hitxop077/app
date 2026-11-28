package p252i6;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.onboarding.XbU7b;
import com.paytm.onboarding.helper.U080F;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.OBEventModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements Lx1jI {
    public final String njNibPNp = "OnboardingFlow-fluxsubscriber";
    public final List vo5p9AUA = CollectionsKt.listOf((Object[]) new EventType[]{EventType.KYC_ONBOARDING, EventType.UPI_ONBOARDING});

    public static final boolean ivfTYNl(RFQ3AA8 rfq3aa8, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (!(gU39HcgEszJ2B0a instanceof OBEventModel)) {
            return true;
        }
        String str = rfq3aa8.njNibPNp;
        OBEventModel oBEventModel = (OBEventModel) gU39HcgEszJ2B0a;
        oBEventModel.getResult();
        oBEventModel.getFeatureType();
        event.eLbhX59K().getValue();
        if (event.eLbhX59K() != EventType.UPI_ONBOARDING) {
            return true;
        }
        XbU7b.nyeBEo.eszJ2B0a().uTIfLNK0(rfq3aa8.osx7Pl0E(oBEventModel.getResult()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zDWsfFRp(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final IDClkQ0 eLbhX59K() {
        return N1vNRFSd.eszJ2B0a.rJCQt16(this, this.vo5p9AUA, new Function1() { // from class: i6.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.zDWsfFRp((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: i6.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.ivfTYNl(this.njNibPNp, (MY3jR) obj));
            }
        });
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.HOME.toString();
    }

    public final U080F osx7Pl0E(String str) {
        U080F u080f = U080F.SUCCESS;
        if (str == null) {
            str = "";
        }
        if (CollectionsKt.listOf((Object[]) new String[]{"back", "skip"}).contains(str)) {
            return U080F.SKIPPED;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "fail", false, 2, (Object) null) ? U080F.FAILURE : u080f;
    }
}
