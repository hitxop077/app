package Jn;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.homepage.fragment.SFHomeFragment;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.internal.EventFLuxHelper;
import net.one97.storefront.client.internal.HomeFluxActions;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p259id.LNd998w;
import p289jd.N1vNRFSd;
import p289jd.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MY3jR {
    public static final C0098MY3jR dUI84 = new C0098MY3jR(null);
    public static final int oZ7qYn = 8;
    public final String aXYSYCVY;
    public String eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final RFQ3AA8 ivfTYNl;
    public IDClkQ0 osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements EventFLuxHelper.EventFluxCallbackListener {
        public AAnYcst() {
        }

        public static final Unit aXYSYCVY(boolean z10) {
            return Unit.INSTANCE;
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onCollect(com.paytm.eventflux.sdk.MY3jR mY3jR) {
            HomeResponse previousHomeResponse;
            Long pageId;
            String string;
            String unused = MY3jR.this.aXYSYCVY;
            Objects.toString(mY3jR);
            GU39Hcg gU39HcgEszJ2B0a = mY3jR != null ? mY3jR.eszJ2B0a() : null;
            if (gU39HcgEszJ2B0a instanceof N1vNRFSd) {
                String unused2 = MY3jR.this.aXYSYCVY;
                GU39Hcg gU39HcgEszJ2B0a2 = mY3jR.eszJ2B0a();
                HicDZW hicDZWELbhX59K = mY3jR.eLbhX59K();
                Objects.toString(gU39HcgEszJ2B0a2);
                Objects.toString(hicDZWELbhX59K);
                GU39Hcg gU39HcgEszJ2B0a3 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a3, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.HomeEventFluxModel");
                N1vNRFSd n1vNRFSd = (N1vNRFSd) gU39HcgEszJ2B0a3;
                String unused3 = MY3jR.this.aXYSYCVY;
                mY3jR.toString();
                XbU7b xbU7bEszJ2B0a = n1vNRFSd.eszJ2B0a();
                if (Intrinsics.areEqual(xbU7bEszJ2B0a, XbU7b.W7Cnq5.aXYSYCVY)) {
                    if (MY3jR.this.eszJ2B0a instanceof HomeFluxActions) {
                        ((HomeFluxActions) MY3jR.this.eszJ2B0a).updateProfile();
                    }
                } else if (Intrinsics.areEqual(xbU7bEszJ2B0a, XbU7b.GU39Hcg.aXYSYCVY)) {
                    if (MY3jR.this.eszJ2B0a instanceof HomeFluxActions) {
                        ((HomeFluxActions) MY3jR.this.eszJ2B0a).updateProfileFlyout();
                    }
                } else if (Intrinsics.areEqual(xbU7bEszJ2B0a, XbU7b.HicDZW.aXYSYCVY)) {
                    String unused4 = MY3jR.this.aXYSYCVY;
                    GU39Hcg gU39HcgEszJ2B0a4 = mY3jR.eszJ2B0a();
                    HicDZW hicDZWELbhX59K2 = mY3jR.eLbhX59K();
                    Objects.toString(gU39HcgEszJ2B0a4);
                    Objects.toString(hicDZWELbhX59K2);
                    if (MY3jR.this.eszJ2B0a instanceof p259id.N1vNRFSd) {
                        ((p259id.N1vNRFSd) MY3jR.this.eszJ2B0a).n9X1Hwmn(n1vNRFSd.aXYSYCVY());
                    }
                } else if (Intrinsics.areEqual(xbU7bEszJ2B0a, XbU7b.RFQ3AA8.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, XbU7b.N1vNRFSd.aXYSYCVY)) {
                    String unused5 = MY3jR.this.aXYSYCVY;
                    GU39Hcg gU39HcgEszJ2B0a5 = mY3jR.eszJ2B0a();
                    HicDZW hicDZWELbhX59K3 = mY3jR.eLbhX59K();
                    Objects.toString(gU39HcgEszJ2B0a5);
                    Objects.toString(hicDZWELbhX59K3);
                    if (MY3jR.this.eszJ2B0a instanceof HomeFluxActions) {
                        ((HomeFluxActions) MY3jR.this.eszJ2B0a).onActivityResultReplica(n1vNRFSd.eszJ2B0a());
                    }
                } else {
                    MY3jR.this.osx7Pl0E(n1vNRFSd);
                }
            } else if (gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel) {
                String unused6 = MY3jR.this.aXYSYCVY;
                GU39Hcg gU39HcgEszJ2B0a6 = mY3jR.eszJ2B0a();
                HicDZW hicDZWELbhX59K4 = mY3jR.eLbhX59K();
                Objects.toString(gU39HcgEszJ2B0a6);
                Objects.toString(hicDZWELbhX59K4);
                GU39Hcg gU39HcgEszJ2B0a7 = mY3jR.eszJ2B0a();
                Intrinsics.checkNotNull(gU39HcgEszJ2B0a7, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.UpiProfileEventFluxModel");
                UpiProfileEventFluxModel upiProfileEventFluxModel = (UpiProfileEventFluxModel) gU39HcgEszJ2B0a7;
                String unused7 = MY3jR.this.aXYSYCVY;
                mY3jR.toString();
                if (upiProfileEventFluxModel.getUpiProfileUpdated() && (MY3jR.this.eszJ2B0a instanceof HomeFluxActions)) {
                    ((HomeFluxActions) MY3jR.this.eszJ2B0a).updateProfile();
                }
                MY3jR mY3jR2 = MY3jR.this;
                Context context = SFArtifact.getInstance().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean zDUI84 = mY3jR2.dUI84(context);
                String unused8 = MY3jR.this.aXYSYCVY;
                SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(SFConstants.PERSONALISED_UPI_ID_VIEW_TAG, new SFCacheDataType.BooleanTypeSF(zDUI84), true), true);
            } else {
                String str = "";
                if (gU39HcgEszJ2B0a instanceof SFEventModel) {
                    String unused9 = MY3jR.this.aXYSYCVY;
                    GU39Hcg gU39HcgEszJ2B0a8 = mY3jR.eszJ2B0a();
                    HicDZW hicDZWELbhX59K5 = mY3jR.eLbhX59K();
                    Objects.toString(gU39HcgEszJ2B0a8);
                    Objects.toString(hicDZWELbhX59K5);
                    GU39Hcg gU39HcgEszJ2B0a9 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(gU39HcgEszJ2B0a9, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.SFEventModel");
                    SFEventModel sFEventModel = (SFEventModel) gU39HcgEszJ2B0a9;
                    String unused10 = MY3jR.this.aXYSYCVY;
                    sFEventModel.getSfPageId();
                    mY3jR.toString();
                    if (TextUtils.isEmpty(MY3jR.this.eLbhX59K) || TextUtils.isEmpty(sFEventModel.getSfPageId()) || Intrinsics.areEqual(sFEventModel.getSfPageId(), MY3jR.this.eLbhX59K)) {
                        SFEventType sfEventType = sFEventModel.getSfEventType();
                        if (Intrinsics.areEqual(sfEventType, SFEventType.SF_WIDGET_REFRESH.INSTANCE)) {
                            if ((MY3jR.this.eszJ2B0a instanceof SFHomeFragment) && Intrinsics.areEqual(sFEventModel.getSfViewTag(), SFConstants.SF_REFRESH_LOCAL)) {
                                ((SFHomeFragment) MY3jR.this.eszJ2B0a).updateHeaderReminder(sFEventModel.getSfPageId(), sFEventModel.getSfMetaData());
                            }
                        } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_REMINDER_REMOVE_ITEM.INSTANCE)) {
                            if (StringsKt.equals$default(sFEventModel.getSfViewTag(), SFConstants.SF_REFRESH_REMINDER, false, 2, null)) {
                                if (MY3jR.this.eszJ2B0a instanceof SFHomeFragment) {
                                    ((SFHomeFragment) MY3jR.this.eszJ2B0a).refreshReminder(sFEventModel.getSfMetaData());
                                }
                            } else if (MY3jR.this.eszJ2B0a instanceof SFHomeFragment) {
                                SFHomeFragment sFHomeFragment = (SFHomeFragment) MY3jR.this.eszJ2B0a;
                                String sfItemUID = sFEventModel.getSfItemUID();
                                if (sfItemUID == null) {
                                    sfItemUID = "";
                                }
                                String sfMetaData = sFEventModel.getSfMetaData();
                                sFHomeFragment.removeReminder(sfItemUID, sfMetaData != null ? sfMetaData : "", new Function1() { // from class: Jn.AAnYcst
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return MY3jR.AAnYcst.aXYSYCVY(((Boolean) obj).booleanValue());
                                    }
                                });
                            }
                        } else if (Intrinsics.areEqual(sfEventType, SFEventType.SF_WIDGET_LOCAL_REFRESH.INSTANCE)) {
                            String unused11 = MY3jR.this.aXYSYCVY;
                            if (MY3jR.this.eszJ2B0a instanceof HomeFluxActions) {
                                String unused12 = MY3jR.this.aXYSYCVY;
                                ((HomeFluxActions) MY3jR.this.eszJ2B0a).refreshWidgetLocally(sFEventModel.getSfViewTag(), sFEventModel.getSfMetaData());
                            }
                        }
                    }
                } else {
                    if ((mY3jR != null ? mY3jR.eLbhX59K() : null) == EventType.LITE_BALANCE_REFRESH && (MY3jR.this.eszJ2B0a instanceof HomeFluxActions)) {
                        ((HomeFluxActions) MY3jR.this.eszJ2B0a).updateUPILitePill();
                        if ((MY3jR.this.eszJ2B0a instanceof SFContainer) && (previousHomeResponse = ((SFContainer) MY3jR.this.eszJ2B0a).getPreviousHomeResponse()) != null && (pageId = previousHomeResponse.getPageId()) != null && (string = pageId.toString()) != null) {
                            str = string;
                        }
                        MY3jR.this.oZ7qYn("LITE_BALANCE_REFRESH", str, mY3jR.aXYSYCVY().getPublisherName());
                    }
                }
            }
            return false;
        }

        @Override // net.one97.storefront.client.internal.EventFLuxHelper.EventFluxCallbackListener
        public boolean onFilter(com.paytm.eventflux.sdk.MY3jR mY3jR) {
            return true;
        }
    }

    /* JADX INFO: renamed from: Jn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0098MY3jR {
        public /* synthetic */ C0098MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0098MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            return "Home";
        }
    }

    public MY3jR(LNd998w fluxActionImpl) {
        Intrinsics.checkNotNullParameter(fluxActionImpl, "fluxActionImpl");
        this.eszJ2B0a = fluxActionImpl;
        this.aXYSYCVY = MY3jR.class.getSimpleName();
        this.zDWsfFRp = CollectionsKt.listOf((Object[]) new EventType[]{EventType.HOME_EVENT, EventType.LITE_BALANCE_REFRESH, EventType.UPI_PROFILE_CHANGE_EVENT, EventType.STOREFRONT_EVENT});
        this.ivfTYNl = new RFQ3AA8();
    }

    public final boolean dUI84(Context context) {
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.osx7Pl0E(applicationContext, CJRCommonNetworkCall.VerticalId.TPAP_UPI).qLLw0g("upiCustomVPAEnabled", false, false);
    }

    public final void oZ7qYn(String str, String str2, String str3) {
        Context context = SFArtifact.getInstance().getContext();
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", str);
        map.put(GAUtil.EVENT, "custom_event");
        map.put(GAUtil.CUSTOMER_ID, p497q7.LNd998w.gOqrBax(context));
        map.put(GAUtil.STOREFRONT_ID, str2);
        map.put("event_label3", str3);
        Unit unit = Unit.INSTANCE;
        communicationListener.sendCustomEventWithMap("custom_event", map, context);
    }

    public void osx7Pl0E(N1vNRFSd homeEventType) {
        Intrinsics.checkNotNullParameter(homeEventType, "homeEventType");
        Objects.toString(homeEventType);
        toString();
    }

    public final void qLLw0g() {
        this.osx7Pl0E = EventFLuxHelper.subscribe(this.ivfTYNl, this.zDWsfFRp, new AAnYcst());
    }

    public final void rjljd6i(String str) {
        this.eLbhX59K = str;
    }

    public final void zPJpxWz() {
        IDClkQ0 iDClkQ0 = this.osx7Pl0E;
        if (iDClkQ0 != null) {
            if (iDClkQ0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                iDClkQ0 = null;
            }
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }
}
