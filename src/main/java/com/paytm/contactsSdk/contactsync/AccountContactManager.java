package com.paytm.contactsSdk.contactsync;

import Ac.HicDZW;
import Yc.W7Cnq5;
import android.accounts.Account;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.provider.ContactsContract;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.models.ContactKt;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.models.ContactPhoneKt;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\"\u0010#J!\u0010)\u001a\u0004\u0018\u00010\u00162\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020\tH\u0000¢\u0006\u0004\b+\u0010\u0003R\u0014\u0010-\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010.R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/paytm/contactsSdk/contactsync/AccountContactManager;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id1", "id2", "", "manuallyAggregate", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "", "isSyncOperation", "addCallerIsSyncAdapterParameter", "(Landroid/net/Uri;Z)Landroid/net/Uri;", "Landroid/accounts/Account;", "account", "readContactsFromContactsSDK", "(Landroid/accounts/Account;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/contactsSdk/models/ContactModel;", SFMiYa.CONTACT_MSG, "addPaytmContact", "(Landroid/accounts/Account;Lcom/paytm/contactsSdk/models/ContactModel;Landroid/content/Context;)V", "number", CJRConstants.PASS_ACCT_TYPE, "isNumberAlreadyRegistered", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Z", "getAccount", "()Landroid/accounts/Account;", "getAddStatus", "()Z", "addContact$contacts_sdk_release", "(Landroid/content/Context;Landroid/accounts/Account;)V", "addContact", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/ContentResolver;", "contentResolver", "getIntentDataForContact", "(Landroid/content/Intent;Landroid/content/ContentResolver;)Lcom/paytm/contactsSdk/models/ContactModel;", "triggerRefresh$contacts_sdk_release", "triggerRefresh", "ACCOUNT_TYPE", "Ljava/lang/String;", "ACCOUNT_NAME", "isAddContactInProgress", "Z", RkpDetection.RKP_TAG, "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "Lkotlinx/coroutines/QChIE25g;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AccountContactManager {
    private static final String ACCOUNT_NAME = "Paytm";
    public static final String ACCOUNT_TYPE = "net.one97.paytm";
    public static final AccountContactManager INSTANCE = new AccountContactManager();
    private static final String TAG = "AccountContactManager";
    private static final QChIE25g exceptionHandler = new AccountContactManager$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T);
    private static volatile boolean isAddContactInProgress;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.contactsync.AccountContactManager$readContactsFromContactsSDK$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Account $account;
        public final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Account account, Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$account = account;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$account, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Context context = this.$context;
            return new AnonymousClass2(this.$account, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            List<ContactModel> allContactsOnPaytm = ContactsProvider.INSTANCE.getAllContactsOnPaytm();
            Context context = this.$context;
            Account account = this.$account;
            for (ContactModel contactModel : allContactsOnPaytm) {
                AccountContactManager accountContactManager = AccountContactManager.INSTANCE;
                String phone = contactModel.getPhone();
                String type = account.type;
                Intrinsics.checkNotNullExpressionValue(type, "type");
                if (!accountContactManager.isNumberAlreadyRegistered(phone, context, type)) {
                    accountContactManager.addPaytmContact(account, contactModel, context);
                }
            }
            AccountContactManager.isAddContactInProgress = false;
            return Unit.INSTANCE;
        }
    }

    private AccountContactManager() {
    }

    private final Uri addCallerIsSyncAdapterParameter(Uri uri, boolean isSyncOperation) {
        if (!isSyncOperation) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").build();
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPaytmContact(Account account, ContactModel contact, Context context) {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        Uri CONTENT_URI = ContactsContract.RawContacts.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        arrayList.add(ContentProviderOperation.newInsert(addCallerIsSyncAdapterParameter(CONTENT_URI, true)).withValue("account_name", account.name).withValue(SFMiYa.ACCOUNT_TYPE, account.type).withValue("aggregation_mode", 0).build());
        Uri CONTENT_URI2 = ContactsContract.Data.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI2, "CONTENT_URI");
        arrayList.add(ContentProviderOperation.newInsert(addCallerIsSyncAdapterParameter(CONTENT_URI2, true)).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name").withValue("data1", contact.getName()).build());
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI2, "CONTENT_URI");
        arrayList.add(ContentProviderOperation.newInsert(addCallerIsSyncAdapterParameter(CONTENT_URI2, true)).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/net.one97.paytm.chat").withValue("data1", contact.getName()).withValue("data2", contact.getPhone()).withValue("data3", "Message " + contact.getPhone()).build());
        try {
            context.getContentResolver().applyBatch("com.android.contacts", arrayList);
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    private final Account getAccount() {
        return new Account("Paytm", "net.one97.paytm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean getAddStatus() {
        return isAddContactInProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNumberAlreadyRegistered(String number, Context context, String accountType) {
        Cursor cursorQuery = context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"raw_contact_id"}, "account_type = ? AND data2 = ?", new String[]{accountType, number}, null);
        boolean z10 = cursorQuery != null && cursorQuery.moveToFirst();
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return z10;
    }

    private final void manuallyAggregate(Context context, String id1, String id2) throws RemoteException, OperationApplicationException {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        arrayList.add(ContentProviderOperation.newUpdate(ContactsContract.AggregationExceptions.CONTENT_URI).withValue("type", 1).withValue("raw_contact_id1", id1).withValue("raw_contact_id2", id2).build());
        ContentProviderResult[] contentProviderResultArrApplyBatch = context.getContentResolver().applyBatch("com.android.contacts", arrayList);
        Intrinsics.checkNotNullExpressionValue(contentProviderResultArrApplyBatch, "applyBatch(...)");
        Objects.toString(contentProviderResultArrApplyBatch[0].uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readContactsFromContactsSDK(Account account, Context context, Continuation<? super Unit> continuation) {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(continuation.get$context()), Q5YIo.aXYSYCVY(), null, new AnonymousClass2(account, context, null), 2, null);
        return Unit.INSTANCE;
    }

    public final void addContact$contacts_sdk_release(Context context, Account account) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(account, "account");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY())), exceptionHandler, null, new AccountContactManager$addContact$1(account, context, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    public final ContactModel getIntentDataForContact(Intent intent, ContentResolver contentResolver) {
        Unit unit;
        String str;
        String str2;
        Uri data;
        String string;
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String string2 = "";
        if (intent == null || (data = intent.getData()) == null) {
            unit = null;
            str = "";
            str2 = str;
        } else {
            data.toString();
            Cursor cursorQuery = contentResolver.query(data, new String[]{"data1", "data2", "data3"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data1"));
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data2"));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("data3"));
                        } while (cursorQuery.moveToNext());
                    } else {
                        string = "";
                    }
                    unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorQuery, null);
                    str2 = string;
                    str = string2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursorQuery, th2);
                        throw th3;
                    }
                }
            } else {
                unit = null;
                str = "";
                str2 = str;
            }
        }
        if (unit == null) {
            return null;
        }
        return new ContactModel(-1, str, -1, 0, str2, ContactPhoneKt.sanitiseNumber(str2), null, ContactKt.getInitials(str), W7Cnq5.eszJ2B0a(str), null, null, null, null);
    }

    public final void triggerRefresh$contacts_sdk_release() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", true);
        bundle.putBoolean("expedited", true);
        ContentResolver.requestSync(getAccount(), "com.android.contacts", bundle);
    }
}
