package net.one97.paytm;

import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010 \u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0016\u0010\"\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0011\u0010)\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010(R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010(R\u0011\u0010+\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010(R\u0011\u0010,\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010(R\u0011\u0010-\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010(¨\u0006."}, d2 = {"Lnet/one97/paytm/PermissionRequestDeeplinkTestActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "initViews", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/text/Editable;", "editable", "sRtu3PUY", "(Landroid/text/Editable;)V", "Landroid/net/Uri;", "ldrPnFf5", "()Landroid/net/Uri;", "Landroid/widget/Button;", "njNibPNp", "Landroid/widget/Button;", "buttonLaunchDeeplinkFromActivity", "vo5p9AUA", "buttonLaunchDeeplinkFromApplication", "Landroid/widget/EditText;", "gmzPK", "Landroid/widget/EditText;", "etPermissions", "zYD7SXW6", "etConsentType", "xINpNt2d", "etVerticalName", "fdmP9GD", "etScreenName", "vskcqLTQ", "etEventCategory", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "tvPreviewDeeplink", "", "()Ljava/lang/String;", "permissions", "consentType", "verticalName", "mScreenName", TxnTagBottomSheetV3.EVENT_CATEGORY, "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PermissionRequestDeeplinkTestActivity extends PaytmActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public EditText etScreenName;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public EditText etPermissions;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Button buttonLaunchDeeplinkFromActivity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView tvPreviewDeeplink;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Button buttonLaunchDeeplinkFromApplication;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public EditText etEventCategory;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public EditText etVerticalName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public EditText etConsentType;

    public static final void i2VlO(PermissionRequestDeeplinkTestActivity permissionRequestDeeplinkTestActivity, View view) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, permissionRequestDeeplinkTestActivity, permissionRequestDeeplinkTestActivity.ldrPnFf5().toString(), null, null, 8, null);
    }

    private final void initViews() {
        this.buttonLaunchDeeplinkFromActivity = (Button) findViewById(R.id.buttonLaunchDeeplinkFromThisActivity);
        this.buttonLaunchDeeplinkFromApplication = (Button) findViewById(R.id.buttonLaunchDeeplinkFromAppContext);
        this.etPermissions = (EditText) findViewById(R.id.permissions);
        this.etConsentType = (EditText) findViewById(R.id.consentType);
        this.etVerticalName = (EditText) findViewById(R.id.verticalName);
        this.etScreenName = (EditText) findViewById(R.id.screenName);
        this.etEventCategory = (EditText) findViewById(R.id.eventCategory);
        this.tvPreviewDeeplink = (TextView) findViewById(R.id.previewDeeplink);
        Button button = this.buttonLaunchDeeplinkFromActivity;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonLaunchDeeplinkFromActivity");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.FjpcyPCD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PermissionRequestDeeplinkTestActivity.i2VlO(this.njNibPNp, view);
            }
        });
        Button button2 = this.buttonLaunchDeeplinkFromApplication;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonLaunchDeeplinkFromApplication");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.C0PPI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PermissionRequestDeeplinkTestActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
        EditText editText = this.etPermissions;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPermissions");
            editText = null;
        }
        editText.addTextChangedListener(new MY3jR());
        EditText editText2 = this.etConsentType;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etConsentType");
            editText2 = null;
        }
        editText2.addTextChangedListener(new AAnYcst());
        EditText editText3 = this.etVerticalName;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVerticalName");
            editText3 = null;
        }
        editText3.addTextChangedListener(new RFQ3AA8());
        EditText editText4 = this.etScreenName;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etScreenName");
            editText4 = null;
        }
        editText4.addTextChangedListener(new LNd998w());
        EditText editText5 = this.etEventCategory;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etEventCategory");
            editText5 = null;
        }
        editText5.addTextChangedListener(new N1vNRFSd());
        sRtu3PUY(null);
    }

    public static final void xnFvJEz(PermissionRequestDeeplinkTestActivity permissionRequestDeeplinkTestActivity, View view) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, permissionRequestDeeplinkTestActivity.getApplicationContext(), permissionRequestDeeplinkTestActivity.ldrPnFf5().toString(), null, null, 8, null);
    }

    public final String fdmP9GD() {
        EditText editText = this.etVerticalName;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etVerticalName");
            editText = null;
        }
        return editText.getText().toString();
    }

    public final String gmzPK() {
        EditText editText = this.etScreenName;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etScreenName");
            editText = null;
        }
        return editText.getText().toString();
    }

    public final Uri ldrPnFf5() {
        Uri uriBuild = new Uri.Builder().scheme("paytmmp").authority("invoke").appendQueryParameter("func", "requestPermissions").appendQueryParameter("permissions", xINpNt2d()).appendQueryParameter("consentType", njNibPNp()).appendQueryParameter("vertical", fdmP9GD()).appendQueryParameter("screen", gmzPK()).appendQueryParameter(TxnTagBottomSheetV3.EVENT_CATEGORY, vo5p9AUA()).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final String njNibPNp() {
        EditText editText = this.etConsentType;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etConsentType");
            editText = null;
        }
        return editText.getText().toString();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permission_deeplink_test);
        initViews();
    }

    public final void sRtu3PUY(Editable editable) {
        TextView textView = this.tvPreviewDeeplink;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPreviewDeeplink");
            textView = null;
        }
        textView.setText(ldrPnFf5().toString());
    }

    public final String vo5p9AUA() {
        EditText editText = this.etEventCategory;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etEventCategory");
            editText = null;
        }
        return editText.getText().toString();
    }

    public final String xINpNt2d() {
        EditText editText = this.etPermissions;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etPermissions");
            editText = null;
        }
        return editText.getText().toString();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PermissionRequestDeeplinkTestActivity.this.sRtu3PUY(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PermissionRequestDeeplinkTestActivity.this.sRtu3PUY(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PermissionRequestDeeplinkTestActivity.this.sRtu3PUY(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PermissionRequestDeeplinkTestActivity.this.sRtu3PUY(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PermissionRequestDeeplinkTestActivity.this.sRtu3PUY(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
