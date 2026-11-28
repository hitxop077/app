package net.one97.paytm.eventflux;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.eventflux.EventFluxLoggerImpl;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p525r5.AAnYcst;
import p525r5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class EventFluxLoggerImpl implements p525r5.MY3jR {
    public static final Companion aXYSYCVY = new Companion(null);
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(String str) {
            if (str != null && !StringsKt.equals(str, SFMiYa.SMS_CONSENT_LIST_V2, false)) {
                try {
                    Object objFromJson = new Gson().fromJson(str, new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.eventflux.EventFluxLoggerImpl$Companion$isLoggingEnabledForThisUser$listType$1
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    if (((List) objFromJson).contains(Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY()))) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.PARSING_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.INVALID_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RFQ3AA8.PUBLISHER_REGISTRATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RFQ3AA8.SUBSCRIBER_REGISTRATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RFQ3AA8.CYCLE_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RFQ3AA8.POST_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RFQ3AA8.HANDLE_EVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
        }
    }

    public EventFluxLoggerImpl(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public static final void eLbhX59K(PI2oT3rO.N1vNRFSd n1vNRFSd) {
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p525r5.MY3jR
    public void eszJ2B0a(AAnYcst event) {
        boolean z10;
        Intrinsics.checkNotNullParameter(event, "event");
        final PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("eventflux");
        n1vNRFSd.cNOKsX(event.zDWsfFRp().getValue());
        n1vNRFSd.vBYu1(event.ivfTYNl());
        n1vNRFSd.pIeOLUO0(event.eszJ2B0a());
        n1vNRFSd.pfHToxF(event.eLbhX59K());
        n1vNRFSd.u4hrVG5i(event.aXYSYCVY());
        switch (MY3jR.eszJ2B0a[event.zDWsfFRp().ordinal()]) {
            case 1:
            case 2:
                z10 = true;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                z10 = this.eszJ2B0a;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (z10) {
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: id.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    EventFluxLoggerImpl.eLbhX59K(n1vNRFSd);
                }
            });
        }
    }
}
