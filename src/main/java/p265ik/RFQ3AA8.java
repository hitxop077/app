package p265ik;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p296jk.AAnYcst;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements Lx1jI {
    public AAnYcst gmzPK;
    public IDClkQ0 njNibPNp;
    public final List vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(AAnYcst mapperListener) {
            Intrinsics.checkNotNullParameter(mapperListener, "mapperListener");
            return new RFQ3AA8(mapperListener);
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8() {
        this.vo5p9AUA = CollectionsKt.listOf(EventType.H5_TO_ONBOARDING_FOR_MAPPER);
    }

    public static final boolean rjljd6i(final AAnYcst aAnYcst, final com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ik.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.zPJpxWz(event, aAnYcst);
            }
        });
        return true;
    }

    public static final void zPJpxWz(com.paytm.eventflux.sdk.MY3jR mY3jR, AAnYcst aAnYcst) {
        O0DWnU.eszJ2B0a("UPI_MAPPER", "MapperEventFluxSubscriber:: type:" + mY3jR.eLbhX59K() + ", data:" + mY3jR.eszJ2B0a());
        if (!(mY3jR.eszJ2B0a() instanceof H5MapperUpiEventModel)) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "Default callback");
            aAnYcst.eszJ2B0a(null);
        } else {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "MapperEventReceive!!");
            GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a();
            Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.H5MapperUpiEventModel");
            aAnYcst.eszJ2B0a((H5MapperUpiEventModel) gU39HcgEszJ2B0a);
        }
    }

    public final void dUI84() {
        AAnYcst aAnYcst = this.gmzPK;
        if (aAnYcst == null) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "Listener not registered!!");
            return;
        }
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapperListener");
            aAnYcst = null;
        }
        oZ7qYn(aAnYcst);
    }

    public final void eLbhX59K() {
        IDClkQ0 iDClkQ0ZDWsfFRp = zDWsfFRp();
        if (iDClkQ0ZDWsfFRp != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0ZDWsfFRp, null, 1, null);
            O0DWnU.eszJ2B0a("UPI_MAPPER", "MapperEventFluxSubscriber:: Job " + this.njNibPNp + " cancelled!!");
            this.njNibPNp = null;
        }
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.TPAP_UPI.toString();
    }

    public final void ivfTYNl(Activity activity, String responseCode, String source, String pulseLabel2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pulseLabel2, "pulseLabel2");
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        boolean zDUI84 = gyx10a.dUI84(activity);
        O0DWnU.eszJ2B0a("UPI_MAPPER", "[MapperEventFluxSubscriber.mapperH5Handling] source= " + source + ", RespCode= " + responseCode + ", isFirstBankLinked= " + zDUI84);
        if (Intrinsics.areEqual(responseCode, p449ok.MY3jR.H5_TYPE1.getResponseCode())) {
            if (zDUI84 && UpiGTMLoader.pv6OM().vzUOf(source)) {
                osx7Pl0E(activity, source, pulseLabel2, "h5_1");
                gyx10a.baBvqf(activity, false);
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(activity, UpiGTMLoader.pv6OM().sRtu3PUY());
                return;
            } else {
                AAnYcst aAnYcst = this.gmzPK;
                if (aAnYcst == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapperListener");
                    aAnYcst = null;
                }
                aAnYcst.eszJ2B0a(null);
                return;
            }
        }
        if (Intrinsics.areEqual(responseCode, p449ok.MY3jR.H5_TYPE2.getResponseCode())) {
            if (zDUI84 && UpiGTMLoader.pv6OM().tEbMphw(source)) {
                osx7Pl0E(activity, source, pulseLabel2, "h5_2");
                gyx10a.baBvqf(activity, false);
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(activity, UpiGTMLoader.pv6OM().ytgMq());
                return;
            } else {
                AAnYcst aAnYcst2 = this.gmzPK;
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapperListener");
                    aAnYcst2 = null;
                }
                aAnYcst2.eszJ2B0a(null);
                return;
            }
        }
        if (!Intrinsics.areEqual(responseCode, p449ok.MY3jR.H5_TYPE3.getResponseCode())) {
            AAnYcst aAnYcst3 = this.gmzPK;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapperListener");
                aAnYcst3 = null;
            }
            aAnYcst3.eszJ2B0a(null);
            return;
        }
        if (UpiGTMLoader.pv6OM().tsE7SX(source)) {
            osx7Pl0E(activity, source, pulseLabel2, "h5_3");
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(activity, UpiGTMLoader.pv6OM().lw3QOa());
            return;
        }
        AAnYcst aAnYcst4 = this.gmzPK;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapperListener");
            aAnYcst4 = null;
        }
        aAnYcst4.eszJ2B0a(null);
    }

    public final void oZ7qYn(final AAnYcst aAnYcst) {
        IDClkQ0 iDClkQ0 = this.njNibPNp;
        if (iDClkQ0 != null) {
            Boolean boolValueOf = iDClkQ0 != null ? Boolean.valueOf(iDClkQ0.isCancelled()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                return;
            }
        }
        IDClkQ0 iDClkQ0RtsRj = N1vNRFSd.rtsRj(N1vNRFSd.eszJ2B0a, this, this.vo5p9AUA, null, new Function1() { // from class: ik.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.rjljd6i(aAnYcst, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
        this.njNibPNp = iDClkQ0RtsRj;
        if (iDClkQ0RtsRj != null) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "MapperEventFluxSubscriber:: subscribed with " + iDClkQ0RtsRj);
        }
    }

    public final void osx7Pl0E(Activity activity, String str, String str2, String str3) {
        Qq2TyU2J.zDWsfFRp(activity, "mapper_in_bank_linking_flow", "h5_opened", str, str2, "", str3, "", "", "TPAP_UPI");
    }

    public final IDClkQ0 zDWsfFRp() {
        IDClkQ0 iDClkQ0 = this.njNibPNp;
        if (iDClkQ0 != null) {
            return iDClkQ0;
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(AAnYcst mapperListener) {
        this();
        Intrinsics.checkNotNullParameter(mapperListener, "mapperListener");
        this.gmzPK = mapperListener;
    }
}
