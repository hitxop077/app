package net.one97.paytm;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/MockAppsFlyerActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "url", "", "index", "ldrPnFf5", "(Ljava/lang/String;I)V", "Lkotlin/Function2;", "", "njNibPNp", "Lkotlin/jvm/functions/Function2;", "generateShortUr", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MockAppsFlyerActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Function2 generateShortUr = new Function2() { // from class: net.one97.paytm.JnxaAci
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return MockAppsFlyerActivity.gmzPK(this.njNibPNp, (String) obj, ((Integer) obj2).intValue());
        }
    };

    public static final Unit gmzPK(MockAppsFlyerActivity mockAppsFlyerActivity, String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        mockAppsFlyerActivity.ldrPnFf5(url, i10);
        return Unit.INSTANCE;
    }

    public static final void njNibPNp(MockAppsFlyerActivity mockAppsFlyerActivity, String str) {
        ((EditText) mockAppsFlyerActivity.findViewById(R.id.generated_link)).setText(vo5p9AUA(str));
    }

    public static final Editable vo5p9AUA(String str) {
        Editable editableNewEditable = Editable.Factory.getInstance().newEditable(str);
        Intrinsics.checkNotNullExpressionValue(editableNewEditable, "newEditable(...)");
        return editableNewEditable;
    }

    public static final void xINpNt2d(MockAppsFlyerActivity mockAppsFlyerActivity, View view) {
        HashMap map = new HashMap();
        String string = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_schema_value)).getText().toString();
        if (!TextUtils.isEmpty(string)) {
            map.put("af_scheme", string);
        }
        String string2 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_scheme_parameter_value)).getText().toString();
        if (!TextUtils.isEmpty(string2)) {
            map.put("af_scheme_parameter", string2);
        }
        String string3 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_url_value)).getText().toString();
        if (!TextUtils.isEmpty(string3)) {
            map.put("af_url", string3);
        }
        String string4 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_url_parameter_value)).getText().toString();
        if (!TextUtils.isEmpty(string4)) {
            map.put("af_url_parameter", string4);
        }
        String string5 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_dp_value)).getText().toString();
        if (!TextUtils.isEmpty(string5)) {
            map.put("af_dp", string5);
        }
        String string6 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_dp_encoded_value)).getText().toString();
        if (!TextUtils.isEmpty(string6)) {
            map.put("af_dp", string6);
        }
        String string7 = ((EditText) mockAppsFlyerActivity.findViewById(R.id.af_paytm_deeplink_value)).getText().toString();
        if (!TextUtils.isEmpty(string7)) {
            map.put("af_paytm_deeplink", string7);
        }
        map.put("is_retargeting", "true");
        net.one97.paytm.utils.AliKj1I.eszJ2B0a.jAM6dcNA(mockAppsFlyerActivity, "whatsapp", map, mockAppsFlyerActivity.generateShortUr, 0);
    }

    public final void ldrPnFf5(final String url, int index) {
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.O4Wup9pT
            @Override // java.lang.Runnable
            public final void run() {
                MockAppsFlyerActivity.njNibPNp(this.njNibPNp, url);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mock_appsflyer);
        ((Button) findViewById(R.id.btn_link_generation)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.DfHk7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MockAppsFlyerActivity.xINpNt2d(this.njNibPNp, view);
            }
        });
    }
}
