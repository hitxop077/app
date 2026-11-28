package com.paytm.contactsSdk.contactsSDKWorkManager;

import androidx.work.CWlPQz9u;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/contactsSDKWorkManager/ContactsSDKWorkManagerHelper;", "", "Landroidx/work/CWlPQz9u;", "workRequest", "", "enqueue", "(Landroidx/work/CWlPQz9u;)V", "", "workRequests", "(Ljava/util/List;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ContactsSDKWorkManagerHelper {
    void enqueue(CWlPQz9u workRequest);

    void enqueue(List<? extends CWlPQz9u> workRequests);
}
