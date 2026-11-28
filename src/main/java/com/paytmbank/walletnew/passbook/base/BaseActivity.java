package com.paytmbank.walletnew.passbook.base;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.DztMZac;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.TEvGqa;
import com.paytmbank.walletnew.UyXz6Ev;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.PBFailure;
import com.paytmbank.walletnew.utilitycommon.PBServiceDelegate;
import com.paytmbank.walletnew.utilitycommon.WalletPasscodeSetStatus;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 B2\u00060\u0001j\u0002`\u00022\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0014¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005R\"\u0010,\u001a\u00020!8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010#\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u0010\nR\"\u0010\u001e\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00105\u001a\u0004\b:\u00107\"\u0004\b;\u00109R\"\u0010<\u001a\u00020!8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b<\u0010-\u001a\u0004\b=\u0010#\"\u0004\b>\u00100R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "Lcom/paytmbank/walletnew/TEvGqa;", "<init>", "()V", "Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "status", "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;)V", "f", "c", "b", "Landroid/content/DialogInterface;", "dialog", "dismissLogoutDialog", "(Landroid/content/DialogInterface;)V", "", "getActivityCount", "()I", "count", "setActivityCount", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "enabledVersion", "appVersion", "checkPasscodeStatusOrIncrementActivityCount", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isNewWalletPasscodeVersionCompatible", "()Z", "onDestroy", "Landroid/content/DialogInterface$OnClickListener;", "positiveClickListener", "showNetworkDialog", "(Landroid/content/DialogInterface$OnClickListener;)V", "cancelListener", "(Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "showLogoutDialog", CJRWWalletKYCDetailsKeys.SHOW_BLOCKER, "Z", "getShowBlocker", "setShowBlocker", "(Z)V", SDKConstants.AUTH_PASS_CODE_EXIST, "Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "()Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "setPasscodeExist", "Ljava/lang/String;", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "getEnabledVersion", "setEnabledVersion", "checkPassCodeStatus", "getCheckPassCodeStatus", "setCheckPassCodeStatus", "Landroidx/appcompat/app/AAnYcst;", "alertDialog", "Landroidx/appcompat/app/AAnYcst;", "Companion", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseActivity extends WalletBaseActivity implements TEvGqa {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int activityCount;
    private androidx.appcompat.app.AAnYcst alertDialog;
    private boolean showBlocker;
    private WalletPasscodeSetStatus isPasscodeExist = WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN;
    private String appVersion = "";
    private String enabledVersion = "";
    private boolean checkPassCodeStatus = true;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public AAnYcst(Object obj) {
            super(1, obj, BaseActivity.class, "checkPasscodeExist", "checkPasscodeExist(Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;)V", 0);
        }

        public final void a(WalletPasscodeSetStatus p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((BaseActivity) this.receiver).a(p10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((WalletPasscodeSetStatus) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3655a;

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BaseActivity.this.new LNd998w(continuation);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f3655a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BaseActivity baseActivity = BaseActivity.this;
                this.f3655a = 1;
                obj = baseActivity.logout("screenName", baseActivity, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DztMZac dztMZac = (DztMZac) obj;
            dztMZac.eLbhX59K().name();
            String strName = dztMZac.eLbhX59K().name();
            Locale locale = Locale.ROOT;
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = "SUCCESS".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                Intrinsics.checkNotNullExpressionValue(dztMZac.eLbhX59K().name().toLowerCase(locale), "toLowerCase(...)");
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().clearBankToken();
                BaseActivity.this.finish();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.passbook.base.BaseActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return BaseActivity.activityCount;
        }

        public Companion() {
        }
    }

    public static /* synthetic */ void showNetworkDialog$default(BaseActivity baseActivity, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showNetworkDialog");
        }
        if ((i10 & 2) != 0) {
            onClickListener2 = null;
        }
        baseActivity.showNetworkDialog(onClickListener, onClickListener2);
    }

    public final void a(WalletPasscodeSetStatus status) {
        status.name();
        this.isPasscodeExist = status;
        if (isNewWalletPasscodeVersionCompatible()) {
            if (isNewWalletPasscodeVersionCompatible()) {
                f();
                c();
                return;
            }
            return;
        }
        WalletPasscodeSetStatus walletPasscodeSetStatus = this.isPasscodeExist;
        if (walletPasscodeSetStatus == WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN) {
            finish();
            return;
        }
        if (walletPasscodeSetStatus == WalletPasscodeSetStatus.PASSCODE_SET) {
            f();
        }
        c();
    }

    public final void b() {
        int i10 = activityCount - 1;
        activityCount = i10;
        if (i10 < 0) {
            activityCount = 0;
        }
    }

    public final void c() {
        activityCount++;
    }

    public final void checkPasscodeStatusOrIncrementActivityCount(String enabledVersion, String appVersion) {
        Intrinsics.checkNotNullParameter(enabledVersion, "enabledVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        if (CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(enabledVersion, appVersion)) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().getPasscodeStatus(this, new AAnYcst(this));
        } else {
            c();
        }
    }

    public final void dismissLogoutDialog(DialogInterface dialog) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        dialog.dismiss();
    }

    public final void f() {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if ((bankSSOToken == null || bankSSOToken.length() == 0 || !(companion.getAddMoneyListener().getPassCodeVerticalID() == PBCommonNetworkCall.VerticalId.PB_CASA || companion.getAddMoneyListener().getPassCodeVerticalID() == PBCommonNetworkCall.VerticalId.PB_WALLET)) && !this.showBlocker) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().perform2fa(this, new RFQ3AA8());
        }
    }

    public final int getActivityCount() {
        return activityCount;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final boolean getCheckPassCodeStatus() {
        return this.checkPassCodeStatus;
    }

    public final String getEnabledVersion() {
        return this.enabledVersion;
    }

    public final boolean getShowBlocker() {
        return this.showBlocker;
    }

    public boolean isAlertDialogVisible(androidx.appcompat.app.AAnYcst aAnYcst) {
        return TEvGqa.MY3jR.osx7Pl0E(this, aAnYcst);
    }

    public boolean isLoaderShowing(LottieAnimationView lottieAnimationView) {
        return TEvGqa.MY3jR.dUI84(this, lottieAnimationView);
    }

    public final boolean isNewWalletPasscodeVersionCompatible() {
        String strANB31q = Lx1jI.aNB31q(this);
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_IS_NEW_SET_PASSCODE_FLOW_ENABLED_VERSION, AddMoneyGTMConstants.AM_IS_NEW_SET_PASSCODE_FLOW_DEFAULT_VERSION);
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    /* JADX INFO: renamed from: isPasscodeExist, reason: from getter */
    public final WalletPasscodeSetStatus getIsPasscodeExist() {
        return this.isPasscodeExist;
    }

    public Object logout(String str, Context context, Continuation<? super DztMZac> continuation) {
        return TEvGqa.MY3jR.aXYSYCVY(this, str, context, continuation);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.appVersion = Lx1jI.aNB31q(this);
        IPassbookListener implListener = PassbookHelper.getImplListener();
        String str = CJRConstants.DEB_VERSION;
        String stringFromGTM = implListener.getStringFromGTM(CJRConstants.DEVICE_BINDING_SUPPORT_VERSION, CJRConstants.DEB_VERSION);
        if (stringFromGTM != null) {
            str = stringFromGTM;
        }
        this.enabledVersion = str;
        if (this.checkPassCodeStatus && c.eszJ2B0a.yxejkub()) {
            checkPasscodeStatusOrIncrementActivityCount(this.enabledVersion, this.appVersion);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        b();
    }

    public final void setActivityCount(int count) {
        activityCount = count;
    }

    public final void setAppVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCheckPassCodeStatus(boolean z10) {
        this.checkPassCodeStatus = z10;
    }

    public final void setEnabledVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enabledVersion = str;
    }

    public final void setPasscodeExist(WalletPasscodeSetStatus walletPasscodeSetStatus) {
        Intrinsics.checkNotNullParameter(walletPasscodeSetStatus, "<set-?>");
        this.isPasscodeExist = walletPasscodeSetStatus;
    }

    public final void setShowBlocker(boolean z10) {
        this.showBlocker = z10;
    }

    public void showLoader(LottieAnimationView lottieAnimationView, Boolean bool) {
        TEvGqa.MY3jR.ivfTYNl(this, lottieAnimationView, bool);
    }

    public void showLogoutDialog() {
        if (!CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(this.enabledVersion, this.appVersion) || this.isPasscodeExist != WalletPasscodeSetStatus.PASSCODE_SET) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().clearBankToken();
            finish();
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        String string = getString(KOcix7AQ.am_are_sure_logout_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mY3jR.osx7Pl0E(string);
        mY3jR.aXYSYCVY(true);
        mY3jR.setPositiveButton(KOcix7AQ.am_home_logout_from_bank_btn_txt, new DialogInterface.OnClickListener() { // from class: Z8.MY3jR
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                BaseActivity.a(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.setNegativeButton(KOcix7AQ.am_home_cancel_from_bank_btn_txt, new DialogInterface.OnClickListener() { // from class: Z8.AAnYcst
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                BaseActivity.b(this.njNibPNp, dialogInterface, i10);
            }
        });
        if (isFinishing() || isDestroyed()) {
            return;
        }
        androidx.appcompat.app.AAnYcst aAnYcstUYRSwDm = mY3jR.uYRSwDm();
        Button buttonIvfTYNl = aAnYcstUYRSwDm.ivfTYNl(-1);
        if (buttonIvfTYNl != null) {
            UyXz6Ev.eszJ2B0a(buttonIvfTYNl, getString(KOcix7AQ.pb_wallet_accessibility_logout_dialog_logout_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_logout_dialog_logout_button_action));
        }
        Button buttonIvfTYNl2 = aAnYcstUYRSwDm.ivfTYNl(-2);
        if (buttonIvfTYNl2 != null) {
            UyXz6Ev.eszJ2B0a(buttonIvfTYNl2, getString(KOcix7AQ.pb_wallet_accessibility_logout_dialog_cancel_button_desc), getString(KOcix7AQ.pb_wallet_accessibility_logout_dialog_cancel_button_action));
        }
    }

    public androidx.appcompat.app.AAnYcst showNetworkDialog(Context context, androidx.appcompat.app.AAnYcst aAnYcst, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        return TEvGqa.MY3jR.eszJ2B0a(this, context, aAnYcst, onClickListener, onClickListener2);
    }

    public void showNetworkDialog(DialogInterface.OnClickListener positiveClickListener) {
        Intrinsics.checkNotNullParameter(positiveClickListener, "positiveClickListener");
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.wallet_passbook_no_connection));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.wallet_passbook_no_internet));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), positiveClickListener);
        mY3jR.uYRSwDm();
    }

    public static final void b(BaseActivity baseActivity, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNull(dialogInterface);
        baseActivity.dismissLogoutDialog(dialogInterface);
    }

    public final void showNetworkDialog(DialogInterface.OnClickListener positiveClickListener, DialogInterface.OnClickListener cancelListener) {
        Intrinsics.checkNotNullParameter(positiveClickListener, "positiveClickListener");
        this.alertDialog = showNetworkDialog(this, this.alertDialog, positiveClickListener, cancelListener);
    }

    public static final void a(BaseActivity baseActivity, DialogInterface dialogInterface, int i10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, baseActivity.new LNd998w(null), 3, null);
        Intrinsics.checkNotNull(dialogInterface);
        baseActivity.dismissLogoutDialog(dialogInterface);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBServiceDelegate {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.utilitycommon.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            BaseActivity.this.finish();
        }

        @Override // com.paytmbank.walletnew.utilitycommon.PBServiceDelegate
        public void onError(PBFailure pBFailure) {
            if (pBFailure != PBFailure.VALIDATE_PASSCODE_FAILURE) {
                BaseActivity.this.finish();
            }
        }

        @Override // com.paytmbank.walletnew.utilitycommon.PBServiceDelegate
        public void onSuccess() {
        }
    }
}
