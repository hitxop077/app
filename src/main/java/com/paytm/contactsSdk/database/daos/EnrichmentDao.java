package com.paytm.contactsSdk.database.daos;

import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.models.EnrichmentData;
import java.util.List;
import kotlin.Metadata;
import pg42gf77.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\r\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0005H'¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/database/daos/EnrichmentDao;", "", "", "Lcom/paytm/contactsSdk/models/EnrichmentData;", "list", "", "insertEnrichmentData", "(Ljava/util/List;)V", "Lpg42gf77/XbU7b;", "rawQuery", "getEnrichmentData", "(Lpg42gf77/XbU7b;)Ljava/util/List;", "Lcom/paytm/contactsSdk/models/ContactModel;", "getEnrichedContacts", "getEnrichedContactsPaginated", "deletedAllData", "()V", "", "getEnrichmentCount", "()J", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface EnrichmentDao {
    void deletedAllData();

    List<ContactModel> getEnrichedContacts(XbU7b rawQuery);

    List<ContactModel> getEnrichedContactsPaginated(XbU7b rawQuery);

    long getEnrichmentCount();

    List<EnrichmentData> getEnrichmentData(XbU7b rawQuery);

    void insertEnrichmentData(List<EnrichmentData> list);
}
