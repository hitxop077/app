package com.paytm.contactsSdk.api.view.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.contactsSdk.R;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ConsentUIMetaInfo;
import com.paytm.contactsSdk.api.model.ContactsSDKState;
import com.paytm.contactsSdk.api.view.dialog.ConsentDialog;
import com.paytm.contactsSdk.api.viewModel.ContactSyncViewModel;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/paytm/contactsSdk/api/view/activity/ContactSDKActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "()V", "consentDialog", "Lcom/paytm/contactsSdk/api/view/dialog/ConsentDialog;", "contactSDKAllowClickListener", "Landroid/view/View$OnClickListener;", "contactSDKSkipClickListener", "syncContactsVM", "Lcom/paytm/contactsSdk/api/viewModel/ContactSyncViewModel;", "getSyncContactsVM", "()Lcom/paytm/contactsSdk/api/viewModel/ContactSyncViewModel;", "setSyncContactsVM", "(Lcom/paytm/contactsSdk/api/viewModel/ContactSyncViewModel;)V", "customizeConsentUIMetaInfo", "Lcom/paytm/contactsSdk/api/model/ConsentUIMetaInfo;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "permissionCheck", "registerObserver", "showConsentUI", "allowClickListener", "skipClickListener", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class ContactSDKActivity extends PaytmActivity {
    private ConsentDialog consentDialog;
    private final View.OnClickListener contactSDKAllowClickListener = new View.OnClickListener() { // from class: com.paytm.contactsSdk.api.view.activity.MY3jR
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContactSDKActivity.contactSDKAllowClickListener$lambda$0(this.njNibPNp, view);
        }
    };
    private final View.OnClickListener contactSDKSkipClickListener = new View.OnClickListener() { // from class: com.paytm.contactsSdk.api.view.activity.AAnYcst
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContactSDKActivity.contactSDKSkipClickListener$lambda$2(this.njNibPNp, view);
        }
    };
    protected ContactSyncViewModel syncContactsVM;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void contactSDKAllowClickListener$lambda$0(ContactSDKActivity contactSDKActivity, View view) {
        contactSDKActivity.getSyncContactsVM().updateConsent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void contactSDKSkipClickListener$lambda$2(ContactSDKActivity contactSDKActivity, View view) {
        ConsentDialog consentDialog = contactSDKActivity.consentDialog;
        if (consentDialog != null) {
            consentDialog.dismiss();
        }
        contactSDKActivity.permissionCheck();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRequestPermissionsResult$lambda$8(ContactSDKActivity contactSDKActivity, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        VX4rr.rjljd6i(contactSDKActivity);
    }

    private final void registerObserver() {
        getSyncContactsVM().getContactsSDKLocalSyncEnabled().observe(this, new RNKsLmd() { // from class: com.paytm.contactsSdk.api.view.activity.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ContactSDKActivity.registerObserver$lambda$3(this.njNibPNp, (Boolean) obj);
            }
        });
        getSyncContactsVM().getContactsSDKRemoteSyncEnabled().observe(this, new RNKsLmd() { // from class: com.paytm.contactsSdk.api.view.activity.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ContactSDKActivity.registerObserver$lambda$4(this.njNibPNp, (Boolean) obj);
            }
        });
        getSyncContactsVM().getLocalConsent().observe(this, new RNKsLmd() { // from class: com.paytm.contactsSdk.api.view.activity.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ContactSDKActivity.registerObserver$lambda$5(this.njNibPNp, (Boolean) obj);
            }
        });
        getSyncContactsVM().getConsentUpdateLiveData().observe(this, new RNKsLmd() { // from class: com.paytm.contactsSdk.api.view.activity.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ContactSDKActivity.registerObserver$lambda$7(this.njNibPNp, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$3(ContactSDKActivity contactSDKActivity, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            contactSDKActivity.getSyncContactsVM().checkIfContactsSDKRemoteSyncEnabled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$4(ContactSDKActivity contactSDKActivity, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            contactSDKActivity.getSyncContactsVM().isConsentAvailable();
        } else {
            contactSDKActivity.permissionCheck();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$5(ContactSDKActivity contactSDKActivity, Boolean bool) {
        if (bool.booleanValue()) {
            contactSDKActivity.permissionCheck();
        } else {
            contactSDKActivity.showConsentUI(contactSDKActivity.contactSDKAllowClickListener, contactSDKActivity.contactSDKSkipClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerObserver$lambda$7(ContactSDKActivity contactSDKActivity, Map map) {
        map.isEmpty();
        ConsentDialog consentDialog = contactSDKActivity.consentDialog;
        if (consentDialog != null) {
            consentDialog.dismiss();
        }
        contactSDKActivity.permissionCheck();
    }

    public ConsentUIMetaInfo customizeConsentUIMetaInfo() {
        return new ConsentUIMetaInfo.Builder().build();
    }

    public final ContactSyncViewModel getSyncContactsVM() {
        ContactSyncViewModel contactSyncViewModel = this.syncContactsVM;
        if (contactSyncViewModel != null) {
            return contactSyncViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncContactsVM");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setSyncContactsVM((ContactSyncViewModel) new KpPYc30(this).eszJ2B0a(ContactSyncViewModel.class));
        registerObserver();
        getSyncContactsVM().checkIfContactsSDKLocalSyncEnabled();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 200 && ArraysKt.contains(permissions, "android.permission.READ_CONTACTS")) {
            getSyncContactsVM().getContactsSDKReadyLiveData().postValue(new ContactsSDKState(true, ContactsErrorType.NO_ERROR));
        }
        if (VX4rr.qLLw0g(permissions, grantResults, "android.permission.READ_CONTACTS", this) == 0) {
            androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
            mY3jR.ivfTYNl(R.string.permission_contacts_sdk);
            mY3jR.aXYSYCVY(true);
            mY3jR.qLLw0g("Open Settings", new DialogInterface.OnClickListener() { // from class: com.paytm.contactsSdk.api.view.activity.RFQ3AA8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ContactSDKActivity.onRequestPermissionsResult$lambda$8(this.njNibPNp, dialogInterface, i10);
                }
            });
            androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
            Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
            aAnYcstCreate.show();
        }
    }

    public final void setSyncContactsVM(ContactSyncViewModel contactSyncViewModel) {
        Intrinsics.checkNotNullParameter(contactSyncViewModel, "<set-?>");
        this.syncContactsVM = contactSyncViewModel;
    }

    public void showConsentUI(View.OnClickListener allowClickListener, View.OnClickListener skipClickListener) {
        Intrinsics.checkNotNullParameter(allowClickListener, "allowClickListener");
        Intrinsics.checkNotNullParameter(skipClickListener, "skipClickListener");
        ConsentDialog consentDialog = this.consentDialog;
        if (consentDialog != null) {
            consentDialog.dismiss();
        }
        ConsentDialog consentDialog2 = new ConsentDialog(this, allowClickListener, skipClickListener, customizeConsentUIMetaInfo());
        this.consentDialog = consentDialog2;
        Intrinsics.checkNotNull(consentDialog2);
        consentDialog2.show();
    }

    private final void permissionCheck() {
        N7.MY3jR mY3jR = N7.MY3jR.eszJ2B0a;
        String str = lLImZ.vWVLls;
        if (!mY3jR.eszJ2B0a(this, new String[]{str})) {
            ypmo8tp.AAnYcst.c1pvtY(this, new String[]{str}, 200);
        } else {
            getSyncContactsVM().getContactsSDKReadyLiveData().postValue(new ContactsSDKState(true, ContactsErrorType.NO_ERROR));
        }
    }
}
