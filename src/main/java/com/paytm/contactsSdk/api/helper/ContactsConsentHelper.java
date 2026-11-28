package com.paytm.contactsSdk.api.helper;

import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&Je\u0010\u0004\u001a\u00020\u00052K\u0010\u0006\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&Je\u0010\u000f\u001a\u00020\u00052K\u0010\u0006\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&Je\u0010\u0010\u001a\u00020\u00052K\u0010\u0006\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/api/helper/ContactsConsentHelper;", "", "checkLocalConsent", "", "getConsentFromLocalDB", "", "onConsentResultAvailable", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "userAcceptedConsent", "Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;", "contactsQueryCallback", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "contactsQuery", "getConsentFromLocalDBThenServer", "getConsentFromServer", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ContactsConsentHelper {
    boolean checkLocalConsent();

    void getConsentFromLocalDB(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery);

    void getConsentFromLocalDBThenServer(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery);

    void getConsentFromServer(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery);
}
