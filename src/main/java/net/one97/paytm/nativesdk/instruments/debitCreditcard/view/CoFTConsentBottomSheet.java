package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.databinding.CoftConsentViewBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "closeBtn", "Landroidx/appcompat/widget/AppCompatImageView;", "getCloseBtn", "()Landroidx/appcompat/widget/AppCompatImageView;", "setCloseBtn", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "infoMessage", "", "<set-?>", "", "isSecureUnchecked", "()Z", "setSecureUnchecked", "(Z)V", "isSecureUnchecked$delegate", "Lkotlin/properties/ReadWriteProperty;", "binding", "Lnet/one97/paytm/nativesdk/databinding/CoftConsentViewBinding;", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "onCreate", "Companion", "ICoFTConsent", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoFTConsentBottomSheet extends BaseBottomSheetDialogFragment {
    public static final String KEY_CARD_SCHEME = "key_card_scheme";
    public static final String KEY_IS_SECURE_UNCHECKED = "key_is_secure_unchecked";
    public static final String TAG = "";
    private static ICoFTConsent mCoFTConsent;
    private CoftConsentViewBinding binding;
    public AppCompatImageView closeBtn;
    private String infoMessage;

    /* JADX INFO: renamed from: isSecureUnchecked$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isSecureUnchecked = Delegates.INSTANCE.notNull();
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CoFTConsentBottomSheet.class, "isSecureUnchecked", "isSecureUnchecked()Z", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "KEY_CARD_SCHEME", "KEY_IS_SECURE_UNCHECKED", "mCoFTConsent", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;", "getMCoFTConsent", "()Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;", "setMCoFTConsent", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;)V", "getInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet;", "isSecureUnChecked", "", Constants.EXTRA_BANK_SCHEME, "iCoFTConsent", "(Ljava/lang/Boolean;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;)Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CoFTConsentBottomSheet getInstance$default(Companion companion, Boolean bool, String str, ICoFTConsent iCoFTConsent, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bool = Boolean.FALSE;
            }
            return companion.getInstance(bool, str, iCoFTConsent);
        }

        @JvmStatic
        public final CoFTConsentBottomSheet getInstance(Boolean isSecureUnChecked, String cardScheme, ICoFTConsent iCoFTConsent) {
            Bundle bundle = new Bundle();
            bundle.putString(CoFTConsentBottomSheet.KEY_CARD_SCHEME, cardScheme);
            if (isSecureUnChecked != null) {
                bundle.putBoolean(CoFTConsentBottomSheet.KEY_IS_SECURE_UNCHECKED, isSecureUnChecked.booleanValue());
            }
            CoFTConsentBottomSheet coFTConsentBottomSheet = new CoFTConsentBottomSheet();
            coFTConsentBottomSheet.setArguments(bundle);
            setMCoFTConsent(iCoFTConsent);
            return coFTConsentBottomSheet;
        }

        public final ICoFTConsent getMCoFTConsent() {
            return CoFTConsentBottomSheet.mCoFTConsent;
        }

        public final void setMCoFTConsent(ICoFTConsent iCoFTConsent) {
            CoFTConsentBottomSheet.mCoFTConsent = iCoFTConsent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentBottomSheet$ICoFTConsent;", "", "acceptAndProceed", "", "doItLater", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ICoFTConsent {
        void acceptAndProceed();

        void doItLater();
    }

    @JvmStatic
    public static final CoFTConsentBottomSheet getInstance(Boolean bool, String str, ICoFTConsent iCoFTConsent) {
        return INSTANCE.getInstance(bool, str, iCoFTConsent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(CoFTConsentBottomSheet coFTConsentBottomSheet, View view) {
        ICoFTConsent iCoFTConsent = mCoFTConsent;
        if (iCoFTConsent != null) {
            iCoFTConsent.acceptAndProceed();
        }
        coFTConsentBottomSheet.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(CoFTConsentBottomSheet coFTConsentBottomSheet, View view) {
        ICoFTConsent iCoFTConsent = mCoFTConsent;
        if (iCoFTConsent != null) {
            iCoFTConsent.doItLater();
        }
        coFTConsentBottomSheet.dismissAllowingStateLoss();
    }

    private final boolean isSecureUnchecked() {
        return ((Boolean) this.isSecureUnchecked.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    private final void setSecureUnchecked(boolean z10) {
        this.isSecureUnchecked.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z10));
    }

    public final AppCompatImageView getCloseBtn() {
        AppCompatImageView appCompatImageView = this.closeBtn;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.coft_consent_view;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        CoftConsentViewBinding coftConsentViewBinding = this.binding;
        CoftConsentViewBinding coftConsentViewBinding2 = null;
        if (coftConsentViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            coftConsentViewBinding = null;
        }
        setCloseBtn(coftConsentViewBinding.close);
        getCloseBtn().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() || StringsKt.equals("ADDANDPAY", DirectPaymentBL.getInstance().getSelectedPaymentMode(), true)) {
            if (isSecureUnchecked()) {
                CoftConsentViewBinding coftConsentViewBinding3 = this.binding;
                if (coftConsentViewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding3 = null;
                }
                Group grpSecureConsentBtn = coftConsentViewBinding3.grpSecureConsentBtn;
                Intrinsics.checkNotNullExpressionValue(grpSecureConsentBtn, "grpSecureConsentBtn");
                ExtensionsKt.visible(grpSecureConsentBtn);
                ExtensionsKt.gone(getCloseBtn());
                CoftConsentViewBinding coftConsentViewBinding4 = this.binding;
                if (coftConsentViewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding4 = null;
                }
                TextView textView = coftConsentViewBinding4.coftSecureCardPoints1;
                int i10 = R.string.pg_take_coft_consent_msg1;
                String str = this.infoMessage;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                    str = null;
                }
                textView.setText(getString(i10, str));
                CoftConsentViewBinding coftConsentViewBinding5 = this.binding;
                if (coftConsentViewBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding5 = null;
                }
                coftConsentViewBinding5.coftSecureCardPoints2.setText(getText(R.string.pg_take_coft_consent_msg2));
                CoftConsentViewBinding coftConsentViewBinding6 = this.binding;
                if (coftConsentViewBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding6 = null;
                }
                coftConsentViewBinding6.coftSecureCardPoints3.setText(getText(R.string.pg_take_coft_consent_msg3));
            } else {
                CoftConsentViewBinding coftConsentViewBinding7 = this.binding;
                if (coftConsentViewBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding7 = null;
                }
                Group grpSecureConsentBtn2 = coftConsentViewBinding7.grpSecureConsentBtn;
                Intrinsics.checkNotNullExpressionValue(grpSecureConsentBtn2, "grpSecureConsentBtn");
                ExtensionsKt.gone(grpSecureConsentBtn2);
                ExtensionsKt.visible(getCloseBtn());
                CoftConsentViewBinding coftConsentViewBinding8 = this.binding;
                if (coftConsentViewBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding8 = null;
                }
                TextView textView2 = coftConsentViewBinding8.coftSecureCardPoints1;
                int i11 = R.string.pg_coft_consent_msg1;
                String str2 = this.infoMessage;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                    str2 = null;
                }
                textView2.setText(getString(i11, str2));
                CoftConsentViewBinding coftConsentViewBinding9 = this.binding;
                if (coftConsentViewBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding9 = null;
                }
                coftConsentViewBinding9.coftSecureCardPoints2.setText(getText(R.string.pg_coft_consent_msg2));
                CoftConsentViewBinding coftConsentViewBinding10 = this.binding;
                if (coftConsentViewBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding10 = null;
                }
                coftConsentViewBinding10.coftSecureCardPoints3.setText(getText(R.string.pg_coft_consent_msg3));
            }
            String string = getString(R.string.pg_coft_card_network);
            String str3 = this.infoMessage;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                str3 = null;
            }
            if (Intrinsics.areEqual(string, str3)) {
                CoftConsentViewBinding coftConsentViewBinding11 = this.binding;
                if (coftConsentViewBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding11 = null;
                }
                coftConsentViewBinding11.secureYourCardTitle.setText(getString(R.string.pg_secure_saved_card_title2));
            } else {
                String str4 = this.infoMessage;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                    str4 = null;
                }
                this.infoMessage = CardEmiUtils.mapChannelName(str4);
                CoftConsentViewBinding coftConsentViewBinding12 = this.binding;
                if (coftConsentViewBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    coftConsentViewBinding12 = null;
                }
                TextView textView3 = coftConsentViewBinding12.secureYourCardTitle;
                int i12 = R.string.pg_secure_saved_card_title;
                String str5 = this.infoMessage;
                if (str5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                    str5 = null;
                }
                textView3.setText(getString(i12, str5));
            }
        } else {
            CoftConsentViewBinding coftConsentViewBinding13 = this.binding;
            if (coftConsentViewBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding13 = null;
            }
            Group grpSecureConsentBtn3 = coftConsentViewBinding13.grpSecureConsentBtn;
            Intrinsics.checkNotNullExpressionValue(grpSecureConsentBtn3, "grpSecureConsentBtn");
            ExtensionsKt.gone(grpSecureConsentBtn3);
            ExtensionsKt.visible(getCloseBtn());
            CoftConsentViewBinding coftConsentViewBinding14 = this.binding;
            if (coftConsentViewBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding14 = null;
            }
            coftConsentViewBinding14.secureYourCardTitle.setText(getString(R.string.pg_coft_si_secure_saved_card_title));
            CoftConsentViewBinding coftConsentViewBinding15 = this.binding;
            if (coftConsentViewBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding15 = null;
            }
            TextView textView4 = coftConsentViewBinding15.coftSecureCardPoints1;
            int i13 = R.string.pg_coft_si_consent_msg1;
            String str6 = this.infoMessage;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoMessage");
                str6 = null;
            }
            textView4.setText(getString(i13, str6));
            CoftConsentViewBinding coftConsentViewBinding16 = this.binding;
            if (coftConsentViewBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding16 = null;
            }
            coftConsentViewBinding16.coftSecureCardPoints2.setText(getText(R.string.pg_coft_si_consent_msg2));
            CoftConsentViewBinding coftConsentViewBinding17 = this.binding;
            if (coftConsentViewBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding17 = null;
            }
            coftConsentViewBinding17.coftSecureCardPoints3.setText(getText(R.string.pg_coft_si_consent_msg3));
        }
        Integer num = GTMLoader.getInt(SDKConstants.GTM_KEY_PG_SCS_IS_VAULT_SEPARATION_REQUIRED);
        if (num != null && 1 != num.intValue()) {
            CoftConsentViewBinding coftConsentViewBinding18 = this.binding;
            if (coftConsentViewBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding18 = null;
            }
            coftConsentViewBinding18.coftSecureCardPoints1.setText(getText(R.string.pg_scw_pg_coft_know_more_vault_separation_msg1));
            CoftConsentViewBinding coftConsentViewBinding19 = this.binding;
            if (coftConsentViewBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding19 = null;
            }
            coftConsentViewBinding19.coftSecureCardPoints2.setText(getText(R.string.pg_scw_pg_coft_know_more_vault_separation_msg2));
            CoftConsentViewBinding coftConsentViewBinding20 = this.binding;
            if (coftConsentViewBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                coftConsentViewBinding20 = null;
            }
            coftConsentViewBinding20.coftSecureCardPoints3.setText(getText(R.string.pg_scw_pg_coft_know_more_vault_separation_msg3));
        }
        CoftConsentViewBinding coftConsentViewBinding21 = this.binding;
        if (coftConsentViewBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            coftConsentViewBinding21 = null;
        }
        coftConsentViewBinding21.coftAcceptProcced.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoFTConsentBottomSheet.initView$lambda$1(this.njNibPNp, view);
            }
        });
        CoftConsentViewBinding coftConsentViewBinding22 = this.binding;
        if (coftConsentViewBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            coftConsentViewBinding2 = coftConsentViewBinding22;
        }
        coftConsentViewBinding2.coftDoLater.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoFTConsentBottomSheet.initView$lambda$2(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        String str = "";
        if (savedInstanceState != null && (string = savedInstanceState.getString(KEY_CARD_SCHEME, "")) != null) {
            str = string;
        }
        this.infoMessage = str;
        setSecureUnchecked(savedInstanceState != null ? savedInstanceState.getBoolean(KEY_IS_SECURE_UNCHECKED, false) : false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CoftConsentViewBinding coftConsentViewBindingInflate = CoftConsentViewBinding.inflate(inflater);
        this.binding = coftConsentViewBindingInflate;
        if (coftConsentViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            coftConsentViewBindingInflate = null;
        }
        setMView(coftConsentViewBindingInflate.getRoot());
        return getMView();
    }

    public final void setCloseBtn(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.closeBtn = appCompatImageView;
    }
}
