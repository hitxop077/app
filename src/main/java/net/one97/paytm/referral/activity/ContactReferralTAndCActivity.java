package net.one97.paytm.referral.activity;

import Mp.GU39Hcg;
import Mp.W7Cnq5;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.AAnYcst;
import net.one97.paytm.referral.utility.MY3jR;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.utils.StatusBarBaseActivity;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ^\u0010%\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010 j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`!2\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0096\u0001¢\u0006\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lnet/one97/paytm/referral/activity/ContactReferralTAndCActivity;", "Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/referral/utility/AAnYcst;", "<init>", "()V", "", "initUI", "", "gmzPK", "()Ljava/lang/String;", "xINpNt2d", "njNibPNp", "vo5p9AUA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "mnnFu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "zYD7SXW6", "Landroidx/appcompat/widget/AppCompatImageView;", "tAndcCross", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactReferralTAndCActivity extends StatusBarBaseActivity implements View.OnClickListener, AAnYcst {
    public final /* synthetic */ MY3jR gmzPK = new MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatImageView tAndcCross;

    private final String gmzPK() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(Item.KEY_TAG)) == null) ? "" : string;
    }

    private final void initUI() {
        Bundle extras;
        this.tAndcCross = (AppCompatImageView) findViewById(W7Cnq5.tAndcCross);
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            finish();
        } else {
            AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(W7Cnq5.htmlHeading);
            String string = extras.getString(ViewHolderFactory.TYPE_TEXT_HEADER);
            if (string == null) {
                string = "";
            }
            appCompatTextView.setText(string);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            View viewFindViewById = findViewById(W7Cnq5.htmlBody);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            String string2 = extras.getString(ScanNPayPaymentsConstants.BODY);
            companion.r5PETn(this, textView, string2 != null ? string2 : "");
        }
        AppCompatImageView appCompatImageView = this.tAndcCross;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tAndcCross");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(this);
    }

    private final String njNibPNp() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("campaign_id_contact_referral")) == null) ? "" : string;
    }

    private final String vo5p9AUA() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("campaign_name_contact_referral")) == null) ? "" : string;
    }

    private final String xINpNt2d() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("utm_source")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextWrapper baseContext = N1vNRFSd.eLbhX59K().getBaseContext(newBase);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        super.attachBaseContext(baseContext);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String eventCategory, String eventAction, ArrayList labels, String screenName, String verticalId) {
        this.gmzPK.mnnFu(context, eventCategory, eventAction, labels, screenName, verticalId);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            int id2 = view.getId();
            AppCompatImageView appCompatImageView = this.tAndcCross;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tAndcCross");
                appCompatImageView = null;
            }
            if (id2 == appCompatImageView.getId()) {
                mnnFu(getApplicationContext(), "know more", "cancel_clicked", CollectionsKt.arrayListOf(vo5p9AUA(), njNibPNp(), xINpNt2d(), gmzPK(), "new_flow"), "/referral_tnc_r2", "referral");
                finish();
            }
        }
    }

    @Override // net.one97.paytm.v2.utils.StatusBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolE13FQ6 = LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        Uc.AAnYcst.rjljd6i(this, boolE13FQ6.booleanValue());
        super.onCreate(savedInstanceState);
        kbvYIwF(Mp.LNd998w.white);
        setContentView(GU39Hcg.activity_t_and_c_contact_referal);
        initUI();
    }
}
