package com.paytm.contactsSdk.constant;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/paytm/contactsSdk/constant/NetworkConstant;", "", "()V", "URL_ADD_CONTACTS", "", "URL_DELETE_CONTACTS", "URL_HEALTH", "URL_PROFILE_CONTACT", "URL_SEARCH_CONTACT", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NetworkConstant {
    public static final NetworkConstant INSTANCE = new NetworkConstant();
    public static final String URL_ADD_CONTACTS = "/cms/v1/contact/add";
    public static final String URL_DELETE_CONTACTS = "/cms/v1/contact/delete";
    public static final String URL_HEALTH = "/cms/v1/contact/health";
    public static final String URL_PROFILE_CONTACT = "/cms/v1/contact/profiles";
    public static final String URL_SEARCH_CONTACT = "/cms/v1/contact/search";

    private NetworkConstant() {
    }
}
