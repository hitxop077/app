package Zj;

import Ij.UpiMultiPspAvailabilityModel;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity;
import net.one97.paytm.pluginupi.accountlinking.multilinking.view.activity.UpiAddBankHelperActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.Kuh1mAB7;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UjGBKKw;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public static volatile GU39Hcg dUI84;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public Dialog aXYSYCVY;
    public by9d0b1.AAnYcst eLbhX59K;
    public int eszJ2B0a = -1;
    public final UjGBKKw zDWsfFRp = new Kuh1mAB7();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Function1 eszJ2B0a;
        public final /* synthetic */ Function1 zDWsfFRp;

        public AAnYcst(Function1 function1, GU39Hcg gU39Hcg, Context context, Function1 function2) {
            this.eszJ2B0a = function1;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = context;
            this.zDWsfFRp = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            this.eszJ2B0a.invoke(this.aXYSYCVY.uYRSwDm(this.eLbhX59K));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            Function1 function1 = this.zDWsfFRp;
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            }
            function1.invoke(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;
        public final /* synthetic */ Function1 eszJ2B0a;
        public final /* synthetic */ Function1 zDWsfFRp;

        public LNd998w(Function1 function1, GU39Hcg gU39Hcg, Context context, Function1 function2) {
            this.eszJ2B0a = function1;
            this.aXYSYCVY = gU39Hcg;
            this.eLbhX59K = context;
            this.zDWsfFRp = function2;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiMultiPspAvailabilityModel upiMultiPspAvailabilityModel = (UpiMultiPspAvailabilityModel) sFMiYa;
            if (upiMultiPspAvailabilityModel == null) {
                this.zDWsfFRp.invoke(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            } else {
                if (StringsKt.equals("success", upiMultiPspAvailabilityModel.getStatus(), true)) {
                    this.eszJ2B0a.invoke(this.aXYSYCVY.uYRSwDm(this.eLbhX59K));
                    return;
                }
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setmErrorCode(upiMultiPspAvailabilityModel.getRespCode());
                this.zDWsfFRp.invoke(n1vNRFSd);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            Function1 function1 = this.zDWsfFRp;
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            }
            function1.invoke(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a() {
            GU39Hcg gU39Hcg;
            GU39Hcg gU39Hcg2 = GU39Hcg.dUI84;
            if (gU39Hcg2 != null) {
                return gU39Hcg2;
            }
            synchronized (this) {
                gU39Hcg = GU39Hcg.dUI84;
                if (gU39Hcg == null) {
                    gU39Hcg = new GU39Hcg();
                    GU39Hcg.dUI84 = gU39Hcg;
                }
            }
            return gU39Hcg;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ Fragment eLbhX59K;
        public final /* synthetic */ Context ivfTYNl;
        public final /* synthetic */ Function1 zDWsfFRp;

        public RFQ3AA8(Activity activity, Fragment fragment, Function1 function1, Context context) {
            this.aXYSYCVY = activity;
            this.eLbhX59K = fragment;
            this.zDWsfFRp = function1;
            this.ivfTYNl = context;
        }

        public static final void eLbhX59K(Context context) {
            Toast.makeText(context, "Upi state can't be refresh, Try with re-login!", 0).show();
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (GU39Hcg.this.ceTXybVl()) {
                GU39Hcg.this.c1pvtY(this.aXYSYCVY, this.eLbhX59K);
            }
            this.zDWsfFRp.invoke(GU39Hcg.this.uYRSwDm(this.ivfTYNl));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (GU39Hcg.this.ceTXybVl()) {
                GU39Hcg.this.c1pvtY(this.aXYSYCVY, this.eLbhX59K);
            }
            Activity activity = this.aXYSYCVY;
            if (activity == null) {
                Fragment fragment = this.eLbhX59K;
                activity = fragment != null ? fragment.getActivity() : null;
            }
            if (activity != null) {
                final Context context = this.ivfTYNl;
                activity.runOnUiThread(new Runnable() { // from class: Zj.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        GU39Hcg.RFQ3AA8.eLbhX59K(context);
                    }
                });
            }
        }
    }

    public static final void aNB31q(Activity activity, Activity activity2, GU39Hcg gU39Hcg) {
        Dialog dialog;
        if (activity == null) {
            return;
        }
        if (activity2 == null || !(activity2.isFinishing() || activity2.isDestroyed())) {
            if (gU39Hcg.aXYSYCVY == null) {
                gU39Hcg.aXYSYCVY = VVpVRy.c1pvtY(activity);
            }
            Dialog dialog2 = gU39Hcg.aXYSYCVY;
            if (dialog2 == null || dialog2 == null || dialog2.isShowing() || (dialog = gU39Hcg.aXYSYCVY) == null) {
                return;
            }
            dialog.show();
        }
    }

    public static final void eImdmIyv(Activity activity, Activity activity2, GU39Hcg gU39Hcg) {
        Dialog dialog;
        Dialog dialog2;
        if (activity == null) {
            return;
        }
        if ((activity2 != null && (activity2.isFinishing() || activity2.isDestroyed())) || (dialog = gU39Hcg.aXYSYCVY) == null || dialog == null || !dialog.isShowing() || (dialog2 = gU39Hcg.aXYSYCVY) == null) {
            return;
        }
        dialog2.dismiss();
    }

    public static /* synthetic */ void eTQUrp(GU39Hcg gU39Hcg, Activity activity, Fragment fragment, Bundle bundle, int i10, Class cls, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if ((i11 & 8) != 0) {
            i10 = 536870912;
        }
        gU39Hcg.mK94T(activity, fragment, bundle2, i10, cls);
    }

    public static final GU39Hcg mTWLV() {
        return ivfTYNl.eszJ2B0a();
    }

    public static /* synthetic */ void q1ORKN(GU39Hcg gU39Hcg, Activity activity, Fragment fragment, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            activity = null;
        }
        if ((i10 & 2) != 0) {
            fragment = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gU39Hcg.zPJpxWz(activity, fragment, function1, z10);
    }

    public final boolean bsO5Vo(Context context) {
        if (context != null) {
            return this.zDWsfFRp.ivfTYNl(context);
        }
        return false;
    }

    public final void c1pvtY(final Activity activity, Fragment fragment) {
        final Activity activity2;
        if (activity == null && fragment == null) {
            return;
        }
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (activity.isDestroyed()) {
                    return;
                }
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("UPI_OB", e10.getMessage());
                return;
            }
        }
        if (fragment == null || (fragment.isAdded() && fragment.isVisible())) {
            if (activity == null) {
                activity2 = fragment != null ? fragment.getActivity() : null;
            } else {
                activity2 = activity;
            }
            if (activity2 != null) {
                activity2.runOnUiThread(new Runnable() { // from class: Zj.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        GU39Hcg.eImdmIyv(activity2, activity, this);
                    }
                });
            }
        }
    }

    public final boolean ceTXybVl() {
        return UpiGTMLoader.pv6OM().njNibPNp();
    }

    public final boolean d3penA(Context context) {
        if (context != null) {
            return Vj.MY3jR.rjljd6i(context, null).uTIfLNK0();
        }
        return false;
    }

    public final void dUI84(Activity activity, Fragment fragment, String str, BankLinkingMetaData bankLinkingMetaData, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putInt("bank_selection_type", 205);
        bundle.putString("vpa", str);
        bundle.putInt("self_destroy", 203);
        bundle.putString("extra_screenName", str2);
        if (str3.length() == 0) {
            str3 = "bank_linking_via_lap";
        }
        bundle.putString(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str3);
        bundle.putParcelable("upi_plugin_bank_linking_data", bankLinkingMetaData);
        Unit unit = Unit.INSTANCE;
        eTQUrp(this, activity, fragment, bundle, 0, UpiAddBankHelperActivity.class, 8, null);
    }

    public final boolean egsKh(Context context) {
        if (context != null) {
            return this.zDWsfFRp.eTQUrp(context);
        }
        return false;
    }

    public final boolean f4bPf(Context context) {
        if (context != null) {
            return this.zDWsfFRp.eImdmIyv(context);
        }
        return false;
    }

    public final void fIz14cTt(Activity activity, Fragment fragment, boolean z10, boolean z11, boolean z12, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String str, String str2) {
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("upi_plugin_multi_bank_internal_flow", true);
            bundle.putBoolean("upi_plugin_show_congratulations_state", z11);
            bundle.putString("source", "auth");
            bundle.putString("extra_screenName", str);
            if (str2.length() == 0) {
                str2 = "bank_linking_via_benefit";
            }
            bundle.putString(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
            Unit unit = Unit.INSTANCE;
            mK94T(activity, fragment, bundle, 536870912, SignUpAddBankActivity.class);
        }
    }

    public final boolean fk0tr(Context context) {
        Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return false;
        }
        return this.zDWsfFRp.mK94T(applicationContext);
    }

    public final boolean gA0EO(Context context) {
        return f4bPf(context) && d3penA(context) && fk0tr(context);
    }

    public final List jAM6dcNA(Context context) {
        List listAXYSYCVY;
        return (context == null || (listAXYSYCVY = this.zDWsfFRp.aXYSYCVY(context)) == null) ? new ArrayList() : listAXYSYCVY;
    }

    public final boolean jdF33N(Context context) {
        return (context == null || this.zDWsfFRp.mK94T(context) || !d3penA(context)) ? false : true;
    }

    public final void mK94T(Activity activity, Fragment fragment, Bundle bundle, int i10, Class cls) {
        by9d0b1.AAnYcst aAnYcst;
        by9d0b1.AAnYcst aAnYcst2;
        by9d0b1.AAnYcst aAnYcst3 = this.eLbhX59K;
        if (aAnYcst3 != null) {
            if ((aAnYcst3 != null ? aAnYcst3.eszJ2B0a() : null) != null) {
                if (fragment == null) {
                    if (activity == null || (aAnYcst = this.eLbhX59K) == null) {
                        return;
                    }
                    Intent intent = new Intent(activity, (Class<?>) cls);
                    intent.putExtras(bundle);
                    intent.setFlags(i10);
                    aAnYcst.aXYSYCVY(intent);
                    return;
                }
                if (!fragment.isAdded() || fragment.getActivity() == null || fragment.requireActivity().isFinishing() || (aAnYcst2 = this.eLbhX59K) == null) {
                    return;
                }
                Intent intent2 = new Intent(fragment.requireActivity(), (Class<?>) cls);
                intent2.putExtras(bundle);
                intent2.setFlags(i10);
                aAnYcst2.aXYSYCVY(intent2);
                return;
            }
        }
        if (fragment == null) {
            if (activity != null) {
                Intent intent3 = new Intent(activity, (Class<?>) cls);
                intent3.putExtras(bundle);
                intent3.setFlags(i10);
                activity.startActivityForResult(intent3, this.eszJ2B0a);
                return;
            }
            return;
        }
        if (!fragment.isAdded() || fragment.getActivity() == null || fragment.requireActivity().isFinishing()) {
            return;
        }
        Intent intent4 = new Intent(fragment.requireActivity(), (Class<?>) cls);
        intent4.putExtras(bundle);
        intent4.setFlags(i10);
        fragment.startActivityForResult(intent4, this.eszJ2B0a);
    }

    public final boolean myMyVU(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return this.zDWsfFRp.eImdmIyv(context);
    }

    public final List n84TFkA9(Context context) {
        List listUYRSwDm;
        return (context == null || (listUYRSwDm = this.zDWsfFRp.uYRSwDm(context)) == null) ? new ArrayList() : listUYRSwDm;
    }

    public final void nyeBEo(Activity activity, Fragment fragment, Function0 function0, String str, String str2) {
        if (activity == null && fragment == null) {
            return;
        }
        p023ak.AAnYcst aAnYcst = (p023ak.AAnYcst) function0.invoke();
        if (!(aAnYcst instanceof p023ak.AAnYcst.C0276AAnYcst)) {
            if (aAnYcst instanceof ak.AAnYcst.MY3jR) {
                O0DWnU.eszJ2B0a("UPI_OB", "AddBank");
                Object objInvoke = function0.invoke();
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type net.one97.paytm.pluginupi.helper.model.OnboardingFlow.AddBank");
                dUI84(activity, fragment, "", ((ak.AAnYcst.MY3jR) objInvoke).eszJ2B0a(), str, str2);
                return;
            }
            return;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "NewUserOnboarding");
        Object objInvoke2 = function0.invoke();
        Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.helper.model.OnboardingFlow.NewUserOnboarding");
        boolean zZDWsfFRp = ((p023ak.AAnYcst.C0276AAnYcst) objInvoke2).zDWsfFRp();
        Object objInvoke3 = function0.invoke();
        Intrinsics.checkNotNull(objInvoke3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.helper.model.OnboardingFlow.NewUserOnboarding");
        boolean zAXYSYCVY = ((p023ak.AAnYcst.C0276AAnYcst) objInvoke3).aXYSYCVY();
        Object objInvoke4 = function0.invoke();
        Intrinsics.checkNotNull(objInvoke4, "null cannot be cast to non-null type net.one97.paytm.pluginupi.helper.model.OnboardingFlow.NewUserOnboarding");
        boolean zELbhX59K = ((p023ak.AAnYcst.C0276AAnYcst) objInvoke4).eLbhX59K();
        Object objInvoke5 = function0.invoke();
        Intrinsics.checkNotNull(objInvoke5, "null cannot be cast to non-null type net.one97.paytm.pluginupi.helper.model.OnboardingFlow.NewUserOnboarding");
        fIz14cTt(activity, fragment, zZDWsfFRp, zAXYSYCVY, zELbhX59K, ((p023ak.AAnYcst.C0276AAnYcst) objInvoke5).eszJ2B0a(), str, str2);
    }

    public final void oZ7qYn() {
        dUI84 = null;
    }

    public final List oyaOvpOs(Context context) {
        List listRjljd6i;
        return (context == null || (listRjljd6i = this.zDWsfFRp.rjljd6i(context)) == null) ? CollectionsKt.emptyList() : listRjljd6i;
    }

    public final void qLLw0g(Context context, Function1 state, Function1 onErrorResponse, boolean z10) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onErrorResponse, "onErrorResponse");
        if (context != null) {
            if (net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null).pXVfQS()) {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer true");
            } else {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer false");
                z10 = true;
            }
        }
        if (context == null) {
            return;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => mRefreshRequired: " + z10);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdAXYSYCVY = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null);
        if (z10) {
            n1vNRFSdAXYSYCVY.uTIfLNK0(new AAnYcst(state, this, context, onErrorResponse), "", "");
            return;
        }
        if (n1vNRFSdAXYSYCVY.baBvqf()) {
            O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession true");
        } else {
            n1vNRFSdAXYSYCVY.uTIfLNK0(null, "", "");
            O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession false");
        }
        state.invoke(uYRSwDm(context));
    }

    public final boolean rJCQt16(Context context) {
        if (context != null) {
            return this.zDWsfFRp.zPJpxWz(context);
        }
        return false;
    }

    public final boolean rjljd6i(Context context) {
        if (context != null) {
            return this.zDWsfFRp.c1pvtY(context);
        }
        return false;
    }

    public final UjGBKKw rtsRj() {
        return this.zDWsfFRp;
    }

    public final boolean sMxPLer(Context context) {
        if (context != null) {
            return this.zDWsfFRp.n84TFkA9(context);
        }
        return false;
    }

    public final void sgXstV(Context context, DeepLinkData deepLinkData) {
        String mDeepLinkUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent(context, (Class<?>) UpiPluginBankLAPActivity.class);
        String mDeepLinkUrl2 = deepLinkData.getMDeepLinkUrl();
        if ((mDeepLinkUrl2 == null || !StringsKt.contains$default((CharSequence) mDeepLinkUrl2, (CharSequence) "IFSC", false, 2, (Object) null)) && ((mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) == null || !StringsKt.contains$default((CharSequence) mDeepLinkUrl, (CharSequence) "psp", false, 2, (Object) null))) {
            context.startActivity(intent);
            return;
        }
        String queryParameter = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("IFSC");
        String queryParameter2 = Uri.parse(deepLinkData.getMDeepLinkUrl()).getQueryParameter("psp");
        if (queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) {
            intent.putExtra("upi_plugin_extra_preferred_psp", queryParameter2);
        }
        if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
            context.startActivity(intent);
        } else {
            SingleBankLinkingActivity.INSTANCE.aXYSYCVY(context, queryParameter, queryParameter2);
        }
    }

    public final void uTIfLNK0(Context context, Function1 state, Function1 onErrorResponse, boolean z10) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onErrorResponse, "onErrorResponse");
        if (context != null) {
            if (net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null).pXVfQS()) {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer true");
            } else {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer false");
                z10 = true;
            }
        }
        if (context == null) {
            return;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => mRefreshRequired: " + z10);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdAXYSYCVY = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(context, null);
        if (z10) {
            n1vNRFSdAXYSYCVY.uTIfLNK0(new LNd998w(state, this, context, onErrorResponse), "", "");
            return;
        }
        if (n1vNRFSdAXYSYCVY.baBvqf()) {
            O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession true");
        } else {
            n1vNRFSdAXYSYCVY.uTIfLNK0(null, "", "");
            O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession false");
        }
        state.invoke(uYRSwDm(context));
    }

    public final p023ak.MY3jR uYRSwDm(Context context) {
        p023ak.AAnYcst c0276AAnYcst;
        p023ak.AAnYcst mY3jR;
        if (egsKh(context)) {
            mY3jR = new p023ak.AAnYcst.C0276AAnYcst(false, false, false, null, 15, null);
        } else {
            if (!jdF33N(context)) {
                if (gA0EO(context)) {
                    mY3jR = ak.AAnYcst.RFQ3AA8.eszJ2B0a;
                } else {
                    c0276AAnYcst = new p023ak.AAnYcst.C0276AAnYcst(false, false, false, null, 15, null);
                }
                p023ak.MY3jR mY3jR2 = new p023ak.MY3jR(c0276AAnYcst, myMyVU(context), fk0tr(context), z3luKc(context), rJCQt16(context), jAM6dcNA(context), oyaOvpOs(context), rjljd6i(context), null, sMxPLer(context), n84TFkA9(context), bsO5Vo(context), 256, null);
                O0DWnU.eszJ2B0a("UPI_OB", "AvailabilityStatus -> " + mY3jR2);
                return mY3jR2;
            }
            mY3jR = new ak.AAnYcst.MY3jR(null, 1, null);
        }
        c0276AAnYcst = mY3jR;
        p023ak.MY3jR mY3jR3 = new p023ak.MY3jR(c0276AAnYcst, myMyVU(context), fk0tr(context), z3luKc(context), rJCQt16(context), jAM6dcNA(context), oyaOvpOs(context), rjljd6i(context), null, sMxPLer(context), n84TFkA9(context), bsO5Vo(context), 256, null);
        O0DWnU.eszJ2B0a("UPI_OB", "AvailabilityStatus -> " + mY3jR3);
        return mY3jR3;
    }

    public final void wtGiK9b(Activity activity, Fragment fragment, int i10, Function0 onboardingFlow, by9d0b1.AAnYcst aAnYcst, String screenName, String flowName) {
        Intrinsics.checkNotNullParameter(onboardingFlow, "onboardingFlow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiPluginOnboardingHelper#[screenName= " + screenName + ", flowName=" + flowName + " ]");
        this.eszJ2B0a = i10;
        O0DWnU.eszJ2B0a("UPI_OB", "[ Request code = " + i10 + ", Flow = " + onboardingFlow + " ]");
        by9d0b1.AAnYcst aAnYcst2 = this.eLbhX59K;
        if (aAnYcst2 != null) {
            if ((aAnYcst2 != null ? aAnYcst2.eszJ2B0a() : null) != null) {
                this.eLbhX59K = null;
            }
        }
        if (aAnYcst != null) {
            this.eLbhX59K = aAnYcst;
            if (this.eszJ2B0a == -1) {
                this.eszJ2B0a = 203;
            } else {
                O0DWnU.ivfTYNl("UPI_OB", "Expected either requestCode[Not -1] or launchForResult!!");
            }
        } else if (this.eszJ2B0a == -1) {
            return;
        }
        nyeBEo(activity, fragment, onboardingFlow, screenName, flowName);
    }

    public final void ydGaB1bU(final Activity activity, Fragment fragment) {
        final Activity activity2;
        if (activity == null && fragment == null) {
            return;
        }
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (activity.isDestroyed()) {
                    return;
                }
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("UPI_OB", e10.getMessage());
                return;
            }
        }
        if (fragment == null || (fragment.isAdded() && fragment.isVisible())) {
            if (activity == null) {
                activity2 = fragment != null ? fragment.getActivity() : null;
            } else {
                activity2 = activity;
            }
            if (activity2 != null) {
                activity2.runOnUiThread(new Runnable() { // from class: Zj.W7Cnq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        GU39Hcg.aNB31q(activity2, activity, this);
                    }
                });
            }
        }
    }

    public final Context yxejkub(Activity activity, Fragment fragment) {
        if (activity != null) {
            return activity;
        }
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    public final boolean z3luKc(Context context) {
        if (context != null) {
            return this.zDWsfFRp.eszJ2B0a(context);
        }
        return false;
    }

    public final void zPJpxWz(Activity activity, Fragment fragment, Function1 state, boolean z10) {
        boolean z11;
        Intrinsics.checkNotNullParameter(state, "state");
        if (yxejkub(activity, fragment) != null) {
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
            Context contextYxejkub = yxejkub(activity, fragment);
            Intrinsics.checkNotNull(contextYxejkub);
            if (mY3jR.aXYSYCVY(contextYxejkub, null).pXVfQS()) {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer true");
                z11 = z10;
            } else {
                O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedFromServer false");
                z11 = true;
            }
        } else {
            z11 = z10;
        }
        if (activity != null || fragment != null) {
            O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => mRefreshRequired: " + z11);
            Context contextYxejkub2 = yxejkub(activity, fragment);
            if (contextYxejkub2 != null) {
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdAXYSYCVY = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN.aXYSYCVY(contextYxejkub2, null);
                boolean zHtsFy = n1vNRFSdAXYSYCVY.htsFy();
                O0DWnU.eszJ2B0a("UPI_SAMPLE", "fetchCurrentStatus => {gtm: " + UpiGTMLoader.pv6OM().mmRtg() + ", isUpiUserExist: " + zHtsFy + ", refreshRequired: " + z10 + "}");
                if (z11) {
                    if (ceTXybVl()) {
                        ydGaB1bU(activity, fragment);
                    }
                    O0DWnU.eszJ2B0a("UPI_SAMPLE", "fetchCurrentStatus => getUpiAvailability api call");
                    n1vNRFSdAXYSYCVY.uTIfLNK0(new RFQ3AA8(activity, fragment, state, contextYxejkub2), "", "");
                    return;
                }
                if (n1vNRFSdAXYSYCVY.baBvqf()) {
                    O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession true");
                } else {
                    n1vNRFSdAXYSYCVY.uTIfLNK0(null, "", "");
                    O0DWnU.eszJ2B0a("UPI_OB", "fetchCurrentStatus => isAvailabilityFetchedInCurrentSession false");
                }
                state.invoke(uYRSwDm(contextYxejkub2));
            }
        }
    }
}
