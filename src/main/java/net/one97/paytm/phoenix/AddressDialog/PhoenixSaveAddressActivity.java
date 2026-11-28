package net.one97.paytm.phoenix.AddressDialog;

import Di.JQAVH;
import Li.O5Z56VT6;
import Si.Gyx10a;
import Si.NUIvmoc;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.appsflyer.AdRevenueScheme;
import com.pairip.VMRunner;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.RFQ3AA8;
import net.one97.paytm.phoenix.provider.PaytmH5RestringProvider;
import net.one97.paytm.phoenix.provider.PhoenixActivityResultProvider;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider;
import net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lnet/one97/paytm/phoenix/AddressDialog/PhoenixSaveAddressActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "LSi/NUIvmoc;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "njNibPNp", "fdmP9GD", "", "idStr", "xINpNt2d", "(Ljava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "Landroid/app/Activity;", "activity", "LPi/MY3jR;", "archServiceProviderImpl", "lJEvO", "(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;LPi/MY3jR;)V", "um2Aw", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "LLi/O5Z56VT6;", "LLi/O5Z56VT6;", "binding", "Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "vo5p9AUA", "Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "getAnalyticsProvider", "()Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;", "setAnalyticsProvider", "(Lnet/one97/paytm/phoenix/provider/PhoenixAnalyticsEventProvider;)V", "analyticsProvider", "", "gmzPK", "Z", "isRedirectionToSaveAddress", "LDi/JQAVH;", "zYD7SXW6", "LDi/JQAVH;", "ldrPnFf5", "()LDi/JQAVH;", "setAddressModel", "(LDi/JQAVH;)V", "addressModel", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixSaveAddressActivity extends PaytmActivity implements NUIvmoc {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isRedirectionToSaveAddress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public O5Z56VT6 binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PhoenixAnalyticsEventProvider analyticsProvider;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public JQAVH addressModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onError(String str) {
            O5Z56VT6 o5z56vt6 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt6 = null;
            }
            o5z56vt6.zigsCJW.vo5p9AUA.setVisibility(8);
            if (StringsKt.equals$default(str, "SessionExpiry", false, 2, null)) {
                Fi.JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
                String name = PhoenixAuthTokenProvider.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                PhoenixAuthTokenProvider phoenixAuthTokenProvider = (PhoenixAuthTokenProvider) jqavhAXYSYCVY.eszJ2B0a(name);
                if (phoenixAuthTokenProvider != null) {
                    phoenixAuthTokenProvider.refreshToken(PhoenixSaveAddressActivity.this, 56, Gyx10a.eszJ2B0a(null, Boolean.TRUE, null));
                    return;
                }
                return;
            }
            if (StringsKt.equals(str, "ConnectionError", true)) {
                Toast.makeText(PhoenixSaveAddressActivity.this, XR9Xco.phoenix_no_internet_connectivity, 0).show();
                return;
            }
            PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
            if (rfq3aa8FIz14cTt != null) {
                rfq3aa8FIz14cTt.eszJ2B0a(str, PhoenixSaveAddressActivity.this);
            }
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onResponse(String str) {
            O5Z56VT6 o5z56vt6 = PhoenixSaveAddressActivity.this.binding;
            O5Z56VT6 o5z56vt7 = null;
            if (o5z56vt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt6 = null;
            }
            o5z56vt6.zigsCJW.vo5p9AUA.setVisibility(8);
            JSONObject jSONObject = new JSONObject(str);
            if (StringsKt.equals(jSONObject.optString("status"), "Failure", true)) {
                Toast.makeText(PhoenixSaveAddressActivity.this, jSONObject.optString("message"), 0).show();
                return;
            }
            Intent intent = new Intent();
            O5Z56VT6 o5z56vt8 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt8 = null;
            }
            intent.putExtra("name", String.valueOf(o5z56vt8.fdmP9GD.getText()));
            O5Z56VT6 o5z56vt9 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt9 = null;
            }
            intent.putExtra(SFMiYa.KEY_ADDRESS_1, String.valueOf(o5z56vt9.gmzPK.getText()));
            O5Z56VT6 o5z56vt10 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt10 = null;
            }
            intent.putExtra(SFMiYa.KEY_ADDRESS_2, String.valueOf(o5z56vt10.dNE3s.getText()));
            O5Z56VT6 o5z56vt11 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt11 = null;
            }
            intent.putExtra(SFMiYa.KEY_PIN, String.valueOf(o5z56vt11.vskcqLTQ.getText()));
            O5Z56VT6 o5z56vt12 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt12 = null;
            }
            intent.putExtra("city", String.valueOf(o5z56vt12.zYD7SXW6.getText()));
            O5Z56VT6 o5z56vt13 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt13 = null;
            }
            intent.putExtra("state", String.valueOf(o5z56vt13.pz7TsV.getText()));
            O5Z56VT6 o5z56vt14 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                o5z56vt7 = o5z56vt14;
            }
            intent.putExtra("mobile", String.valueOf(o5z56vt7.xINpNt2d.getText()));
            intent.putExtra("id_str", jSONObject.optString("id_str"));
            PhoenixSaveAddressActivity.this.setResult(-1, intent);
            PhoenixSaveAddressActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener {
        public MY3jR() {
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onError(String str) {
            O5Z56VT6 o5z56vt6 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt6 = null;
            }
            o5z56vt6.zigsCJW.vo5p9AUA.setVisibility(8);
            if (!StringsKt.equals$default(str, "SessionExpiry", false, 2, null)) {
                PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
                if (rfq3aa8FIz14cTt != null) {
                    rfq3aa8FIz14cTt.eszJ2B0a(str, PhoenixSaveAddressActivity.this);
                    return;
                }
                return;
            }
            Fi.JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = PhoenixAuthTokenProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            PhoenixAuthTokenProvider phoenixAuthTokenProvider = (PhoenixAuthTokenProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (phoenixAuthTokenProvider != null) {
                phoenixAuthTokenProvider.refreshToken(PhoenixSaveAddressActivity.this, 56, Gyx10a.eszJ2B0a(null, Boolean.TRUE, null));
            }
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener
        public void onResponse(String str) {
            O5Z56VT6 o5z56vt6 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt6 = null;
            }
            o5z56vt6.zigsCJW.vo5p9AUA.setVisibility(8);
            JSONObject jSONObject = new JSONObject(str);
            if (StringsKt.equals(jSONObject.optString("status"), "Failure", true)) {
                Toast.makeText(PhoenixSaveAddressActivity.this, jSONObject.optString("message"), 0).show();
                return;
            }
            Intent intent = new Intent();
            O5Z56VT6 o5z56vt7 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt7 = null;
            }
            intent.putExtra("name", String.valueOf(o5z56vt7.fdmP9GD.getText()));
            O5Z56VT6 o5z56vt8 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt8 = null;
            }
            intent.putExtra(SFMiYa.KEY_ADDRESS_1, String.valueOf(o5z56vt8.gmzPK.getText()));
            O5Z56VT6 o5z56vt9 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt9 = null;
            }
            intent.putExtra(SFMiYa.KEY_ADDRESS_2, String.valueOf(o5z56vt9.dNE3s.getText()));
            O5Z56VT6 o5z56vt10 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt10 = null;
            }
            intent.putExtra(SFMiYa.KEY_PIN, String.valueOf(o5z56vt10.vskcqLTQ.getText()));
            O5Z56VT6 o5z56vt11 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt11 = null;
            }
            intent.putExtra("city", String.valueOf(o5z56vt11.zYD7SXW6.getText()));
            O5Z56VT6 o5z56vt12 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt12 = null;
            }
            intent.putExtra("state", String.valueOf(o5z56vt12.pz7TsV.getText()));
            O5Z56VT6 o5z56vt13 = PhoenixSaveAddressActivity.this.binding;
            if (o5z56vt13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                o5z56vt13 = null;
            }
            intent.putExtra("mobile", String.valueOf(o5z56vt13.xINpNt2d.getText()));
            JQAVH addressModel = PhoenixSaveAddressActivity.this.getAddressModel();
            intent.putExtra("id_str", addressModel != null ? addressModel.getId_str() : null);
            PhoenixSaveAddressActivity.this.setResult(-1, intent);
            PhoenixSaveAddressActivity.this.finish();
        }
    }

    public static final void gmzPK(PhoenixSaveAddressActivity phoenixSaveAddressActivity, View view) {
        phoenixSaveAddressActivity.njNibPNp();
    }

    public static final void vo5p9AUA(PhoenixSaveAddressActivity phoenixSaveAddressActivity, View view) {
        phoenixSaveAddressActivity.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Fi.JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PaytmH5RestringProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PaytmH5RestringProvider paytmH5RestringProvider = (PaytmH5RestringProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (paytmH5RestringProvider != null) {
            super.attachBaseContext(paytmH5RestringProvider.attachContextThemeWrapper(newBase));
        } else {
            super.attachBaseContext(newBase);
        }
    }

    public final void fdmP9GD() {
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            rfq3aa8FIz14cTt.aXYSYCVY();
        }
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt6 = null;
        }
        o5z56vt6.zigsCJW.vo5p9AUA.setVisibility(0);
        Fi.JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixSelectAddressProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixSelectAddressProvider phoenixSelectAddressProvider = (PhoenixSelectAddressProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (!this.isRedirectionToSaveAddress) {
            if (phoenixSelectAddressProvider != null) {
                phoenixSelectAddressProvider.getAddress(this, "post", new AAnYcst(), xINpNt2d(null), null, null);
            }
        } else if (phoenixSelectAddressProvider != null) {
            MY3jR mY3jR = new MY3jR();
            JQAVH jqavh = this.addressModel;
            phoenixSelectAddressProvider.getAddress(this, "PUT", mY3jR, xINpNt2d(jqavh != null ? jqavh.getId_str() : null), null, null);
        }
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        fdmP9GD();
    }

    /* JADX INFO: renamed from: ldrPnFf5, reason: from getter */
    public final JQAVH getAddressModel() {
        return this.addressModel;
    }

    public final void njNibPNp() {
        if (PhoenixCommonUtils.eszJ2B0a.gbFHS2(this)) {
            fdmP9GD();
        } else {
            Toast.makeText(this, getString(XR9Xco.phoenix_no_internet_connectivity), 0).show();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Fi.JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixActivityResultProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixActivityResultProvider phoenixActivityResultProvider = (PhoenixActivityResultProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        Object objOnActivityResult$default = phoenixActivityResultProvider != null ? PhoenixActivityResultProvider.DefaultImpls.onActivityResult$default(phoenixActivityResultProvider, this, null, requestCode, resultCode, data, 2, null) : null;
        if (objOnActivityResult$default != null) {
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(objOnActivityResult$default, bool)) {
                PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
                if (rfq3aa8FIz14cTt != null) {
                    rfq3aa8FIz14cTt.eLbhX59K(this, bool);
                    return;
                }
                return;
            }
        }
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt2 = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt2 != null) {
            rfq3aa8FIz14cTt2.eLbhX59K(this, objOnActivityResult$default);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("gPwbOIV87zZmA4Fm", new Object[]{this, savedInstanceState});
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PhoenixCommonUtils.RFQ3AA8 rfq3aa8FIz14cTt = PhoenixCommonUtils.eszJ2B0a.fIz14cTt();
        if (rfq3aa8FIz14cTt != null) {
            rfq3aa8FIz14cTt.eszJ2B0a("SkipLogin", this);
        }
    }

    public final String xINpNt2d(String idStr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("saturday", false);
        jSONObject2.put("sunday", false);
        jSONObject.put("additionalInfo", jSONObject2);
        O5Z56VT6 o5z56vt6 = this.binding;
        O5Z56VT6 o5z56vt7 = null;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt6 = null;
        }
        jSONObject.put(SFMiYa.KEY_ADDRESS_1, String.valueOf(o5z56vt6.gmzPK.getText()));
        O5Z56VT6 o5z56vt8 = this.binding;
        if (o5z56vt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt8 = null;
        }
        jSONObject.put(SFMiYa.KEY_ADDRESS_2, String.valueOf(o5z56vt8.dNE3s.getText()));
        jSONObject.put("areaName", "");
        O5Z56VT6 o5z56vt9 = this.binding;
        if (o5z56vt9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt9 = null;
        }
        jSONObject.put("city", String.valueOf(o5z56vt9.zYD7SXW6.getText()));
        jSONObject.put(AdRevenueScheme.COUNTRY, "india");
        jSONObject.put("countrycode", "91");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("latitude", 22.454519d);
        jSONObject3.put("longitude", 86.994903d);
        jSONObject.put("location", jSONObject3);
        O5Z56VT6 o5z56vt10 = this.binding;
        if (o5z56vt10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt10 = null;
        }
        jSONObject.put("mobile", String.valueOf(o5z56vt10.xINpNt2d.getText()));
        O5Z56VT6 o5z56vt11 = this.binding;
        if (o5z56vt11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt11 = null;
        }
        jSONObject.put("name", String.valueOf(o5z56vt11.fdmP9GD.getText()));
        O5Z56VT6 o5z56vt12 = this.binding;
        if (o5z56vt12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            o5z56vt12 = null;
        }
        jSONObject.put(SFMiYa.KEY_PIN, String.valueOf(o5z56vt12.vskcqLTQ.getText()));
        jSONObject.put("priority", 0);
        O5Z56VT6 o5z56vt13 = this.binding;
        if (o5z56vt13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            o5z56vt7 = o5z56vt13;
        }
        jSONObject.put("state", String.valueOf(o5z56vt7.pz7TsV.getText()));
        jSONObject.put("title", "");
        jSONObject.put("type", "SHIPPING_ADD");
        if (!TextUtils.isEmpty(idStr)) {
            jSONObject.put("id_str", idStr);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
