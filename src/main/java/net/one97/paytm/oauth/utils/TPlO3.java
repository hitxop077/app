package net.one97.paytm.oauth.utils;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class TPlO3 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.oauth.utils.TPlO3$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1712MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[com.paytm.utility.pds.eventflux.GU39Hcg.values().length];
                try {
                    iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_FORCE_CLOSE_EVENT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_DISCARD_EVENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.paytm.utility.pds.eventflux.GU39Hcg.POPUP_REQUEST_REJECTED_EVENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }

        public final void eszJ2B0a(com.paytm.utility.pds.eventflux.HicDZW pdsResultModel, FragmentManager fragmentManager, String screenName, String fragmentTag) {
            Intrinsics.checkNotNullParameter(pdsResultModel, "pdsResultModel");
            Intrinsics.checkNotNullParameter(fragmentManager, aOrlEQzSQza.CNi);
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            Objects.toString(pdsResultModel);
            int i10 = C1712MY3jR.eszJ2B0a[pdsResultModel.eLbhX59K().ordinal()];
            if (i10 == 1) {
                Fragment fragmentIQPti = fragmentManager.iQPti(fragmentTag);
                if (fragmentIQPti != null) {
                    ((com.google.android.material.bottomsheet.RFQ3AA8) fragmentIQPti).dismiss();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("PopupDispatcher", screenName, "", pdsResultModel.zDWsfFRp() + " received POPUP_REQUEST_REJECTED_EVENT", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
                return;
            }
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("PopupDispatcher", screenName, "Winner Popup Id : " + pdsResultModel.ivfTYNl() + ", loser PopupId : " + pdsResultModel.zDWsfFRp(), pdsResultModel.zDWsfFRp() + " received POPUP_DISCARD_EVENT", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
        }
    }
}
