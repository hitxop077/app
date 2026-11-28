package net.one97.paytm.phoenix.plugin;

import Jq.nWf.npHpAFFKC;
import android.app.Activity;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAddCustomViewProvider;
import net.one97.paytm.phoenix.provider.PhoenixViewEventListener;
import net.one97.paytm.phoenix.provider.PhoenixViewResult;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CadWAic extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public enum AAnYcst {
        TITLE("title");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String type;

        AAnYcst(String str) {
            this.type = str;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements PhoenixViewEventListener {
        public final /* synthetic */ PhoenixActivity aXYSYCVY;
        public final /* synthetic */ H5Event eLbhX59K;

        public LNd998w(PhoenixActivity phoenixActivity, H5Event h5Event) {
            this.aXYSYCVY = phoenixActivity;
            this.eLbhX59K = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixViewEventListener
        public void onEventReceived(String action, String tag) throws JSONException {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (tag.length() == 0 || Intrinsics.areEqual(tag, npHpAFFKC.vFIiYoRJJc)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(GAUtil.EVENT, tag);
            if (!Intrinsics.areEqual(tag, CadWAic.this.rJCQt16())) {
                CadWAic.this.nyeBEo(this.aXYSYCVY, jSONObject);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            CadWAic.this.sendSuccessResult(new H5Event("paytmAddView", p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE, jSONObject2, "paytmAddView", false), jSONObject2, true);
            CadWAic.this.fk0tr(this.aXYSYCVY, this.eLbhX59K);
            this.aXYSYCVY.pkC1aPfm();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public enum MY3jR {
        PODS,
        H5;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[MY3jR.values().length];
            try {
                iArr2[MY3jR.PODS.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[MY3jR.H5.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public CadWAic() {
        super("paytmAddView");
        this.njNibPNp = "Unable to create the view. Reason : %s";
        String str = String.format("Unable to create the view. Reason : %s", Arrays.copyOf(new Object[]{"could not configure PODS view"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.vo5p9AUA = str;
        String str2 = String.format("Unable to create the view. Reason : %s", Arrays.copyOf(new Object[]{"Provider Not found"}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.gmzPK = str2;
        String str3 = String.format("Unable to create the view. Reason : %s", Arrays.copyOf(new Object[]{"parameter not found"}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        this.zYD7SXW6 = str3;
        String str4 = String.format("Unable to create the view. Reason : %s", Arrays.copyOf(new Object[]{"%s is not present in JSON"}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        this.xINpNt2d = str4;
        String str5 = String.format("Unable to create the view. Reason : %s", Arrays.copyOf(new Object[]{"invalid %s value in JSON"}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        this.fdmP9GD = str5;
        this.vskcqLTQ = "back";
    }

    public final PhoenixViewEventListener bsO5Vo(PhoenixActivity phoenixActivity, H5Event h5Event) {
        return new LNd998w(phoenixActivity, h5Event);
    }

    public final MY3jR c1pvtY(JSONObject jSONObject, H5Event h5Event) throws JSONException {
        JSONObject jSONObjectSMxPLer = sMxPLer(jSONObject, h5Event);
        if (jSONObjectSMxPLer == null) {
            return null;
        }
        String strOZ7qYn = Si.MY3jR.oZ7qYn(jSONObjectSMxPLer, "viewProvider");
        if (strOZ7qYn == null) {
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
            String str = String.format(this.xINpNt2d, Arrays.copyOf(new Object[]{"viewProvider"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            eTQUrp(h5Event, aAnYcst, str);
            return null;
        }
        try {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = strOZ7qYn.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return MY3jR.valueOf(upperCase);
        } catch (Exception unused) {
            Fi.AAnYcst aAnYcst2 = Fi.AAnYcst.INVALID_PARAM;
            String str2 = String.format(this.fdmP9GD, Arrays.copyOf(new Object[]{"viewProvider"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eTQUrp(h5Event, aAnYcst2, str2);
            return null;
        }
    }

    public final void eImdmIyv(PhoenixActivity phoenixActivity, H5Event h5Event, PhoenixAddCustomViewProvider phoenixAddCustomViewProvider) throws JSONException {
        PhoenixViewEventListener phoenixViewEventListenerBsO5Vo = bsO5Vo(phoenixActivity, h5Event);
        JSONObject jSONObjectOyaOvpOs = oyaOvpOs(h5Event.getParams(), h5Event);
        if (jSONObjectOyaOvpOs == null) {
            return;
        }
        PhoenixViewResult titleView = phoenixAddCustomViewProvider.getTitleView(phoenixActivity, jSONObjectOyaOvpOs, phoenixViewEventListenerBsO5Vo);
        if (!(titleView instanceof PhoenixViewResult.Failure)) {
            if (!(titleView instanceof PhoenixViewResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            phoenixActivity.addPodsToolBar(((PhoenixViewResult.Success) titleView).getView());
            wtGiK9b(phoenixActivity);
            return;
        }
        PhoenixViewResult.Failure failure = (PhoenixViewResult.Failure) titleView;
        if (failure.getErrorMessage().length() <= 0) {
            eTQUrp(h5Event, Fi.AAnYcst.NOT_FOUND, this.vo5p9AUA);
            return;
        }
        Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
        String str = String.format(this.njNibPNp, Arrays.copyOf(new Object[]{failure.getErrorMessage()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        eTQUrp(h5Event, aAnYcst, str);
    }

    public final void eTQUrp(H5Event h5Event, Fi.AAnYcst aAnYcst, String str) throws JSONException {
        EventPubSubManager eventPubSubManagerRjljd6i;
        sendCustomErrorMessage(h5Event, aAnYcst, str);
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (eventPubSubManagerRjljd6i = archServiceProviderImpl.rjljd6i()) == null) {
            return;
        }
        eventPubSubManagerRjljd6i.d3penA(h5Event);
    }

    public final void fk0tr(PhoenixActivity phoenixActivity, H5Event h5Event) {
        EventPubSubManager eventPubSubManagerRjljd6i = phoenixActivity.yfybksym().rjljd6i();
        if (eventPubSubManagerRjljd6i != null) {
            eventPubSubManagerRjljd6i.d3penA(h5Event);
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        return jdF33N(event);
    }

    public final AAnYcst jAM6dcNA(JSONObject jSONObject, H5Event h5Event) throws JSONException {
        String strOZ7qYn = Si.MY3jR.oZ7qYn(jSONObject, "injectedViewType");
        if (strOZ7qYn == null) {
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
            String str = String.format(this.xINpNt2d, Arrays.copyOf(new Object[]{"injectedViewType"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            eTQUrp(h5Event, aAnYcst, str);
            return null;
        }
        try {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = strOZ7qYn.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return AAnYcst.valueOf(upperCase);
        } catch (Exception unused) {
            Fi.AAnYcst aAnYcst2 = Fi.AAnYcst.INVALID_PARAM;
            String str2 = String.format(this.fdmP9GD, Arrays.copyOf(new Object[]{"injectedViewType"}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eTQUrp(h5Event, aAnYcst2, str2);
            return null;
        }
    }

    public final boolean jdF33N(H5Event h5Event) throws JSONException {
        JSONObject params;
        PhoenixActivity phoenixActivityRtsRj = rtsRj(h5Event);
        if (phoenixActivityRtsRj == null) {
            return false;
        }
        if (Intrinsics.areEqual(h5Event.getMsgType(), "unsubscribe")) {
            fk0tr(phoenixActivityRtsRj, h5Event);
            return false;
        }
        if (h5Event.getParams() == null || ((params = h5Event.getParams()) != null && params.has("funcName"))) {
            eTQUrp(h5Event, Fi.AAnYcst.INVALID_PARAM, this.zYD7SXW6);
            return false;
        }
        PhoenixAddCustomViewProvider phoenixAddCustomViewProviderN84TFkA9 = n84TFkA9(phoenixActivityRtsRj, h5Event);
        if (phoenixAddCustomViewProviderN84TFkA9 == null) {
            return false;
        }
        JSONObject params2 = h5Event.getParams();
        AAnYcst aAnYcstJAM6dcNA = params2 != null ? jAM6dcNA(params2, h5Event) : null;
        if ((aAnYcstJAM6dcNA == null ? -1 : RFQ3AA8.eszJ2B0a[aAnYcstJAM6dcNA.ordinal()]) == 1) {
            mK94T(phoenixActivityRtsRj, h5Event, phoenixAddCustomViewProviderN84TFkA9);
        }
        return false;
    }

    public final void mK94T(PhoenixActivity phoenixActivity, H5Event h5Event, PhoenixAddCustomViewProvider phoenixAddCustomViewProvider) throws JSONException {
        JSONObject params = h5Event.getParams();
        MY3jR mY3jRC1pvtY = params != null ? c1pvtY(params, h5Event) : null;
        int i10 = mY3jRC1pvtY == null ? -1 : RFQ3AA8.aXYSYCVY[mY3jRC1pvtY.ordinal()];
        if (i10 == 1) {
            eImdmIyv(phoenixActivity, h5Event, phoenixAddCustomViewProvider);
            return;
        }
        if (i10 == 2) {
            phoenixActivity.pnM8H();
            wtGiK9b(phoenixActivity);
        } else {
            Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
            String str = String.format(this.fdmP9GD, Arrays.copyOf(new Object[]{"viewProvider"}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            eTQUrp(h5Event, aAnYcst, str);
        }
    }

    public final PhoenixAddCustomViewProvider n84TFkA9(PhoenixActivity phoenixActivity, H5Event h5Event) throws JSONException {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAddCustomViewProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAddCustomViewProvider phoenixAddCustomViewProvider = (PhoenixAddCustomViewProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAddCustomViewProvider != null) {
            return phoenixAddCustomViewProvider;
        }
        sendError(h5Event, Fi.AAnYcst.FORBIDDEN, this.gmzPK);
        fk0tr(phoenixActivity, h5Event);
        return null;
    }

    public final void nyeBEo(PhoenixActivity phoenixActivity, JSONObject jSONObject) throws JSONException {
        PhoenixManager.sendDataOnSubscribeEventViaIntent("paytmAddView", jSONObject, phoenixActivity);
    }

    public final JSONObject oyaOvpOs(JSONObject jSONObject, H5Event h5Event) throws JSONException {
        JSONObject jSONObjectSMxPLer = sMxPLer(jSONObject, h5Event);
        if (jSONObjectSMxPLer == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectSMxPLer.optJSONObject("podsTitleConfig");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
        String str = String.format(this.xINpNt2d, Arrays.copyOf(new Object[]{"podsTitleConfig"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        eTQUrp(h5Event, aAnYcst, str);
        return null;
    }

    public final String rJCQt16() {
        return this.vskcqLTQ;
    }

    public final PhoenixActivity rtsRj(H5Event h5Event) throws JSONException {
        if (h5Event.getActivity() == null || !(h5Event.getActivity() instanceof PhoenixActivity)) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, h5Event, Fi.AAnYcst.FORBIDDEN, null, 4, null);
            return null;
        }
        Activity activity = h5Event.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.phoenix.ui.PhoenixActivity");
        return (PhoenixActivity) activity;
    }

    public final JSONObject sMxPLer(JSONObject jSONObject, H5Event h5Event) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("viewConfig") : null;
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        Fi.AAnYcst aAnYcst = Fi.AAnYcst.INVALID_PARAM;
        String str = String.format(this.xINpNt2d, Arrays.copyOf(new Object[]{"viewConfig"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        eTQUrp(h5Event, aAnYcst, str);
        return null;
    }

    public final void wtGiK9b(PhoenixActivity phoenixActivity) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        PhoenixManager.sendDataOnSubscribeEventViaIntent("paytmAddView", jSONObject, phoenixActivity);
    }
}
